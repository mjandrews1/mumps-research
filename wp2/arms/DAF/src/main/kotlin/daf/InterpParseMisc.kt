package daf

// R3 no-render render (2026-11-28, R3 tranche 1, roster row 76):
// interp-parse.cpp::<misc> (59 LOC, vendor interp-parse.cpp
// head): the banner + include + define + prototype PRELUDE of
// the parse TU. The dump proves the model bag is EMPTY of
// function bodies: the prelude carries no file-scope state
// beyond the three token defines, and every prototyped
// function is a rostered unit rendered at its own seat. This
// chunk owns only the prelude (the InterpInterpMisc row-14
// disposition of R2T4; the parse TU's rostered bodies - the
// patrn twins of Patrn.kt, matchD of Match.kt, the xindex
// seats, patrn1SvD - are released renders).
// All derived from the pristine vendor source this session
// (vendor tarball sha256 621deb...ffdbe; physically verified:
// the chunk spans the vendor file head).
//
// PRELUDE LEDGER (single-owner notes, the unit-155 precedent):
// - the LGPL banner + the Feb 13 2026 date + the astyle note +
//   the interp.cpp banner comment (source residue, not
//   replicated).
// - includes: the SAME ladder as the InterpInterpMisc row-14
//   ledger (cite that ledger for the gtk trio platform edge,
//   the SQLITE backend define, the _INTERP_ guard, the
//   btree.h -> BtreeHMisc.kt and arith.h -> ArithHMisc.kt
//   mappings, the CSTR/USTR cast carriers, and the JVM
//   Locale/time carriers; no DAF seat re-binds them here).
// - #define OPEN_PAREN 206, COMMA 207, CLOSE_PAREN 209: the
//   paren/comma token pins of the parse scanner, consumed at
//   their point of use by the parse owner seats (the per-unit
//   consumer rule; no other DAF seat names them,
//   grep-verified).
//   VENDOR QUIRK KEPT VERBATIM: the vendor's own comment at
//   interp-parse.cpp:262 says "206 = open; 207 = close;
//   208 = comma; 209 = colon", which CONTRADICTS its own
//   defines (the defines bind 206/207/209 as paren/comma/
//   close-paren). The arm's CODED_* const family carries an
//   ALREADY-LEDGERED name/value inversion per the
//   CompilerParseMisc row ledger (CompilerParseMisc.kt:55-63);
//   the defines, not the vendor comment, are the semantic
//   truth the parse owners bind.
// - prototype roster (each rides its released or stubbed
//   seat; none is re-declared in Kotlin - the JVM domain has
//   no forward declarations):
//   lpad -> lpadDaf; substr -> substrDaf (StrmanipSubstr);
//   sigint -> sigintDaf (GlobalNodeStub); LocalName ->
//   LocalName.kt (unit 105); GlobalQuery -> GlobalQuery.kt;
//   Qsub -> qsubDaf (b7, InterpSymQsub); Qlength ->
//   Qlength.kt (unit 145); ErrorMessage -> errorMessageDaf
//   (RELEASED R2T4 at InterpSysfuncMisc.kt); zfcn -> zfcnDaf
//   (Zfcns.kt); fcn -> Fcn.kt (roster B4); xindex ->
//   xindexDaf (3-arg CompilerSys1Xindex + 5-arg
//   InterpStrmanipXindex seats); TimeOut -> the SysfuncHMisc
//   ledger seat; DirectRead -> directReadDaf (DirectRead.kt);
//   TimeOut_getstr1 -> TimeOutGetstr1.kt; _SymFree ->
//   symFreeDaf (SymFree.kt); sql -> sqlDaf (InterpSql.kt);
//   makeLock/cleanLocks -> RELEASED R2T4 (InterpLockMisc.kt);
//   patrn1 -> patrn1SvDaf, patrn -> patrnSvDaf (Patrn.kt
//   R2T3); match -> matchD (Match.kt); extern short ierr1 ->
//   the Int-return fold (R2T3 ledger).
//
// No runtime seat: the chunk carries no function bodies.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log row 155
// hit-reuse (the comment-only residue disposition; the
// CompilerFcninitMisc unit-155 precedent); row 37 hit-reuse
// (header/include residue -> KDoc disposition ledger); rows
// 65/69 hit-reuse (the Patrn.kt twins this prelude declares).
// Dafny: EXEMPT (declaration residue; journal row).

// (no Kotlin emitted: the chunk's model bag is empty per the
// dump verification; all 59 physical lines are banner/includes/
// defines/prototypes)
