package ua.repo;

@FunctionalInterface
public interface IdentityExtractor<T, ID extends Comparable<ID>> {
    ID getIdentity(T obj);
}
