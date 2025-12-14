package com.example.finalProject.services.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.finalProject.model.Order;
import com.example.finalProject.model.OrderTotal;
import com.example.finalProject.services.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
    private Map<Long, Order> orderDB = new HashMap();
    private Long id = 1L;


    public OrderServiceImpl(){}

    @Override
    public List<Order> getAllOrders() {
        return new ArrayList<>(this.orderDB.values());
    }
    @Override
    public Optional<Order> getOrderById(Long id) {
       return Optional.ofNullable((Order)this.orderDB.get(id));
    }
    @Override
    public Order addOrder(Order order) {
      if (order.getId() == null) {
                order.setId(this.id);
                this.id++;
            }


       this.orderDB.put(order.getId(), order);
       return order;
    }
    @Override
    public Order updateOrder(Long id, Order order) {
        Order existingOrder = (Order)this.orderDB.get(id);

        if(existingOrder == null){
            return null;
        }  else {
           if (order.getOrderName() != null  && !Objects.equals(existingOrder.getOrderName(), order.getOrderName())) {
                existingOrder.setOrderName(order.getOrderName());
            }


            if (order.getPrice() > 0 && Double.compare(existingOrder.getPrice(), order.getPrice()) != 0) {
                existingOrder.setPrice(order.getPrice());
            }

            if(order.getDiscounted() != null && !Objects.equals(existingOrder.getDiscounted(), order.getDiscounted())){
                existingOrder.setDiscounted(order.getDiscounted());
            }

        }

        return existingOrder;
    }
    @Override
    public OrderTotal totalOrder() {
       Double originalTotal = this.orderDB.values().stream()
              .mapToDouble(Order::getPrice).sum();

       Double discountedTotal = this.orderDB.values().stream()
              .mapToDouble(order -> order.getDiscounted() ? order.getPrice() * 0.95 : order.getPrice()).sum();
        
        return new OrderTotal(originalTotal, discountedTotal);
    }
    @Override
    public Boolean deletedOrder(Long id) {
        Order order = (Order)this.orderDB.get(id);

        if(order != null){
            this.orderDB.remove(id);
            return true;
        } else {
            return false;
        }
    }

   
}
