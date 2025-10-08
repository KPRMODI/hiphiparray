/*
Name: Karan Modi
Date: 10/2/2025
Description:  Gets a playlist and randomely shuffles it
*/

public class shuffleplaylist {

        public static void shuffle(String[] playlist) {
            for (int i = 0; i < playlist.length-1; i++) {
                int random = (int) (Math.random() * playlist.length); // gets random number of 0 - 6 to get random index
                String temporary = playlist[i]; // a temporary string to make sure a song is not repeated twice
                playlist[i] = playlist[random]; // assigns the current index to a random existing value
                playlist[random] = temporary; // each time it loops, the random indexed playlist will be changed to the temporary song to prevent double songs 
            }
            for (int i = 0; i < playlist.length-1; i++) {
                System.out.println(playlist[i]); //prints out random playlist
        }
    }

        public static void main(String[] args){

            String[] songs = {"Shake It Off – Taylor Swift",
                    "I Love You – Barney",
                    "Baby Shark – Pinkfong",
                    "Never Gonna Give You Up – Rick Astley",
                    "Axel F (Crazy Frog) – Crazy Frog",
                    "Gangnam Style – PSY",
                    "What Does the Fox Say? – Ylvis"};
            shuffle(songs); // calls method
        }
}