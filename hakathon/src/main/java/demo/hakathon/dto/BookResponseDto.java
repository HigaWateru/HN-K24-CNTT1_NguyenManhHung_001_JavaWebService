package demo.hakathon.dto;

import demo.hakathon.common._enum.Status;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @Builder
public class BookResponseDto {
    private Long id;
    private String title;
    private String author;
    private Double price;
    private Status status;

}
