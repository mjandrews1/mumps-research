package both

// void patrn1(short * jpx, short * ernbr, struct MSV * svPtr) -
// owner: interp-parse.cpp::patrn1 (vendor lines 1335-1393,
// 45 LOC; the DOC twin Patrn1Interp.kt).
//
// R4 stub-completion (2026-11-28, R4 tranche 4, roster row 3):
// interp-parse.cpp::patrn1 (45 LOC; the DOC twin
// Patrn1Interp.kt): the interpreter-side pattern-argument
// parser - the same a1285/a1283/a1281 goto web as the
// compiler-sys1 twin (roster row 7, same package, resolved
// by overload arity per h015) but over the MSV carriers
// (svPtr->xd stateVector.h:45, svPtr->bd :42, svPtr->xpx
// :56) and WITHOUT the m paren-nesting guard. The bd
// appends run at &bd[0] (the interpreter build target, no
// offset -1). goto linearization per h011 (outer loop, the
// string-walk break, the a1281 tail continue); xindex rides
// the Xindex.kt real seat; jpx/ernbr are the short*
// out-params (ShortArray(1) holders, h006); the vendor
// const-static cod210 and the fresh tmp1[2] seat as the
// local C-string carriers (h008). The interp-parse.cpp:545
// call site rides the interp parse_ stub (BothStubs,
// roster 93 pending) - the delegate-when-owner-lands pin.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows
// hit-reuse: h006, h008, h011, h014 (the parse_ call-site
// stub pin); hit-adapt: h015 (the compiler twin resolves by
// arity; the vendor "in" names do not collide here), h017
// (patrn1 keeps the vendor name).
// Vendor quirks kept (verbatim): the a1281 block assigns
// tmp1[0] BEFORE the nonzero test (the write is
// unconditional in the vendor; kept); the ernbr=2 early
// return at the NUL inside the string walk; the paired-quote
// coded 210 byte appends through the const-static carrier.
// Dafny: EXEMPT (goto web + C-string scratch surgery;
// journal row).

// interp-parse.cpp patrn1 separator set (vendor line 1374,
// byte-verbatim with the trailing NUL of the C-string domain
// the xindex seat walks) and the paired-quote coded byte
// ({210, 0}, vendor line 1339).
private val PATRN1_INT_SEP = (" ,&:!''><=[)+-*/#_" + "\u0000").toCharArray()
private val PATRN1_INT_COD210 = Char(210).toString()

// strcat at offset 0 over the CharArray build buffer (the
// &bd[0] idiom; append at the existing NUL, bounds-guarded).
private fun patrn1CatC(bd: CharArray, src: String) {
    var end = 0
    while (end < bd.size && bd[end] != '\u0000') end++
    for (k in src.indices) {
        if (end >= bd.size) return
        bd[end++] = src[k]
    }
    if (end < bd.size) bd[end] = '\u0000'
}

internal fun patrn1(jpx: ShortArray, ernbr: ShortArray, svPtr: Msv) {
    val xd = svPtr.xd
    val bd = svPtr.bd
    val tmp1 = CharArray(2)
    tmp1[0] = '\u0000'
    tmp1[1] = '\u0000'

    // a1285 (outer loop)
    outer@ while (true) {
        if (xd[jpx[0].toInt()] == '"') {
            patrn1CatC(bd, "\"")

            // a1283 (string literal walk)
            while (true) {
                jpx[0] = (jpx[0] + 1).toShort()
                if (xd[jpx[0].toInt()] == '\u0000') {
                    ernbr[0] = 2
                    return
                }
                if (xd[jpx[0].toInt()] == '"') {
                    if (xd[jpx[0].toInt() + 1] != '"') {
                        break // closing quote: fall to a1281
                    }
                    // paired quote: the coded 210 byte
                    patrn1CatC(bd, PATRN1_INT_COD210)
                    jpx[0] = (jpx[0] + 1).toShort()
                } else {
                    tmp1[0] = xd[jpx[0].toInt()]
                    patrn1CatC(bd, tmp1[0].toString())
                }
            }
            // string walk over: fall into the a1281 block
        }

        // a1281
        tmp1[0] = xd[jpx[0].toInt()] // unconditional store, kept

        if (xd[jpx[0].toInt()] != '\u0000') {
            if (xindex(PATRN1_INT_SEP, tmp1, 1) == 0) {
                patrn1CatC(bd, tmp1[0].toString())
                jpx[0] = (jpx[0] + 1).toShort()
                continue@outer // goto a1285
            }
        }

        svPtr.xpx = jpx[0].toInt() - 1
        ernbr[0] = 0
        return
    }
}
