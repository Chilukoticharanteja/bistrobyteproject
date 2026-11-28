package com.klu.springmvc.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.springmvc.model.Order;
import com.klu.springmvc.repo.OrderRepository;

@Service
public class OrderService {

    @Autowired
    OrderRepository repo;

    // 1. Place Order
    public Object placeOrderService(Order o1) {

        Map<String, Object> response = new HashMap<>();

        try {

            // Print values received from Swagger
            System.out.println("User ID: " + o1.getUserId());
            System.out.println("Menu Item ID: " + o1.getMenuItemId());
            System.out.println("Quantity: " + o1.getQuantity());
            System.out.println("Unit Price: " + o1.getUnitPrice());

            // Validate User ID
            if (o1.getUserId() == null) {
                response.put("code", 400);
                response.put("message", "User ID is missing");
                return response;
            }

            // Validate Menu Item ID
            if (o1.getMenuItemId() == null) {
                response.put("code", 400);
                response.put("message", "Menu Item ID is missing");
                return response;
            }

            // Validate Quantity
            if (o1.getQuantity() == null || o1.getQuantity() <= 0) {
                response.put("code", 400);
                response.put("message", "Invalid Quantity");
                return response;
            }

            // Validate Unit Price
            if (o1.getUnitPrice() == null
                    || !Double.isFinite(o1.getUnitPrice())
                    || o1.getUnitPrice() < 0) {

                response.put("code", 400);
                response.put("message", "Invalid Unit Price");
                return response;
            }

            // Calculate Total Price
            o1.setTotalPrice(
                    o1.getQuantity() * o1.getUnitPrice()
            );

            // Set Order Status
            o1.setStatus("PLACED");

            // Set Current Date and Time
            o1.setCreatedAt(LocalDateTime.now());

            // Generate ID automatically for new order
            o1.setId(null);

            // Save Order
            Order order = repo.save(o1);

            response.put("code", 200);
            response.put("message", "Order Placed Successfully");
            response.put("data", order);

            return response;

        } catch (Exception e) {

            e.printStackTrace();

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }

    // 2. Get All Orders
    public Object getAllOrdersService() {

        Map<String, Object> response = new HashMap<>();

        try {

            response.put("code", 200);
            response.put("message", "Orders Fetched Successfully");
            response.put("data", repo.findAll());

            return response;

        } catch (Exception e) {

            e.printStackTrace();

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }

    // 3. Get Order By ID
    public Object getOrderByIdService(Long id) {

        Map<String, Object> response = new HashMap<>();

        try {

            Order order = repo.findById(id).orElse(null);

            if (order != null) {

                response.put("code", 200);
                response.put("message", "Order Found");
                response.put("data", order);

            } else {

                response.put("code", 404);
                response.put("message", "Order Not Found");
            }

            return response;

        } catch (Exception e) {

            e.printStackTrace();

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }

    // 4. Get Orders By User ID
    public Object getOrdersByUserIdService(Long userId) {

        Map<String, Object> response = new HashMap<>();

        try {

            response.put("code", 200);
            response.put("message", "User Orders Fetched Successfully");
            response.put("data", repo.findByUserId(userId));

            return response;

        } catch (Exception e) {

            e.printStackTrace();

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }

    // 5. Update Order Status
    public Object updateOrderStatusService(Long id, String status) {

        Map<String, Object> response = new HashMap<>();

        try {

            Order order = repo.findById(id).orElse(null);

            if (order != null) {

                if (status == null || status.isBlank()) {

                    response.put("code", 400);
                    response.put("message", "Invalid Order Status");
                    return response;
                }

                order.setStatus(status);

                repo.save(order);

                response.put("code", 200);
                response.put("message", "Order Status Updated Successfully");

            } else {

                response.put("code", 404);
                response.put("message", "Order Not Found");
            }

            return response;

        } catch (Exception e) {

            e.printStackTrace();

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }

    // 6. Delete Order
    public Object deleteOrderService(Long id) {

        Map<String, Object> response = new HashMap<>();

        try {

            Order order = repo.findById(id).orElse(null);

            if (order != null) {

                repo.deleteById(id);

                response.put("code", 200);
                response.put("message", "Order Deleted Successfully");

            } else {

                response.put("code", 404);
                response.put("message", "Order Not Found");
            }

            return response;

        } catch (Exception e) {

            e.printStackTrace();

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }
}