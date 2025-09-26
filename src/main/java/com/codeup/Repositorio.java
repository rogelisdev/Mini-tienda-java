package com.codeup;


import java.sql.SQLException;
import java.util.List;

public interface Repositorio<T> {
    void crear(T t) throws SQLException;


    T buscarPorId(int id);
    List<T> listar();
    void actualizar(T t);
    void eliminar(int id);
}


