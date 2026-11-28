package both

// R4 stub-completion (2026-11-28, R4 tranche 3, roster row 50):
// libmpscpp.cpp::prnt (33 LOC; the DOC twin Prnt.kt) - the
// diagonal traceback of the Smith-Waterman alignment matrix:
// three branches (diagonal, up, left) append two-char pairs to
// the alignment result S_RESULT and walk the indices; vendor
// branch order and break conditions kept. The matrix/S_RESULT
// state rides the SwGlobals holder (LibmpscppMisc3.kt, the sw
// file-scope seats); the cell score rides scoreC
// (LibmpscppMisc8.kt, the GAP/MATCH/MISMATCH readers). The
// only caller is the row-34 sw render (Sw.kt).
//
// Consults (BASE-log rows hit-reuse/hit-adapt, nominal
// 2026-11-28T00:00:00Z):
//   h007 char_buffer - hit-adapt: the DOC twin's two-char
//     local tmp buffer renders as the inline pair append (the
//     buffer-role classification); the s/t carriers are the
//     arm String face (the sw seat signature).
//   h012 unsigned_byte_domain - hit-reuse: the matrix cells
//     are the vendor short domain (SwGlobals.a ShortArray);
//     the Score sums widen to Int for the comparison (the
//     explicit-widening rule).
//   h014 out_of_scope_call - hit-reuse: Score is scoreC,
//     EMPTY_CELL the -32768 short const re-seated locally
//     (the Misc3 holder const is private to its TU); the
//     un-initialized matrix raises the vendor UB as the
//     IllegalStateException (the DOC twin quantization).
//   h017 naming - hit-reuse: prnt/ss/s/t/imax/jmax keep
//     vendor names (ss dead in the body, kept in shape).
//   Dafny: EXEMPT (the walk mutates the file-scope
//     S_RESULT/String state; no decidable core, journal row).
//
// Vendor quirks kept (ledgered):
//   - the vendor EMPTY_CELL test reads __a[imax][jmax] AFTER
//     the zero test (order kept); ss is dead.
//   - the dash literal is the plain hyphen byte 0x2d (the DOC
//     twin charDash domain note).

// #define EMPTY_CELL -32768 (short domain, the Misc3 re-seat)
private const val EMPTY_CELL_PRNT: Short = -32768

internal fun prnt(ss: Int, s: String, t: String, imaxIn: Int, jmaxIn: Int): Int {
    var imax = imaxIn
    var jmax = jmaxIn

    while (true) {
        if (imax <= 0 || jmax <= 0) break

        val aa = SwGlobals.a ?: throw IllegalStateException(
            "prnt: matrix __a not initialized"
        )
        if (aa[imax][jmax].toInt() == 0) break

        if (aa[imax][jmax] == EMPTY_CELL_PRNT) break

        // if (Score(s[imax],t[jmax])+__a[imax-1][jmax-1]
        //     == __a[imax][jmax]) - on the diagonal
        if (scoreC(s[imax], t[jmax]) + aa[imax - 1][jmax - 1].toInt()
            == aa[imax][jmax].toInt()) {
            SwGlobals.S_RESULT = SwGlobals.S_RESULT + s[imax] + t[jmax]
            imax--
            jmax--
            continue
        }

        // if (Score(s[imax],'-')+__a[imax-1][jmax] == __a[imax][jmax])
        if (scoreC(s[imax], '-') + aa[imax - 1][jmax].toInt()
            == aa[imax][jmax].toInt()) {
            SwGlobals.S_RESULT = SwGlobals.S_RESULT + s[imax] + '-'
            imax--
            continue
        }

        // if (Score('-',t[jmax]) + __a[imax][jmax-1] == __a[imax][jmax])
        if (scoreC('-', t[jmax]) + aa[imax][jmax - 1].toInt()
            == aa[imax][jmax].toInt()) {
            SwGlobals.S_RESULT = SwGlobals.S_RESULT + '-' + t[jmax]
            jmax--
            continue
        }
    }

    return 0
}
