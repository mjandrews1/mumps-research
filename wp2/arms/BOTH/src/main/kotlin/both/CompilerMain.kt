package both

// Unit 308 render: compiler-mumps.c::main (roster 308, batch 10,
// 1372 LOC, score 1125.2, the BOTH roster's final unit; the old
// prose pin in CompilerMumpsMisc.kt said "roster-303/304", a
// both_seq-range label, corrected at the C-015 sweep). The
// compiler driver: argument and file setup, the output prologue
// emission (includes, defines, the floatstring/numcomp2/strxcat/
// strcatz inline emission, SyncClock, set_alarm), the leading
// plus-define scan, the next_line label machine (inline C,
// comments, function/label entry processing, the declared-label
// chain, doty indents, the xd copy), and the next_cmnd command
// dispatcher (command-word spelling check, postconditionals, the
// full command switch, the error label family).
//
// The vendor goto lattice folds to a when-state machine (the
// ParseCPCtx precedent): the labels next_line/next_cmnd/pstrtn/
// do_entry/another_do/job_return/cntnue/ctch/gexit/next_goto are
// the machine states; the error labels converge on abrt1 (the
// return-9 exit); abrt_exit folds to the abrtx owner stub.
//
// Consults (rule base wp2/arms/BOTH/rules_v0.pl):
//   h001 io_stream_param - reused: fopen "w"/"r" fold to the
//     java.io.FileWriter/FileReader seats (g.Out the :106 Writer
//     seat, CompilerOutState.out registered with it; the input
//     rides a PushbackReader over g.inFile the :149 Reader seat -
//     the getc/ungetc pair of the plus-define scan is the
//     PushbackReader.unread fold); printf folds to System.out.
//   h004 globals_ext - reused: the driver globals ride the
//     CompilerGlobalsExt singleton (pd1/pd1cur/pd1len/pd1Last/
//     cur_line/tmp2G/dosave/xdG/xpxG/t2G/t0pxG/ierr/sdlim the
//     extern pins; Out/output_file/pid/lines the :106/:118/:158
//     seats).
//   h007 char_buffer - reused: tmp/tmp4096/ttt/str/word are
//     scan-only local CharArrays; the C string ops fold to
//     cStringOf/writeC/strcatC helpers.
//   h009 format_string - reused: every fprintf emission keeps the
//     exact tab/quote/percent shape; the percent chars in the
//     dead main-emission block stay token-shaped.
//   h011 goto - reused: the label machine folds to the when-state
//     loop (forward gotos only; the back edges next_line/
//     next_cmnd are the loop states).
//   h013 dead_store - hit: the two-scan TAB probe before
//     pd1cur=i is overwritten dead code (ledgered); the
//     if(!MAIN_flg&&0) and if(0) main-emission blocks are dead
//     (dropped, ledgered); the unreachable while(1) parse_ tail
//     after the DO next_cmnd goto is dead (dropped, ledgered);
//     the case FCN 'D' arm is unreachable through the tolower
//     of icmnd (kept as a when arm, ledgered); the dosave[i]
//     == '(' test cannot fire (kept, ledgered).
//   h014 out_of_scope_call - hit: new_code, lock_code, if_code,
//     for_code, errmod_, doty, copyright_notice and abrtx are
//     pending roster owners - TODO stubs raised below with
//     crosswalk-true pins; set_code/read_code/write_code/
//     kill_code/mumps_open/zcommands_code/parse_/Extract2/
//     atTest/atCopy/fcninit/linepad/EP call their landed owners
//     direct; atTest is the roster-109 stub (its pd1Last
//     pointer-out rides the owner render - the pointer seat is
//     ledgered here).
//   h015 grammar-collision - reused: ASCII only, no backticks,
//     no raw comment dollars, trailing newline.
//   h017 naming - hit: compilerMain keeps the vendor main name
//     shaped per the mumpsMain precedent; the raised stubs keep
//     vendor names (new_code, lock_code, if_code, for_code,
//     errmod_, doty, copyright_notice, abrtx); the command chars
//     ride private CMD_ consts (the command-char block of
//     compiler-macros.h:90-121; SET is 's' - the macros header
//     redefines SET 0 at :83 then 's' at :91, the LAST define
//     wins, ledgered).
//   h019 class_member_carrier - reused: the LabelsStart/TextStart
//     chains ride the Txt seats (unit 151 owners); the cvars
//     table rides the Dcs seats (unit 151).
//   h020 pointer_handle - reused: the doty pointer-out family
//     rides the owner stub (ledgered); &pd1[sdlim] folds to the
//     pd1Str slice idiom.
//
// Quirks kept (ledgered):
//   - the no-extension branch copies argv[1], not argv[argc-1],
//     into tmp2G (vendor bug kept).
//   - the successful fgets sets pd1len=2048 although the fgets
//     limit is 512 (kept); EOF sets pd1cur=9999/pd1len=1 so the
//     pd1cur>pd1len test fires.
//   - the trailing <32 strips index the LAST character (the
//     strlen(&pd1[1]) arithmetic lands on the final char), so the
//     CR/LF strips are live, then the tabs-to-spaces sweep is
//     bounded at 512.
//   - the plus-define scan fprintf adds a second newline when the
//     fgets string kept its own (kept byte-faithful).
//   - TryFlg is reset to 1 (not 0) in the end-of-line TryFlg
//     close (the vendor self-assignment quirk kept).
//   - the C-subfunction '+' parameter scan and the sym_(100)
//     argument scans keep their exact delimiter splices,
//     including the strlen==0 break that leaves pd1[j] nulled.
//   - the HTML emission keeps the C escape-doubling verbatim
//     (backslash-n as two chars, percent doubling).
//   - the SET entry passes 's' (115) to set_code - the macros
//     header SET redefinition, last define wins.

// command-char block (compiler-macros.h:90-121; private - the
// interp-side CMMNT/XECUTE/ZCMDS char consts of InterpHMisc are
// a different seat family)
private const val CMD_CLSQ = '}'
private const val CMD_OPSQ = '{'
private const val CMD_TRY = 't'
private const val CMD_CMMNT = ';'
private const val CMD_NEW = 'n'
private const val CMD_BREAK = 'b'
private const val CMD_LOCK = 'l'
private const val CMD_READ = 'r'
private const val CMD_OPEN = 'o'
private const val CMD_ZCMDS = 'z'
private const val CMD_IF = 'i'
private const val CMD_WRITE = 'w'
private const val CMD_JOB = 'j'
private const val CMD_MERGE = 'm'
private const val CMD_SET = 's'
private const val CMD_QUIT = 'q'
private const val CMD_XECUTE = 'x'
private const val CMD_FOR = 'f'
private const val CMD_HALT = 'h'
private const val CMD_ELSE = 'e'
private const val CMD_DO = 'd'
private const val CMD_KILL = 'k'
private const val CMD_CLOSE = 'c'
private const val CMD_USE = 'u'
private const val CMD_GOTO = 'g'
private const val CMD_FCN = 'D'

// NEXT_LINE 8 / BAD_LOCK 9 (compiler-macros.h:76-77)
private const val NEXT_LINE_CM = 8
private const val BAD_LOCK_CM = 9

// the goto lck1 re-entry flag of the argumentless lock form
// (the LockCode goto lck1 fold; file-private per the DOC twin)
private var lockCodeGotoLck1 = false

// CstringOps.cstringAt twin (the &buf[off] window read)
private fun cstringAtCm(p: CharArray, off: Int): String {
    val sb = StringBuilder()
    var q = off
    while (q < p.size && p[q] != NUL_CM) {
        sb.append(p[q])
        q++
    }
    return sb.toString()
}

// ctime fold - asctime layout, locale-fixed English month/day
// names, UTC clock (the DOC CopyrightNotice twin divergence)
private fun ctimeCm(t: Long): String {
    val cal = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"))
    val mons = arrayOf("Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec")
    val days = arrayOf("Sun","Mon","Tue","Wed","Thu","Fri","Sat")
    cal.timeInMillis = t
    val f = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.US)
    f.timeZone = java.util.TimeZone.getTimeZone("UTC")
    val w = String.format(
        java.util.Locale.US, "%s %s %3d %s %d",
        days[cal.get(java.util.Calendar.DAY_OF_WEEK) - 1],
        mons[cal.get(java.util.Calendar.MONTH)],
        cal.get(java.util.Calendar.DAY_OF_MONTH),
        f.format(java.util.Date(t)),
        cal.get(java.util.Calendar.YEAR)
    )
    return w + "\n"
}

// KILL_DCL_ERROR 7 (compiler-macros.h:75; the CompilerKillCode
// seat is file-private, so this driver carries its own pin)
private const val KILL_DCL_ERROR_CM = 7

private val NUL_CM = 0.toChar()
private val TAB_CM = 9.toChar() // compiler-macros.h:129 (default build)

// the state machine labels (h011)
private const val L_NEXT_LINE = 1
private const val L_NEXT_CMND = 2
private const val L_PSTRTN = 3
private const val L_DO_ENTRY = 4
private const val L_ANOTHER_DO = 5
private const val L_JOB_RETURN = 6
private const val L_CNTNUE = 7
private const val L_CTCH = 8
private const val L_GEXIT = 9
private const val L_NEXT_GOTO = 10

private val CM_CTABLE = arrayOf(
    "r", "read",
    "w", "write", "while",
    "i", "if",
    "o", "open",
    "s", "set", "sql", "sql", "shell",
    "j", "job",
    "g", "goto",
    "m", "merge",
    "n", "new",
    "q", "quit",
    "x", "xecute",
    "f", "for",
    "h", "halt", "hang", "html",
    "e", "else", "export",
    "d", "do", "declare", "database",
    "k", "kill",
    "c", "close", "continue", "catch",
    "u", "use",
    "l", "lock",
    "t", "try",
    ";",
    "zascii", "zmain", "znumber", "zd", "zexit", "zfunction",
    "b", "break",
    "",
)

private fun isAlphaC(c: Char): Boolean = (c in 'a'..'z') || (c in 'A'..'Z')

private fun isAlnumC(c: Char): Boolean = isAlphaC(c) || isDigitC(c)

private fun isDigitC(c: Char): Boolean = c in '0'..'9'

private fun toLowerC(c: Char): Char = if (c in 'A'..'Z') (c + ' '.code) else c

private fun toUpperC(c: Char): Char = if (c in 'a'..'z') (c - ' '.code) else c

// fprintf(Out, ...) fold returning the written count (the
// sys1OutZb precedent)
private fun cmOutZb(s: String): Int {
    try {
        CompilerOutState.out.write(s)
    } catch (e: java.io.IOException) {
        // vendor ignores the fprintf return (failure is silent)
    }
    return s.length
}

// Sysout(x) macro fold - compiler-macros.h:52
private fun sysoutCm(x: String) {
    cmOutZb(x)
}

// INTERPRET macro fold - compiler-macros.h:37-42 (the five-
// fprintf emission over tmp)
private fun interpretCm(tmp: String) {
    cmOutZb("\t_jj = Interpret( (CCHR) \n")
    cmOutZb("\t\t\"" + tmp + "\", svPtr); \n")
    cmOutZb("\tsvPtr->ERROR = _jj; \n")
    cmOutZb("\tif (!svPtr->NOERR && _jj < 0) \n")
    cmOutZb("\t\tErrorMessage(\"Indirection error\", svPtr->LineNumber); \n")
}

// strcat fold onto a CharArray buffer
private fun strcatC(dst: CharArray, src: String) {
    var off = 0
    while (off < dst.size && dst[off] != NUL_CM) off++
    for (idx in src.indices) {
        if (off >= dst.size) break
        dst[off++] = src[idx]
    }
    if (off < dst.size) dst[off] = NUL_CM
}

// strcpy-at-offset fold (the &pd1[1] family)
private fun writeStr(dst: CharArray, off: Int, src: String) {
    var p = off
    for (idx in src.indices) {
        dst[p++] = src[idx]
    }
    dst[p] = NUL_CM
}

// the banner emission (the repeated \n//--------------\n block)
private fun bannerCm(name: String) {
    cmOutZb("\n//--------------\n")
    cmOutZb("//       " + name + "\n")
    cmOutZb("\n//--------------\n\n")
}

// c-string slice of pd1 from an offset (the &pd1[..] fold)
private fun pd1Str(off: Int): String {
    val sb = StringBuilder()
    var p = off
    while (p < CompilerGlobalsExt.pd1.size && CompilerGlobalsExt.pd1[p] != NUL_CM) {
        sb.append(CompilerGlobalsExt.pd1[p])
        p++
    }
    return sb.toString()
}

// c-string slice of xd from an offset
private fun xdStr(off: Int): String {
    val sb = StringBuilder()
    var p = off
    while (p < CompilerGlobalsExt.xdG.size && CompilerGlobalsExt.xdG[p] != NUL_CM) {
        sb.append(CompilerGlobalsExt.xdG[p])
        p++
    }
    return sb.toString()
}

// fgets(str, n, in) fold over the PushbackReader input seat
private fun fgetsC(buf: CharArray, off: Int, max: Int): Boolean {
    val rd = CompilerGlobalsExt.inFile as? java.io.PushbackReader ?: return false
    var p = off
    var got = false
    while (p - off < max - 1) {
        val c = rd.read()
        if (c < 0) break
        buf[p++] = c.toChar()
        got = true
        if (c.toChar() == '\n') break
    }
    if (p < buf.size) buf[p] = NUL_CM
    return got
}

// abrt1 fold: the shared error exit - printf(" in or near line
// %d\n"), printf("***\t%s \n\n", &pd1[pd1Last]), ExitCode=ernbr,
// return 9
private fun abrt1Cm(ernbrVal: Int): Int {
    val g = CompilerGlobalsExt
    System.out.print(" in or near line " + g.lines + "\n")
    System.out.print("***\t" + pd1Str(g.pd1Last.toInt()) + " \n\n")
    g.ernbr = ernbrVal.toShort()
    g.ExitCode = ernbrVal.toShort()
    return 9
}

