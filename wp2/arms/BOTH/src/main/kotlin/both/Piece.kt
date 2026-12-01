package both

// Unit 213 render: libmpscpp.cpp::global::Piece (roster 213,
// batch 7, 17 LOC; units.csv rank 32). The const-char*
// overload: retrieves the receiver global's value, normalizes
// jj<0 to ii, and runs the \u0024piece engine through _piece
// with the "%d"-formatted counters, setpiece=0, empty lhs.
//
// MULTI-ROW NAME (the Piece family, journaled): FIVE corpus
// rows - units 56 (23 LOC, rank 50, b2 pending), 213 (THIS
// seat, the const char* overload :7192), 238 (17 LOC, rank 48,
// b8 pending), 303/304 (b10, the mstring::Piece twin family).
// The vendor overloads differ only in the pat adapter
// (char*/mstring/string .c_str()); the same-body fold
// adjudicates when the twins land (the Sim1W standing rule).
//
// Consults (rule base wp2/arms/BOTH/rules_v0.pl):
//   h014 out_of_scope_call - reused: Mglobal RETRIEVE direct;
//     NEW TODO stub _pieceZb (owner interp-piece.cpp::<misc>,
//     roster 114, batch 4 pending - the OLD pin said roster 103, its units.csv row (C-015-family renumber at the B10 close) - the \u0024piece engine,
//     interp-piece.cpp:97); cStringOf/writeC direct.
//   h015 grammar-collision - reused: ASCII only, no backticks,
//     no raw comment dollars, trailing newline.
//   h017 naming - reused: Piece keeps vendor name/case as a
//     GlobalRef member; the stub carries the Zb qualifier (the
//     vendor name has a leading underscore: _piece).
//   h019 class_member_carrier - reused: the member rides the
//     GlobalRef receiver; svPtr the BothCRuntime singleton.
//
// Quirks kept (ledgered):
//   - jj<0 -> ii BEFORE the counter format (the vendor
//     normalizes then sprintf %d's both).
//   - fail-throw BEFORE the piece call (kept first).
//   - the mstring tmp1 return folds to the String value flow.

// void _piece(unsigned char out[], unsigned char in[],
//             unsigned char key[], unsigned char start[],
//             unsigned char end[], int setpiece,
//             unsigned char lhs[], struct MSV *svPtr) -
// interp-piece.cpp:97. Owner: interp-piece.cpp::<misc>, roster
// 114 (batch 4; the old pin said roster 103, its units.csv row - C-015-family renumber at the B10 close).
//
// R4 stub-completion (2026-12-01, R4 tranche 4, roster row
// 104): interp-piece.cpp::<misc> (140 LOC; the DOC twin
// PieceMisc.kt): the "-1" no-start-end fold jumps the
// counter parse (the goto p1 shape); atoi parses the
// start/end counters (leading-digit fold); the
// k<0 || l<k guard prints the "\u0024Piece error" banner and
// rides sigint(100); the empty-in/key and k>l and l<=0
// early-outs clear out on the setpiece=0 arm; the two
// xindex walks (the unit-260 engine seat) advance m/n per
// the vendor; the goto piece1 from the second walk's m<=0
// arm SKIPS the m = m - k line (the vendor control flow
// kept exact); the piece1 m==0 clear-out, the setpiece=1
// rebuild arm (substr 1..k-1, the tmp[k]=1 byte and
// tmp[k+1]=0 NUL, the lhs strcat, the k+m-1 tail strcat
// under the strlen guard, and the sym_ / Mglobal STORE
// route on the out[0] != '^' test), and the final
// substr(tmp2, out, k, m) are vendor-verbatim.
// Consults (2026-12-01T00:00:00Z, nominal): BASE-log rows
// hit-reuse: h014 (the stub-release flip; the Piece
// overload binds unchanged), h007 (the CharArray C-buffer
// seats), h009 (the %d counter fold at the Piece caller),
// h017 (the vendor names kept); hit-adapt: h010 (the
// (short) m call-edge casts ride the xindex Int seat),
// h013 (the dead symflg-style redundant nested
// setpiece==0 test inside piece1 kept as the vendor shape).
// Dafny: EXEMPT (byte-domain scan walk with print+abort
// seats; journal row).
internal fun _pieceZb(
    out: CharArray,
    ind: CharArray,
    key: String,
    start: String,
    end: String,
    setpiece: Int,
    lhs: String,
    sv: Msv,
) {
    val tmp2 = CharArray(STR_MAX)
    val tmp3 = CharArray(STR_MAX)
    var k: Int
    var l: Int
    var m: Int
    var n: Int

    // if (strcmp((char *) start, "-1") == 0) { k = 1; l = 1;
    //     goto p1; }
    if (start == "-1") { // no start or end
        k = 1
        l = 1
    } else {
        // strmove(tmp2, start); k = atoi((char *) tmp2);
        k = pieceAtoiZb(start)
        l = k // default end is same as start

        // if (strcmp((char *) end, "-1") != 0) { ... }
        if (end != "-1") {
            l = pieceAtoiZb(end)
        }

        // if (k < 0 || l < k) { printf(...); sigint(100); }
        if (k < 0 || l < k) {
            System.out.print("** \u0024Piece error start=" + k + " end=" + l + "\n")
            sigint(100)
        }
    }

    // p1: strmove(tmp2, in); strmove(tmp3, key);
    writeC(tmp2, cStringOf(ind))
    writeC(tmp3, key)

    // if (tmp2[0] == 0 || tmp3[0] == 0 || k > l || l <= 0) {
    //     if (setpiece == 0) strmove(out, ""); return; }
    if (tmp2[0] == 0.toChar() || tmp3[0] == 0.toChar() || k > l || l <= 0) {
        if (setpiece == 0) writeC(out, "")
        return
    }

    m = 0
    n = 0

    // while (n < k - 1) { m = xindex(tmp2, tmp3, (short) m) + 1;
    //     if (m == 1) { if (setpiece == 0) strmove(out,"");
    //     return; } n++; }
    while (n < k - 1) {
        m = xindex(tmp2, tmp3, m) + 1

        if (m == 1) {
            if (setpiece == 0) writeC(out, "")
            return
        }

        n++
    }

    // if (k != 1) k = m + strlen((char *) tmp3) - 1;
    if (k != 1) k = m + cStringOf(tmp3).length - 1

    m = 0
    n = 0

    // while (n != l) { m = xindex(tmp2, tmp3, (short) (m + 1));
    //     if (m <= 0) { m = strlen(tmp2) + 1; goto piece1; }
    //     else n++; }
    var jumpPiece1 = false
    while (n != l) {
        m = xindex(tmp2, tmp3, m + 1)

        if (m <= 0) {
            m = cStringOf(tmp2).length + 1
            jumpPiece1 = true
            break
        } else {
            n++
        }
    }

    // m = m - k; - SKIPPED on the goto piece1 path (vendor)
    if (!jumpPiece1) m = m - k

    // piece1: if (m == 0 && setpiece == 0) {
    //     if (setpiece == 0) strmove(out, ""); return; }
    if (m == 0 && setpiece == 0) {
        if (setpiece == 0) writeC(out, "")
        return
    }

    if (setpiece == 1) {
        // char tmp[STR_MAX]; strmove((unsigned char *) tmp, in);
        val tmp = CharArray(STR_MAX)
        writeC(tmp, cStringOf(ind))

        // substr(tmp2, (unsigned char *) tmp, 1, k - 1);
        substr(tmp2, 0, tmp, 1, k - 1)

        // tmp[k] = 1; tmp[k + 1] = 0;
        tmp[k] = 1.toChar()
        tmp[k + 1] = 0.toChar()

        // strcat(tmp, (char *) lhs);
        pieceStrcatZb(tmp, lhs)

        // if (k + m - 1 < strlen((char *) tmp2))
        //     strcat(tmp, (char *) &tmp2[k + m - 1]);
        if (k + m - 1 < cStringOf(tmp2).length) {
            pieceStrcatAtZb(tmp, tmp2, k + m - 1)
        }

        // if (out[0] != '^') sym_(0, out, (unsigned char*) tmp, svPtr);
        // else Mglobal (STORE, out, (unsigned char *) tmp, svPtr);
        if (out[0] != '^') sym_(0, cStringOf(out), tmp, sv)
        else Mglobal(STORE, out, tmp, sv)
        return
    }

    // substr(tmp2, out, k, m);
    substr(tmp2, 0, out, k, m)
}

