package daf

// DAF global-node stub: the C++ "global" class of libmpscpp (the
// (unsigned char*)ref node with the vararg invoke and the tree members
// Count()/Min()/Transpose()) is machinery whose bodies live in roster
// units outside this tranche (or outside the corpus), so this tranche
// renders the call-shape the wrappers need, with per-member named
// owners (BASE-log rows 37/105 family: prototypes -> named-owner TODO
// stubs):
//   count()      - owner: libmpscpp.cpp global-class member (NOT a
//                  corpus unit; permanent stub unless a later batch
//                  renders the family)
//   min()        - owner: libmpscpp.cpp::global::Min (roster unit of
//                  batch 2; rendered when DAF reaches that batch cycle)
//   transpose()  - owner: libmpscpp.cpp global-class transpose member
//                  (not a corpus unit)
// The ctor takes the raw ref slice the vendor passes after the bypass
// (global a(&arg1[1]) bypasses the caret); the invoke takes the raw
// subscript slice (the vendor ctor parses the coded separators; the
// stub keeps the slice verbatim so the named-owner render can bind).
//
// R2 PROMOTIONS (2026-11-28, R2 tranche 2, rows 63/35): the backing
// roster units of the member family have all LANDED - MakeGlobal
// (row 199, makeGlobalD), the Order service (globalOrderD over
// cOrderD/MglobalDaf), the $data kernel (row 204,
// sysfuncGlobalDataD), GlobalData/Extract seats - so the string-arg
// invoke overloads (arities 1-10), order(dir), data()/dataInt() bind
// REAL bodies over them, the min/max/avg member-binding precedent.
// The vendor operator() family (libmpscpp.cpp:2739-2810, out of
// corpus) is exactly MakeGlobal(0, myname, "a,b,..", subs...) per
// arity - the fold maps each overload onto makeGlobalD with the
// receiver's myname (the vendor keeps myname - the bare name -
// distinct from ref; the node ctor gains the myname field defaulting
// to ref, the unit-14 conflation for bare nodes, and makeGlobalD
// passes its gblnme through). The no-arg invoke() STAYS RAISED: the
// vendor calls MakeGlobal(0,myname,"","\"") with an EMPTY vararg
// list against a 2-count key - undefined behavior vendor-side; the
// raise is the honest fold. count()/transpose()/kill() seat
// history unchanged.

class MpsGlobalNode(val ref: String, val myname: String = ref) {
    // RELEASED (R2 tranche 2): the vendor string-arg operator()
    // (libmpscpp.cpp:2751) is MakeGlobal(0,myname,"a",a.c_str()) -
    // the makeGlobalD fold over the row-199 unit.
    operator fun invoke(sub: String): MpsGlobalNode =
        makeGlobalD(0, myname, "a", sub)

    fun count(): Double =
        throw NotImplementedError(
            "global.Count member: out-of-scope owner (libmpscpp.cpp global class)")

    // min() RELEASED (R1 stub-completion 2026-11-28, tranche 5):
    // roster row 51; real body at GlobalMin.kt (globalMinD, the
    // unit-171 Max sibling walk); the Min.kt unit-99 wrapper call
    // sites resolve here.
    fun min(): Double = globalMinD(this)

    fun transpose(b: MpsGlobalNode) {
        throw NotImplementedError(
            "global.Transpose member: out-of-scope owner (libmpscpp.cpp global class)")
    }

    // -- T2 seat additions (raised by the Centroid render, unit 112) --

    // Node data payload (BASE-log row 54 hit-reuse: "var value covers
    // operator="); the assignment forms B(bb)=X render as value stores.
    var value: String = ""

    // global() - the no-arg operator() fold (the B() of B().Kill()):
    // STAYS RAISED (R2 tranche 2 promotion note): the vendor calls
    // MakeGlobal(0,myname,"","\"") with an EMPTY vararg list against a
    // 2-count key - undefined behavior vendor-side; the raise is the
    // honest fold of the UB.
    operator fun invoke(): MpsGlobalNode =
        throw NotImplementedError(
            "global node invoke (no-arg): out-of-scope owner (libmpscpp.cpp global class; the vendor MakeGlobal call reads an empty va_list - UB)")

