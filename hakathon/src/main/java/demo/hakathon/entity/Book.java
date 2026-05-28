package demo.hakathon.entity;

import demo.hakathon.common._enum.Status;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "books")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @Builder
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;

    private Double price;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Boolean isDeleted;

}
