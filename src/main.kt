fun main() {
    //Create some sample songs
    val s1 = Song("Track One", "Artist A", 3.5)
    val s2 = Song("Track Two", "Artist B", 4.1)
    val s3 = Song("Track Three", "Artist A", 2.9)
    val s4 = Song("Track Four", "Artist C", 3.5)

    val single = Single(s1, s2)
    val album = Album(listOf(s2, s3, s4))

    val player = RecordPlayer()

    player.play(single)
    player.play(album)

}