package daf

// Unit 158 (DAF B6 T1, simple): libmpscpp.cpp::SmithWaterman
// (17 LOC, score 7.7, rank 58): the bsv char* wrapper of the
// Smith-Waterman sequence scorer: the two operand strings get the
// leading-blank carriers, the five tuning integers parse via
// sscanf %d, and the sw core returns its integer score printed into
// a static char[32].
// Consults (2026-11-22T15:46:30Z, nominal): BASE-log rows 80/101
// hit-reuse (the bsv wrapper shape of the LibmpscppMisc9 family:
// first split-arg probe, node/operand seats, opcode strings as
// CharArray carriers; the leading ' ' carriers kept verbatim as
// String concatenation per the row-101 mstring fold), row 28
// hit-adapt (the five sscanf %d calls -> the DafCRuntimeT2 atoi; the
// row-28 leading-int parse with the documented overflow clamp),
// rows 33/56 hit-adapt (sprintf(tmp, \"%d\", sax) over static char
// tmp[32] returned by pointer: the C idiom is a shared static
// buffer overwritten per call; the render returns a fresh String
// per call (row 56) with the single-buffer hazard ledgered: callers
// of the vendor code that retain the pointer across calls would
// alias; no DAF caller does), row 37 hit-reuse (the sw core
// released in place as swD below: R1 stub-completion roster row 34,
// vendor libmpscpp.cpp::sw at :8153, 148 LOC).
// Dafny: EXEMPT (stub-relay wrapper; journal row).

// int sw(char *s, char *t, int ShowAlign, int ShowMatrix, int gap,
// int mismatch, int match) - R1 stub-completion (2026-11-28,
// tranche 7, roster row 34): the Smith-Waterman core: assigns the
// GAP/MISMATCH/MATCH tuning ints (the swSetScoresD write port of
// the private DafSwScore carrier, LibmpscppMisc8.kt), sizes the
// matrix off the two strings, walks Cost over it, prints the
// matrix when ShowMatrix, finds the top cell, traces it via the
// released prntD, scores the S_RESULT traceback, and on ShowAlign
// renders the 60-column alignment display.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 6/22
// hit-reuse (Size_s/Size_t/__a/S_RESULT ride the SmithWatermanD
// singleton; init() is the released initSmithWaterman seat), row 2
// family hit-reuse (the inline Score calls resolve to scoreCharD of
// LibmpscppMisc8.kt; the DIRECT tuning-int tests use the swGapD/
// swMatchD/swMismatchD read ports added scoreCharD-adjacent - the
// vendor loop orders equal->MATCH first, which differs from
// scoreCharD's dash-first when both chars are '-'), row 56 family
// hit-adapt (fprintf(svPtr->out_file[...]) and cout << map to
// System.out.print per the Interpret.kt Write fold; the C++ string
// S_RESULT rides the Kotlin String), rows 81/91 hit-adapt (the
// char *m1/*m2 malloc carriers fold onto CharArray staging read
// back through cstring; the malloc-NULL raise(SIGSEGV) arms render
// comment-only per the row 46 documented-divergence discipline -
// the JVM allocation fails through OOME natively), row 30
// hit-adapt (Cost, roster row 83, PROMOTED public by the R3
// render-close 2026-11-28 as the same-file costSwD seat - the
// recursive body reads the matrix through the singleton).
// Vendor quirks kept verbatim: (1) Size (the max-of-two +2) and sx
// are assigned and NEVER read by the body - comment-only folds
// (the unused-local ledger); (2) the ShowAlign alignment banner is
// guarded by the constant-false `ShowAlign && 0` - the whole block
// is dead vendor code, rendered comment-only; (3) imax/jmax are
// C-uninitialized until a top-cell find - Kotlin initializes to 0,
// and the top==0 return guards the unfound path anyway; (4) the
// `int max=S_RESULT.length()-1` inner local shadows the match
// parameter - renamed maxL in the fold; (5) the ShowMatrix
// EMPTY_CELL arm prints THREE spaces against the five-wide %5d of
// the filled arm - kept verbatim (a vendor column misalignment);
// (6) free(__a[i])/free(__a) render comment-only (GC); (7) the
// t2 carrier in the alignment display is 60-capped with NUL
// padding - the fold reads past-end t2 bytes as NUL_D (the row-8
// read-guard family).
// Dafny: EXEMPT (matrix walk + IO display over the singleton
// carrier; journal row).

