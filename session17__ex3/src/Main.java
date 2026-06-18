import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookManager bm = new BookManager();

        int choice;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sách");
            System.out.println("2. Cập nhật sách");
            System.out.println("3. Xóa sách");
            System.out.println("4. Tìm theo tác giả");
            System.out.println("5. Hiển thị tất cả");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            try {

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1 -> {
                        System.out.print("Title: ");
                        String title = sc.nextLine();

                        System.out.print("Author: ");
                        String author = sc.nextLine();

                        System.out.print("Year: ");
                        int year = Integer.parseInt(sc.nextLine());

                        System.out.print("Price: ");
                        double price = Double.parseDouble(sc.nextLine());

                        if (title.isEmpty() || author.isEmpty()) {
                            throw new Exception("Không được rỗng");
                        }

                        bm.addBook(new Book(title, author, year, price));
                    }

                    case 2 -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Title: ");
                        String title = sc.nextLine();

                        System.out.print("Author: ");
                        String author = sc.nextLine();

                        System.out.print("Year: ");
                        int year = Integer.parseInt(sc.nextLine());

                        System.out.print("Price: ");
                        double price = Double.parseDouble(sc.nextLine());

                        bm.updateBook(id, new Book(title, author, year, price));
                    }

                    case 3 -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        bm.deleteBook(id);
                    }

                    case 4 -> {
                        System.out.print("Author: ");
                        String author = sc.nextLine();

                        List<Book> list = bm.findBooksByAuthor(author);

                        if (list.isEmpty()) {
                            System.out.println("Không tìm thấy.");
                        } else {
                            for (Book b : list) {
                                System.out.println(
                                        b.getId() + " | " +
                                                b.getTitle() + " | " +
                                                b.getAuthor() + " | " +
                                                b.getPublishedYear() + " | " +
                                                b.getPrice()
                                );
                            }
                        }
                    }

                    case 5 -> bm.listAllBooks();

                    case 0 -> System.out.println("Thoát");

                    default -> System.out.println("Sai lựa chọn");

                }

            } catch (NumberFormatException e) {
                System.out.println("Sai định dạng số");

            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }

        } while (true);
    }
}