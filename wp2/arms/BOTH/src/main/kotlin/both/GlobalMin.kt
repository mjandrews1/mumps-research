package both

// R4 stub-completion (2026-11-28, R4 tranche 3, roster row 51):
// libmpscpp.cpp::global::Min (27 LOC; the DOC twin GlobalMin.kt).
// The no-argument global member scanning XNEXT siblings of the
// invoking reference for the numeric minimum - the unit-171
// global::Max sibling, byte-identical in walk shape (the
// flg-arm first-value initialization, the <32 control-byte
// trailing pair strip, the ref-prefix family break, the
// GLOBAL_NOT_FOUND tpx throw on every retrieve). Rendered as a
// GlobalRef extension (the arm's class-global member pattern;
// the globalMax package fold keeps its B6-T2 seat shape, this
// render follows the newer B9 globalAvg extension precedent).
//
// Consults (BASE-log rows hit-reuse/hit-adapt, nominal
// 2026-11-28T00:00:00Z):
//   h007 char_buffer - hit-reuse: the XNEXT-mutated key scratch
//     rides the CharArray(STR_MAX) carrier (the globalAvg
//     walk shape); the trailing-pair strip rewrites the buffer
//     endcap in place like the vendor.
//   h013 dead_store - hit-reuse: min=0.0 is a dead initializer
//     (flg makes the first walked value the min even when all
//     values are positive); kept on the record, the flg arm
//     carries the behavior.
//   h014 out_of_scope_call - hit-reuse: Mglobal XNEXT/RETRIEVE,
//     the svPtr file-scope singleton, strtodC, and the
//     GlobalExceptionCode/MumpsGlobalException fail-throw
//     idiom ride their seats (BothCRuntime, BothNumRuntime;
//     the globalMax/globalAvg precedents).
//   h017 naming - hit-reuse: the member face rides the
//     GlobalRef receiver as globalMin (the globalAvg
//     precedent); ttt/tmp/tmp1/rslt/flg/min/val/i keep vendor
//     names.
//   h019 class_member_carrier - hit-adapt: the DOC twin is a
//     GlobalRef.Min() extension; the arm keeps the extension
//     shape but the globalMin snake-name (the globalAvg
//     precedent, h017 first).
//   Dafny: EXEMPT (Mglobal walk side effect plus the strtod
//     parse face - the family exemption, journal row).
//
// Vendor quirks kept (ledgered):
//   - the trailing control-byte strip reads tmp[i-1] AND
//     tmp[i-2] with no i>=2 guard (an empty ref reads
//     tmp[-1]/tmp[-2] in the vendor, UB); quantized with the
//     length>=2 guard (the globalMax quantization precedent),
//     divergence journaled.
//   - an empty family (no XNEXT children) returns the vendor
//     0.0 residue verbatim.
//   - strncmp(ref,tmp,i) compares against the ORIGINAL ref
//     with the POST-STRIP i (the vendor keeps both); kept
//     exact via the prefix loop below.

internal fun GlobalRef.globalMin(): Double {
    val ttt = CharArray(STR_MAX)
    val tmp = CharArray(STR_MAX)
    val tmp1 = CharArray(STR_MAX)
    val rslt = CharArray(STR_MAX)
    var flg = 1
    var min = 0.0 // dead init (the flg arm makes the first value min)

    // strcpy(tmp, ref); i = strlen(tmp);
    writeC(tmp, ref)
    var i = ref.length

    // if (tmp[i-1] < 32 && tmp[i-2] < 32) tmp[--i] = 0;
    //   (i>=2 guard, the globalMax quantization precedent)
    if (i >= 2 && tmp[i - 1].code < 32 && tmp[i - 2].code < 32) {
        i--
        tmp[i] = '\u0000'
    }

    while (true) {
        // if (Mglobal(XNEXT,tmp,ttt,svPtr)==0) break;
        if (Mglobal(XNEXT, tmp, ttt, svPtr) == 0) break

        // if (strncmp(ref,tmp,i)!=0) break; - the rewritten key
        // must still match the original ref over the FIRST i bytes
        val key = cStringOf(tmp)
        if (strncmpC(ref, key, i) != 0) break

        // strcpy(tmp1,tmp); get_global(tmp1,rslt);
        //   (get_global is the libmpscpp.h:118 MACRO fold)
        System.arraycopy(tmp, 0, tmp1, 0, tmp.size)
        svPtr.tpx = Mglobal(RETRIEVE, tmp1, rslt, svPtr).toLong()

        if (svPtr.tpx == 0L) {
            GlobalExceptionCode = GLOBAL_NOT_FOUND
            throw MumpsGlobalException()
        }

        val v = strtodC(cStringOf(rslt))

        if (flg == 1) {
            min = v
            flg = 0
            continue
        }

        if (v < min) min = v
    }

    return min
}
