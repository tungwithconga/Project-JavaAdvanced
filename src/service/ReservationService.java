package service;

public interface ReservationService {
    void bookPC(int userId);
    void showPending();
    void updateStatus();

}
