SUMMARY = "Install trusted certificates"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://zscaler-root-ca.crt"

S = "${WORKDIR}"

inherit allarch

do_install() {
    install -d ${D}${datadir}/ca-certificates
    install -m 0444 ${WORKDIR}/zscaler-root-ca.crt \
        ${D}${datadir}/ca-certificates/zscaler-root-ca.crt
}

FILES:${PN} += "${datadir}/ca-certificates/zscaler-root-ca.crt"
