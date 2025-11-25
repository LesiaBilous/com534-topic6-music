class RecordPlayer {
    fun play(music: Music) {
        //Display total playing time
        println("Now playing. Total playing time: ${music.getPlayingTime()} minutes")

        //Display all tracks
        println("Track list:")
        music.getAllSongs().forEach { song ->
            println("- ${song.title} by ${song.artist} (${song.playingTime} min)")

        }
        println()
    }
}
