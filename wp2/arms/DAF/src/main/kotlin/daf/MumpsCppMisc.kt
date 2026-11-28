package daf

// R2 no-render render (2026-11-28, R2 tranche 4, roster row 21):
// mumps.cpp::<misc> (58 LOC, crosswalk B1): the FILE PRELUDE +
// inline helpers of the mumps driver TU, minus main (mumps.cpp::
// main, roster row 150, rendered at MumpsMainD.kt - the residue
// owns everything except the main body).
//
// PRELUDE LEDGER (the unit-155 precedent): the GPL banner + the
// Jan 10 2026 date line; the include ladder (mumpsc/defines.h ->
// DefinesMisc.kt, libmpscpp/config -> their per-unit owners,
// string/stdio -> the DafCRuntime carriers, readline/history ->
// the MumpsMainD JVM BufferedReader/ArrayList history fold,
// malloc -> the JVM allocator, sys/time -> the JVM time
// carriers, signal/semaphore -> the MpstimeMisc signal folds);
// #define SQLITE (the arm's sqlite backend).
//
// FILE-SCOPE GLOBALS:
// - int DBTimePulse: DECLARATION-ONLY dead global - grep-verified
//   the vendor corpus never reads or writes it past the
//   definition (mumps.cpp:47); no DAF seat (rows 6/22
//   declaration-only residue).
// - int DBSem: the mumps.cpp definition is the DISTINCT TWIN of
//   the mpstime.cpp DBSem (the carrier-twin discipline): the
//   DBSemD top-level (MpstimeMisc.kt:56) carries both - the
//   mumps.cpp main never touches it (the if(0) alarm slice is
//   constant-dead, the MumpsMainD row-46 fold).
//
// INLINE HELPERS:
// - char * pad(char * p, int x): right-space-pads to x over a
//   LOCAL out[512] and RETURNS IT - a dangling-return to a dead
//   stack frame (vendor UB). grep-verified NO caller exists in
//   the corpus (the lpad/linepadDaf family are different
//   bodies of other TUs); NO DAF seat, dead-helper ledger.
// - void SyncClock(): the DISTINCT TWIN of the mpstime.cpp
//   SyncClock (DBSem=1) - rides the syncClockD seat
//   (MpstimeMisc.kt:89, the carrier-twin precedent; the body is
//   statement-identical, one line).
// - unsigned int set_alarm(unsigned int seconds): the distinct
//   twin of the mpstime.cpp set_alarm (the itimerval disarm)
//   - rides the setAlarmD seat (MpstimeMisc.kt:97, the JVM
//   zero-timer fold ledger; the caller is main's constant-dead
//   if(0) slice, so the twin is unobservable either way).
//
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log row 155
// hit-reuse (the comment-only disposition); rows 6/22
// hit-reuse (the DBSem carrier-twin fold, the DBTimePulse
// declaration-only ledger); row 46 hit-reuse (the constant-dead
// alarm slice, the MumpsMainD precedent); row 56 hit-reuse (the
// pad dead-helper fold).
// Dafny: EXEMPT (declaration/twin residue; journal row).

// (no Kotlin emitted: the residue's callable elements ride
// standing seats (syncClockD/setAlarmD, the mpstime carrier
// twins); pad and DBTimePulse are dead declarations with no
// caller; main is the roster row 150 render)
