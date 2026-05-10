package com.dwes05.reviewservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El producto es obligatorio")
    @Column(nullable = false)
    private Long productId;

    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
    @Column(nullable = false, length = 100)
    private String userName;

    @NotBlank(message = "El comentario es obligatorio")
    @Size(max = 500, message = "El comentario no puede superar 500 caracteres")
    @Column(nullable = false, length = 500)
    private String comment;

    @Min(value = 1, message = "La valoración mínima es 1")
    @Max(value = 5, message = "La valoración máxima es 5")
    @Column(nullable = false)
    private int rating;

    public Review() {}

    public Review(Long productId, String userName, String comment, int rating) {
        this.productId = productId;
        this.userName = userName;
        this.comment = comment;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public Long getProductId() { return productId; }
    public String getUserName() { return userName; }
    public String getComment() { return comment; }
    public int getRating() { return rating; }

    public void setId(Long id) { this.id = id; }
    public void setProductId(Long productId) { this.productId = productId; }
    public void setUserName(String userName) { this.userName = userName; }
    public void setComment(String comment) { this.comment = comment; }
    public void setRating(int rating) { this.rating = rating; }
}
