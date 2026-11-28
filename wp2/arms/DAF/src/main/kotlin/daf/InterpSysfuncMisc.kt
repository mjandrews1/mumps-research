package daf

// R2 no-render render (2026-11-28, R2 tranche 4, roster row 8):
// interp-sysfunc.cpp::<misc> (111 LOC, vendor interp-sysfunc.cpp
// head + residue bodies): the FILE PRELUDE ledger plus the
// NON-ROSTERED residue bodies of the sysfunc TU. The dump proves
// the residue model bag holds NINE callable bodies beyond the
// prelude: VariableNotFound (:230), VariableNotFound1 (:241),
// ErrorMessage (:251), LocalData (:791), LocalOrder (:798),
// LocalNext (:813), GlobalNext (:820), LocalGet (:923),
// GlobalGet (:935) - each a 2-8 line relay onto the RENDERED
// dispatcher seats, so this row renders a REAL callable surface
// (the pmD release precedent of R2T3: the stub lattice resolves
// when the owning render lands). fullUnpad (:969), the tenth
// residue body, is ALREADY rendered (InterpSysfuncUnpad.kt:66,
// the unit-181 render) - no duplicate body.
//
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log row 279
// hit-reuse (the sym_ dispatcher symRetDaf of InterpSym.kt:109 -
// the 3/6/11/33 symflg arms these relays bind); rows 92/180
// hit-reuse (MglobalDaf of Mglobal.kt:45, the NEXT_D=2/
// RETRIEVE_D=0 opcode pins of DafInterpStubsT3:114-116); row 37
// hit-reuse (sigintDaf GlobalNodeStub:211, the T1 seat riding
// sigintD); row 155 hit-reuse (the residue-prelude disposition
// of the CompilerFcninitMisc unit-155 precedent); rows 99/100
// hit-reuse (the char*-out cstring folds).
//
// SEAT RELEASES at this render (four raised stubs, all with real
// call sites - the releases fix latent runtime throws):
// - variableNotFoundDaf/variableNotFound1Daf (MpstimeMain.kt:87/
//   91, blames "not a roster cell" - the bodies belong to THIS
//   residue row): released onto the real bodies below.
// - errorMessageDaf (DafInterpStubsT3.kt:230, "prototyped by the
//   unit-107 residue"): released onto the real body below.
// - localOrderDaf (BuildLocal.kt:37): released AND BLAME-CORRECTED
//   - the raise blamed "interp-sym.cpp::LocalOrder" but
//   interp-sym.cpp only CALLS LocalOrder (interp-sym.cpp:132-134,
//   the NEXT/ORDERNEXT/ORDERPREV arms); the DEFINITION is
//   interp-sysfunc.cpp:798, this row's residue. The BuildLocal
//   order arms (93/95/97) resolve to the real body.
//
// Vendor quirks kept verbatim: (1) VariableNotFound and
// VariableNotFound1 are byte-identical twins modulo the var
// pointer constness - the SAME printf/sigint/return shape, two
// seats (the distinct-twin discipline, one body each); (2) the
// returned (unsigned char*)"" of the VariableNotFound pair folds
// to Unit at the released stub signatures (every call site is
// void-style, grep-verified); (3) ErrorMessage's duplicate banner
// comment block between the bodies ("Error Message") is source
// residue only; (4) LocalOrder's null-dir and "1"-dir arms
// collapse (sv.order=1 both ways) and the "-1" arm is the only
// other live value; the CharArray dir carrier binds the C NULL
// fold as the empty carrier (order=1); (5) LocalGet/GlobalGet
// write the DEFAULT into tmp1 on the miss and leave tmp1
// untouched on the hit (ans in tmp1) - kept verbatim.
// Dafny: EXEMPT (relay bodies over dispatcher seats; journal
// row).

// ------------------------------------------------------------------
// PRELUDE LEDGER (no new code): the GPL banner (not replicated,
// the copyright-notice disclosure discipline), the FIX (char*)
// cast define (the JVM domain needs no cast carrier), the sysfunc
// banner comment, the include ladder (stdlib/sys types/string/
// iostream/string.h/unistd/readline/history: the java.io edge
// carriers and the MumpsMainD readline fold; mumpsc/defines.h ->
// DefinesMisc.kt; sysparms/fcns/global/strmanip/libmpscpp/inline/
// keyfix -> their per-unit owner renders), using namespace std,
// the SQLITE define (the arm's sqlite backend, GlobalExtract
// precedent), LINEFEED '\012' (LINEFEED_D, DafInterpStubsT3:127),
// sys/time.h (the JVM time carriers), and the sigint/sym_
// prototypes (sigintDaf GlobalNodeStub:211, the roster row for
// sigint; symRetDaf InterpSym:109, roster row 279).
// ------------------------------------------------------------------

