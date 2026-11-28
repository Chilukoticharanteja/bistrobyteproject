package com.klu.springmvc;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klu.springmvc.model.Order;
import com.klu.springmvc.service.OrderService;

import org.springframework.web.bind.annotation.RequestBody;
@RestController
@RequestMapping("/order")
public class OrderController {
	
	
	@Autowired
    OrderService service;

	
	@GetMapping("/sub")
    public String add(@RequestParam("a") int a, @RequestParam("b") int b) 
    {
        int result = a - b;
        return "MS 2.2 - Subtraction = " + result;
    }
	
	// Place Order
    @PostMapping("/place")
    public Object placeOrder(@org.springframework.web.bind.annotation.RequestBody Order o1) {

        return service.placeOrderService(o1);
    }

    // Get All Orders
    @GetMapping("/all")
    public Object getAllOrders() {

        return service.getAllOrdersService();
    }

    // Get Order By ID
    @GetMapping("/{id}")
    public Object getOrderById(@PathVariable Long id) {

        return service.getOrderByIdService(id);
    }

    // Get Orders By User ID
    @GetMapping("/user/{userId}")
    public Object getOrdersByUserId(@PathVariable Long userId) {

        return service.getOrdersByUserIdService(userId);
    }

    // Update Order Status
    @PutMapping("/status/{id}")
    public Object updateOrderStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return service.updateOrderStatusService(id, status);
    }

    // Delete Order
    @DeleteMapping("/delete/{id}")
    public Object deleteOrder(@PathVariable Long id) {

        return service.deleteOrderService(id);
    }


}
