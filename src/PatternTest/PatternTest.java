package PatternTest;
import java.util.ArrayList;
import java.util.List;

abstract class State{
    MP3Player player;

    public State(MP3Player player){
        this.player = player;
    }

    public abstract void pressPlay();
    public abstract void pressStop();
    public abstract void pressFWD();
    public abstract void pressREW();

}

class Song{

    String title;
    String artist;

    public Song(String title, String artist){
        this.title = title;
        this.artist = artist;
    }

    public String getTitle() {return title;}
    public String getArtist() {return artist;}

    @Override
    public String toString() {
        return "Song{" +
                "title=" + title +
                ", artist=" + artist  +
                '}';
    }
}



class MP3Player{

    int currentSong;
    List<Song> songs;
    State state;

    public MP3Player(List<Song> songs){
        this.songs = songs;
        currentSong = 0;
        this.state = new statePaused(this);
    }


    public void setState(State state) {this.state = state;}

    public void pressPlay() {
        state.pressPlay();
    }

    public void pressStop() {
        state.pressStop();
    }

    public void pressFWD()  {
        state.pressFWD();
    }

    public void pressREW()  {
        state.pressREW();
    }

    public void printCurrentSong() {
        System.out.println(songs.get(currentSong));
    }

    @Override
    public String toString() {
        return "MP3Player{currentSong = " + currentSong + ", songList = " + songs + "}";
    }

}


class statePaused extends State{

    public statePaused(MP3Player player) {
        super(player);
    }

    @Override
    public void pressPlay() {
        player.setState(new statePlaying(player));
        System.out.println("Song " + player.currentSong + " is playing");
    }

    @Override
    public void pressStop() {
        player.setState(new stateStopped(player));
        System.out.println("Songs are stopped");
        player.currentSong = 0;
    }

    @Override
    public void pressFWD() {
        player.setState(new statePaused(player));

        if (player.currentSong == player.songs.size()-1){
            player.currentSong = 0;
        }
        else{
            player.currentSong += 1;
        }

        System.out.println("Forward...");
    }

    @Override
    public void pressREW() {
        player.setState(new statePaused(player));

        if (player.currentSong == 0){
            player.currentSong = player.songs.size()-1;
        }
        else{
            player.currentSong -= 1;
        }

        System.out.println("Reward...");
    }
}

class stateStopped extends State{

    public stateStopped(MP3Player player) {
        super(player);
    }

    @Override
    public void pressPlay() {
        player.setState(new statePlaying(player));
        System.out.println("Song " + player.currentSong + " is playing");
    }

    @Override
    public void pressStop() {
        player.setState(new stateStopped(player));
        System.out.println("Songs are already stopped");
    }

    @Override
    public void pressFWD() {
        player.setState(new statePaused(player));

        if (player.currentSong == player.songs.size()-1){
            player.currentSong = 0;
        }
        else{
            player.currentSong += 1;
        }

        System.out.println("Forward...");
    }

    @Override
    public void pressREW() {
        player.setState(new statePaused(player));

        if (player.currentSong == 0){
            player.currentSong = player.songs.size()-1;
        }
        else{
            player.currentSong -= 1;
        }

        System.out.println("Reward...");
    }

}

class statePlaying extends State {

    public statePlaying(MP3Player player) {
        super(player);
    }

    @Override
    public void pressPlay() {
        player.setState(new statePlaying(player));
        System.out.println("Song is already playing");
    }

    @Override
    public void pressStop() {
        player.setState(new statePaused(player));
        System.out.println("Song " + player.currentSong + " is paused");
    }
    @Override
    public void pressFWD() {
        player.setState(new statePaused(player));

        if (player.currentSong == player.songs.size()-1){
            player.currentSong = 0;
        }
        else{
            player.currentSong += 1;
        }

        System.out.println("Forward...");
    }

    @Override
    public void pressREW() {
        player.setState(new statePaused(player));

        if (player.currentSong == 0){
            player.currentSong = player.songs.size()-1;
        }
        else{
            player.currentSong -= 1;
        }

        System.out.println("Reward...");
    }

}

public class PatternTest {
    public static void main(String args[]) {
        List<Song> listSongs = new ArrayList<Song>();
        listSongs.add(new Song("first-title", "first-artist"));
        listSongs.add(new Song("second-title", "second-artist"));
        listSongs.add(new Song("third-title", "third-artist"));
        listSongs.add(new Song("fourth-title", "fourth-artist"));
        listSongs.add(new Song("fifth-title", "fifth-artist"));
        MP3Player player = new MP3Player(listSongs);


        System.out.println(player.toString());
        System.out.println("First test");


        player.pressPlay();
        player.printCurrentSong();
        player.pressPlay();
        player.printCurrentSong();

        player.pressPlay();
        player.printCurrentSong();
        player.pressStop();
        player.printCurrentSong();

        player.pressPlay();
        player.printCurrentSong();
        player.pressFWD();
        player.printCurrentSong();

        player.pressPlay();
        player.printCurrentSong();
        player.pressREW();
        player.printCurrentSong();


        System.out.println(player.toString());
        System.out.println("Second test");


        player.pressStop();
        player.printCurrentSong();
        player.pressStop();
        player.printCurrentSong();

        player.pressStop();
        player.printCurrentSong();
        player.pressPlay();
        player.printCurrentSong();

        player.pressStop();
        player.printCurrentSong();
        player.pressFWD();
        player.printCurrentSong();

        player.pressStop();
        player.printCurrentSong();
        player.pressREW();
        player.printCurrentSong();


        System.out.println(player.toString());
        System.out.println("Third test");


        player.pressFWD();
        player.printCurrentSong();
        player.pressFWD();
        player.printCurrentSong();

        player.pressFWD();
        player.printCurrentSong();
        player.pressPlay();
        player.printCurrentSong();

        player.pressFWD();
        player.printCurrentSong();
        player.pressStop();
        player.printCurrentSong();

        player.pressFWD();
        player.printCurrentSong();
        player.pressREW();
        player.printCurrentSong();


        System.out.println(player.toString());
    }
}

//Vasiot kod ovde