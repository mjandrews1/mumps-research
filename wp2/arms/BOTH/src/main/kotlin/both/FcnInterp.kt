package both

// void fcn(MSV *) - owner: interp-fcn.cpp::fcn (775 LOC; the DOC
// twin FcnInterp.kt).
//
// R4 stub-completion (2026-12-02, R4 tranche 4, roster row 95):
// interp-fcn.cpp::fcn (775 LOC; the DOC twin FcnInterp.kt): the
// intrinsic-function dispatcher - the u0024u0024FUNCTION
// extrinsic-call arm (ScanParse + AllocSV + Interpret) and the
// opcode-switch over the u0024-intrinsic family (u0024extract,
// u0024ascii, u0024char, u0024find/u0024fnumber, u0024justify/u0024job, u0024len, u0024piece,
// u0024select/u0024storage, u0024test/u0024text/u0024translate, u0024random/u0024reverse,
// u0024x, u0024y, u0024io, u0024horolog, u0024get, the u00241-u00249 perl
// back-reference codes, u0024name/u0024next/u0024noerr, u0024query/u0024qlength/
// u0024qsubscript, u0024order, and the u0024z variable arms). The
// BothCRuntime.kt stub face (roster unit 123) is released: this
// file is the live seat.
//
// Consults (all 2026-12-02T00:00:00Z nominal): h007 (the
// CharArray C-buffer seats), h008 (xindex trailing-NUL
// carriers), h013 (the dead default arm of the opcode switch
// after the opcode==99 pre-test), h014 (the three new TODO
// stub faces: LocalName/GlobalName/GlobalQuery, owner pins in
// BothStubs.kt), h015 (mumps-identifier names kept), h017 (the
// and-bd[1] output alias quantized to offset-1 helper calls).
//
// Carrier folds (journal rows):
//   - The file-private ff* C-buffer helpers (ffCstr/ffPut/
//     ffMat/ffStrlen/ffMove) mirror the ParseInterp.kt pi*
//     helpers: file-private in Kotlin, the duplication kept
//     rather than touching the pushed ParseInterp.kt file.
//   - mps_justify: no arm seat; the vendor body is the
//     sprintf(b, "%<l>.<k>f", strtod(c)) non-MULTI_PRECISION
//     arm - folded as ffMpsJustifyZb (owner
//     interp-arith.cpp::mps_justify; the BIGFLOAT/MPFR arms are
//     excluded per the reference build).
//   - strfmon: libc locale surface; folded as ffStrfmonZb over
//     the exact format subset the vendor builds (%! ^ ( .N i):
//     no currency symbol, optional grouping, optional
//     parens-for-negative, fixed precision. The C-locale
//     behavior is the fold; locale-dependent divergence is
//     journaled.
//   - getpid/rand/time/getcwd: OS surfaces folded to JVM seats
//     (ProcessHandle.current().pid(), kotlin.random.Random,
//     System.currentTimeMillis()/1000, user.dir). The libc
//     rand() sequence is not reproducible on the JVM - the
//     u0024random fold matches the range semantics, not the
//     sequence (journal row).
//   - free(svPtr1) -> GC (the Qsub precedent).
//   - The vendor tcmd[128] buffer can overflow at strcat (STR_MAX
//     strings appended); the Kotlin String is unbounded - the
//     overflow UB is quantized away (journal row).
//   - The local-u0024u0024FUNCTION arm leaves xd[end] NUL'd
//     (the restore xd[end]=hold sits only in the caret branch)
//     - kept verbatim (journal quirk row).
//   - u0024extract LHS first-char skip: both the global and local
//     not-exists/exists arms append the fetched value from
//     offset 1 (strcat(tmp1, &ctmp[1]) / &tmp2[1]) - kept
//     verbatim (journal quirk row).
//   - The u0024name arm falls through to ierr=0;return when the
//     argument matches neither <lcl> nor <gbl> (no error) -
//     kept verbatim.
//   - The u0024ztable SQLITE block is commented out in the vendor
//     (goto ex2 only); u0024ztabsize keeps the ACTIVE SQLITE arm
//     (sql(OPEN,...); TabSize bounds 1..22; the OPEN define is
//     the CodedOpen byte 206, same value).
//   - The u0024z unrecognized-variable arm is exit(EXIT_FAILURE),
//     NOT sigint - the exitProcess(1) fold (journal row).
//   - The MULTI_PRECISION u0024random arm (gmp_randstate) is
//     excluded per the reference build (comment fold only).
//   - u0024char day fold: the long atol result narrows to the C
//     unsigned char (mod 256) - (day and 0xFF).toChar().
//   - GlobalQuery(&bd[1], &bd[1], 0, sv): the in/out alias pair
//     quantized to a materialized input buffer + a fresh output
//     buffer copied back to bd at offset 1 (the stub never
//     runs; the fold documented for the future seat).
//
// Dafny: EXEMPT (the five-arm translation design renders the
// reference C verbatim into Kotlin; no Dafny twin for this unit;
// journal row).

private const val FF_CODED_OPEN = 206.toChar() // CodedOpen
private const val FF_CODED_CLOSE = 207.toChar() // CodedClose
private const val FF_CODED_COMMA = 208.toChar() // CodedComma

// const static unsigned char opcode[256] - interp-fcn.cpp:120
private val ffOpcode = IntArray(256).also {
    for (i in it.indices) it[i] = 99
    for (d in 49..57) it[d] = 21 + (d - 49) // u00241..u00249 pattern codes 21..29
    it[97] = 2   // a  u0024ascii
    it[99] = 3   // c  u0024char
    it[101] = 1  // e  u0024extract
    it[102] = 4  // f  u0024find u0024fnumber
    it[103] = 15 // g  u0024get
    it[104] = 14 // h  u0024horolog
    it[105] = 13 // i  u0024io
    it[106] = 5  // j  u0024justify u0024job
    it[108] = 6  // l  u0024len
    it[110] = 30 // n  u0024name u0024next u0024noerr
    it[111] = 32 // o  u0024order
    it[112] = 7  // p  u0024piece
    it[113] = 31 // q  u0024query u0024qlength u0024qsubscript
    it[114] = 10 // r  u0024random u0024reverse
    it[115] = 8  // s  u0024select u0024storage
    it[116] = 9  // t  u0024test u0024text u0024translate
    it[120] = 11 // x  u0024x
    it[121] = 12 // y  u0024y
    it[122] = 98 // z  u0024z variables
}

// ---- C-buffer helpers (the ParseInterp.kt pi* shapes,
// file-private duplicates) ----

private fun ffStrlen(buf: CharArray, off: Int): Int {
    var i = off
    while (buf[i] != '\u0000') i++
    return i - off
}

private fun ffCstr(buf: CharArray, off: Int): String {
    val sb = StringBuilder()
    var i = off
    while (buf[i] != '\u0000') {
        sb.append(buf[i]); i++
    }
    return sb.toString()
}

