package com.produitsservice.transformer;

/**
 * AbstractTransformer générique pour transformer DTO <-> Entity.
 * D : DTO utilisé en entrée (ex : PostDto ou PutDto)
 * G : DTO utilisé en sortie (ex : GetDto)
 * E : Entity
 */
public abstract class AbstractTransformer<D, G, E> {
    /**
     * Transformation depuis le DTO "post" vers l'entité (ex : création).
     */
    public abstract E transformPostDTOToEntity(D dto);

    /**
     * Transformation depuis l'entité vers le DTO "get" (ex : affichage).
     */
    public abstract G transformEntityToDTO(E entity);

    /**
     * Transformation depuis le DTO "get" (souvent utilisé pour PUT) vers l'entité (ex : modification).
     */
    public abstract E transformPutDTOToEntity(G dto);
}