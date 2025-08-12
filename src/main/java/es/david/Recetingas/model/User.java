package es.david.Recetingas.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import es.david.Recetingas.model.Token.TokenType;
import jakarta.annotation.Nonnull;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
    @Column(unique = true)
	private String username;
	
    @Column(unique = true)
	private String correo;
	
	@Column
	@Nonnull
	private String password;
	
    @Column
    private String roles;
	
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
	private List<Receta> recetas;
    
    @OneToMany(mappedBy = "user",fetch = FetchType.LAZY)
    private List<Token> tokens;

}
