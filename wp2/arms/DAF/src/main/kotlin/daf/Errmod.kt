package daf

// R3 real render (2026-11-28, R3 tranche 4, roster row 70):
// compiler-sys1.c::errmod_ (109 LOC, crosswalk unit 87, complex
// stratum B3, daf_seq 302; vendor compiler-sys1.c:67, physically
// verified this session - vendor tarball sha256 621deb...ffdbe):
// the compiler error-message table: the msgnbr-1 switch mapping
// the compiler error codes to their texts, the default arm, and
// the trailing "\n*** %d %s" print of (msgnbr - 1) and the
// message. A REAL render, not a fold: the render-close plan
// assumed "errmod_ names E1-E37 already render in Prnterr.kt
// (row 37)" - VERIFIED FALSE this session: prnterrDaf carries
// the INTERPRETER table of interp-parse.cpp::prnterr ("Multiple
// adjacent operators" etc.); errmod_'s COMPILER table is a
// DISTINCT string set ("multiple operators", "expecting comma",
// "post-conditional error", the numeric fillers "21"/"22"/"28",
// "$text() not permitted in the compiler") rendered nowhere else
// in the arm (grep-verified). The existing fold ledger stands
// for the CALL SITES (CompilerMumpsMain.kt:1785 PARSE_ERR cell:
// the compiler-main call site folds errmod_(ierr) to the
// 9001/9002/9003/12 ladder; CompilerMumpsMain.kt:53 and the
// CompilerGlobalsExtMisc/CompilerGlobalsH owner-named notes)
// - this seat is the ROW-70 CLAIM the C-021 re-audit needs (the
// audit's "no seat found" was the name-matcher miss the C-020
// erratum flagged), body verbatim below.
//
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log row 37
// hit-reuse (the prnterrDaf switch idiom - the E-table precedent
// this table's kin; the banner keeps the vendor \n prefix);
// row 2 family hit-reuse (printf -> print, the stdout table of
// the compiler-side prints; the Getstr1 stderr-vs-stdout
// distinction ledgered - this seat is STDOUT, not stderr, per
// vendor printf); rows 81/56 hit-adapt (char msg[80] = "" rides
// the Kotlin String; the strcpy(msg,...) arms are the when-
// expression assignments).
// Dafny: EXEMPT (diagnostic printer; journal row).
//
// Vendor quirks kept verbatim:
// - cases 20/21/27 carry the NUMERIC FILLER texts "21", "22",
//   "28" (the vendor never wrote real messages for those codes -
//   kept, not "fixed").
// - the default arm printf("\n*** %d ", msgnbr, msg) passes msg
//   as an EXTRA argument the format never consumes (harmless C
//   varargs quirk; kept comment-only in the fold - the Kotlin
//   print binds the format's own arguments only).
// - the default arm RETURNS without the trailing print; the
//   fall-through cases print "\n*** %d %s" with (msgnbr - 1)
//   (the off-by-one display code, the vendor numbering quirk).
// - the msg local is declared/assigned but the default arm's
//   print leaves it EMPTY (""), the arms overwrite - the
//   initializer is the vendor's char msg[80] = "" shape.

fun errmodDaf(msgnbr: Int) {

    // char msg[80] = "";
    var msg: String = ""

    // switch (msgnbr - 1) - the vendor error-text table, verbatim
    msg = when (msgnbr - 1) {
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
        20 -> "21" // numeric filler (vendor quirk, kept)
        21 -> "22" // numeric filler (vendor quirk, kept)
        22 -> "symbol table full"
        23 -> "function argument error"
        24 -> "global not permitted"
        25 -> "file error"
        26 -> "Next/\$Order error"
        27 -> "28" // numeric filler (vendor quirk, kept)
        28 -> "break> at line:"
        29 -> "function not found"
        30 -> "program space exceeded"
        31 -> "stack overflow"
        32 -> "\$text() not permitted in the compiler"
        else -> {
            // default: printf("\n*** %d ", msgnbr, msg); return;
            // (the extra msg argument is the vendor varargs
            // quirk - the fold binds the format's own args)
            print("\n*** " + msgnbr + " ")
            return
        }
    }

    // printf("\n*** %d %s", msgnbr - 1, msg);
    print("\n*** " + (msgnbr - 1) + " " + msg)
    return
}
