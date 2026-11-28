package both

// Unit 125 (BOTH B5 T1, simple): compiler-localarray.c::<misc> (30 LOC
// residue). Batch_plan ordinal 125: simple, LOC 30, score 5.2. Content:
// the GPL banner plus the include block only (stdio.h, mumpsc/memsize.h,
// mumpsc/compiler-macros.h, mumpsc/compiler-globals-ext.h); no function
// bodies - the file's executable unit is LocalArray (roster unit 21,
// batch 1).
//
// BOTH consults (find_rule before render, events logged):
//   h014 out_of_scope_call - consulted, ADAPTED (hit, not reuse): no
//     call site exists to stub, so the ledger carries the owner name;
//     the owner unit (LocalArray, roster 21) is not yet translated in
//     this arm (cold open at batch 5).
//   No other construct family occurs in the unit.
//
// Render: KDoc-only residue carrier (no runtime code emitted).

internal object CompilerLocalArrayMiscB5 {
    // Residue ledger (compiler-localarray.c, per vendor tree 2026-11-21):
    // - banner: GPL/copyright block (O'Kane), May 12, 2024
    // - include stdio.h
    // - include mumpsc/memsize.h
    // - include mumpsc/compiler-macros.h
    // - include mumpsc/compiler-globals-ext.h
    //     (header residue owner: roster unit 151, batch-5 complex
    //      tranche; renders later in this batch)
    // - file body owner: compiler-localarray.c::LocalArray (roster unit
    //   21, batch 1) - TODO-stub discipline applies at its future call
    //   sites, not here.
}

// R4T2 addition (2026-11-28): the LocalArray seat render below and
// the named-owner GlobalArray stub pin.

// fprintf(Out, ...) fold for this file (the WriteCode outp /
// CompilerEpi epiOutZb precedent; the vendor ignores the fprintf
// return, failure is silent).
private fun laOutZb(s: String) {
    try {
        CompilerOutState.out.write(s)
    } catch (e: java.io.IOException) {
        // vendor ignores the fprintf return
    }
}

// C-string read at offset (the CompilerParseMain cstringAt fold)
private fun cstringAtLA(buf: CharArray, off: Int): String {
    var end = off
    while (end < buf.size && buf[end] != '\u0000') end++
    return String(buf, off, end - off)
}

// strncmp at offset (the CompilerParseMain strncmpAtS fold)
private fun strncmpAtLA(buf: CharArray, off: Int, s: String, n: Int): Int {
    for (k in 0 until n) {
        val a = buf[off + k]
        val b = if (k < s.length) s[k] else '\u0000'
        if (a != b) return a.code - b.code
        if (a == '\u0000') return 0
    }
    return 0
}

// strcpy at offset (the CompilerParseMain copyAtS fold)
private fun copyAtLA(dst: CharArray, off: Int, src: String) {
    for (k in src.indices) dst[off + k] = src[k]
    dst[off + src.length] = '\u0000'
}

