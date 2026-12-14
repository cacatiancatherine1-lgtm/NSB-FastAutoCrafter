
plugins {
    java
}

group = "com.nsb"
version = "1.0.0"

repositories {
    mavenCentral()

    maven {
        url = uri("https://maven.leafmc.one/snapshots/")
    }

    maven {
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }

    maven {
        url = uri("https://libraries.minecraft.net/")
    }

    maven {
        url = uri("https://repo.aikar.co/nexus/content/repositories/aikar/")
    }
}

dependencies {
    compileOnly("cn.dreeam.leaf:leaf-api:26.3.local-SNAPSHOT")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}
