package ra.entity;

import java.util.Scanner;

public class Team {
    private String teamId;
    private String teamName;
    private int memberCount;
    private double averageWeight;
    public Team() {}
    public Team(String teamId, String teamName, int memberCount, double averageWeight ){
        this.teamId = teamId;
        this.teamName=teamName;
        this.averageWeight = averageWeight;
        this.memberCount = memberCount;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    public double getAverageWeight() {
        return averageWeight;
    }

    public void setAverageWeight(double averageWeight) {
        this.averageWeight = averageWeight;
    }
    public void inputData(Scanner scanner) {
        System.out.print("Mời bạn nhập id: ");
        this.teamId = scanner.nextLine();
        System.out.print("\nMời bạn nhập tên: ");
        this.teamName = scanner.nextLine();
        System.out.print("\nMời bạn nhập số lượng thành viên: ");
        this.memberCount = Integer.parseInt(scanner.nextLine());
        System.out.print("\nMời bnaj nhập cân nặng trung bình của thành viên: ");
        this.averageWeight = Double.parseDouble(scanner.nextLine());

    }
    public void displayData(){
        System.out.println("ID:" +teamId+" | Tên: "+ teamName+" | Số lượng thành viên: "+ memberCount+" | Cân nặng trung bình: "+averageWeight);
    }
}
