package ra.business;

import ra.entity.Team;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class TeamBusiness {
    private static TeamBusiness instance;
    private List<Team> teamList;
    private TeamBusiness(){
        teamList = new ArrayList<>();
    }
    public static TeamBusiness getInstance(){
        if(instance == null){
            instance = new TeamBusiness();
        }
        return instance;
    }
    //hien thi
    public void displayAll(){
        if(teamList.isEmpty()){
            System.out.print("Danh sách rỗng");
        }
        teamList.forEach(Team::displayData);
    }
    //Thêm sinh viên
    public  void addStudent(Team team){
        boolean exist = teamList.stream().anyMatch(t -> t.getTeamId().equals(team.getTeamId()));
        if(exist){
            System.out.println("Mã id bị trùng");
        }else {
            teamList.add(team);
        }
    }
    //Tạo tìm kiếm theo id
    public Optional<Team>findById(String id){
        return teamList.stream().filter(u-> u.equals(id)).findFirst();

    }
    //Cập nhật thông tin đội thi
    public void updateStudent(Scanner scanner,String id){
        Optional<Team> optionalTeam = findById(id);
        if(!optionalTeam.isPresent()){
            System.out.println("Ko tìm thấy sinh viên");
            return;
        }
        Team team = optionalTeam.get();
        System.out.print("1.chỉnh sửa Id");
        System.out.print("\n2.chỉnh sửa tên");
        System.out.print("\n3.chỉnh sửa số lương thành viên");
        System.out.print("\n4.chỉnh sửa cân nặng trung bình");
        int choice = Integer.parseInt(scanner.nextLine());
        switch (choice){
            case 1:
                System.out.print("Mời bạn nhập id mới: ");
                team.setTeamId(scanner.nextLine());
                break;
            case 2:
                System.out.print("Mời bạn nhập tên mới:  ");
                team.setTeamName(scanner.nextLine());
                break;
            case 3:
                System.out.print("mời bạn nhập lại số lượng thành viên: ");
                team.setMemberCount(Integer.parseInt(scanner.nextLine()));
                break;
            case 4:
                System.out.print("Mời bạn nhập lại cân nặng trung bình: ");
                team.setAverageWeight(Double.parseDouble(scanner.nextLine()));
        }

    }
    //Xóa sinh viên
    public void deleteStudent (Scanner scanner, String id){
        int sizeBefore = teamList.size();
        teamList = teamList.stream().filter(u -> u.getTeamId().equals(id)).collect(Collectors.toList());
        if(sizeBefore == teamList.size()){
            System.out.println("Ko tìm thấy sinh viên bạn cần xóa");
        }else{
            System.out.println();
        }
    }
    //Tìm kiếm theo tên
    public void searchByName(String name){
        List<Team> resuilt = teamList.stream().filter(u -> u.getTeamName().toLowerCase().contains(name.toLowerCase())).collect(Collectors.toList());
        if(resuilt.isEmpty()){
            System.out.println("Ko tìm thấy sinh viên");
        }else {
            resuilt.forEach(Team ::displayData);
            System.out.println("Tổng: "+resuilt);
        }
    }
}
