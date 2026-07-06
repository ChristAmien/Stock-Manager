package ci.amien.Stock.Manager.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDTO {
        private String name;
        private String reference;
        private String description;
        private Double purchasePrice;
        private Double sellingPrice;
        private Integer quantity;
        private Integer minimumStock;

        private Integer categoryId;
        private Integer supplierId;
}
