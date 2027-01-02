package com.K1rAQu.Machlator

import java.util.Locale

/**
 * The language a store is asked for a game's name in: the launcher's own interface language
 * ([L10n.playerLocale] — the language chosen in the launcher, or with "System" the phone's),
 * not the phone's locale on its own. A game is then named the way the launcher is read.
 *
 * Each store names languages its own way:
 *  - Epic's catalog (storefront) takes the locale tags of its store pages: zh-CN, zh-Hant, ...
 *  - Epic's `-epiclocale` launch argument takes the EOS locale codes: zh-Hans, zh-Hant, ...
 *  - GOG's product API names simplified Chinese zh-Hans (checked: locale=zh-Hans), not zh-CN.
 *
 * No Android classes: the PC test is tests/test_library/StoreLocaleTest.kt.
 */
object StoreLocale {
    /** Epic's catalog locale ("zh-CN" for simplified Chinese, as its storefront lists it). */
    fun epic(locale: Locale): String = plain(locale)

    /** Epic's `-epiclocale` value: the EOS locale code ("zh-Hans" for simplified Chinese). */
    fun epicLaunch(locale: Locale): String = eos(locale)

    /** GOG's product API locale ("zh-Hans" for simplified Chinese). */
    fun gog(locale: Locale): String = eos(locale)

    private fun plain(locale: Locale): String = locale.toLanguageTag().let {
        if (it.isEmpty() || it == "und") FALLBACK else it
    }

    private fun eos(locale: Locale): String = locale.toLanguageTag().let {
        when {
            it.isEmpty() || it == "und" -> FALLBACK
            it == "zh-CN" -> "zh-Hans"
            else -> it
        }
    }

    /** What a store is asked in when the locale names nothing. */
    const val FALLBACK = "en-US"
}
