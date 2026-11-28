package daf

// R2 no-render render (2026-11-28, R2 tranche 4, roster row 40):
// include/mumpsc/btree.h::<misc> (215 LOC, crosswalk B2): the
// NATIVE BTREE GLOBAL-ARRAY HEADER - constants, platform defines
// and file-scope statics of the native btree TU. The dump proves
// the model bag holds no function bodies (the two prototypes
// are the only declarations with code elsewhere); the residue
// renders as this disposition ledger (the unit-155 precedent).
//
// CONSTANT LEDGER (every #define rides its landed pin):
// - ADSIZE 8 -> ADSIZE_D (Pb.kt:22); the _LARGEFILE_SOURCE/
//   _FILE_OFFSET_BITS 64 conditional block: the JVM carrier has
//   no off_t width edge (the RandomAccessFile 64-bit seat).
// - LINUX/DOS + USYSTEM/SYSTEM + the _MSC_VER/MSVisualC/MSVC
//   arm: platform residue; the reference build is the LINUX
//   arm (the GtkTreeAdd h-rule platform precedent).
// - GBLPERMIT 0666 -> GBLPERMIT_D (DefinesMisc.kt:80, decimal
//   438; the permit constant family).
// - MBLOCK 2048 -> MBLOCK_D (Pb.kt:21); the ADZIZE==4 rung
//   (VENDOR TYPO: ADZIZE, not ADSIZE - both rungs define MBLOCK
//   2048 anyway, so the typo is unobservable, kept ledger);
//   DBL_STR MBLOCK*2 -> DBL_STR_D and BLOCK_SPLIT MBLOCK-64 ->
//   BLOCK_SPLIT_D (BtreeX.kt:59-60); PAGE_SHIFT 11 (the MBLOCK
//   2048 rung of the ladder) -> PAGE_SHIFT_D, GBLBUF 65537 ->
//   GBLBUF_D, AMASK 0xffff (the GBLBUF 65537 rung) -> AMASK_D
//   (InterpNativeBtreeFreadx.kt:51-53); the PAGE_SHIFT/AMASK
//   ladders' other rungs are compile-time selection residue.
// - MAX_SQL_TRAN_COUNT 250: NO seat (grep-verified; the sql
//   transaction batching constant, unseated - the arm's sql
//   surface rides sqlDaf/InterpSqlBtree without the tran
//   batching).
// - the commented-out UDAT/UKEY data.dat/key.dat defines: the
//   svPtr->UDAT/UKEY fields are the per-program data/key file
//   names (the BtreeX.kt:187-188 open carriers).
//
// PROTOTYPE LEDGER:
// - int sql(...) -> sqlDaf (InterpSql.kt:64, roster row 126
//   kin) and btreeDaf (InterpSqlBtree.kt:100, row 275 kin).
// - int btree(int, unsigned char *, unsigned char *, struct
//   MSV *) -> the same btreeDaf seat (the SQLITE-build global
//   array entry that relays the btreeX native body).
//
// FILE-SCOPE STATICS LEDGER:
// - struct buffers { gblbf[MBLOCK]; gblbfx; gblmod } -> the
//   carrier class of InterpNativeBtreeFreadx.kt:57-62 (the
//   gblbf/gblbfx/gblmod fields; the bfr[] cache is the
//   unit-208 sparse-map fold the flush/allocblk helpers walk).
// - the commented-out bfr[GBLBUF] decl + gp0/gp1/gp3/gp4/gp5/
//   gproot static pointers: DEAD - grep-verified the vendor
//   corpus never names gp0..gproot past the btree.h
//   declarations (the units ride the sparse cache instead); no
//   seat, declaration-only residue.
// - gblfd/gbldat -> gblfdD (InterpNativeBtreeMisc.kt) and
//   gbldatD (BtreeX.kt:71), the RandomAccessFile key/data
//   seats; trx -> the BtreeX.kt trace lattice (TRXLIMIT_D,
//   trxmax, trace - the unit-275 pins); ReadOnly -> the
//   BtreeX.kt:68 readOnlyD pin (the READ_ONLY build guard).
//
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log row 155
// hit-reuse (the comment-only disposition); rows 6/22
// hit-reuse (every static rides its named carrier - the dead
// gp0 family stays declaration-only); rows 273/275/106
// hit-reuse (the native-btree seat family of the rendered TU).
// Dafny: EXEMPT (declaration residue; journal row).

// (no Kotlin emitted: every constant and static rides its
// landed pin or stays declaration-only as ledgered above)
