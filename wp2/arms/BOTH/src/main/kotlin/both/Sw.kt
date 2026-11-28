package both

import java.util.Locale

// R4 stub-completion (2026-11-28, R4 tranche 3, roster row 34):
// libmpscpp.cpp::sw (148 LOC; the DOC twin Sw.kt) - the
// Smith-Waterman entry point: primes the penalties/sizes,
// fills the cost matrix, optionally prints the matrix, locates
// the max cell, runs the traceback (the row-50 prnt render,
// Prnt.kt), scores the result, and prints the alignment
// blocks. The seat keeps the name sw (the unit-158
// SmithWaterman call binds unchanged; the BothStubs TODO stub
// is REMOVED by this render, the BifsZfcn stub-removal
// precedent).
//
// Consults (BASE-log rows hit-reuse/hit-adapt, nominal
// 2026-11-28T00:00:00Z):
//   h001 io_stream - hit-adapt: fprintf(svPtr->out_file
//     [svPtr->io],...) rides the arm RandomAccessFile carrier
//     (the h020 FILE* fold; an unopened unit SKIPS the write -
//     the vendor would dereference a closed FILE*, documented
//     divergence, the InterpParseInout ?.let fold); cout maps
//     to System.out (the DOC twin H-001 fold).
//   h007 char_buffer - hit-reuse: the m1/m2 reverse-copy
//     buffers keep the vendor 2*(len/2)+1 sizing (the
//     odd-length IOOBE is the vendor UB quantized, the DOC
//     twin ledger); t1/t2 the 60-char window slices.
//   h009 format_string - hit-reuse: printf formats collapse
//     to String.format Locale.US.
//   h013 dead_store - hit-reuse: the ShowAlign && 0 header
//     banner block is vendor-dead (kept as the comment ledger
//     below); the i=0/i=Maxscorex ghost assignments around
//     the score-only block kept as the run-block ghost ledger;
//     the trailing free loop is a JVM GC no-op (comments).
//   h014 out_of_scope_call - hit-reuse: the penalty globals
//     GAP/MISMATCH/MATCH ride the Misc8 definition-site
//     carriers (scoreC's readers; this unit owns the writes);
//     the matrix/sizes/S_RESULT ride SwGlobals (the Misc3
//     holder seated for this unit); nodashC and prnt direct.
//   h017 naming - hit-reuse: the vendor parameter names
//     (ShowAlign, ShowMatrix, gap, mismatch, match) keep the
//     stub seat signature (the unit-158 seat-name mismatch
//     journal stands); Maxscore/Maxscorex/score/ix/jx/x/top/
//     i/j/k/m/n/imax/jmax keep vendor names.
//   h020 pointer_handle - hit-adapt: malloc rides CharArray
//     with the out-of-memory raise(SIGSEGV) rendered as a
//     thrown Error (the vendor aborts; the DOC twin fold).
//   Dafny: EXEMPT (recursive Cost memo walk plus the fprintf
//     I/O face; the family exemption, journal row).
//
// Vendor quirks kept (ledgered):
//   - the caller passes sax/smx onto the show flags and
//     gapx/mmx/max onto the penalty seats by position (the
//     unit-158 journal; forwarded verbatim here).
//   - the buffer sizing at half the result length
//     (2*(len/2)+1); the reverse-copy index walks; m1x/m2x
//     base computations via nodash.
//   - ShowMatrix off still scans the full matrix for the max
//     cell (the vendor else branch kept verbatim).

// fputc/fprintf folds over the out_file carrier (the
// InterpParseInout private-helper precedent: re-seated per TU)
private fun outwSwZb(): java.io.RandomAccessFile? = svPtr.out_file[svPtr.io]

private fun writeRafCharSw(raf: java.io.RandomAccessFile, c: Char) {
    raf.write(c.code and 0xff)
}

private fun writeRafStringSw(raf: java.io.RandomAccessFile, s: String) {
    raf.write(s.toByteArray(Charsets.ISO_8859_1))
}

// strncpy(t1, src+al, 60); t1[60]=0 - the 60-char window slice.
private fun slice60Sw(src: CharArray, al: Int): CharArray {
    val out = CharArray(80)
    var i = 0
    while (i < 60 && al + i < src.size && src[al + i] != '\u0000') {
        out[i] = src[al + i]
        i++
    }
    out[60] = '\u0000'
    return out
}

// int Cost(char *s, char *t, int i, int j) - libmpscpp.cpp:8128:
// the memoized recursive cost fill over the matrix (non-roster
// file-scope helper; seated here per the DOC Stubs.init/Cost
// precedent). The EMPTY_CELL test is the -32768 short domain.
private const val EMPTY_CELL_SW: Short = -32768

