package com.ays.Controller;

import java.util.Optional;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ays.Dto.DtoOrder;
import com.ays.Services.IOrderService;

@Controller
@RequestMapping("/rest/api/ays/order")
public class OrderController {

    @Autowired
    private IOrderService orderService;


     @GetMapping("/{id}")
    public ResponseEntity<DtoOrder> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

     @GetMapping("/user/{userId}")
    public ResponseEntity<List<DtoOrder>> getOrdersByUserId(@PathVariable Long userId) {
        List<DtoOrder> orders = orderService.findByUserId(userId);
        return ResponseEntity.ok(orders);
    }
   
  @PostMapping("/createOrder")
    public ResponseEntity<DtoOrder> createOrder(@RequestBody DtoOrder dtoOrder) {
        DtoOrder savedOrder = orderService.save(dtoOrder);
        return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
    }
   
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
