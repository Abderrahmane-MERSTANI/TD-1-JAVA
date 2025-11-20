public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist("Mes favoris");

        playlist.addTrack("Song 1");
        playlist.addTrack("Song 2");
        playlist.addTrack("Song 3");

        System.out.println("Nom de la playlist : " + playlist.getName());
        System.out.println("Nombre de morceaux : " + playlist.size());

        for (String track : playlist.getTracks()) {
            System.out.println(track);
        }

        try {
            playlist.getTracks().add("Song 4");
        } catch (UnsupportedOperationException e) {
            System.out.println("Impossible de modifier la liste directement");
        }
    }
}
