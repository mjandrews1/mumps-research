package daf

// R2 no-render render (2026-11-28, R2 tranche 4, roster row 38):
// include/mumpsc/arith.h::<misc> (47 LOC, crosswalk B2): the
// arithmetic PROTOTYPE header of the runtime library. The dump
// proves the model bag is a declaration roster plus one constant
// - no function bodies; the residue renders as this disposition
// ledger (the unit-155 precedent).
//
// PROTOTYPE LEDGER, per seat:
// - void Mltoa(long, unsigned char *) -> mltoaDaf
//   (InterpArithMltoa.kt:25, roster row 291).
// - add(const char*,const char*,char*) -> addDaf RAISED stub
//   (MpstimeMain.kt:70, blame interp-arith.cpp::add via
//   arith.h:48); add1/add3 (the long/double scalar twins): NO
//   DAF seat names them (grep-verified; declaration-only
//   residue).
// - sub -> subDaf RAISED stub (MpstimeMain.kt:74, via
//   arith.h:51).
// - mult -> multDaf (CompilerSys1Misc.kt:116, the compiler-sys1
//   TU render; the interp-arith mult body is the numSetup.h
//   include lattice of NumSetupHMisc.kt, row 4); mult1: no seat.
// - divx -> divxDaf (LibmpscppMisc4.kt:66); modulo -> the
//   Modulo.kt unit-174 render; divi -> NO seat (grep-verified:
//   only the emitted-C text of the operator sites could name
//   it; declaration-only residue).
// - expx -> the Expx.kt unit-140 render.
// - mps_abs -> MpsAbsD; mps_sqrt -> MpsSqrtD; mps_floor ->
//   mpsFloorD; mps_ceil -> mpsCeilD; mps_trunc -> mpsTruncD;
//   mps_log2 -> MpsLog2D; mps_log10 -> the unit-132 render;
//   mps_log -> MpsLogD; mps_cos -> MpsCosD; mps_acos ->
//   MpsAcosD (the R1 T1 release); mps_tan -> MpsTanD; mps_atan
//   -> mpsAtanD (the R1 T5 render); mps_sin -> MpsSinD; mps_asin
//   -> MpsAsinD; mps_exp -> mpsExpD (Zfcns.kt:2312); mps_exp2 ->
//   mpsExp2D; mps_exp10 -> MpsExp10D (the R1 T1 release);
//   mps_justify -> mpsJustifyDaf (MpsJustify.kt:32, the R1 T1
//   release); mps_pow -> NO seat (grep-verified,
//   declaration-only residue).
// - numcomp -> numcompDaf (Numcomp.kt:34, the R1 T6 release);
//   numcomp1 -> NO Kotlin seat (the emitted-C text of
//   CompilerParseC conditions names it; declaration-only);
//   numcomp2 -> numcomp2D (MpstimeMisc.kt:59, the unit-272 fold
//   - the INLINE header body, rendered there).
// - cannon -> cannonD (Cannon.kt:33, roster row 240; the
//   interp-parse twin owner, the compiler-sys1 twin adjudicated
//   no-render BOTH).
// - the UNIX arm void itoa(int, unsigned char *, int) ->
//   itoaD (CompilerSys1Misc.kt:65, the K&R tail fold of the
//   compiler-sys1 TU; arith.h declares the same C symbol).
//
// CONSTANTS: FLT_PRECISION 72 - consumed ONLY by the DEAD
// MULTI_PRECISION mpfr lattice (NumSetupHMisc.kt row 4 comment
// fold; the reference build never defines MULTI_PRECISION), no
// seat.
// The #if HAVE_GMP/HAVE_MPFR gmp.h/mpfr.h conditional includes:
// DEAD on the reference build (the Modulo/Expx lattice
// discipline).
//
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log row 155
// hit-reuse (the prototype-roster disposition precedent);
// rows 6/22 hit-reuse (declaration-only residue); rows 39/40
// hit-reuse (the dead MULTI_PRECISION lattice).
// Dafny: EXEMPT (declaration residue; journal row).

// (no Kotlin emitted: the residue is a prototype roster; every
// declared symbol rides its named seat or stays
// declaration-only as ledgered above)
