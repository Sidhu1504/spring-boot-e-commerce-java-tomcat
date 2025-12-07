package com.jtspringproject.JtSpringProject.services;

import com.jtspringproject.JtSpringProject.dao.cartDao;
import com.jtspringproject.JtSpringProject.models.Cart;
import com.jtspringproject.JtSpringProject.models.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class cartService {

    @Autowired
    private cartDao cartDao;

    @Autowired
    private productDao productDao;

    public Cart getCartByUser(User user) {
        return cartDao.findByUser(user);
    }

    public void saveCart(Cart cart) {
        cartDao.save(cart);
    }

    public void addProductToCart(int cartId, int productId) {

        Cart cart = cartDao.findById(cartId);
        Product product = productDao.getProductById(productId);

        cart.getProducts().add(product);

        cartDao.save(cart);
    }

    public void removeProduct(int cartId, int productId) {

        Cart cart = cartDao.findById(cartId);

        cart.getProducts()
            .removeIf(p -> p.getProduct_id() == productId);

        cartDao.save(cart);
    }
}

