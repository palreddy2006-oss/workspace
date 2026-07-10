package music_player;

public class Phone  {

	private class SpotifyPlayer implements musicPlayer {
		
		public void play() {
			System.out.println("playing");
		}

		public void pause() {
			System.out.println("Songs pausing when receiving a text message");
		}

		public void stop() {
			System.out.println("song completely terminated");
		}

	}

	public musicPlayer getMusicPlayer() {
		SpotifyPlayer m  = new SpotifyPlayer();
		return m;
	}

}
