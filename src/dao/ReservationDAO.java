package dao;
import model.Reservation;
import java.util.List;

public interface ReservationDAO {
    void insert(Reservation r);
    List<Reservation> findPending();
    void updateStatus(int id, String status);
}

