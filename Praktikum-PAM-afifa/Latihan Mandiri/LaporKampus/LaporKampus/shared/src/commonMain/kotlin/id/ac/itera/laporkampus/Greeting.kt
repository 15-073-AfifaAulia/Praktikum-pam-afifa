package id.ac.itera.laporkampus

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Halo, Afifa Aulia!\nNIM: 123140073\nPlatform: ${platform.name}"
    }
}
