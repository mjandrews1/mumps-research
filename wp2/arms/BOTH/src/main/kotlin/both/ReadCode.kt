package both

// Unit 180 (BOTH B6 T3, complex): compiler-read.c::read_code
// (96 LOC). Batch_plan ordinal 180: complex, LOC 96, rank 280.
// The C-side Read command code generator of the MUMPS Compiler:
// the emitted input-file NULL guard, the carriage-control and
// tab-argument folds, the direct-mode (*), the timeout (:)
// family, and the set_code dispatch pair.
//
// Vendor behavior: the two lead fprintf seat the generated
// in_file[io]==NULL ErrorMessage guard exactly. The loop resets
// dirflg each pass (unsigned char extern, compiler-globals-ext
// :170); '!'/#' seat the inout carriage-control family ('!' ->
// i=2, '#' -> i=1 - the same inverted-looking numbering as
// write_code); '?' runs parse_ then inout with the &pd1[sdlim]
// pair (i=3 tab); '"' runs parse_ then inout (i=4); '*' steps
// xpx and sets dirflg=1 (the direct family). Then the FIRST
// set_code family: retz = READ ('r', compiler-macros.h:100),
// set_code(SET) (0, :83 - the set dispatcher entry-point macro
// group) and the seven-way return ladder (0 -> set_return
// label, PARSE_ERROR 1, ARG_LIST_ERROR 2,
// NO_GLOBAL_PERMITTED 3, MEM_ERROR 4, TOO_MANY_LHS 5, ABRTX 6,
// else 99 - the vendor catch-all quirk kept). set_return: the
// timeout family at xd[xpx+1]==':' (parse_, the TIMEOUT print
// with the &pd1[sdlim] product, the fflush(stdout) emit, the
// TimeOut_getstr1 io/gtmp/dirflg emit with the %d literal
// fold, the dollar-Test fold line, strcpy &pd1[sdlim] "gtmp",
// xpx--, then the store jump); else the direct (DirectRead +
// sprintf atmp gtmp[0], strcpy atmp) or plain (getstr1 into
// gtmp + dollar-Test fold, strcpy gtmp) emission. store: retz
// = READ again; set_code(SET_STORE) (1, :84) and the same seven
// -way ladder minus the 99 (falls straight into cont_read;
// vendTok: nonzero falls past to cont_read - the missing
// return is the vendor fall-through, byte-kept). cont_read:
// xpx++, dirflg = 0, the comma skip, and the NUL/space/tab
// close with the POST_flg fold + return 0.
//
// Quirks kept (ledgered):
//   - the return 99 catch-all after the FIRST set_code ladder
//     (unreachable beyond the six named codes; kept exact).
//   - the second ladder has no 99 and no final return: the
//     nonzero fall-through carries into cont_read (kept as the
//     straight-line fall).
//   - the inout "" pairs: the '!'/#' and '"' arms pass "" as the
//     col argument (array-offset fold: the empty-string seat).
//   - xpx-- before the store jump (the timeout family re-reads
//     the ':' walk position).
//
// BOTH consults (find_rule before render, events logged):
//   h001 io_stream_param - reused: fprintf(Out,..) through the
//     CompilerOutState.out Writer singleton; the emitted reader
//     shapes reference stdin/fflush as generated-source text.
//   h009 format_string - reused: every emitted line exact (the
//     %s/%d argument seats: the timeout seconds product and the
//     dirflg literal at their fprintf positions; the %d is the
//     emitted sprintf((char*)atmp,..) line's doubled %%d).
//   h011 goto - hit: set_return/store/cont_read fold into the
//     loop structure (the timeout family jumps the direct/plain
//     emission into the store tail; the ladder falls through).
//   h013 dead_store - reused: the commented linepad stdin line
//     stays a ledger note.
//   h014 out_of_scope_call - reused: inout stub (roster 36 b2),
//     parse_ (owner compiler-parse.c::parse_, roster 277 - RELEASED at the unit-277 render, CompilerParseMain.kt; the old pin said roster 248
//     b9 - the no-arg overload), set_code stub (owner
//     compiler-set.c::set_code, roster 97 b4).
//   h015 wrap - hit: this file.
//   h017 naming - hit: read_code vendor name kept; SET/READ/
//     SET_STORE/retZ families seat through the macro-value
//     consts below (the READ 'r' / SET 0 :83 / SET_STORE 1 :84
//     pins; the :91 SET 's' opcode of the entry-point group is
//     a different macro family - the KDoc notes the two SETs).
//   h019 class_member_carrier - reused: the CompilerGlobalsExt
//     singleton seats (dirflg the unsigned-char :170 seat,
//     retz :169, t2G, xpxG, sdlim, POST_flg, ierr, i).
//   h020 pointer_handle - reused: the &pd1[sdlim] strcpy/
//     inout/inout("") pairs seat through the array+offset
//     folds; strcpy into the slice writes through the writeAt
//     offset seat.