private fun costSwZb(s: String, t: String, i: Int, j: Int): Int {
    val aa = SwGlobals.a ?: throw IllegalStateException(
        "sw: matrix __a not initialized"
    )

    if (aa[i][j] != EMPTY_CELL_SW) return aa[i][j].toInt()

    if (i <= 0 || j <= 0) {
        aa[i][j] = 0
        return 0
    }

    var a = costSwZb(s, t, i - 1, j - 1) + if (s[i] == t[j]) MATCH else MISMATCH
    val b = costSwZb(s, t, i - 1, j) + GAP
    val c = costSwZb(s, t, i, j - 1) + GAP

    if (b > a) a = b

    if (c > a) a = c

    if (a <= 0) a = 0

    aa[i][j] = a.toShort()
    return a
}

// void init() - libmpscpp.cpp:8096: the matrix allocation and
// EMPTY_CELL fill; raise(SIGSEGV) on the out-of-memory arm
// renders as the thrown Error (the DOC twin fold; the JVM
// array allocation does not fail soft).
private fun initSwZb() {
    SwGlobals.a = Array(SwGlobals.Size) { ShortArray(SwGlobals.Size_t) }
    for (i in 0 until SwGlobals.Size) {
        for (j in 0 until SwGlobals.Size_t) {
            SwGlobals.a!![i][j] = EMPTY_CELL_SW
        }
    }
    SwGlobals.S_RESULT = ""
}

