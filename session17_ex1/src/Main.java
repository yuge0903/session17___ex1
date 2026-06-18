import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MovieManagement mm = new MovieManagement();

        int choice;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm phim");
            System.out.println("2. Liệt kê phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Xóa phim");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            try {

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1 -> {
                        System.out.print("Tiêu đề: ");
                        String title = sc.nextLine();

                        System.out.print("Đạo diễn: ");
                        String director = sc.nextLine();

                        System.out.print("Năm: ");
                        int year = Integer.parseInt(sc.nextLine());

                        if (title.isEmpty() || director.isEmpty()) {
                            throw new Exception("Không được để trống");
                        }

                        mm.addMovie(title, director, year);
                    }

                    case 2 -> mm.listMovies();

                    case 3 -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Tiêu đề mới: ");
                        String title = sc.nextLine();

                        System.out.print("Đạo diễn mới: ");
                        String director = sc.nextLine();

                        System.out.print("Năm mới: ");
                        int year = Integer.parseInt(sc.nextLine());

                        if (title.isEmpty() || director.isEmpty()) {
                            throw new Exception("Không được để trống");
                        }

                        mm.updateMovie(id, title, director, year);
                    }

                    case 4 -> {
                        System.out.print("ID xóa: ");
                        int id = Integer.parseInt(sc.nextLine());
                        mm.deleteMovie(id);
                    }

                    case 0 -> System.out.println("Thoát chương trình");

                    default -> System.out.println("Sai lựa chọn");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lỗi: nhập số không hợp lệ");

            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }

        } while (true);
    }
}