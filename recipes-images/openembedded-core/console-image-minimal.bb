# require recipes-core/images/core-image-minimal.bb
# require core-image-essential.inc

# DEPENDS:append = "glibc"
# RDEPENDS:${PN}:append = " glibc"

# IMAGE_INSTALL:append = " packagegroup-common-essential"
# IMAGE_INSTALL:append = " packagegroup-network-essential"
# IMAGE_INSTALL:append = " packagegroup-core-ssh-openssh"

IMAGE_INSTALL:append = " hardware-design"

# export IMAGE_BASENAME = "console-image-minimal"

inherit image