    // Two-subscript invoke (Centroid's (*this)(aa,bb) form): RELEASED
    // (R2 tranche 2) - the vendor :2756 operator() is
    // MakeGlobal(0,myname,"a,b",a,b); the makeGlobalD fold over the
    // row-199 unit.
    operator fun invoke(a: String, b: String): MpsGlobalNode =
        makeGlobalD(0, myname, "a,b", a, b)

    // Three..ten-arg invokes: RELEASED (R2 tranche 2, the same fold
    // per arity, vendor :2761-2807) - the R2 TreePrint render (row
    // 35) needs the full 1-10 lattice; the key strings are the
    // vendor's literal name lists verbatim.
    operator fun invoke(a: String, b: String, c: String): MpsGlobalNode =
        makeGlobalD(0, myname, "a,b,c", a, b, c)
    operator fun invoke(a: String, b: String, c: String, d: String): MpsGlobalNode =
        makeGlobalD(0, myname, "a,b,c,d", a, b, c, d)
    operator fun invoke(a: String, b: String, c: String, d: String,
                        e: String): MpsGlobalNode =
        makeGlobalD(0, myname, "a,b,c,d,e", a, b, c, d, e)
    operator fun invoke(a: String, b: String, c: String, d: String,
                        e: String, f: String): MpsGlobalNode =
        makeGlobalD(0, myname, "a,b,c,d,e,f", a, b, c, d, e, f)
    operator fun invoke(a: String, b: String, c: String, d: String,
                        e: String, f: String, g: String): MpsGlobalNode =
        makeGlobalD(0, myname, "a,b,c,d,e,f,g", a, b, c, d, e, f, g)
    operator fun invoke(a: String, b: String, c: String, d: String,
                        e: String, f: String, g: String, h: String): MpsGlobalNode =
        makeGlobalD(0, myname, "a,b,c,d,e,f,g,h", a, b, c, d, e, f, g, h)
    operator fun invoke(a: String, b: String, c: String, d: String,
                        e: String, f: String, g: String, h: String,
                        i: String): MpsGlobalNode =
        makeGlobalD(0, myname, "a,b,c,d,e,f,g,h,i", a, b, c, d, e, f, g, h, i)
    operator fun invoke(a: String, b: String, c: String, d: String,
                        e: String, f: String, g: String, h: String,
                        i: String, j: String): MpsGlobalNode =
        makeGlobalD(0, myname, "a,b,c,d,e,f,g,h,i,j",
                a, b, c, d, e, f, g, h, i, j)

    // Order(dir) - the \u0024ORDER walk member; RELEASED (R2 tranche 2):
    // the vendor Order member resolves through the globalOrderD
    // service (cOrderD over MglobalDaf ORDERNEXT/ORDERPREV); the sv
    // binding DafInterpState.svPtr per the max member rule.
    fun order(dir: Int): String =
        globalOrderD(this, dir, DafInterpState.svPtr)

    // dataInt() - the vendor int global::Data() member (:3669),
    // RELEASED (R2 tranche 2): the static tmp[4] carrier, the 3-arg
    // GlobalData service (sysfuncGlobalDataD of the row-204 render)
    // over the ref key, the atol tail. First binding: the R2
    // TreePrint render (row 35).
    fun dataInt(): Int {
        val tmp = CharArray(4) // static char tmp[4];
        sysfuncGlobalDataD(ref.toCharArray(), tmp, DafInterpState.svPtr)
        return atolD(DafCRuntime.cstring(tmp)).toInt() // i=atol(tmp); return (int) i;
    }

    // Data() - the Boolean C-truth fold of the same member (the
    // Centroid call shape !B.Data()); RELEASED with dataInt: the
    // $data value nonzero == has-data.
    fun data(): Boolean = dataInt() != 0

