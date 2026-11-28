package daf

// R3 no-render render (2026-11-28, R3 tranche 2, roster row 67):
// interp-arith.cpp::<misc> (118 LOC, crosswalk unit 90, complex
// stratum B3): the banner + include + preprocessor residue of
// the Mumps runtime arithmetic library TU. The chunk is the
// LEADING residue up to the first function body (Mltoa at
// vendor line 83 - the chunker cut; the DOC-arm congener
// InterpArithMisc.kt, doc_seq 59, renders the same cut). The
// dump proves the model bag is EMPTY of function bodies: every
// post-cut function of the TU is a rostered unit with its own
// seat. No Kotlin emitted (the unit-155 disposition; the R2T1
// CompilerIfMisc precedent).
// All derived from the pristine vendor source this session
// (vendor tarball sha256 621deb...ffdbe; physically verified:
// the chunk spans the vendor file head).
//
// PRELUDE LEDGER (single-owner notes):
// - the GPL banner (Mumps Bioinformatics Software Library,
//   O'Kane 2003-2025) + the June 16 2025 date + the astyle note
//   + the arith.c purpose prose (source residue, not
//   replicated).
// - includes: iostream (the java.io/kotlin.io edge carriers),
//   stdio/stdlib/string/limits (the DafCRuntime carriers),
//   math.h (the java.lang.Math seats the Mps* renders bind),
//   mumpsc/defines.h (DefinesMisc.kt), mumpsc/fcns.h (the
//   per-unit consumer rule: the ifdef-guard ladder rides each
//   consumer seat), mumpsc/libmpscpp.h (LibmpscppHMisc.kt),
//   mumpsc/numSetupDefines.h (NumSetupHMisc.kt, released R2T4).
// - using namespace std: JVM domain, no seat.
// - the floatSize comment (BIGFLOAT if present): resolved
//   UNDEFINED on the reference build (the H-018 arm-resolution
//   rule; Expx.kt ledgers the same MPFR mpz ladder as the
//   never-taken #else arm).
// - #define intLong: the 32-bit int arm, kept as ledger only
//   (the DAF seats bind Int/Long explicitly; no seat reads it).
// - void sigint(int) prototype: the sigintDaf seat
//   (GlobalNodeStub; the same C-ABI entity the R2T4
//   InterpSysfuncMisc relays bind).
// - #define NO 0 / #define YES 1: the boolean-sentinel pair;
//   the DAF seats bind Boolean/Int literals at their point of
//   use (the per-unit consumer rule; no other DAF seat names
//   NO/YES, grep-verified).
// - the GCVT arms: on the reference build GCVT is DEFINED and
//   BIGFLOAT UNDEFINED, so the live gcvt_wrapper shape is
//   gcvt(x, 8, a), which the mps renders fold to the plain
//   %.8g sprintf shape (the MpsAtan.kt:14 hit-reuse
//   precedent, shared by the MpsCos/MpsSin/MpsTruncCeil
//   family); the #else sprintf arms and the BIGFLOAT/
//   MULTI_PRECISION sandwich are the never-taken arms
//   (ledgered, the H-018 rule).
//
// POST-CUT OWNER LEDGER (each is a rostered unit with its own
// seat; no duplicates here): Mltoa -> mltoaDaf
// (InterpArithMltoa.kt:25, roster row 291, cited by the
// ArithHMisc.kt R2T4 ledger); the mps_* family -> the Mps*
// renders (MpsAtan, MpsCos, MpsSin, MpsAcos, MpsSqrt, MpsFloor,
// MpsTruncCeil, MpsExp10, ...); floatstring -> the
// floatstringDaf named-owner stub (Modulo.kt:49; a static
// inline at interp-arith.cpp:597, not a corpus unit); mult ->
// multDaf (Cannon.kt raised named stub; not a corpus unit -
// the same owner the BOTH-arm audit cites for this row).
//
// No runtime seat: the chunk carries no function bodies.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log row 155
// hit-reuse (the comment-only residue disposition); row 37
// hit-reuse (header/include residue -> KDoc disposition
// ledger); row 67 hit-reuse (the MpsSqrt congener of this same
// TU); row 37 hit-reuse (Modulo.kt floatstringDaf precedent).
// Dafny: EXEMPT (declaration residue; journal row).

// (no Kotlin emitted: the chunk's model bag is empty per the
// dump verification; all 118 physical lines are banner/includes/
// defines/prototypes up to the Mltoa cut)
