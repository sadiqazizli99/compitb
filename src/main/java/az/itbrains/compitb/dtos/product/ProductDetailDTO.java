package az.itbrains.compitb.dtos.product;

import az.itbrains.compitb.dtos.brand.BrandDTO;
import az.itbrains.compitb.dtos.productPhoto.ProductPhotoDTO;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductDetailDTO {

    Long id;
    String name;
    String description;
    BigDecimal price;
    BigDecimal discountPrice;
    BrandDTO brand;
    int quantity;
    String barcode;
    List<ProductPhotoDTO> productPhotos = new ArrayList<>();
}
