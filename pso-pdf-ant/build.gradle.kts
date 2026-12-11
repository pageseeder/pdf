description = "ANT tasks and definition for PDF API"

dependencies {

  implementation(project(":pso-pdf-core"))

  implementation(libs.fop.core)
  implementation(libs.jeuclid.core)
  implementation(libs.bundles.pdfbox)
  implementation(libs.commons.io)

  implementation(libs.jeuclid.fop) {
    isTransitive = false
    because("Depends on FOP 2.3")
  }

  compileOnly(libs.ant)

  testImplementation(libs.ant)
  testImplementation(platform(libs.junit.bom))
  testImplementation(libs.junit.jupiter)
  testImplementation(libs.hamcrest)
  testImplementation(libs.xmlunit.core)
  testImplementation(libs.xmlunit.matchers)
  testRuntimeOnly(libs.junit.platform.launcher)

}
