package com.mycompany.nubulamusicwebaplication.service;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

import com.mycompany.nubulamusicwebaplication.models.Usuario;
import java.time.LocalDate;
import java.util.List;


public interface IUsuarioService {

    void registrar(String nombre,
            String correo,
            String contrasenia,
            String pseudonimo,
            String estado,
            String cuenta,
            LocalDate fechaNacimiento,
            boolean terminosAceptados);

    Usuario autenticar(String correo, String contrasenia);

    Usuario buscarPorId(Long id);

    Usuario buscarPorCorreo(String correo);

    List<Usuario> listarTodos();

    void actualizarUsuario(Usuario usuario);

    void eliminarUsuario(Long id);
    
    List<Usuario> listarTop(int limit);
    
    List<Usuario> listarPaginado(int pagina, int skip);
    
    Long contarUsuarios();
}
