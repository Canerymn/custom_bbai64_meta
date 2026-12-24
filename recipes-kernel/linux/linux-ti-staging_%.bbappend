FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI:append:beaglebone-ai64 = " file://bbai64-wifi.cfg"

# TI kernel tarifi kernel-yocto kullanmiyor; fragment'ler merge_config.sh ile
# uygulaniyor ve bu degiskenden okunuyor. Tam yol vermek zorunlu.
KERNEL_CONFIG_FRAGMENTS:append:beaglebone-ai64 = " ${WORKDIR}/bbai64-wifi.cfg"
