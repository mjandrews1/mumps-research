package both

// int mps_sqrt(char * out, char * in) - interp-arith.cpp:519
// (27 LOC; the DOC twin MpsSqrt.kt).
//
// R4 stub-completion (2026-11-28, R4 tranche 4, roster row 90):
// interp-arith.cpp::mps_sqrt (27 LOC; the DOC twin MpsSqrt.kt):
// the \u0024zsqrt seat. Three-way preprocessor conditional;
// the frozen reference build config resolves it (h018):
// MULTI_PRECISION and BIGFLOAT are both undefined, so the
// live arm is gcvt_wrapper(sqrt(strtod(in,NULL)),out).
//
// Excluded arms (vendor interp-arith.cpp, translated only
// for the record as comments):
//   #ifdef BIGFLOAT (undefined):
//     gcvt_wrapper(sqrtl(strtold(in,NULL)),out)
//   #ifdef MULTI_PRECISION (undefined): the mpf block -
//     static mpf_t x (init-once guard f=1, FLT_PRECISION
//     precision), the negative-input numcomp gate with the
//     printf banner, GlobalExceptionCode=NUMERIC_RANGE and
//     the MumpsGlobalException throw, gmp_sscanf "%Fg",
//     mpf_sqrt, gmp_sprintf "%.8RNg".
//
// Quirk of the live arm, kept: the plain-double branch has
// NO negative-input check at all (C sqrt of a negative
// yields NaN through the same path) - the guard exists only
// in the excluded MP arm, so the render has none. The
// vendor parameter name "in" is a Kotlin hard keyword: the
// shared seat carries the v1d-plus-offset idiom of the two
// zfcn call sites (bd, v1d, 1) instead (h015/h017
// keyword-collision note). The TWO private TU seats
// (BifsZfcn.kt and ZfcnsZfcn.kt, the b9/b10 cells) flip to
// one-line delegates onto this shared body (the one-render
// rule; interp-bifs.cpp:2425 and the zfcns twin pass the
// same bd/&v1d[1] pair).
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows
// hit-reuse: h009 (the gcvt %g shape, precision 8, via the
// BothNumRuntime cFormatG seat; the C gcvt NUL-terminates,
// so the write adds the terminator), h014 (the two TU stub
// flips), h017 (mps_sqrt -> mpsSqrt), h018 (live-arm
// resolution against the reference build config);
// hit-adapt: h010 (sqrt is the kotlin.math numeric
// intrinsic), h012 (the Char-domain v1d parse walks to the
// NUL with a size guard - the C-string bound fold).
// Dafny: EXEMPT (transcendental core; the live-arm lattice
// is specified at the family level; journal row).
internal fun mpsSqrtZbShared(bd: CharArray, s: CharArray, soff: Int) {
    // strtod(&s[soff], NULL): the leading numeric prefix of
    // the C string at the arg offset (bounds-guarded walk)
    var n = 0
    while (soff + n < s.size && s[soff + n] != '\u0000') n++
    val inStr = String(s, soff, n)

    // gcvt(x, 8, a) over the parsed double (the reference
    // build fp_digits=8; NUL-terminated write into bd)
    val g8 = cFormatG(kotlin.math.sqrt(strtodC(inStr)), 8)
    for (k in g8.indices) bd[k] = g8[k]
    if (g8.length < bd.size) bd[g8.length] = '\u0000'
}
