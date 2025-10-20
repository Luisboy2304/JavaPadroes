package com.javaluis.cadastro_usuario.business;

import com.javaluis.cadastro_usuario.infrastructure.entity.usuario;
import com.javaluis.cadastro_usuario.infrastructure.repository.usuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class usuarioService {

    private final usuarioRepository repository;


    public usuarioService(usuarioRepository repository) {
        this.repository = repository;
    }

    public  void salvarUsuario(usuario user)
    {
        repository.saveAndFlush(user);
    }
    public  usuario buscaUsuarioPorEmail(String email)
    {
        return  repository.findByEmail(email).orElseThrow(
                ()-> new RuntimeException("Email não encontrado.")
        );
    }
    public  void deletarUsuarioPorEmail(String email)
    {
        repository.deleteByEmail(email);
    }
    public  void  atualizarUsuarioPorEmail(String email, usuario user )
    {
        usuario userLocalizado = buscaUsuarioPorEmail(email);

        usuario userAtualizado = usuario.builder()
                .email(email)

                .nome(user.getNome() !=null ?
                        user.getNome():userLocalizado.getNome())
                .Id(userLocalizado.getId())
                .build();
    }
    public  void  atualizarUsuarioPorId(Integer Id, usuario user )
    {
        usuario userLocalizado = repository.findById(Id).orElseThrow(
                ()-> new RuntimeException("Id não encontrado.")
        );
        //se user tiver dados novos, atualiza. se nao, mantem o que vem do entity
        usuario userAtualizado = usuario.builder()
                .email(user.getEmail() !=null ?
                        user.getEmail():userLocalizado.getEmail())

                .nome(user.getNome() !=null ?
                        user.getNome():userLocalizado.getNome())
                .Id(userLocalizado.getId())
                .build();
    }
}
