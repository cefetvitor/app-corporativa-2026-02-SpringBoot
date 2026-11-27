package br.cefetrj.projetospringboot.model;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity 
@Data
@EqualsAndHashCode(callSuper = true)
public class Usuario extends EntityGeneric {
  private String email;
  private String nome;
  private String perfil;    
}
