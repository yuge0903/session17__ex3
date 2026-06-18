import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookManager {

    public void addBook(Book book) {

        try (Connection con = DBConnection.getConnection()) {

            String checkSql = "SELECT * FROM books WHERE title=? AND author=?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, book.getTitle());
            checkPs.setString(2, book.getAuthor());

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                System.out.println("Sách đã tồn tại.");
                return;
            }

            String sql = "INSERT INTO books(title, author, published_year, price) VALUES (?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishedYear());
            ps.setDouble(4, book.getPrice());

            ps.executeUpdate();

            System.out.println("Thêm sách thành công.");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void updateBook(int id, Book book) {

        try (Connection con = DBConnection.getConnection()) {

            String check = "SELECT * FROM books WHERE id=?";
            PreparedStatement cps = con.prepareStatement(check);
            cps.setInt(1, id);

            ResultSet rs = cps.executeQuery();

            if (!rs.next()) {
                System.out.println("Không tìm thấy sách.");
                return;
            }

            String sql = "UPDATE books SET title=?, author=?, published_year=?, price=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishedYear());
            ps.setDouble(4, book.getPrice());
            ps.setInt(5, id);

            ps.executeUpdate();

            System.out.println("Cập nhật thành công.");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void deleteBook(int id) {

        try (Connection con = DBConnection.getConnection()) {

            String check = "SELECT * FROM books WHERE id=?";
            PreparedStatement cps = con.prepareStatement(check);
            cps.setInt(1, id);

            ResultSet rs = cps.executeQuery();

            if (!rs.next()) {
                System.out.println("Không tồn tại sách.");
                return;
            }

            String sql = "DELETE FROM books WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Xóa thành công.");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public List<Book> findBooksByAuthor(String author) {

        List<Book> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM books WHERE author LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + author + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("published_year"),
                        rs.getDouble("price")
                ));
            }

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }

        return list;
    }

    public void listAllBooks() {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM books ORDER BY id";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n===== DANH SÁCH SÁCH =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("published_year") + " | " +
                                rs.getDouble("price")
                );
            }

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }
}