package daf

// R2 no-render render (2026-11-28, R2 tranche 3, roster row 69):
// compiler-sys1.c::patrn (127 LOC, vendor compiler-sys1.c:582) and
// roster row 65: interp-parse.cpp::patrn (71 LOC, vendor
// interp-parse.cpp:1394) - the patrn DISTINCT-TWIN pair (same C
// symbol, two vendor files; the patrn1 unit-7/3 precedent of
// Patrn1.kt). Both rows were "no seat found" demotions in the
// audit; these are FRESH renders (the getstr2 precedent: first
// DAF seat, no stub to release).
//
// roster row 69 - compiler-sys1.c::patrn (the compiler TU form,
// void patrn(ad)): the pattern-match driver over the bd[1] pattern
// buffer the compiler parse builds (patrn1 appended it): the
// scanner walks atoms (count, optional .low.high indefinite run,
// class char or quoted literal, the 210 escaped-quote unescape),
// then either the definite match or the indefinite odometer
// (retry/retry1/recount) over matchD. NO vendor call site exists
// for this twin (compiler-parse.c:150 declares it; the parse calls
// only patrn1 at :497) - the render stands alone like patrn1SvD.
//
// roster row 65 - interp-parse.cpp::patrn (the interpreter
// svPtr form, void patrn(ad, svPtr)): the same driver over
// svPtr->bd[0] (NOT bd[1] - the interpreter pattern buffer is
// 0-based). The vendor caller is interp-pm.cpp::pm (out of
// corpus, l.43); the pmD named-stub seat is RELEASED at this
// render (LibmpscppMisc5.kt) onto the patrnSvDaf relay.
//
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows
// 180/212 hit-reuse (the shared matchD seat carries both twins;
// the compiler 5-arg call binds the bd carrier param, the interp
// 6-arg call binds svPtr.bd - the row-212 carrier-twin discharge
// discipline); rows 189/190 hit-reuse (the substr of each twin's
// OWN TU: compilerSubstrD for the sys1 twin, substrDaf for the
// interp twin, the Match.kt unit-180/212 rebind precedent; the
// vendor call passes &bd[1]/&svPtr->bd[1] - kept via srcOff=1);
// row 240 hit-reuse (cannonD, the shared cannon); row 15
// hit-reuse (xindexDaf - the 3-arg CompilerSys1Xindex seat for
// the compiler twin, the 5-arg InterpStrmanipXindex seat for the
// interp twin, per the patrn1Daf/patrn1SvDaf seat split); rows
// 6/22 hit-adapt (ierr1 - the extern short of the externs.h
// residue names its FIRST compiled body owner at this render; the
// short folds onto the Int return, the pmD relay returns it
// verbatim and the uncalled compiler side returns it to its
// caller when one is drawn); row 56 hit-reuse (atoi over the
// cstring fold of the digit-run tmp carrier; strlen folds onto
// the NUL-walk).
//
// Vendor quirks kept verbatim (both twins unless noted):
// (1) THE TRAILING-NUL ATOM (interp twin only): the loop bound
//     i <= strlen(&svPtr->bd[0]) admits the NUL terminator as a
//     final iteration; the NUL atom gets count=-1/indef=1 (and
//     passes the class test via the xindex NUL-pattern quirk -
//     xindex with an empty pattern returns 1 because the --i
//     underflow vacates the compare loop). The dead atom is
//     skipped by match's ct[i]==0 guard (low=0), so definite and
//     indefinite patterns still behave correctly. VERIFIED
//     empirically this session (line-for-line python
//     transcription probe over the vendor bodies: 2U vs AB=1,
//     1.3U vs AB=1, 2U vs A1=0, 1"AB" vs AB=1, 1E vs x=1,
//     .2A vs A=1). The compiler twin scans i=1..strlen(&bd[1])
//     and does NOT read the NUL - the distinguishing divergence
//     between the twins, both vendor-verbatim.
// (2) the retract-replay of a non-digit non-dot class char
//     (if (bd[i] != '.') i--; count[lx]=-1; i++) - the class
//     char is re-read by the atom-tail test.
// (3) the a108 literal walk unescapes 210 back to '"' IN PLACE -
//     a mutation of the shared bd/svPtr.bd carrier (and of the
//     caller's buffer through it), vendor-verbatim.
// (4) iptr = stx is a dead store (set, never read); kept.
// (5) >19 atoms overrun the vendor C arrays (UB); the Kotlin
//     carriers throw at 20 (bounds-walk quantization, ledger).
// (6) the definite arm passes count (not ct2) to match - the
//     vendor's own quirk-free arm, kept.
// (7) the loop bound recomputes strlen each iteration in the
//     vendor; the 210->'"' unescape cannot change the length, so
//     the render computes it once (equivalence ledger).
// Dafny: EXEMPT (pattern-matrix odometer walk over carrier
// seats; journal row).

