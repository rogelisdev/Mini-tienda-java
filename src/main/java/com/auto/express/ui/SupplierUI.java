package com.auto.express.ui;

import com.auto.express.DAO.impl.SupplierDAOImpl;
import com.auto.express.model.Supplier;
import com.auto.express.service.impl.SupplierServiceImpl;
import com.auto.express.util.impl.SupplierValidationImpl;

import javax.swing.*;
import java.awt.*;

public class SupplierUI {

    public void add(){
        SupplierValidationImpl validation = new SupplierValidationImpl();
        SupplierDAOImpl dao = new SupplierDAOImpl();
        SupplierServiceImpl service = new SupplierServiceImpl(validation, dao);

       try {
           String ruc = JOptionPane.showInputDialog("Ingrese RUC del proveedor: ");
           if (ruc == null || ruc.trim().isEmpty()) {
               JOptionPane.showMessageDialog(null, "Operación cancelada", "Advertencia", JOptionPane.WARNING_MESSAGE);
               return;
           }
           String companyName = JOptionPane.showInputDialog("Ingrese nombre de la empresa: ");
           if (companyName == null || companyName.trim().isEmpty()) {
               JOptionPane.showMessageDialog(null, "Operación cancelada", "Advertencia", JOptionPane.WARNING_MESSAGE);
               return;
           }

           String phoneNumber = JOptionPane.showInputDialog("Ingrese número de teléfono: ");
           if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
               JOptionPane.showMessageDialog(null, "Operación cancelada", "Advertencia", JOptionPane.WARNING_MESSAGE);
               return;
           }
           String availableInput = JOptionPane.showInputDialog("¿Está disponible el proveedor? (sí/no): ", "sí");
           if (availableInput == null) {
               JOptionPane.showMessageDialog(null, "Operación cancelada", "Advertencia", JOptionPane.WARNING_MESSAGE);
               return;
           }
           boolean available = availableInput.trim().equalsIgnoreCase("sí") || availableInput.trim().equalsIgnoreCase("si");

           Supplier supplier = new Supplier(ruc,companyName,phoneNumber,available);
           JOptionPane.showMessageDialog(null, "Registrando proveedor: " + supplier);
           service.register(supplier);
           JOptionPane.showMessageDialog(null, "Proveedor agregardo");

       } catch (HeadlessException e) {
           throw new RuntimeException(e);
       }


    }
}
