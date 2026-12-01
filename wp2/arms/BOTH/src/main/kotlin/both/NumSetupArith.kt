package both

// include/mumpsc/numSetup.h (the opcode-parameterized include
// fragment; the DOC twin NumSetupMisc.kt) - the add/sub/mult/
// divx kernel bodies of interp-arith.cpp:624/658/670/682.
//
// R4 stub-completion (2026-11-28, R4 tranche 4, roster row 67):
// interp-arith.cpp::<misc> (the residue family; the DOC twin
// NumSetupMisc.kt): the five include sites (add/sub/mult/divx
// of interp-arith.cpp plus the numSetup.h include itself)
// collapse into the opcode parameter exactly as the DOC
// render does. The frozen reference build config resolves the
// preprocessor lattice (h018): MULTI_PRECISION and BIGFLOAT
// are undefined, so the live arms are the hardware double
// (gcvt_wrapper) and hardware fixed point (sprintf "%d")
// sections.
//
// Excluded arms (vendor numSetup.h, translated only for the
// record as comments):
//   #ifdef BIGFLOAT (undefined): strtold long-double twins.
//   #ifdef MULTI_PRECISION (undefined): the MPFR float block
//     (static mpfr_t fa/fb/fc/zero init-once, mpfr_set_str
//     with the digit-prefix truncation fallback, the
//     NS_DIV/NS_INTDIV zero-denominator printf +
//     MumpsGlobalException throw, mpfr_add/sub/mul/div/trunc,
//     mpfr_sprintf "%.8RNg") and the GMP mpz fixed-point block
//     (mpz_init na/nb/nc, gmp_sscanf "%Zd" with the "0"
//     fallback, mpz_add/sub/mul/div, gmp_sprintf "%Zd").
//
// Live-arm behavior (numSetup.h:41-55, 218-265): NS_DIV is
// ALWAYS floating point (the #if opcode == NS_DIV gate - no
// floatstring test; vendor quirk kept); the other opcodes go
// floating only when floatstring(a) || floatstring(b) (the
// Modulo.kt floatstringC seat, real); the float arm writes
// gcvt(cf, 8, c) (the NUL-terminated cFormatG(x,8) write);
// the fixed-point arm is int aa=atoll(a), bb=atoll(b) with
// sprintf(c,"%d",cc) (the atolC seat; the int narrowing of
// the atoll result is the vendor's own, kept); NS_INTDIV
// keeps the C truncating division (not exercised by this
// residue family - no seat passes it).
//
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows
// hit-reuse: h009 (the %d and gcvt %g writes, Locale.US),
// h014 (the six residue stubs flip onto this seat), h018
// (live-arm resolution), h017 (NS_* opcode names kept from
// numSetupDefines.h); hit-adapt: h007 (the operand Char
// arrays read to the NUL with size guards - the C-string
// bound fold), h010 (double/long carriers over the C int
// arithmetic), h012 (the atoll-into-int narrowing
// quantization, journaled).
// Dafny: EXEMPT (the numSetup lattice is specified at the
// DOC-arm family level; journal row).
internal const val NS_ADD = 1 // numSetupDefines.h:1
internal const val NS_SUB = 2 // numSetupDefines.h:2
internal const val NS_MULT = 3 // numSetupDefines.h:3
internal const val NS_DIV = 4 // numSetupDefines.h:4
internal const val NS_INTDIV = 5 // numSetupDefines.h:5

// C-string read of a CharArray seat (bounds-guarded walk to
// the NUL; the h007 fold of the const char* operands).
private fun nsCstringAt(a: CharArray): String {
    var n = 0
    while (n < a.size && a[n] != '\u0000') n++
    return String(a, 0, n)
}

// sprintf-into-buffer write (c gets the digits then the NUL).
private fun nsWriteC(c: CharArray, s: String) {
    for (k in s.indices) c[k] = s[k]
    if (s.length < c.size) c[s.length] = '\u0000'
}

internal fun numSetupArith(op: Int, a: CharArray, b: CharArray, c: CharArray) {
    // floating point section: NS_DIV is always floating point
    // (the vendor #if gate); the other opcodes only when either
    // operand is a float
    if (op == NS_DIV || floatstringC(nsCstringAt(a)) != 0 ||
        floatstringC(nsCstringAt(b)) != 0
    ) {
        // hardware floating point (live arm; the BIGFLOAT
        // long-double arms via strtold are excluded per the
        // reference build)
        val af = strtodC(nsCstringAt(a))
        val bf = strtodC(nsCstringAt(b))
        val cf: Double = when (op) {
            NS_ADD -> af + bf
            NS_SUB -> af - bf
            NS_MULT -> af * bf
            NS_DIV -> af / bf
            NS_INTDIV -> kotlin.math.floor(af / bf)
            else -> af // unreachable: vendor dispatch is exhaustive
        }
        // gcvt(cf, 8, c): the NUL-terminated precision-8 write
        nsWriteC(c, cFormatG(cf, 8))
        return
    }

    // integer section - both operands are integer

    // hardware fixed point (live arm): int aa=atoll(a) - the
    // vendor's own int narrowing of the atoll result, kept
    val aa = atolC(nsCstringAt(a)).toInt()
    val bb = atolC(nsCstringAt(b)).toInt()

    when (op) {
        NS_ADD -> {
            nsWriteC(c, (aa + bb).toString())
            return
        }
        NS_SUB -> {
            nsWriteC(c, (aa - bb).toString())
            return
        }
        NS_MULT -> {
            nsWriteC(c, (aa * bb).toString())
            return
        }
        NS_DIV -> {
            // integer div actually done as flt pt above (the
            // vendor quirk: the fixed-point NS_DIV arm is
            // unreachable through the float gate)
            val af = strtodC(nsCstringAt(a))
            val bf = strtodC(nsCstringAt(b))
            nsWriteC(c, cFormatG(af / bf, 8))
            return
        }
        NS_INTDIV -> {
            // C truncating division; a zero divisor is
            // undefined behavior in the vendor (the render
            // throws the Kotlin ArithmeticException at that
            // point; divergence documented)
            nsWriteC(c, (aa / bb).toString())
            return
        }
    }
}
