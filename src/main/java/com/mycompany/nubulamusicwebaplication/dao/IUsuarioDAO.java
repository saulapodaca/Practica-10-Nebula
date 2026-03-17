package com.mycompany.nubulamusicwebaplication.dao;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

import com.mycompany.nubulamusicwebaplication.models.Usuario;
import java.util.List;


public interface IUsuarioDAO {

    void guardar(Usuario usuario);

    Usuario buscarPorId(Long id);

    Usuario buscarPorCorreo(String correo);

    Usuario buscarPorCorreoYContrasenia(String correo, String contrasenia);

    Usuario buscarPorPseudonimo(String pseudonimo);

    List<Usuario> listarTodos();

    void actualizar(Usuario usuario);

    void eliminar(Long id);
    
    List<Usuario> listarTop(int limit);
    
    List<Usuario> listarPaginado(int pagina, int skip);
    
    Long contarUsuarios();
}