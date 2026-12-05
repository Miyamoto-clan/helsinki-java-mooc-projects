public class Song {

    private final String artist;
    private final String name;
    private final int durationInSeconds;

    public Song(String artist, String name, int durationInSeconds) {
        this.artist = artist;
        this.name = name;
        this.durationInSeconds = durationInSeconds;
    }

    public boolean equals(Object compared) { // if the variables are located in the same position, they are equal
        if (this == compared) {
            return true;
        }
        if (!(compared instanceof Song)) { // if the compared object is not of type Song, the objects are not equal
            return false;
        }
        Song comparedSong = (Song) compared; // convert the object into a Song object

        if (this.artist.equals(comparedSong.artist) && this.name == comparedSong.name && this.durationInSeconds == comparedSong.durationInSeconds) {
            return true;  // if the values of the object variables are equal, the objects are equal
        }
        // otherwise the object are not equal
        return false;
    }

    @Override
    public String toString() {
        return this.artist + ": " + this.name + " (" + this.durationInSeconds + " s)";
    }


}
