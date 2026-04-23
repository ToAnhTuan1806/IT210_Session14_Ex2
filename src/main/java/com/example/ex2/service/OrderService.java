package com.example.ex2.service;

import com.example.ex2.model.entity.Order;
import com.example.ex2.model.entity.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private SessionFactory sessionFactory;

    public void cancelOrder(Long orderId) {
        Session session = sessionFactory.openSession();
        Transaction tx=null;
        try {
            tx = session.beginTransaction();
            //1. lay order
            Order order = session.get(Order.class, orderId);
            if(order==null){
                throw new RuntimeException("don hang khong ton tai");
            }

            //2. huy don
            order.setStatus("CANCELED");
            session.update(order);

            //3. hoan kho
            Product product= session.get(Product.class, order.getProductId());
            if(product==null){
                throw new RuntimeException("don hang khong ton tai");
            }

            product.setStock(product.getStock()+order.getQuantity());
            session.update(product);
            tx.commit();
        } catch (Exception e) {
            if(tx!=null){
                tx.rollback();
                System.out.println("loi: "+e.getMessage());
            }
        }finally {
            session.close();
        }
    }
}
