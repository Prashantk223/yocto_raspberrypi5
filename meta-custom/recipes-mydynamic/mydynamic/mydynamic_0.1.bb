DESCRIPTION = "simple dynamic library for arithmetic operations"
SUMMARY = "A simple static library"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

S = "${WORKDIR}"
SRC_URI = "file://arith.c \
           file://mydynamic.h \
           file://print.c \
          "
do_compile() {
    ${CC} -c -fpic arith.c -o arith.o
    ${CC} -c -fpic print.c -o print.o
    ${CC} ${LDFLAGS} -shared -Wl,-soname,liblwl.so.1 -o liblwl.so.1.0 arith.o print.o
}
do_install() {
    install -d ${D}${libdir}
    install -m 0755 liblwl.so.1.0 ${D}${libdir}
    ln -sf liblwl.so.1.0 ${D}${libdir}/liblwl.so.1
    ln -sf liblwl.so.1.0 ${D}${libdir}/liblwl.so
    install -d ${D}${includedir}
    install -m 0644 mydynamic.h ${D}${includedir}
}

FILES_${PN} = "${libdir}/liblwl.so.1.0 ${includedir}/mydynamic.h"