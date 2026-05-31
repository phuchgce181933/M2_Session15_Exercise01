import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static MovieManager<Movie> manager =
            new MovieManager<>();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm phim");
            System.out.println("2. Xóa phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Hiển thị phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim theo rating");
            System.out.println("7. Thoát");

            try {

                System.out.print("Chọn chức năng: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addMovie();
                        break;

                    case 2:
                        deleteMovie();
                        break;

                    case 3:
                        updateMovie();
                        break;

                    case 4:
                        manager.displayMovies();
                        break;

                    case 5:
                        searchMovie();
                        break;

                    case 6:
                        filterMovie();
                        break;

                    case 7:
                        System.out.println("Thoát chương trình.");
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                choice = 0;
            }

        } while (choice != 7);
    }

    private static void addMovie() {

        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        System.out.print("Nhập tiêu đề: ");
        String title = sc.nextLine();

        System.out.print("Nhập đạo diễn: ");
        String director = sc.nextLine();

        LocalDate releaseDate;

        while (true) {

            try {
                System.out.print("Nhập ngày phát hành (yyyy-MM-dd): ");
                releaseDate = LocalDate.parse(sc.nextLine());
                break;

            } catch (DateTimeParseException e) {
                System.out.println("Sai định dạng ngày!");
            }
        }

        double rating;

        while (true) {

            try {
                System.out.print("Nhập rating: ");
                rating = Double.parseDouble(sc.nextLine());
                break;

            } catch (NumberFormatException e) {
                System.out.println("Rating phải là số!");
            }
        }

        manager.addMovie(
                new Movie(id,
                        title,
                        director,
                        releaseDate,
                        rating));

        System.out.println("Thêm phim thành công!");
    }

    private static void deleteMovie() {

        System.out.print("Nhập ID phim cần xóa: ");
        String id = sc.nextLine();

        manager.deleteMovie(id);
    }

    private static void updateMovie() {

        System.out.print("Nhập ID phim muốn sửa: ");
        String id = sc.nextLine();

        System.out.print("Nhập tiêu đề mới: ");
        String title = sc.nextLine();

        System.out.print("Nhập đạo diễn mới: ");
        String director = sc.nextLine();

        LocalDate releaseDate;

        while (true) {

            try {
                System.out.print("Nhập ngày phát hành (yyyy-MM-dd): ");
                releaseDate = LocalDate.parse(sc.nextLine());
                break;

            } catch (DateTimeParseException e) {
                System.out.println("Sai định dạng ngày!");
            }
        }

        double rating;

        while (true) {

            try {
                System.out.print("Nhập rating: ");
                rating = Double.parseDouble(sc.nextLine());
                break;

            } catch (NumberFormatException e) {
                System.out.println("Rating phải là số!");
            }
        }

        manager.updateMovie(
                id,
                title,
                director,
                releaseDate,
                rating
        );
    }

    private static void searchMovie() {

        System.out.print("Nhập tên phim: ");
        String keyword = sc.nextLine();

        manager.searchMovieByTitle(keyword);
    }

    private static void filterMovie() {

        try {

            System.out.print("Nhập rating tối thiểu: ");
            double rating =
                    Double.parseDouble(sc.nextLine());

            manager.filterMovieByRating(rating);

        } catch (NumberFormatException e) {
            System.out.println("Rating phải là số!");
        }
    }
}