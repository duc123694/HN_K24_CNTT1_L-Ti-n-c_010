package ra.presentation;

import ra.business.TeamBusiness;
import ra.entity.Team;

import java.util.Scanner;

public class TeamManagement {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TeamBusiness business = TeamBusiness.getInstance();
        while (true){
            System.out.println("\nQuản lý đội thi kéo co");
            System.out.println("1.Hiển thị danh sách");
            System.out.println("2.Thêm đội thi mới");
            System.out.println("3.Cập nhật thông tin theo mã đội");
            System.out.println("4.Xóa đội");
            System.out.println("5.Tìm kiếm đội theo tên");
            System.out.println("6.Tìm kiếm ứng cử viên vô địch dựa trên cân nặng trung bình");
            System.out.println("7.Sắp xếp danh sách đội thi giảm dần theo cân nặng");
            System.out.println("8.Thoát");
            System.out.print("Mời lựa chọn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice){
                case 1:
                    business.displayAll();
                    break;
                case 2:
                    while (true){
                        Team team = new Team();
                        team.inputData(scanner);
                        business.addStudent(team);
                        System.out.println("Thêm tiếp(y/n):");
                        if(!scanner.nextLine().equalsIgnoreCase("y")) break;
                    }
                    break;
                case 3:
                    System.out.println("Nhập id: ");
                    business.updateStudent(scanner,scanner.nextLine());
                    break;
                case 4:
                    System.out.println("Mời bạn nhập id muốn xóa: ");
                    business.deleteStudent(scanner,scanner.nextLine());
                    break;
                case 5:
                    System.out.println("Nhập tên cần tìm: ");
                    business.searchByName(scanner.nextLine());
                    break;
                case 6:
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Lựa chọn ko hợp lệ");
            }
        }

    }
}
