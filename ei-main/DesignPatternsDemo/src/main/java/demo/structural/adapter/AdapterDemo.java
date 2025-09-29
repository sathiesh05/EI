package demo.structural.adapter;

public class AdapterDemo {
    public static void run() {
        AudioPlayer player = new AudioPlayer();
        player.play("mp3", "song1.mp3");
        player.play("mp4", "video1.mp4");
    }
}

interface MediaPlayer { void play(String type, String filename); }

class AudioPlayer implements MediaPlayer {
    public void play(String type, String filename) {
        if (type.equalsIgnoreCase("mp3")) {
            System.out.println("Playing mp3: " + filename);
        } else if (type.equalsIgnoreCase("mp4")) {
            new MediaAdapter(new Mp4Player()).play(type, filename);
        } else {
            System.out.println("Invalid media type: " + type);
        }
    }
}

class MediaAdapter implements MediaPlayer {
    private final AdvancedMediaPlayer advanced;
    MediaAdapter(AdvancedMediaPlayer a) { advanced = a; }
    public void play(String type, String filename) { advanced.playMp4(filename); }
}

interface AdvancedMediaPlayer { void playMp4(String filename); }

class Mp4Player implements AdvancedMediaPlayer {
    public void playMp4(String filename) {
        System.out.println("Playing mp4: " + filename);
    }
}
