/*

AGGREGATION - in the consturctor, it will initialize the obj of other class but not create it there
Real-world examples
University - Department
Department - Employee
Team - Player
Library - Book
Playlist - Song


*/

import java.util.*;


class Employee{

}

public class Department {
    Employee emp;

    Department(Employee employee){
        this.emp = employee;
    }

}


// -----------------EXAMPLE WTIH TECHNICAL DETAILS------------------
class Song{
    Long songId;
    String songName;

    Song(Long sId, String sName){
        this.songId = sId;
        this.songName = sName;
    }
}

class Playlist{
    Long playlistId;
    String playlistName;
    List<Song> songs;

    Playlist(Long playlistId, String playlistName, List<Song> songs){
        this.playlistId = playlistId;
        this.playlistName = playlistName;
        this.songs = songs;
    }
}