// atoi over the String counter seat (libc atoi; leading
// digits only - the private fold of this render)
private fun pieceAtoiZb(s: String): Int {
    var k = 0
    var neg = false
    if (k < s.length && (s[k] == '+' || s[k] == '-')) {
        neg = s[k] == '-'
        k++
    }
    var v = 0
    while (k < s.length && s[k] in '0'..'9') {
        v = v * 10 + (s[k] - '0')
        k++
    }
    return if (neg) -v else v
}

// strcat(dst, src-string) - the C-string append at the dst
// NUL
private fun pieceStrcatZb(dst: CharArray, src: String) {
    var k = 0
    while (dst[k] != 0.toChar()) k++
    for (j in src.indices) dst[k + j] = src[j]
    dst[k + src.length] = 0.toChar()
}

// strcat(dst, &src[off]) - the suffix append (the
// &tmp2[k + m - 1] tail)
private fun pieceStrcatAtZb(dst: CharArray, src: CharArray, off: Int) {
    var k = 0
    while (dst[k] != 0.toChar()) k++
    var j = off
    while (j < src.size && src[j] != 0.toChar()) {
        dst[k] = src[j]
        k++
        j++
    }
    dst[k] = 0.toChar()
}

// mstring global::Piece(const char *pat, int ii, int jj) -
// libmpscpp.cpp:7192
internal fun GlobalRef.Piece(pat: String, ii: Int, jj: Int): String {
    val gtmp = CharArray(STR_MAX)
    val tmp = CharArray(STR_MAX)

    val f = Mglobal(RETRIEVE, ref.toCharArray(), gtmp, svPtr)

    if (f == 0) {
        GlobalExceptionCode = GLOBAL_NOT_FOUND
        throw MumpsGlobalException()
    }

    val j2 = if (jj < 0) ii else jj // if (jj<0) jj=ii;

    // sprintf(cc1,"%d",ii); sprintf(cc2,"%d",jj)
    _pieceZb(
        tmp, gtmp, pat,
        ii.toString(), j2.toString(),
        0, "",
        svPtr,
    )
    return cStringOf(tmp) // tmp1 = tmp; return tmp1;
}
