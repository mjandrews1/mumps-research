package both

// int parse_(struct MSV *) - owner: interp-parse.cpp::parse_ (584 LOC;
// the DOC twin ParseInterp.kt).
//
// R4 stub-completion (2026-12-01, R4 tranche 4, roster row 64):
// interp-parse.cpp::parse_ (584 LOC; the DOC twin ParseInterp.kt):
// the Qlength expression-parser state machine (the recursive
// descent over xd with the pd1 operator/value stack; vendor entry
// commentary: 206 = open, 207 = close, 208 = comma, 209 = colon).
// The BothStubs.kt stub face (roster 93 pin, the old roster-303
// both_seq mislabel, C-015) is released: this file is the live seat.
//
// Consults (all 2026-11-28T00:00:00Z nominal): h001 (v1d vs xd
// naming domain), h006 (the pd1 stack-in-scratch discipline),
// h007 (CodedOpen 206/CodedClose 207/CodedComma 208 lattice),
// h008 (xindex trailing-NUL carriers), h011 (the numSetup.h
// divi NS_INTDIV expansion), h015 (trailing-underscore identifier
// name kept), h017 (bp = andu00bd; the and-bd[1] alias quantized
// to offset-1 helper calls throughout).
//
// Carrier folds (journal rows):
//   - bp = and svPtr->bd[1]: rendered as offset-1 helper calls on
//     sv.bd (piPut/piCstr/piMat at offset 1); every vendor bd[1]/
//     bd[2]/bd[3] write is a direct sv.bd index (same backing
//     store, no alias divergence).
//   - v1dp = and svPtr->v1d[1]: same offset-1 fold on sv.v1d; the
//     two v1dp write paths (the ZZ >127 fold, the u0024data child
//     append) mutate sv.v1d[1..] directly then are re-read, so
//     no path writes the alias and reads stale v1d (verified
//     against the vendor body).
//   - The u0024data child arm renders the SQLITE variant
//     (#if defined(SQLITE): append 1,1,0 then Mglobal(NEXT, v1dp,
//     bd, sv)); the non-SQLITE 2,1,0 child probe is carried as
//     this comment fold only (the reference build is SQLITE).
//   - divi: no arm seat; the vendor divi is the numSetup.h
//     NS_INTDIV expansion, routed to numSetupArith(NS_INTDIV,
//     ...) (owner interp-arith.cpp::divi, roster-fold journal
//     row; the NumSetupArith seat is the row-67 render).
//   - numcomp: no arm seat; private piNumcmp fold (owner
//     interp-arith.cpp::numcomp, the Interpret.kt numcompZb
//     precedent shape: floatstringC gate, strtod double compare
//     else the atoll int-truncation compare).
//   - patrn1(and jpx, and ernbr, svPtr): the caller passes a short
//     copy of xpx; the vendor never writes xpx back from the
//     copy after the call (verified at interp-parse.cpp:539-551)
//     - the caller-side xpx advance is absent in the vendor and
//     kept absent here (quirk row).
//   - CONTAINS: the vendor tests pd1[adx]==0 andu0026and bp==0;
//     bp is a pointer and never 0, so the second conjunct is
//     dead - quantized here to pd1[adx]==0 andu0026and bp[0]==0
//     (the bp[0] read is the alias-safe reading; dead-conjunct
//     journal row).
//   - The u0024G symflg arm: the outer gate admits only G/g, so
//     the SymNext else and the inner toupper=='N' test are dead
//     vendor shapes - kept verbatim with this note (journal row).
//   - The exec/nxt_operator push writes a second NUL past the
//     copied value (vendor *to=0 after the copy loop); piPut
//     writes the single terminating NUL - the extra byte is
//     scratch and never read (journal row).
//   - The ',' join, ')' close and ':' colon arms keep the
//     in-place left-shift loop shapes (the pd1 self-shifts).
//   - The INDIRECT case keeps the xd[1..] rebuild strmove and
//     the kflg spx<=1 early return.
//   - The literal "" doubling, the numeric leading-zero strip
//     with the all-zeros retreat, the QUOTE double lookup
//     opcode-then-code with the '] patch, the ']] and '**'
//     two-char folds, and the @x@( name walk with the xd
//     left-shift are kept verbatim.
//   - RAISED FLAG (PI attention): the vendor token tables carry
//     ncode[47]('/')=10 with operand[47]=1, so a raw '/' in an
//     expression diverts to scan_operand and is swallowed by
//     the numeric-continuation loop (e.g. 10/4 parses as the
//     single operand "10/4", return 0) - the DIVIDE opcode case
//     is unreachable through nchar. Similarly ncode[46]('.')=99
//     makes a mid-number '.' non-numeric (3.5 parses as "3"
//     then errors 12 at the '.' opcode insert). The identical
//     tables sit in compiler-parse.c (the DOC twin parse), so
//     this is the historical vendor table set, rendered
//     verbatim; flagged for PI review (possible upstream table
//     bug; C-020 erratum candidate; NOT corrected here per the
//     verbatim rule).
//
// Dafny: EXEMPT (the five-arm translation design renders the
// reference C verbatim into Kotlin; no Dafny twin for this unit;
// journal row).

private const val PI_OPEN_PAREN = 206.toChar() // interp-parse.cpp:80 local define

private const val PI_CODED_COLON = 209.toChar() // defines.h colon; vendor cod209[2]={209,0}

