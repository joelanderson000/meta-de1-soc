SRCREV = "35abb4f1cedc94b17b8771b39b66ff4047fe35d1"

FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append = " \
			file://qts/iocsr_config.h \
			file://qts/pinmux_config.h \
			file://qts/pll_config.h \
			file://qts/sdram_config.h \
			file://0001-Customize-u-boot-build-config-for-de1-soc.patch \
			"

do_configure:prepend () {
	install -m 0644 ${UNPACKDIR}/qts/iocsr_config.h ${S}/board/altera/cyclone5-socdk/qts
	install -m 0644 ${UNPACKDIR}/qts/pinmux_config.h ${S}/board/altera/cyclone5-socdk/qts
	install -m 0644 ${UNPACKDIR}/qts/pll_config.h ${S}/board/altera/cyclone5-socdk/qts
	install -m 0644 ${UNPACKDIR}/qts/sdram_config.h ${S}/board/altera/cyclone5-socdk/qts
}
