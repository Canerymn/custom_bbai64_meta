SUMMARY = "BeagleBone AI-64 gelistirme imaji"
DESCRIPTION = "Ethernet, WiFi (AX210), miniDP, UART, USB ve GPIO destekli \
gelistirme imaji."
LICENSE = "MIT"

require recipes-core/images/core-image-base.bb

# Gelistirme asamasi icin. Uretime cikarken debug-tweaks KALDIRILACAK.
IMAGE_FEATURES += " \
    ssh-server-openssh \
    hwcodecs \
    tools-debug \
    debug-tweaks \
"

IMAGE_INSTALL += " \
    packagegroup-bbai64-base-net \
    packagegroup-bbai64-base-wifi \
    packagegroup-bbai64-base-gpio \
    packagegroup-bbai64-base-display \
    packagegroup-bbai64-base-tools \
"

# rootfs'te bos alan birak (MB)
IMAGE_ROOTFS_EXTRA_SPACE = "1048576"
