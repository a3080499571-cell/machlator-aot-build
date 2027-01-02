// PC test of StoreLocale: the language the stores are asked for a game's name in is the launcher's own.
// Android-free: compiled and run by tests/test_library/run_store_locale_test.py.
import com.K1rAQu.Machlator.StoreLocale
import java.util.Locale

private var failures = 0
private var checks = 0

private fun eq(what: String, got: String, want: String) {
    checks++
    if (got == want) println("ok   $what") else { failures++; println("FAIL $what -- got <$got>, want <$want>") }
}

fun main() {
    // The languages the launcher offers: each store is asked in the same one the launcher reads.
    eq("Epic catalog, zh-CN", StoreLocale.epic(Locale.forLanguageTag("zh-CN")), "zh-CN")
    eq("Epic -epiclocale, zh-CN", StoreLocale.epicLaunch(Locale.forLanguageTag("zh-CN")), "zh-Hans")
    eq("GOG, zh-CN", StoreLocale.gog(Locale.forLanguageTag("zh-CN")), "zh-Hans")
    eq("Epic catalog, en", StoreLocale.epic(Locale.forLanguageTag("en")), "en")
    eq("Epic catalog, pt-BR", StoreLocale.epic(Locale.forLanguageTag("pt-BR")), "pt-BR")
    eq("Epic catalog, ru", StoreLocale.epic(Locale.forLanguageTag("ru")), "ru")
    eq("Epic catalog, uk", StoreLocale.epic(Locale.forLanguageTag("uk")), "uk")
    eq("Epic catalog, es", StoreLocale.epic(Locale.forLanguageTag("es")), "es")
    // Simplified vs traditional Chinese: each storefront's own tag.
    eq("Epic catalog, zh-TW", StoreLocale.epic(Locale.forLanguageTag("zh-TW")), "zh-TW")
    eq("Epic -epiclocale, zh-TW", StoreLocale.epicLaunch(Locale.forLanguageTag("zh-TW")), "zh-TW")
    // A locale with nothing in it falls back to the store's own default.
    eq("empty falls back, Epic", StoreLocale.epic(Locale.forLanguageTag("")), "en-US")
    eq("empty falls back, Epic -epiclocale", StoreLocale.epicLaunch(Locale.forLanguageTag("")), "en-US")
    eq("empty falls back, GOG", StoreLocale.gog(Locale.forLanguageTag("")), "en-US")
    println(if (failures == 0) "StoreLocale: $checks checks, all good" else "StoreLocale: $failures of $checks FAILED")
    if (failures != 0) kotlin.system.exitProcess(1)
}
