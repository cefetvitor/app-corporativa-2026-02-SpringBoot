package br.cefetrj.projetospringboot.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.cefetrj.projetospringboot.model.Usuario;

@Repository 
public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
    
    public Usuario findFirstByEmail(String email);

   
}
