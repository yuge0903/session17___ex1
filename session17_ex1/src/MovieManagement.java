import java.sql.*;

public class MovieManagement {

    public void addMovie(String title, String director, int year) {

        try (Connection con = DBConnection.getConnection()) {

            CallableStatement cs = con.prepareCall("CALL add_movie(?,?,?)");

            cs.setString(1, title);
            cs.setString(2, director);
            cs.setInt(3, year);

            cs.execute();

            System.out.println("Thêm phim thành công.");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void listMovies() {

        try (Connection con = DBConnection.getConnection()) {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM movies ORDER BY id");

            System.out.println("\n===== DANH SÁCH PHIM =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("director") + " | " +
                                rs.getInt("release_year")
                );
            }

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void updateMovie(int id, String title, String director, int year) {

        try (Connection con = DBConnection.getConnection()) {

            CallableStatement cs = con.prepareCall("CALL update_movie(?,?,?,?)");

            cs.setInt(1, id);
            cs.setString(2, title);
            cs.setString(3, director);
            cs.setInt(4, year);

            cs.execute();

            System.out.println("Cập nhật thành công.");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void deleteMovie(int id) {

        try (Connection con = DBConnection.getConnection()) {

            CallableStatement cs = con.prepareCall("CALL delete_movie(?)");

            cs.setInt(1, id);

            cs.execute();

            System.out.println("Xóa thành công.");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }
}