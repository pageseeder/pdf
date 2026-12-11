description = "Core PDF API"

dependencies {

  // List public coordinates of runtime dependencies of internal projects (ps-ant-pdf)
  runtimeOnly(libs.imageio.webp)
  runtimeOnly(libs.bundles.pdfbox)
  runtimeOnly(libs.commons.io)
  runtimeOnly(libs.saxon.he)

}