internal const val ARG_LIST_ERROR = 2 // compiler-macros.h:70
internal const val NO_GLOBAL_PERMITTED = 3 // compiler-macros.h:71
internal const val MEM_ERROR = 4 // compiler-macros.h:72
internal const val TOO_MANY_LHS = 5 // compiler-macros.h:73

internal const val CSET = 0 // compiler-macros.h:83 (set code path)
internal const val CSET_STORE = 1 // compiler-macros.h:84
internal const val CREAD = 'r'.code // compiler-macros.h:100

internal fun read_code(): Int {
    val g = CompilerGlobalsExt

    // fprintf(Out, the in_file NULL guard pair)
    outpRC("\tif (svPtr->in_file[svPtr->io] == NULL) \n")
    outpRC("\t\tErrorMessage(\"Read from input file\", " +
        "svPtr->LineNumber); \n")

    while (true) {
        var gotoContRead = false

        g.dirflg = 0.toChar()

        val c = g.xdG[g.xpxG.toInt()]

        if (c == '!' || c == '#') { // carriage control
            val i: Int
            if (c != '#') {
                i = 2
            } else {
                i = 1
            }
            inout(g.pd1, g.sdlim.toInt(), i, empty, 0)
            gotoContRead = true
        } else if (c == '?') { // tab format
            g.t2G = 1
            g.xpxG++
            g.ierr = parse_().toShort()
            if (g.ierr.toInt() != 0) return PARSE_ERROR
            val i = 3
            inout(g.pd1, g.sdlim.toInt(), i, g.pd1, g.sdlim.toInt())
            gotoContRead = true
        } else if (c == '"') { // text to be printed first
            g.t2G = 1
            g.ierr = parse_().toShort()
            if (g.ierr.toInt() != 0) return PARSE_ERROR
            val i = 4
            inout(g.pd1, g.sdlim.toInt(), i, empty, 0)
            gotoContRead = true
        }

        if (!gotoContRead) {
            if (c == '*') { // direct mode
                g.xpxG++
                g.dirflg = 1.toChar()
            }

            g.retz = CREAD.toShort() // retz = READ

            var returnCode = set_code(CSET) // process item
            var gotoStore = false
            when (returnCode) {
                0 -> { /* fall to set_return */ }
                PARSE_ERROR -> return PARSE_ERROR
                ARG_LIST_ERROR -> return ARG_LIST_ERROR
                NO_GLOBAL_PERMITTED -> return NO_GLOBAL_PERMITTED
                MEM_ERROR -> return MEM_ERROR
                TOO_MANY_LHS -> return TOO_MANY_LHS
                ABRTX -> return ABRTX
                else -> return 99
            }

            // set_return:
            if (g.xdG[(g.xpxG + 1).toInt()] == ':') { // timeout
                g.t2G = 1
                g.xpxG += 2
                g.ierr = parse_().toShort()
                if (g.ierr.toInt() != 0) return PARSE_ERROR
                outpRC(" // TIMEOUT REQUESTED FOR " +
                    pd1strAt(g.pd1, g.sdlim.toInt()) + " SECONDS\n")
                // linepad stdin line - commented out in the
                // vendor; ledger note only.
                outpRC("\tif (svPtr->io==5) fflush(stdout);\n")
                outpRC(
                    "\tsvPtr->tpx = TimeOut_getstr1(svPtr->io, " +
                        "gtmp, (char *) " +
                        pd1strAt(g.pd1, g.sdlim.toInt()) + ", " +
                        g.dirflg.code +
                        "); // Read string into gtmp\n",
                )
                outpRC(
                    "\tif (svPtr->tpx >= 0) svPtr->tpx = 1; " +
                        "else svPtr->tpx=0; // Set the-dollar-Test\n",
                )
                writeAtRC(g.pd1, g.sdlim.toInt(), "gtmp")
                g.xpxG--
                gotoStore = true
            }

            if (!gotoStore) {
                if (g.dirflg.code == 1) {
                    outpRC("\tsvPtr->tpx=DirectRead(svPtr->io," +
                        "gtmp); // Read Direct\n")
                    outpRC("\tsprintf((char *)atmp,\"%%d\"," +
                        "(char *) gtmp[0]);\n")
                    writeAtRC(g.pd1, g.sdlim.toInt(), "atmp")
                } else {
                    outpRC(
                        "\tsvPtr->tpx = getstr1(" +
                            "svPtr->in_file[svPtr->io], &gtmp);" +
                            " // Read string into gtmp\n",
                    )
                    outpRC(
                        "\tif (svPtr->tpx >= 0) svPtr->tpx = 1; " +
                            "else svPtr->tpx = 0; // Set the-dollar-Test\n",
                    )
                    writeAtRC(g.pd1, g.sdlim.toInt(), "gtmp")
                }
            }

            // store:
            g.retz = CREAD.toShort() // retz = READ

            returnCode = set_code(CSET_STORE)
            when (returnCode) {
                0 -> { /* fall to cont_read */ }
                PARSE_ERROR -> return PARSE_ERROR
                ARG_LIST_ERROR -> return ARG_LIST_ERROR
                NO_GLOBAL_PERMITTED -> return NO_GLOBAL_PERMITTED
                MEM_ERROR -> return MEM_ERROR
                TOO_MANY_LHS -> return TOO_MANY_LHS
                ABRTX -> return ABRTX
                // no 99; the nonzero fall-through carries into
                // cont_read (vendor fall; kept).
                else -> { /* fall to cont_read */ }
            }
        }

        // cont_read:
        g.xpxG++
        g.dirflg = 0.toChar()
        if (g.xdG[g.xpxG.toInt()] == ',') g.xpxG++

        val c2 = g.xdG[g.xpxG.toInt()]
        if (c2 == '\u0000' || c2 == ' ' || c2 == '\t') {
            if (g.POST_flg.toInt() != 0) {
                outpRC("\t} /* post conditional cont_read */\n")
                g.POST_flg = 0
            }
            return 0 // goto next_cmnd;
        }
    }
}

