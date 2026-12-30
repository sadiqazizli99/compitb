package az.itbrains.compitb.dtos.product;

import az.itbrains.compitb.validators.abstracts.Sku;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductCreateDTO {

    @Size(min = 3, max = 50, message = "Product name must be minimum 3 and maximum 50 characters")
    String name;
    @Size(min = 50, max = 500, message = "Product name must be minimum 50 and maximum 500 characters")
    String description;

    @Positive(message = "Price must be positive")
    BigDecimal price;

    BigDecimal disCountPrice;

    @Positive(message = "Quantity must be positive")
    int quantity;

    @Sku(message = "SKU must be 8 uppercase letters or digits")
    String barcode;

    @NotNull(message = "Brand Id is required")
    Long BrandId;

}
