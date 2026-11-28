package daf

// R3 real render (2026-11-28, R3 tranche 3, roster row 71):
// interp-bmgsubs.c::bmg_fsearch (68 LOC, crosswalk unit 86,
// complex stratum B3, daf_seq 301; vendor interp-bmgsubs.c:218,
// physically verified this session - vendor tarball sha256
// 621deb...ffdbe): the Boyer/Moore/Gosper FILE search: reads
// BUFSIZE chunks from the fd, keeps the partial last line in
// linetemp, and per chunk runs the delta-table scan
// k += delta0[str[k]] to the chunk end, confirms candidates with
// the cmap/pattern equality loop, and hands confirmed lines to
// gotamatch (the RELEASED row-17 gotamatchD seat of BmgSearch.kt;
// the NULL sentinel folds onto the Int? null return - the -1
// early exit kept). The chunk scan is the unit-148 bmgSearchD
// congener (BmgSearch.kt): same delta0 fast-forward consume,
// same LARGE rewind, same tail-anchored confirm, same
// delta-less shortcut comment (kept verbatim below); the
// differences are the FILE domain: the strbegin walk becomes
// the fd chunk loop with the linetemp partial-line save and the
// file_offset accumulator.
//
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log row 148
// hit-reuse (the bmgSearchD chunk-scan lattice of the same TU -
// this render re-uses DafBmgState and the at() guard seat, NOT
// re-declared); rows 6/22 hit-adapt (the struct bmg_data
// carriers render in DafBmgState - delta0/cmap/bmstr/linetemp/
// pattern/patlen/nsuccess, the file-scope str of the vendor is
// the bmstr member); row 59 hit-adapt (the int (*action)()
// function pointer folds onto the (IntArray) -> Int type of the
// released gotamatchD seat - the roster action type is
// non-null, the vendor NULL-action arm folds comment-only);
// row 37 hit-reuse (the getstr2 SYSIN reader precedent: fd 0
// routes to the stdin Reader carrier with each read returning
// char-count-not-byte-count, the H-012 byte-domain stand-in);
// row 81 hit-reuse (the at() NUL-guard seat of DafCRuntimeT2 -
// the vendor's unbounded derefs are THE SPEC and the render
// keeps their loop shapes with the at() guard standing in for
// the C read-past-end bytes).
//
// THE POSIX read(fd, ...) IS THE ENTRY'S HARD DIVERGENCE (the
// DOC-arm congener discloses the same): raw file descriptors
// do not exist in the JVM; fd == 0 rides the stdin Reader
// carrier above (H-012), and fd != 0 rides the RAISED
// posixReadD named stub (H-014 platform seat, the
// CompilerGetstr1 readPipeD precedent: no corpus unit owns
// POSIX read(2); the fd pairs are not observable in the
// reference domain).
//
// Vendor quirks kept and noted:
// - the "insurance for broken last line" write runs only when
//   count != BUFSIZE && fd != 0 - fd==0 lines are trusted to
//   end in NL exactly as the vendor has it (kept verbatim).
// - the j backscan for-looorders `str[j] != NL` BEFORE the
//   `j >= 0` test (str[-1] read, vendor UB): guarded here with
//   the bounds test first (the H-007 bounds-walk divergence
//   note, the DOC-arm congener's same guard).
// - the cmap/pattern confirm `while (cmap[*s--] ==
//   pattern[--j]);` can run j BELOW zero (pattern[-1] read,
//   vendor UB): guarded here - a full run of real equal
//   comparisons takes the vendor submatch path (H-007; the
//   bmgSearchD render's same guard).
// - nleftover is UNINITIALIZED in the vendor on entry to the
//   final strncpy if the read loop never runs; 0-initialized
//   here (the carrier-domain quantization, DOC congener's
//   note).
// - nsuccess counts EVERY gotamatchD relay call, not just
//   action-confirmed hits - verbatim (the row-17 seat's own
//   quirk ledger).
// Dafny: EXEMPT (pointer-mesh file walker over the raised
// read stub; the B4 exemption family; journal row).

private val BMG_SYSIN_71: java.io.Reader =
    java.io.BufferedReader(java.io.InputStreamReader(System.`in`))

// ssize_t read(int, void *, size_t) - H-014 platform seat (fd
// != 0): POSIX read(2) has no JVM-domain owner; named stub per
// the readPipeD discipline.
fun posixReadD(fd: Int, buf: CharArray, off: Int, len: Int): Int =
    throw NotImplementedError(
        "read(fd, buf, len): out-of-scope owner (POSIX read(2); platform seat; no corpus unit)")

