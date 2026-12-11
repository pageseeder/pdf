[![Maven Central](https://img.shields.io/maven-central/v/org.pageseeder.pdf/pso-pdf-core.svg?label=Maven%20Central)](https://search.maven.org/search?q=g:%22org.pageseeder.pdf%22%20AND%20a:%22pso-pdf-core%22)

# Pageseeder PDF Export import API

About this library
------------------

This library provides Apache ANT tasks to process a PDF to view using the DocumentCloud viewer.

Dependencies
------------

This library should depends on ANT 1.7 and PDFBox and its dependencies.


Testing
-------

If you want to test the code, ensure that you add all the required libraries to the ANT classpath.
The build will prompt for a PDF file that should be in the /test/pdf folder.

If ANT hangs, it may be necessary to add the following to the command-line -Djava.awt.headless=true

Copyright (c) 1999-2012 Weborganic Pty Ltd - All Rights Reserved.

Releasing
---------

The build uses Gradle 8 (Kotlin DSL) and [JReleaser](https://jreleaser.org) to publish to Maven Central
via the Sonatype Central Portal. Update `version.txt`, then:

```
./gradlew clean publish     # stage artifacts in build/staging-deploy
./gradlew jreleaserDeploy   # sign and deploy to Maven Central
./gradlew jreleaserRelease  # create the GitHub release (optional)
```

JReleaser expects the following environment variables (or `~/.jreleaser/config.properties`):
`JRELEASER_GPG_PASSPHRASE`, `JRELEASER_GPG_PUBLIC_KEY`, `JRELEASER_GPG_SECRET_KEY`,
`JRELEASER_MAVENCENTRAL_USERNAME`, `JRELEASER_MAVENCENTRAL_PASSWORD` and `JRELEASER_GITHUB_TOKEN`.

Use `./gradlew dependencyUpdates` to check for newer dependency versions.
