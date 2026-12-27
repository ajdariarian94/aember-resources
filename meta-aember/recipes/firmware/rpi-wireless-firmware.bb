SUMMARY = "Raspberry Pi Zero 2 W Wi-Fi and Bluetooth firmware"
DESCRIPTION = "Firmware for the Pi Zero 2 W's wireless chip (CYW43436, or \
CYW43430B0 on later boards), which linux-firmware doesn't carry: \
brcmfmac files from Raspberry Pi's firmware-nonfree, the Bluetooth patch \
(.hcd) from their bluez-firmware. -wifi goes into aember's wifi package, \
-bt into the bluetooth package."
LICENSE = "Firmware-broadcom-rpi & Firmware-cypress-rpi"
NO_GENERIC_LICENSE[Firmware-broadcom-rpi] = "firmware-nonfree/debian/copyright"
NO_GENERIC_LICENSE[Firmware-cypress-rpi] = "bluez-firmware/debian/firmware/broadcom/LICENSE.cypress"
LIC_FILES_CHKSUM = " \
    file://firmware-nonfree/debian/copyright;md5=ef71bd8fbfc3d820a46061421760e8e9 \
    file://bluez-firmware/debian/firmware/broadcom/LICENSE.cypress;md5=e7ff17e065bc6d3b6d85b125db23c55b \
"

SRC_URI = " \
    git://github.com/RPi-Distro/firmware-nonfree.git;protocol=https;branch=trixie;name=wifi;destsuffix=firmware-nonfree \
    git://github.com/RPi-Distro/bluez-firmware.git;protocol=https;branch=pios/trixie;name=bt;destsuffix=bluez-firmware \
"
SRCREV_wifi = "323b1ec66b69c7b8f0f5cfa47e282d085b2e129e"
SRCREV_bt = "924fde7d1f0613d796e4512ac44ac33e4b91c4e3"
SRCREV_FORMAT = "wifi_bt"
S = "${UNPACKDIR}"

COMPATIBLE_MACHINE = "arm64-linux|arm-linux"
inherit allarch

do_configure[noexec] = "1"
do_compile[noexec] = "1"

FW = "${nonarch_base_libdir}/firmware/brcm"

do_install() {
    install -d ${D}${FW}
    # Both chip variants, generic and under the board's compatible string
    # (brcmfmac asks for brcmfmac<chip>-sdio.<compatible>.<ext> first).
    for f in ${S}/firmware-nonfree/debian/added-firmware/brcm/brcmfmac43436-sdio.* \
             ${S}/firmware-nonfree/debian/added-firmware/brcm/brcmfmac43436s-sdio.* \
             ${S}/firmware-nonfree/debian/added-firmware/brcm/brcmfmac43430b0-sdio.raspberrypi,model-zero-2-w.*; do
        install -m 0644 "$f" ${D}${FW}/
    done
    for f in BCM43430A1.hcd BCM43430B0.hcd; do
        install -m 0644 ${S}/bluez-firmware/debian/firmware/broadcom/$f ${D}${FW}/
    done
}

PACKAGES = "${PN}-wifi ${PN}-bt"
FILES:${PN}-wifi = "${FW}/brcmfmac*"
FILES:${PN}-bt = "${FW}/*.hcd"
