DESCRIPTION = "simple static library for arithmetic operations"
SUMMARY = "A simple static library"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

S = "${WORKDIR}"
SRC_URI = "file://arith.c \
           file://mystatic.h \
           file://print.c \
          "
do_compile() {
    ${CC} -c arith.c -o arith.o
    ${CC} -c print.c -o print.o
    ar rcs libmystatic.a arith.o print.o
}
do_install() {
    install -d ${D}${libdir}
    install -m 0644 libmystatic.a ${D}${libdir}
    install -d ${D}${includedir}
    install -m 0644 mystatic.h ${D}${includedir}
}

FILES_${PN} = "${libdir}/libmystatic.a ${includedir}/mystatic.h"