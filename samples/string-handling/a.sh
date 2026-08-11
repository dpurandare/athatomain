ls -C1 *.c* *.C* | awk 'BEGIN {}{ print "./../cob15 " $0; }' >b.sh
chmod 755 b.sh
cp ./../c.sh .