fun swD(s1: String, s2: String, sax: Int, smx: Int, gapx: Int,
        mmx: Int, max: Int): Int {

    val s = s1 // char *s
    val t = s2 // char *t
    val ShowAlign = sax
    val ShowMatrix = smx

    var Maxscore = 0
    var Maxscorex = -1
    var score: Int
    var imax = 0 // C-uninitialized until the top-cell find (quirk 3)
    var jmax = 0

    // GAP=gap; MISMATCH=mismatch; MATCH=match;
    swSetScoresD(gapx, mmx, max)

    // Size=Size_s=strlen(s); Size_t=strlen(t);
    SmithWatermanD.sizeS = s.length
    SmithWatermanD.sizeT = t.length

    // if (Size_t>Size) Size=Size_t; Size+=2;
    // (Size is never read again by the body - the vendor quirk
    // kept as the comment-only assignment; sx=0 likewise)
    // sx=0;

    initSmithWaterman() // init();

    // if (ShowAlign && 0) { ... the S-W Alignments banner ... }
    // DEAD VENDOR BLOCK (the constant-false `ShowAlign && 0`
    // guard): the two 60-column banner loops and the fprintf
    // "%6d %s\n" prints never execute; rendered comment-only
    // (quirk 2).

    // Cost(s,t,Size_s-1,Size_t-1);
    costSwD(s, t, SmithWatermanD.sizeS - 1, SmithWatermanD.sizeT - 1)

    var top = 0 // (declared in BOTH vendor arms; hoisted for the
    // tail read - the else-arm shape identical)

    if (ShowMatrix != 0) {

        System.out.print("      ") // fprintf(..., "      ");

        for (i in 0 until t.length) // for (i=0; t[i]!=0; i++)
            System.out.print(String.format(java.util.Locale.US,
                    "%5d", i))

        System.out.print("\n      ")

        for (i in 0 until t.length) // for (i=0; t[i]!=0; i++)
            System.out.print("    " + t[i]) // "    %c"

        System.out.print("\n")

        for (i in 0 until s.length) { // for (i=0; s[i]!=0; i++)

            // fprintf(..., "%3d %c ", i, s[i]);
            System.out.print(String.format(java.util.Locale.US,
                    "%3d %c ", i, s[i]))

            for (j in 0 until t.length) { // for (j=0; t[j]!=0; j++)

                if (SmithWatermanD.a[i][j] != EMPTY_CELL_D)
                    System.out.print(String.format(java.util.Locale.US,
                            "%5d", SmithWatermanD.a[i][j]))
                else
                    System.out.print("   ") // the 3-space quirk (5)

                if (SmithWatermanD.a[i][j] > top) {
                    top = SmithWatermanD.a[i][j].toInt()
                    imax = i
                    jmax = j
                }
            }

            System.out.print("\n")
        }
    } else {

        for (i in 0 until s.length) { // for (i=0; s[i]!=0; i++)
            for (j in 0 until t.length) { // for (j=0; t[j]!=0; j++)
                if (SmithWatermanD.a[i][j] > top) {
                    top = SmithWatermanD.a[i][j].toInt()
                    imax = i
                    jmax = j
                }
            }
        }
    }

    if (top == 0) {

        if (ShowAlign != 0) System.out.print("No matches\n")
        // cout << "No matches" << endl;

        return 0
    }

    prntD(0, s, t, imax, jmax) // prnt(0,s,t,imax,jmax);

    Maxscorex = -1
    score = 0
    var i = 0
    run { // the braced score-only block (verbatim vendor shape)

        // no show alignments - score only
        val maxL = SmithWatermanD.sResult.length - 1
        // (int max shadows the match parameter - renamed maxL)

        var k = 0
        while (k < maxL) { // for (k=0; k<max; k=k+2)
            if (SmithWatermanD.sResult[k] == SmithWatermanD.sResult[k + 1])
                score += swMatchD()
            else if (SmithWatermanD.sResult[k] == '-' ||
                    SmithWatermanD.sResult[k + 1] == '-')
                score += swGapD()
            else
                score += swMismatchD()
            k += 2
        }

        if (score > Maxscore) {
            Maxscore = score
            Maxscorex = i
        }
    }

    //--------------------------------------------------
    score = 0
    i = Maxscorex

    if (Maxscorex < 0) {

        System.out.print("No alignments\n") // cout << "No alignments" << endl;
    } else if (ShowAlign != 0) {

        var m = SmithWatermanD.sResult.length // m=S_RESULT.length();
        m /= 2 // k=m=m/2;

        // (m1=(char *) malloc(2*m+1)) == NULL -> "Out of memory" +
        // raise(SIGSEGV): the malloc-NULL arms render comment-only
        // (the row 46 documented-divergence discipline - the JVM
        // CharArray allocation fails through OOME natively)
        val m1c = CharArray(2 * m + 1)
        val m2c = CharArray(2 * m + 1)

        var k = m
        m1c[k] = NUL_D; k-- // m1[k--]=0;
        m2c[m] = NUL_D; m-- // m2[m--]=0;

        var j = 0
        while (j < SmithWatermanD.sResult.length) { // reverse copy
            m1c[k] = SmithWatermanD.sResult[j]; k--
            m2c[m] = SmithWatermanD.sResult[j + 1]; m--
            j += 2
        }

        val m1 = DafCRuntime.cstring(m1c) // strlen(m1)
        val m2 = DafCRuntime.cstring(m2c)

        // display alignments and calculate score

        score = 0
        val m1Length = m1.length
        val m2Length = m2.length
        var m1x = imax - nodashD(m1) + 1
        var m2x = jmax - nodashD(m2) + 1

        var al = 0
        while (al < m1Length) { // for (al=0; al<m1Length; al=al+60)

            // strncpy(t1,m1+al,60); t1[60]=0; (the NUL-padded
            // strncpy folds onto the substring)
            val t1 = if (al + 60 <= m1Length) m1.substring(al, al + 60)
            else m1.substring(al)

            // if (al>=m2Length) strcpy(t2," "); else strncpy(t2,m2+al,60);
            val t2 = if (al >= m2Length) " "
            else if (al + 60 <= m2Length) m2.substring(al, al + 60)
            else m2.substring(al)

            // fprintf(..., "%5d %s %d\n", m1x, t1, m1x+nodash(t1));
            System.out.print(String.format(java.util.Locale.US,
                    "%5d %s %d\n", m1x, t1, m1x + nodashD(t1)))
            m1x = m1x + nodashD(t1) + 1

            System.out.print("      ")

            j = 0
            while (j < t1.length) { // for (j=0; t1[j]!=0; j++)

                val t2j = if (j < t2.length) t2[j] else NUL_D
                // (past-end t2 bytes read as NUL - quirk 7)

                if (t1[j] == t2j && t1[j] != '-') {
                    System.out.print(":")
                    score += swMatchD()
                } else if (t1[j] == '-' || t2j == '-') {
                    score += swGapD()
                    System.out.print(" ")
                } else {
                    score += swMismatchD()
                    System.out.print(" ")
                }
                j++
            }

            System.out.print("\n")

            // fprintf(..., "%5d %s %d\n\n", m2x, t2, m2x+nodash(t2));
            System.out.print(String.format(java.util.Locale.US,
                    "%5d %s %d\n\n", m2x, t2, m2x + nodashD(t2)))
            m2x = m2x + nodashD(t2) + 1

            al += 60
        }

        // free(m1); free(m2); - comment-only (the GC fold)
    }

    //--------------------------------------------------

    // for (i=0; i<(Size_s); i++) free(__a[i]); free(__a);
    // - comment-only (the GC fold)

    return Maxscore
}

