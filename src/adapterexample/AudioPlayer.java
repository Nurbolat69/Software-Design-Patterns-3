package adapterexample;

public class AudioPlayer implements MediaPlayer {

    private MediaAdapter mediaAdapter;

    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("mp3")) {
            // старый код
            LegacyAudioPlayer legacy = new LegacyAudioPlayer();
            legacy.playMp3File(fileName);
        } else if (audioType.equalsIgnoreCase("mp4")) {
            // адаптер для нового кода
            mediaAdapter = new MediaAdapter(audioType);
            mediaAdapter.play(audioType, fileName);
        } else {
            System.out.println("Unsupported format: " + audioType);
        }
    }
}
