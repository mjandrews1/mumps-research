package daf

// R2 no-render render (2026-11-28, R2 tranche 2, roster row 35):
// libmpscpp.cpp::global::TreePrint (116 LOC, vendor :1831): the
// ten-level global-tree dumper: walks Order(1) at every level
// depth a0..a9, printing each subscript indented by level copies
// of the caller-supplied indent string (itself i copies of the
// caller-supplied char), appending =value when the $data probe
// says data (1 or 11), and descending while $data says pointer
// (>= 2).
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 6/22
// hit-reuse (the node model: the invoke folds are the R2
// PROMOTIONS of GlobalNodeStub.kt - the vendor operator() family
// is exactly MakeGlobal(0,myname,"a,b,..",subs...) per arity, so
// invoke(1..10) bind makeGlobalD, order(dir) binds the
// globalOrderD service, and dataInt() is the vendor Data()
// member over the RELEASED sysfuncGlobalDataD kernel with the
// atol tail), row 54 hit-adapt (cout << (*this)(subs) - the
// global-to-string conversion - folds onto the RETRIEVE helper
// below, the mstring::Assign(global) shape with the
// GLOBAL_NOT_FOUND throw; the throw path is unreachable under
// the i==1||i==11 data gate, kept anyway per the vendor), row 97
// hit-reuse (cout/endl -> System.out.print with \n).
// Vendor quirks kept verbatim: (1) the a8 Order call OMITS a1 -
// (*this)(a0,a2,a3,a4,a5,a6,a7,a8) at the eighth level walks a
// DIFFERENT subtree than the eq/Data lines that follow it (which
// use the full a0..a8 path); kept verbatim as the vendor bug; (2)
// the a8 and a9 levels print the subscript with endl BEFORE
// reading Data, so the =value line lands on its own line (the
// other levels print value inline); (3) the a6/a7 levels carry a
// SECOND Data()<2 probe after the i<2 test (a redundant re-query
// of the same node - the vendor re-calls Data() twice); (4) the
// degenerate `for (i=0; i<k; i++) cout << indent;` loops reuse
// the i parameter as their counter - the Data() read overwrites
// i right after, so the fold uses a fresh loop var with the
// vendor shape comment; (5) the `if (i!=0)` indent build uses
// the PARAMETER i, the later Data reads clobber it; (6) level 0
// prints NO indent (the vendor has no loop there).
// Dafny: EXEMPT (tree walk over the promoted node seats; journal
// row).

