
fun main() {
    // Dicționar simplu
    val dictionar = hashMapOf(
        "Once" to "Odata",
        "upon" to "ca",
        "a" to "",
        "time" to "niciodata",
        "there" to "acolo",
        "was" to "a fost",
        "an" to "o",
        "old" to "batrana",
        "woman" to "femeie",
        "who" to "care",
        "loved" to "iubea",
        "baking" to "sa gateasca",
        "gingerbread" to "turta dulce",
        "She" to "Ea",
        "would" to "ar fi",
        "bake" to "gatit",
        "cookies" to "biscuiti",
        "cakes" to "prajituri",
        "houses" to "case",
        "and" to "si",
        "people" to "oameni",
        "all" to "toti",
        "decorated" to "decorati",
        "with" to "cu",
        "chocolate" to "ciocolata",
        "peppermint" to "menta",
        "caramel" to "caramel",
        "candies" to "bomboane",
        "colored" to "colorate",
        "ingredients" to "ingrediente"
    )

    // Poveste
    val poveste = "Once upon a time there was an old woman who loved baking gingerbread. " +
            "She would bake gingerbread cookies, cakes, houses and gingerbread people, " +
            "all decorated with chocolate and peppermint, caramel candies and colored ingredients."

    // Split în cuvinte
    val words = poveste.split(" ")
    println("Cuvintele din poveste [${words.size}]:")
    for (word in words) print("$word ")
    println("\n")

    // Curățare semne de punctuație
    val cleanWords = words.map { it.trim(',', '.') }

    // Traducere
    println("Povestea tradusa ar suna cam asa:")
    for (word in cleanWords) {
        print("${dictionar[word] ?: "[$word]"} ")
    }
}