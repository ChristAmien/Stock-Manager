package ci.amien.Stock.Manager.DTO;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ProductResponseDTO {

    private Integer id;
    private String name;
    private String reference;
    private String description;
    private Double purchasePrice;
    private Double sellingPrice;
    private Integer quantity;
    private Integer minimumStock;
    private Boolean active;
    private LocalDateTime createdAt;

    private String categoryName;
    private String supplierName;
}