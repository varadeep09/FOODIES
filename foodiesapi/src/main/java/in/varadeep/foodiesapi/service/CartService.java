package in.varadeep.foodiesapi.service;

import in.varadeep.foodiesapi.io.CartRequest;
import in.varadeep.foodiesapi.io.CartResponse;

public interface CartService {
   CartResponse addToCart(CartRequest request);

   CartResponse getCart();

   void clearCart();

   CartResponse removeFromCart(CartRequest cartRequest);
}
