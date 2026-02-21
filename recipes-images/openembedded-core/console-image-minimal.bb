require recipes-core/images/core-image-minimal.bb
# require core-image-essential.inc

DEPENDS:append = "glibc"

IMAGE_INSTALL:append = " packagegroup-custom-essential"
IMAGE_INSTALL:append = " packagegroup-custom-networking"
IMAGE_INSTALL:append = " packagegroup-custom-devtools"

IMAGE_INSTALL:append = " hardware-design"

export IMAGE_BASENAME = "dev-console-image"