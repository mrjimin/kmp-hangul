plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.mavenPublish)
}

kotlin {
    explicitApi()
    jvm()

    sourceSets {
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()

    coordinates("io.github.mrjimin", "hangul", rootProject.version.toString())

    pom {
        name.set("kmp-hangul")
        description.set("Kotlin Multiplatform 한글 유틸리티: 자모, 초성 검색, 조사, 영타, 숫자 읽기, 발음, 로마자")
        inceptionYear.set("2026")
        url.set("https://github.com/mrjimin/kmp-hangul")
        licenses {
            license {
                name.set("MIT License")
                url.set("https://opensource.org/licenses/MIT")
            }
        }
        developers {
            developer {
                id.set("mrjimin")
                name.set("mrjimin")
                url.set("https://github.com/mrjimin")
            }
        }
        scm {
            url.set("https://github.com/mrjimin/kmp-hangul")
            connection.set("scm:git:git://github.com/mrjimin/kmp-hangul.git")
            developerConnection.set("scm:git:ssh://git@github.com/mrjimin/kmp-hangul.git")
        }
    }
}