// int Cost(char *s, char *t, int i, int j) - the vendor
// libmpscpp.cpp::Cost (roster row 83, R3 tranche 3): the
// vendor libmpscpp.cpp:8122 recursive cell scorer: the
// memoized diagonal/gap walk over the __a matrix, max-of-three
// with the zero clamp. Rendered in the R1 session as the
// private same-file fold so the released swD body could call
// it verbatim; PROMOTED public by the R3 render-close
// (2026-11-28): this seat is the row-83 claim (crosswalk unit
// 74, core stratum B3, daf_seq 289, 15 LOC; vendor
// libmpscpp.cpp:8122, physically verified - the promotion keeps
// the SAME name/signature the swD call site binds, the
// stub-release discipline; the body below is UNCHANGED).
// Vendor quirks kept: the s[i]==t[j] ternary answers MATCH or
// MISMATCH only (NOT Score - a '-' pair never reaches the GAP
// value here); the i<=0 || j<=0 boundary writes 0 into the cell
// and returns 0 (the 0 row/col are seeds, not EMPTY_CELL).
fun costSwD(s: String, t: String, i: Int, j: Int): Int {

    if (SmithWatermanD.a[i][j] != EMPTY_CELL_D)
        return SmithWatermanD.a[i][j].toInt()

    if (i <= 0 || j <= 0) {
        SmithWatermanD.a[i][j] = 0
        return 0
    }

    var A = costSwD(s, t, i - 1, j - 1) +
            if (s[i] == t[j]) swMatchD() else swMismatchD()
    val b = costSwD(s, t, i - 1, j) + swGapD()
    val c = costSwD(s, t, i, j - 1) + swGapD()

    if (b > A) A = b

    if (c > A) A = c

    if (A <= 0) A = 0

    SmithWatermanD.a[i][j] = A.toShort()
    return A
}

fun SmithWatermanW(svptr: DafMsv, ep: CharArray, s1: CharArray, s2: CharArray,
                  sa: CharArray, sm: CharArray, gap: CharArray,
                  mm: CharArray, ma: CharArray): String {

    // char s1a[STR_MAX], s2a[STR_MAX]; s1a[0]=s2a[0]=' ';
    val s1a = " " + DafCRuntime.cstring(s1)
    val s2a = " " + DafCRuntime.cstring(s2)

    // sscanf(sa, "%d", &sax) - the five tuning ints (row 28 fold)
    var sax = atoi(DafCRuntime.cstring(sa))
    var smx = atoi(DafCRuntime.cstring(sm))
    var gapx = atoi(DafCRuntime.cstring(gap))
    var mmx = atoi(DafCRuntime.cstring(mm))
    var max = atoi(DafCRuntime.cstring(ma))

    sax = swD(s1a, s2a, sax, smx, gapx, mmx, max)

    return sax.toString() // sprintf(tmp, "%d", sax); return tmp (row 56 fold)
}
