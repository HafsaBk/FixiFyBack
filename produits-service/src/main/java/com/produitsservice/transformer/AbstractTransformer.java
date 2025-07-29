package com.produitsservice.transformer;

/**
 * Générique pour transformer DTO <-> Entity.
 * D : DTO utilisé en entrée (ex : PostDto ou PutDto)
 * G : DTO utilisé en sortie (ex : GetDto)
 * E : Entity
 */
public abstract class AbstractTransformer<D, G, E> {
    public abstract E transformPostDTOToEntity(D dto);
    public abstract G transformEntityToDTO(E entity);
    public abstract E transformPutDTOToEntity(G dto);
}