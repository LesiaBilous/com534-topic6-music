class Single(val aSide: Song, val bSide: Song) : Music {
    // Total playing time = A-side + B-side
    override fun getPlayingTime (): Double {
        return aSide.playingTime + bSide.playingTime
    }
    //Both songs in a single
    override fun getAllSongs(): List<Song> {
        return listOf(aSide, bSide)
    }
}