package com.auto.express.service.impl;

import com.auto.express.DAO.impl.SupplierDAOImpl;
import com.auto.express.exception.SupplierException;
import com.auto.express.model.Supplier;
import com.auto.express.service.SupplierService;
import com.auto.express.util.impl.SupplierValidationImpl;

import java.util.List;

public class SupplierServiceImpl implements SupplierService {
    private final SupplierValidationImpl validation;
    private final SupplierDAOImpl dao;

    public SupplierServiceImpl(SupplierValidationImpl validation, SupplierDAOImpl dao){
        this.validation = validation;
        this.dao = dao;
    }

    @Override
    public void register(Supplier supplier) {
       if(supplier == null){
           throw new SupplierException("Supplier no puede ser nulo");
       }
        // Validar los campos del supplier
        if (!validation.isValidRuc(supplier.getRuc())) {
            throw new SupplierException("El RUC no es válido debe contener 11 digitos");
        }
        if (!validation.isValidCompanyName(supplier.getCompanyName())) {
            throw new SupplierException("El nombre de la empresa no es válido");
        }
        if (!validation.isValidPhonenumber(supplier.getPhoneNumber())) {
            throw new SupplierException("El número de teléfono no es válido");
        }
        if (!validation.isValidAvailable()) {
            throw new SupplierException("El estado de disponibilidad no es válido");
        }

        // Registrar el supplier en la base de datos
        try {
            dao.add(supplier);
        } catch (Exception e) {
            throw new SupplierException("Error al registrar el supplier: " + e.getMessage());
        }
    }

    @Override
    public Supplier findById(int id) {
        // Validar que el ID sea positivo
        if (id <= 0) {
            throw new SupplierException("El ID debe ser mayor a 0");
        }

        // Buscar el supplier en la base de datos
        Supplier supplier = dao.findById(id);
        if (supplier == null) {
            throw new SupplierException("No se encontró un supplier con ID: " + id);
        }
        return supplier;
    }

    @Override
    public void update(Supplier supplier) {
// Validar que el supplier no sea nulo
        if (supplier == null) {
            throw new SupplierException("El supplier no puede ser nulo");
        }

        // Validar que el supplier exista
        if (dao.findById(supplier.getId()) == null) {
            throw new SupplierException("No se encontró un supplier con ID: " + supplier.getId());
        }

        // Validar los campos del supplier
        if (!validation.isValidRuc(supplier.getRuc())) {
            throw new SupplierException("El RUC no es válido");
        }
        if (!validation.isValidCompanyName(supplier.getCompanyName())) {
            throw new SupplierException("El nombre de la empresa no es válido");
        }
        if (!validation.isValidPhonenumber(supplier.getPhoneNumber())) {
            throw new SupplierException("El número de teléfono no es válido");
        }
        if (!validation.isValidAvailable()) {
            throw new SupplierException("El estado de disponibilidad no es válido");
        }

        // Actualizar el supplier en la base de datos
        try {
            dao.updateSupplier(supplier);
        } catch (Exception e) {
            throw new SupplierException("Error al actualizar el supplier: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        // Validar que el ID sea positivo
        if (id <= 0) {
            throw new SupplierException("El ID debe ser mayor a 0");
        }

        // Verificar que el supplier exista
        if (dao.findById(id) == null) {
            throw new SupplierException("No se encontró un supplier con ID: " + id);
        }

        // Eliminar el supplier de la base de datos
        try {
            dao.deleteSupplier(id);
        } catch (Exception e) {
            throw new SupplierException("Error al eliminar el supplier: " + e.getMessage());
        }
    }

    @Override
    public List<Supplier> all() {
        // Obtener todos los suppliers de la base de datos
        try {
            return dao.ListProducts();
        } catch (Exception e) {
            throw new SupplierException("Error al obtener la lista de suppliers: " + e.getMessage());
        }
    }
}
