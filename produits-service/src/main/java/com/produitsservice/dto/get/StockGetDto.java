package com.produitsservice.dto.get;
import com.produitsservice.entity.enums.StatutStock;
public class StockGetDto {
    private Long idStock;
    private int quantite;
    private StatutStock statut;
    private Long produitId;
}
