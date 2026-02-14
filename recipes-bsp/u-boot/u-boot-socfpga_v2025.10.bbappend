SRCREV = "a0db71cfad37d884e57fd49299b84df214bae9fd"

FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append = " \
			file://qts/iocsr_config.h \
			file://qts/pinmux_config.h \
			file://qts/pll_config.h \
			file://qts/sdram_config.h \
			file://0001-Customize-u-boot-build-config-for-de1-soc.patch \
			"

do_configure:prepend () {
	install -m 0644 ${WORKDIR}/qts/iocsr_config.h ${S}/board/altera/cyclone5-socdk/qts
	install -m 0644 ${WORKDIR}/qts/pinmux_config.h ${S}/board/altera/cyclone5-socdk/qts
	install -m 0644 ${WORKDIR}/qts/pll_config.h ${S}/board/altera/cyclone5-socdk/qts
	install -m 0644 ${WORKDIR}/qts/sdram_config.h ${S}/board/altera/cyclone5-socdk/qts
}