// the state machine labels (the vendor goto targets)
private const val PI_START = 0
private const val PI_NCHAR = 1
private const val PI_SCAN_OPERAND = 2
private const val PI_UN_NEST = 3
private const val PI_VAR1 = 4
private const val PI_EXEC = 5
private const val PI_NXT_EXPR = 6
private const val PI_DEC_STK = 7
private const val PI_NXT_OPERATOR = 8
private const val PI_FINISH = 9
private const val PI_SYM1 = 10

// const static unsigned char code[26] - interp-parse.cpp:271
private val piCode = intArrayOf(
    99, 99, 99, 99, 99, 99, 99, 99, 18, 19,
    99, 20, 18, 99, 99, 21, 22, 23, 99, 99,
    99, 99, 99, 99, 26, 27,
)

// const static unsigned char opcode[256] - interp-parse.cpp:277
private val piOpcode = IntArray(256).also {
    for (i in it.indices) it[i] = 99
    it[33] = 25; it[35] = 14; it[38] = 24; it[39] = 12
    it[40] = 0; it[42] = 2; it[43] = 4; it[45] = 3; it[47] = 1
    it[60] = 11; it[61] = 8; it[62] = 9; it[63] = 17; it[64] = 28
    it[91] = 15; it[92] = 13; it[93] = 16; it[95] = 7
}

// const static unsigned char ncode[256] - interp-parse.cpp:291
private val piNcode = IntArray(256).also {
    for (i in it.indices) it[i] = 99
    it[45] = 10; it[46] = 99; it[47] = 10
    for (d in 48..57) it[d] = 10
}

// const static unsigned char dcode[256] - interp-parse.cpp:305
private val piDcode = IntArray(256).also {
    for (i in it.indices) it[i] = 99
    it[0] = 10
    it[32] = 10; it[33] = 10; it[35] = 10; it[38] = 10; it[39] = 10
    it[41] = 10; it[42] = 10; it[43] = 10; it[44] = 10; it[45] = 10
    it[47] = 10
    it[58] = 10
    for (c in 60..64) it[c] = 10
    for (c in 91..95) it[c] = 10
}

// const static unsigned char operand[256] - interp-parse.cpp:319
private val piOperand = IntArray(256).also {
    for (c in 34..126) it[c] = 0
    it[33] = 2; it[34] = 1; it[36] = 1; it[37] = 1; it[38] = 2
    it[45] = 1
    for (d in 47..57) it[d] = 1
    for (c in 60..63) it[c] = 2
    for (c in 65..90) it[c] = 1
    it[91] = 2; it[93] = 2; it[94] = 1
    for (c in 97..122) it[c] = 1
}

// unsigned char[] helpers: the C-string reads/writes at offsets

// strlen at offset
private fun piStrlen(buf: CharArray, off: Int): Int {
    var i = off
    while (buf[i] != '\u0000') i++
    return i - off
}

// strmove(dst at doff, src C-string at soff) - same-buffer
// left-shifts are safe here (dst index runs below src)
private fun piMove(buf: CharArray, doff: Int, soff: Int) {
    var i = doff
    var j = soff
    while (true) {
        val c = buf[j]
        buf[i] = c
        if (c == '\u0000') break
        i++; j++
    }
}

// read the C-string at offset as a Kotlin String
private fun piCstr(buf: CharArray, off: Int): String {
    val sb = StringBuilder()
    var i = off
    while (buf[i] != '\u0000') {
        sb.append(buf[i]); i++
    }
    return sb.toString()
}

// write the String at offset with the terminating NUL (strmove)
private fun piPut(buf: CharArray, off: Int, s: String) {
    var i = off
    for (c in s) {
        buf[i] = c; i++
    }
    buf[i] = '\u0000'
}

// materialize the C-string at offset into a fresh STR_MAX buffer
// (trailing NUL included - the xindex carrier rule)
private fun piMat(buf: CharArray, off: Int): CharArray {
    val out = CharArray(STR_MAX)
    var i = off
    var j = 0
    while (buf[i] != '\u0000') {
        out[j] = buf[i]; i++; j++
    }
    out[j] = '\u0000'
    return out
}

// numcomp fold (owner interp-arith.cpp::numcomp; the
// Interpret.kt numcompZb precedent shape)
private fun piStrtodZb(s: String): Double {
    var i = 0
    while (i < s.length && (s[i] == ' ' || s[i] == '\t')) i++
    val start = i
    if (i < s.length && (s[i] == '-' || s[i] == '+')) i++
    var seen = false
    while (i < s.length && s[i] in '0'..'9') { i++; seen = true }
    if (i < s.length && s[i] == '.') {
        i++
        while (i < s.length && s[i] in '0'..'9') { i++; seen = true }
    }
    if (!seen) return 0.0
    if (i < s.length && (s[i] == 'e' || s[i] == 'E')) {
        var j = i + 1
        if (j < s.length && (s[j] == '-' || s[j] == '+')) j++
        var es = false
        while (j < s.length && s[j] in '0'..'9') { j++; es = true }
        if (es) i = j
    }
    return s.substring(start, i).toDouble()
}

// long long atoll assigned to a C int - the truncating parse
private fun piAtollTruncZb(s: String): Int {
    var i = 0
    while (i < s.length && (s[i] == ' ' || s[i] == '\t')) i++
    var neg = false
    if (i < s.length && (s[i] == '-' || s[i] == '+')) {
        neg = s[i] == '-'; i++
    }
    var v = 0L
    while (i < s.length && s[i] in '0'..'9') {
        v = v * 10 + (s[i] - '0'); i++
    }
    return (if (neg) -v else v).toInt()
}

