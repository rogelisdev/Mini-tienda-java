package com.auto.express.service.impl;

import com.auto.express.DAO.impl.ProductDAOImpl;
import com.auto.express.exception.ProductException;
import com.auto.express.model.Product;
import com.auto.express.service.ProductService;
import com.auto.express.util.ProductValidation;
import com.auto.express.util.impl.ProductValidationImpl;

import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final ProductValidationImpl validation;
    private final ProductDAOImpl dao;

    public ProductServiceImpl(ProductValidationImpl validation, ProductDAOImpl dao) {
        this.validation = validation;
        this.dao = dao;
    }

    @Override
    public void registerProduct(Product product) {
        if (product == null) {
            throw new ProductException("El producto no puede ser nulo");
        }
        if (!validation.isValidCode(product.getCode())) {
            throw new ProductException("Código inválido: no puede estar vacío");
        }
        if (!validation.isValidName(product.getName())) {
            throw new ProductException("Nombre inválido: no puede estar vacío");
        }
        if (!validation.isValidDescr(product.getDescription())) {
            throw new ProductException("Descripción inválida: no puede estar vacía");
        }
        if (!validation.isValidStock(product.getStock())) {
            throw new ProductException("Stock no puede ser menor o igual a 0");
        }
        if (!validation.isValidPrice(product.getPrice())) {
            throw new ProductException("Precio no puede ser menor o igual a 0");
        }

        dao.add(product);
    }

    @Override
    public Product findProductById(int id) {
        if (id <= 0) {
            throw new ProductException("ID inválido: debe ser mayor que 0");
        }

        Product product = dao.findById(id);
        if (product == null) {
            throw new ProductException("Producto con ID " + id + " no encontrado");
        }
        return product;
    }

    @Override
    public void updateProduct(Product product) {
        if (product == null) {
            throw new ProductException("El producto no puede ser nulo");
        }
        if (product.getId() <= 0) {
            throw new ProductException("ID inválido: debe ser mayor que 0");
        }
        if (!validation.isValidCode(product.getCode())) {
            throw new ProductException("Código inválido: no puede estar vacío");
        }
        if (!validation.isValidName(product.getName())) {
            throw new ProductException("Nombre inválido: no puede estar vacío");
        }
        if (!validation.isValidDescr(product.getDescription())) {
            throw new ProductException("Descripción inválida: no puede estar vacía");
        }
        if (!validation.isValidStock(product.getStock())) {
            throw new ProductException("Stock no puede ser menor o igual a 0");
        }
        if (!validation.isValidPrice(product.getPrice())) {
            throw new ProductException("Precio no puede ser menor o igual a 0");
        }

        Product existingProduct = dao.findById(product.getId());
        if (existingProduct == null) {
            throw new ProductException("Producto con ID " + product.getId() + " no existe");
        }
        dao.updateProduct(product);
    }

    @Override
    public void deleteProduct(int id) {
        if (id <= 0) {
            throw new ProductException("ID inválido: debe ser mayor que 0");
        }

        Product existingProduct = dao.findById(id);
        if (existingProduct == null) {
            throw new ProductException("Producto con ID " + id + " no existe");
        }
        dao.deleteProduct(id);
    }

    @Override
    public List<Product> allProducts() {
        return dao.listProduct();
    }
}

