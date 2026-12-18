package in.sp.main.subsystem;

public class MoviePlayer {

    public void play(String movie) {
        if (movie == null || movie.isBlank()) {
            throw new IllegalArgumentException("Movie name must not be null or blank");
        }
        System.out.println("MoviePlayer: Playing movie \"" + movie + "\"");
    }

    public void stop() {
        System.out.println("MoviePlayer: Stopping movie playback");
    }
}
