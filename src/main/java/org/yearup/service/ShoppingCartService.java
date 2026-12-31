package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        // load the user's cart rows, look up each product, and build the ShoppingCart
        // for each loop takes one row at a time. Row has productId , make item, look up product set quantity and add item to cart

        ShoppingCart cart = new ShoppingCart();
        var rows = shoppingCartRepository.findByUserId(userId);
        for (CartItem row : rows){
            ShoppingCartItem item = new ShoppingCartItem();
            item.setProduct(productService.getById(row.getProductId()));
            item.setQuantity(row.getQuantity());
            cart.add(item);
        }
        return cart;
    }

    // add additional methods here
    // check first if user already has product, if not make new cartItem, set userId,productId,quantity 1
    // If item alredy exists it has cartItemId and quantity is +1

    public ShoppingCart addProduct(int userId, int productId){
        CartItem item = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (item == null)
        {
            item = new CartItem();
            item.setUserId(userId);
            item.setProductId(productId);
            item.setQuantity(1);
        }
        if (item.getQuantity() > 0 && item.getCartItemId() !=0){
            item.setQuantity(item.getQuantity() + 1);
        }

    shoppingCartRepository.save(item);
    return getByUserId(userId);
}

//Clear cart deletes all cart rows for this user and returns empty cart
    @Transactional
    public ShoppingCart clearCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);
        return getByUserId(userId);
    }

    // find item in user cart. If quantity ia 0 delete item. Other quantity sets exact number and saves.

    public ShoppingCart updateQuantity(int userId, int productId, int quantity)
    {
        CartItem item = shoppingCartRepository.findByUserIdAndProductId(userId, productId);
        if(item != null){
            if(quantity == 0)

            {
                shoppingCartRepository.delete(item);
            }
            if (quantity != 0)
            {
                item.setQuantity(quantity);
                shoppingCartRepository.save(item);
            }
        }
        return getByUserId(userId);
    }



    }