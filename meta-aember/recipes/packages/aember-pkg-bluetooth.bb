SUMMARY = "aember package: Bluetooth (BlueZ + D-Bus)"
DESCRIPTION = "bluetoothd with the network plugin (PAN: internet through a \
phone's Bluetooth tethering), the D-Bus system bus it is driven over, and \
on aarch64 the Pi Zero 2 W's Bluetooth firmware. The kernel's Bluetooth \
modules (bluetooth, hci_uart, bnep) come with the kernel asset; a board \
lists them in modules.json. No bluetoothctl/btmgmt: they link GNU \
readline (GPL-3.0-or-later; see the connman package)."

AEMBER_PACKAGE = "bluetooth"
AEMBER_PACKAGE_INSTALL = "bluez5 dbus dbus-common"
AEMBER_PACKAGE_INSTALL:append:aarch64 = " rpi-wireless-firmware-bt"
AEMBER_PACKAGE_USERS = "messagebus"
AEMBER_PACKAGE_DROP:append = " \
    usr/bin/dbus-launch usr/bin/dbus-run-session \
    usr/bin/dbus-update-activation-environment usr/bin/dbus-cleanup-sockets \
    usr/libexec/dbus-daemon-launch-helper \
    etc/dbus-1/session.conf usr/share/dbus-1/session.conf \
"
# Paired devices and keys; D-Bus's machine id.
AEMBER_PACKAGE_DIRS = "/var/lib/bluetooth:0700 /var/lib/dbus:0755"

inherit aember-package
