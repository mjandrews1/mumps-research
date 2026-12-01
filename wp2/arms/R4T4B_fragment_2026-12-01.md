=== JOURNAL NOTE ===

R4T4-B1 CLOSE (2026-12-01 session; first tranche of the
9-row R4T4-B): whole-arm gate EXIT=0 (0 errors, 178 kt; 3
edited files, no new kt), runtime smoke FAILS=0 (8 checks
plus the pb banner walk). R4 progress 47 of 51 (9 remain
-> 4 remain: parse_ 64, fcn 95, GtkTreeAdd 74+225).

ENV NOTE: the sandbox was rebuilt fresh this session
(repos at master d62690b+T4A-push, vendor sha 621deb25
verified, JDK17 corretto 17.0.21.1, kotlinc 2.1.20, all
per the rebuild recipe; the env upgrade wiped ~/b4 twice
mid-session - the second rebuild is the recorded one).

ROWS LANDED (roster row -> seat):
- 27 interp-sym.cpp::_find: real body at the BothStubs.kt
  _find seat. atoi(begin) with the negative clamp; the
  nonempty-key xindex walk adds strlen(key) (the
  u0024Find offset convention); the i > strlen(in) + 1
  zero-guard; the sprintf("%d") fold into out with NUL
  (the unit-281 _length precedent). The atoi seat is the
  private atoiC fold (libc atoi, leading-digit domain).
  Smoke: u0024Find("abcdbcd","bc",2) = "4" (xindex matches
  AT the start position; the smoke's first-draft "7"
  expectation was wrong, not the render).
- 122 interp-stem.cpp::escan: real body at the BothStubs.kt
  escan seat. The while(ending[0]) walk over the
  StemEnds carrier lists with the empty-ending sentinel
  rows; the wl - offset > 3 guard; the strcmp suffix test
  folds to escanStrEqZb with the terminating NUL part of
  the comparison (C exact-equals; a shorter/longer ending
  mismatches at the NUL, not by substring); the strmove
  replace with NUL; the wl += replen - offset re-length;
  the next break and the i = 0 re-scan restart
  vendor-verbatim. Smoke: escan("happiness",9,sEndings)
  -> "happ" (the iness row); escan("class",5,sEndings)
  -> "clas" (the final ("s",1,"",0,0) row strips the s
  and its next=0 restart rescans - the "ss" row never
  fires because 5-2=3 fails the >3 guard; vendor quirk,
  smoke-confirmed).
- 45 interp-native-btree.cpp::scanblocks: real body at
  the BtreeFreadx.kt scanblocks seat. freadx(i,
  UNMODIFIED) rides the unit-192 seat; the Key cursor
  folds to the advancing offset (the vendor static Key
  is assigned before every read - the per-frame val
  keeps the shape); the mark[2] = {MMARK, 0} two-byte
  block-end test; the strcmp(Key, BigKey) > 0 takeover
  with strcpy into BtreeRuntime.BigKey and the
  BigKeyBlock/BigKeyOffset/BigKeyLower fields; the
  memcpy(&BigKeyData, index(Key, 0) + 1, ADSIZE) folds
  to the 8-byte little-endian scanLeLongZb load; the
  ptr1 += strlen + ADSIZE + 6 step; the tail child trace
  with BigKeyParent/BigKeyParentOffset and the recursive
  scanblocks(lower). The dead is local kept as comment
  (h013). COMPILE-VERIFIED ONLY: the walk needs a live
  global file through freadx (no btree-image smoke in
  this tranche; the btreeX call site binds unchanged).
- 112 interp-native-btree.cpp::pb: real body at the
  BtreeFreadx.kt pb seat. The MBLOCK-1 trailing-zero walk
  with the vendor's test order; the printf block banner
  on System.out (h001); the per-record leInt child load
  with the advancing cursor; the MMARK block-end break
  with its "MBLOCK END MMARK]" banner; the " %s]"
  C-string print; the strlen + ADSIZE + 2 cursor step;
  the commented-out memcpy(&z)/"%x" diagnostic kept as
  comment (h013). Smoke: two-record block dumps
  " [7 hello] [9 world] [0 MBLOCK END MMARK] " then the
  close banner (the MMARK sits at the KEY position after
  the child int - the smoke's first-draft block layout
  was wrong, not the render).
- 104 interp-piece.cpp::<misc> (_piece): real body at
  the Piece.kt _pieceZb seat (140 LOC). The "-1"
  no-start-end fold skips the counter parse (the goto p1
  shape rendered as the if/else); pieceAtoiZb parses the
  counters; the k<0 || l<k guard prints the
  u0024Piece-error banner and rides sigint(100); the two
  xindex walks advance m/n per vendor; the goto piece1
  from the second walk's m<=0 arm SKIPS the m = m - k
  line (jumpPiece1 flag; vendor control flow kept
  exact); the piece1 m==0 clear-out; the setpiece=1
  rebuild arm (substr 1..k-1, the tmp[k]=1 byte and
  tmp[k+1]=0 NUL, the lhs strcat, the k+m-1 tail strcat
  under the strlen guard, the sym_/Mglobal STORE route
  on the out[0] != '^' test); the final
  substr(tmp2, out, k, m). Smoke: u0024Piece("a,b,c",",",
  2,2) = "b"; start="-1" first piece = "a"; LHS
  u0024piece(x,2)=Q over "v,w" stores x="v,Q" through the
  real sym_ seat (retrieve-verified).

GATE RECORD: server whole-arm kotlinc 2.1.20 gate EXIT=0,
0 errors, 0 warnings (178 kt) after the smoke fixes.
Smoke (in-package main over a scratch copy): FAILS=0.
scanblocks runtime smoke SKIPPED (freadx needs the live
global file; compile-verified).

RAISED FLAGS (unchanged): row 11 interp-bstring.cpp::
<misc> (newBstring/bcatchr TODO stubs at
ParseCount.kt:71/:82) still blocks the rpm/perlmatch
runtime path. Row 18 extract2C stays RAISED. The
GlobalNode order/kill/data/value/setValue seats are
STILL TODO.

REMAINING R4T4-B2 (4 rows): 64 interp-parse.cpp::parse_
(584 LOC, the expression parser over the Msv state -
opcode/ncode/dcode/operand tables, patrn1 ride, sym_/
Mglobal/BuildGlobal/BuildLocal/zfcn/fcn routes; numcomp
needs a private fold citing the interp-arith owner, the
Interpret.kt numcompZb precedent); 95
interp-fcn.cpp::fcn (775 LOC, the u0024u0024FUNCTION
ScanParse/Interpret/AllocSV environment plus the
~30-arm u0024-function switch); 74+225 GtkTreeAdd (GTK
platform edge - PI consult at that seat); the GlobalNode
seats. Dafny: all EXEMPT (journal rows).

=== SPLICE INSTRUCTIONS ===

1. Verify the mirrored files (md5 -q on the Mac; server
   md5s in the session chat), then:
   sed -n '/^=== JOURNAL NOTE ===$/,/^=== SPLICE INSTRUCTIONS ===$/p' wp2/arms/R4T4B_fragment_2026-12-01.md | sed '1d;$d' >> wp2/arms/ARM_WORKING_NOTES.md
2. cd wp2/arms/BOTH && gradle build  (per-arm gradle; no
   repo-root wrapper).
3. Commit + push (3 kt + the events CSV + this fragment
   kept in-tree).
