package com.produitsservice.transformer;
import com.produitsservice.dto.get.ImageProduitGetDto;
import com.produitsservice.dto.get.PaymentGetDto;
import com.produitsservice.dto.get.ProduitGetDto;
import com.produitsservice.dto.get.StockGetDto;
import com.produitsservice.dto.post.PaymentPostDto;
import com.produitsservice.dto.post.ProduitPostDto;
import com.produitsservice.dto.post.StockPostDto;
import com.produitsservice.entity.ImageProduit;
import com.produitsservice.entity.Payment;
import com.produitsservice.entity.Produit;
import com.produitsservice.entity.Stock;
import org.springframework.stereotype.Component;

@Component
public class StockTransformer extends AbstractTransformer<StockPostDto, StockGetDto, Stock>{
    @Override
    public Payment transformPostDTOToEntity(PaymentPostDto dto) {
        return null;
    }

    @Override
    public Payment transformPostDTOToEntity(StockPostDto dto) {
        return Stock.builder()
                .quantite(dto.getQuantite())
                .statut(dto.getStatut())
                .build();
}

    @Override
    public Payment transformPutDTOToEntity(PaymentGetDto dto) {
        return null;
    }

    @Override
    public PaymentGetDto transformEntityToDTO(Payment entity) {
        return null;
    }

    @Override
    public Produit transformPostDTOToEntity(ProduitPostDto dto) {
        return null;
    }

    @Override
    public ProduitGetDto transformEntityToDTO(Produit entity) {
        return null;
    }

    @Override
    public Produit transformPutDTOToEntity(ProduitGetDto dto) {
        return null;
    }

    @Override
    public StockGetDto transformDTOToEntity(StockPostDto dto) {
        return null;
    }

    @Override
    public <paymentgetdto> paymentgetdto transformDTOToEntity(StockPostDto dto) {
        return null;
    }

    @Override
    public StockPostDto transformEntityToDTO(StockGetDto entity) {
        return null;
    }

    @Override
    public ImageProduitGetDto transformEntityToDTO(ImageProduit entity) {
        return null;
    }

    @Override
    public ImageProduit transformPutDTOToEntity(ImageProduitGetDto dto) {
        return null;
    }

    @Override
    public StockGetDto transformEntityToDTO(Stock entity) {
        return StockGetDto.builder()
                .idStock(entity.getIdStock())
                .quantite(entity.getQuantite())
                .statut(entity.getStatut())
                .produitId(entity.getProduit() != null ? entity.getProduit().getIdProduit() : null)
                .build();
    }

    @Override
    public Stock transformPutDTOToEntity(StockGetDto dto) {
        return Stock.builder()
                .idStock(dto.getIdStock())
                .quantite(dto.getQuantite())
                .statut(dto.getStatut())
                .build();
    }
}