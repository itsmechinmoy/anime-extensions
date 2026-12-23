import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

yuzono {
    name = "Movy"
    versionCode = 7
    contentWarning = ContentWarning.MIXED
    libVersion = "16"

    source {
        lang = "all"
        baseUrl = "https://movy.sc"
    }

    deeplink {
        host("movy.sc")
        host("www.movy.sc")
        path("/movie/..*")
        path("/tv/..*")
    }
}

dependencies {
    implementation(project(":lib:playlistutils"))
}
