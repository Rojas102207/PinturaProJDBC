package com.pinturapro.main;

import com.pinturapro.dao.ServicioDAO;
import com.pinturapro.model.Servicio;

public class Principal {

    public static void main(String[] args) {
        ServicioDAO dao = new ServicioDAO();
        dao.insertarServicio(new Servicio("Pintura Interior", "Servicio residencial", 300000));
        dao.listarServicios().forEach(s -> System.out.println(s.getNombre()));
    }
}