fun bmgFsearchD(fd: Int, action: (IntArray) -> Int): Int {

    val str = DafBmgState.bmstr // char bmg_str[BUFSIZE+2]
    val linetemp = DafBmgState.linetemp
    val delta0 = DafBmgState.delta0
    val cmap = DafBmgState.cmap
    val pattern = DafBmgState.pattern
    val patlen = DafBmgState.patlen // read once; setup owner writes it

    var nleftover = 0
    var fileOffset = 0
    DafBmgState.nsuccess = 0 // nsuccess = 0
    DafBmgState.lineBuf = str // the gotamatchD char* s carrier fold

    while (true) { // while ((count = read(fd, str+nleftover, ...)) > 0)

        var count: Int
        if (fd == 0) { // the stdin Reader carrier (H-012)
            var c = 0
            var r: Int
            while (c < BUFSIZE_D - nleftover) {
                r = BMG_SYSIN_71.read()
                if (r < 0) break
                str[nleftover + c] = r.toChar()
                c++
            }
            count = c
        } else { // the H-014 platform seat
            count = posixReadD(fd, str, nleftover, BUFSIZE_D - nleftover)
        }
        if (count <= 0) break

        count += nleftover

        // if (count != BUFSIZE && fd != 0) str[count++] = NL;
        // insurance for broken last line (fd==0 arm kept verbatim)
        if (count != BUFSIZE_D && fd != 0) {
            str[count] = LINEFEED_D
            count++
        }
        str[count] = NUL_D

        // for (j = count - 1; str[j] != NL && j >= 0;) j--;
        // (vendor derefs BEFORE the bounds test; guarded here, H-007)
        var j = count - 1
        while (j >= 0 && str[j] != LINEFEED_D) j--
        var strend: Int
        if (j < 0) { /* break up long line */
            str[count] = LINEFEED_D
            count++
            str[count] = NUL_D
            strend = count
            linetemp[0] = NUL_D
            nleftover = 0
        } else { /* save partial line */
            strend = j
            nleftover = count - j - 1
            // strncpy(linetemp, str + j + 1, nleftover)
            var c = 0
            while (c < nleftover && c < linetemp.size) {
                linetemp[c] = str[j + 1 + c]
                c++
            }
        }

        var k = patlen - 1 // k = str + patlen - 1

        scan@ while (true) { // for (;;)

            // for a large class of patterns, upwards of 80% of
            // match time is spent on the next line.
            // we beat existing microcode (vax 'matchc') this way.
            // (vendor comment kept verbatim)

            // while ((k += delta0[*(unsigned char *) k]) < strend);
            while (true) {
                k += delta0[at(str, k).code]
                if (k >= strend) break
            }
            // if (k < (str + LARGE)) break;
            if (k < LARGE_D) break
            k -= LARGE_D

            // while (cmap[*s--] == pattern[--j]);
            // (vendor runs j below zero - pattern[-1] read, UB;
            // guarded here: a full run takes the submatch path,
            // the H-007 bounds-walk divergence note)
            var jj = patlen - 1
            var s = k - 1
            var allMatch = true
            while (jj > 0) {
                val eq = cmap[at(str, s).code] == pattern[jj - 1]
                jj--
                s--
                if (!eq) {
                    allMatch = false
                    break
                }
            }

            // delta-less shortcut for literati, but
            // short shrift for genetic engineers.
            // (vendor comment kept verbatim)
            if (!allMatch) {
                k++
            } else { /* submatch */
                val t = k
                var sidx = k - patlen + 1
                // do ; while (*s != NL && --s >= str);
                while (true) {
                    if (at(str, sidx) == LINEFEED_D) break
                    if (sidx - 1 < 0) {
                        sidx = -1
                        break
                    }
                    sidx--
                }
                k = sidx + 1 /* at line start */

                // if ((k = gotamatch(k, file_offset + (t - str),
                //     action)) == NULL) return -1;
                val gi = gotamatchD(k, fileOffset + t, action)
                if (gi == null) return -1
                k = gi
                if (k >= strend) break@scan
            }
        }

        // file_offset += (1 + (strend - str));
        fileOffset += 1 + strend

        // strncpy(str, linetemp, nleftover);
        var c = 0
        while (c < nleftover && c < str.size) {
            str[c] = linetemp[c]
            c++
        }
    }

    return DafBmgState.nsuccess
}