// the class-test tables (vendor C string literals; NUL-terminated
// carriers per the PATRN1_TERM_C precedent - xindex reads to the
// NUL, and the NUL-pattern quirk rides the terminator)
private val PATRN_CNPALUE_LC = ("cnpalue" + NUL_D).toCharArray()
private val PATRN_CNPALUE_UC = ("CNPALUE" + NUL_D).toCharArray()

// strlen fold (row 56 family): NUL walk from an offset
private fun patrnStrlenD(buf: CharArray, off: Int): Int {
    var n = off
    while (n < buf.size && buf[n] != NUL_D) n++
    return n - off
}

// void patrn(ad) - the compiler-sys1.c form (roster row 69).
// Fold: the TU-global bd rides the bd CharArray carrier param
// (carrier[k] = vendor bd[k]; the matchD row-212 binding binds the
// same carrier); ierr1 folds onto the Int return.
fun patrnDaf(ad: CharArray, bd: CharArray): Int {

    val tmp = CharArray(10) // unsigned char tmp[10]
    val pts = Array(3) { IntArray(20) } // short pts[3][20]
    val count = IntArray(20)
    val ct2 = IntArray(20)
    val stk = IntArray(20)
    val high = IntArray(20)
    val low = IntArray(20)
    var indef = 0
    var lx = 0
    val lad = patrnStrlenD(ad, 0) // strlen(ad)
    var stx = 0
    var iptr = 0 // vendor dead store; kept
    var i: Int
    var j: Int
    var m: Int
    var k: Int

    for (t in 0 until 20) {
        high[t] = lad
        low[t] = 0
    }

    // for (i = 1; i <= strlen(&bd[1]); i++) - the bound computed
    // once (quirk 7); the retract-replay arms mutate i inside
    i = 1
    val bdLen = patrnStrlenD(bd, 1) // strlen(&bd[1])
    while (i <= bdLen) {
        lx++
        if (bd[i] < '0' || bd[i] > '9') {
            if (bd[i] != '.') i-- // quirk 2: retract
            count[lx] = -1
            indef = 1
            i++
            if (bd[i] >= '0' && bd[i] <= '9') {
                j = i
                while (bd[i] >= '0' && bd[i] <= '9') i++
                compilerSubstrD(bd, 1, tmp, j, i - j) // &bd[1] quirk
                cannonD(tmp)
                high[lx] = atoi(DafCRuntime.cstring(tmp))
            }
        } else {
            j = i
            while (bd[i] >= '0' && bd[i] <= '9') i++
            compilerSubstrD(bd, 1, tmp, j, i - j) // &bd[1] quirk
            cannonD(tmp)
            count[lx] = atoi(DafCRuntime.cstring(tmp))
            if (bd[i] == '.') {
                low[lx] = count[lx]
                count[lx] = -1
                indef = 1
                i++
                if (bd[i] >= '0' && bd[i] <= '9') {
                    j = i
                    while (bd[i] >= '0' && bd[i] <= '9') i++
                    compilerSubstrD(bd, 1, tmp, j, i - j) // &bd[1] quirk
                    cannonD(tmp)
                    high[lx] = atoi(DafCRuntime.cstring(tmp))
                }
            }
        }

        if (bd[i] != '"') {
            tmp[0] = bd[i]
            tmp[1] = NUL_D
            if (xindexDaf(PATRN_CNPALUE_LC, tmp, 1.toShort()) == 0 &&
                xindexDaf(PATRN_CNPALUE_UC, tmp, 1.toShort()) == 0) {
                return 99 // goto err: ierr1 = 99
            }
            pts[1][lx] = i
            pts[2][lx] = 1
            i++ // for-loop foot (continue)
            continue
        }

        j = i
        if (bd[j + 1] == '"') { // the empty literal ""
            j++
            pts[1][lx] = i
            pts[2][lx] = 0
            i = j
            i++ // for-loop foot (continue)
            continue
        }

        while (true) { // a108: if (bd[++j] == 0) goto err;
            j++
            if (bd[j] == NUL_D) return 99 // goto err
            if (bd[j] != '"') {
                if (bd[j] == Char(210)) bd[j] = '"' // quirk 3: in-place unescape
                continue // goto a108
            }
            break
        }
        pts[1][lx] = i
        pts[2][lx] = j - i
        i = j
        i++ // for-loop foot
    }

    if (indef != 1) {
        val jCell = IntCellD(0)
        matchD(pts, lx, count, ad, jCell, bd) // quirk 6: count, not ct2
        return jCell.v // ierr1 = j
    }

    stx = 0
    for (t in 1..lx) {
        if (count[t] < 0) {
            stx++
            stk[stx] = t
        }
    }
    for (t in 1..lx) {
        ct2[t] = if (count[t] >= 0) count[t] else low[t]
    }
    iptr = stx // dead store; kept
    // goto retry1 (no ct2[stk[1]]++ on first entry)

    var firstEntry = true
    while (true) {
        if (!firstEntry) ct2[stk[1]]++ // retry:
        firstEntry = false // retry1:
        if (ct2[stk[1]] > lad || ct2[stk[1]] > high[stk[1]]) {
            ct2[stk[1]] = low[stk[1]]
            m = 2
            if (stx == 1) return 0 // ierr1 = 0
            ct2[stk[m]]++
            while (true) { // recount:
                if (ct2[stk[m]] > lad || ct2[stk[m]] > high[stk[m]]) {
                    if (m >= stx) return 0 // ierr1 = 0
                    ct2[stk[m]] = low[stk[m]]
                    m++
                    ct2[stk[m]]++
                    continue // goto recount
                }
                break
            }
        }
        k = 0
        for (t in 1..lx) k = k + ct2[t]
        if (k > lad) continue // goto retry
        val jCell = IntCellD(0)
        matchD(pts, lx, ct2, ad, jCell, bd)
        if (jCell.v == 1) return 1 // (ierr1 = j) == 1: return
        // goto retry
    }
} // patrn (compiler-sys1.c)