// int new_code() - compiler-new.c. Owner: compiler-new.c::new_code
// (roster 66 in the R4 roster, units row 91).
//
// R4 stub-completion (2026-11-28, R4 tranche 2, roster row 66):
// compiler-new.c::new_code (148 LOC; the DOC twin NewCode.kt):
// three arms - the no-argument form (the Sym-overflow guard,
// nstart NULL, the sym_(7,...) release, the pending
// post-conditional epilogue), the Push-all-locals-except paren
// form (the per-item set_code walk, the atmp keyfix emission,
// the nmes linked-list build), and the Push-locals-inclusive
// default (the set_code walk, the sym_(102,...) mark-copy arm
// when exportflag rode the SET pass, else the sym_(100,...)
// level create). The set_code return cascade returns verbatim.
// The emitted C text is byte-identical (the SET=='s' last-
// define quirk, the dead exports: label, the trailing skip-run
// all ledgered per the DOC twin banner).
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 81/56
// hit-adapt (the CompilerState carrier rides the
// CompilerGlobalsExt seats - xdG/vdG/t0pxG/t2G/retz/exportflag/
// ExecSym/ExecX the :128-:131/:169/:126 anchors); row 54
// hit-reuse (cmOutZb emission fold, the file-local
// interpretCm/linepad REAL seats); row 37 hit-reuse (set_code
// rides the REAL R4T2 render of ReadCode; parse_() the REAL
// compiler-twin of CompilerParseMain; atTest stays the RAISED
// stub (roster 109, R4T4 pending) - the at-test arms raise
// until then, disclosed).
// Vendor quirks kept: SET passed as 's'.code (115, the LAST
// compiler-macros.h define - the :83 zero entry-point token is
// dead per the DOC twin ledger); ExecSym[ExecX]=1 in all three
// arms; the _doStx-1 under-index emission kept verbatim (the
// emitted text carries the vendor index arithmetic).
// Dafny: EXEMPT (C-text emission dispatcher; journal row).
internal fun new_code(): Int {
    val g = CompilerGlobalsExt
    var returnCode: Int
    g.exportflag = 0

    if (g.xdG[g.xpxG.toInt()] == ' ' ||
        g.xdG[g.xpxG.toInt()] == NUL_CM
    ) { // no argument form
        cmOutZb("\tif (svPtr->_Sym>SYM_MAX) ")
        cmOutZb("ErrorMessage(\"Symbol Table Overflow\",svPtr->LineNumber);\n")
        cmOutZb("\tsvPtr->nstart=NULL;\n")
        cmOutZb("\tsym_(7,(UNS) \"\", (UNS) \"\", svPtr);\n")
        g.ExecSym[g.ExecX.toInt()] = 1

        if (g.POST_flg != 0.toShort()) {
            cmOutZb("\t} /* post conditional in new */\n")
            g.POST_flg = 0
        }
        g.xpxG++
        return 0 // goto next_cmnd;
    }

    // Push all locals except...

    if (g.xdG[g.xpxG.toInt()] == '(') { // specific

        cmOutZb("\t{\n\tstruct nmes *p1,*p2;\n")
        cmOutZb("\tsvPtr->nstart=NULL;\n")
        g.xpxG++

        // new2:
        while (true) {
            g.t0pxG = 1
            g.t2G = 1
            g.retz = 'n'.code.toShort()

            returnCode = set_code('s'.code) // goto set;

            if (returnCode == PARSE_ERROR) return PARSE_ERROR
            if (returnCode == ARG_LIST_ERROR) return ARG_LIST_ERROR
            if (returnCode == NO_GLOBAL_PERMITTED) return NO_GLOBAL_PERMITTED
            if (returnCode == MEM_ERROR) return MEM_ERROR
            if (returnCode == TOO_MANY_LHS) return TOO_MANY_LHS
            if (returnCode == ABRTX) return ABRTX

            // new_return:
            var vdStr = cStringOf(g.vdG)
            if (vdStr == "atmp") {
                cmOutZb("\tkeyfix(atmp);\n")
            } else {
                writeC(g.vdG, "\"" + vdStr + "\"")
            }

            cmOutZb(
                "\tp1=(struct nmes *) malloc(sizeof (struct nmes));\n" +
                    "\tif (p1==NULL) ErrorMessage(\"Out of memory\",svPtr->LineNumber);\n" +
                    "\tp1->name=(char *) malloc(strlen((const char *) atmp+1);\n" +
                    "\tif (p1->name==NULL) ErrorMessage(\"Out of memory\",svPtr->LineNumber);\n"
            )

            vdStr = cStringOf(g.vdG)
            cmOutZb("\tstrmove((UNS) p1->name, (UNS) " + vdStr + ");\n")

            cmOutZb(
                "\tp1->next=svPtr->nstart;\n" +
                    "\tsvPtr->nstart=p1;\n"
            )
            g.xpxG++

            if (g.xdG[g.xpxG.toInt()] != ')' &&
                g.xdG[g.xpxG.toInt()] != NUL_CM
            ) {
                g.xpxG++
                continue // goto new2;
            }

            cmOutZb("\tsym_(7,(UNS) \"\",(UNS) \"\",svPtr); // new except (...) \n")
            cmOutZb("\t}\n")
            g.ExecSym[g.ExecX.toInt()] = 1
            if (g.ExecX == 0.toShort()) {
                cmOutZb("\tif (_doStx == 0) ")
                cmOutZb("\t_doStackN[_doStx-1]=1;\n")
            }

            if (g.POST_flg != 0.toShort()) {
                cmOutZb("\t} /* post conditional new return*/\n")
                g.POST_flg = 0
            }

            g.xpxG++
            return 0 // goto next_cmnd;
        }
    }

    // Push locals inclusive

    g.ExecSym[g.ExecX.toInt()] = 1

    if (g.POST_flg != 0.toShort()) {
        cmOutZb("\t} /* post conditional new push */\n")
        g.POST_flg = 0
    }

    // exports: fall-through-only label above new3 (dead, ledgered)

    // new3:
    while (true) {
        g.t0pxG = 1
        g.t2G = 1
        g.retz = 'N'.code.toShort()

        returnCode = set_code('s'.code) // goto set;

        if (returnCode == PARSE_ERROR) return PARSE_ERROR
        if (returnCode == ARG_LIST_ERROR) return ARG_LIST_ERROR
        if (returnCode == NO_GLOBAL_PERMITTED) return NO_GLOBAL_PERMITTED
        if (returnCode == MEM_ERROR) return MEM_ERROR
        if (returnCode == TOO_MANY_LHS) return TOO_MANY_LHS
        if (returnCode == ABRTX) return ABRTX

        // new1_return:
        var vdStr = cStringOf(g.vdG)
        if (vdStr == "atmp") {
            cmOutZb("\tkeyfix(atmp);\n")
        } else {
            writeC(g.vdG, "\"" + vdStr + "\"")
        }

        vdStr = cStringOf(g.vdG)
        if (g.exportflag != 0.toShort()) {
            cmOutZb(
                "\tsym_(102, (UNS) " + vdStr +
                    ", (UNS) \"\",svPtr); // mark copy flag\n"
            )
        } else {
            cmOutZb(
                "\tsym_(100,(UNS) " + vdStr +
                    ",(UNS) \"\",svPtr); // create new variable at this level\n"
            )
        }
        g.xpxG++

        if (g.xdG[g.xpxG.toInt()] != ' ' &&
            g.xdG[g.xpxG.toInt()] != NUL_CM
        ) {
            g.xpxG++
            continue // goto new3;
        }

        while (g.xdG[g.xpxG.toInt()] != ' ' &&
            g.xdG[g.xpxG.toInt()] != NUL_CM
        ) {
            g.xpxG++
        }
        return 0 // goto next_cmnd;
    }
}

// int lock_code() - compiler-lock.c. Owner: compiler-lock.c::
// lock_code (roster 102 in the R4 roster, units row 116).
//
// R4 stub-completion (2026-11-28, R4 tranche 2, roster row 102):
// compiler-lock.c::lock_code (62 LOC; the DOC twin LockCode.kt):
// the argumentless form emits the unlock-cleanup scaffolding;
// each lock argument parses the +/- prefix, requires the
// caret, delegates the item to set_code(SET=='s'), emits keyfix
// and the optional timeout compare, chains comma arguments.
// Emitted C text byte-identical (the makeLock emission keeps
// the Lf and to operands exactly); LockFlag/dirflg ride the
// :137/:170 CompilerGlobalsExt seats.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 81/56
// hit-adapt (the CompilerState carrier rides CompilerGlobalsExt
// - LockFlag Short, dirflg Char, retz Short, t2G/t0pxG Short);
// row 54 hit-reuse (cmOutZb emission fold); row 37 hit-reuse
// (set_code REAL R4T2 render; parse_() REAL compiler-twin; the
// pd1 window reads via pd1Str).
// Vendor quirks kept: the goto lck1 re-entry of the
// argumentless form renders as the gotoLck1 file-private flag;
// the set_code return cascade drops only the 0 (fall-through to
// lock_return per the vendor control flow); the trailing
// return-0 fall-through kept.
// Dafny: EXEMPT (C-text emission dispatcher; journal row).
internal fun lock_code(): Int {
    val g = CompilerGlobalsExt
    var returnCode: Int

    // lock group
    var Lf: Char = ' '
    var to: String

    if (g.xdG[g.xpxG.toInt()] == ' ' ||
        g.xdG[g.xpxG.toInt()] == NUL_CM
    ) { // no argument form
        cmOutZb("\tMltoa(getpid(),(char *) atmp);\n")
        cmOutZb(
            "\tif (svPtr->LockDone) cleanLocks((char *) atmp); " +
                "/* remove locks for this job */\n"
        )
        cmOutZb(
            "\tsvPtr->LockDone = 0; /* indicates a lock has been " +
                "performed */\n"
        )
        lockCodeGotoLck1 = true
    }

    while (true) {
        if (lockCodeGotoLck1) {
            lockCodeGotoLck1 = false
        } else {
            // NxtLckArg:
            cmOutZb(
                "\tsvPtr->LockDone = 1; /* indicates a lock has been " +
                "performed */\n"
            )
            g.LockFlag = 1
            g.retz = 'l'.code.toShort()
            if (g.xdG[g.xpxG.toInt()] == '+' ||
                g.xdG[g.xpxG.toInt()] == '-'
            ) {
                Lf = g.xdG[g.xpxG.toInt()]
                g.xpxG++
            } else {
                Lf = ' '
            }
            if (g.xdG[g.xpxG.toInt()] != '^') {
                return BAD_LOCK_CM // goto bad_lock;
            }

            returnCode = set_code('s'.code) // goto set;

            if (returnCode == PARSE_ERROR) return PARSE_ERROR
            if (returnCode == ARG_LIST_ERROR) return ARG_LIST_ERROR
            if (returnCode == NO_GLOBAL_PERMITTED) return NO_GLOBAL_PERMITTED
            if (returnCode == MEM_ERROR) return MEM_ERROR
            if (returnCode == TOO_MANY_LHS) return TOO_MANY_LHS
            if (returnCode == ABRTX) return ABRTX
        }

        // lock_return:
        cmOutZb("\tkeyfix(" + cStringOf(g.vdG) + ");\n")

        to = "NULL"
        if (g.xdG[g.xpxG.toInt() + 1] == ':') { // timeout
            g.t2G = 1
            g.xpxG += 2
            g.ierr = parse_().toShort()
            if (g.ierr.toInt() != 0) return PARSE_ERROR // goto parse_err;
            cmOutZb(
                " // TIMEOUT REQUESTED FOR " + pd1Str(g.sdlim.toInt()) +
                " SECONDS\n"
            )
            to = pd1Str(g.sdlim.toInt())
            g.xpxG--
        }

        cmOutZb("\tMltoa(getpid(),atmp);\n")
        cmOutZb(
            "\tif (strcmp((const char *) makeLock((char *) " +
            cStringOf(g.vdG) +
            ",(char *) \"1\", (char *) atmp,'" + Lf + "',(char *) " + to +
            "),(const char *) \"1\")==0) svPtr->tpx=1; else svPtr->tpx=0;\n"
        )

        // lck1:
        g.xpxG++
        g.dirflg = NUL_CM
        if (g.xdG[g.xpxG.toInt()] == ',') {
            g.xpxG++
            continue // goto NxtLckArg;
        }

        if (g.xdG[g.xpxG.toInt()] == NUL_CM ||
            g.xdG[g.xpxG.toInt()] == ' ' ||
            g.xdG[g.xpxG.toInt()] == '\t'
        ) {
            if (g.POST_flg != 0.toShort()) {
                cmOutZb("\t} /* post conditional in break */\n")
                g.POST_flg = 0
            }
            return 0 // goto next_cmnd;
        }

        return 0 // goto next_cmnd;
    }
}

// int if_code() - compiler-if.c. Owner: compiler-if.c::if_code
// (roster 41 in the R4 roster, units row 54).
//
// R4 stub-completion (2026-11-28, R4 tranche 2, roster row 41):
// compiler-if.c::if_code (67 LOC; the DOC twin IfCode.kt):
// the no-argument form, the at-test indirection form, and the
// parse_ shape with the if_again/if_structure goto pair
// linearized (backward goto -> while(true), forward goto ->
// atStructure flag fallthrough). The if_structure tpx set and
// the Blocks[IF_flg]=CMD_IF ride the CompilerGlobalsExt seats.
// The emitted dollar bytes (the \u0024Test / \u0024test
// literals) keep the u0024 escape per the grammar-collision
// rule.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 81/56
// hit-adapt (CompilerState -> CompilerGlobalsExt: tpxG/t2G/
// POST_flg Short, IF_flg Int, Blocks ShortArray); row 54
// hit-reuse (cmOutZb/interpretCm file-local folds, linepad
// REAL); row 37 hit-reuse (parse_() REAL twin; Extract2 RAISED
// extract2C stub - the numcomp2 arm raises, disclosed; atTest
// RAISED roster-109 stub - the indirect arm raises, disclosed;
// atCopy REAL).
// Vendor quirks kept: the commented numcomp fossil (lines 81-83
// of the vendor) kept as a comment; the 1856 post-conditional
// fossil kept; the IF_flg++ non-brace arm kept.
// Dafny: EXEMPT (C-text emission dispatcher; journal row).
internal fun if_code(): Int {
    val g = CompilerGlobalsExt
    var atStructure = false

    while (true) {
        if (!atStructure) {
            if (g.xdG[g.xpxG.toInt()] == ' ' ||
                g.xdG[g.xpxG.toInt()] == NUL_CM
            ) {
                // no argument form
                g.xpxG++
                cmOutZb("\tif (svPtr->tpx) {\n")
                g.IF_flg++
                return 0 // goto next_cmnd;
            }

            g.at_flg = atTest(
                g.xdG, g.pd1, g.lines, g.xpxG.toInt()
            ).toShort()

            if (g.at_flg.toInt() == -1) return ABRTX // goto abrtx;

            if (g.at_flg != 0.toShort()) {
                val tmp = CharArray(1024)

                writeC(tmp, "i ")
                atCopy(g.at_flg.toInt(), tmp)

                interpretCm(cStringOf(tmp))

                g.xpxG = g.at_flg.toLong()

                if (g.POST_flg != 0.toShort()) {
                    cmOutZb("\t} /* post conditional 1856*/\n")
                    g.POST_flg = 0
                }

                val nEmit = cmOutZb("\tif (svPtr->tpx) {")
                linepad(nEmit, "Test if expression true")

                atStructure = true // goto if_structure;
            }
        }

        if (!atStructure) {
            // if_again:
            g.t2G = 1
            g.ierr = parse_().toShort()
            if (g.ierr.toInt() != 0) return PARSE_ERROR // goto parse_err;

            cmOutZb(
                "\tsvPtr->tpx = 0; //Default \u0024Test indicator\n"
            )

            // vendor commented fossil (lines 81-83), kept verbatim:
            //   fprintf (Out, "\tif (numcomp((UNS) %s, "
            //                     "(UNS) \"0\")) { // Test if true \n",
            //                     Extract2(&pd1[sdlim]));

            cmOutZb(
                "\tif (numcomp2((UNS) " +
                    extract2C(g.pd1, g.sdlim.toInt()) +
                    " )) { // Test if true \n"
            )

            cmOutZb(
                "\tsvPtr->tpx = 1; // \u0024test becomes true\n"
            )

            atStructure = true // if_structure:
            g.tpxG = 1
        } else {
            g.tpxG = 1
        }

        if (g.xdG[g.xpxG.toInt() + 1] != '{') g.IF_flg++

        if (g.IF_flg > 0) {
            g.ForBlocks[g.IF_flg] = g.ForBlocks[g.IF_flg - 1]
        }

        g.Blocks[g.IF_flg] = CMD_IF.code.toShort()

        if (g.xdG[g.xpxG.toInt()] == ',') {
            g.xpxG++
            atStructure = false
            continue // goto if_again;
        }

        return 0 // goto next_cmnd;
    }
}

