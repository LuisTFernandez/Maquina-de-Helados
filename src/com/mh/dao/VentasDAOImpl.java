/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mh.dao;

import com.mh.biz.Venta;
import com.mh.utils.Configuration;

import java.sql.*;

public class VentasDAOImpl implements VentasDAO, AutoCloseable {

    static {
        try {
            Class.forName(Configuration.DRIVER);
        } catch (ClassNotFoundException cn) {
            cn.printStackTrace();
            System.exit(1);
        }
    }

    Connection con = null;

    public VentasDAOImpl() throws SQLException {
        try {
            con = DriverManager.getConnection(Configuration.URL);
        } catch (SQLException ex) {
            throw ex;
        }
    }

    @Override
    public boolean insertVenta(Venta v) throws Exception {
        boolean correcto = false;

        String sql = "insert into venta values(DATETIME('now'),?,?,?,?,?);";

        try (PreparedStatement stm = con.prepareStatement(sql);) {

            stm.setString(1, v.getPosicion());
            stm.setString(2, v.getNombre());
            stm.setDouble(3, v.getPrecio());
            stm.setString(4, v.getTipo());
            stm.setInt(5, v.getCantidad());
            stm.executeUpdate();

        } catch (SQLException e) {
            throw e;
        }

        return correcto = true;

    }

    @Override
    public void close() throws Exception {
        con.close();
    }

}