// void patrn(ad, svPtr) - the interp-parse.cpp form (roster row
// 65). The svPtr carrier swap: bd[0] (0-based, the pm strcpy
// target), substrDaf/xindexDaf 5-arg of the interp TU; ierr1
// folds onto the Int return (the pmD relay returns it).
fun patrnSvDaf(ad: CharArray, svPtr: DafMsv): Int {

    val bd = svPtr.bd // svPtr->bd (0-based; mutable carrier, quirk 3)
    val tmp = CharArray(10)
    val pts = Array(3) { IntArray(20) }
    val count = IntArray(20)
    val ct2 = IntArray(20)
    val stk = IntArray(20)
    val high = IntArray(20)
    val low = IntArray(20)
    var indef = 0
    var lx = 0
    val lad = patrnStrlenD(ad, 0)
    var stx = 0
    var iptr = 0 // vendor dead store; kept
    var i: Int
    var j: Int
    var m: Int
    var k: Int

    for (t in 0 until 20) {
        high[t] = lad
        low[t] = 0
    }

    // for (i = 0; i <= strlen(&svPtr->bd[0]); i++) - quirk 1: the
    // <= admits the NUL terminator as the trailing dead atom
    i = 0
    val bdLen = patrnStrlenD(bd, 0) // strlen(&bd[0])
    while (i <= bdLen) {
        lx++
        if (bd[i] < '0' || bd[i] > '9') {
            if (bd[i] != '.') i-- // quirk 2: retract
            count[lx] = -1
            indef = 1
            i++
            if (bd[i] >= '0' && bd[i] <= '9') {
                j = i
                while (bd[i] >= '0' && bd[i] <= '9') i++
                substrDaf(bd, 1, tmp, j, i - j) // &svPtr->bd[1] quirk
                cannonD(tmp)
                high[lx] = atoi(DafCRuntime.cstring(tmp))
            }
        } else {
            j = i
            while (bd[i] >= '0' && bd[i] <= '9') i++
            substrDaf(bd, 1, tmp, j, i - j) // &svPtr->bd[1] quirk
            cannonD(tmp)
            count[lx] = atoi(DafCRuntime.cstring(tmp))
            if (bd[i] == '.') {
                low[lx] = count[lx]
                count[lx] = -1
                indef = 1
                i++
                if (bd[i] >= '0' && bd[i] <= '9') {
                    j = i
                    while (bd[i] >= '0' && bd[i] <= '9') i++
                    substrDaf(bd, 1, tmp, j, i - j) // &svPtr->bd[1] quirk
                    cannonD(tmp)
                    high[lx] = atoi(DafCRuntime.cstring(tmp))
                }
            }
        }

        if (bd[i] != '"') {
            tmp[0] = bd[i]
            tmp[1] = NUL_D
            // the 5-arg interp seat (patrn1SvD precedent); the
            // NUL-pattern quirk of the trailing atom rides here
            if (xindexDaf(PATRN_CNPALUE_LC, 0, tmp, 0, 1) == 0 &&
                xindexDaf(PATRN_CNPALUE_UC, 0, tmp, 0, 1) == 0) {
                return 99 // goto err: ierr1 = 99
            }
            pts[1][lx] = i
            pts[2][lx] = 1
            i++ // for-loop foot (continue)
            continue
        }

        j = i
        if (bd[j + 1] == '"') { // the empty literal ""
            j++
            pts[1][lx] = i
            pts[2][lx] = 0
            i = j
            i++ // for-loop foot (continue)
            continue
        }

        while (true) { // a108: if (bd[++j] == 0) goto err;
            j++
            if (bd[j] == NUL_D) return 99 // goto err
            if (bd[j] != '"') {
                if (bd[j] == Char(210)) bd[j] = '"' // quirk 3: in-place unescape
                continue // goto a108
            }
            break
        }
        pts[1][lx] = i
        pts[2][lx] = j - i
        i = j
        i++ // for-loop foot
    }

    if (indef != 1) {
        val jCell = IntCellD(0)
        matchD(pts, lx, count, ad, jCell, bd) // quirk 6
        return jCell.v // ierr1 = j
    }

    stx = 0
    for (t in 1..lx) {
        if (count[t] < 0) {
            stx++
            stk[stx] = t
        }
    }
    for (t in 1..lx) {
        ct2[t] = if (count[t] >= 0) count[t] else low[t]
    }
    iptr = stx // dead store; kept
    // goto retry1 (no ct2[stk[1]]++ on first entry)

    var firstEntry = true
    while (true) {
        if (!firstEntry) ct2[stk[1]]++ // retry:
        firstEntry = false // retry1:
        if (ct2[stk[1]] > lad || ct2[stk[1]] > high[stk[1]]) {
            ct2[stk[1]] = low[stk[1]]
            m = 2
            if (stx == 1) return 0 // ierr1 = 0
            ct2[stk[m]]++
            while (true) { // recount:
                if (ct2[stk[m]] > lad || ct2[stk[m]] > high[stk[m]]) {
                    if (m >= stx) return 0 // ierr1 = 0
                    ct2[stk[m]] = low[stk[m]]
                    m++
                    ct2[stk[m]]++
                    continue // goto recount
                }
                break
            }
        }
        k = 0
        for (t in 1..lx) k = k + ct2[t]
        if (k > lad) continue // goto retry
        val jCell = IntCellD(0)
        matchD(pts, lx, ct2, ad, jCell, bd)
        if (jCell.v == 1) return 1 // (ierr1 = j) == 1: return
        // goto retry
    }
} // patrn (interp-parse.cpp)