// int for_code() - compiler-for.c. Owner: compiler-for.c::
// for_code (roster 96 in the R4 roster, units row 122).
//
// R4 stub-completion (2026-11-28, R4 tranche 2, roster row 96):
// compiler-for.c::for_code (232 LOC; the DOC twin ForCode.kt):
// the argumentless form, the list-argument roster, the
// dollar-while case (the skip-while01 fold), the
// function-valued start/increment cases (for_fcn_flg / the
// one_arg fcn section), the increment parse, the optional
// limit, the float/integer incr-decr direction emission pair,
// the loop init emission family (cvar decl vs sym_), the limit
// numcomp emissions, the singles comma chain (the DEAD
// post-goto SinglesFlg check ledgered, not rendered), the
// setjmp scaffolding A/B arms (the f264 quirk: the
// for_mult>=0 arm's SECOND line prints forx, not for_mult -
// kept verbatim), the ForBlocks/Blocks close with the
// LineNumber emission. The m2522..m2771 f-number fossils and
// the 2518/2559/2613/2618/264/273/2725/2743/2758/2767 anchors
// are emitted byte-identical; the two UNUSED-VARARG warts land
// identical bytes (ledgered).
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows
// 81/56 hit-adapt (for_fcn_flg/for_fcn_flg2/forxFLG/forLine/
// forx/forxmax Int, for_mult/SinglesFlg Short, forv
// CharArray(256), FOR_limit Int - the :110-:151 anchors); row
// 54 hit-reuse (cmOutZb/linepad folds); row 37 hit-reuse
// (parse_() REAL twin; cvar REAL; Extract2 RAISED extract2C -
// the init/incr/limit value emissions raise, disclosed).
// Vendor quirks kept: the argumentless-form IF_flg++ vendor
// comment ("what is this?"); the f264 second-line forx print;
// the dollar bytes of the emitted dcomments via u0024 escapes.
// Dafny: EXEMPT (C-text emission dispatcher; journal row).
internal fun for_code(): Int {
    val g = CompilerGlobalsExt
    g.for_fcn_flg = 0
    g.for_fcn_flg2 = 0
    g.forxFLG = 1
    g.forLine = 1
    if (g.xdG[g.xpxG.toInt()] == ' ') { // argumentless form
        linepad(
            cmOutZb("\twhile(1) {"),
            "Argumentless FOR"
        )
        if (g.xdG[g.xpxG.toInt() + 1] != '{') {
            g.IF_flg++ // what is this? (vendor comment kept)
        }
        return 0 // goto next_cmnd;
    }

    g.for_mult = -1
    g.SinglesFlg = 0

    // for_again:
    while (true) {
        g.t0pxG = 1

        var skipWhile01 = false
        var gotoSingles = false

        if (g.xdG[g.xpxG.toInt()] == '\u0024') {
            // while case - no start, no finish
            writeC(g.forv, "")
            g.forx++
            if (g.forx > g.forxmax) {
                g.forxmax = g.forx
            }

            // empty string limit
            cmOutZb("\tstrcpy(for" + g.forx + "_lim, \"\");\n")

            skipWhile01 = true // goto while01;
        }

        if (!skipWhile01) {
            // check if FOR variables allocated
            g.ierr = parse_().toShort()
            if (g.ierr.toInt() != 0) return PARSE_ERROR // goto parse_err;

            g.forx++
            if (g.forx > g.forxmax) {
                g.forxmax = g.forx
            }

            cmOutZb("\tstrcpy(for" + g.forx + "_lim, \"\");\n")

            g.xpxG += 2
            // retain loop index variable name
            writeC(
                g.forv,
                cstringAtCm(g.v1dG, 1)
            )
        }

        // for_again2:
        forAgain2@ while (true) {
            var oneArgFcn = false

            if (!skipWhile01) {
                skipWhile01 = false

                if (g.xdG[g.xpxG.toInt()] == '\u0024') {
                    // for i=\u0024xxx(aaa) case (vendor comment)
                    g.for_fcn_flg = 1 // a function
                    g.for_fcn_flg2 = 1

                    if (cvar(cStringOf(g.forv)) != 0) {
                        // the vendor empty statement - the if-else
                        // cvar split kept
                    } else {
                        cmOutZb(
                            "\tsym_(SYMSTORE, (UNS) \"" +
                                cStringOf(g.forv) +
                                "\", (UNS) \"\", svPtr); // init \u0024" +
                                " case 2518 \n"
                        )
                    }

                    cmOutZb("\n")
                    cmOutZb("For_Group" + g.forx + ": // m2522\n\n")
                }

                g.t2G = 1
                g.t0pxG = 0
                g.ierr = parse_().toShort()
                if (g.ierr.toInt() != 0) return PARSE_ERROR

                if (g.for_fcn_flg != 0) {
                    oneArgFcn = true // goto one_arg;
                } else {
                    // initial index value
                    cmOutZb(
                        "\tstrmove((UNS) for" + g.forx +
                            "_init, (UNS) " + extract2C(g.pd1, g.sdlim.toInt()) + "); // init value m2534\n"
                    )

                    if (g.xdG[g.xpxG.toInt()] == ',' ||
                        g.xdG[g.xpxG.toInt()] == NUL_CM ||
                        g.xdG[g.xpxG.toInt()] == ' '
                    ) {
                        cmOutZb(
                            "\tsym_(SYMSTORE, (UNS) \"" +
                                cStringOf(g.forv) +
                                "\",(UNS) for" + g.forx +
                                "_init, svPtr); // init list loop variable\n"
                        )
                        g.SinglesFlg = 1
                        gotoSingles = true // goto singles;
                    } else {
                        if (g.xdG[g.xpxG.toInt()] != ':') {
                            return ARG_LIST_ERROR // goto arg_list_error;
                        }

                        g.for_fcn_flg = 0 // is the increment a function?
                        g.t2G = 1
                        g.xpxG++
                    }
                }
            } else {
                skipWhile01 = false
            }

            if (!gotoSingles && !oneArgFcn) {
                // while01:
                if (g.xdG[g.xpxG.toInt()] == '\u0024') {
                    g.for_fcn_flg = 1 // incr is a function

                    if (strlenC(g.forv) != 0) {
                        if (cvar(cStringOf(g.forv)) != 0) {
                            cmOutZb(
                                "\tstrcpy(" + cStringOf(g.forv) +
                                    ",for" + g.forx + "_init); // init 2559\n"
                            )
                        } else {
                            cmOutZb(
                                "\tsym_(SYMSTORE,(UNS) \"" +
                                    cStringOf(g.forv) +
                                    "\", (UNS) for" + g.forx +
                                    "_init, svPtr); // init m2564 \n"
                            )
                        }
                    }
                    cmOutZb("For_Group" + g.forx + ": // m2566\n")
                }

                g.t2G = 1
                g.t0pxG = 0

                g.ierr = parse_().toShort()
                if (g.ierr.toInt() != 0) return PARSE_ERROR

                // increment amount
                cmOutZb(
                    "\tstrmove( (UNS) for" + g.forx +
                        "_incr, (UNS) " + extract2C(g.pd1, g.sdlim.toInt()) + "); // inc/dec m2575\n"
                )

                if (g.xdG[g.xpxG.toInt()] != ':') {
                    g.FOR_limit = 0 // no upper limit
                } else {
                    g.t2G = 1
                    g.xpxG++
                    g.ierr = parse_().toShort()
                    if (g.ierr.toInt() != 0) return PARSE_ERROR
                    // upper limit
                    cmOutZb(
                        "\tstrmove((UNS) for" + g.forx +
                            "_lim, (UNS) " + extract2C(g.pd1, g.sdlim.toInt()) + "); // limit value\n"
                    )
                    g.FOR_limit = 1
                }
            }

            if (g.for_fcn_flg == 0) {
                // extract and setup increment/decrement
                cmOutZb(
                    "\n\tif (strchr((char *) for" + g.forx +
                        "_incr, '.')) // inc/dec is float\n" +
                        "\t\tfor" + g.forx + "F = atof(for" + g.forx +
                        "_incr) < 0.0 ? 1 : 0;" + " // incr or decr?\n"
                )

                cmOutZb(
                    "\telse // inc/dec is integer\n" +
                        "\t\tfor" + g.forx + "F = atol(for" + g.forx +
                        "_incr) < 0 ? 1 : 0;" + " // incr or decr?\n"
                )

                // start loop and init loop variable
                if (cvar(cStringOf(g.forv)) != 0) {
                    cmOutZb(
                        "\n\tfor (\tstrcpy(" + cStringOf(g.forv) +
                            ", for" + g.forx + "_init); // init 2613\n"
                    )
                } else {
                    cmOutZb(
                        "\n\tfor ( sym_(SYMSTORE, (UNS) \"" +
                            cStringOf(g.forv) +
                            "\", (UNS) for" + g.forx +
                            "_init, svPtr); // init 2618\n"
                    )
                }

                // if there is a limit
                cmOutZb("\n")

                if (g.FOR_limit != 0) {
                    if (cvar(cStringOf(g.forv)) != 0) {
                        cmOutZb(
                            "\t\tfor" + g.forx + "F ? \n" +
                                " numcomp((UNS) " + cStringOf(g.forv) +
                                ", (UNS) for" + g.forx + "_lim) >= 0\n : \n" +
                                " numcomp((UNS) " + cStringOf(g.forv) +
                                ", (UNS) for" + g.forx + "_lim) <= 0; \n\n"
                        )
                    } else {
                        cmOutZb(
                            "\t\tfor" + g.forx + "F ? // loop limit test direction\n" +
                                "\t\t\tnumcomp((UNS) sym_(11, (UNS) \"" +
                                cStringOf(g.forv) + "\", \n" +
                                "\t\t\t\t _dummy, svPtr),\n" +
                                "\t\t\t\t(UNS) for" + g.forx +
                                "_lim) >= 0 // GE limit value?\n" +
                                "\t: // ternary operator\n" +
                                "\t\t\tnumcomp((UNS) sym_(11, (UNS) \"" +
                                cStringOf(g.forv) + "\", \n" +
                                "\t\t\t\t_dummy,svPtr),\n" +
                                "\t\t\t\t(UNS) for" + g.forx +
                                "_lim) <= 0; // LE limit value\n\n"
                        )
                    }
                } else {
                    // no limit
                    cmOutZb("\t\t1;  // limit expression - no limit\n\n")
                }

                // increment or decrement
                if (cvar(cStringOf(g.forv)) != 0) {
                    cmOutZb(
                        "\tadd(" + cStringOf(g.forv) +
                            ", for" + g.forx + "_incr, " +
                            cStringOf(g.forv) + ")\n\t)\n\n"
                    )
                } else {
                    cmOutZb(
                        "\t\tadd( sym_(11, (UNS) \"" +
                            cStringOf(g.forv) +
                            "\", _dummy, svPtr), // inc/dec loop var\n" +
                            "\t\t\tfor" + g.forx +
                            "_incr, (char *) _dummy),\n" +
                            "\t\tsym_(SYMSTORE, (UNS) \"" +
                            cStringOf(g.forv) +
                            "\", (UNS) _dummy, svPtr) ) // store rslt\n\n"
                    )
                }
            }

            if (!gotoSingles) {
                // function increment section (one_arg fcn arm)
                if (strlenC(g.forv) != 0 && g.for_fcn_flg2 == 0) {
                    if (cvar(cStringOf(g.forv)) != 0) {
                        cmOutZb(
                            "\tstrcpy(" + cStringOf(g.forv) +
                                ",for" + g.forx +
                                "_incr); // set loop variable m2711\n"
                        )
                    } else {
                        cmOutZb(
                            "\tsym_(SYMSTORE, (UNS) \"" +
                                cStringOf(g.forv) +
                                "\", (UNS) for" + g.forx +
                                "_incr, svPtr); // set loop variable m2719\n"
                        )
                    }

                    cmOutZb(
                        "\tif (strcmp( for" + g.forx + "_incr, for" + g.forx +
                            "_lim) == 0) goto For" + g.forx +
                            "Exit; // exit if match 2725\n\n"
                    )
                } else if (strlenC(g.forv) != 0 && g.for_fcn_flg2 != 0) {
                    // declared or regular variable?
                    if (cvar(cStringOf(g.forv)) != 0) {
                        // declared
                        cmOutZb(
                            "\tstrcpy(" + cStringOf(g.forv) +
                                ", CSTR " + extract2C(g.pd1, g.sdlim.toInt()) +
                                "); // set loop dcl var \u0024 case\n"
                        )

                        cmOutZb(
                            "\tif (strcmp( (char *) " +
                                extract2C(g.pd1, g.sdlim.toInt()) +
                                ", \"0\") == 0 || strlen( (const char *) " +
                                extract2C(g.pd1, g.sdlim.toInt()) + ") == 0 ) \n" +
                                "\t\tgoto For" + g.forx +
                                "Exit; // exit if match 2743\n"
                        )
                    } else {
                        // regular
                        cmOutZb(
                            "\tsym_(SYMSTORE, (UNS) \"" +
                                cStringOf(g.forv) +
                                "\", (UNS) " + extract2C(g.pd1, g.sdlim.toInt()) +
                                ", svPtr); // set loop variable m2752\n"
                        )

                        cmOutZb(
                            "\tif (strlen( (const char *) " +
                                extract2C(g.pd1, g.sdlim.toInt()) +
                                ") == 0 ) goto For" + g.forx +
                                "Exit; // exit if empty 2758\n"
                        )
                    }
                } else {
                    cmOutZb(
                        "\tif (strcmp( for" + g.forx + "_incr, \"0\")==0 || " +
                            "strlen(for" + g.forx + "_incr)==0 ) goto For" +
                            g.forx + "Exit; // exit if match 2767\n"
                    )
                }

                cmOutZb(
                    "\tif ( setjmp( for" + g.forx + "J ) == 0 ) goto For" +
                        g.forx + "; \n"
                )

                cmOutZb("\tgoto For_Group" + g.forx + "; // m2771\n")
            }

            if (g.for_fcn_flg == 0) {
                // singles:
                if (g.for_mult >= 0) {
                    cmOutZb(
                        "\t\tif ( (_i = setjmp(for" + g.for_mult +
                            "J)) == 0) goto For" + g.for_mult +
                            "; // else continue\n"
                    )

                    // f264 quirk: the second line prints forx, not
                    // for_mult (vendor verbatim)
                    cmOutZb(
                        "\telse if (_i == 100) goto For" + g.forx +
                            "Exit; // f264\n\n"
                    )
                } else {
                    cmOutZb(
                        "\t\tif ((_i = setjmp(for" + g.forx +
                            "J)) == 0) goto For" + g.forx +
                            "; // else continue\n\n"
                    )

                    cmOutZb(
                        "\telse if (_i == 100) goto For" + g.forx +
                            "Exit; // f273\n\n"
                    )
                }

                if (g.xdG[g.xpxG.toInt()] == ',') {
                    g.xpxG++
                    g.for_mult = g.forx.toShort()
                    continue@forAgain2 // goto for_again2;

                    // the vendor's dead post-goto SinglesFlg check
                    // is ledgered in the banner, not rendered
                }
            }

            if (g.xdG[g.xpxG.toInt()] == ' ' ||
                g.xdG[g.xpxG.toInt()] == NUL_CM ||
                g.xdG[g.xpxG.toInt()] == '\t'
            ) {
                if (g.xdG[g.xpxG.toInt() + 1] != '{') {
                    g.IF_flg++
                }

                if (g.for_mult >= 0) {
                    g.ForBlocks[g.IF_flg] = g.for_mult

                    cmOutZb(
                        "\tgoto For" + g.for_mult +
                            "Exit; // done: bypass block \n\n"
                    )

                    cmOutZb(
                        "For" + g.for_mult +
                            ": // for loop entry point A\n\n"
                    )

                    g.ForBlocks[g.IF_flg] = g.forx.toShort()
                    g.Blocks[g.IF_flg] = CMD_FOR.code.toShort()
                } else {
                    cmOutZb(
                        "\tgoto For" + g.forx +
                            "Exit; // bypass block \n\n"
                    )

                    cmOutZb(
                        "For" + g.forx +
                            ": // for loop body entry point B\n\n"
                    )

                    g.ForBlocks[g.IF_flg] = g.forx.toShort()
                    g.Blocks[g.IF_flg] = CMD_FOR.code.toShort()
                }

                cmOutZb(
                    "\tdo { // for loop body\n\t\tsvPtr->LineNumber = " +
                        g.lines + "; \n"
                )

                return 0 // goto next_cmnd;
            }

            return ARG_LIST_ERROR // goto arg_list_error;
        }
    }
}

