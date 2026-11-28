package daf

// R2 no-render render (2026-11-28, R2 tranche 2, roster row 63):
// libmpscpp.cpp::global::Extract (17 LOC, vendor :7546): the
// global-node $EXTRACT member: retrieves the global's data (the
// GLOBAL_NOT_FOUND throw on the miss), converts the two range
// ints via Mltoa, and slices through _extract.
// C-020 erratum note: the C-018 name-matcher had credited this
// row to Extract.kt, which renders interp-sym.cpp::_extract (the
// free-function service THIS body calls); the claim-based
// re-verification demoted it to no-render - THIS is the first
// DAF seat of the member.
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 2/26
// hit-reuse (Mglobal RETRIEVE over the ref carrier - the
// MglobalDaf seat), row 30/91 hit-reuse (the Mltoa int-to-string
// seat mltoaDaf of the InterpArithMltoa render; the two char[40]
// staging carriers), row 37 hit-reuse (_extract resolves to the
// RELEASED extractD of Extract.kt, unit 168 - the (unsigned
// char*) r/tmp/a/b carriers ride CharArray), rows 6/22
// hit-adapt (the char r[STR_MAX] result folds onto the
// DafCRuntime.cstring read-back; mstring rr is the row-101
// String), row 46 hit-reuse (the f==0 miss arm: GlobalExceptionCode
// = GLOBAL_NOT_FOUND then throw MumpsGlobalException - the
// MpsSqrt/globalKillD precedent; the vendor throws the bare
// exception, the render carries a descriptive message per the
// MpsSqrt fold).
// Vendor quirks kept: the miss throw fires BEFORE the Mltoa/_extract
// work (the vendor order); the char r[STR_MAX] is UNINITIALIZED
// vendor-side and only meaningful because _extract always writes
// out - the extractD render carries the same always-write ledger.
// Dafny: EXEMPT (retrieve-and-slice over released seats; journal
// row).

fun globalExtractD(node: MpsGlobalNode, st: Int, ln: Int,
                   svPtr: DafMsv): String {

    val a = CharArray(40) // char a[40]
    val b = CharArray(40) // char b[40]
    val r = CharArray(STR_MAX_DAF) // char r[STR_MAX]
    val tmp = CharArray(STR_MAX_DAF) // unsigned char tmp[STR_MAX]

    // int f = Mglobal (RETRIEVE, (unsigned char *) ref, tmp, svPtr);
    val f = MglobalDaf(RETRIEVE_D, node.ref.toCharArray(), tmp, svPtr)

    if (f == 0) { // if (f==0)
        GlobalExceptionCodeD = GLOBAL_NOT_FOUND_D
        throw MumpsGlobalExceptionD("global.Extract: global not found")
    }

    // Mltoa(st,(unsigned char *) a); Mltoa(ln,(unsigned char *) b);
    mltoaDaf(st.toLong(), a)
    mltoaDaf(ln.toLong(), b)

    // _extract((unsigned char *) r,(unsigned char *) tmp,
    //          (unsigned char *) a,(unsigned char *) b);
    extractD(r, tmp, a, b)

    return DafCRuntime.cstring(r) // rr=r; return rr;
}
