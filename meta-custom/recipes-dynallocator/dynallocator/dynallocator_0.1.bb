SUMMARY = "bitbake-layers recipe"
DESCRIPTION = "Recipe adding dynamic memory allocator to rootfs"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"
#file://Makefile
SRC_URI = "file://css.h \
           file://glthread.c \
           file://glthread.h \
           file://mm.c \
           file://mm.h \
           file://README.md \
           file://test.c \
           file://testapp.c \
           file://uapi_mm_new.h \
           file://uapi_mm_old.h \
           file://uapi_mm.h \
          "

S = "${WORKDIR}"
do_compile() {
    # Compile glthread.c
    ${CC} ${CFLAGS} -c ${S}/glthread.c -o ${B}/glthread.o

    # Compile mm.c
    ${CC} ${CFLAGS} -c ${S}/mm.c -o ${B}/mm.o

    # Compile testapp.c
    ${CC} ${CFLAGS} -c ${S}/testapp.c -o ${B}/testapp.o

    # Link all object files to create the dynallocator binary
    ${CC} ${LDFLAGS} ${B}/glthread.o ${B}/mm.o ${B}/testapp.o -o ${B}/dynallocator
}
do_install() {
    install -d ${D}${bindir}
    install -m 0755 dynallocator ${D}${bindir}/
    install -d ${D}${includedir}
    install -m 0644 mm.h ${D}${includedir}/
    install -d ${D}${datadir}/dynallocator
    install -m 0644 README.md ${D}${datadir}/dynallocator/
}

IMAGE_INSTALL:append = " dynallocator"

python do_display_banner() {
    bb.plain("***********************************************");
    bb.plain("*                                             *");
    bb.plain("*  Example recipe created by bitbake-layers   *");
    bb.plain("*                                             *");
    bb.plain("***********************************************");
}

addtask display_banner before do_build
