package ge.luukitoo.pagingdemo.data.remote.model

data class CharactersList(
    val info: Info,
    val results: List<Character>
) {
    data class Info(
        val count: Int,
        val pages: Int,
    )

    data class Character(
        val id: Long,
        val name: String,
        val status: String,
        val species: String,
        val gender: String,
        val image: String
    )
}
