DESCRIPTION = "List of packages that are commonly used in all image types"
LICENSE = "MIT"
PR = "r1"

PACKAGE_ARCH = "${TUNE_PKGARCH}"
inherit packagegroup

PACKAGES = "packagegroup-common-essential"

RDEPENDS:packagegroup-common-essential = "\
	bash \
	perl \
	gcc \
	glibc-dev \
	lua \
	i2c-tools \
	mtd-utils \
	mtd-utils-ubifs \
	dosfstools \
	init-ifupdown \
	connman \
	net-tools \
	"

