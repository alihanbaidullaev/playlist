public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("Normal: Artist isActiveIn 2026", a.isActiveIn(2026));

        Song s1 = new Song("Track 1", a, 185);
        s1.play();
        s1.play();
        check("Normal: Song duration 185 -> 3:05", s1.duration().equals("3:05"));
        check("Normal: Song like() succeeds once and likeRate is 0.5", s1.like() && s1.likeRate() == 0.5);

        Playlist p = new Playlist("Mix", 3);
        check("Normal: Playlist add and count", p.add(s1) && p.getCount() == 1);

        Artist bArtist = new Artist("Classic", "rock", 1900);
        check("Boundary: Artist debutYear 1900 kept", bArtist.getDebutYear() == 1900);

        Playlist pSmall = new Playlist("Small", 0);
        check("Boundary: Playlist capacity < 1 becomes 1", pSmall.getCapacity() == 1);

        Playlist pBig = new Playlist("Big", 500);
        check("Boundary: Playlist capacity > 100 becomes 100", pBig.getCapacity() == 100);

        Artist invArtist = new Artist(" ", null, 2050);
        check("Invalid: Artist defaults applied",
                invArtist.getName().equals("Unknown artist")
                        && invArtist.getGenre().equals("other")
                        && invArtist.getDebutYear() == 0);

        Song invSong = new Song("", null, 0);
        check("Invalid: Song defaults applied",
                invSong.getTitle().equals("Untitled")
                        && invSong.getSeconds() == 0
                        && invSong.duration().equals("-:--"));

        check("Invalid: Song cannot be liked with 0 plays", !invSong.like());
        check("Invalid: Playlist rejects duplicate song object", !p.add(s1));
        
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("Copy: modifying getSongs() does not affect Playlist", p.get(0) == s1);

        System.out.println("\nResults: " + passed + " passed, " + failed + " failed.");
    }
}

