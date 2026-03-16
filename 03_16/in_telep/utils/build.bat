@echo off

@echo generate webpage...

pandoc ../doc/user_doc.md -o body.html

type header.txt > ../docs/index2.html
type body.html >> ../docs/index2.html
type footer.txt >> ../docs/index2.html

copy style.css ..\docs\

pause