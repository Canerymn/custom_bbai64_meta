SUMMARY = "BeagleBone AI-64 temel donanim destegi"
LICENSE = "MIT"

inherit packagegroup

PACKAGES = " \
    ${PN}-net \
    ${PN}-wifi \
    ${PN}-gpio \
    ${PN}-display \
    ${PN}-tools \
"

# --- Ethernet / genel ag ---
RDEPENDS:${PN}-net = " \
    iproute2 \
    ethtool \
    iputils \
    openssh \
"

# --- WiFi: Intel AX210 (PCIe, iwlwifi) ---
RDEPENDS:${PN}-wifi = " \
    wpa-supplicant \
    iw \
    wireless-regdb-static \
    linux-firmware-iwlwifi \
"

# --- GPIO / LED / seri port ---
RDEPENDS:${PN}-gpio = " \
    libgpiod \
    libgpiod-tools \
    i2c-tools \
    setserial \
"

# --- miniDP ekran + USB mouse ---
RDEPENDS:${PN}-display = " \
    weston \
    weston-init \
    weston-examples \
    libinput \
    evtest \
"

# --- debug araclari ---
RDEPENDS:${PN}-tools = " \
    usbutils \
    pciutils \
    devmem2 \
    htop \
"
