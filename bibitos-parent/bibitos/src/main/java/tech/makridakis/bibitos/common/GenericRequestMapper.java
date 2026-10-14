package tech.makridakis.bibitos.common;

public interface GenericRequestMapper<D, R> {
    R toRequest(D domain);
    D toDomain(R request);
}
