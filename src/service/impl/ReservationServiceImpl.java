package service.impl;

import dao.impl.PCDAOImpl;
import dao.impl.ReservationDAOImpl;
import model.PC;
import model.Reservation;
import service.ReservationService;
import utils.ConsoleUtils;
import utils.InputUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class ReservationServiceImpl implements ReservationService {
    private ReservationDAOImpl reservationDAO = new ReservationDAOImpl();
    private PCDAOImpl pcDAO = new PCDAOImpl();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void bookPC(int userId) {
        List<PC> pcs = pcDAO.findAll();
        ConsoleUtils.printHeader("DANH SÁCH PC");
        ConsoleUtils.printRow("ID", "Tên", "Loại", "Giá/giờ", "Trạng thái");
        ConsoleUtils.printLine();
        for (PC pc : pcs) {
            ConsoleUtils.printRow(
                    String.valueOf(pc.getId()),
                    pc.getName(),
                    pc.getType(),
                    String.format("%.0f", pc.getPricePerHour()),
                    pc.getStatus()
            );
        }

        int pcId = InputUtils.readInt("Nhập ID PC muốn đặt: ");

        LocalDateTime startTime;
        LocalDateTime endTime;
        LocalDateTime now = LocalDateTime.now();
        while (true) {
            startTime = InputUtils.readDateTime("Nhập thời gian bắt đầu (yyyy-MM-dd HH:mm): ");
            endTime = InputUtils.readDateTime("Nhập thời gian kết thúc (yyyy-MM-dd HH:mm): ");

            if (startTime.isBefore(now)) {
                System.out.println("Lỗi: Không thể đặt lịch lùi về quá khứ. Vui lòng nhập lại!");
                continue;
            }
            if (endTime.isBefore(startTime)) {
                System.out.println("Lỗi: Thời gian kết thúc phải sau thời gian bắt đầu. Vui lòng nhập lại!");
                continue;
            }
            break;
        }

        Reservation r = new Reservation();
        r.setUserId(userId);
        r.setPcId(pcId);
        r.setStartTime(startTime);
        r.setEndTime(endTime);
        r.setStatus("PENDING");

        reservationDAO.insert(r);
        System.out.println("Đặt máy thành công, trạng thái: PENDING");
    }

    @Override
    public void showPending() {
        List<Reservation> reservations = reservationDAO.findPending();
        ConsoleUtils.printHeader("YÊU CẦU ĐẶT MÁY - PENDING");
        ConsoleUtils.printRow("ID", "UserID", "PCID", "Bắt đầu", "Kết thúc", "Trạng thái");
        ConsoleUtils.printLine();
        for (Reservation r : reservations) {
            ConsoleUtils.printRow(
                    String.valueOf(r.getId()),
                    String.valueOf(r.getUserId()),
                    String.valueOf(r.getPcId()),
                    r.getStartTime().toString(),
                    r.getEndTime().toString(),
                    r.getStatus()
            );
        }
    }
    @Override
    public void updateStatus() {
        int reservationId = InputUtils.readInt("Nhập ID yêu cầu đặt máy cần cập nhật: ");
        System.out.println("Chọn trạng thái mới:");
        System.out.println("1. CONFIRMED");
        System.out.println("2. DENIED");
        System.out.println("3. DONE");
        int choice = InputUtils.readInt("Lựa chọn: ");

        String newStatus = null;
        switch (choice) {
            case 1: newStatus = "CONFIRMED"; break;
            case 2: newStatus = "DENIED"; break;
            case 3: newStatus = "DONE"; break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
                return;
        }

        reservationDAO.updateStatus(reservationId, newStatus);
        System.out.println("Đã cập nhật trạng thái yêu cầu #" + reservationId + " thành " + newStatus);
    }



}
