package daf

// R2 no-render render (2026-11-28, R2 tranche 4, roster row 4):
// include/mumpsc/numSetup.h::<misc> (212 LOC, crosswalk B1):
// the ARITHMETIC OPERATOR MACRO BODY of the runtime - numSetup.h
// is an included body fragment, not a header of declarations:
// each arithmetic operator of interp-arith.cpp #defines opcode
// to one of NS_ADD/NS_SUB/NS_MULT/NS_DIV/NS_INTDIV and includes
// this file (the five include sites: interp-arith.cpp:626/660/
// 672/684/770 - physically verified this session; numSetupDefines.h
// carries the opcode enum at interp-arith.cpp:49).
//
// THE LATTICE (the dump proves the model bag holds NO callable
// surface of its own - every statement lands inside the including
// operator body; the residue renders as this disposition ledger):
// - the floating-point gate: the NS_DIV include arm enters above
//   the floatstring(a)||floatstring(b) gate (division is always
//   float); the other four operators run the gate - the gate
//   rides floatstringDaf (Modulo.kt, the interp-arith.cpp:597
//   static inline, non-roster named stub) at the FIVE owner
//   bodies' seats.
// - MULTI_PRECISION: false on the reference build (config.h
//   HAVE_GMP/HAVE_MPFR not defined; the Modulo/Expx dead-lattice
//   precedents) - the whole mpfr_t fa/fb/fc/zero init-once
//   lattice, the mpfr_set_str parse-fail truncate-rebind arms,
//   the %.8RNg mpfr_sprintf print, and the NS_DIV/NS_INTDIV
//   zero-denominator printf + GlobalExceptionCode=NUMERIC_RANGE
//   + throw MumpsGlobalException arms are DEAD, carried as this
//   comment fold. The live zero-denominator guard of the arm is
//   the GlobalExtract/MpsSqrt NUMERIC_RANGE seat family when a
//   rendered owner reaches it.
// - BIGFLOAT: false on the reference build - the long-double
//   strtold/gcvt arms are DEAD at all five sites.
// - the hardware float arms: strtod(a/b,NULL) -> DafCRuntime.strtod;
//   cf=af op bf; gcvt_wrapper(cf,c) -> the %.8g fmt8g family
//   (the Expx row-41/43 verification: gcvt(x,8), no appended
//   decimal point); NS_INTDIV floors (floor(af/bf)).
// - the integer section (both operands integer): atoll(a)/
//   atoll(b) -> the Int-domain atoll folds of the rendered
//   owners (the Modulo row-28 atoi precedent; the Numcomp
//   atollTruncD fold); cc=aa op bb; sprintf(c,"%d",cc) -> the
//   Int toString fold; NS_INTDIV the C '/' int division; the
//   NS_DIV arm inside the INTEGER section ALSO does the
//   floating-point divide (the vendor comment "divide - integer
//   div actually done as flt pt above" - the divide operator is
//   float in both sections, quirk kept at the div owner).
// - the mpz_t na/nb/nc init-once lattice: DEAD (MULTI_PRECISION
//   false), same comment fold.
//
// The five OWNING operator bodies and their DAF seats: add ->
// addDaf (MpstimeMain.kt:70, raised stub, blame interp-arith.cpp
// via arith.h:48); sub -> subDaf (MpstimeMain.kt:74, via
// arith.h:51); mult -> multDaf (CompilerSys1Misc.kt:116); divx ->
// divxDaf (LibmpscppMisc4.kt:66); the int-division owner rides
// the emitted-C text of the operator sites (ForCode/CompilerParseC
// emit add/sub/mult/numcomp into generated C). modulo (the NS
// opcode's modulo kin, interp-arith.cpp:697 via the Modulo.kt
// unit-174 render) and expx (Expx.kt unit-140) own their own
// ifdef lattices, not this include.
//
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log row 155
// hit-reuse (the residue disposition of the CompilerFcninitMisc
// unit-155 precedent - the fragment body has no callable seat of
// its own); rows 39/40 hit-reuse (the dead MULTI_PRECISION/
// BIGFLOAT lattice discipline of the Modulo/Expx renders);
// rows 41/43 hit-reuse (gcvt_wrapper -> fmt8g); row 37
// hit-reuse (floatstringDaf); rows 6/22 hit-reuse (the include
// fragment carries no file-scope state).
// Dafny: EXEMPT (macro include fragment; journal row).

// (no Kotlin emitted: the 212 physical lines are an included
// body fragment; every statement lands inside the five owning
// operator bodies of interp-arith.cpp, whose seats are listed
// in the ledger above)
