import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

repositories {
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://maven.reposilite.com/maven-central")
    maven("https://repo.goxy.pl")
}

dependencies {
    // -- spigot api -- (base)
    compileOnly("org.spigotmc:spigot-api:1.8.8-R0.1-SNAPSHOT")

    // -- goxy pubsub (cross-server messaging) --
    compileOnly("pl.goxy.minecraft:goxy-pubsub-api:0.0.7") {
        isTransitive = false
    }

    // -- dream-platform --
    implementation("cc.dreamcode.platform:bukkit:1.14.1")
    implementation("cc.dreamcode.platform:bukkit-config:1.14.1")
    implementation("cc.dreamcode.platform:dream-command:1.14.1")

    // -- dream-utilties --
    implementation("cc.dreamcode:utilities-adventure:2.0.2")

    // -- dream-notice --
    implementation("cc.dreamcode.notice:bukkit:1.8.3")
    implementation("cc.dreamcode.notice:bukkit-serializer:1.8.3")

    // -- dream-command --
    implementation("cc.dreamcode.command:bukkit:2.3.0")
}

tasks.withType<ShadowJar> {

    archiveFileName.set("Goxy-Alert-${project.version}.jar")
    mergeServiceFiles()

    relocate("com.cryptomorin", "cc.dreamcode.goxyalert.libs.com.cryptomorin")
    relocate("eu.okaeri", "cc.dreamcode.goxyalert.libs.eu.okaeri")
    relocate("net.kyori", "cc.dreamcode.goxyalert.libs.net.kyori")

    relocate("cc.dreamcode.platform", "cc.dreamcode.goxyalert.libs.cc.dreamcode.platform")
    relocate("cc.dreamcode.utilities", "cc.dreamcode.goxyalert.libs.cc.dreamcode.utilities")
    relocate("cc.dreamcode.command", "cc.dreamcode.goxyalert.libs.cc.dreamcode.command")
    relocate("cc.dreamcode.notice", "cc.dreamcode.goxyalert.libs.cc.dreamcode.notice")
}