// int doty(int) - compiler-doty.c. Owner: compiler-doty.c::doty
// (roster 101 in the R4 roster, units row 117).
//
// R4 stub-completion (2026-11-28, R4 tranche 2, roster row 101):
// compiler-doty.c::doty (27 LOC; the DOC twin Doty.kt):
// the dotted-Do block indent/un-indent manager - on entering a
// dotted level it emits the block-bypass/entry scaffolding and
// pushes the Exec level; on un-indenting it emits the while-zero
// closers and the longjmp returns. The vendor pointer-out
// family (ExecLevel/ExecName/pd1Last/ExecX) rides the
// CompilerGlobalsExt scalar seats (the DOC twin's holder arrays
// fold to the singletons; the short externs widen explicitly).
// LevCheck is the REAL CompilerMumpsMisc render; epi/EP are
// the real compiler epilogue emitters of this arm.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 81/56
// hit-adapt (the CompilerState carriers -> CompilerGlobalsExt
// scalars - ExecLevel/ExecName/ExecX/DoRetX Short, DoRet/
// ExecStack/ExecSym ShortArray, pd1Last Short); row 54
// hit-reuse (cmOutZb emission fold).
// Vendor quirks kept: the "preceeding" typo byte-identical;
// the ExecStack[(*ExecX)++]=(*ExecName)++ double
// post-increment split into explicit steps (values identical,
// ledgered); the un-indent Do_Block_Bypass emission passes
// ExecStack[*ExecX] TWICE but consumes one percent-d (the
// extra argument is a vendor fossil, ledgered).
// Dafny: EXEMPT (C-text emission dispatcher; journal row).
internal fun doty(j: Int): Int {
    val g = CompilerGlobalsExt
    if (g.ExecLevel == (j - 1).toShort()) { // indenting

        if (LevCheck(g.ExecName, g.DoRetX, g.DoRet) != 0) {
            System.out.print("\n*** Indentation without preceeding Do\n")
            g.pd1Last = g.pd1cur
            return 99
        }

        cmOutZb(
            "\tgoto Do_Block_Bypass" + g.ExecName +
            "; // C3551 bypass indented group\n"
        )
        cmOutZb("\n//-------------------------------------\n")
        cmOutZb("Do_Block_Entry" + g.ExecName + ":; // Enter Do Block\n")
        cmOutZb("-------------------------------------\n\n")

        // ExecStack[(*ExecX)++] = (*ExecName)++;  (split, see header)
        g.ExecStack[g.ExecX.toInt()] = g.ExecName
        g.ExecX = (g.ExecX + 1).toShort()
        g.ExecName = (g.ExecName + 1).toShort()

        cmOutZb("do { /* dotted indent entry */\n")
        g.ExecLevel = j.toShort()

    } else if (g.ExecLevel > j) { // un-indenting

        while (g.ExecLevel > j) {
            cmOutZb(
                "\t} while (0); /* dotted un-indent " +
                (g.ExecX - 1) + " */\n"
            )
            if (g.ExecSym[g.ExecX.toInt()].toInt() != 0) {
                g.ExecSym[g.ExecX.toInt()] = 0
            }

            g.ExecX = (g.ExecX - 1).toShort()
            cmOutZb(
                "\tlongjmp(Efor" + g.ExecStack[g.ExecX.toInt()] +
                "J,99); /* return */\n"
            )
            // vendor passes ExecStack[*ExecX] twice, consumes once
            cmOutZb(
                "\n\tDo_Block_Bypass" + g.ExecStack[g.ExecX.toInt()] +
                ": ; // D3607 \n"
            )

            g.ExecLevel = (g.ExecLevel - 1).toShort()
        }

        g.ExecLevel = j.toShort()
    }

    return 0
}

// void copyright_notice(FILE *) - compiler-copyright-notice.c.
// Owner: compiler-copyright-notice.c::copyright_notice (roster
// 48 in the R4 roster, units row 47).
//
// R4 stub-completion (2026-11-28, R4 tranche 2, roster row 48):
// compiler-copyright-notice.c::copyright_notice (36 LOC; the
// DOC twin CopyrightNotice.kt): the generated-code banner -
// the compiler id line, the ctime timestamp, the O'Kane
// attribution block, the LGPL notice, byte-identical text.
// The FILE* seat rides the Writer edge (h001); the Sysout
// macro folds to the local helper (h002). The ctime fold is
// the asctime layout with locale-fixed English month/day
// names, UTC clock, documented divergence per the DOC twin.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 81/56
// hit-adapt (the FILE* -> Writer edge); row 54 hit-reuse (the
// Writer emission folds).
// Vendor quirks kept: every banner line byte-identical
// including the double-space before the newline of the
// attribution line and the hyphen run of the final rule.
// Dafny: EXEMPT (banner emission; journal row).
internal fun copyright_notice(out: java.io.Writer) {
    fun Sysout(x: String) {
        try {
            out.write(x)
        } catch (e: java.io.IOException) {
            // vendor ignores the fprintf return (failure is silent)
        }
    }

    Sysout("// ==============================================================\n")
    Sysout("//#* This module generated by Mumps Compiler\n")
    out.write("//#* " + ctimeCm(System.currentTimeMillis()))
    Sysout("//#* Portions of this code are part of the Mumps Compiler\n")
    Sysout("//#* \n")
    Sysout("//#* Copyright (C) 2000, 2001, 2002, 2003, 2004, 2005, \n")
    Sysout("//#* 2010, 2017, 2020, 2022, 2024 by Kevin C. O'Kane  \n")
    Sysout("//#* \n")
    Sysout("//#* Kevin C. O'Kane, Ph.D.\n")
    Sysout("//#* Professor Emeritus\n")
    Sysout("//#* Computer Science Department\n")
    Sysout("//#* University of Northern Iowa\n")
    Sysout("//#* Cedar Falls, IA 50614-0507\n")
    Sysout("//#* kc.okane@gmail.com\n")
    Sysout("//#* okane@uni.edu\n")
    Sysout("//#* https://threadsafebooks.com\n")
    Sysout("//#* https://www.cs.uni.edu/~okane\n")
    Sysout("//#* -----------------------------------\n")
    Sysout("//#* \n")
    Sysout("//#* Consult individual modules for copyright details\n")
    Sysout("//#* The runtime libraries are covered by the following license:\n")
    Sysout("//#*  \n")
    Sysout("//#* This library is free software; you can redistribute it and/or\n")
    Sysout("//#* modify it under the terms of the GNU Lesser General Public\n")
    Sysout("//#* License as published by the Free Software Foundation; either\n")
    Sysout("//#* version 2.1 of the License, or (at your option) any later version.\n")
    Sysout("//#* \n")
    Sysout("//#* This library is distributed in the hope that it will be useful,\n")
    Sysout("//#* but WITHOUT ANY WARRANTY; without even the implied warranty of\n")
    Sysout("//#* MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU\n")
    Sysout("//#* Lesser General Public License for more details.\n")
    Sysout("//#* \n")
    Sysout("//#* You should have received a copy of the GNU Lesser General Public\n")
    Sysout("//#* License along with this library; if not, write to the Free Software\n")
    Sysout("//#* Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA\n")
    Sysout("//#* \n")
    Sysout("//#* This code is unverified - use at your own risk \n")
    Sysout("//#*==============================================================\n")
    Sysout("\n")
}

// int abrtx() - compiler-abrtx.c. Owner: compiler-abrtx.c::abrtx
// (roster 15 in the R4 roster, units row 18).
//
// R4 stub-completion (2026-11-28, R4 tranche 2, roster row 15):
// compiler-abrtx.c::abrtx (60 LOC; the DOC twin Abrtx.kt):
// the compiler epilogue - warns when neither Zmain nor
// Zfunction was seen, runs the epi/EP emitters, closes Out,
// re-reads the intermediate output, splices INCLUDE files into
// the final .cpp, removes the intermediate .m file and prints
// the line counts. epi/EP are the REAL renders of this arm
// (CompilerEpi/CompilerMumpsMisc); MAIN_flg/FCN_flg/F_flg/
// ExitCode/pid/output_file/lines ride CompilerGlobalsExt.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 81/56
// hit-adapt (the FILE* Out Writer edge, the drop-last-2
// name-surgery fold over the String seat); row 54 hit-reuse
// (the Reader/Writer splice per the DOC twin h001 divergence).
// Vendor quirks kept: the vendor reassigns Out as a read
// handle for the splice pass - the typed Writer carrier cannot
// hold a Reader, so the splice reads through a local Reader on
// the same file (h001, ledgered); fgets/println newline
// semantics per the DOC twin; abort() renders as a thrown
// RuntimeException after the vendor message; Remove maps to
// File.delete (return unread, likewise here).
// Dafny: EXEMPT (epilogue dispatcher; journal row).
internal fun abrtx(): Int {
    val g = CompilerGlobalsExt
    if (g.MAIN_flg == 0.toShort() && g.FCN_flg == 0.toShort()) {
        System.out.print("\n*** Warning: No Mumps Zmain or Zfunction\n")
        g.ExitCode = 0
    }

    if (g.MAIN_flg != 0.toShort()) {
        epi(g.ExecName, g.pid)
        g.MAIN_flg = 0
    } else {
        if (g.FCN_flg != 0.toShort()) {
            EP(1, g.ExecName, g.pid)
            g.F_flg = 0
            g.FCN_flg = 0
        } else {
            // vendor empty else branch, kept
        }
    }

    var i = 0
    g.Out?.close()
    CompilerOutState.out = java.io.PrintWriter(java.io.Writer.nullWriter())
    System.out.print((g.lines - 1).toString() + " lines of Mumps;\n")

    // h001 divergence: the vendor reassigns Out as a read handle;
    // the splice pass reads the same file through a local Reader.
    val outReader = java.io.BufferedReader(java.io.FileReader(
        cStringOf(g.output_file)))
    val cppFile = cStringOf(g.output_file).dropLast(2) + ".cpp"
    val finalW = java.io.PrintWriter(java.io.FileWriter(cppFile))
    val momFile = java.io.File(cStringOf(g.output_file))
    if (!momFile.exists()) {
        System.out.print("Unable to open " + cStringOf(g.output_file) +
            ". Check protections.\n")
        throw RuntimeException("abrtx: unable to open " +
            cStringOf(g.output_file))
    }

    while (true) {
        val tmp2 = outReader.readLine() ?: break
        i++
        if (tmp2.startsWith("INCLUDE")) {
            val incl = java.io.File(tmp2.substring(8))
            if (incl.exists()) {
                val r = java.io.BufferedReader(java.io.FileReader(incl))
                while (true) {
                    val incLine: String? = r.readLine()
                    if (incLine == null) break
                    i++
                    finalW.println(incLine)
                }
                r.close()
                incl.delete()
            }
            continue
        }
        finalW.println(tmp2)
    }

    outReader.close()
    finalW.close()

    val mFile = cStringOf(g.output_file).dropLast(2) + ".m"
    java.io.File(mFile).delete()
    System.out.print(i.toString() + " lines of C++ generated\n")

    return g.ExitCode.toInt()
}

// void errmod_(int msgnbr) - compiler-sys1.c:67 (109 LOC; the
// DOC twin Errmod.kt).
//
// R4 stub-completion (2026-11-28, R4 tranche 4, roster row 70):
// compiler-sys1.c::errmod_ (109 LOC; the DOC twin Errmod.kt):
// the compiler error-message catalog. The switch arms are
// the vendor strings verbatim INCLUDING the quirks: cases 20
// and 21 print the literal strings "21" and "22" (the
// off-by-one legacy, kept); case 26 carries the
// \u0024Order name and case 32 the \u0024text name (raw
// dollar bytes render via the unicode escape, same runtime
// bytes); the main banner prints msgnbr - 1 (kept
// verbatim); the vendor default prints ONLY the number
// with the empty message and the UNEVALUATED extra printf
// argument (printf ignores extra args; kept in the same
// shape). The msg[80] buffer folds into the when result
// String (h007 scan-only buffer). printf maps to
// System.out per h001 (the compiler-side prints do not
// ride the out_file Writers; the Prnterr precedent).
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows
// hit-reuse: h001 (console print), h007 (scan-only buffer
// fold), h009 (the %d/%s banners, Locale.US digit shape);
// hit-adapt: h015 (the trailing underscore of errmod_ is
// the vendor FORTRAN-style name, kept verbatim), h017
// (errmod_ keeps the vendor name; msgnbr kept).
// Dafny: EXEMPT (pure print catalog; journal row).
internal fun errmod_(msgnbr: Int) {
    val msg: String = when (msgnbr - 1) {
        0 -> "multiple operators"
        1 -> "unmatched quotes"
        2 -> "global not found"
        3 -> "expecting comma"
        4 -> "argument not permitted"
        5 -> "post-conditional error"
        6 -> "invalid quote"
        7 -> "label or file not found"
        8 -> "too many/few fcn args"
        9 -> "invalid nbr"
        10 -> "missing operator"
        11 -> "unrecognized operator"
        12 -> "keyword"
        13 -> "argument list"
        14 -> "divide by zero"
        15 -> "invalid expression"
        16 -> "variable not found"
        17 -> "invalid reference"
        18 -> "logical space exceeded"
        19 -> "I/O Error"
        20 -> "21"
        21 -> "22"
        22 -> "symbol table full"
        23 -> "function argument error"
        24 -> "global not permitted"
        25 -> "file error"
        26 -> "Next/\u0024Order error"
        27 -> "28"
        28 -> "break> at line:"
        29 -> "function not found"
        30 -> "program space exceeded"
        31 -> "stack overflow"
        32 -> "\u0024text() not permitted in the compiler"
        else -> {
            // vendor default: printf("\n*** %d ", msgnbr, msg) -
            // the empty message and the IGNORED extra argument
            System.out.print(
                String.format(java.util.Locale.US, "\n*** %d ", msgnbr)
            )
            return
        }
    }
    System.out.print(
        String.format(java.util.Locale.US, "\n*** %d %s", msgnbr - 1, msg)
    )
}

