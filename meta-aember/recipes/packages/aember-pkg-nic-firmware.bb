SUMMARY = "aember package: Realtek NIC firmware"
DESCRIPTION = "linux-firmware's rtl_nic files: the PHY patches the r8169 \
driver (built into x64, the NIC of most PCs) loads when the interface \
comes up. Without them most RTL8111/8168/8125 chips still work, some \
link poorly. Loaded after the root switch, so a package (not the \
initramfs) is enough."

AEMBER_PACKAGE = "nic-firmware"
AEMBER_PACKAGE_INSTALL = "linux-firmware-rtl-nic"

inherit aember-package
