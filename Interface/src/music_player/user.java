package music_player;

public class user {

	public static void main(String[] args) {
		Phone p = new Phone();
		musicPlayer song  = p.getMusicPlayer();
		song.play();
		song.pause();
		song.stop();
		
		
		
	}
}
