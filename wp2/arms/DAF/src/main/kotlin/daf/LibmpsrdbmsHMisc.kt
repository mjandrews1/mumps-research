package daf

// R2 no-render render (2026-11-28, R2 tranche 1, roster row 25):
// include/mumpsc/libmpsrdbms.h::<misc> (18 LOC, crosswalk B1):
// the SQL string-database library header residue: the GPL banner
// (not replicated - the residue precedent), the RDBMSLIB_H
// include guard, the eight C preprocessor macros, and the eight
// function prototypes. The 18 physical LOC are the non-comment
// lines: #ifndef RDBMSLIB_H, #define RDBMSLIB_H, the eight
// #define macro lines, the eight char * prototypes, and #endif.
// All derived from the pristine vendor source this session
// (vendor tarball sha256 621deb...ffdbe; physically verified).
//
// Macro ledger (the macros are arg-prepend sugar: each folds the
// empty-string argv onto the library call form):
// - SELECT(arr,out,exp)      -> Select(svPtr,"",arr,out,exp)
// - PRINT(arr,exp)           -> Print(svPtr,"",arr,exp)
// - UNION(arr1,arr2,out)     -> Union(svPtr,"",arr1,arr2,out)
// - PROJECT(arr,out,cols)    -> Project(svPtr,"",arr,out,cols)
// - SUBTRACT(arr,sub,out)    -> Subtract(svPtr,"",arr,sub,out)
// - INTERSECT(arr,sub,out)   -> Intersect(svPtr,"",arr,sub,out)
// - JOIN(arr1,arr2,out,exp)  -> Join(svPtr,"",arr1,arr2,out,exp)
// In the DAF model bag the macro family has NO caller: the
// SELECT-style surface reaches the DAF tree only through the
// generated-code _select runtime (interp-select.cpp::<misc>,
// InterpSelectMisc.kt, roster row 284) and the sql command
// (rdbms-if.c::sql, InterpSql.kt, roster row 126) - neither
// consumes the header macros (they are C-source convenience
// sugar over the libmpsrdbms call form, not a runtime path).
// Comment-only disposition, the RdbmsConfigD precedent for
// non-called config surface.
//
// Prototype ledger: the eight char * prototypes plus TablePrint
// name the rdbms-if.c function family (bodies physically in
// rdbms-if.c; NOT roster units - the corpus carries only the
// rdbms-if.c::<misc> residue and rdbms-if.c::sql, both already
// rendered: RdbmsIfMisc.kt roster row 116 and InterpSql.kt
// roster row 126). No DAF seat is owed for the family bodies
// under the C-020 adjudication; the prototypes resolve to their
// named out-of-corpus owners (the named-owner discipline).
//
// No runtime seat: the chunk carries no function bodies or
// file-scope definitions. Consults (2026-11-28T00:00:00Z,
// nominal): BASE-log row 37 hit-reuse (header residue -> KDoc
// disposition ledger; the CompilerFcninitMisc unit-155
// precedent), rows 39/78 hit-adapt (the include guard is
// preprocessor-only - h018 not triggered: no conditional body
// resolves against the reference build; the guard names the
// header identity only).
// Dafny: EXEMPT (declaration residue; journal row).

// (no Kotlin emitted: the unit's model bag is empty of callable
// surface - the macro family has no DAF caller and the prototype
// owners are out-of-corpus; all 18 physical lines are
// guard/macros/prototypes)