private fun piNumcmp(aa: String, bb: String): Int {
    // if (floatstring(aa) || floatstring(bb)) - the float path
    if (floatstringC(aa) != 0 || floatstringC(bb) != 0) {
        val fa = piStrtodZb(aa)
        val fb = piStrtodZb(bb)
        if (fa == fb) return 0
        return if (fa > fb) 1 else -1
    }
    val fa = piAtollTruncZb(aa)
    val fb = piAtollTruncZb(bb)
    if (fa == fb) return 0
    return if (fa > fb) 1 else -1
}

// while (pd1[sdlim++]); - skip past the NUL (post-increment shape:
// sdlim lands one past the NUL)
private fun piSkipPastNul(buf: CharArray, from: Int): Int {
    var i = from
    while (buf[i] != '\u0000') i++
    return i + 1
}

internal fun parse_(sv: Msv): Int {

    // short ernbr, f, spx, adx, jpx, j, i, g; the C short carriers
    var spx = 0
    var adx = 0
    var jpx: Short
    var ernbr: Short
    var j: Int
    var i: Int
    var g: Int
    var f: Int
    var bbtyp: Char
    var nxtchr: Char
    var FcnArgToggle = 0

    // unsigned char s1p[40] - the operator-code stack
    val s1p = IntArray(40)

    /*
     * initialization
     */
    sv.bd[0] = '\u0000'
    sv.xpx--
    spx = 0
    sv.pd1[sv.pd1len.toInt() + 2] = '\u0000'
    sv.pd1[sv.pd1len.toInt() + 3] = '\u0000'
    sv.sdlim = sv.pd1len.toInt() + 3

    var state = PI_START

    while (true) {

        when (state) {

        PI_START -> {
            spx++
            s1p[spx] = PEMPTY // stack foundation
            state = PI_NCHAR
        }

        PI_NCHAR -> {
            sv.xpx++
            nxtchr = sv.xd[sv.xpx]
            if (nxtchr == '\u0000') { state = PI_FINISH; continue }

            if (piOperand[nxtchr.code] == 1) { state = PI_SCAN_OPERAND; continue }

            if (nxtchr == CodedOpen.toChar()) {
                spx++
                sv.sdlim = piSkipPastNul(sv.pd1, sv.sdlim)
                // p1 = and v1d[1]; p2 = and pd1[sdlim]; the copy
                // loop writes the value then CodedOpen over the
                // first NUL and a second NUL past it
                val vs = piCstr(sv.v1d, 1)
                var p = sv.sdlim
                for (c in vs) { sv.pd1[p] = c; p++ }
                sv.pd1[p] = CodedOpen.toChar()
                sv.pd1[p + 1] = '\u0000'
                s1p[spx] = OPENC
                state = PI_NCHAR
                continue
            }

            if (nxtchr == ',') {
                if (s1p[spx - 1] != OPENC) {
                    if (sv.t2 > 0) { state = PI_FINISH; continue }
                    return 16
                }
                // concatenate stack tops and add coded comma
                sv.sdlim--
                i = sv.sdlim
                while (true) {
                    val c = sv.pd1[i + 1]
                    sv.pd1[i] = c
                    if (c == '\u0000') break
                    i++
                }
                sv.pd1[i] = CodedComma
                sv.pd1[i + 1] = '\u0000'
                sv.sdlim--
                // while (pd1[sdlim--]); find new stack top start
                while (sv.pd1[sv.sdlim] != '\u0000') sv.sdlim--
                sv.sdlim--
                sv.sdlim += 2
                spx--
                state = PI_NCHAR
                continue
            }

            if (nxtchr == ')') {
                if (s1p[spx - 1] != POPEN) {
                    if (s1p[spx - 1] != OPENC) return 16
                    // fcn/array return section - join tops
                    sv.sdlim--
                    i = sv.sdlim
                    while (true) {
                        val c = sv.pd1[i + 1]
                        sv.pd1[i] = c
                        if (c == '\u0000') break
                        i++
                    }
                    sv.pd1[i] = CodedClose.toChar()
                    sv.pd1[i + 1] = '\u0000'
                    sv.sdlim--
                    while (sv.pd1[sv.sdlim] != '\u0000') sv.sdlim--
                    sv.sdlim--
                    sv.sdlim += 2
                    spx--
                    state = PI_UN_NEST
                    continue
                }
                // precedence close paren
                if (s1p[spx] != OPERAND) return 12
                // extract value from stack top
                // strmove(bp, and pd1[sdlim])
                piPut(sv.bd, 1, piCstr(sv.pd1, sv.sdlim))
                do {
                    sv.sdlim--
                } while (sv.pd1[sv.sdlim - 1] != '\u0000') // compress stack
                state = PI_DEC_STK
                continue
            }

            if (nxtchr == ':') {
                i = sv.sdlim
                do {
                    i--
                } while (sv.pd1[i - 1] != '\u0000')
                if (sv.pd1[i] != FCN ||
                    (sv.pd1[i + 1] != 's' && sv.pd1[i + 1] != 'S')) {
                    state = PI_FINISH
                    continue
                }
                sv.sdlim--
                // strmove(and pd1[sdlim], and pd1[sdlim+1]) -
                // the left-shift-by-one
                piMove(sv.pd1, sv.sdlim, sv.sdlim + 1)
                while (sv.pd1[sv.sdlim] != '\u0000') sv.sdlim--
                sv.sdlim--
                sv.sdlim += 2
                // strcat(and pd1[sdlim], cod209) - the {209,0} pair
                var p = sv.sdlim + piStrlen(sv.pd1, sv.sdlim)
                sv.pd1[p] = PI_CODED_COLON
                sv.pd1[p + 1] = '\u0000'
                spx--
                state = PI_NCHAR
                continue
            }

            if (nxtchr == ' ' || nxtchr == TAB) { state = PI_FINISH; continue }

            if (nxtchr == '^' && sv.t2 == 2 && s1p[spx] == OPERAND) {
                state = PI_FINISH
                continue
            }

            // check for delimiters in list
            spx++

            if (nxtchr == QUOTE) {
                // insert not based operator code
                sv.xpx++
                s1p[spx] = piOpcode[sv.xd[sv.xpx].code]
                if (s1p[spx] != 99) {
                    s1p[spx] = piCode[piOpcode[sv.xd[sv.xpx].code]]
                    // patch for ']]
                    if (sv.xd[sv.xpx + 1] == ']') sv.xpx++
                    if (s1p[spx] != 99) { state = PI_NCHAR; continue }
                }
                sv.xpx--
            }

            if (nxtchr == '*' && sv.xd[sv.xpx + 1] == '*') {
                // exponentiation
                sv.xpx++
                s1p[spx] = EXPONEN
                state = PI_NCHAR
                continue
            }

            if (nxtchr == ']' && sv.xd[sv.xpx + 1] == ']') {
                // collates after - becomes follows
                sv.xpx++
                s1p[spx] = FOLLOWS
                state = PI_NCHAR
                continue
            }

            // insert code
            s1p[spx] = piOpcode[nxtchr.code]
            if (s1p[spx] != 99) { state = PI_NCHAR; continue }
            sv.ErrChar = nxtchr
            return 12
        }

        PI_SCAN_OPERAND -> {
            jpx = sv.xpx.toShort()

            if (s1p[spx] == NOTPATTERN || s1p[spx] == PATTERN) {
                sv.bd[1] = '\u0000'
                val jpxA = shortArrayOf(jpx)
                val ernbrA = ShortArray(1)
                patrn1(jpxA, ernbrA, sv)
                jpx = jpxA[0]
                ernbr = ernbrA[0]
                // vendor quirk kept: xpx is NOT written back from
                // the jpx copy (interp-parse.cpp:539-551)
                if (ernbr != 0.toShort()) return ernbr.toInt()
                state = PI_EXEC
                continue
            }

            // numeric operand
            if (piNcode[sv.xd[sv.xpx].code] == 10) {
                if (sv.t0px > 0 && sv.xd[sv.xpx] == '.' &&
                    (sv.xd[sv.xpx + 1].isLetter() ||
                        sv.xd[sv.xpx + 1] == '_' ||
                        sv.xd[sv.xpx + 1] == '%')) {
                    sv.bd[1] = '.'
                    sv.xpx++
                    i = 2
                    while (true) {
                        val c = sv.xd[sv.xpx]
                        sv.bd[i] = c
                        if (!c.isLetterOrDigit()) break
                        i++; sv.xpx++
                    }
                    sv.bd[i] = '\u0000'
                    sv.xpx--
                    state = PI_EXEC
                    continue
                }
                // remove leading zeros
                while (sv.xd[sv.xpx] == '0') sv.xpx++
                if (piNcode[sv.xd[sv.xpx].code] != 10) sv.xpx-- // all zeros
                i = 1
                while (true) {
                    val c = sv.xd[sv.xpx]
                    sv.bd[i] = c
                    if (c == '\u0000' || piNcode[c.code] != 10) break
                    i++; sv.xpx++
                }
                if (i == 1 && sv.bd[1] == '.') return 9
                sv.bd[i] = '\u0000'
                sv.xpx--
                state = PI_EXEC
                continue
            }

            // literal operand
            if (sv.xd[sv.xpx] == '"') {
                j = 0
                run {
                    while (true) {
                        while (true) {
                            sv.xpx++
                            val c = sv.xd[sv.xpx]
                            if (c == '"') break
                            j++
                            sv.bd[j] = c
                            if (c == '\u0000') return 2
                        }
                        if (sv.xd[sv.xpx + 1] != '"') {
                            j++
                            sv.bd[j] = '\u0000'
                            state = PI_EXEC
                            return@run
                        }
                        sv.xpx++
                        j++
                        sv.bd[j] = '"'
                    }
                }
                continue
            }

            // variable name
            sv.v1d[1] = sv.xd[sv.xpx]
            sv.xpx++
            j = 2
            var idxinFlag = false
            run {
                while (true) {
                    if (!idxinFlag) {
                        // indirect name and indirect indices case @x@(1,1)
                        if (sv.xd[sv.xpx] == '@' && sv.xd[sv.xpx + 1] == '(' &&
                            s1p[spx] != INDIRECT) {
                            // strcpy(and xd[xpx], and xd[xpx+1]) -
                            // the left-shift-by-one over xd
                            var k = sv.xpx
                            while (true) {
                                val c = sv.xd[k + 1]
                                sv.xd[k] = c
                                if (c == '\u0000') break
                                k++
                            }
                            idxinFlag = true
                            continue
                        }
                        if (piDcode[sv.xd[sv.xpx].code] == 10) {
                            sv.v1d[j] = '\u0000'
                            sv.xpx--
                            state = PI_VAR1
                            return@run
                        }
                    }
                    idxinFlag = false
                    sv.v1d[j] = sv.xd[sv.xpx]
                    j++
                    if (sv.xd[sv.xpx] == '(') {
                        j--
                        sv.v1d[j] = '\u0000'
                        sv.xd[sv.xpx] = CodedOpen.toChar()
                        sv.xpx--
                        state = PI_START // recurse
                        return@run
                    }
                    sv.xpx++
                }
            }
            continue
        }

        PI_UN_NEST -> {
            // copy answer from stack
            do {
                sv.sdlim--
            } while (sv.pd1[sv.sdlim] != '\u0000')
            piPut(sv.v1d, 1, piCstr(sv.pd1, sv.sdlim + 1))
            do {
                sv.sdlim--
            } while (sv.pd1[sv.sdlim] != '\u0000')
            sv.sdlim++
            spx -= 2
            state = PI_VAR1
        }

        PI_VAR1 -> {
            if (sv.t0px == 1 && spx == 1) {
                spx--
                sv.t0px = 0
                return 0
            }

            // u0024piece interface
            if (sv.pd1[sv.sdlim] == FCN && sv.t0px == 1 &&
                (sv.pd1[sv.sdlim + 1] == 'P' || sv.pd1[sv.sdlim + 1] == 'p')) {
                if (sv.setname[0] == '\u0000') {
                    piPut(sv.setname, 0, piCstr(sv.v1d, 1))
                }
            }

            // u0024extract interface
            if (sv.pd1[sv.sdlim] == FCN && sv.t0px == 1 &&
                (sv.pd1[sv.sdlim + 1] == 'E' || sv.pd1[sv.sdlim + 1] == 'e')) {
                if (sv.setname[0] == '\u0000') {
                    piPut(sv.setname, 0, piCstr(sv.v1d, 1))
                }
            }

            if (sv.v1d[1] == '^') { // global var
                g = RETRIEVE

                // NO EVAL GLOBAL ZZ INTERFACE
                if (sv.pd1[sv.sdlim + 1].uppercaseChar() == 'Z' &&
                    sv.pd1[sv.sdlim + 2].uppercaseChar() == 'Z') {
                    i = 1
                    while (sv.v1d[i] != '\u0000') {
                        if (sv.v1d[i].code > 127) sv.v1d[i] = 1.toChar()
                        i++
                    }
                    piPut(sv.bd, 1, piCstr(sv.v1d, 1))
                    state = PI_EXEC
                    continue
                }

                if (sv.pd1[sv.sdlim] == FCN && s1p[spx] != INDIRECT) {
                    FcnArgToggle++
                    FcnArgToggle %= 2

                    // globals passed as references without
                    // evaluation - hidden in the BuildGlobal
                    // static array behind the <gbl> token
                    if ((sv.pd1[sv.sdlim + 1].uppercaseChar() == 'N' &&
                            sv.pd1[sv.sdlim + 1].uppercaseChar() != 'A') ||
                        sv.pd1[sv.sdlim + 1].uppercaseChar() == 'Q') {
                        g = NEXT
                        BuildGlobal(0, g, piMat(sv.v1d, 1), CharArray(STR_MAX), sv)
                        piPut(sv.bd, 1, "<gbl>")
                        state = PI_EXEC
                        continue
                    }

                    // u0024ORDER FCN
                    if (sv.pd1[sv.sdlim + 1].uppercaseChar() == 'O') {
                        i = sv.sdlim
                        while (sv.pd1[i] != '\u0000') i++
                        i--
                        if (sv.pd1[i] == PI_OPEN_PAREN) { // first argument
                            i = 1
                            while (sv.v1d[i] != '\u0000') {
                                if (sv.v1d[i].code > 127) sv.v1d[i] = 1.toChar()
                                i++
                            }
                            piPut(sv.bd, 1, piCstr(sv.v1d, 1))
                            state = PI_EXEC
                            continue
                        } else {
                            val outBuf = CharArray(STR_MAX)
                            f = Mglobal(g, piMat(sv.v1d, 1), outBuf, sv)
                            piPut(sv.bd, 1, piCstr(outBuf, 0))
                            state = PI_EXEC
                            continue
                        }
                    }

                    if (sv.pd1[sv.sdlim + 1].uppercaseChar() == 'B') {
                        g = ORDERPREV
                        BuildGlobal(0, g, piMat(sv.v1d, 1), CharArray(STR_MAX), sv)
                        piPut(sv.bd, 1, "<gbl>")
                        state = PI_EXEC
                        continue
                    }
                }

                val outBuf = CharArray(STR_MAX)
                f = Mglobal(g, piMat(sv.v1d, 1), outBuf, sv)
                piPut(sv.bd, 1, piCstr(outBuf, 0))

                // fix u0024order end string
                if (sv.pd1[sv.sdlim + 1].uppercaseChar() == 'O') {
                    if (piCstr(sv.bd, 1) == "-1") sv.bd[1] = '\u0000' // empty
                }

                // check for u0024data
                if (sv.pd1[sv.sdlim] == FCN && s1p[spx] != INDIRECT &&
                    (sv.pd1[sv.sdlim + 1] == 'D' ||
                        sv.pd1[sv.sdlim + 1] == 'd')) {
                    bbtyp = if (f == 0) '0' else '1'
                    i = piStrlen(sv.v1d, 1)
                    // child? - the SQLITE arm (the reference build)
                    sv.v1d[1 + i] = 1.toChar()
                    sv.v1d[1 + i + 1] = 1.toChar()
                    sv.v1d[1 + i + 2] = '\u0000'
                    f = Mglobal(NEXT, piMat(sv.v1d, 1), sv.bd, sv)
                    sv.bd[2] = bbtyp
                    if (f == 1) {
                        sv.bd[1] = '1'
                    } else {
                        sv.bd[1] = '0'
                    }
                    if (sv.bd[1] == '0') {
                        sv.bd[1] = sv.bd[2]
                        sv.bd[2] = '\u0000'
                    }
                    sv.bd[3] = '\u0000'
                    state = PI_EXEC
                    continue
                }

                sv.tpx = f.toLong()
                state = PI_EXEC
                continue
            }

            // built-in variables/fcns
            if (sv.v1d[1] == FCN) {
                if (sv.v1d[2] == 'd' || sv.v1d[2] == 'D') {
                    // open
                    i = 1
                    while (sv.v1d[i] != CodedOpen.toChar()) i++
                    j = 0
                    // close
                    while (true) {
                        i++
                        j++
                        val c = sv.v1d[i]
                        if (c == CodedClose.toChar()) break
                        sv.bd[j] = c
                    }
                    sv.bd[j] = '\u0000'
                    state = PI_EXEC
                    continue
                }
                if (sv.v1d[2] == 'z' || sv.v1d[2] == 'Z') {
                    val zBuf = CharArray(STR_MAX)
                    zfcn(sv.v1d, zBuf, sv)
                    piPut(sv.bd, 1, piCstr(zBuf, 0))
                } else {
                    fcn(sv)
                }
                if (sv.ierr == 0) { state = PI_EXEC; continue }
                return sv.ierr
            }

            if (sv.pd1[sv.sdlim] == FCN && s1p[spx] == OPENC &&
                (sv.pd1[sv.sdlim + 1] == 'G' || sv.pd1[sv.sdlim + 1] == 'g')) {
                // the SymNext else and the 'N' test are dead vendor
                // shapes here (outer gate admits only G/g) - kept
                if (sv.pd1[sv.sdlim + 1].uppercaseChar() == 'G') {
                    sv.symflg = SymName
                } else {
                    sv.symflg = SymNext
                }
                val outBuf = CharArray(STR_MAX)
                sym_(sv.symflg, piCstr(sv.v1d, 1), outBuf, sv)
                piPut(sv.bd, 1, piCstr(outBuf, 0))
                if (sv.pd1[sv.sdlim + 1].uppercaseChar() == 'N' &&
                    sv.bd[1] == '\u0000') {
                    piPut(sv.bd, 1, "-1")
                }
                if (sv.symflg != 0 && s1p[spx] != INDIRECT) {
                    state = PI_EXEC
                    continue
                }
                return 27
            }

            // retrieve look-up
            if (sv.v1d[1] == PREDICATEVAR) {
                piPut(sv.bd, 1, piCstr(sv.v1d, 1))
                state = PI_EXEC
                continue
            }

            if (sv.pd1[sv.sdlim] == FCN && s1p[spx] == OPENC) {
                if (sv.pd1[sv.sdlim + 1].uppercaseChar() == 'Q') {
                    // query qlength qsubscript
                    g = NEXT
                    BuildLocal(0, g, piMat(sv.v1d, 1), CharArray(STR_MAX), sv)
                    piPut(sv.bd, 1, "<lcl>")
                    state = PI_EXEC
                    continue
                }
                if (sv.pd1[sv.sdlim + 1].uppercaseChar() == 'N') {
                    g = NEXT
                    BuildLocal(0, g, piMat(sv.v1d, 1), CharArray(STR_MAX), sv)
                    piPut(sv.bd, 1, "<lcl>")
                    state = PI_EXEC
                    continue
                }
                if (sv.pd1[sv.sdlim + 1].uppercaseChar() == 'O') {
                    FcnArgToggle++
                    FcnArgToggle %= 2
                    if (FcnArgToggle == 1) {
                        g = ORDERNEXT
                        BuildLocal(0, g, piMat(sv.v1d, 1), CharArray(STR_MAX), sv)
                        piPut(sv.bd, 1, "<lcl>")
                        state = PI_EXEC
                        continue
                    }
                }
            }

            sv.symflg = SymRetrieve

            // normal variable lookup
            val outBuf = CharArray(STR_MAX)
            if (sym_(sv.symflg, piCstr(sv.v1d, 1), outBuf, sv) == null) {
                sv.symflg = 0
            } else {
                sv.symflg = 1
                piPut(sv.bd, 1, piCstr(outBuf, 0))
            }

            if (sv.pd1[sv.sdlim] != FCN) { state = PI_SYM1; continue }

            // local variable u0024DATA
            if (s1p[spx] == OPENC &&
                (sv.pd1[sv.sdlim + 1] == 'd' || sv.pd1[sv.sdlim + 1] == 'D')) {
                sv.symflg = SymData
                val outBuf2 = CharArray(STR_MAX)
                sym_(sv.symflg, piCstr(sv.v1d, 1), outBuf2, sv)
                piPut(sv.bd, 1, piCstr(outBuf2, 0))
                state = PI_EXEC
                continue
            }

            state = PI_SYM1
        }

        PI_SYM1 -> {
            // check for variable not found
            if (sv.symflg == 0) {
                var si = 1
                var k = 1
                var sj: Int
                val v1dpS = piCstr(sv.v1d, 1)
                loop@ while (true) {
                    // look for a label of the same name
                    sj = si
                    while (sv.pd1[sj] != TAB && sv.pd1[sj] != ' ') sj++
                    if (strncmpC(piCstr(sv.pd1, si), v1dpS, sj - si) == 0 &&
                        v1dpS.length == sj - si) {
                        piPut(sv.bd, 1, k.toString())
                        state = PI_EXEC
                        break@loop
                    }
                    si = si + piStrlen(sv.pd1, si) + 1
                    if (si > sv.pd1len.toInt()) break@loop
                    k++
                }
                if (state != PI_EXEC) return 17
            }

            // process value in bb or bd
            state = PI_EXEC
        }

        PI_EXEC -> {
            if (s1p[spx] != PEMPTY && s1p[spx] != POPEN && s1p[spx] != OPENC) {
                state = PI_NXT_EXPR
                continue
            }
            spx++
            sv.sdlim = piSkipPastNul(sv.pd1, sv.sdlim)
            piPut(sv.pd1, sv.sdlim, piCstr(sv.bd, 1))
            s1p[spx] = OPERAND
            state = PI_NCHAR
        }

        PI_NXT_EXPR -> {
            if (s1p[spx] == POPEN || s1p[spx] == OPERAND) return 11

            // check for number under operator
            if (s1p[spx - 1] != OPERAND) {
                when (s1p[spx]) {
                    INDIRECT -> {
                        val s = piCstr(sv.bd, 1) + piCstr(sv.xd, sv.xpx + 1)
                        piPut(sv.bd, 1, s)
                        piPut(sv.xd, 1, s)
                        spx--
                        sv.xpx = 0
                        if (sv.kflg != 0 && spx <= 1) {
                            sv.xpx = 1
                            return 0
                        }
                        state = PI_NCHAR
                    }

                    MINUS -> {
                        // unary minus
                        val bpBuf = piMat(sv.bd, 1)
                        val tmp3 = CharArray(STR_MAX)
                        piPut(tmp3, 0, "-1")
                        mult(bpBuf, tmp3, bpBuf)
                        piPut(sv.bd, 1, piCstr(bpBuf, 0))
                    }

                    NOT_NOT -> {
                        // not not
                        sv.bd[1] = if (piNumcmp(piCstr(sv.bd, 1), "0") != 0) '1' else '0'
                        sv.bd[2] = '\u0000'
                    }

                    NOT -> {
                        // unary not
                        sv.bd[1] = if (piNumcmp(piCstr(sv.bd, 1), "0") != 0) '0' else '1'
                        sv.bd[2] = '\u0000'
                    }

                    PLUS -> {
                        // unary plus
                        val bpBuf = piMat(sv.bd, 1)
                        val tmp3 = CharArray(STR_MAX)
                        piPut(tmp3, 0, "0")
                        add(bpBuf, tmp3, bpBuf)
                        piPut(sv.bd, 1, piCstr(bpBuf, 0))
                    }

                    else -> return 1
                }
                spx--
                state = PI_NXT_OPERATOR
                continue
            }

            // extract value under operator
            adx = sv.sdlim
            sv.sdlim--
            while (sv.pd1[sv.sdlim - 1] != '\u0000') sv.sdlim--

            // branch depending upon operator
            when (s1p[spx]) {
                DIVIDE -> {
                    val oBuf = piMat(sv.pd1, adx)
                    val bpBuf = piMat(sv.bd, 1)
                    divx(oBuf, bpBuf, bpBuf)
                    piPut(sv.bd, 1, piCstr(bpBuf, 0))
                }

                EXPONEN -> {
                    val bpStr = piCstr(sv.bd, 1)
                    val bpBuf = CharArray(STR_MAX)
                    expx(piCstr(sv.pd1, adx), bpStr, bpBuf)
                    piPut(sv.bd, 1, piCstr(bpBuf, 0))
                }

                MULTIPLY -> {
                    val oBuf = piMat(sv.pd1, adx)
                    val bpBuf = piMat(sv.bd, 1)
                    mult(oBuf, bpBuf, bpBuf)
                    piPut(sv.bd, 1, piCstr(bpBuf, 0))
                }

                MINUS -> {
                    val oBuf = piMat(sv.pd1, adx)
                    val bpBuf = piMat(sv.bd, 1)
                    sub(oBuf, bpBuf, bpBuf)
                    piPut(sv.bd, 1, piCstr(bpBuf, 0))
                }

                PLUS -> {
                    val oBuf = piMat(sv.pd1, adx)
                    val bpBuf = piMat(sv.bd, 1)
                    add(oBuf, bpBuf, bpBuf)
                    piPut(sv.bd, 1, piCstr(bpBuf, 0))
                }

                CONCAT -> {
                    // concatenate pd1[adx] + bp in place, then
                    // copy the result to bp
                    val s = piCstr(sv.pd1, adx) + piCstr(sv.bd, 1)
                    if (s.length + 1 >= STR_MAX) return 35 // too long
                    piPut(sv.pd1, adx, s)
                    piPut(sv.bd, 1, s)
                }

                EQUALS -> {
                    sv.bd[1] = if (piCstr(sv.pd1, adx) != piCstr(sv.bd, 1)) '0' else '1'
                    sv.bd[2] = '\u0000'
                }

                NOTEQ -> {
                    sv.bd[1] = if (piCstr(sv.pd1, adx) != piCstr(sv.bd, 1)) '1' else '0'
                    sv.bd[2] = '\u0000'
                }

                GREATER -> {
                    sv.bd[1] = if (piNumcmp(piCstr(sv.pd1, adx), piCstr(sv.bd, 1)) > 0) '1' else '0'
                    sv.bd[2] = '\u0000'
                }

                LESSTHAN -> {
                    sv.bd[1] = if (piNumcmp(piCstr(sv.pd1, adx), piCstr(sv.bd, 1)) < 0) '1' else '0'
                    sv.bd[2] = '\u0000'
                }

                INTDIVIDE -> {
                    // divi - the numSetup.h NS_INTDIV expansion
                    // (owner interp-arith.cpp::divi; the
                    // numSetupArith seat is the row-67 render)
                    val oBuf = piMat(sv.pd1, adx)
                    val bpBuf = piMat(sv.bd, 1)
                    numSetupArith(NS_INTDIV, oBuf, bpBuf, bpBuf)
                    piPut(sv.bd, 1, piCstr(bpBuf, 0))
                }

                MODULO -> {
                    val bpBuf = CharArray(STR_MAX)
                    modulo(piCstr(sv.pd1, adx), piCstr(sv.bd, 1), bpBuf)
                    piPut(sv.bd, 1, piCstr(bpBuf, 0))
                }

                CONTAINS -> {
                    // the bp==0 conjunct is dead in the vendor (a
                    // pointer never 0); quantized to bp[0]==0
                    if (sv.pd1[adx] == '\u0000' && sv.bd[1] == '\u0000') {
                        sv.bd[1] = '1'
                        sv.bd[2] = '\u0000'
                    } else {
                        val r = xindex(piMat(sv.pd1, adx), piMat(sv.bd, 1), 1)
                        sv.bd[1] = if (r == 0) '0' else '1'
                        sv.bd[2] = '\u0000'
                    }
                }

                FOLLOWS -> {
                    if (piCstr(sv.pd1, adx) <= piCstr(sv.bd, 1)) {
                        sv.bd[1] = '0'
                    } else {
                        sv.bd[1] = '1'
                    }
                    sv.bd[2] = '\u0000'
                }

                PATTERN -> {
                    val r = rpm(piCstr(sv.pd1, adx), piCstr(sv.bd, 0), sv)
                    sv.bd[1] = if (r == 0) '0' else '1'
                    sv.bd[2] = '\u0000'
                }

                NOTPATTERN -> {
                    val r = rpm(piCstr(sv.pd1, adx), piCstr(sv.bd, 0), sv)
                    sv.bd[1] = if (r == 0) '1' else '0'
                    sv.bd[2] = '\u0000'
                }

                NOTGREATER -> {
                    if (piNumcmp(piCstr(sv.pd1, adx), piCstr(sv.bd, 1)) <= 0) {
                        sv.bd[1] = '1'
                    } else {
                        sv.bd[1] = '0'
                    }
                    sv.bd[2] = '\u0000'
                }

                NOTLESS -> {
                    if (piNumcmp(piCstr(sv.pd1, adx), piCstr(sv.bd, 1)) >= 0) {
                        sv.bd[1] = '1'
                    } else {
                        sv.bd[1] = '0'
                    }
                    sv.bd[2] = '\u0000'
                }

                NOTCONTAINS -> {
                    val r = xindex(piMat(sv.pd1, adx), piMat(sv.bd, 1), 1)
                    sv.bd[1] = if (r == 0) '1' else '0'
                    sv.bd[2] = '\u0000'
                }

                NOTFOLLOWS -> {
                    if (piCstr(sv.pd1, adx) <= piCstr(sv.bd, 1)) {
                        sv.bd[1] = '1'
                    } else {
                        sv.bd[1] = '0'
                    }
                    sv.bd[2] = '\u0000'
                }

                AND -> {
                    sv.bd[1] = if (piNumcmp(piCstr(sv.bd, 1), "0") != 0 &&
                        piNumcmp(piCstr(sv.pd1, adx), "0") != 0) '1' else '0'
                    sv.bd[2] = '\u0000'
                }

                OR_K -> {
                    sv.bd[1] = if (piNumcmp(piCstr(sv.bd, 1), "0") != 0 ||
                        piNumcmp(piCstr(sv.pd1, adx), "0") != 0) '1' else '0'
                    sv.bd[2] = '\u0000'
                }

                NOTAND -> {
                    if (piNumcmp(piCstr(sv.bd, 1), "0") != 0 &&
                        piNumcmp(piCstr(sv.pd1, adx), "0") != 0) {
                        sv.bd[1] = '0'
                    } else {
                        sv.bd[1] = '1'
                    }
                    sv.bd[2] = '\u0000'
                }

                NOTOR -> {
                    if (piNumcmp(piCstr(sv.bd, 1), "0") != 0 ||
                        piNumcmp(piCstr(sv.pd1, adx), "0") != 0) {
                        sv.bd[1] = '0'
                    } else {
                        sv.bd[1] = '1'
                    }
                    sv.bd[2] = '\u0000'
                }

                else -> return 12
            }

            state = PI_DEC_STK
        }

        PI_DEC_STK -> {
            spx -= 2
            state = PI_NXT_OPERATOR
        }

        PI_NXT_OPERATOR -> {
            if (s1p[spx] != POPEN && s1p[spx] != OPENC && s1p[spx] != PEMPTY) {
                state = PI_NXT_EXPR
                continue
            }
            // push answer
            spx++
            sv.sdlim += piStrlen(sv.pd1, sv.sdlim) + 1
            // the copy loop plus the vendor's second NUL write;
            // piPut's single NUL carries the terminator
            piPut(sv.pd1, sv.sdlim, piCstr(sv.bd, 1))
            s1p[spx] = OPERAND
            state = PI_NCHAR
        }

        PI_FINISH -> {
            if (s1p[spx - 1] != PEMPTY || s1p[spx] != OPERAND) return 16
            return 0
        }

        } // when (state)

    } // while (true)

} // parse_