// The empty-string inout col seat (the "" argument arms).
private val empty = CharArray(1)

// The fprintf(Out, ...) fold of this unit (the Writer singleton
// + the char-count return).
private fun outpRC(s: String): Int {
    try {
        CompilerOutState.out.write(s)
    } catch (e: java.io.IOException) {
        throw RuntimeException(e)
    }
    return s.length
}

// strcpy(&pd1[sdlim], c) - the offset write seat.
private fun writeAtRC(pd1: CharArray, off: Int, s: String) {
    var p = off
    for (j in s.indices) {
        pd1[p++] = s[j]
    }
    pd1[p] = '\u0000'
}

// The &pd1[sdlim] string seat.
private fun cstringAtRC(p: CharArray, off: Int): String = pd1strAt(p, off)

private fun pd1strAt(p: CharArray, off: Int): String {
    val sb = StringBuilder()
    var q = off
    while (p[q] != '\u0000') {
        sb.append(p[q])
        q++
    }
    return sb.toString()
}

// int set_code(int) - compiler-set.c (the set dispatcher;
// prototype at compiler-macros.h:30). Owner:
// compiler-set.c::set_code, roster unit 97 (batch 4).
//
// R4 stub-completion (2026-11-28, R4 tranche 2, roster row 97):
// compiler-set.c::set_code (256 LOC; the DOC twin SetCode.kt):
// the SET command compiler entry of the arm (also the
// set-side of READ/KILL/NEW/LOCK/no-argument forms via
// retz). Two entry points (CSET 0 / CSET_STORE 1; the
// entry_pt store arm jumps straight to the LHS store loop):
// SET free of the previous LHS roster, the paren-roster flag,
// the atTest indirect arms (r/s INTERPRET emissions via the
// rcInterpretZb macro fold), the nxt_lhs loop (the parse_()
// compiler-twin REAL seat of CompilerParseMain, the v1d[1]-tail
// vd copy, the REAL LocalArray render of R4T2, the R5-pinned
// GlobalArray named stub, the NEW/NEW1 guard, the 25-deep
// String-seat lhs roster - the malloc domain folds to the
// String seat, the vendor malloc-null MEM_ERROR arm is
// unreachable on the JVM and LEDGERED here, not rendered),
// the READ early-out, the MergeFlg hold-emission arms, the
// LHS store loop (global arms, the piece/extract indirection
// forest, the cvar store arms), and the rhs1 comma chain back
// to set.
// Emitted C text byte-identical to the vendor (the s2097/s2116/
// s2313 post-conditional fossils, the s264/s270/s274 store
// comments); the vendor MISSING-ARG quirk of the LOCK emit
// (a percent-s format with NO argument - the percent-s lands
// in the emitted text verbatim) is kept byte-identical and
// ledgered.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 81/56
// hit-adapt (the DOC twin's CompilerState carrier set rides the
// CompilerGlobalsExt seats with the arm renames - xd/v1d/vd/
// t2/t0px/xpx to xdG/v1dG/vdG/t2G/t0pxG/xpxG, the Long xpxG
// domain per the h010 promotion; the Set_flg/GBL_flg holder
// idiom rides ShortArray(1) cells, h006); row 54 hit-reuse (the
// emission text via the outpRC fold of this file, byte-verbatim
// per h001); row 37 hit-reuse (atTest rides the RAISED stub of
// WriteCode (roster 109, R4T4 pending) - the indirect arms
// raise until that seat lands, the WriteCode:100 unconditional
// bind precedent, disclosed; Extract2 rides the RAISED extract2C
// stub - the row-18 audit-flag family, the piece/extract forest
// arms raise, disclosed; cvar/Extract1/parse_()/atCopy/memcheck
// ride the REAL seats of CompilerParseMisc/CompilerParseMain/
// AtCopy/ExtractCompiler; GlobalArray rides the R5-pinned named
// stub of CompilerLocalArrayMiscB5 - roster 43 no-render row).
// Vendor quirks kept: the piece/extract forest's less-128
// marker scans render with the exact index arithmetic including
// the scan4 pre-increment tail read, bound-guarded for the C
// beyond-buffer UB fold (the Kotlin carrier reads zeros past the
// end; the <128 idiom scans through NUL in BOTH domains - kept,
// the bound guard the only divergence, ledgered); the vendor
// dirt of tmp[1024] reuse is scoped per vendor; tolower renders
// as the two-case compare (ASCII domain, h012); the rstr buffer
// of the vendor is a write-only dead store (h013, not
// rendered); the unused i/j dead locals of the wrapper arms are
// not rendered (h013).
// Dafny: EXEMPT (C-text emission dispatcher; journal row).