    // Kill() - the kill member. Owner: the libmpscpp.cpp global-class
    // Kill member.
    fun kill() {
        throw NotImplementedError(
            "global.Kill member: out-of-scope owner (libmpscpp.cpp global class)")
    }

    // -- T3 seat addition (raised by the unit-120 libmpscpp.cpp::<misc-9>
    // TermCorrelate wrapper render) --

    // TermCorrelate(b) - the term-correlate member (row 105 node model).
    // Owner: libmpscpp.cpp global class TermCorrelate (kin of roster unit
    // libmpscpp.cpp::global::TermCorrelate, batch-1 core).

    // -- T1 seat addition (raised by the unit-130 libmpscpp.cpp::Avg
    // render, DAF B5) --

    // Avg(sub) - the average member (row 54/105 node model). The C++
    // a(sub).Avg() invoke folds onto the node + subscript shape.
    // RELEASED batch 9 unit 263 (roster row 263; libmpscpp.cpp::
    // global::Avg): real body in LibmpscppGlobalAvg.kt (the TAG
    // CORRECTION note there; the "not a corpus unit" blame is
    // superseded); the member walks the receiver ref, the sub
    // argument keeps the unit-130 ctor/invoke binding.
    fun avg(sub: String): Double = globalAvgD(this)

    // -- T5 seat additions (R1 stub-completion 2026-11-28, tranche 5) --

    // Max() - the max member: kin owner libmpscpp.cpp::global::Max
    // (roster row 170) RELEASED earlier at GlobalMax.kt
    // (globalMaxD); this seat binds the maxW wrapper reach (row
    // 89). The sv binding DafInterpState.svPtr per the Avg member
    // rule (the vendor member reads the TU svPtr).
    fun max(): Double = globalMaxD(this, DafInterpState.svPtr)

    // Multiply(b, c) - the matrix-multiply member (roster row 42):
    // RELEASED at GlobalMultiply.kt (globalMultiplyD, the
    // member form of the landed unit-141 walk); the multiplyW
    // dispatcher (row 49) reaches it as a.Multiply(b,c).
    fun multiply(b: MpsGlobalNode, c: MpsGlobalNode) {
        globalMultiplyD(this, b, c)
    }

    // -- R2 seat additions (R2 no-render tranche 2, 2026-11-28) --

    // Extract(st, ln) - the $EXTRACT member (roster row 63):
    // RELEASED at GlobalExtract.kt (globalExtractD, the
    // retrieve+Mltoa+extractD slice); the sv binding
    // DafInterpState.svPtr per the max member rule.
    fun extract(st: Int, ln: Int): String =
        globalExtractD(this, st, ln, DafInterpState.svPtr)

    // TreePrint(i, c) - the tree dumper member (roster row 35):
    // RELEASED at GlobalTreePrint.kt (globalTreePrintD, the
    // ten-level Order/Data walk); the sv binding as above.
    fun treePrint(i: Int, c: Char) {
        globalTreePrintD(this, i, c, DafInterpState.svPtr)
    }

    fun termCorrelate(b: MpsGlobalNode) {
        throw NotImplementedError(
            "global.TermCorrelate member: out-of-scope owner (libmpscpp.cpp global class TermCorrelate; kin of roster unit TermCorrelate)")
    }
}

// sigint(int) - owner interp-sysfunc.cpp::sigint (roster batch-7 unit for
// the DOC cycle; named owner stub; Transpose calls it with code 100).
// sigintDaf SEAT RELEASED (DAF B7 T3, unit 211): delegates to
// the real body at InterpSysfuncSigint.kt (sigintD); owner
// interp-sysfunc.cpp::sigint = roster unit 211 of THIS batch (the
// earlier DOC-cycle note and the StrmanipMisc ledger tag that
// read "batch 10" were wrong; StrmanipMisc corrected in the same
// push). Call sites resolve with the same (Int) code shape.
fun sigintDaf(code: Int): Unit = sigintD(code)