// int main(int argc, char *argv[]) - compiler-mumps.c:2
internal fun compilerMain(argc: Int, argv: Array<String>): Int {
    val g = CompilerGlobalsExt
    var returnCode: Int

    g.symlen = PS.toShort()
    g.TextStart = null
    writeC(g.FunctionName, "")
    g.pid = ProcessHandle.current().pid()

    System.out.print("The Mumps Compiler\n")

    if (argc == 2 && argv[1] == "-v") return 99

    if (argc == 1) {
        System.out.print("*** \u0007 Name of program to compile must be given\n\n")
        g.ExitCode = 99
        return 99
    }

    if (argc == 3) {
        if (argv[1] == "-SUB") {
            g.SubFlag = 1
        } else {
            System.out.print("*** Unrecognized option: " + argv[1] + "\n\n")
            g.ExitCode = 99
            return 99
        }
    }

    // for (i = strlen(argv[argc-1]); i >= 0 && argv[argc-1][i]
    // != '.'; i--);  - the extension dot scan
    var di = argv[argc - 1].length // C reads the NUL at [len] first
    while (di >= 0 && !(di < argv[argc - 1].length && argv[argc - 1][di] == '.')) di--

    if (di < 0) {
        // vendor copies argv[1] here, not argv[argc-1] (bug kept)
        writeC(g.tmp2G, argv[1])
    } else {
        writeC(g.tmp2G, argv[argc - 1].substring(0, di))
    }

    strcatC(g.tmp2G, ".m")

    g.Out = java.io.FileWriter(cStringOf(g.tmp2G))
    CompilerOutState.out = g.Out!!

    writeC(g.output_file, cStringOf(g.tmp2G))

    val inPush = java.io.PushbackReader(java.io.FileReader(argv[argc - 1]))
    g.inFile = inPush

    System.out.print("Translating " + argv[argc - 1] + " to C++:\n")

    copyright_notice(g.Out!!)

    // Check for leading #define symbols to be included first
    run {
        val str = CharArray(512)
        while (true) {
            val ci = inPush.read()
            if (ci != '+'.code) {
                inPush.unread(ci)
                break
            }
            if (!fgetsC(str, 0, 512)) {
                System.out.print("Unexpected end of file\n")
                g.ExitCode = 99
                return abrtx() // goto abrtx;
            }
            cmOutZb(cStringOf(str) + "\n")
        }
    }

    // Write Include, Defines and Global Defs to Output File
    sysoutCm("#undef _MDH_\n")
    sysoutCm("#include <stdio.h>\n")
    sysoutCm("#include <string.h>\n")
    sysoutCm("#include <stdlib.h>\n")
    sysoutCm("#include <setjmp.h>\n")
    sysoutCm("#include <unistd.h>\n")
    sysoutCm("#include <signal.h>\n")
    sysoutCm("#include <sys/time.h>\n")
    sysoutCm("#include <mumpsc/inline.h>\n")
    sysoutCm("#include <mumpsc/defines.h>\n")
    sysoutCm("#include <mumpsc/strmax.h>\n")
    sysoutCm("#include <mumpsc/libmpscpp.h>\n")
    sysoutCm("#include <mumpsc/sym.h>\n")
    sysoutCm("#include <mumpsc/builtin.h>\n")
    sysoutCm("#include <mumpsc/compiler.h>\n")
    sysoutCm("#define FORPARM STR_MAX  /* Size of For loop parameter */\n")
    sysoutCm("#define CSTR (char *)\n")
    sysoutCm("#define UNS unsigned char *\n")
    sysoutCm("#define uns unsigned char *\n")
    sysoutCm("#define CCHR const char *\n")
    sysoutCm("#include <mumpsc/keyfix.h>\n")
    sysoutCm("#include <mumpsc/globalOrder.h>\n")

    if (g.SubFlag.toInt() != 0) sysoutCm("#define SUB\n")

    sysoutCm("#include <mumpsc/stateVector.h>\n")
    sysoutCm("int (*__label_lookup)(char *);\n")
    sysoutCm("const char * (*__text_function)(int);\n")

    sysoutCm("void fcn(MSV *);\n")
    cmOutZb("void zfcn(unsigned char *, unsigned char *, struct MSV *); /* z functions */\n")

    cmOutZb("char * sym_(int, unsigned char *, unsigned char *, struct MSV *); /* symbol table */\n")

    cmOutZb("char * makeLock(char *, char *, char *, char, char *); /* global array lock service */\n")
    cmOutZb("char * cleanLocks(char *); /* global array lock service */\n")
    cmOutZb("char * releaseLock(char *, char *, char *); /* global array lock service */\n")
    cmOutZb("char * eraseLocks(char *); /* global array lock service */\n")
    cmOutZb("void add(const char *a,const char *b,char *c); /* math function */\n")
    cmOutZb("void sub(const char *a,const char *b,char *c); /* math function */\n")
    cmOutZb("void mult(const char *a,const char *b,char *c); /* math function */\n")
    cmOutZb("void divx(const char *a,const char *b,char *c); /* math function */\n")
    cmOutZb("void divi(const char *a,const char *b,char *c); /* math function */\n")
    cmOutZb("void _fnumber(unsigned char *,unsigned char *,\n")
    cmOutZb("       unsigned char *,unsigned char *, MSV *); /* math function */\n")
    cmOutZb("int DBSem = 0; /* deadlock prevention */\n")
    cmOutZb("int pm (unsigned char [], const unsigned char pattern[], struct MSV * svPtr); /* pattern match */\n")

    // functions
    sysoutCm("\nstatic inline int floatstring(const char * p) { \n")
    sysoutCm(" int f=0;  \n")
    sysoutCm(" for (; *p!=0; p++) {  \n")
    sysoutCm("\t if (    isdigit(*p) || \n")
    sysoutCm("\t \t*p == '-' ||  \n")
    sysoutCm("\t\t*p == '+' ) continue;  \n")
    sysoutCm(" \tif (    *p=='.' ||  \n")
    sysoutCm("\t\ttolower(*p)=='e' ) { \n")
    sysoutCm("\t\tf=1;  \n")
    sysoutCm("\t\tcontinue;  \n")
    sysoutCm("\t\t} \n")
    sysoutCm(" return 0; \n")
    sysoutCm(" }  \n")
    sysoutCm(" return f;  \n")
    sysoutCm(" } \n ")

    sysoutCm("\ninline int numcomp2(unsigned char *aa) { \n")
    sysoutCm(" if (floatstring((char *) aa)) return (atof( (char *) aa) != 0.0);  \n")
    sysoutCm(" return atoi((char *) aa);  \n")
    sysoutCm(" }\n")

    sysoutCm("\ninline char * strxcat(char * a, char *b)  \n")
    sysoutCm("{ while (*a) a++; while( (*(a) = *(b)) ) { a++; b++; } return a; }\n")

    sysoutCm("\ninline char * strcatz(char * out, char *in)  \n")
    sysoutCm("{ while (*out) out++; while (*(out) = *(in)) { out++; in++; } *(out++) = '\u0001';  \n")
    sysoutCm("*out = 0; return (char *) out; } \n\n")

    cmOutZb("void SyncClock() {\n")
    cmOutZb("    DBSem = 1;\n")
    cmOutZb("    }\n\n")

    cmOutZb("unsigned int set_alarm (unsigned int seconds) {\n")
    cmOutZb("    struct itimerval old, xnew;\n")
    cmOutZb("    xnew.it_interval.tv_usec = 0;\n")
    cmOutZb("    xnew.it_interval.tv_sec = 0 ; // interval between alarms\n")
    cmOutZb("    xnew.it_value.tv_usec = 0;\n")
    cmOutZb("    xnew.it_value.tv_sec = (long int) 0;\n")
    cmOutZb("    if (setitimer (ITIMER_REAL, &xnew, &old) < 0)\n")
    cmOutZb("        return 0;\n")
    cmOutZb("    else\n")
    cmOutZb("        return old.it_value.tv_sec;\n")
    cmOutZb("    }\n\n")

    linepad(cmOutZb("#include <mumpsc/global.h>"), "Global array definitions")

    linepad(0, "Interface to Mglobal():")
    linepad(0, "g = command")
    linepad(0, "key = key sought or stored")
    linepad(0, "bd = value returned or stored")
    linepad(0, "svPtr = address of state vector")

    sysoutCm("#ifndef SUB\n")
    linepad(cmOutZb("#include <mumpsc/fcns.h>"), "System support functions")
    linepad(cmOutZb("#include <mumpsc/sysfunc.h>"), "Many common global variables")
    sysoutCm("#endif\n")

    // Compiler Start
    g.pd1cur = 1
    g.symlen = PS.toShort()
    g.t0pxG = 0
    g.t2G = 0
    g.cmdx = 0
    g.setpiece = 0
    g.forxmax = 0
    g.forx = 0
    g.forxFLG = 0
    g.forLine = 0
    g.pd1Last = 0
    g.ExecLevel = 0
    g.SymIncrFlg = 0
    g.ArgMax = 0
    g.IF_flg_max = 0
    g.cvarx = 0

    for (fbi in 0 until FBMAX) g.ForBlocks[fbi] = -1

    var pc = L_NEXT_LINE
    var xpx: Long = 0
    var p2px = 0
    var icmnd = ' '
    var n = 0
    var cntnueEntry = false

    machine@ while (true) {
        when (pc) {

        L_NEXT_LINE -> {
            g.EmitLabel = 0
            g.iiitmp = 0 // new temp pool for each line
            g.forLine = 0
            g.CatchFlg = 0

            writeStr(g.pd1, 1, "") // array content begins at 1, not 0

            if (!fgetsC(g.pd1, 1, 512)) { // input line
                g.pd1cur = 9999
                g.pd1len = 1
                writeStr(g.pd1, 1, "")
            } else {
                g.pd1cur = 1 // start
                g.pd1len = 2048
            }

            // the two <32 strips land on the LAST character
            var sl = pd1Str(1).length
            if (g.pd1[sl] < ' ') g.pd1[sl] = NUL_CM // <cr>
            sl = pd1Str(1).length
            if (g.pd1[sl] < ' ') g.pd1[sl] = NUL_CM // <lf>

            var ti = 1
            while (g.pd1[ti] != NUL_CM && ti < 512) {
                if (g.pd1[ti] == '\t') g.pd1[ti] = ' ' // tabs to blanks
                ti++
            }

            g.lines++

            while (g.IF_flg > 0) { // closing braces
                cmOutZb("\t}\n")
                g.IF_flg--
            }

            if (g.pd1cur.toInt() > g.pd1len.toInt()) {
                if (g.ExecLevel.toInt() > 0) {
                    while (g.ExecLevel > 0) {
                        cmOutZb("\t} while (0);   // dotted un-indent " + (g.ExecX.toInt() - 1) + "\n")
                        g.ExecX--
                        cmOutZb("\tlongjmp(Efor" + g.ExecStack[g.ExecX.toInt()] + "J,99);    // return \n")
                        cmOutZb("\nDo_Block_Bypass" + g.ExecStack[g.ExecX.toInt()] + ": ; //A541 \n")
                        g.ExecLevel--
                    }
                    g.ExecLevel = 0
                }
                return abrtx() // abrt_exit
            }

            if (g.pd1[g.pd1cur.toInt()] == NUL_CM) {
                g.pd1cur++
                pc = L_NEXT_LINE
                continue@machine
            }

            writeC(g.cur_line, pd1Str(g.pd1cur.toInt())) // copy next program line

            // inline C code - emit as is
            if (g.pd1[g.pd1cur.toInt()] == '%' || g.pd1[g.pd1cur.toInt()] == '+') {
                cmOutZb("\n//--------------\n")
                cmOutZb("//       Inline\n")
                cmOutZb("\n//--------------\n\n")

                cmOutZb(pd1Str(g.pd1cur.toInt() + 1) + "\n")
                while (g.pd1[g.pd1cur.toInt()] != NUL_CM) g.pd1cur++
                g.pd1cur++
                pc = L_NEXT_LINE
                continue@machine
            }

            if (g.pd1[g.pd1cur.toInt()] == '#' ||
                (g.pd1[g.pd1cur.toInt()] == '/' && g.pd1[g.pd1cur.toInt() + 1] == '/')
            ) { // comment
                if (g.pd1[g.pd1cur.toInt()] == '/') g.pd1cur++
                cmOutZb("\n// " + pd1Str(g.pd1cur.toInt() + 1) + "\n")
                g.pd1cur++
                while (g.pd1[g.pd1cur.toInt()] != NUL_CM) g.pd1cur++
                g.pd1cur++

                // the vendor if (!MAIN_flg && 0) main-emission
                // block here is dead (h013, dropped)

                pc = L_NEXT_LINE
                continue@machine
            }

            // ---- label field scan ----
            var li = g.pd1cur.toInt()
            // (the vendor two-scan TAB probe before the pd1cur=i
            // restore is overwritten dead code - h013, dropped)
            g.pd1cur = li.toShort()

            if (g.pd1[g.pd1cur.toInt()] != TAB_CM) {
                while (g.pd1[g.pd1cur.toInt()] != TAB_CM && g.pd1[g.pd1cur.toInt()] != NUL_CM) {
                    if (g.pd1[g.pd1cur.toInt()] == '(') {
                        while (g.pd1[g.pd1cur.toInt()] != ')' && g.pd1[g.pd1cur.toInt()] != NUL_CM) {
                            g.pd1cur++
                        }
                    }
                    g.pd1cur++
                }
                g.pd1[g.pd1cur.toInt()] = NUL_CM

                run {
                    var lflg = 1
                    var ii: Int
                    var jj: Int
                    var k: Int
                    var kk = 0
                    n = 0
                    var thistime = 0

                    if (g.pd1[li] == '^' && g.pd1[li + 1] == '^') { // function start
                        li += 2
                        g.F_flg = 1
                        if (g.MAIN_flg.toInt() != 0) EP(0, g.ExecName, g.pid) // entry point router
                        if (g.FCN_flg.toInt() != 0) EP(1, g.ExecName, g.pid) // entry point router
                        g.FCN_flg = 1 // am in subfunction
                        thistime = 1
                    } else if (g.pd1[li] == '^' && g.pd1[li + 1] != '^') { // function start
                        li += 1
                        g.F_flg = 1
                        if (g.MAIN_flg.toInt() != 0) EP(0, g.ExecName, g.pid)
                        if (g.FCN_flg.toInt() != 0) EP(1, g.ExecName, g.pid)
                        g.FCN_flg = 1
                        thistime = 1
                    }

                    ii = li
                    while (g.pd1[li] != NUL_CM) {
                        // open paren in label - must be function ep
                        if (g.pd1[li] == '(') {
                            if (lflg != 0) {
                                sysoutCm("\n//=================================================================================\n")
                                cmOutZb("//\tEntry Point " + pd1Str(ii) + " + + + + + + + \n")
                                sysoutCm("\n//=================================================================================\n")
                                lflg = 0 // arguments found
                            }

                            g.pd1[li] = NUL_CM

                            if (g.F_flg == 0 && g.MAIN_flg.toInt() == 0) {
                                System.out.print("*** 92 Missing zmain")
                                return abrt1Cm(92) // Missing_Zmain
                            }

                            if (g.F_flg != 0 && thistime != 0) { // this is a C subfunction
                                var ff = 0
                                g.cvarx = 0
                                writeC(g.FunctionName, pd1Str(ii))

                                cmOutZb("char * " + pd1Str(ii) + "(struct MSV * svPtr, char * offset")

                                if (g.pd1[li + 1] != ')') cmOutZb(",")

                                jj = li + 1
                                while (g.pd1[jj] != NUL_CM) {
                                    // non mumpsc parameter
                                    if (g.pd1[jj] == '+') {
                                        jj++
                                        while (true) {
                                            cmOutZb(g.pd1[jj].toString())
                                            jj++
                                            if (g.pd1[jj] == ',' || g.pd1[jj] == ')') break
                                        }
                                        if (g.pd1[jj] == ')') {
                                            ff = 0
                                        } else {
                                            cmOutZb(",")
                                            jj++
                                            continue
                                        }
                                    } else {
                                        if (isAlphaC(g.pd1[jj])) ff = 1
                                        if ((g.pd1[jj] == ',' || g.pd1[jj] == ')') && ff != 0) {
                                            cmOutZb("const char * _Arg" + kk + g.pd1[jj])
                                            kk++
                                        }
                                    }
                                    // fe1:
                                    if (g.pd1[jj] == ')') {
                                        if (ff == 0) cmOutZb(") ")
                                        cmOutZb("{\n\n")
                                        fcninit(g.output_file, g.pid)
                                        break
                                    }
                                    jj++
                                }

                                cmOutZb("__label_lookup=" + cStringOf(g.FunctionName) + "_label_lookup; \n")
                                cmOutZb("__text_function=" + cStringOf(g.FunctionName) + "_text_function; \n\n")

                                cmOutZb("try { // try001 \n ")

                                sysoutCm("svPtr->_SymPush++; \n")
                                sysoutCm("_SymPush++; \n")
                                sysoutCm("svPtr->start[svPtr->_Sym]=NULL; \n")
                                g.SymIncrFlg = 1
                                cmOutZb("if (svPtr->_Sym > SYM_MAX) ")
                                cmOutZb("ErrorMessage(\"Too many function calls\",svPtr->LineNumber); \n")
                                cmOutZb("_doStackN[_doStx-1] = 1; // flag to restore namespace\n")
                                sysoutCm("\tif (svPtr->Rargsx) { // EP1005\n")
                                sysoutCm("\t\tfor (_i = 0; _i < svPtr->Rargsx; _i++) strcpy(_Refs[_i], svPtr->Rargs[_i]); \n")
                                sysoutCm("\t\t_Refsx = svPtr->Rargsx; \n")
                                sysoutCm("\t\t} \n")
                            } else {
                                if (!isAlnumC(g.pd1[ii])) {
                                    System.out.print("*** Labels must begin with and alphabetic character")
                                    return abrt1Cm(22) // lab_err
                                }
                                if (isDigitC(g.pd1[ii])) cmOutZb("_")
                                cmOutZb(pd1Str(ii) + ": \n") // source code Label
                                sysoutCm("svPtr->start[svPtr->_Sym] = NULL; \n")
                                g.SymIncrFlg = 1
                                sysoutCm("_SymPush++; \n")
                                cmOutZb("if (svPtr->_Sym > SYM_MAX) ")
                                cmOutZb("ErrorMessage(\"Too many function calls\",svPtr->LineNumber); \n")
                                cmOutZb("_doStackN[_doStx-1]=1; // flag to restore namespace \n")
                            }

                            g.pd1[li] = '('
                            jj = li + 1
                            while (g.pd1[jj] != NUL_CM) {
                                if (g.pd1[jj] == '+') {
                                    while (true) {
                                        if (g.pd1[jj] == ',' || g.pd1[jj] == ')') break
                                        jj++
                                    }
                                    if (g.pd1[jj] == ')') {
                                        jj++
                                        break
                                    }
                                    li = jj
                                    jj++
                                    continue
                                }
                                if (g.pd1[jj] == ',' || g.pd1[jj] == ')') {
                                    k = g.pd1[jj].code
                                    g.pd1[jj] = NUL_CM
                                    if (pd1Str(li + 1).isEmpty()) break

                                    if (g.F_flg != 0) {
                                        // C function
                                        cmOutZb(
                                            "\tif (_Arg" + n + "!=NULL) \n\t\t" +
                                                "sym_(100, (UNS) \"" + pd1Str(li + 1) + "\", (UNS) _Arg" + n + ", svPtr);" +
                                                " // Store Arguments EP1001\n",
                                        )
                                        cmOutZb(
                                            "\tstrcpy (svPtr->RefParm[" + n + "], \"" + pd1Str(li + 1) + "\" ); // EP1002\n",
                                        )
                                    } else {
                                        cmOutZb(
                                            "\tif (__Arg" + n + "!=NULL) sym_(100, (UNS) \"" + pd1Str(li + 1) + "\", (UNS) " +
                                                "__Arg" + n + ",svPtr); // Store Arguments EP1003 \n",
                                        )
                                        cmOutZb(
                                            "\tstrcpy (svPtr->RefParm[" + n + "], \"" + pd1Str(li + 1) + "\" ); // EP1004 \n",
                                        )
                                    }

                                    n++
                                    if (n > g.ArgMax.toInt()) g.ArgMax = n.toShort()
                                    g.pd1[jj] = k.toChar()
                                    if (k == ')'.code) break
                                    li = jj
                                }
                                jj++
                            }

                            if (g.F_flg != 0 && thistime != 0) {
                                cmOutZb("\tgoto _eps;  // entry point label router \n")
                                cmOutZb("_fcn: \n")
                            }
                        }
                        li++
                    }

                    if (lflg == 0 && g.F_flg == 0) {
                        cmOutZb(
                            "\tif (_ArgCount < " + n + ") ErrorMessage(\"Bad argument count\", svPtr->LineNumber); \n",
                        )
                    }

                    if (lflg != 0) {
                        var si = ii
                        while (g.pd1[si] != NUL_CM) {
                            if (g.pd1[si] != ' ') { // label
                                g.EmitLabel = 1

                                if (!isAlnumC(g.pd1[ii])) {
                                    System.out.print("*** Labels must begin with and alphabetic character")
                                    return abrt1Cm(22) // lab_err
                                }

                                val nm = (if (isDigitC(g.pd1[ii])) "_" else "") + pd1Str(ii)
                                if (g.LabelsStart == null) { // linked list setup
                                    g.LabelsStart = Txt(nm, g.lines, null)
                                } else { // existing linked list
                                    g.p1 = Txt(nm, g.lines, g.LabelsStart)
                                    g.LabelsStart = g.p1
                                }
                                break
                            }
                            si++
                        }
                    }

                    g.pd1[g.pd1cur.toInt()] = TAB_CM // replace
                }
            }

            while (g.pd1[g.pd1cur.toInt()] == TAB_CM) g.pd1cur++

            // Doty Indents
            if (g.pd1[g.pd1cur.toInt()] == '.') {
                var dj = 0
                var dscan = g.pd1cur.toInt()
                while (g.pd1[dscan] == '.' || g.pd1[dscan] == ' ') {
                    if (g.pd1[dscan] == '.') dj++ // how many levels?
                    dscan++
                }

                if (dj > 10) {
                    System.out.print("*** Too many block indents\n")
                    return abrt1Cm(99) // abrt1 via ernbr=99
                }

                if (dj > g.ExecLevel.toInt() + 1) { // skipped a level
                    System.out.print("*** Code level skip\n")
                    return abrt1Cm(99)
                }

                // ExecLevel set to j in function
                returnCode = doty(dj)
                if (returnCode != 0) {
                    // the vendor ernbr = doty(...) assignment quirk
                    return abrt1Cm(returnCode)
                }

                g.pd1cur = dscan.toShort()
            } else if (g.ExecLevel.toInt() > 0) {
                while (g.ExecLevel > 0) {
                    cmOutZb("\t} while(0); // dotted un-indent " + (g.ExecX.toInt() - 1) + " \n")
                    g.ExecX--
                    cmOutZb("\tlongjmp(Efor" + g.ExecStack[g.ExecX.toInt()] + "J,99); // return \n")
                    cmOutZb("\nDo_Block_Bypass" + g.ExecStack[g.ExecX.toInt()] + ": ; //B848 \n\n")
                    g.ExecLevel--
                }
                g.ExecLevel = 0
            }

            if (g.ExecLevel.toInt() == 0) g.forxFLG = 0

            g.xpxG = 1

            // copy source line to xd
            g.pd1Last = g.pd1cur

            var xj = 1
            while (true) {
                g.xdG[xj] = g.pd1[g.pd1cur.toInt()]
                g.pd1cur++
                val done = g.xdG[xj] == NUL_CM
                xj++
                if (done) break
            }

            sysoutCm("\n//================================================================================= \n")

            if ((g.MAIN_flg.toInt() != 0 || g.FCN_flg.toInt() != 0) && g.TryFlg == 0) {
                cmOutZb("svPtr->LineNumber=" + g.lines + "; // " + cStringOf(g.cur_line) + " \n")
            } else {
                cmOutZb("// " + cStringOf(g.cur_line) + " \n")
            }

            sysoutCm("//================================================================================= \n")

            // write the label
            if (g.EmitLabel.toInt() != 0) {
                if (g.ExecLevel.toInt() > 0) {
                    System.out.print("*** 125 Label not allowed in block")
                    return abrt1Cm(125) // label_in_block
                }
                cmOutZb("\n" + (g.LabelsStart?.name ?: "") + ": \n")
                g.EmitLabel = 0
            }

            g.xdG[xj] = NUL_CM

            pc = L_NEXT_CMND
            continue@machine
        }

        L_NEXT_CMND -> {
            if (g.IF_flg > g.IF_flg_max) g.IF_flg_max = g.IF_flg

            xpx = g.xpxG

            while (true) {
                if (xpx >= 1024 || g.xdG[xpx.toInt()] == NUL_CM) {
                    // the order of these tests is important
                    if (g.IF_flg > 0) {
                        var ei = g.IF_flg
                        while (ei > 0) {
                            cmOutZb("\t} ")
                            if (g.ForBlocks[ei] >= 0) {
                                cmOutZb(
                                    "while (0); longjmp(for" + g.ForBlocks[ei] + "J, _i); " +
                                        "// FOR loop " + ei + " close \n",
                                )
                                if (g.Blocks[ei].toInt() == CMD_FOR.code) {
                                    cmOutZb("\nFor" + g.ForBlocks[ei] + "Exit: ; // exit for loop \n\n")
                                }
                                g.ForBlocks[ei] = -1
                            } else {
                                cmOutZb("\n")
                            }
                            ei--
                        }
                        g.IF_flg = 0
                    }

                    if (g.TryFlg != 0) {
                        cmOutZb("\t} \n")
                        g.TryFlg = 1 // the vendor self-assignment quirk kept
                    }

                    if (g.CatchFlg != 0) {
                        cmOutZb("\t} \n")
                        g.CatchFlg = 0
                    }

                    pc = L_NEXT_LINE
                    continue@machine
                }

                if (g.xdG[xpx.toInt()] != ' ' && g.xdG[xpx.toInt()] != '\t') break

                xpx++
            }

            g.xpxG = xpx

            p2px = xpx.toInt()
            g.p2px = p2px.toShort()
            g.t2G = 0
            g.t0pxG = 0
            g.JOB_flg = 0
            g.POST_flg = 0

            if (xdStr(xpx.toInt()).startsWith("//")) {
                xpx = 9999
                g.xpxG = xpx
                pc = L_NEXT_CMND
                continue@machine // c++ style comment found
            }

            icmnd = toLowerC(g.xdG[xpx.toInt()])
            g.icmnd = icmnd.code.toShort()

            // check command word
            run {
                val word = CharArray(25)
                var wx = 1
                var wflg = 1
                g.MergeFlg = 0
                word[0] = icmnd

                var wscan = xpx.toInt()
                while (true) {
                    wscan++
                    if (wscan >= g.xdG.size || !isAlphaC(g.xdG[wscan])) break
                    if (wx < word.size - 1) {
                        word[wx] = toLowerC(g.xdG[wscan])
                        wx++
                    }
                }
                xpx = wscan.toLong()
                g.xpxG = xpx
                word[wx] = NUL_CM

                val wstr = cStringOf(word)
                for (cidx in CM_CTABLE.indices) {
                    if (CM_CTABLE[cidx].isEmpty()) break
                    if (wstr == CM_CTABLE[cidx]) {
                        wflg = 0
                        break
                    }
                }

                if (icmnd == CMD_CMMNT) {
                    pc = L_PSTRTN
                    return@run
                }

                if (wflg != 0) {
                    System.out.print("*** Warning, possible command spelling error: " + wstr + " ")
                    System.out.print("in or near line " + g.lines + "\n")
                    System.out.print("*** " + pd1Str(g.pd1Last.toInt()) + "\n")
                }
            }

            if (pc != L_PSTRTN) {
                if (g.xdG[xpx.toInt()] == ':') { // post conditionals
                    xpx++
                    g.xpxG = xpx

                    g.at_flg = atTest(g.xdG, g.pd1, g.lines, xpx.toInt()).toShort()

                    if (g.at_flg.toInt() == 99) return abrtx() // abrt_exit

                    if (g.at_flg.toInt() != 0) {
                        val tmp = CharArray(1024)
                        writeC(tmp, "i ")
                        atCopy(g.at_flg.toInt(), tmp)
                        interpretCm(cStringOf(tmp))
                        xpx = g.at_flg.toLong()
                        g.xpxG = xpx
                        cmOutZb("\tif (svPtr->tpx) { // m853 postconditional \n")
                        g.POST_flg = 1
                    } else {
                        g.ierr = parse_().toShort()
                        if (g.ierr.toInt() != 0) {
                            // parse_err
                            return parseErrCm()
                        }
                        cmOutZb("\tif (atoi( CSTR " + Extract2(pd1Str(g.sdlim.toInt())) + ")) { // m859 postconditional\n")
                        g.POST_flg = 1
                    }
                }
            }

            pc = L_PSTRTN
            continue@machine
        }

        L_PSTRTN -> {
            xpx = g.xpxG
            if (cntnueEntry) {
                cntnueEntry = false // goto cntnue skips the increment
            } else if (g.xdG[xpx.toInt()] != NUL_CM) {
                xpx++
                g.xpxG = xpx
            }

            // the vendor if (0) main-emission block is dead
            // (h013, dropped)

            when (icmnd) {

            CMD_CLSQ -> {
                sysoutCm("\t} /* user close */\n")
                pc = L_NEXT_CMND
                continue@machine
            }

            CMD_OPSQ -> {
                pc = L_NEXT_CMND
                continue@machine
            }

            CMD_TRY -> {
                cmOutZb("try { ")
                g.TryFlg = 1
                if (g.xdG[xpx.toInt()] == ' ' || g.xdG[xpx.toInt()] == NUL_CM) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                var te = xpx.toInt()
                while (g.xdG[te] != ' ' && g.xdG[te] != NUL_CM) te++
                val tj = g.xdG[te]
                g.xdG[te] = NUL_CM
                if (xdStr(xpx.toInt()) == "NoMessages") {
                    cmOutZb("svPtr->NOERR=1; ")
                } else {
                    System.out.print("*** 124 Unknown option in try")
                    return abrt1Cm(124) // try_unknown
                }
                g.xdG[te] = tj
                xpx = te.toLong()
                g.xpxG = xpx
                pc = L_NEXT_CMND
                continue@machine
            }

            CMD_CMMNT -> {
                p2px++
                if (g.xdG[p2px] == ';') {
                    val nm = xdStr(p2px + 1)
                    if (g.TextStart == null) {
                        g.TextStart = Txt(";" + nm, g.lines, null)
                    } else {
                        g.p1 = Txt(";" + nm, g.lines, g.TextStart)
                        g.TextStart = g.p1
                    }
                    pc = L_NEXT_LINE
                    continue@machine
                }
                pc = L_NEXT_LINE
                continue@machine
            }

            CMD_FCN -> {
                // unreachable through the tolower of icmnd
                // (the vendor case 'D' - kept, ledgered, h013)
                System.out.print("*** Not supported\n")
                System.out.print("*** " + cStringOf(g.cur_line) + "\n")
                g.ExitCode = 99
                return abrtx()
            }

            CMD_NEW -> {
                bannerCm("New")
                returnCode = new_code()
                if (returnCode == 0) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                if (returnCode == PARSE_ERROR) return parseErrCm()
                if (returnCode == ARG_LIST_ERROR) return argListErrCm()
                if (returnCode == NO_GLOBAL_PERMITTED) return noGblPermittedCm()
                if (returnCode == MEM_ERROR) {
                    System.out.print("\n*** 19 Out of memory")
                    return abrt1Cm(19) // mem_err
                }
                if (returnCode == TOO_MANY_LHS) return tooLhsCm()
                if (returnCode == ABRTX) return abrtx()
                return commandErrCm() // command error
            }

            CMD_BREAK -> {
                bannerCm("Break")
                if (g.forLine != 0) {
                    System.out.print("\n*** Break not permitted here")
                    return abrt1Cm(99) // nobrk_err
                }

                cmOutZb(
                    "     svPtr->tpx=tpx" + g.ExecStack[g.ExecX.toInt() - 1] +
                        "; // break code: restore \u0024test\n  longjmp(Efor" +
                        g.ExecStack[g.ExecX.toInt() - 1] + "J,100); \n",
                )

                if (g.POST_flg.toInt() != 0) {
                    cmOutZb(" } /* post conditional after break */\n")
                    g.POST_flg = 0
                }

                pc = L_NEXT_CMND
                continue@machine
            }

            CMD_LOCK -> {
                bannerCm("Lock")
                returnCode = lock_code()
                if (returnCode == 0) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                if (returnCode == PARSE_ERROR) return parseErrCm()
                if (returnCode == ARG_LIST_ERROR) return argListErrCm()
                if (returnCode == NO_GLOBAL_PERMITTED) return noGblPermittedCm()
                if (returnCode == MEM_ERROR) {
                    System.out.print("\n*** 19 Out of memory")
                    return abrt1Cm(19)
                }
                if (returnCode == TOO_MANY_LHS) return tooLhsCm()
                if (returnCode == ABRTX) return abrtx()
                if (returnCode == BAD_LOCK_CM) {
                    System.out.print("\n*** Lock error")
                    return abrt1Cm(99) // bad_lock
                }
                return commandErrCm()
            }

            CMD_READ -> {
                bannerCm("Read")
                returnCode = read_code()
                if (returnCode == 0) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                if (returnCode == PARSE_ERROR) return parseErrCm()
                if (returnCode == ARG_LIST_ERROR) return argListErrCm()
                if (returnCode == NO_GLOBAL_PERMITTED) return noGblPermittedCm()
                if (returnCode == MEM_ERROR) {
                    System.out.print("\n*** 19 Out of memory")
                    return abrt1Cm(19)
                }
                if (returnCode == TOO_MANY_LHS) return tooLhsCm()
                if (returnCode == ABRTX) return abrtx()
                return commandErrCm()
            }

            CMD_OPEN -> {
                bannerCm("Open")
                returnCode = mumps_open()
                if (returnCode == 0) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                if (returnCode == PARSE_ERROR) return parseErrCm()
                if (returnCode == ARG_LIST_ERROR) return argListErrCm()
                return commandErrCm() // default
            }

            CMD_ZCMDS -> {
                returnCode = zcommandsCode()
                if (returnCode == 0) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                if (returnCode == PARSE_ERROR) return parseErrCm()
                if (returnCode == ARG_LIST_ERROR) return argListErrCm()
                if (returnCode == NO_GLOBAL_PERMITTED) return noGblPermittedCm()
                if (returnCode == MEM_ERROR) {
                    System.out.print("\n*** 19 Out of memory")
                    return abrt1Cm(19)
                }
                if (returnCode == TOO_MANY_LHS) return tooLhsCm()
                if (returnCode == ABRTX) return abrtx()
                if (returnCode == NEXT_LINE_CM) {
                    pc = L_NEXT_LINE
                    continue@machine
                }
                return commandErrCm()
            }

            CMD_IF -> {
                bannerCm("If")
                returnCode = if_code()
                if (returnCode == 0) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                if (returnCode == PARSE_ERROR) return parseErrCm()
                if (returnCode == ARG_LIST_ERROR) return argListErrCm()
                if (returnCode == NO_GLOBAL_PERMITTED) return noGblPermittedCm()
                if (returnCode == MEM_ERROR) {
                    System.out.print("\n*** 19 Out of memory")
                    return abrt1Cm(19)
                }
                if (returnCode == TOO_MANY_LHS) return tooLhsCm()
                if (returnCode == ABRTX) return abrtx()
                return commandErrCm()
            }

            CMD_WRITE -> {
                bannerCm("Write")
                returnCode = write_code()
                if (returnCode == 0) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                if (returnCode == PARSE_ERROR) return parseErrCm()
                if (returnCode == ARG_LIST_ERROR) return argListErrCm()
                if (returnCode == NO_GLOBAL_PERMITTED) return noGblPermittedCm()
                if (returnCode == MEM_ERROR) {
                    System.out.print("\n*** 19 Out of memory")
                    return abrt1Cm(19)
                }
                if (returnCode == TOO_MANY_LHS) return tooLhsCm()
                if (returnCode == ABRTX) return abrtx()
                return commandErrCm()
            }

            CMD_JOB -> {
                bannerCm("Job")
                linepad(cmOutZb("\tif (fork()!=0) {"), "I am child process if zero")
                g.JOB_flg = 1
                pc = L_DO_ENTRY
                continue@machine
            }

            CMD_MERGE, CMD_SET -> {
                if (icmnd == CMD_MERGE) {
                    bannerCm("Merge")
                    g.MergeFlg = 1
                }

                if (toUpperC(g.xdG[p2px + 1]) == 'H') { // SHELL command
                    bannerCm("Shell")
                    val tmp4096 = CharArray(4096)
                    writeC(tmp4096, xdStr(p2px))
                    interpretCm(cStringOf(tmp4096))
                    pc = L_NEXT_LINE
                    continue@machine
                }

                if (toUpperC(g.xdG[p2px + 1]) == 'Q') { // SQL
                    val tmp4096 = CharArray(4096)
                    writeC(tmp4096, xdStr(p2px))
                    interpretCm(cStringOf(tmp4096))
                    pc = L_NEXT_LINE
                    continue@machine
                }

                bannerCm("Set")

                g.retz = CMD_SET.code.toShort()

                returnCode = set_code(CMD_SET.code)
                if (returnCode == 0) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                if (returnCode == PARSE_ERROR) return parseErrCm()
                if (returnCode == ARG_LIST_ERROR) return argListErrCm()
                if (returnCode == NO_GLOBAL_PERMITTED) return noGblPermittedCm()
                if (returnCode == MEM_ERROR) {
                    System.out.print("\n*** 19 Out of memory")
                    return abrt1Cm(19)
                }
                if (returnCode == TOO_MANY_LHS) return tooLhsCm()
                if (returnCode == ABRTX) return abrtx()
                return commandErrCm()
            }

            CMD_QUIT -> {
                // cntnue label target
                bannerCm("Quit")

                if (g.POST_flg.toInt() != 0) {
                    if (g.ForBlocks[g.IF_flg] <= 0) {
                        cmOutZb("\tbreak; } // post conditional quit m2386 \n")
                    } else {
                        cmOutZb("\tlongjmp(for" + g.ForBlocks[g.IF_flg] + "J,100); /* m1146 quit*/ } // m1146 quit\n\n")
                    }
                    g.POST_flg = 0
                    pc = L_NEXT_CMND
                    continue@machine
                }

                if (g.ExecLevel.toInt() == 0 && g.forxFLG == 0) {
                    sysoutCm("\tif (svPtr->Rargsx) { // call-by-reference? \n")
                    sysoutCm("\t\tint i; \n")
                    sysoutCm("\t\tunsigned char *tmp = new unsigned char[STR_MAX]; \n")
                    sysoutCm("\t\tfor (i = 0; i < svPtr->Rargsx; i++) { \n")
                    sysoutCm("\t\tsym_(1, (UNS) svPtr->RefParm[i], (UNS) tmp,svPtr); \n")
                    sysoutCm("\t\tsym_(SYMSTORE, (UNS) svPtr->Rargs[i], (UNS) tmp, svPtr); \n")
                    sysoutCm("\t\t} \n")
                    sysoutCm("\t\t} \n")

                    cmOutZb("\tstrmove((UNS) _ReturnVal, (UNS) \"\"); \n")

                    xpx = g.xpxG
                    if (g.xdG[xpx.toInt()] != ' ' && g.xdG[xpx.toInt()] != NUL_CM) {
                        g.t2G = 1
                        g.ierr = parse_().toShort()
                        if (g.ierr.toInt() != 0) return parseErrCm()
                        cmOutZb("\tstrmove((UNS) _ReturnVal, (UNS) " + Extract2(pd1Str(g.sdlim.toInt())) + "); \n")
                    }

                    if (g.F_flg != 0) {
                        cmOutZb("\treturn (char *) _ReturnVal; \n")
                    } else {
                        cmOutZb("\tif (_doStackN[_doStx]) {  _doStackN[_doStx] = 0; } // Q1001 \n")
                        cmOutZb("\tif (_doStx > 0) { longjmp(_doStack[_doStx],99); } \n")
                        cmOutZb("\telse ErrorMessage(\"Too Many Quits\", svPtr->LineNumber); \n")
                    }
                } else {
                    if (g.IF_flg == 0 || g.ForBlocks[g.IF_flg] < 0) {
                        cmOutZb("\tbreak; \n")
                    } else {
                        cmOutZb("\tgoto For" + g.ForBlocks[g.IF_flg] + "Exit; \n")
                    }

                    if (g.Blocks[g.IF_flg].toInt() == CMD_IF.code) {
                        g.Blocks[g.IF_flg] = 0
                        g.IF_flg--
                        cmOutZb("\t} // if block 2389\n")
                    }
                }

                pc = L_NEXT_CMND
                continue@machine
            }

            CMD_XECUTE -> {
                bannerCm("Xecute")
                run {
                    val tmp = CharArray(1024)
                    writeC(tmp, "x ")
                    var tj = 2
                    var ti = xpx.toInt()
                    while (g.xdG[ti] != NUL_CM) {
                        if (g.xdG[ti] != '"') {
                            tmp[tj++] = g.xdG[ti]
                        } else {
                            tmp[tj++] = '\\'
                            tmp[tj++] = g.xdG[ti]
                        }
                        ti++
                    }
                    tmp[tj] = NUL_CM
                    interpretCm(cStringOf(tmp))

                    if (g.POST_flg.toInt() != 0) {
                        cmOutZb("\t} // post conditional xecute\n")
                        g.POST_flg = 0
                    }
                }
                g.xpxG = 1024
                pc = L_NEXT_CMND
                continue@machine
            }

            CMD_FOR -> {
                bannerCm("For")
                returnCode = for_code()
                if (returnCode == 0) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                if (returnCode == PARSE_ERROR) return parseErrCm()
                if (returnCode == ARG_LIST_ERROR) return argListErrCm()
                if (returnCode == NO_GLOBAL_PERMITTED) return noGblPermittedCm()
                if (returnCode == MEM_ERROR) {
                    System.out.print("\n*** 19 Out of memory")
                    return abrt1Cm(19)
                }
                if (returnCode == TOO_MANY_LHS) return tooLhsCm()
                if (returnCode == ABRTX) return abrtx()
                return commandErrCm()
            }

            CMD_HALT -> {
                if ((toUpperC(g.xdG[p2px + 1]) != 'T' && g.xdG[xpx.toInt()] == ' ') ||
                    g.xdG[xpx.toInt()] == NUL_CM
                ) { // halt
                    bannerCm("Halt")

                    if (g.MAIN_flg.toInt() != 0) cmOutZb("\tgoto _epilogue; \n")

                    if (g.FCN_flg.toInt() != 0) cmOutZb("\treturn \"\"; \n")

                    if (g.POST_flg.toInt() != 0) {
                        cmOutZb("\t} /* post conditional halt*/\n")
                        g.POST_flg = 0
                    }

                    pc = L_NEXT_CMND
                    continue@machine
                }

                if (toUpperC(g.xdG[p2px + 1]) == 'T') { // HTML command
                    cmOutZb(" /* HTML */ printf(\"")

                    while (g.xdG[xpx.toInt()] != NUL_CM) {
                        if (g.xdG[xpx.toInt()] == '&' && g.xdG[xpx.toInt() + 1] == '~') {
                            xpx += 2
                            g.xpxG = xpx
                            cmOutZb("\");\n")
                            g.t2G = 1

                            var hj = xpx.toInt()
                            while (g.xdG[hj] != '~' && g.xdG[hj] != NUL_CM) hj++

                            g.xdG[hj] = ' '

                            g.ierr = parse_().toShort()
                            if (g.ierr.toInt() != 0) return parseErrCm()
                            cmOutZb("\tprintf(\"%s\", " + Extract2(pd1Str(g.sdlim.toInt())) + "); \n")
                            cmOutZb("\tprintf(\"")
                            xpx++
                            g.xpxG = xpx
                            continue
                        }

                        if (g.xdG[xpx.toInt()] == '&' && g.xdG[xpx.toInt() + 1] == '!') {
                            xpx += 2
                            g.xpxG = xpx
                            cmOutZb("\\n")
                            continue
                        }

                        when (g.xdG[xpx.toInt()]) {
                            '"' -> cmOutZb("\\\"")
                            '\'' -> cmOutZb("\\'")
                            '%' -> cmOutZb("%%")
                            '\\' -> cmOutZb("\\\\")
                            else -> cmOutZb(g.xdG[xpx.toInt()].toString())
                        }
                        xpx++
                        g.xpxG = xpx
                    }

                    cmOutZb("\");\n")
                    pc = L_NEXT_LINE
                    continue@machine
                }

                while (true) { // Hang
                    bannerCm("Hang")
                    g.t2G = 1
                    g.ierr = parse_().toShort()
                    if (g.ierr.toInt() != 0) return parseErrCm()
                    cmOutZb("\t_i = atoi( CSTR " + Extract2(pd1Str(g.sdlim.toInt())) + ");\n")
                    cmOutZb("\tif (_i > 0) sleep(_i);\n")

                    xpx = g.xpxG
                    if (g.xdG[xpx.toInt()] == ',') {
                        xpx++
                        g.xpxG = xpx
                        continue
                    }

                    if (g.POST_flg.toInt() != 0) {
                        cmOutZb("\t} /* post conditional hang*/\n")
                        g.POST_flg = 0
                    }

                    pc = L_NEXT_CMND
                    continue@machine
                }
            }

            CMD_ELSE -> {
                if (toLowerC(g.xdG[p2px + 1]) == 'x') {
                    g.exportflag = 1
                }

                bannerCm("Else")

                xpx = g.xpxG
                if (g.xdG[xpx.toInt()] == ' ') {
                    xpx++
                    g.xpxG = xpx
                }

                cmOutZb("\tif (svPtr->tpx == 0) { \n")

                g.IF_flg++

                pc = L_NEXT_CMND
                continue@machine
            }

            CMD_DO -> { // declare
                if (toUpperC(g.xdG[p2px + 1]) == 'A') { // DA command
                    val tmp4096 = CharArray(4096)
                    var di2 = 0
                    var dp = p2px
                    while (g.xdG[dp] != NUL_CM) {
                        if (g.xdG[dp] == '"') {
                            tmp4096[di2++] = '\\'
                        }
                        tmp4096[di2] = g.xdG[dp]
                        di2++
                        dp++
                    }
                    tmp4096[di2] = NUL_CM
                    interpretCm(cStringOf(tmp4096))
                    pc = L_NEXT_LINE
                    continue@machine
                }

                if (toLowerC(g.xdG[p2px + 1]) == 'e') { // declare
                    while (true) { // dcl
                        if (g.cvarx > CVARMAX) {
                            System.out.print("\n*** 91 Too many C variables")
                            return abrt1Cm(91) // too_many_vars
                        }
                        xpx = g.xpxG
                        val nm = StringBuilder()
                        while (g.xdG[xpx.toInt()] != ' ' && g.xdG[xpx.toInt()] != NUL_CM &&
                            g.xdG[xpx.toInt()] != ','
                        ) {
                            nm.append(g.xdG[xpx.toInt()])
                            xpx++
                        }
                        g.xpxG = xpx
                        g.cvars[g.cvarx] = Dcs(nm.toString(), 0)
                        g.cvarx++
                        if (g.xdG[xpx.toInt()] == ',') {
                            xpx++
                            g.xpxG = xpx
                            continue // goto dcl
                        }
                        break
                    }
                    pc = L_NEXT_CMND
                    continue@machine
                }

                pc = L_DO_ENTRY
                continue@machine
            }

            CMD_KILL -> {
                bannerCm("Kill")
                returnCode = kill_code()
                if (returnCode == 0) {
                    pc = L_NEXT_CMND
                    continue@machine
                }
                if (returnCode == PARSE_ERROR) return parseErrCm()
                if (returnCode == ARG_LIST_ERROR) return argListErrCm()
                if (returnCode == NO_GLOBAL_PERMITTED) return noGblPermittedCm()
                if (returnCode == MEM_ERROR) {
                    System.out.print("\n*** 19 Out of memory")
                    return abrt1Cm(19)
                }
                if (returnCode == TOO_MANY_LHS) return tooLhsCm()
                if (returnCode == KILL_DCL_ERROR_CM) {
                    System.out.print("\n*** Attempt to Kill declared variable\n")
                    return abrt1Cm(99) // kill_dcl_err
                }
                if (returnCode == ABRTX) return abrtx()
                return commandErrCm()
            }

            CMD_CLOSE -> {
                bannerCm("Close")
                p2px++
                if (g.xdG[p2px].code <= 90) {
                    g.xdG[p2px] = (g.xdG[p2px].code + 32).toChar() // lower case
                }
                if (g.xdG[p2px] == 'o') {
                    pc = L_CNTNUE // continue
                    continue@machine
                }
                if (g.xdG[p2px] == 'a') {
                    pc = L_CTCH // catch
                    continue@machine
                }

                while (true) {
                    g.t2G = 1
                    g.ierr = parse_().toShort()
                    if (g.ierr.toInt() != 0) return parseErrCm()
                    cmOutZb("\t_i=atoi( CSTR " + Extract2(pd1Str(g.sdlim.toInt())) + ");\n")
                    cmOutZb("\tif (svPtr->in_file[_i] == NULL && svPtr->out_file[_i] == NULL) \n")
                    cmOutZb("\t\tErrorMessage(\"Attempt to close unopened file\", svPtr->LineNumber); \n")
                    cmOutZb("\tif (svPtr->in_file[_i]!=NULL) { \n\tfclose(svPtr->in_file[_i]); svPtr->in_file[_i]=NULL; }\n")
                    cmOutZb("\telse { fclose(svPtr->out_file[_i]); svPtr->out_file[_i]=NULL; }\n")

                    xpx = g.xpxG
                    if (g.xdG[xpx.toInt()] != ',') {
                        if (g.POST_flg.toInt() != 0) {
                            cmOutZb("\t} /* post conditional 3240*/\n")
                            g.POST_flg = 0
                        }
                        pc = L_NEXT_CMND
                        continue@machine
                    }
                    xpx++
                    g.xpxG = xpx
                }
            }

            CMD_USE -> {
                bannerCm("Use")
                g.t2G = 1
                g.ierr = parse_().toShort()
                if (g.ierr.toInt() != 0) return parseErrCm()
                cmOutZb("\tsvPtr->io=atoi( CSTR " + Extract2(pd1Str(g.sdlim.toInt())) + ");\n")

                if (g.POST_flg.toInt() != 0) {
                    cmOutZb("\t} /* post conditional 3245*/\n")
                    g.POST_flg = 0
                }

                pc = L_NEXT_CMND
                continue@machine
            }

            CMD_GOTO -> {
                bannerCm("Goto")

                xpx = g.xpxG
                if (g.xdG[xpx.toInt()] == NUL_CM) {
                    System.out.print("\n*** Label or file not found")
                    return abrt1Cm(8) // lbl_error
                }

                if (g.ExecLevel.toInt() > 0) {
                    System.out.print("*** 126 Goto not allowed in block")
                    return abrt1Cm(126) // goto_in_block
                }

                pc = L_NEXT_GOTO
                continue@machine
            }

            else -> {
                System.out.print("\n*** 13 Command Error")
                return abrt1Cm(13) // command
            }
            } // when (icmnd)
        }

        L_CTCH -> {
            cmOutZb("catch(")
            g.CatchFlg = 1
            g.TryFlg = 0
            xpx = g.xpxG
            if (g.xdG[xpx.toInt()] == ' ' || g.xdG[xpx.toInt()] == NUL_CM) {
                System.out.print("*** 122 Missing catch argument")
                return abrt1Cm(122) // catch_error
            }
            var ce = xpx.toInt()
            while (g.xdG[ce] != ' ' && g.xdG[ce] != NUL_CM) ce++
            val cj = g.xdG[ce]
            g.xdG[ce] = NUL_CM
            var cflg = 1
            for (ck in g.except.indices) {
                val ex = g.except[ck] ?: break
                if (ex.isEmpty()) break
                if (xdStr(xpx.toInt()) == ex) {
                    cflg = 0
                    break
                }
            }
            if (cflg != 0) {
                System.out.print("*** 123 Unknown exception in catch")
                return abrt1Cm(123) // catch_unknown
            }
            cmOutZb(xdStr(xpx.toInt()) + " ) {\n")
            g.xdG[ce] = cj
            xpx = ce.toLong()
            g.xpxG = xpx
            pc = L_NEXT_CMND
            continue@machine
        }

        L_CNTNUE -> {
            pc = L_PSTRTN // the QUIT case label
            icmnd = CMD_QUIT
            cntnueEntry = true
            continue@machine
        }

        L_JOB_RETURN -> {
            cmOutZb("\t}")
            pc = L_NEXT_LINE
            continue@machine
        }

        L_DO_ENTRY -> {
            bannerCm("Do")

            xpx = g.xpxG

            // Argumentless DO
            if (g.xdG[xpx.toInt()] == NUL_CM || g.xdG[xpx.toInt()] == ' ') {
                if (g.JOB_flg.toInt() != 0) { // is this really a JOB command?
                    System.out.print("*** JOB requires argument\n")
                    return argListErrCm()
                }

                cmOutZb("\t\ttpx" + g.ExecName + " = svPtr->tpx; \n")
                cmOutZb("\t\tif ( (_i = setjmp(Efor" + g.ExecName + "J)) == 0) ")
                cmOutZb("goto Do_Block_Entry" + g.ExecName + "; //else continue \n")

                if (g.IF_flg > 0) {
                    cmOutZb("\t\telse if (_i == 100) goto Do_Block_Bypass" + g.ExecName + "; // IF_flg m1402\n")
                }

                g.forx++
                g.DoRet[g.DoRetX.toInt()] = g.ExecName
                g.DoRetX++

                if (g.POST_flg.toInt() != 0) {
                    cmOutZb("\t} // post conditional do\n")
                    g.POST_flg = 0
                }

                pc = L_NEXT_CMND
                continue@machine
            }

            pc = L_ANOTHER_DO
            continue@machine
        }

        L_ANOTHER_DO -> {
            cmOutZb("\t_ArgCount=0;  //section D1000 \n")
            sysoutCm("\tsvPtr->Rargsx=0;\n")

            xpx = g.xpxG

            val startXpx = xpx
            run {
                val ttt = CharArray(2048)
                System.arraycopy(g.xdG, 0, ttt, 0, 2048)

                var dj = xpx.toInt()
                var k = 0
                while (true) { // scan through label for non-quoted colon
                    if (g.xdG[dj] == NUL_CM) break
                    if (g.xdG[dj] == ',' && k == (k / 2) * 2) break
                    if (g.xdG[dj] == ':' && k == (k / 2) * 2) break
                    if (g.xdG[dj] == '"') {
                        if (g.xdG[dj + 1] == '"') {
                            dj++
                        } else {
                            k++
                        }
                    }
                    dj++
                }

                if (g.xdG[dj] == ':' && k == (k / 2) * 2) {
                    xpx = (dj + 1).toLong()
                    g.xpxG = xpx
                    g.t0pxG = 0
                    g.t2G = 1
                    g.ierr = parse_().toShort()
                    if (g.ierr.toInt() != 0) return parseErrCm()
                    cmOutZb("\tif (atoi( CSTR " + Extract2(pd1Str(g.sdlim.toInt())) + ")) { // postconditional \n")
                    g.t0pxG = 0
                    g.t2G = 0
                    xpx = startXpx
                    g.xpxG = xpx
                    System.arraycopy(ttt, 0, g.xdG, 0, 2048)
                } else {
                    cmOutZb("\t{\n")
                }
            }

            xpx = g.xpxG

            if (g.xdG[xpx.toInt()] == '@') { // indirection in DO argument
                g.at_flg = atTest(g.xdG, g.pd1, g.lines, xpx.toInt()).toShort()

                if (g.at_flg.toInt() == -1) return abrtx() // abrt_exit

                if (g.at_flg.toInt() != 0) {
                    val tmp = CharArray(1024)
                    writeC(tmp, "d ")
                    atCopy(g.at_flg.toInt(), tmp)
                    interpretCm(cStringOf(tmp))

                    xpx = g.at_flg.toLong()
                    g.xpxG = xpx
                    cmOutZb("       } /* post conditional 1920*/\n")

                    if (g.POST_flg.toInt() != 0) {
                        cmOutZb("       } /* post conditional 1920*/\n")
                        g.POST_flg = 0
                    }
                    pc = L_NEXT_CMND
                    continue@machine
                }
            } else if (g.xdG[xpx.toInt()] == '\u0024' && isAlnumC(g.xdG[xpx.toInt() + 1])) {
                g.t0pxG = 0
                g.t2G = 1
                g.ierr = parse_().toShort()
                if (g.ierr.toInt() != 0) return parseErrCm()
                cmOutZb("\t} \n")
            } else {
                g.xdG[xpx.toInt() - 2] = '\u0024'
                g.xdG[xpx.toInt() - 1] = '\u0024'
                xpx -= 2
                g.xpxG = xpx
                g.t2G = 1
                g.ierr = parse_().toShort()
                if (g.ierr.toInt() != 0) return parseErrCm()
                g.t2G = 0
                cmOutZb("\t} \n ")
            }

            xpx = g.xpxG

            if (g.xdG[xpx.toInt()] == ':') { // bypass post-cond
                var dk = 0
                var dm = 0
                xpx++
                var dj = xpx.toInt()
                while (true) {
                    if (g.xdG[dj] == NUL_CM) break
                    if (g.xdG[dj] == ',' && dm == 0 && dk == (dk / 2) * 2) break
                    if (g.xdG[dj] == ' ' && dm == 0 && dk == (dk / 2) * 2) break
                    if (g.xdG[dj] == '(' && dk == (dk / 2) * 2) dm++
                    if (g.xdG[dj] == ')' && dk == (dk / 2) * 2) dm--
                    if (g.xdG[dj] == '"') {
                        if (g.xdG[dj + 1] == '"') dj++
                        else dk++
                    }
                    dj++
                }
                if (g.xdG[dj] == ',' && dm == 0 && dk == (dk / 2) * 2) {
                    xpx = (dj + 1).toLong()
                    g.xpxG = xpx
                    pc = L_ANOTHER_DO
                    continue@machine
                }
                xpx = dj.toLong()
                g.xpxG = xpx
            }

            xpx = g.xpxG
            if (g.xdG[xpx.toInt()] == ',') {
                xpx++
                g.xpxG = xpx
                pc = L_ANOTHER_DO
                continue@machine
            }

            if (g.POST_flg.toInt() != 0) { // end of post-cond
                cmOutZb("\t} /* post conditional 3001*/\n")
                g.POST_flg = 0
            }

            if (g.JOB_flg.toInt() != 0) {
                pc = L_JOB_RETURN
                continue@machine
            }

            pc = L_NEXT_CMND
            continue@machine
            // the vendor's unreachable while(1) parse_ tail after
            // this goto is dead (h013, dropped)
        }

        L_NEXT_GOTO -> {
            xpx = g.xpxG
            var gi = 0

            while (g.xdG[xpx.toInt()] != NUL_CM) {
                if (g.xdG[xpx.toInt()] == ',' || g.xdG[xpx.toInt()] == ' ' ||
                    g.xdG[xpx.toInt()] == NUL_CM || g.xdG[xpx.toInt()] == '+' ||
                    g.xdG[xpx.toInt()] == ':'
                ) break
                g.dosave[gi++] = g.xdG[xpx.toInt()]
                xpx++
            }
            g.xpxG = xpx

            if (g.xdG[xpx.toInt()] == ':') { // post conditionals
                xpx++
                g.xpxG = xpx
                g.t0pxG = 0
                g.t2G = 1
                g.ierr = parse_().toShort()
                if (g.ierr.toInt() != 0) return parseErrCm()
                cmOutZb("\tif (atoi((char *) " + Extract2(pd1Str(g.sdlim.toInt())) + ")) /* m1635 postconditional*/")
                g.t0pxG = 0
                g.t2G = 0
            }

            g.dosave[gi] = NUL_CM

            var gscan = 0
            while (g.dosave[gscan] != NUL_CM && g.dosave[gscan] != '^' && g.dosave[gscan] != '+') gscan++

            if (g.dosave[gscan] == '+' || g.dosave[gscan] == '(') {
                System.out.print("\n*** Label or file not found")
                return abrt1Cm(8) // lbl_error (the '(' arm cannot
                // fire - dosave stops at '^'/'+' - kept, ledgered)
            }

            if (g.dosave[gscan] == NUL_CM) { // simple goto
                if (isDigitC(g.dosave[0])) {
                    cmOutZb("\tgoto _" + cStringOf(g.dosave) + ";\n")
                } else {
                    cmOutZb("\tgoto " + cStringOf(g.dosave) + ";\n")
                }
                pc = L_GEXIT
                continue@machine
            }

            if (g.dosave[0] != '^') { // label appears first in a ^ ref
                g.dosave[gscan] = NUL_CM
                writeC(g.tmp2G, cStringOf(g.dosave))
                System.arraycopy(g.dosave, gscan + 1, g.dosave, 1, g.dosave.size - gscan - 1)
                g.dosave[0] = '^'
            } else {
                writeC(g.tmp2G, "")
            }

            var gname = StringBuilder()
            var gnp = 1
            while (gnp < g.dosave.size && g.dosave[gnp] != NUL_CM) {
                gname.append(g.dosave[gnp])
                gnp++
            }
            cmOutZb("\t_jj=Interpret(\"x \\\"goto ^" + gname.toString() + "\\\"\",svPtr); \n")

            sysoutCm("\tgoto _epilogue; /* if fcn returns, this is end program */\n")

            pc = L_GEXIT
            continue@machine
        }

        L_GEXIT -> {
            xpx = g.xpxG
            if (g.xdG[xpx.toInt()] == ',') {
                xpx++
                g.xpxG = xpx
                pc = L_NEXT_GOTO
                continue@machine
            }

            if (g.POST_flg.toInt() != 0) {
                cmOutZb("\t} /* post conditional 3431*/\n")
                g.POST_flg = 0
            }

            pc = L_NEXT_CMND
            continue@machine
        }
        } // when (pc)
    } // machine loop
}

// the error-label family folds (each keeps the exact printf
// shape before the abrt1 exit)

private fun parseErrCm(): Int {
    val g = CompilerGlobalsExt
    g.ernbr = g.ierr
    errmod_(g.ierr.toInt())
    if (g.ernbr.toInt() == 9001) System.out.print("*** Invalid global array reference")
    if (g.ernbr.toInt() == 9002) System.out.print("*** Invalid routine reference")
    if (g.ernbr.toInt() == 9003) System.out.print("*** Wrong number of args to \u0024extract()")
    if (g.ernbr.toInt() == 12) System.out.print("Invalid operator: " + g.ErrChar)
    return abrt1Cm(g.ernbr.toInt())
}

private fun argListErrCm(): Int {
    System.out.print("\n*** 14 Argument list error")
    return abrt1Cm(14)
}

private fun noGblPermittedCm(): Int {
    System.out.print("\n*** 92 Global not permitted")
    return abrt1Cm(92)
}

private fun tooLhsCm(): Int {
    System.out.print("\n*** 9033 Too many variables in LHS")
    return abrt1Cm(9033)
}

private fun commandErrCm(): Int {
    System.out.print("\n*** 13 Command Error")
    return abrt1Cm(13)
}
