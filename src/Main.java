public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Darkhan Juzz", "indie", 2016);

        Song s1 = new Song("Night City", artist1, 205);
        Song s2 = new Song("Alikhan", artist1, 185);
        Song s3 = new Song("Uide", artist2, 210);
        Song s4 = new Song("Sheker", artist2, 195);

    
        Artist badArtist = new Artist("   ", "", 1800);
        Song badSong = new Song(null, null, -50);

        System.out.println("=== Invalid Objects ===");
        System.out.println("Invalid artist: " + badArtist);
        System.out.println("Invalid song: " + badSong);

        Playlist p1 = new Playlist("Astana Vibes", 5);
        Playlist p2 = new Playlist("Study Mix", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s2); 
        p2.add(s4);


        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s2.like();
        s2.like();
        s4.like();

        System.out.println("\n=== Initial Reports ===");
        p1.printReport();
        System.out.println();
        p2.printReport();

        System.out.println("\n=== Shared Song Proof ===");
        System.out.println("Plays in p1 (" + p1.get(1).getTitle() + "): " + p1.get(1).getPlays());
        System.out.println("Plays in p2 (" + p2.get(0).getTitle() + "): " + p2.get(0).getPlays());

        System.out.println("\n=== Operations (moveUp, mostPlayed, remove) ===");
        System.out.println("moveUp(1) on p1: " + p1.moveUp(1));
        System.out.println("Most played in p1: " + p1.mostPlayed());
        Song removed = p1.remove(2);
        System.out.println("Removed from p1 at index 2: " + removed);
        p1.printReport();

        System.out.println("\n=== Defensive Copy Proof ===");
        Song[] externalCopy = p1.getSongs();
        externalCopy[0] = null;
        System.out.println("Modified copy[0] to: " + externalCopy[0]);
        System.out.println("Original p1.get(0) is still: " + p1.get(0));
    }
}
