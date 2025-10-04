require /home/prashant/yocto/rasberrypi5/poky-rpi/meta/recipes-core/images/core-image-minimal.bb

SUMMARY = "LWL Image with Dynallocator"
DESCRIPTION = "LWL Image with Dynallocator"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

IMAGE_INSTALL:append = " dynallocator"