// void LocalArray(unsigned char * vd, short * Set_flg) - owner:
// compiler-localarray.c::LocalArray, roster unit 21 batch 1.
//
// R4 render (2026-11-28, R4 tranche 2, roster row 12; the
// C-020 audit's "CompilerLocalArrayMiscB5.kt:localArrayZb"
// evidence was a phantom - no such seat existed; this fresh
// render at the vendor name is the row-12 claim seat, the
// cold-open precedent of the unit-125 residue ledger above):
// the LHS local array reference expander: scans vd for coded
// delimiters and emits the tmp-building C fragment into Out.
// Adapted from the DOC twin LocalArray.kt (the C-emitting
// compiler form of this arm; the DAF localArrayDaf twin is the
// direct-interpret form, NOT this arm's shape).
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 81/56
// hit-adapt (the vd CharArray and the Set_flg ShortArray(1)
// out-param keep the DOC carrier seats - h006; the extern v1d
// rides the CompilerGlobalsExt.v1dG seat); row 54 hit-reuse
// (the emission text via laOutZb, byte-verbatim per h001); row
// 37 hit-reuse (the CodedOpen/CodedClose/CodedComma bytes ride
// the CompilerParseDefs consts 206/207/208; Extract2 rides the
// RAISED extract2C stub of BothStubs - the row-18 audit-flag
// family: the nested-coded-index arms raise until that seat
// lands, disclosed).
// Vendor quirks kept: (1) the k = vd[j] sentinel walk may
// capture the NUL (the emitted tmp[i]=0 then writes a NUL byte
// - kept verbatim); (2) i = j - 1 rewinds the outer walk after
// each index segment; (3) the has_array goto linearizes per
// h011 as the scan flag (the DOC precedent); (4) the local
// char tmp[1024] is never referenced (h013 dead, dropped with
// the DOC precedent note).
// Dafny: EXEMPT (C-text emission expander; journal row).
internal fun LocalArray(vd: CharArray, Set_flg: ShortArray) {
    val g = CompilerGlobalsExt
    if (g.v1dG[1] == '^' || g.v1dG[1] == '$') return

    var has_array = false
    var i = 0
    while (vd[i] != '\u0000') {
        if (vd[i] > Char(127)) {
            has_array = true
            break
        }
        i++
    }
    if (!has_array) return // not an array reference - no open paren

    laOutZb("\t{\tchar tmp[STR_MAX];  // expand lhs array reference\n" +
            "\t\tint i;\n")

    i = 0
    while (vd[i] != '\u0000') {
        if (vd[i] == CompilerParseDefs.CodedOpen.toChar()) {
            vd[i] = '\u0000'
            laOutZb("\t\tstrmove((UNS) tmp, (UNS) \"" +
                    cstringAtLA(vd, 0) + "\"); // array name\n")
            laOutZb("\t\ti=strlen(tmp);\n")
            laOutZb("\t\ttmp[i]=206; // coded open paren\n")
            laOutZb("\t\ttmp[i+1]=0;\n")
            vd[i] = CompilerParseDefs.CodedOpen.toChar()

            var j = i + 1
            while (vd[j] != '\u0000') {
                if (vd[j] == CompilerParseDefs.CodedClose.toChar() ||
                        vd[j] == CompilerParseDefs.CodedComma.toChar()) break
                j++
            }
            val k = vd[j]
            vd[j] = '\u0000'
            if (strncmpAtLA(vd, i + 1, "#G#", 3) == 0 ||
                    strncmpAtLA(vd, i + 1, "#S#", 3) == 0) {
                laOutZb("\t")
                laOutZb("\tstrcat((char *) tmp,(char *) " +
                        extract2C(vd, i + 1) +
                        "); // index\n")
            } else {
                laOutZb("\tstrcat((char *) tmp,(char *) " +
                        cstringAtLA(vd, i + 1) + "); // index\n")
            }
            laOutZb("\t\ti=strlen(tmp);\n")
            laOutZb("\t\ttmp[i]=" + k.code.toString() +
                    "; // coded comma or close paren\n")
            laOutZb("\t\ttmp[i+1]=0;\n")
            vd[j] = k
            i = j - 1
        } else if (vd[i] == CompilerParseDefs.CodedClose.toChar()) {
            laOutZb("\tstrmove((UNS) atmp, (UNS) tmp); " +
                    "// preserve expanded array reference\n")
            Set_flg[0] = 1
            laOutZb("\t\t}\n")
            copyAtLA(vd, 0, "atmp")
            break
        } else if (vd[i] == CompilerParseDefs.CodedComma.toChar()) {
            var j = i + 1
            while (vd[j] != '\u0000') {
                if (vd[j] == CompilerParseDefs.CodedClose.toChar() ||
                        vd[j] == CompilerParseDefs.CodedComma.toChar()) break
                j++
            }
            val k = vd[j]
            vd[j] = '\u0000'
            if (strncmpAtLA(vd, i + 1, "#G#", 3) == 0 ||
                    strncmpAtLA(vd, i + 1, "#S#", 3) == 0) {
                laOutZb("\t")
                laOutZb("\t\tstrcat((char *) tmp,(char *) " +
                        extract2C(vd, i + 1) +
                        "); // index\n")
            } else {
                laOutZb("\t\tstrcat((char *) tmp,(char *) " +
                        cstringAtLA(vd, i + 1) + "); // index\n")
            }
            laOutZb("\t\ti=strlen((const char *) tmp);\n")
            laOutZb("\t\ttmp[i]=" + k.code.toString() +
                    "; // coded comma or close paren\n")
            laOutZb("\t\ttmp[i+1]=0;\n")
            vd[j] = k
            i = j - 1
        }
        i++
    }
}

// void GlobalArray(unsigned char * vd, short * Set_flg) - owner:
// compiler-globalarray.c::GlobalArray, roster unit 43 batch 2
// (the global twin of LocalArray). NAMED-OWNER STUB (h014):
// roster row 43 is a BOTH no-render row (the R5+ render
// sessions own it); this pin exists so the row-97 set_code
// completion binds a declared seat - it raises until the R5
// render lands, disclosed.
internal fun GlobalArray(v1d: CharArray, GBL_flg: ShortArray, vd: CharArray) {
    TODO("stub: owner compiler-globalarray.c::GlobalArray (roster 43, batch 2 - BOTH no-render row, R5+ owns the body)")
}