fun globalTreePrintD(node: MpsGlobalNode, iIn: Int, c: Char,
                      sv: DafMsv) {

    var i = iIn // int i (the parameter doubles as the Data carrier)
    var indent = "" // string indent=""
    val eq = "=" // eq="="
    var a0 = ""
    var a1 = ""
    var a2 = ""
    var a3 = ""
    var a4 = ""
    var a5 = ""
    var a6 = ""
    var a7 = ""
    var a8 = ""
    var a9 = ""

    if (i != 0) { // if (i!=0)
        for (j in 0 until i) indent = indent + c // for (j=0; j<i; j++)
    }

    a0 = ""

    while (true) {

        // a0= (string) (*this)(a0).Order(1);
        a0 = node.invoke(a0).order(1)

        if (a0 == "") break

        System.out.print(a0) // cout << a0 ;
        // i=(*this)(a0).Data();
        i = node.invoke(a0).dataInt()

        if (i == 1 || i == 11)
            System.out.print(eq + nodeValueD(node.invoke(a0), sv) + "\n")
        else
            System.out.print("\n")

        if (i < 2) continue

        a1 = ""

        while (true) {

            // a1= (string) (*this)(a0,a1).Order(1);
            a1 = node.invoke(a0, a1).order(1)

            if (a1 == "") break

            for (ii in 0 until 1) System.out.print(indent) // for (i=0; i<1; i++)

            System.out.print(a1) // cout << a1 ;
            // i=(*this)(a0,a1).Data();
            i = node.invoke(a0, a1).dataInt()

            if (i == 1 || i == 11)
                System.out.print(eq + nodeValueD(node.invoke(a0, a1), sv) + "\n")
            else
                System.out.print("\n")

            if (i < 2) continue

            a2 = ""

            while (true) {

                // a2= (string) (*this)(a0,a1,a2).Order(1);
                a2 = node.invoke(a0, a1, a2).order(1)

                if (a2 == "") break

                for (ii in 0 until 2) System.out.print(indent) // for (i=0; i<2; i++)

                System.out.print(a2) // cout << a2 ;
                i = node.invoke(a0, a1, a2).dataInt()

                if (i == 1 || i == 11)
                    System.out.print(eq + nodeValueD(node.invoke(a0, a1, a2), sv) + "\n")
                else
                    System.out.print("\n")

                if (i < 2) continue

                a3 = ""

                while (true) {

                    // a3= (string) (*this)(a0,a1,a2,a3).Order(1);
                    a3 = node.invoke(a0, a1, a2, a3).order(1)

                    if (a3 == "") break

                    for (ii in 0 until 3) System.out.print(indent)

                    System.out.print(a3)
                    i = node.invoke(a0, a1, a2, a3).dataInt()

                    if (i == 1 || i == 11)
                        System.out.print(eq + nodeValueD(node.invoke(a0, a1, a2, a3), sv) + "\n")
                    else
                        System.out.print("\n")

                    if (i < 2) continue

                    a4 = ""

                    while (true) {

                        // a4= (string) (*this)(a0,a1,a2,a3,a4).Order(1);
                        a4 = node.invoke(a0, a1, a2, a3, a4).order(1)

                        if (a4 == "") break

                        for (ii in 0 until 4) System.out.print(indent)

                        System.out.print(a4)
                        i = node.invoke(a0, a1, a2, a3, a4).dataInt()

                        if (i == 1 || i == 11)
                            System.out.print(eq + nodeValueD(node.invoke(a0, a1, a2, a3, a4), sv) + "\n")
                        else
                            System.out.print("\n")

                        if (i < 2) continue

                        a5 = ""

                        while (true) {

                            // a5= (string) (*this)(a0,a1,a2,a3,a4,a5).Order(1);
                            a5 = node.invoke(a0, a1, a2, a3, a4, a5).order(1)

                            if (a5 == "") break

                            for (ii in 0 until 5) System.out.print(indent)

                            System.out.print(a5)
                            i = node.invoke(a0, a1, a2, a3, a4, a5).dataInt()

                            if (i == 1 || i == 11)
                                System.out.print(eq + nodeValueD(node.invoke(a0, a1, a2, a3, a4, a5), sv) + "\n")
                            else
                                System.out.print("\n")

                            if (i < 2) continue

                            // if ((*this)(a0,a1,a2,a3,a4,a5).Data()<2) continue;
                            if (node.invoke(a0, a1, a2, a3, a4, a5).dataInt() < 2) continue

                            a6 = ""

                            while (true) {

                                // a6= (string) (*this)(a0,a1,a2,a3,a4,a5,a6).Order(1);
                                a6 = node.invoke(a0, a1, a2, a3, a4, a5, a6).order(1)

                                if (a6 == "") break

                                for (ii in 0 until 6) System.out.print(indent)

                                System.out.print(a6)
                                i = node.invoke(a0, a1, a2, a3, a4, a5, a6).dataInt()

                                if (i == 1 || i == 11)
                                    System.out.print(eq + nodeValueD(node.invoke(a0, a1, a2, a3, a4, a5, a6), sv) + "\n")
                                else
                                    System.out.print("\n")

                                if (i < 2) continue

                                // if ((*this)(a0,a1,a2,a3,a4,a5,a6).Data()<2) continue;
                                if (node.invoke(a0, a1, a2, a3, a4, a5, a6).dataInt() < 2) continue

                                a7 = ""

                                while (true) {

                                    // a7= (string) (*this)(a0,a1,a2,a3,a4,a5,a6,a7).Order(1);
                                    a7 = node.invoke(a0, a1, a2, a3, a4, a5, a6, a7).order(1)

                                    if (a7 == "") break

                                    for (ii in 0 until 7) System.out.print(indent)

                                    System.out.print(a7)
                                    i = node.invoke(a0, a1, a2, a3, a4, a5, a6, a7).dataInt()

                                    if (i == 1 || i == 11)
                                        System.out.print(eq + nodeValueD(node.invoke(a0, a1, a2, a3, a4, a5, a6, a7), sv) + "\n")
                                    else
                                        System.out.print("\n")

                                    if (i < 2) continue

                                    a8 = ""

                                    while (true) {

                                        // a8= (string) (*this)(a0,a2,a3,a4,a5,a6,a7,a8).Order(1);
                                        // (the a1 OMITS - vendor quirk 1, kept verbatim)
                                        a8 = node.invoke(a0, a2, a3, a4, a5, a6, a7, a8).order(1)

                                        if (a8 == "") break

                                        for (ii in 0 until 8) System.out.print(indent)

                                        // cout << a8 << endl; (the endl BEFORE the
                                        // Data read - vendor quirk 2)
                                        System.out.print(a8 + "\n")
                                        i = node.invoke(a0, a1, a2, a3, a4, a5, a6, a7, a8).dataInt()

                                        if (i == 1 || i == 11)
                                            System.out.print(eq + nodeValueD(node.invoke(a0, a1, a2, a3, a4, a5, a6, a7, a8), sv) + "\n")
                                        else
                                            System.out.print("\n")

                                        if (i < 2) continue

                                        a9 = ""

                                        while (true) {

                                            // a9= (string) (*this)(a0,a1,a2,a3,a4,a5,a6,a7,a8,a9).Order(1);
                                            a9 = node.invoke(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9).order(1)

                                            if (a9 == "") break

                                            for (ii in 0 until 9) System.out.print(indent)

                                            // cout << a9 << endl; (quirk 2 shape)
                                            System.out.print(a9 + "\n")
                                            i = node.invoke(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9).dataInt()

                                            if (i == 1 || i == 11)
                                                System.out.print(eq + nodeValueD(node.invoke(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9), sv) + "\n")
                                            else
                                                System.out.print("\n")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// (string)(*this)(subs) - the global-to-string conversion of the eq
// prints (the mstring::Assign(global) shape: RETRIEVE over the ref
// carrier; the f==0 miss arm is the GLOBAL_NOT_FOUND throw, kept
// even though the Data()==1||11 gate makes it unreachable per the
// vendor quirk ledger note)
private fun nodeValueD(n: MpsGlobalNode, sv: DafMsv): String {

    val tmp = CharArray(STR_MAX_DAF) // char gtmp[STR_MAX]

    val f = MglobalDaf(RETRIEVE_D, n.ref.toCharArray(), tmp, sv)

    if (f == 0) {
        GlobalExceptionCodeD = GLOBAL_NOT_FOUND_D
        throw MumpsGlobalExceptionD("global.TreePrint: value not found")
    }

    return DafCRuntime.cstring(tmp)
}
