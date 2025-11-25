package ua.repo;

import ua.model.Group;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class GroupRepository extends GenericRepository<Group, Long> {

    private static final Logger LOGGER = Logger.getLogger(GroupRepository.class.getName());

    public GroupRepository() {
        super(Group::id);
    }


    public List<Group> findByNameContains(String substring) {
        LOGGER.info(() -> "Searching groups by name contains '" + substring + "'");
        String lower = substring.toLowerCase();
        return storage.values().stream()
                .filter(g -> g.name().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }


    public List<Group> findByIdRange(long minId, long maxId) {
        LOGGER.info(() -> "Searching groups by id range " + minId + "-" + maxId);
        return storage.values().stream()
                .filter(g -> g.id() >= minId && g.id() <= maxId)
                .collect(Collectors.toList());
    }

    public List<String> getAllGroupNames() {
        LOGGER.info("Getting all group names");
        return storage.values().stream()
                .map(Group::name)
                .collect(Collectors.toList());
    }
}
