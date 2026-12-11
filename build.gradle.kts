import java.time.Instant

plugins {
  id("java-library")
  id("maven-publish")
  alias(libs.plugins.versions)
  alias(libs.plugins.jreleaser)
}

val title: String by project
val gitName: String by project
val website: String by project

// Read the version from version.txt
val appVersion = file("version.txt").readText(Charsets.UTF_8).trim()

group = "org.pageseeder.pdf"
version = appVersion
description = findProperty("description") as String?

subprojects {
  group   = rootProject.group
  version = rootProject.version

  apply(plugin = "java-library")
  apply(plugin = "maven-publish")

  configure<JavaPluginExtension> {
    // Ensure compatibility with Java 11
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11

    // Ensure that Java 11 is used by Gradle for compilation
    toolchain {
      languageVersion.set(JavaLanguageVersion.of(11))
    }

    // Generate Jars for source and javadoc for use by publishing
    withJavadocJar()
    withSourcesJar()
  }

  repositories {
    mavenCentral()
  }

  tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
  }

  tasks.named<Javadoc>("javadoc") {
    options.encoding = "UTF-8"
    (options as StandardJavadocDocletOptions).addStringOption("Xdoclint:none", "-quiet")
  }

  tasks.named<Jar>("jar") {
    manifest {
      attributes(
        "Implementation-Vendor" to "Allette Systems",
        "Implementation-Title" to project.name,
        "Implementation-Version" to appVersion,
        "Build-Timestamp" to Instant.now().toString(),
        "Created-By" to "Gradle ${gradle.gradleVersion}",
        "Built-By" to System.getProperty("user.name"),
        "Build-Jdk" to System.getProperty("java.version")
      )
    }
  }

  tasks.named<Test>("test") {
    useJUnitPlatform()
  }

  configure<PublishingExtension> {
    publications {
      create<MavenPublication>("maven") {
        from(components["java"])
        pom {
          name.set(title)
          description.set(provider { project.description })
          url.set(website)
          licenses {
            license {
              name.set("The Apache Software License, Version 2.0")
              url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
            }
          }
          organization {
            name.set("Allette Systems")
            url.set("https://www.allette.com.au")
          }
          scm {
            url.set("git@github.com:pageseeder/${gitName}.git")
            connection.set("scm:git:git@github.com:pageseeder/${gitName}.git")
            developerConnection.set("scm:git:git@github.com:pageseeder/${gitName}.git")
          }
          developers {
            developer {
              id.set("ccabral")
              name.set("Carlos Cabral")
              email.set("ccabral@allette.com.au")
            }
            developer {
              id.set("clauret")
              name.set("Christophe Lauret")
              email.set("clauret@weborganic.com")
            }
            developer {
              id.set("jbreure")
              name.set("Jean-Baptiste Reure")
              email.set("jbreure@weborganic.com")
            }
            developer {
              id.set("philipr")
              name.set("Philip Rutherford")
              email.set("philipr@weborganic.com")
            }
          }
        }
      }
    }
    // Artifacts are staged locally, then deployed to Maven Central by JReleaser
    repositories {
      maven {
        url = rootProject.layout.buildDirectory.dir("staging-deploy").get().asFile.toURI()
      }
    }
  }
}

jreleaser {
  configFile.set(file("jreleaser.toml"))
  distributions {
    subprojects.forEach { subproject ->
      register(subproject.name) {
        artifact {
          path.set(subproject.layout.buildDirectory.file("libs/${subproject.name}-${project.version}.jar"))
        }
        artifact {
          path.set(subproject.layout.buildDirectory.file("libs/${subproject.name}-${project.version}-sources.jar"))
        }
        artifact {
          path.set(subproject.layout.buildDirectory.file("libs/${subproject.name}-${project.version}-javadoc.jar"))
        }
      }
    }
  }
}

// Set Gradle version
tasks.wrapper {
  gradleVersion = "8.13"
  distributionType = Wrapper.DistributionType.BIN
}
