DESCRIPTION = "Package groups to support developement on DE1-SoC"
LICENSE = "MIT"
PR = "r1"

PACKAGE_ARCH = "${TUNE_PKGARCH}"
inherit packagegroup

PACKAGES = "\
        ${PN}-essential \
        ${PN}-devtools \
        ${PN}-networking \
        "

RDEPENDS:${PN}-essential: = "\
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

RDEPENDS:${PN}-devtools = "\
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

RDEPENDS:${PN}-networking = "\
    iperf3 \
	iproute2-tc \
	iproute2-ip \
	netcat-openbsd \
	openssh-sftp-server \
	tcpdump \
	perf \
	wireshark \
	tcpreplay \
    "