private const val SET_RC = 's'.code // compiler-macros.h:91
private const val NEW_RC = 'n'.code // compiler-macros.h:96
private const val NEW1_RC = 'N'.code // compiler-macros.h:97
private const val KILL_RC = 'k'.code // compiler-macros.h:108
private const val LOCK_RC = 'l'.code // compiler-macros.h:112
private const val DOLLAR_RC = '\u0024'
// the vendor 128 marker byte (the less-128 scan idiom)
private const val MARK_128_RC = '\u0080'

// INTERPRET macro fold - compiler-macros.h:37-42 (the
// five-fprintf emission over tmp; the interpretCm precedent of
// CompilerMain, re-seated file-private here per the C per-TU
// macro)
private fun rcInterpretZb(tmp: String) {
    outpRC("\t_jj = Interpret( (CCHR) \n")
    outpRC("\t\t\"" + tmp + "\", svPtr); \n")
    outpRC("\tsvPtr->ERROR = _jj; \n")
    outpRC("\tif (!svPtr->NOERR && _jj < 0) \n")
    outpRC("\t\tErrorMessage(\"Indirection error\", svPtr->LineNumber); \n")
}

// strcpy(buf, Extract2(buf)) - the piece-family Extract2 fold
// back into the same buffer (the pat/strt/end triple)
private fun copyExtract2RC(buf: CharArray) {
    val src = extract2C(buf, 0)
    for (k in src.indices) buf[k] = src[k]
    buf[src.length] = '\u0000'
}

