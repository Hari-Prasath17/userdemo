package interface_4;

public class PlayableTest {
	public static void main(String[] args) {
		Playable guitar = new Guitar();
        Playable piano = new Piano();

        guitar.play();  // Output: Playing the Guitar 🎸
        piano.play();   // Output: Playing the Piano 🎹
	}

}
