SUMMARY = "aember package: sound (ALSA)"
DESCRIPTION = "aplay and amixer with the ALSA library and its configuration, \
for boards with a sound card (e.g. the I2S amplifier overlay \
aember-max98357a). The kernel's sound modules come with the kernel asset; \
a board lists them in modules.json."

AEMBER_PACKAGE = "sound"
AEMBER_PACKAGE_INSTALL = "alsa-utils-aplay alsa-utils-amixer alsa-conf"

inherit aember-package
