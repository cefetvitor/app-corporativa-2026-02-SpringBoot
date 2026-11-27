package br.cefetrj.projetospringboot.service;

import org.springframework.stereotype.Service;

import br.cefetrj.projetospringboot.model.Usuario;
import br.cefetrj.projetospringboot.repository.UsuarioRepository;

@Service 
public class UsuarioService extends GenericService<Usuario> {
  
  public UsuarioService(UsuarioRepository repository) {
    super(repository);
  }
  
  public Usuario buscarOuCriar(String email, String nome) {
    Usuario usuario = ((UsuarioRepository) repository).findFirstByEmail(email);
    if (usuario == null) {
      usuario = new Usuario();
      usuario.setEmail(email);
      usuario.setNome(nome);
      this.save(usuario);
    }
    return usuario;
  }


}