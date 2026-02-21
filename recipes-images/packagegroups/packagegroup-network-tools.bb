DESCRIPTION = "List of packages that enable networking feature"
LICENSE = "MIT"
PR = "r1"

inherit packagegroup

PACKAGES = "packagegroup-network-tools"

RDEPENDS:packagegroup-network-tools = "\
    iperf3 \
	iproute2-tc \
	iproute2-ip \
	open62541 \
	netcat-openbsd \
	openssh-sftp-server \
	tcpdump \
	perf \
	wireshark \
	python3-scapy \
	tcpreplay \
    "