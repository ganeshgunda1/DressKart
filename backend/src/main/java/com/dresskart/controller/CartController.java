package com.dresskart.controller;
import com.dresskart.model.*; import com.dresskart.repo.*;
import org.springframework.http.*; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/cart")
public class CartController {
 private final CartRepository carts; private final ProductRepository products; private final UserRepository users;
 public CartController(CartRepository c,ProductRepository p,UserRepository u){carts=c;products=p;users=u;}
 @GetMapping public List<CartItem> get(Authentication a){return carts.findByUserEmail(a.getName());}
 public record AddRequest(Long productId,int quantity){}
 @PostMapping public ResponseEntity<?> add(@RequestBody AddRequest r,Authentication a){
  if(r.quantity()<1)return ResponseEntity.badRequest().body(Map.of("message","Quantity must be positive"));
  User u=users.findByEmail(a.getName()).orElseThrow(); Product p=products.findById(r.productId()).orElseThrow();
  CartItem i=carts.findByUserEmailAndProductId(a.getName(),p.getId()).orElseGet(CartItem::new);
  i.setUser(u);i.setProduct(p);i.setQuantity(i.getQuantity()+r.quantity());return ResponseEntity.ok(carts.save(i));
 }
 @DeleteMapping("/{id}") public void remove(@PathVariable Long id,Authentication a){carts.findById(id).filter(i->i.getUser().getEmail().equals(a.getName())).ifPresent(carts::delete);}
}