// Extract2 over a String seat (the String lhs roster domain of
// the malloc fold)
private fun extract2strRC(s: String): String {
    val buf = CharArray(STR_MAX)
    writeC(buf, s)
    return extract2C(buf, 0)
}

// Extract2 over a CharArray window (the pd1+sdlim idiom)
private fun extract2strRC(buf: CharArray, offset: Int): String =
    extract2C(buf, offset)

// the five-line _jj emission tail shared by all four
// piece/extract indirection arms (byte-identical; the 7-space
// indents are the vendor's own)
private fun emitInterpretTailRC() {
    outpRC("       _jj = Interpret( (CCHR) x, svPtr); \n")
    outpRC("       svPtr->ERROR = _jj; \n")
    outpRC("       if (!svPtr->NOERR && _jj < 0) \n")
    outpRC("               ErrorMessage(\"Indirection error\", svPtr->LineNumber); \n")

    outpRC("};\n")
}

internal fun set_code(op: Int): Int {
    val g = CompilerGlobalsExt
    var gotoSetStore = op == CSET_STORE // goto set_store;

    while (true) { // set:
        if (!gotoSetStore) {
            var i = 0
            while (i < g.lhsx) { // for (i=0; i<lhsx; i++) free (lhs[i]);
                g.lhs[i] = null
                i++
            }

            if (g.xdG[g.xpxG.toInt()] == '(') {
                g.lhsf = 1
                g.xpxG++
            }

            g.Set_flg = 0

            g.at_flg = atTest(
                g.xdG, g.pd1, g.lines, g.xpxG.toInt()
            ).toShort()

            if (g.at_flg == 99.toShort()) return 6 // goto abrtx;

            if (g.at_flg != 0.toShort() &&
                g.retz == CREAD.toShort()
            ) {
                val tmp = CharArray(1024)
                writeC(tmp, "r ")
                atCopy(g.at_flg.toInt(), tmp)

                rcInterpretZb(cStringOf(tmp))

                g.xpxG = g.at_flg.toLong()

                if (g.POST_flg != 0.toShort()) {
                    outpRC("\t} // post conditional 2097\n")
                    g.POST_flg = 0
                }

                return 0 // goto next_cmnd;
            }

            if (g.at_flg != 0.toShort()) {
                val tmp = CharArray(1024)
                writeC(tmp, "s ")
                atCopy(g.at_flg.toInt(), tmp)

                rcInterpretZb(cStringOf(tmp))

                g.xpxG = g.at_flg.toLong()
                if (g.POST_flg != 0.toShort()) {
                    outpRC("\t} /* post conditional 2116*/\n")
                    g.POST_flg = 0
                }
                return 0 // goto next_cmnd;
            }
        } else {
            gotoSetStore = false
        }

        var gotoRhs1 = false

        // nxt_lhs:
        nxtLhs@ while (true) {
            g.t0pxG = 1
            g.t2G = 1
            g.setname[0] = '\u0000'

            g.ierr = parse_().toShort()
            if (g.ierr.toInt() != 0) return PARSE_ERROR

            writeC(g.vdG, cstringAtRC(g.v1dG, 1))

            val setFlgHolder = shortArrayOf(g.Set_flg)
            LocalArray(g.vdG, setFlgHolder)
            g.Set_flg = setFlgHolder[0]

            if (g.v1dG[1] == '^') {
                if (g.retz == NEW1_RC.toShort() ||
                    g.retz == NEW_RC.toShort()
                ) return NO_GLOBAL_PERMITTED // goto nogblpermitted;
            }

            val gblFlgHolder = shortArrayOf(g.GBL_flg)
            GlobalArray(g.v1dG, gblFlgHolder, g.vdG)
            g.GBL_flg = gblFlgHolder[0]

            if (g.retz == KILL_RC.toShort()) return 0 // goto kill_return;
            if (g.retz == NEW_RC.toShort()) return 0 // goto new_return;
            if (g.retz == NEW1_RC.toShort()) return 0 // goto new1_return;
            if (g.retz == LOCK_RC.toShort()) return 0 // goto lock_return;

            if (g.lhsx > 24) return TOO_MANY_LHS // goto too_lhs;

            // lhs[lhsx]=malloc(strlen(vd)+1) - String seat; the
            // malloc-null MEM_ERROR arm is unreachable on the JVM
            // (ledger note, not rendered).
            g.lhs[g.lhsx] = cStringOf(g.vdG)
            g.lhsGF[g.lhsx] = g.GBL_flg.toInt()
            g.lhsx++

            if (g.xdG[g.xpxG.toInt() + 1] == ',' ||
                g.xdG[g.xpxG.toInt() + 1] == ')'
            ) {
                if (g.xdG[g.xpxG.toInt() + 1] != ')') {
                    g.xpxG += 2
                    continue@nxtLhs
                }
            }

            if (g.lhsf != 0) g.xpxG++

            if (g.retz == CREAD.toShort()) return 0 // goto set_return;

            g.xpxG += 2
            g.t0pxG = 0
            g.t2G = 1

            if (g.MergeFlg != 0) {
                g.t0pxG = 1
                g.setname[0] = '\u0000'
                outpRC(
                    "\tstrcpy((char *) tmp" + g.iiitmp +
                        ", (const char *) atmp); /* hold result */\n"
                )
                g.MergeTmp = g.iiitmp++
                memcheck(g.iiitmp)
            }

            g.ierr = parse_().toShort() // process RHS
            if (g.ierr.toInt() != 0) return PARSE_ERROR

            if (g.MergeFlg != 0) {
                writeC(g.vdG, cstringAtRC(g.v1dG, 1))

                val sfh = shortArrayOf(g.Set_flg)
                LocalArray(g.vdG, sfh)
                g.Set_flg = sfh[0]

                val gfh = shortArrayOf(g.GBL_flg)
                GlobalArray(g.v1dG, gfh, g.vdG)
                g.GBL_flg = gfh[0]

                if (cStringOf(g.vdG) == "atmp") {
                    // sprintf(lhs[0], "tmp%d", MergeTmp)
                    g.lhs[0] = "tmp" + g.MergeTmp
                }

                outpRC(
                    "\tf=Merge(" + (g.lhs[0] ?: "") + ", " +
                        cStringOf(g.vdG) + ", svPtr); \n"
                )

                outpRC(
                    "\tif (f != 0) ErrorMessage(\"Merge failed \", " +
                        "svPtr->LineNumber); \n"
                )

                g.xpxG++
                gotoRhs1 = true // goto rhs1;
            }
            break@nxtLhs
        }

        if (!gotoRhs1) {
            // set_store:
            var i = 0
            while (i < g.lhsx) {
                g.GBL_flg = g.lhsGF[i].toShort()

                if (g.GBL_flg != 0.toShort()) {
                    if (g.retz == CREAD.toShort()) {
                        outpRC("\n")
                        outpRC("\t{ \n")

                        outpRC("\tunsigned char seg[STR_MAX]; \n")

                        outpRC(
                            "\tstrcpy(seg, " + extract2strRC(g.pd1, g.sdlim.toInt()) + "); \n"
                        )

                        outpRC(
                            "\tf = Mglobal(STORE, " +
                                extract2strRC(g.lhs[i] ?: "") +
                                ", seg, svPtr); \n"
                        )

                        outpRC("\t} \n")
                        outpRC("\n")

                    }

                    if (g.retz == SET_RC.toShort()) {
                        outpRC("\n")
                        outpRC("\t{ \n")

                        outpRC(
                            "\tf = Mglobal(STORE, " +
                                extract2strRC(g.lhs[i] ?: "") + ", " +
                                extract2strRC(g.pd1, g.sdlim.toInt()) +
                                ", svPtr); \n"
                        )

                        outpRC("\t} \n")
                        outpRC("\n")
                    }

                    if (g.retz == LOCK_RC.toShort()) {
                        // vendor quirk: percent-s with NO argument
                        // - kept byte-identical
                        outpRC(
                            "\tf=Mglobal(LOCK, %s, \"\", lhs[i], svPtr); \n"
                        )
                    }
                } else if (g.vdG[0] == DOLLAR_RC &&
                    (g.vdG[1] == 'p' || g.vdG[1] == 'P' ||
                        g.vdG[1] == 'e' || g.vdG[1] == 'E')
                ) { // Process LHS piece-family indirection

                    val varArr = CharArray(256)
                    val pat = CharArray(256)
                    val strt = CharArray(256)
                    val end = CharArray(256)

                    var i2 = 0
                    val vd = g.vdG
                    while (i2 < vd.size && vd[i2] < MARK_128_RC) i2++
                    writeC(varArr, cstringAtRC(vd, i2 + 1))
                    var j = 0
                    while (j < varArr.size && varArr[j] < MARK_128_RC) j++
                    varArr[j] = '\u0000'

                    i2++
                    while (i2 < vd.size && vd[i2] < MARK_128_RC) i2++
                    writeC(pat, cstringAtRC(vd, i2 + 1))
                    j = 0
                    while (j < pat.size && pat[j] < MARK_128_RC) j++
                    pat[j] = '\u0000'

                    i2++
                    while (i2 < vd.size && vd[i2] < MARK_128_RC &&
                        vd[i2] != '\u0000'
                    ) i2++
                    writeC(strt, cstringAtRC(vd, i2 + 1))
                    j = 0
                    while (j < strt.size && strt[j] < MARK_128_RC) j++
                    strt[j] = '\u0000'

                    i2++
                    while (i2 < vd.size && vd[i2] < MARK_128_RC &&
                        vd[i2] != '\u0000'
                    ) i2++

                    i2++ // the vendor pre-increment (vd[++i])
                    if (vd[i2] == '\u0000' && i2 < vd.size) {
                        writeC(end, "")
                    } else if (i2 < vd.size) {
                        writeC(end, cstringAtRC(vd, i2))
                        j = 0
                        while (j < end.size && end[j] < MARK_128_RC) j++
                        end[j] = '\u0000'
                    }
                    // vendor beyond-buffer read: the Byte-domain
                    // fold is bound-guarded (banner ledger)

                    // strcpy(pat, Extract2(pat)); strcat twins;
                    // the rstr copy is the h013 dead store
                    copyExtract2RC(pat)
                    copyExtract2RC(strt)
                    copyExtract2RC(end)

                    // -------------------- PIECE LHS
                    if (g.vdG[1] == 'p' || g.vdG[1] == 'P') {
                        if (strlenC(strt) == 0) {
                            writeC(strt, "\"1\"")
                        }

                        val tmp = CharArray(1024)

                        // Extract1(var) then the quote test
                        val e1 = Extract1(cStringOf(varArr))
                        writeC(tmp, e1)

                        // cstring locals for the emission values
                        var tmpStr = cStringOf(tmp)
                        val patStr = cStringOf(pat)
                        val strtStr = extract2C(strt, 0)
                        val pd1Tail = cstringAtRC(g.pd1, g.sdlim.toInt())
                        val endStr = cStringOf(end)

                        if (tmp[0] == '"') { // variable name not rslt of eval
                            tmpStr = tmpStr.substring(1)
                            tmpStr = tmpStr.substring(0, tmpStr.length - 1) // remove final quote

                            if (endStr.isEmpty()) { // 3 arg form
                                outpRC(
                                    "\n" +
                                        "{ char x[STR_MAX]; " +
                                        "sprintf(x, \"s \u0024p(" + tmpStr +
                                        ",\\\"%s\\\",\\\"%s\\\")=\\\"%s\\\" \", " +
                                        patStr + ", " + strtStr + ", " + pd1Tail + ");\n"
                                )
                            } else { // 4 arg form
                                outpRC(
                                    "\n" +
                                        "{ char x[STR_MAX]; " +
                                        "sprintf(x, \"s \u0024p(" + tmpStr +
                                        ",\\\"%s\\\",\\\"%s\\\",\\\"%s\\\")=\\\"%s\\\" \", " +
                                        patStr + ", " + strtStr + ", " + endStr + ", " + pd1Tail + "); \n"
                                )
                            }
                        } else { // eval result
                            if (endStr.isEmpty()) { // 3 arg form
                                outpRC(
                                    "\n" +
                                        "{ char x[STR_MAX]; " +
                                        "sprintf(x, \"s \u0024p(" + tmpStr +
                                        ",\\\"%s\\\",\\\"%s\\\")=\\\"%s\\\" \", " +
                                        patStr + ", " + strtStr + ", " + pd1Tail + ");\n"
                                )
                            } else { // 4 arg form
                                outpRC(
                                    "\n" +
                                        "{ char x[STR_MAX]; " +
                                        "sprintf(x, \"s \u0024p(" + tmpStr +
                                        ",\\\"%s\\\",\\\"%s\\\",\\\"%s\\\")=\\\"%s\\\" \", " +
                                        patStr + ", " + strtStr + ", " + endStr + ", " + pd1Tail + "); \n"
                                )
                            }
                        }

                        emitInterpretTailRC()
                    } else if (g.vdG[1] == 'e' ||
                        g.vdG[1] == 'E'
                    ) { // EXTRACT LHS

                        val tmp = CharArray(1024)

                        val e1 = Extract1(cStringOf(varArr))
                        writeC(tmp, e1)

                        var tmpStr = cStringOf(tmp)
                        val patStr = cStringOf(pat)
                        val strtStr = extract2C(strt, 0)
                        val pd1Tail = cstringAtRC(g.pd1, g.sdlim.toInt())

                        if (tmp[0] == '"') { // variable name not rslt of eval
                            tmpStr = tmpStr.substring(1)
                            tmpStr = tmpStr.substring(0, tmpStr.length - 1)

                            if (strtStr.isNotEmpty()) { // 3 arg form
                                outpRC(
                                    "\n" +
                                        "{ char x[STR_MAX]; " +
                                        "sprintf(x, \"s \u0024e(" + tmpStr +
                                        ",\\\"%s\\\",\\\"%s\\\")=\\\"%s\\\" \", " +
                                        patStr + ", " + strtStr + ", " + pd1Tail + "); \n"
                                )
                            } else { // 2 arg form
                                outpRC(
                                    "\n" +
                                        "{ char x[STR_MAX]; sprintf(x, \"s \u0024e(" +
                                        tmpStr + ",\\\"%s\\\")=\\\"%s\\\" \", " +
                                        patStr + ", " + pd1Tail + "); \n"
                                )
                            }
                        } else { // rslt of exp eval
                            if (strtStr.isNotEmpty()) { // 3 arg form
                                // the eval form keeps the literal
                                // percent-s target and passes TMP as
                                // the generated call first argument
                                outpRC(
                                    "\n" +
                                        "{ char x[STR_MAX]; " +
                                        "sprintf(x, \"s \u0024e(%s,\\\"%s\\\",\\\"%s\\\")=\\\"%s\\\" \", " +
                                        tmpStr + ", " + patStr + ", " + strtStr + ", " +
                                        pd1Tail + "); \n"
                                )
                            } else { // 2 arg form
                                outpRC(
                                    "\n" +
                                        "{ char x[STR_MAX]; sprintf(x, \"s \u0024e(%s,\\\"%s\\\")=\\\"%s\\\" \", " +
                                        tmpStr + ", " + patStr + ", " + pd1Tail + "); \n"
                                )
                            }
                        }

                        emitInterpretTailRC()
                    }
                } else {
                    if (cvar(g.lhs[i] ?: "") != 0) {
                        outpRC(
                            "\tstrcpy( (char *) " + (g.lhs[i] ?: "") +
                                ", (const char *) " +
                                extract2strRC(g.pd1, g.sdlim.toInt()) +
                                "); // Store result s264\n"
                        )
                    } else {
                        if (g.Set_flg != 0.toShort()) {
                            outpRC(
                                "\tsym_(SYMSTORE, (UNS) " + (g.lhs[i] ?: "") +
                                    ", (UNS) " +
                                    extract2strRC(g.pd1, g.sdlim.toInt()) +
                                    ", svPtr); // Store result s270 \n"
                            )
                        } else {
                            outpRC(
                                "\tsym_(SYMSTORE, (UNS) \"" + (g.lhs[i] ?: "") +
                                    "\", (UNS) " +
                                    extract2strRC(g.pd1, g.sdlim.toInt()) +
                                    ", svPtr); // Store result s274 \n"
                            )
                        }
                    }
                }
                i++
            }
        }

        // rhs1:
        if (g.retz == CREAD.toShort()) return 0 // goto cont_read;

        if (g.xdG[g.xpxG.toInt()] == ',') {
            g.xpxG++
            continue // goto set;
        }

        if (g.POST_flg != 0.toShort()) {
            outpRC("\t} /* post conditional 2313*/\n")
            g.POST_flg = 0
        }

        return 0 // goto next_cmnd;
    }
}