// int sw(char *s, char *t, int ShowAlign, int ShowMatrix,
// int gap, int mismatch, int match) - libmpscpp.cpp:8153
internal fun sw(s: String, t: String, showAlign: Int, showMatrix: Int,
                gap: Int, mismatch: Int, match: Int): Int {
    var Maxscore = 0
    var Maxscorex = -1
    var score: Int
    var top: Int
    var imax = 0
    var jmax = 0

    GAP = gap
    MISMATCH = mismatch
    MATCH = match

    SwGlobals.Size_s = s.length
    SwGlobals.Size_t = t.length
    SwGlobals.Size = SwGlobals.Size_s

    if (SwGlobals.Size_t > SwGlobals.Size) SwGlobals.Size = SwGlobals.Size_t

    SwGlobals.Size += 2
    SwGlobals.sx = 0
    initSwZb()

    // VENDOR DEAD BLOCK (ShowAlign && 0, h013; NOT translated):
    // the "S-W Alignments for:" banner and the two 60-char
    // window dumps of s and t with the "%6d %s" ruler.

    costSwZb(s, t, SwGlobals.Size_s - 1, SwGlobals.Size_t - 1)

    if (showMatrix != 0) {
        top = 0
        outwSwZb()?.let { writeRafStringSw(it, "      ") }

        var i = 0
        while (i < t.length) { // t[i] != 0 (C-string bound fold)
            outwSwZb()?.let { writeRafStringSw(it, String.format(Locale.US, "%5d", i)) }
            i++
        }

        outwSwZb()?.let { writeRafStringSw(it, "\n      ") }

        i = 0
        while (i < t.length) {
            outwSwZb()?.let { writeRafStringSw(it, String.format(Locale.US, "    %c", t[i])) }
            i++
        }

        outwSwZb()?.let { writeRafStringSw(it, "\n") }

        i = 0
        while (i < s.length) {
            outwSwZb()?.let {
                writeRafStringSw(it, String.format(Locale.US, "%3d %c ", i, s[i]))
            }

            var j = 0
            while (j < t.length) { // t[j] != 0 (C-string bound fold)
                val aa = SwGlobals.a!!
                if (aa[i][j] != EMPTY_CELL_SW) {
                    outwSwZb()?.let {
                        writeRafStringSw(it, String.format(Locale.US, "%5d", aa[i][j]))
                    }
                } else {
                    outwSwZb()?.let { writeRafStringSw(it, "      ") }
                }

                if (aa[i][j] > top) {
                    top = aa[i][j].toInt()
                    imax = i
                    jmax = j
                }
                j++
            }

            outwSwZb()?.let { writeRafStringSw(it, "\n") }
            i++
        }
    } else {
        top = 0

        var i = 0
        while (i < s.length) { // s[i] != 0 (C-string bound fold)
            var j = 0
            while (j < t.length) { // t[j] != 0 (C-string bound fold)
                val aa = SwGlobals.a!!
                if (aa[i][j] > top) {
                    top = aa[i][j].toInt()
                    imax = i
                    jmax = j
                }
                j++
            }
            i++
        }
    }

    if (top == 0) {
        if (showAlign != 0) System.out.println("No matches")

        return 0
    }

    prnt(0, s, t, imax, jmax)
    Maxscorex = -1
    score = 0
    run {
        // vendor ghost: i stays 0 in this block (i=0; i=Maxscorex
        // around the score-only run block, h013)
        val i = 0
        val max = SwGlobals.S_RESULT.length - 1

        var k = 0
        while (k < max) {
            score = if (SwGlobals.S_RESULT[k] == SwGlobals.S_RESULT[k + 1]) {
                score + MATCH
            } else if (SwGlobals.S_RESULT[k] == '-' ||
                SwGlobals.S_RESULT[k + 1] == '-') {
                score + GAP
            } else {
                score + MISMATCH
            }
            k += 2
        }

        if (score > Maxscore) {
            Maxscore = score
            Maxscorex = i
        }
    }

//--------------------------------------------------
    score = 0
    // vendor: i = Maxscorex (unused below; ghost ledger)

    if (Maxscorex < 0) {
        System.out.println("No alignments")
    } else if (showAlign != 0) {
        var m = 1
        m = SwGlobals.S_RESULT.length
        var k = m
        m /= 2
        k = m // vendor: k = m = m/2

        // VENDOR QUIRK: the buffers are sized on the halved
        // length (2*(len/2)+1) - kept. The malloc failure arms
        // print and raise(SIGSEGV); rendered as thrown Errors
        // (h020). The reverse-copy index walks are the
        // vendor's; an odd-length result walks out of bounds
        // (the vendor UB, quantized by the JVM bounds check).
        val m1: CharArray
        val m2: CharArray
        try {
            m1 = CharArray(2 * m + 1)
            m2 = CharArray(2 * m + 1)
        } catch (e: OutOfMemoryError) {
            System.out.println("Out of memory")
            throw Error("SIGSEGV")
        }

        m1[k] = '\u0000'; k--
        m2[m] = '\u0000'; m--

        var j = 0
        while (j < SwGlobals.S_RESULT.length) { // reverse copy
            m1[k] = SwGlobals.S_RESULT[j]; k--
            m2[m] = SwGlobals.S_RESULT[j + 1]; m--
            j += 2
        }

        // display alignments and calculate score

        score = 0
        val m1Length = strlenC(m1)
        val m2Length = strlenC(m2)
        var m1x = imax - nodashC(cStringOf(m1)) + 1
        var m2x = jmax - nodashC(cStringOf(m2)) + 1

        var al = 0
        while (al < m1Length) {
            val t2: CharArray

            if (al >= m2Length) {
                t2 = CharArray(80)
                t2[0] = ' '
                t2[1] = '\u0000'
            } else {
                t2 = slice60Sw(m2, al)
            }

            val t1 = slice60Sw(m1, al)

            outwSwZb()?.let {
                writeRafStringSw(
                    it,
                    String.format(Locale.US, "%5d %s %d\n",
                        m1x, cStringOf(t1), m1x + nodashC(cStringOf(t1)))
                )
            }
            m1x = m1x + nodashC(cStringOf(t1)) + 1
            outwSwZb()?.let { writeRafStringSw(it, "      ") }

            var j2 = 0
            while (t1[j2] != '\u0000') {
                if (t1[j2] == t2[j2] && t1[j2] != '-') {
                    outwSwZb()?.let { writeRafCharSw(it, ':') }
                    score += MATCH
                } else if (t1[j2] == '-' || t2[j2] == '-') {
                    score += GAP
                    outwSwZb()?.let { writeRafCharSw(it, ' ') }
                } else {
                    score += MISMATCH
                    outwSwZb()?.let { writeRafCharSw(it, ' ') }
                }
                j2++
            }

            outwSwZb()?.let { writeRafStringSw(it, "\n") }
            outwSwZb()?.let {
                writeRafStringSw(
                    it,
                    String.format(Locale.US, "%5d %s %d\n\n",
                        m2x, cStringOf(t2), m2x + nodashC(cStringOf(t2)))
                )
            }
            m2x = m2x + nodashC(cStringOf(t2)) + 1

            al += 60
        }

        // free(m1)/free(m2): JVM GC no-op
    }

//--------------------------------------------------
    // VENDOR TAIL: for (i=0; i<Size_s; i++) free(__a[i]);
    // free(__a); - rendered as a GC no-op ledger (the matrix
    // __a is the SwGlobals seat owned by this alignment unit).

    return Maxscore
}
