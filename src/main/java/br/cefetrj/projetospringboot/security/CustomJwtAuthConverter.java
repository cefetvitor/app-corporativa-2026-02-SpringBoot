package br.cefetrj.projetospringboot.security;
import java.util.List;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import br.cefetrj.projetospringboot.model.Usuario;
import br.cefetrj.projetospringboot.service.UsuarioService;

public class CustomJwtAuthConverter
    implements Converter<Jwt, AbstractAuthenticationToken> {
 
  private final UsuarioService usuarioService;
 
  public CustomJwtAuthConverter(UsuarioService usuarioService) {
    this.usuarioService = usuarioService;
  }
 
  @Override
  public AbstractAuthenticationToken convert(Jwt jwt) {
    String email = jwt.getClaimAsString("email");
    String nome  = jwt.getClaimAsString("name");
 
    // busca no banco (ou cadastra no 1º acesso)
    Usuario usuario = usuarioService.buscarOuCriar(email, nome);
 
    var perfis = List.of(
        new SimpleGrantedAuthority("ROLE_" + usuario.getPerfil()));
 
    return new JwtAuthenticationToken(jwt, perfis, email);
  }
}
