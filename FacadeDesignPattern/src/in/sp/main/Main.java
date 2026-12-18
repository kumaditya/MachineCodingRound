package in.sp.main;

import in.sp.main.facade.HomeTheaterService;
import in.sp.main.subsystem.LightsService;
import in.sp.main.subsystem.MoviePlayer;
import in.sp.main.subsystem.ProjectorService;
import in.sp.main.subsystem.SoundService;

public class Main {

    public static void main(String[] args) {
        ProjectorService projector = new ProjectorService();
        SoundService sound = new SoundService();
        LightsService lights = new LightsService();
        MoviePlayer movie = new MoviePlayer();

        HomeTheaterService homeTheater = new HomeTheaterService(projector, sound, lights, movie);

        homeTheater.watchMovie("Inception");
        System.out.println();
        homeTheater.endMovie();
    }
}
