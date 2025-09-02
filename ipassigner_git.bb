
DESCRIPTION = "BMC scripts for Phosphor"
HOMEPAGE = "https://github.com/abhilashraju/ipassigner"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=340bb8e2a52d3a51b4914913110967a7"


SRC_URI = "git://github.com/abhilashraju/ipassigner.git;branch=main;protocol=https"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

bindir = "/usr/bin"
systemd_unitdir = "/etc/systemd/system"

# ------------------------------------------------------------
#  Systemd integration – automatically enable the unit
# ------------------------------------------------------------
inherit systemd
SYSTEMD_AUTO_ENABLE = "enable"
SYSTEMD_SERVICE_${PN} = "ipassigner.service"

do_install() {
    # Install the scripts
    install -d ${D}${bindir}
    install -m 0755 ${S}/assignip.sh ${D}${bindir}/assignip.sh
    install -m 0755 ${S}/setupsshkey.sh ${D}${bindir}/setupsshkey.sh

    # Install the systemd unit
    install -d ${D}${systemd_unitdir}
    install -m 0755 ${S}/ipassigner.service ${D}${systemd_unitdir}/ipassigner.service
}

FILES_${PN} = "${bindir}/assignip.sh ${bindir}/setupsshkey.sh ${systemd_unitdir}/ipassigner.service"