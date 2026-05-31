import java.util.ArrayList;

public class MovieManager<T extends Movie> {

    private ArrayList<T> movies = new ArrayList<>();

    public void addMovie(T movie) {
        movies.add(movie);
    }

    public void displayMovies() {

        if (movies.isEmpty()) {
            System.out.println("Danh sách phim trống!");
            return;
        }

        for (T movie : movies) {
            System.out.println(movie);
        }
    }

    public void deleteMovie(String id) {

        for (T movie : movies) {

            if (movie.getId().equals(id)) {
                movies.remove(movie);
                System.out.println("Phim đã được xóa thành công.");
                return;
            }
        }

        System.out.println("Không tìm thấy phim muốn xóa!");
    }

    public void updateMovie(String id,
                            String title,
                            String director,
                            java.time.LocalDate releaseDate,
                            double rating) {

        for (T movie : movies) {

            if (movie.getId().equals(id)) {

                movie.setTitle(title);
                movie.setDirector(director);
                movie.setReleaseDate(releaseDate);
                movie.setRating(rating);

                System.out.println("Cập nhật phim thành công!");
                return;
            }
        }

        System.out.println("Không tìm thấy phim với id " + id);
    }

    public void searchMovieByTitle(String keyword) {

        boolean found = false;

        for (T movie : movies) {

            if (movie.getTitle()
                    .toLowerCase()
                    .contains(keyword.toLowerCase())) {

                System.out.println(movie);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy phim.");
        }
    }

    public void filterMovieByRating(double minRating) {

        boolean found = false;

        for (T movie : movies) {

            if (movie.getRating() > minRating) {
                System.out.println(movie);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có phim phù hợp.");
        }
    }
}