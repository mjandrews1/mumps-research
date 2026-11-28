package daf

// R3 no-render render (2026-11-28, R3 tranche 1, roster row 94):
// compiler-read.c::<misc> (30 LOC, crosswalk B1): the banner +
// include residue of the READ command converter TU. The dump
// proves the model bag is EMPTY of function bodies: the 30
// physical lines are the GPL banner comment, the May 15 2024
// date line, and four #include lines (stdio.h,
// mumpsc/memsize.h, mumpsc/compiler-macros.h,
// mumpsc/compiler-globals-ext.h). The ONLY function of the TU,
// read_code, is a roster unit and is RELEASED at ReadCode.kt
// (this chunk owns only the banner and the includes).
// All derived from the pristine vendor source this session
// (vendor tarball sha256 621deb...ffdbe; physically verified:
// the chunk spans the vendor file head).
//
// Include ledger (single-owner notes, the unit-155
// CompilerFcninitMisc precedent - the four includes are the
// same set as the other batch-banner rows; only the date line
// differs):
// - stdio.h: the java.io/kotlin.io edge carriers of the whole
//   arm (the DafCRuntime/DafCRuntimeT2 io seats).
// - mumpsc/memsize.h: the unit-164 render (MemsizeHMisc.kt).
// - mumpsc/compiler-macros.h: the unit-236 render
//   (CompilerMacrosH); macro families read per-unit by the
//   owner renders at their point of use (the per-unit consumer
//   rule; the read_code owner consumes INTERPRET/linepad there).
// - mumpsc/compiler-globals-ext.h: the CompilerGlobalsExtMisc
//   render plus the DafCompilerState carrier seats (xd/xpx/pd1/
//   sdlim/lines/at_flg the read_code owner walks).
//
// No runtime seat: the chunk carries no function bodies or
// file-scope definitions. Consults (2026-11-28T00:00:00Z,
// nominal): BASE-log row 37 hit-reuse (header/include residue
// -> KDoc disposition ledger; the CompilerFcninitMisc unit-155
// precedent of the comment-only residue renders; the R2T1
// CompilerIfMisc row-30 congener).
// Dafny: EXEMPT (declaration residue; journal row).

// (no Kotlin emitted: the unit's model bag is empty per the
// dump verification; all 30 physical lines are banner/includes)
