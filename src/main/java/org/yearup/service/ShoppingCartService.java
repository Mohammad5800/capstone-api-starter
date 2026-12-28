package org.yearup.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService
{
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(
            ShoppingCartRepository shoppingCartRepository,
            ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        ShoppingCart cart = new ShoppingCart();

        List<CartItem> cartItems =
                shoppingCartRepository.findByUserId(userId);

        for (CartItem cartItem : cartItems)
        {
            Product product =
                    productService.getById(cartItem.getProductId());

            if (product != null)
            {
                ShoppingCartItem item = new ShoppingCartItem();

                item.setProduct(product);
                item.setQuantity(cartItem.getQuantity());

                cart.add(item);
            }
        }

        return cart;
    }

    public ShoppingCart addProduct(int userId, int productId)
    {
        Product product = productService.getById(productId);

        if (product == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found"
            );
        }

        CartItem cartItem =
                shoppingCartRepository.findByUserIdAndProductId(
                        userId, productId
                );

        if (cartItem == null)
        {
            cartItem = new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(productId);
            cartItem.setQuantity(1);
        }
        else
        {
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        }

        shoppingCartRepository.save(cartItem);

        return getByUserId(userId);
    }

    public ShoppingCart updateQuantity(
            int userId,
            int productId,
            int quantity)
    {
        CartItem cartItem =
                shoppingCartRepository.findByUserIdAndProductId(
                        userId, productId
                );

        if (cartItem == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product is not in the cart"
            );
        }

        if (quantity < 1)
        {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity must be at least 1"
            );
        }

        cartItem.setQuantity(quantity);

        shoppingCartRepository.save(cartItem);

        return getByUserId(userId);
    }

    @Transactional
    public ShoppingCart clearCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);

        return getByUserId(userId);
    }
}