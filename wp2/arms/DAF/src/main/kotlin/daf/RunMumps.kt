package daf

// R3 real render (2026-11-28, R3 tranche 3, roster row 75):
// libmpscpp.cpp::RunMumps (33 LOC, crosswalk unit 82, core
// stratum B3, daf_seq 297; vendor libmpscpp.cpp:7008, physically
// verified this session - vendor tarball sha256 621deb...ffdbe):
// the embedded-MUMPS call bridge: binds the caller's arguments
// into the symbol table in key order, runs the expression
// through the interpreter with NOERR armed, retrieves the bound
// symbols back, and returns the interpreter error code via
// svPtr->ERROR. The varargs tail (char * key, ...) renders as
// the Kotlin vararg of nullable strings (the vendor walks the
// key comma-tokens pairing each with va_arg); the va_list
// re-arm of the vendor (va_start for the retrieve pass) renders
// as the same token walk. The DOC-arm congener is
// doc/RunMumps.kt (doc_seq 51, unit 82).
//
// SEATS (all standing owners, none re-declared): sym_ -> the
// symRetDaf dispatcher of InterpSym.kt:109, opcode 0 store /
// 1 retrieve per the vendor symflg table (SYMSTORE_D/
// SYMRETRIEVE_D pins of DafInterpStubsT3.kt:122-123); the
// vendor (unsigned char*) casts fold onto the CharArray token
// copies at the seat contract; Interpret -> InterpretDaf
// (Interpret.kt:211); svPtr -> the DafMsv carrier (NOERR/ERROR
// fields, the InterpService copy ladder precedent).
//
// Vendor quirks kept and noted:
// - the argument count j = 1 + the number of commas in the key
//   can EXCEED the actual vararg count - the vendor walks i<j
//   and breaks on the NULL sentinel read past the vararg tail
//   (standard C va_arg UB coerced into a sentinel by callers
//   passing NULL); the render breaks on running past the vararg
//   array (args.getOrNull null sentinel) and on token
//   exhaustion (strtok NULL), with this ledger note.
// - the SECOND strtok pass tokenizes with the SPACE delimiter
//   ("strtok(NULL, \" \")") instead of the comma of the first
//   pass - over the re-copied, re-comma-tokenized buffer the two
//   delimiters yield the SAME token sequence for comma-separated
//   keys, so the shape is preserved by walking the same tokens
//   (the delimiter divergence ledgered here, the DOC congener's
//   same note).
// - the retrieve pass is the vendor's WRITE-BACK arm: sym_(1,...)
//   copies the (possibly Interpret-updated) symbol value into
//   the caller's char* buffer. In the vararg String domain the
//   caller buffer is immutable - the retrieve still RUNS per
//   the vendor shape (side effects intact: the symflg==1
//   dispatcher ladder executes), the returned value rides a
//   tmp CharArray and is not written back (documented
//   divergence, the String-carrier quantization; the DOC
//   congener discloses the same fold).
// - the stray strcpy(tmp,exp) into the STR_MAX local is the
//   Interp idiom of the arm (the InterpretDaf String seat
//   carries the bound; no fixed-size copy seat).
// Dafny: EXEMPT (bridge over the sym dispatcher and the
// interpreter seat; journal row).

fun RunMumpsD(svPtr: DafMsv, exp: String, key: String, vararg args: String?): Int {

    // int i,j=1,k; char tmp[STR_MAX];
    // for (; *p1!=0; p1++) if (*p1==',') j++; // count args
    var j = 1
    for (ch in key) if (ch == ',') j++

    // p1=strtok(tmp,","): the comma-token walk (both passes see
    // the same sequence - the second-pass delimiter ledger above)
    val keyTokens = key.split(",")

    // bind pass: sym_(0, p1, x, svPtr)
    for (i in 0 until j) {
        if (i >= keyTokens.size) break // strtok NULL: token exhaustion
        val x = if (i < args.size) args[i] else null
        if (x == null) break // va_arg NULL sentinel
        symRetDaf(SYMSTORE_D, keyTokens[i].toCharArray(), 0,
            x.toCharArray(), 0, svPtr)
    }

    // svPtr->NOERR=1; strcpy(tmp,exp); k=Interpret(tmp,svPtr);
    // svPtr->ERROR=k;
    svPtr.NOERR = 1
    val k = InterpretDaf(exp, svPtr)
    svPtr.ERROR = k

    // retrieve pass: sym_(1, p1, x, svPtr) over the same tokens
    // (the write-back arm; the String-carrier fold above)
    val tmp = CharArray(1024) // the caller-buffer stand-in
    for (i in 0 until j) {
        if (i >= keyTokens.size) break
        val x = if (i < args.size) args[i] else null
        if (x == null) break
        symRetDaf(SYMRETRIEVE_D, keyTokens[i].toCharArray(), 0,
            tmp, 0, svPtr)
    }

    return k
}
