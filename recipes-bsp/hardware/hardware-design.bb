DESCRIPTION = "FPGA Hardware Design for DE1-SoC"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302" 

PACKAGE_ARCH = "${MACHINE_ARCH}"
PV = "1.0${PR}" 

inherit deploy

RBF_NAME = "soc_system.rbf"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI:append := " \
			file://${RBF_NAME} \
			"  

S = "${WORKDIR}/sources"
UNPACKDIR = "${S}"

PROVIDES = "virtual/bitstream"

do_install () {
	install -D -m 0644 ${WORKDIR}/sources/${RBF_NAME} ${D}/images/${MACHINE}/${RBF_NAME}
}

do_deploy () {
	install -D -m 0644 ${WORKDIR}/sources/${RBF_NAME} ${DEPLOY_DIR}/images/${MACHINE}/${RBF_NAME}
}

FILES:${PN} += "/images/${MACHINE}"

addtask install after do_configure before do_deploy
addtask deploy after do_install
