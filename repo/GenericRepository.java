package ua.repo;

import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class GenericRepository<T, ID extends Comparable<ID>> {

    private static final Logger LOGGER = Logger.getLogger(GenericRepository.class.getName());

    protected final Map<ID, T> storage = new LinkedHashMap<>();
    protected final IdentityExtractor<T, ID> identityExtractor;

    public GenericRepository(IdentityExtractor<T, ID> identityExtractor) {
        this.identityExtractor = Objects.requireNonNull(identityExtractor, "identityExtractor must not be null");
    }

    public void add(T obj) {
        Objects.requireNonNull(obj, "Object to add must not be null");
        ID id = identityExtractor.getIdentity(obj);
        if (storage.containsKey(id)) {
            LOGGER.warning(() -> "Duplicate identity detected: " + id + ", overwriting existing value");
        } else {
            LOGGER.info(() -> "Adding new entity with id=" + id);
        }
        storage.put(id, obj);
    }

    public boolean removeByIdentity(ID id) {
        if (storage.containsKey(id)) {
            storage.remove(id);
            LOGGER.info(() -> "Removed entity with id=" + id);
            return true;
        } else {
            LOGGER.warning(() -> "No entity found with id=" + id + " to remove");
            return false;
        }
    }

    public Optional<T> findByIdentity(ID id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<T> getAll() {
        return new ArrayList<>(storage.values());
    }

    public int size() {
        return storage.size();
    }

    /**
     * @param order "asc" or "desc" (any other value treated as ascending)
     * @return sorted list of T
     */
    public List<T> sortByIdentity(String order) {
        boolean desc = order != null && order.equalsIgnoreCase("desc");
        return storage.entrySet().stream()
                .sorted((e1, e2) -> desc
                        ? e2.getKey().compareTo(e1.getKey())
                        : e1.getKey().compareTo(e2.getKey()))
                .map(Map.Entry::getValue)
                .collect(Collectors.toList());
    }
}
