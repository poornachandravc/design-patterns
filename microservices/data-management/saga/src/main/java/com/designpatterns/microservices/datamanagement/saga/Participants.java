package com.designpatterns.microservices.datamanagement.saga;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/** In-memory fakes for the services the saga talks to. Each owns its own data. */
public final class Participants {
    private Participants() {}

    /** Lets the demo inject faults. */
    public static final class Faults {
        private final Map<String, Integer> transientLeft = new HashMap<>();
        private final Set<String> rejected = new HashSet<>();

        public void failTimes(String operation, int times) { transientLeft.put(operation, times); }
        public void reject(String operation) { rejected.add(operation); }

        void check(String operation) {
            if (rejected.contains(operation)) throw new Saga.BusinessFailure(operation + " rejected");
            int left = transientLeft.getOrDefault(operation, 0);
            if (left > 0) {
                transientLeft.put(operation, left - 1);
                throw new Saga.TransientFailure(operation + " timed out");
            }
        }
    }

    /**
     * A reversible resource, keyed by blueprint version. It remembers cancelled sagas so that a
     * delayed forward request arriving AFTER its compensation is ignored.
     */
    public static final class Resource {
        private final String name;
        private final Faults faults;
        private final Map<String, UUID> owners = new HashMap<>();
        private final Set<UUID> cancelled = new HashSet<>();

        public Resource(String name, Faults faults) { this.name = name; this.faults = faults; }

        public synchronized void apply(UUID sagaId, String key) {
            faults.check(name);
            if (cancelled.contains(sagaId)) return;
            UUID owner = owners.putIfAbsent(key, sagaId);
            if (owner != null && !owner.equals(sagaId)) {
                throw new Saga.BusinessFailure(name + ": " + key + " is owned by another publish");
            }
        }

        public synchronized void revert(UUID sagaId, String key) {
            cancelled.add(sagaId);
            owners.remove(key, sagaId); // never removes another saga's work
        }

        public synchronized boolean exists(String key) { return owners.containsKey(key); }
    }
}
