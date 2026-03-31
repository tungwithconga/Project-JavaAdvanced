package dao;

import model.ServiceItem;
import java.util.List;

public interface ServiceItemDAO {
    List<ServiceItem> findAll();
    ServiceItem findById(int id);
    void insert(ServiceItem s);
    void update(ServiceItem s);
    void delete(int id);
}