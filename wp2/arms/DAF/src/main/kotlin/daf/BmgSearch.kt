package daf

// Unit 148 (DAF B5 T3, complex): interp-bmgsubs.c::bmg_search (units.csv
// row 130: loc 60, cr 0.189, ptr 10, ctl 17, score 47.0, rank 233,
// complex): the Boyer/Moore/Gosper-assisted egrep buffer walk: the
// NL-forced tail, the BUFSIZE chunk loop with the last-full-line
// trim, the delta0 fast-forward consume, the LARGE rewind, the tail-
// anchored candidate confirm scan over cmap/pattern, and the
// gotamatch report of the line-start submatch.
// Consults: BASE-log row 23 hit-reuse (the buffer/bd pass-through
// params keep the CharArray carrier roles; buflen explicit as in
// the b-tree key carriers), row 59 hit-adapt (the int (*action)()
// function-pointer parameter folds onto the Kotlin function type -
// the gotamatch seat decides the call shape; nullable returns carry
// the C NULL), rows 6/22 hit-adapt (the pattern tables are the
// file-scope struct bmg_data bmdata singleton: DafBmgState mirrors
// the vendor fields delta0/cmap/str/linetemp/pattern/patlen/nsuccess
// one-for-one; the table SETUP (bmg_setup) is a same-TU non-corpus
// function - named-owner stub bmgSetupD below, sibling of the
// RELEASED gotamatchD row-17 seat below), row 8 hit-adapt (register char *k/*s/*strend
// pointer arithmetic folds onto Int indices into the buffer
// CharArray; all derefs ride the at() NUL-guard seat of row 81:
// int-array reads past the end yield the NUL char - the vendor's
// unbounded derefs (delta0 probe at the old k before the widen
// check; pattern[-1] on full confirm) are THE SPEC and the render
// keeps their loop shapes with the at() guard standing in for the
// C read-past-end bytes; divergence ledger), row 111 hit-reuse (the
// Char(0..255) unsigned-char indexing family of the b-tree block
// walk: delta0/cmap index by the raw buffer char code), row 56
// hit-adapt (the forced-NL tail save/restore writes the buffer in
// place exactly as vendor - the caller owns the mutation).
// Quirk ledger (kept verbatim): the byte_offset local is declared
// and never used by the vendor body (kept as a comment-only fold -
// kotlinc/detekt unused-local discipline); the chunk-punt continue
// when no full line fits (a line longer than BUFSIZE); the
// delta-less shortcut: a confirm mismatch bumps k by one (NOT the
// delta table) while a full confirm jumps to the line start via the
// do-while backwalk; the submatch's gotamatch return advances k and
// the k>=strend exit; the vendor restores the forced NL only on the
// normal exit (the early -1 return of the NULL gotamatch relay does
// NOT restore: the caller's tail keeps the forced NL - kept
// verbatim, odd as it reads).
// Dafny: EXEMPT (pointer-mesh buffer walker over unproven table
// stubs; the B4 exemption family of the state-machine renders).

const val BUFSIZE_D = 50000 // interp-bmgsubs.c #ifndef BUFSIZE
const val PATSIZE_D = 9000  // #ifndef PATSIZE
const val LARGE_D = BUFSIZE_D + PATSIZE_D // #define LARGE

// struct bmg_data bmdata (file-scope singleton, rows 6/22): the
// pattern tables of the search; setup owner is the same-TU
// bmg_setup (not a corpus unit) - named-owner stub below.
object DafBmgState {
    val delta0 = IntArray(256)      // int bmg_delta0[256] (ascii only)
    val cmap = CharArray(256)       // char bmg_cmap[256] ((un)folded)
    val bmstr = CharArray(BUFSIZE_D + 2)   // char bmg_str[BUFSIZE+2]
    val linetemp = CharArray(BUFSIZE_D)   // char bmg_linetemp[BUFSIZE]
    val pattern = CharArray(PATSIZE_D)     // char bmg_pattern[PATSIZE]
    var patlen = 0                  // int bmg_patlen
    var nsuccess = 0                // int bmg_nsuccess
    // DAF fold carrier (row 59 companion): the vendor gotamatch
    // reads the matched line through its char *s (a pointer into
    // the CALLER's buffer - a param of bmg_search, file-scope str
    // of the bmg_fsearch kin); the roster signature keeps the
    // offset pair, so the same-TU relay reads the buffer through
    // this seat: bmgSearchD stores its buffer at entry.
    var lineBuf: CharArray? = null
    var bmgFound = 0                // int bmg_found (same-TU global kin)
}

// void bmg_setup(char *, int) - same-TU table builder, not a corpus
// unit; the delta0/cmap/pattern fields bind when its caller's cell
// renders (named-owner stub, rows 37/105 discipline).
fun bmgSetupD(pat: String, foldCase: Int): Unit =
    throw NotImplementedError(
        "bmg_setup: out-of-scope owner (interp-bmgsubs.c bmg_setup; not a corpus unit)")

