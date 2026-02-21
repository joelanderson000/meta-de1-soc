DESCRIPTION = "List of packages that are commonly needed for development purposes"
LICENSE = "MIT"
PR = "r1"

inherit packagegroup

PACKAGES = "packagegroup-dev-tools-essential"

RDEPENDS:packagegroup-dev-tools-essential = "\
	bash \
	devmem2 \
	e2fsprogs \
	ethtool \
	gcc \
	gcc-symlinks \
	gdb \
	gdbserver \
	git \
	linuxptp \
	pciutils \
	bc \
	python3 \
	"
