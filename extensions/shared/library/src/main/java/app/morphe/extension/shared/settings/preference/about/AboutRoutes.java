package app.morphe.extension.shared.settings.preference.about;

import androidx.annotation.Nullable;

import java.util.List;

/**
 * BOS: update checker and remote About links disabled. The upstream template fetched the
 * latest patches version from raw.githubusercontent.com and About links/logo from
 * api.morphe.software; no third-party request is made here. Static links only.
 */
class AboutRoutes {
    public static volatile String aboutLogoUrl = "https://morphe.software/favicon.svg";

    private static final List<MorpheAboutPreference.WebLink> STATIC_LINKS = List.of(
            new MorpheAboutPreference.WebLink(true, "Website", null, "https://morphe.software"),
            MorpheAboutPreference.CREDITS_LINK
    );

    static boolean hasFetchedPatchersVersion() {
        return true;
    }

    @Nullable
    static String getLatestPatchesVersion() {
        return null;
    }

    static boolean hasFetchedLinks() {
        return true;
    }

    static List<MorpheAboutPreference.WebLink> fetchAboutLinks() {
        return STATIC_LINKS;
    }
}
