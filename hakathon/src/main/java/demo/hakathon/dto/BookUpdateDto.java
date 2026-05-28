package demo.hakathon.dto;

import demo.hakathon.common._enum.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @Builder
public class BookUpdateDto {
    @NotBlank( message = "Title is required")
    private String title;

    @NotBlank( message = "Author is required")
    private String author;

    @NotNull( message = "Price is required")
    @Positive( message = "Price must be positive")
    private Double price;

    @NotNull( message = "Status is required")
    private Status status;
}
