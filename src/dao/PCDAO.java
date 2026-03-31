package dao;
import model.PC;
import java.util.List;

public interface PCDAO {
    List<PC> findAll();
    PC findById(int id);
    void insert(PC pc);
    void update(PC pc);
    void delete(int id);
}