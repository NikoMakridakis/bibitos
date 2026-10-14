package tech.makridakis.bibitos.common;

import java.util.List;

public interface GenericEntityMapper<D, E> {

    E toEntity(D domain);

    D toDomain(E entity);

    List<D> toDomains(List<E> entities);

    List<E> toEntities(List<D> domains);
}
