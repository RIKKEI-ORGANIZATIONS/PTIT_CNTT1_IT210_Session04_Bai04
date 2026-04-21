package com.restaurant.bai4.controller;

import com.restaurant.bai4.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller("controllerBai4")
public class RestaurantController {

    private final OrderService orderService;

    @Autowired
    public RestaurantController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/bai4/orders")
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/bai4/orders/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id) {
        return "Chi tiết đơn hàng số " + id;
    }

    @PostMapping("/bai4/orders")
    @ResponseBody
    public String createOrder() {
        return "Them don hang moi thanh cong";
    }

    @GetMapping("/bai4/menu")
    @ResponseBody
    public String getMenu(@RequestParam(value = "category", required = false, defaultValue = "chay") String category) {
        return "Danh sach thuc don cho loai: " + category;
    }

    @GetMapping("/bai4/products")
    public String getProducts(@RequestParam("category") String category, @RequestParam("limit") int limit, ModelMap model) {
        model.addAttribute("category", category).addAttribute("limit", limit).addAttribute("message", "Tìm kiếm thành công");
        return "productList";
    }
}