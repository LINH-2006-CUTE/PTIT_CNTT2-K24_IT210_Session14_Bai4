package spring_boot.session14_it210_bai4.service;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_boot.session14_it210_bai4.model.Order;
import spring_boot.session14_it210_bai4.model.Product;

import java.time.LocalDateTime;

@Service
public class CartService {
    @Autowired
    private SessionFactory sessionFactory;

    public void reserveProduct(Long productId, Integer qty) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try {
            Product product = session.find(Product.class, productId);
            if (product.getStock() < qty) throw new Exception("Không đủ hàng!");
            product.setStock(product.getStock() - qty);
            session.merge(product);
            Order order = new Order();
            order.setProductId(productId);
            order.setQuantity(qty);
            order.setStatus("PENDING");
            order.setCreatedAt(LocalDateTime.now());
            session.persist(order);

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}