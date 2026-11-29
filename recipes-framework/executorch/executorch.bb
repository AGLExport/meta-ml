SUMMARY = "On-device AI across mobile, embedded and edge for PyTorch"
DESCRIPTION = "\
    Deploy PyTorch models directly to edge devices. Text, vision, \
    and audio AI with privacy-preserving, real-time inference — \
    no cloud required.\
    "
HOMEPAGE = "https://executorch.ai/"
BUGTRACKER = "https://github.com/pytorch/executorch/issues"
SECTION = "base"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=da6742972636cd56d418bee2df32b873"

DEPENDS:append = " buck2-bin-native python3-pip-native flatbuffers24-native"

PV = "1.6.0"
SRC_URI = " \
    gitsm://github.com/pytorch/executorch.git;protocol=https;branch=release/1.6 \
"

SRCREV = "4776f71b6f0daa5dfc7d758d5836fc1cc0d40154"

BB_GIT_DEFAULT_DESTSUFFIX = "${BPN}"
S = "${UNPACKDIR}/${BPN}"

inherit cmake python3native

do_configure:prepend(){
    # install required modules
    pip3 install pyyaml torch==2.15.0
}

EXTRA_OECMAKE:append = "\
    -DBUCK2=buck2 \
    -DEXECUTORCH_BUILD_EXECUTOR_RUNNER=ON \
    -DEXECUTORCH_BUILD_HOST_TARGETS=OFF \
    -DEXECUTORCH_ENABLE_EVENT_TRACER=OFF \
    -DCMAKE_BUILD_TYPE=Release \
    -DFLATC_EXECUTABLE=${STAGING_BINDIR_NATIVE}/flatc \
"

FILES:${PN} += " \
    ${prefix}/share/cpuinfo/* \
    ${libdir}/* \
    ${includedir}/* \
"

FILES:${PN}-dev += " \
    ${prefix}/share/cpuinfo/* \
    ${libdir}/* \
    ${libdir}/*.a \
    ${includedir}/* \
"