// char *gotamatch(char *at, int offset, int (*action)()) - R1
// stub-completion (2026-11-28, tranche 7, roster row 17):
// interp-bmgsubs.c::gotamatch (vendor :347): the line-report relay
// of the search: counts the hit, copies the matched line INCLUDING
// its terminating NL into the static result buffer, hands it to
// the action callback with the match offset, and returns the
// cursor past the newline (the C `s` of the exit) on a truthy
// action verdict, NULL otherwise.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log row 59
// hit-reuse (the int (*action)() function pointer folds onto the
// Kotlin (IntArray) -> Int type of the roster seat; the char*
// result rides the IntArray code-point carrier of the row-111
// unsigned-char family; the returned char *s / NULL pair folds
// onto Int? - the bmgSearchD call site already reads it), rows
// 6/22 hit-adapt (the char *s line source reads through the
// DafBmgState.lineBuf carrier the search caller stores - the
// vendor pointer has no parameter seat in the roster signature),
// row 56 hit-adapt (static char result[BUFSIZE] folds onto the
// StringBuilder staging with no fixed bound - the two-KB-free
// staging never overflowed vendor-side; the prnt tmp[16]
// precedent).
// Vendor quirks kept: (1) the do-while copies the line INCLUDING
// the NL byte and the action receives it (a trailing newline in
// the callback payload - verbatim); (2) the action==NULL arm
// (printf("%s", result); return s;) serves C-only callers - the
// roster action type is non-null, so the arm renders comment-only
// (the documented-divergence discipline); (3) nsuccess counts
// EVERY relay call, not just action-confirmed hits - verbatim.
// Dafny: EXEMPT (buffer relay over the caller carrier; journal
// row).

fun gotamatchD(kOff: Int, offset: Int, action: (IntArray) -> Int): Int? {

    val buf = DafBmgState.lineBuf!! // char *s (the carrier fold)

    DafBmgState.nsuccess++ // nsuccess++

    // static char result[BUFSIZE]; register char *r = result;
    val r = StringBuilder()

    // do { *r++ = *s; } while (*s++ != NL);  *r = 0;
    var s = kOff
    while (true) {
        r.append(buf[s]) // *r++ = *s;
        val wasNL = buf[s] == LINEFEED_D
        s++ // *s++
        if (wasNL) break
    }

    // *r = 0; (the StringBuilder carries the bound)
    val result = r.toString()

    // if (action == NULL) { printf("%s", result); return(s); }
    // - the C-only arm folds comment-only (the roster action type
    // is non-null; no DAF caller passes null)

    // else if (action(result, pos)) return(s); else return(NULL);
    val rc = action(result.map { it.code }.toIntArray())

    return if (rc != 0) s else null
}

fun bmgSearchD(buffer: CharArray, buflen: Int, action: (IntArray) -> Int): Int {

    var k: Int
    var strend: Int
    var s: Int
    var j: Int
    var t: Int
    // int byte_offset = 0; - declared and never used by the vendor
    // body; comment-only fold (unused-local ledger, above)
    val lastByte: Char = buffer[buflen - 1] // char last_byte

    DafBmgState.nsuccess = 0 // nsuccess = 0
    DafBmgState.lineBuf = buffer // the gotamatch char* s carrier fold

    // make sure that buffer ends with NL
    if (lastByte != LINEFEED_D)
        buffer[buflen - 1] = LINEFEED_D

    var strbegin = 0 // char *strbegin = buffer
    while (strbegin < buflen) { // strbegin < &buffer[buflen]

        strend = strbegin + BUFSIZE_D // strend = strbegin + BUFSIZE
        if (strend > buflen) strend = buflen // stay inside buffer

        // find end of last full line in this chunk of the buffer
        s = strbegin
        while (at(buffer, strend - 1) != LINEFEED_D && strend > s)
            strend--
        if (strend <= strbegin) { // line longer than BUFSIZE, punt
            strbegin += BUFSIZE_D
            continue
        }

        k = strbegin + DafBmgState.patlen - 1 // k = strbegin + patlen - 1

        while (true) { // for (;;)
            // while ((k += delta0[*(unsigned char *) k]) < strend);
            while (true) {
                k += DafBmgState.delta0[at(buffer, k).code]
                if (k >= strend) break
            }
            if (k < strbegin + LARGE_D) break // if (k < strbegin+LARGE)
            k -= LARGE_D // k -= LARGE

            // j = patlen - 1; s = k - 1;
            // while (cmap[*s--] == pattern[--j]);
            j = DafBmgState.patlen - 1
            s = k - 1
            while (true) {
                val eq = DafBmgState.cmap[at(buffer, s).code] ==
                    at(DafBmgState.pattern, j)
                s--
                j--
                if (!eq) break
            }
            // delta-less shortcut for literati, but short shrift for
            // genetic engineers. (vendor comment kept verbatim)
            if (j >= 0)
                k++
            else { // submatch
                t = k
                s = k - DafBmgState.patlen + 1
                // do ; while (*s != NL && --s >= strbegin);
                while (true) {
                    if (at(buffer, s) == LINEFEED_D) break
                    s--
                    if (s < strbegin) break
                }
                k = s + 1 // at line start

                // if ((k = gotamatch(k, t - buffer, action)) == NULL)
                //     return -1;
                val g = gotamatchD(k, t /* - buffer: 0-based = t */,
                    action)
                if (g == null) return -1
                k = g
                if (k >= strend) break
            }
        }
        strbegin += BUFSIZE_D
    }

    if (buffer[buflen - 1] != lastByte)
        buffer[buflen - 1] = lastByte // restore the tail
    return DafBmgState.nsuccess // return (nsuccess)
}
