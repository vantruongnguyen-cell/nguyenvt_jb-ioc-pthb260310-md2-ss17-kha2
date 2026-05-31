package presentation;

import model.TaskManagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManagement tm = new TaskManagement();
        Scanner sc = new Scanner(System.in);
        String choice = "";

        while (!choice.equals("0")) {
            System.out.println("\n===== TO-DO LIST MENU =====");
            System.out.println("1. Thêm công việc | 2. Liệt kê | 3. Cập nhật trạng thái");
            System.out.println("4. Xóa công việc  | 5. Tìm kiếm | 6. Thống kê | 0. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Tên công việc: "); String name = sc.nextLine();
                        if(name.isEmpty()) throw new Exception("Không được để trống tên!");
                        System.out.print("Trạng thái (1-Chưa xong, 2-Xong): ");
                        String st = sc.nextLine().equals("2") ? "đã hoàn thành" : "chưa hoàn thành";
                        tm.addTask(name, st);
                        break;
                    case "2": tm.listTasks(); break;
                    case "3":
                        System.out.print("ID cần cập nhật: "); int idU = Integer.parseInt(sc.nextLine());
                        System.out.print("Trạng thái mới (1-Chưa xong, 2-Xong): ");
                        String stU = sc.nextLine().equals("2") ? "đã hoàn thành" : "chưa hoàn thành";
                        tm.updateTaskStatus(idU, stU);
                        break;
                    case "4":
                        System.out.print("ID cần xóa: "); int idD = Integer.parseInt(sc.nextLine());
                        tm.deleteTask(idD);
                        break;
                    case "5":
                        System.out.print("Nhập tên tìm kiếm: "); String sName = sc.nextLine();
                        tm.searchTaskByName(sName);
                        break;
                    case "6": tm.taskStatistics(); break;
                }
            } catch (Exception e) {
                System.err.println("Lỗi: " + e.getMessage());
            }
        }
    }
}
