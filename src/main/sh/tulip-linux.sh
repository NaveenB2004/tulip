#!/usr/bin/bash
ARCH=$(uname -m)
SRCF="src/main/c/linux/tulip-linux.c"
DST="src/main/resources/org/cyanworks/tulip/libtulip"
DSTF="$DST/libtulip-linux-$ARCH.so"

if [[ -f "$DSTF" ]]; then
  rm -f "$DSTF"
fi

mkdir -p "$DST"

gcc -c -fPIC "$SRCF" -o libtulip.o
gcc -shared -o "$DSTF" libtulip.o
rm -f libtulip.o