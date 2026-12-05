SUMMARY = "Fast and hermetic multi-language build system"
DESCRIPTION = "Buck2 is an extensible build system developed by Meta."
HOMEPAGE = "https://buck2.build/"
SECTION = "devel"
LICENSE = "MIT | Apache-2.0"
LIC_FILES_CHKSUM = " \
    file://LICENSE-MIT;md5=ae79e563b8a09c8fc37978f18dbaa640 \
    file://LICENSE-APACHE;md5=dcbf253b3d6d09ae7e64cb34b4d0ec33 \
    "

COMPATIBLE_HOST = "x86_64-linux"

SRC_URI = " \
    https://github.com/meta/buck2/releases/download/2026-11-15/buck2-${BUILD_ARCH}-unknown-linux-musl.zst;name=bin \
    https://raw.githubusercontent.com/meta/buck2/refs/tags/2026-11-15/LICENSE-APACHE;name=license-apache \
    https://raw.githubusercontent.com/meta/buck2/refs/tags/2026-11-15/LICENSE-MIT;name=license-mit \
"
SRC_URI[bin.sha256sum] = "0279c16e7229a484cb0e67d678ac3c6d1661648c89124917f2ae0d92472413ea"
SRC_URI[license-apache.sha256sum] = "50e6751797c50dedd75ef1b8a0d9e42f5f8472e9fbce91f34718e9f97b0c780a"
SRC_URI[license-mit.sha256sum] = "da6d3703ed11cbe42bd212c725957c98da23cbff1998c05fa4b3d976d1a58e93"

inherit native

S = "${UNPACKDIR}"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/buck2-${BUILD_ARCH}-unknown-linux-musl ${D}${bindir}/buck2
}

PACKAGES = "${PN}"
FILES:${PN} = "${bindir}/*"
