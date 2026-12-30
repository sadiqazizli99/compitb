package az.itbrains.compitb.dtos.product;

import az.itbrains.compitb.dtos.brand.BrandDTO;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductDashboardDTO {

    Long id;
    String name;
    BigDecimal price;
    BigDecimal discountPrice;
    BrandDTO brand;
    int quantity;
    String barcode;
    boolean isNew;
    boolean delete;
}
