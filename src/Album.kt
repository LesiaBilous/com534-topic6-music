class Album(val songs: List<Song>) {
    //Return a List of song on this album by the specified artist
    fun filterByArtist(artist: String): List<Song> {
        // Use filter() to keep only song where song.artist == artist
        return songs.filter { song -> song.artist == artist }
    }
}