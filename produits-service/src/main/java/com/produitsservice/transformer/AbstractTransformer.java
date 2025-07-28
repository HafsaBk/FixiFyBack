package com.produitsservice.transformer;

public abstract class AbstractTransformer <D, E> {

    public abstract E transformDTOToEntity(D dto);
    public abstract D transformEntityToDTO(E entity);
}