private fun ffPut(buf: CharArray, off: Int, s: String) {
    var i = off
    for (c in s) {
        buf[i] = c; i++
    }
    buf[i] = '\u0000'
}

private fun ffMat(buf: CharArray, off: Int): CharArray {
    val out = CharArray(STR_MAX)
    var i = off
    var j = 0
    while (buf[i] != '\u0000') {
        out[j] = buf[i]; i++; j++
    }
    out[j] = '\u0000'
    return out
}

// strmove(dst at doff, src at soff) - same-buffer left-shifts safe
private fun ffMove(buf: CharArray, doff: Int, soff: Int) {
    var i = doff
    var j = soff
    while (true) {
        val c = buf[j]
        buf[i] = c
        if (c == '\u0000') break
        i++; j++
    }
}

// ---- numeric folds ----

// long atol assigned to a C int - the truncating parse
private fun ffAtolZb(s: String): Long {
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
    return if (neg) -v else v
}

// int atoi - the atol narrowing fold
private fun ffAtoiZb(s: String): Int = ffAtolZb(s).toInt()

// double atof - the strtod prefix parse
private fun ffAtofZb(s: String): Double {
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

// getpid - the JVM process-id seat (the C pid_t fold)
private fun ffGetpidZb(): Int = ProcessHandle.current().pid().toInt()

// rand() % j - the libc sequence is not reproducible; the JVM
// fold matches the range semantics only (journal row)
private fun ffRandZb(j: Int): Int = kotlin.random.Random.nextInt(j)

// time(NULL) in seconds
private fun ffTimeZb(): Long = System.currentTimeMillis() / 1000

// getcwd - the process working directory fold
private fun ffGetcwdZb(): String = System.getProperty("user.dir") ?: "/"

// mps_justify(char *a, char *b, char *c) - the non-MULTI_PRECISION
// arm: sprintf(b, a, strtod(c)); a is the "%<l>.<k>f" format
// built by the caller (owner interp-arith.cpp::mps_justify)
private fun ffMpsJustifyZb(l: Int, k: Int, c: String, out: CharArray) {
    val fmt = "%" + l + "." + k + "f"
    val fc = ffAtofZb(c)
    ffPut(out, 0, String.format(java.util.Locale.US, fmt, fc))
}

// strfmon(rstr, 256, str, x) over the subset the vendor builds
// or passes: "%" "!" ["^" no grouping] ["(" parens for negative]
// ["."N precision] "i" - currency suppressed. The C-locale fold
// emits ',' grouping exactly when '^' is absent (the u0024fnumber
// ',' flag semantics); locale-dependent divergence is journaled.
private fun ffStrfmonZb(fmt: String, x: Double): String {
    var grouping = true
    var paren = false
    var dp = 2
    var f = 1 // skip '%'
    while (f < fmt.length && fmt[f] != 'i') {
        val c = fmt[f]
        if (c == '!') { f++; continue }
        if (c == '^') { grouping = false; f++; continue }
        if (c == '(') { paren = true; f++; continue }
        if (c == '.') {
            var e = f + 1
            while (e < fmt.length && fmt[e] in '0'..'9') e++
            if (e > f + 1) dp = fmt.substring(f + 1, e).toInt()
            f = e
            continue
        }
        f++
    }
    return ffStrfmonBody(x, grouping, paren, dp)
}

private fun ffStrfmonBody(x: Double, grouping: Boolean, paren: Boolean, dp: Int): String {
    val neg = x < 0
    val mag = kotlin.math.abs(x)
    val s = String.format(java.util.Locale.US, "%." + dp + "f", mag)
    val grouped = if (grouping) {
        val parts = s.split(".")
        val ip = parts[0]
        val sb = StringBuilder()
        for ((idx, ch) in ip.reversed().withIndex()) {
            if (idx in 1..Int.MAX_VALUE && idx % 3 == 0) sb.append(',')
            sb.append(ch)
        }
        val g = sb.reverse().toString()
        if (parts.size > 1) g + "." + parts[1] else g
    } else {
        s
    }
    return when {
        paren && neg -> "(" + grouped + ")"
        neg -> "-" + grouped
        else -> grouped
    }
}

// ---- the error exits (printf + sigint(100) - the sigint never
// returns; the trailing throw is unreachable, kept for the
// Nothing type; journal row) ----

private fun fcnArgCountErr(sv: Msv): Nothing {
    print("\n*** Function error: wrong number of arguments. In or near line " + sv.LineNumber + "\n\n")
    sigint(100)
    throw MumpsGlobalException()
}

private fun fcnUnknownErr(sv: Msv): Nothing {
    print("\n*** Unknown function. In or near line " + sv.LineNumber + "\n\n")
    sigint(100)
    throw MumpsGlobalException()
}

private fun fcnErr(sv: Msv): Nothing {
    print("\n*** Function error in or near line " + sv.LineNumber + "\n\n")
    sigint(100)
    throw MumpsGlobalException()
}

private fun fcnFnumWrong(sv: Msv): Nothing {
    print("\n*** Function error: \u0024fnumber pattern error. In or near line " + sv.LineNumber + "\n\n")
    sigint(100)
    throw MumpsGlobalException()
}

private fun fcnQlenErr(sv: Msv): Nothing {
    print("\n*** Qlength Function argument error. In or near line " + sv.LineNumber + "\n\n")
    sigint(100)
    throw MumpsGlobalException()
}

private fun fcnQsubErr1(sv: Msv): Nothing {
    print("\n*** Qsubscript Function error: 1nd argument. In or near line " + sv.LineNumber + "\n\n")
    sigint(100)
    throw MumpsGlobalException()
}

internal fun fcn(sv: Msv) {

    val tmp1 = CharArray(STR_MAX)
    val tmp2 = CharArray(STR_MAX)
    val tmp3 = CharArray(STR_MAX)
    var rslt: Int
    var S: Char
    var day: Long
    var i = 0L
    var j = 0L
    var k = 0
    var l = 0
    val iargs = IntArray(10)
    var nargs = 0
    var m = 0
    var n = 0
    var out: CharArray

    // ------------------------------------------------------------------
    // u0024u0024FUNCTION
    // ------------------------------------------------------------------

    if (sv.v1d[1] == FCN && sv.v1d[2] == FCN) {

        sv.xpx++
        val org = sv.xpx
        val end = ScanParse(ffMat(sv.xd, sv.xpx)) + sv.xpx
        val hold = sv.xd[end]
        sv.xd[end] = '\u0000'
        var tcmd = "do "
        tcmd += ffCstr(sv.v1d, 3)

        // look for ^ in function call - if not, function is local

        var ca = sv.xpx
        while (sv.xd[ca] != '\u0000') {
            if (sv.xd[ca] == '^') break
            ca++
        }

        if (sv.xd[ca] == '\u0000') {
            var fi = 3
            while (sv.v1d[fi] != '\u0000') {
                if (sv.v1d[fi].code == 206) break
                fi++
            }
            val fj = if (sv.v1d[fi] == '\u0000') 1 else 0 // no arg case
            sv.v1d[fi] = '\u0000'
            var tmp = "do "
            tmp += ffCstr(sv.v1d, 3) // label
            tmp += "^" // caret
            tmp += ffCstr(sv.CurrentFile, 0) // current directory
            if (fj == 0) { // attach argument
                sv.v1d[fi] = '('
                tmp += ffCstr(sv.v1d, fi)
                tmp = tmp.substring(0, tmp.length - 1)
                tmp += ")"
            }
            tcmd = tmp
            // the vendor leaves xd[end] NUL'd on this branch
            // (the restore sits in the caret branch only) - kept
        } else {
            tcmd += ffCstr(sv.xd, org)
            sv.xd[end] = hold
        }

        // create environment and launch command

        var tmp2S = ""
        run {
            val svPtr1 = allocSV()
            svPtr1._Sym = sv._Sym
            svPtr1.LineNumber = sv.LineNumber
            for (idx in 0 until SYM_MAX) svPtr1.start[idx] = sv.start[idx]
            svPtr1.nstart = sv.nstart

            sv.ierr = Interpret(tcmd, svPtr1)

            for (idx in 0 until SYM_MAX) sv.start[idx] = svPtr1.start[idx]

            tmp2S = ffCstr(svPtr1.args, 0)

            // free(svPtr1) -> GC (the Qsub precedent)
        }

        if (sv.ierr != 0) fcnErr(sv)

        sv.xpx = end - 1
        ffPut(sv.bd, 1, tmp2S)
        return
    }

    sv.ierr = 0
    nargs = 0
    iargs[0] = 1
    var jId = sv.v1d[2].code.toLong() // hold function id
    S = sv.v1d[3]

    val tmp2S: String = ffCstr(sv.v1d, 1) // strcpy(tmp2, and v1d[1])

    while (sv.v1d[1] != FF_CODED_OPEN && sv.v1d[1] != '\u0000') {
        ffMove(sv.v1d, 1, 2)
    }

    if (sv.v1d[1] == FF_CODED_OPEN) ffMove(sv.v1d, 1, 2)

    if (jId == FF_CODED_OPEN.code.toLong()) { // noname form - parms to sub only
        ffPut(sv.args, 0, ffCstr(sv.v1d, 1))
        sv.ierr = 0
        return
    }

    var fi = 1
    while (sv.v1d[fi] != '\u0000') {
        if (sv.v1d[fi] == FF_CODED_CLOSE || sv.v1d[fi] == FF_CODED_COMMA) {
            sv.v1d[fi] = '\u0000'
            nargs++
            iargs[nargs] = fi + 1
        }
        fi++
    }

    jId = Character.toLowerCase(jId.toInt()).toLong() // lower case conversion

    var ii = ffOpcode[jId.toInt()]
    if (ii == 99) {
        sv.ierr = 30
        fcnUnknownErr(sv)
    }

    when (ii) {

        // --------------------------------------------------------------
        // u0024z variable and LHS functions
        // --------------------------------------------------------------

        98 -> {
            if (tmp2S.equals("\u0024ztable", ignoreCase = true)) {
                // the SQLITE block is commented out in the vendor
                // (sql(CLOSE)/Table copy/sql(OPEN)) - goto ex2 only
                sv.ierr = 0
                return
            }

            if (tmp2S.equals("\u0024ztabsize", ignoreCase = true)) {
                // change RDBMS table size (the ACTIVE SQLITE arm)
                sql(CodedOpen, sv, "", CharArray(1), CharArray(STR_MAX), "")
                sv.TabSize = ffAtoiZb(ffCstr(sv.pd1, sv.sdlim))
                if (sv.TabSize > 22) fcnUnknownErr(sv)
                if (sv.TabSize < 1) fcnUnknownErr(sv)
                sv.ierr = 0
                return
            }

            if (tmp2S.equals("\u0024zsqloutput", ignoreCase = true)) {
                ffPut(sv.sqloutput, 0, ffCstr(sv.pd1, sv.sdlim))
                sv.ierr = 0
                return
            }

            print("\n*** Unrecognized Z-type variable.\n" + tmp2S + "\nIn or near line number " + sv.LineNumber + "\n\n")
            // exit(EXIT_FAILURE) - NOT sigint (journal row)
            kotlin.system.exitProcess(1)
        }

        // --------------------------------------------------------------
        // u0024extract()
        // --------------------------------------------------------------

        1 -> {
            if (nargs == 1) { // no 2nd or 3rd operand - return first char

                if (sv.setpiece != 0) { // LHS ref
                    val t1: String

                    if (sv.setname[0] == '^') { // global array reference
                        val gbuf = CharArray(STR_MAX)
                        val f = Mglobal(RETRIEVE, sv.setname, gbuf, sv) // fetch gbl
                        val gval = ffCstr(gbuf, 0)

                        if (f != 0) { // global exists
                            t1 = ffCstr(sv.pd1, sv.sdlim)
                            var tt = t1
                            if (gval.isNotEmpty()) tt += gval.substring(1) // and ctmp[1] quirk
                            out = CharArray(STR_MAX)
                            ffPut(out, 0, tt)
                            Mglobal(STORE, sv.setname, out, sv)
                            sv.ierr = 0
                            return
                        } else { // global does not exist
                            t1 = ffCstr(sv.pd1, sv.sdlim)
                            out = CharArray(STR_MAX)
                            ffPut(out, 0, t1)
                            Mglobal(STORE, sv.setname, out, sv)
                            sv.ierr = 0
                            return
                        }
                    } else { // local variable reference
                        out = CharArray(STR_MAX)
                        val ctmpS = sym_(SymRetrieve, ffCstr(sv.setname, 0), out, sv)
                        if (ctmpS != null) { // variable exists
                            t1 = ffCstr(sv.pd1, sv.sdlim)
                            var tt = t1
                            if (ffCstr(out, 0).isNotEmpty()) tt += ffCstr(out, 0).substring(1) // and ctmp[1] quirk
                            out = CharArray(STR_MAX)
                            ffPut(out, 0, tt)
                            sym_(STORE, ffCstr(sv.setname, 0), out, sv)
                            sv.ierr = 0
                            return
                        } else { // variable does not exist
                            t1 = ffCstr(sv.pd1, sv.sdlim)
                            out = CharArray(STR_MAX)
                            ffPut(out, 0, t1)
                            sym_(STORE, ffCstr(sv.setname, 0), out, sv)
                            sv.ierr = 0
                            return
                        }
                    }
                }

                // not LHS u0024e() - RHS function

                sv.bd[1] = sv.v1d[1] // return first char
                sv.bd[2] = '\u0000'
                sv.ierr = 0
                return
            }

            if (nargs != 2 && nargs != 3) fcnArgCountErr(sv)

            i = ffAtolZb(ffCstr(sv.v1d, iargs[1])) // arg 2 sscanf %ld

            if (i <= 0) i = 1

            if (nargs != 3) {
                j = i // 2nd operand only - return one char
            } else { // get 3rd operand
                j = ffAtolZb(ffCstr(sv.v1d, iargs[2])) // arg 3
            }

            if (j <= 0) j = 0 // return null string

            // RHS function where end before start

            if (sv.setpiece == 0 && (i >= iargs[1] || j < i)) {
                sv.bd[1] = '\u0000' // empty string
                sv.ierr = 0
                return
            }

            // LHS where end before start

            if (sv.setpiece != 0 && j < i) { // store empty string if end exceeds start
                val t1 = ""

                if (sv.setname[0] == '^') { // global array reference
                    out = CharArray(STR_MAX)
                    ffPut(out, 0, t1)
                    Mglobal(STORE, sv.setname, out, sv)
                    sv.ierr = 0
                    return
                } else { // local variable
                    out = CharArray(STR_MAX)
                    ffPut(out, 0, t1)
                    sym_(STORE, ffCstr(sv.setname, 0), out, sv)
                    sv.ierr = 0
                    return
                }
            }

            // if j exceeds str length, make it str length - RHS

            if (sv.setpiece == 0 && j > iargs[1]) j = iargs[1].toLong()

            if (i < 1) i = 1 // if start is less than 1, make it 1

            // 3 argument forms

            // LHS ref ------------------------------------------

            if (sv.setpiece != 0) { // LHS ref
                val rhs = ffCstr(sv.pd1, sv.sdlim)

                if (sv.setname[0] == '^') { // global array reference
                    val gbuf = CharArray(STR_MAX)
                    val f = Mglobal(RETRIEVE, sv.setname, gbuf, sv) // fetch gbl
                    val gval = ffCstr(gbuf, 0)

                    if (f != 0) { // global exists
                        var t2v = gval
                        if (t2v.length < i) {
                            while (t2v.length < j) t2v += " " // make it longer
                        }
                        if (i - 1 < t2v.length) t2v = t2v.substring(0, (i - 1).toInt()) // truncate
                        if (gval.isNotEmpty()) t2v += rhs // insert RHS
                        if (gval.length >= j) t2v += gval.substring(j.toInt())
                        out = CharArray(STR_MAX)
                        ffPut(out, 0, t2v)
                        Mglobal(STORE, sv.setname, out, sv)
                        sv.ierr = 0
                        return
                    } else { // global does not exist
                        var t1v = ""
                        for (kk in 0 until (i - 1).toInt()) t1v += " "
                        t1v += rhs
                        out = CharArray(STR_MAX)
                        ffPut(out, 0, t1v)
                        Mglobal(STORE, sv.setname, out, sv)
                        sv.ierr = 0
                        return
                    }
                } else { // local variable
                    out = CharArray(STR_MAX)
                    val ctmpS = sym_(SymRetrieve, ffCstr(sv.setname, 0), out, sv) // fetch variable value
                    if (ctmpS != null) { // variable exists
                        val cval = ffCstr(out, 0)
                        var t2v = cval
                        if (t2v.length < i) {
                            while (t2v.length < j) t2v += " " // make it longer
                        }
                        if (i - 1 < t2v.length) t2v = t2v.substring(0, (i - 1).toInt()) // truncate
                        if (cval.isNotEmpty()) t2v += rhs // insert RHS
                        if (cval.length >= j) t2v += cval.substring(j.toInt())
                        out = CharArray(STR_MAX)
                        ffPut(out, 0, t2v)
                        sym_(STORE, ffCstr(sv.setname, 0), out, sv)
                        sv.ierr = 0
                        return
                    } else { // variable does not exist - create and append
                        var t1v = ""
                        for (kk in 0 until (i - 1).toInt()) t1v += " "
                        t1v += rhs
                        out = CharArray(STR_MAX)
                        ffPut(out, 0, t1v)
                        sym_(STORE, ffCstr(sv.setname, 0), out, sv)
                        sv.ierr = 0
                        return
                    }
                }
            }

            // RHS ref --------------------------------------------

            var kb = 1
            var ib = i.toInt()
            while (ib <= j.toInt()) {
                sv.bd[kb] = sv.v1d[ib]
                kb++; ib++
            }
            sv.bd[kb] = '\u0000'
            sv.ierr = 0
            return
        }

        // --------------------------------------------------------------
        // u0024ascii()
        // --------------------------------------------------------------

        2 -> {
            if (nargs > 2) fcnArgCountErr(sv)

            if (nargs == 2) {
                i = ffAtolZb(ffCstr(sv.v1d, iargs[1]))
            } else {
                i = 1
            }

            if (i >= iargs[1] || i <= 0) {
                sv.bd[1] = '-'
                sv.bd[2] = '1'
                sv.bd[3] = '\u0000'
                return
            }

            rslt = sv.v1d[i.toInt()].code
            if (rslt == 0) rslt = -1
            // ex1
            ffPut(sv.bd, 1, rslt.toString())
            return
        }

        // --------------------------------------------------------------
        // u0024char()
        // --------------------------------------------------------------

        3 -> {
            sv.bd[1] = '\u0000'
            var cj = 1
            for (argi in 1..nargs) {
                // strmove(tmp2, and v1d[j]) - the fold
                ffPut(tmp2, 0, ffCstr(sv.v1d, cj))
                day = ffAtolZb(ffCstr(tmp2, 0))
                if (day <= 0) day = 0
                tmp1[0] = (day and 0xFF).toInt().toChar() // the uchar narrowing fold
                tmp1[1] = '\u0000'
                // strcat(bd at 1, tmp1)
                var p = 1 + ffStrlen(sv.bd, 1)
                var q = 0
                while (tmp1[q] != '\u0000') {
                    sv.bd[p] = tmp1[q]; p++; q++
                }
                sv.bd[p] = '\u0000'
                cj = iargs[argi]
            }
            return
        }

        // --------------------------------------------------------------
        // u0024find() u0024fnumber()
        // --------------------------------------------------------------

        4 -> {
            if (Character.toLowerCase(S.code) == 'n'.code) { // u0024fnumber()

                if (nargs != 3 && nargs != 2) fcnArgCountErr(sv)

                var dp = -1
                var plus = 0
                var minus = 0
                var comma = 0
                var t = 0
                var t1f = 0
                var p = 0 // expr flags

                if (nargs == 3) dp = ffAtoiZb(ffCstr(sv.v1d, iargs[2]))

                val x = ffAtofZb(ffCstr(sv.v1d, 1)) // value to be converted

                val pattrn = ffCstr(sv.v1d, iargs[1])

                if (pattrn.isNotEmpty() && pattrn[0] == '*') {
                    // arg is for strfmon: the format string is
                    // the arg after the leading '*' (vendor
                    // strfmon(&bd[1],256,&v1d[iargs[1]+1],x))
                    ffPut(sv.bd, 1, ffStrfmonZb(pattrn.substring(1), x))
                    return
                }

                if (pattrn.contains('+')) plus = 1
                if (pattrn.contains('-')) minus = 1
                if (pattrn.contains(',')) comma = 1
                if (pattrn.contains('T')) t = 1
                if (pattrn.contains('t')) t = 1
                if (pattrn.contains('P')) p = 1
                if (pattrn.contains('p')) p = 1

                if (p != 0 && (plus != 0 || minus != 0 || t != 0)) fcnFnumWrong(sv)

                var t1x = 0
                var xw = x

                if (t != 0) { // trailing sign
                    if (xw < 0) t1f = 1
                    xw = kotlin.math.abs(xw)
                }

                // (the vendor builds the %! [(] [^] [.N] i format
                // string here; the fold consumes the flags
                // directly - no grouping when !comma, parens when
                // p, minus suppresses the minus sign)

                if (minus != 0) xw = kotlin.math.abs(xw) // supress minus

                // the vendor builds the strfmon format string:
                // "%!" ["^" if !comma] ["(" if p] [".dp"] "i"

                var fstr = "%!"
                if (comma == 0) fstr += "^" // no grouping chars
                if (p != 0) fstr += "(" // use parens for neg

                if (dp != -1) {
                    fstr += "." + dp
                } else {
                    var di = 1
                    while (sv.v1d[di] != '\u0000' && sv.v1d[di] != '.') di++
                    if (sv.v1d[di] == '\u0000') {
                        fstr += ".0"
                    } else {
                        val valLen = ffStrlen(sv.v1d, 1)
                        fstr += "." + (valLen - di)
                    }
                }

                fstr += "i"

                var rstr = ffStrfmonZb(fstr, xw)

                if (plus != 0 && x > 0 && minus == 0 && t == 0) {
                    rstr = "+" + rstr // number was made positive by minus/t
                } else {
                    rstr = " " + rstr
                }

                if (t != 0) {
                    if (t1f != 0) {
                        rstr += "-"
                    } else if (plus != 0) {
                        rstr += "+"
                    }
                }

                if (rstr[0] == ' ') {
                    ffPut(sv.bd, 1, rstr.substring(1))
                } else {
                    ffPut(sv.bd, 1, rstr)
                }
                return
            }

            // u0024find

            if (nargs != 2 && nargs != 3) fcnArgCountErr(sv)

            ffPut(tmp2, 0, ffCstr(sv.v1d, 1))
            ffPut(tmp3, 0, ffCstr(sv.v1d, iargs[1]))

            if (nargs == 2) {
                i = 1
            } else {
                i = ffAtolZb(ffCstr(sv.v1d, iargs[2]))
            }

            if (tmp3[0] != '\u0000') {
                i = xindex(ffMat(tmp2, 0), ffMat(tmp3, 0), i.toInt()).toLong()
                if (i > 0) i += ffStrlen(tmp3, 0)
            }

            if (i > ffStrlen(tmp2, 0) + 1) i = 0
            rslt = i.toInt()
            // ex1
            ffPut(sv.bd, 1, rslt.toString())
            return
        }

        // --------------------------------------------------------------
        // u0024justify() u0024job
        // --------------------------------------------------------------

        5 -> {
            if (nargs == 0) { // u0024job
                // sprintf(bd, "%X", getpid()) - the %X fold
                ffPut(sv.bd, 1, Integer.toHexString(ffGetpidZb()).uppercase())
                sv.ierr = 0
                return
            }

            if (nargs < 2 || nargs > 3) fcnArgCountErr(sv)

            l = ffAtoiZb(ffCstr(sv.v1d, iargs[1]))

            ffPut(sv.bd, 1, ffCstr(sv.v1d, 1))

            if (nargs != 3) {
                k = ffStrlen(sv.bd, 1)
                if (k >= l) {
                    sv.ierr = 0
                    return
                }
                if (l > 255) l = 255
                // vendor: lpad(&bd[1], &bd[1], l) - the C-string
                // lives at bd offset 1; the lpad seat is an
                // index-0 buffer, so materialize (the in/out alias
                // is the same buffer, kept)
                val padbuf = ffMat(sv.bd, 1)
                lpad(padbuf, padbuf, l)
                ffPut(sv.bd, 1, ffCstr(padbuf, 0))
                sv.ierr = 0
                return
            }

            k = ffAtoiZb(ffCstr(sv.v1d, iargs[2])) // arg 3

            // sprintf(tmp2, "%<l>.<k>f") then mps_justify(tmp2,
            // and bd[1], and v1d[1]) - the ffMpsJustifyZb fold
            out = CharArray(STR_MAX)
            ffMpsJustifyZb(l, k, ffCstr(sv.v1d, 1), out)
            ffPut(sv.bd, 1, ffCstr(out, 0))
            sv.ierr = 0
            return
        }

        // --------------------------------------------------------------
        // u0024len()
        // --------------------------------------------------------------

        6 -> {
            if (nargs == 0) {
                sv.bd[1] = '0'
                sv.bd[2] = '\u0000'
                return
            }

            ffPut(tmp2, 0, ffCstr(sv.v1d, 1))

            if (nargs == 2) {
                i = 1
                j = 0
                k = ffStrlen(sv.v1d, iargs[1])
                if (k == 0) {
                    rslt = 0
                    // ex1
                    ffPut(sv.bd, 1, rslt.toString())
                    return
                }
                while (true) {
                    val r = xindex(ffMat(tmp2, 0), ffMat(sv.v1d, iargs[1]), i.toInt())
                    if (r == 0) break
                    j++
                    i = (r + k).toLong()
                }
                rslt = (j + 1).toInt()
                // ex1
                ffPut(sv.bd, 1, rslt.toString())
                return
            }

            if (nargs > 1) fcnArgCountErr(sv)

            rslt = ffStrlen(tmp2, 0)
            // ex1
            ffPut(sv.bd, 1, rslt.toString())
            return
        }

        // --------------------------------------------------------------
        // u0024piece()
        // --------------------------------------------------------------

        7 -> {
            val inBuf = ffMat(sv.v1d, 1)
            val key = ffCstr(sv.v1d, iargs[1])
            if (nargs == 2) {
                if (sv.setpiece != 0) {
                    _pieceZb(sv.setname, inBuf, key, "1", "1", 1, ffCstr(sv.pd1, sv.sdlim), sv)
                } else {
                    out = CharArray(STR_MAX)
                    _pieceZb(out, inBuf, key, "1", "1", 0, ffCstr(sv.bd, 1), sv)
                    ffPut(sv.bd, 1, ffCstr(out, 0))
                }
                sv.ierr = 0
                return
            }

            if (nargs == 3) {
                val a2 = ffCstr(sv.v1d, iargs[2])
                if (sv.setpiece != 0) {
                    _pieceZb(sv.setname, inBuf, key, a2, a2, 1, ffCstr(sv.pd1, sv.sdlim), sv)
                } else {
                    out = CharArray(STR_MAX)
                    _pieceZb(out, inBuf, key, a2, a2, 0, ffCstr(sv.bd, 1), sv)
                    ffPut(sv.bd, 1, ffCstr(out, 0))
                }
                sv.ierr = 0
                return
            }

            if (nargs != 4) fcnArgCountErr(sv)

            val a2 = ffCstr(sv.v1d, iargs[2])
            val a3 = ffCstr(sv.v1d, iargs[3])
            if (sv.setpiece != 0) {
                _pieceZb(sv.setname, inBuf, key, a2, a3, 1, ffCstr(sv.pd1, sv.sdlim), sv)
            } else {
                out = CharArray(STR_MAX)
                _pieceZb(out, inBuf, key, a2, a3, 0, ffCstr(sv.bd, 1), sv)
                ffPut(sv.bd, 1, ffCstr(out, 0))
            }
            sv.ierr = 0
            return
        }

        // --------------------------------------------------------------
        // u0024select() u0024storage
        // --------------------------------------------------------------

        8 -> {
            if (nargs == 0) { // u0024storage
                rslt = sv.PD1
                ffPut(sv.bd, 1, rslt.toString())
                sv.ierr = 0
                return
            }

            // u0024select()

            var si = 0
            val cod209buf = CharArray(2)
            cod209buf[0] = 209.toChar()
            cod209buf[1] = '\u0000'
            while (true) { // sel1
                ffPut(tmp2, 0, ffCstr(sv.v1d, iargs[si])) // scan for a true result
                var sj = xindex(ffMat(tmp2, 0), cod209buf, 1) - 1
                if (sj <= 0) fcnErr(sv)
                if (tmp2[sj - 1] == '0') {
                    si++
                    if (si >= nargs) fcnErr(sv)
                } else {
                    ffPut(sv.bd, 1, ffCstr(tmp2, sj + 1))
                    sv.ierr = 0
                    return
                }
            }
        }

        // --------------------------------------------------------------
        // u0024test u0024text() u0024translate()
        // --------------------------------------------------------------

        9 -> {
            if (nargs == 0) { // u0024test
                if (sv.tpx == 1L) {
                    sv.bd[1] = '1'
                } else {
                    sv.bd[1] = '0'
                }
                sv.bd[2] = '\u0000'
                sv.ierr = 0
                return
            }

            if (Character.toUpperCase(S.code) == 'R'.code) { // u0024translate()
                // trns
                if (nargs < 2 || nargs > 3) fcnArgCountErr(sv)

                if (nargs == 2) { // 2 argument form
                    val r = ffCstr(sv.v1d, iargs[1])

                    var pj = 1
                    var pi = 1
                    while (sv.v1d[pi] != '\u0000') {
                        if (!r.contains(sv.v1d[pi])) {
                            sv.bd[pj] = sv.v1d[pi]
                            pj++
                        }
                        pi++
                    }
                    sv.bd[pj] = '\u0000'
                    sv.ierr = 0
                    return
                }

                // 3 argument form

                val r = ffCstr(sv.v1d, iargs[1])
                val s = ffCstr(sv.v1d, iargs[2])
                var t = ""

                if (r.length > s.length) {
                    t = r.substring(s.length) // strmove(t, and r[i])
                }

                var pj = 1
                var pi = 1
                while (sv.v1d[pi] != '\u0000') {
                    if (!t.contains(sv.v1d[pi])) {
                        val pos = r.indexOf(sv.v1d[pi])
                        if (pos < 0) {
                            sv.bd[pj] = sv.v1d[pi]
                            pj++
                        } else {
                            sv.bd[pj] = s[pos]
                            pj++
                        }
                    }
                    pi++
                }
                sv.bd[pj] = '\u0000'
                sv.ierr = 0
                return
            }

            // u0024text()

            if (nargs != 1) fcnArgCountErr(sv)

            i = ffAtolZb(ffCstr(sv.v1d, 1)).toLong()
            if (i <= 0) {
                sv.bd[1] = '\u0000'
                sv.ierr = 0
                return
            }
            var pj = 1
            var pk = 1
            while (pk.toLong() != i) {
                pj = pj + ffStrlen(sv.pd1, pj) + 1
                if (pj > sv.pd1len) {
                    sv.bd[1] = '\u0000'
                    sv.ierr = 0
                    return
                }
                pk++
            }
            var bi = 1
            while (sv.pd1[pj] != '\u0000') {
                if (sv.pd1[pj] != TAB && sv.pd1[pj] != ' ') {
                    sv.bd[bi] = sv.pd1[pj]
                    bi++; pj++
                } else {
                    sv.bd[bi] = ' '
                    bi++; pj++
                }
            }
            sv.bd[bi] = '\u0000'
            sv.ierr = 0
            return
        }

        // --------------------------------------------------------------
        // u0024random() u0024reverse()
        // --------------------------------------------------------------

        10 -> {
            if (nargs != 1) fcnArgCountErr(sv)

            if (Character.toLowerCase(S.code) == 'e'.code) { // u0024reverse()
                val v = ffCstr(sv.v1d, 1)
                var pj = v.length + 1
                sv.bd[pj] = '\u0000'
                for (pi in v.indices) {
                    pj--
                    sv.bd[pj] = v[pi]
                }
                return
            }

            // the MULTI_PRECISION u0024random arm (gmp_randstate) is
            // excluded per the reference build (comment fold only)

            val jj = ffAtoiZb(ffCstr(sv.v1d, 1))

            if (jj < 2) {
                sv.bd[1] = '0'
                sv.bd[2] = '\u0000'
                return
            }
            ffPut(sv.bd, 1, ffRandZb(jj).toString())
            return
        }

        11 -> { // u0024x
            ffPut(sv.bd, 1, sv.hor[sv.io].toString())
            sv.ierr = 0
            return
        }

        12 -> { // u0024y
            ffPut(sv.bd, 1, sv.ver[sv.io].toString())
            sv.ierr = 0
            return
        }

        13 -> { // u0024io
            ffPut(sv.bd, 1, sv.io.toString())
            sv.ierr = 0
            return
        }

        14 -> { // u0024horolog
            var timex = ffTimeZb()
            day = timex / 86400
            timex = timex - (day * 86400)
            day = 47116 + day
            var fd = day + 1
            var hs = fd.toString()
            hs += ","
            fd = timex
            hs += fd.toString()
            ffPut(sv.bd, 1, hs)
            return
        }

        // --------------------------------------------------------------
        // u0024get()
        // --------------------------------------------------------------

        15 -> {
            if (nargs < 1 || nargs > 3) fcnArgCountErr(sv)

            // the following lines are unknown (kept verbatim)

            if (sv.v1d[1] == '\u0003') {
                if (sv.v1d[2] == '\u0002') {
                    if (nargs == 1) {
                        ffPut(sv.bd, 1, "")
                        sv.ierr = 0
                        return
                    }
                    ffPut(sv.bd, 1, ffCstr(sv.v1d, iargs[1]))
                    sv.ierr = 0
                    return
                }
                ffPut(sv.bd, 1, ffCstr(sv.v1d, 2))
                sv.ierr = 0
                return
            }

            // actual u0024get code

            out = CharArray(STR_MAX)
            val ctmpS = sym_(1, ffCstr(sv.v1d, 1), out, sv)

            if (ctmpS != null) { // value returned and in bd
                ffPut(sv.bd, 1, ffCstr(out, 0))
                sv.ierr = 0
                return
            }

            if (nargs == 1) {
                ffPut(sv.bd, 1, "") // ctmp == NULL
                sv.ierr = 0
                return
            }

            if (nargs != 2) fcnArgCountErr(sv)

            ffPut(sv.bd, 1, ffCstr(sv.v1d, iargs[1]))
            sv.ierr = 0
            return
        }

        // --------------------------------------------------------------
        // Pattern match codes u00241..u00249
        // --------------------------------------------------------------

        21, 22, 23, 24, 25, 26, 27, 28, 29 -> {
            val x = "_" + jId.toInt().toChar() + S
            sv.ierr = 0
            out = CharArray(STR_MAX)
            if (sym_(1, x, out, sv) == null) {
                print("*** " + x + ": No such Perl back reference in or near line " + sv.LineNumber + "\n\n")
                sigint(100)
                return
            }
            ffPut(sv.bd, 1, ffCstr(out, 0))
            return
        }

        // --------------------------------------------------------------
        // u0024name() u0024next() u0024noerr
        // --------------------------------------------------------------

        30 -> {
            if (Character.toUpperCase(S.code) == 'O'.code) { // u0024noerr
                ffPut(sv.bd, 1, sv.NOERR.toString())
                sv.ierr = 0
                return
            }

            if (Character.toUpperCase(S.code) == 'A'.code) { // u0024name() section

                if (ffCstr(sv.v1d, 1) == "<lcl>") {
                    BuildLocal(2, 0, CharArray(1), tmp2, sv)
                    out = CharArray(STR_MAX)
                    if (nargs == 1) {
                        LocalName(tmp2, out, null, sv)
                    } else {
                        LocalName(tmp2, out, ffMat(sv.v1d, iargs[1]), sv)
                    }
                    ffPut(sv.bd, 1, ffCstr(out, 0))
                } else if (ffCstr(sv.v1d, 1) == "<gbl>") {
                    // globals processed by compiler have x01 codes
                    // embedded; use LocalName() here because the
                    // interpreter does not embed x01's at this point
                    BuildGlobal(2, 0, CharArray(1), tmp2, sv)
                    out = CharArray(STR_MAX)
                    if (nargs == 1) {
                        LocalName(tmp2, out, null, sv)
                    } else {
                        LocalName(tmp2, out, ffMat(sv.v1d, iargs[1]), sv)
                    }
                    ffPut(sv.bd, 1, ffCstr(out, 0))
                }
                // the vendor falls through: neither <lcl> nor <gbl>
                // matches -> ierr=0; return with no error (quirk
                // kept)
                sv.ierr = 0
                return
            }

            // u0024next() section

            if (Character.toUpperCase(S.code) != 'E'.code && S.isLetter()) fcnErr(sv) // second char not correct

            if (ffCstr(sv.v1d, 1) == "<gbl>") {
                out = CharArray(STR_MAX)
                if (BuildGlobal(1, NEXT, ffMat(sv.v1d, 1), out, sv) == 0) fcnErr(sv)
                ffPut(sv.bd, 1, ffCstr(out, 0))
                if (ffStrlen(sv.bd, 1) == 0) ffPut(sv.bd, 1, "-1")
            } else {
                out = CharArray(STR_MAX)
                if (BuildLocal(1, NEXT, ffMat(sv.v1d, 1), out, sv) == 0) fcnErr(sv)
                ffPut(sv.bd, 1, ffCstr(out, 0))
            }
            sv.ierr = 0
            return
        }

        32 -> { // u0024order() section
            if (nargs == 1) {
                if (sv.v1d[1] == '^') {
                    val ordDir = CharArray(2)
                    ordDir[0] = '1'
                    ordDir[1] = '\u0000'
                    // vendor GlobalOrder(&v1d[1], &bd[1], "1", sv):
                    // index-0 seat, out result copied back to bd at 1
                    val goOut = CharArray(STR_MAX)
                    GlobalOrder(ffMat(sv.v1d, 1), goOut, ordDir, sv)
                    ffPut(sv.bd, 1, ffCstr(goOut, 0))
                    sv.ierr = 0
                    return
                }
                out = CharArray(STR_MAX)
                if (BuildLocal(1, ORDERNEXT, ffMat(sv.v1d, 1), out, sv) == 0) fcnErr(sv)
                ffPut(sv.bd, 1, ffCstr(out, 0))
                sv.ierr = 0
                return
            }

            if (nargs != 2) fcnErr(sv)

            if (ffCstr(sv.v1d, iargs[1]) == "1") {
                if (sv.v1d[1] == '^') {
                    val ordDir = CharArray(2)
                    ordDir[0] = '1'
                    ordDir[1] = '\u0000'
                    // vendor GlobalOrder(&v1d[1], &bd[1], "1", sv):
                    // index-0 seat, out result copied back to bd at 1
                    val goOut = CharArray(STR_MAX)
                    GlobalOrder(ffMat(sv.v1d, 1), goOut, ordDir, sv)
                    ffPut(sv.bd, 1, ffCstr(goOut, 0))
                    sv.ierr = 0
                    return
                }
                out = CharArray(STR_MAX)
                if (BuildLocal(1, ORDERNEXT, ffMat(sv.v1d, 1), out, sv) == 0) fcnErr(sv)
                ffPut(sv.bd, 1, ffCstr(out, 0))
                sv.ierr = 0
                return
            }

            if (ffCstr(sv.v1d, iargs[1]) == "-1") {
                if (sv.v1d[1] == '^') {
                    val ordDir = CharArray(3)
                    ordDir[0] = '-'
                    ordDir[1] = '1'
                    ordDir[2] = '\u0000'
                    // index-0 seat fold, out copied back to bd at 1
                    val goOut = CharArray(STR_MAX)
                    GlobalOrder(ffMat(sv.v1d, 1), goOut, ordDir, sv)
                    ffPut(sv.bd, 1, ffCstr(goOut, 0))
                    sv.ierr = 0
                    return
                }
                out = CharArray(STR_MAX)
                if (BuildLocal(1, ORDERPREV, ffMat(sv.v1d, 1), out, sv) == 0) fcnErr(sv)
                ffPut(sv.bd, 1, ffCstr(out, 0))
                sv.ierr = 0
                return
            }
            fcnErr(sv)
        }

        31 -> { // u0024query(x) u0024qlength(x) u0024qsubscript(x,y)
            // u0024query(arg) - receives arguments unevaluated

            if (Character.toLowerCase(S.code) == 'u'.code || !S.isLetter()) { // u0024query()
                if (nargs > 1 || nargs == 0) fcnArgCountErr(sv)

                if (ffCstr(sv.v1d, 1) == "<lcl>") {
                    BuildLocal(2, 0, CharArray(1), tmp2, sv)
                    out = CharArray(STR_MAX)
                    LocalName(tmp2, out, null, sv)
                    ffPut(sv.bd, 1, ffCstr(out, 0))
                    ffPut(sv.v1d, 1, ffCstr(tmp2, 0))
                    val qbuf = CharArray(STR_MAX)
                    ffPut(qbuf, 0, "-2")
                    // vendor Qsub(&v1d[1], tmp2, "-2", sv) mutates
                    // v1d (the x01 append); materialize and copy
                    // the mutation back (index-0 seat fold)
                    val qin = ffMat(sv.v1d, 1)
                    Qsub(qin, tmp2, qbuf, sv)
                    ffPut(sv.v1d, 1, ffCstr(qin, 0))
                    var qi = 1
                    while (sv.v1d[qi] != '\u0001' && sv.v1d[qi] != '\u0000') qi++
                    if (sv.v1d[qi] == '\u0000') {
                        sv.v1d[qi] = '\u0001'
                        qi++
                        sv.v1d[qi] = '\u0000'
                    }
                    out = CharArray(STR_MAX)
                    sym_(101, ffCstr(sv.v1d, 1), out, sv)
                    ffPut(sv.bd, 1, ffCstr(out, 0))
                    GlobalName(sv.bd, 0, sv) // name fixer
                    sv.ierr = 0
                    return
                } else if (ffCstr(sv.v1d, 1) == "<gbl>") {
                    // globals processed by compiler have x01 codes
                    // embedded; use LocalName() here because the
                    // interpreter does not embed x01's at this point
                    BuildGlobal(2, 0, CharArray(1), tmp2, sv)
                    out = CharArray(STR_MAX)
                    LocalName(tmp2, out, null, sv)
                    ffPut(sv.bd, 1, ffCstr(out, 0))
                }

                val inBuf = ffMat(sv.bd, 1)
                val outBuf = CharArray(STR_MAX)
                GlobalQuery(inBuf, outBuf, 0, sv)
                ffPut(sv.bd, 1, ffCstr(outBuf, 0))
                sv.ierr = 0
                return
            }

            // u0024qlength()

            if (Character.toLowerCase(S.code) == 'l'.code) { // u0024qlength()
                val op1 = CharArray(512)

                if (nargs != 1) fcnArgCountErr(sv)

                if (ffCstr(sv.v1d, 1) == "<lcl>") {
                    BuildLocal(2, 0, CharArray(1), op1, sv) // extract lcl stack
                    if (Eval(op1, op1, sv) != 0) fcnQlenErr(sv)
                } else if (ffCstr(sv.v1d, 1) == "<gbl>") {
                    BuildGlobal(2, 0, CharArray(1), op1, sv) // get global indx nbr
                    // (the vendor Eval here is commented out)
                } else {
                    ffPut(op1, 0, ffCstr(sv.v1d, 1))
                }

                out = CharArray(STR_MAX)
                Qlength(ffCstr(op1, 0), out, sv)
                ffPut(sv.bd, 1, ffCstr(out, 0))
                sv.ierr = 0
                return
            }

            // u0024qsubscript()

            if (Character.toLowerCase(S.code) == 's'.code) { // u0024qsubscript()
                val op1 = CharArray(512)
                val op2 = CharArray(512)

                if (nargs != 2) fcnArgCountErr(sv)

                if (ffCstr(sv.v1d, iargs[1]) == "-1") {
                    // return current working directory
                    ffPut(sv.bd, 1, ffGetcwdZb())
                    sv.ierr = 0
                    return
                }

                // order of these operations is important because
                // of the stack - do not change.

                if (ffCstr(sv.v1d, iargs[1]) == "<lcl>") {
                    BuildLocal(2, 0, CharArray(1), op2, sv) // extract lcl stack
                    var oi = 0
                    while (op2[oi] != '\u0000') {
                        if (op2[oi] == FF_CODED_OPEN) {
                            op2[oi] = '('
                        } else if (op2[oi] == FF_CODED_CLOSE) {
                            op2[oi] = ')'
                        } else if (op2[oi] == FF_CODED_COMMA) {
                            op2[oi] = ','
                        }
                        oi++
                    }
                    if (Eval(op2, op2, sv) != 0) fcnQsubErr1(sv)
                } else if (ffCstr(sv.v1d, iargs[1]) == "<gbl>") {
                    BuildGlobal(2, 0, CharArray(1), op2, sv) // get global indx nbr
                    if (Eval(op2, op2, sv) != 0) fcnQsubErr1(sv)
                } else {
                    ffPut(op2, 0, ffCstr(sv.v1d, iargs[1]))
                }

                if (ffCstr(sv.v1d, 1) == "<lcl>") {
                    BuildLocal(2, 0, CharArray(1), op1, sv) // extract lcl stack
                    if (Eval(op1, op1, sv) != 0) fcnQsubErr1(sv)
                } else if (ffCstr(sv.v1d, 1) == "<gbl>") {
                    BuildGlobal(2, 0, CharArray(1), op1, sv) // get global indx nbr
                    // (the vendor Eval here is commented out)
                } else {
                    ffPut(op1, 0, ffCstr(sv.v1d, 1))
                }

                out = CharArray(STR_MAX)
                Qsub(op1, out, op2, sv)
                ffPut(sv.bd, 1, ffCstr(out, 0))
                sv.ierr = 0
                return
            }

            fcnUnknownErr(sv) // function not recognized
        }

        // --------------------------------------------------------------
        // unknown code (dead after the opcode==99 pre-test - h013)
        // --------------------------------------------------------------

        else -> {
            sv.ierr = 30
            fcnUnknownErr(sv)
        }
    }
} // fcn