// unsigned char * VariableNotFound(long LineNumber, char * var)
// - vendor interp-sysfunc.cpp:230 (roster row 8 residue body).
// RELEASED from the MpstimeMain.kt:87 raise: the body lands at
// the released stub's name/signature (line: Int - the long fold
// ledgered; call-site verified).
fun variableNotFoundDaf(line: Int, name: String): Unit {
    println()
    print("*** Variable " + name + " not found in or near line " + line)
    println()
    sigintDaf(100)
    // return (unsigned char *) ""; - folds to Unit (call-site
    // verified void-style)
}

// unsigned char * VariableNotFound1(long LineNumber, unsigned
// char *var) - vendor :241. The constness twin; RELEASED from
// the MpstimeMain.kt:91 raise at the same name/signature.
fun variableNotFound1Daf(line: Int, name: String): Unit {
    println()
    print("*** Variable " + name + " not found in or near line " + line)
    println()
    sigintDaf(100)
}

// void ErrorMessage(const char * msg, long LineNumber) - vendor
// :251. RELEASED from the DafInterpStubsT3.kt:230 raise at the
// same name/signature (line: Int, the long fold ledgered).
fun errorMessageDaf(msg: String, line: Int): Unit {
    println()
    print("*** " + msg + " in or near line " + line)
    println()
    sigintDaf(100)
}

// void LocalData(unsigned char * tmp0, unsigned char * tmp2,
// struct MSV * svPtr) - vendor :791: the sym_(6,...) data relay.
fun localDataDaf(tmp0: CharArray, tmp2: CharArray, svPtr: DafMsv): Unit {
    symRetDaf(SYM_DATA_D, tmp0, 0, tmp2, 0, svPtr)
}

// void LocalOrder(unsigned char * tmp0, unsigned char * tmp1,
// unsigned char * tmp2, struct MSV * svPtr) - vendor :798: the
// $order() direction parse + the sym_(33,...) order relay.
// RELEASED from the BuildLocal.kt:37 raise (blame corrected to
// this TU; the Int return folds the vendor void - the BuildLocal
// arms call statement-style).
fun localOrderDaf(tmp0: CharArray, tmp1: CharArray, dir: CharArray,
        svPtr: DafMsv): Int {
    val dirS = DafCRuntime.cstring(dir)
    if (dirS.isEmpty()) svPtr.order = 1 // tmp2 == NULL fold
    else if (dirS == "1") svPtr.order = 1
    else if (dirS == "-1") svPtr.order = -1
    else errorMessageDaf("\u0024order() second argument incorrect",
            svPtr.LineNumber)
    symRetDaf(33, tmp0, 0, tmp1, 0, svPtr)
    return 0
}

// void LocalNext(unsigned char * tmp0, unsigned char * tmp1,
// struct MSV * svPtr) - vendor :813: the sym_(3,...) next relay.
fun localNextDaf(tmp0: CharArray, tmp1: CharArray, svPtr: DafMsv): Unit {
    symRetDaf(SYM_NEXT_D, tmp0, 0, tmp1, 0, svPtr)
}

// void GlobalNext(unsigned char * tmp0, unsigned char * tmp1,
// struct MSV * svPtr) - vendor :820: the Mglobal(NEXT,...) relay.
fun globalNextDaf(tmp0: CharArray, tmp1: CharArray, svPtr: DafMsv): Unit {
    MglobalDaf(NEXT_D, tmp0, tmp1, svPtr)
}

// void LocalGet(unsigned char * tmp0, unsigned char * tmp1,
// unsigned char * tmp2, struct MSV * svPtr) - vendor :923: the
// sym_(11,...) get with the default write-back on the miss.
fun localGetDaf(tmp0: CharArray, tmp1: CharArray, tmp2: CharArray?,
        svPtr: DafMsv): Unit {
    val r = symRetDaf(SYM_RET_NO_LBLS_D, tmp0, 0, tmp1, 0, svPtr)
    if (r == null) {
        // if (tmp2==NULL) strcpy(tmp1,""); else strcpy(tmp1,tmp2);
        val d = tmp2 ?: CharArray(0)
        var w = 0
        while (w < d.size && d[w] != NUL_D) {
            tmp1[w] = d[w]
            w++
        }
        tmp1[w] = NUL_D
    }
    // return; /* ans in tmp1 */
}

// void GlobalGet(unsigned char * tmp0, unsigned char * tmp1,
// unsigned char * tmp2, struct MSV * svPtr) - vendor :935: the
// Mglobal(RETRIEVE,...) get with the same default write-back.
fun globalGetDaf(tmp0: CharArray, tmp1: CharArray, tmp2: CharArray?,
        svPtr: DafMsv): Unit {
    if (MglobalDaf(RETRIEVE_D, tmp0, tmp1, svPtr) == 0) {
        val d = tmp2 ?: CharArray(0)
        var w = 0
        while (w < d.size && d[w] != NUL_D) {
            tmp1[w] = d[w]
            w++
        }
        tmp1[w] = NUL_D
    }
}

// (fullUnpad, vendor :969, the tenth residue body: rendered at
// InterpSysfuncUnpad.kt:66 - no duplicate body here)
