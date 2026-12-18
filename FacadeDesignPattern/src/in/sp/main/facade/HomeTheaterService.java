package in.sp.main.facade;

import in.sp.main.subsystem.LightsService;
import in.sp.main.subsystem.MoviePlayer;
import in.sp.main.subsystem.ProjectorService;
import in.sp.main.subsystem.SoundService;

public class HomeTheaterService {

    private final ProjectorService projector;
    private final SoundService sound;
    private final LightsService lights;
    private final MoviePlayer movie;

    public HomeTheaterService(
            ProjectorService projector,
            SoundService sound,
            LightsService lights,
            MoviePlayer movie
    ) {

        this.projector = projector;
        this.sound = sound;
        this.lights = lights;
        this.movie = movie;
    }

    public void watchMovie(String name) {

        lights.dimmed();
        projector.on();
        sound.on();
        movie.play(name);
    }

    public void endMovie() {
        movie.stop();
        sound.off();
        projector.off();
        lights.on();
    }
}
