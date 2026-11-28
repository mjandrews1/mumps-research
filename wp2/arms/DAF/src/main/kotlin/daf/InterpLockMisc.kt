package daf

import java.io.RandomAccessFile

// R2 no-render render (2026-11-28, R2 tranche 4, roster row 39):
// interp-lock.cpp::<misc> (97 LOC, vendor interp-lock.cpp whole
// file minus banner): the LOCKFILE lock service pair, cleanLocks
// (:47) and makeLock (:82), plus the prelude ledger (LOCKFILE,
// includes, the makeLock/cleanLocks prototypes, the NFS warning).
// The DAF seats makeLockDaf/cleanLocksDaf were RAISED stubs
// (DafInterpStubsT3.kt:238/242, blame "lock service helper, not
// a corpus unit") with REAL call sites (LibmpscppMisc6 the LOCK
// command arm, cleanLocksAllD the CleanLocks relay) - both
// RELEASED at this render onto the bodies below (the pmD
// precedent: the stub lattice resolves when the owning row
// renders).
//
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows 6/22
// hit-reuse (the file-scope statics fold per the InterpNative-
// btreeMisc row-273 precedent; the LOCKFILE constant is a const
// pin); row 46 hit-adapt (the POSIX open/read/write/lseek/chmod
// surface folds onto java.io.RandomAccessFile over the same
// path - the MumpsMainD readline JVM-fold precedent; O_EXCL|O_RDWR
// then O_CREAT|O_EXCL|O_RDWR collapses to "rw" + create-on-
// miss, DOCUMENTED DIVERGENCE: the JVM carrier has no exclusive
// create race guard, the single-process smoke domain makes the
// race unobservable); rows 99/100 hit-reuse (the char* returns
// fold to String - "0"/"1" - per the row-56 family); row 155
// hit-reuse (the prelude disposition precedent).
//
// Vendor quirks kept verbatim: (1) the record blank writes
// pid[0..14]=' ' then pid[15]=0 and ref[0..510]=' ' then
// ref[511]=0 - the j loops leave j at the LAST index after the
// for (j=0;j<15;j++) foot, so buf.pid[j] is pid[15] (kept - the
// blanked record is 15 spaces + NUL, 511 spaces + NUL); (2)
// makeLock's match test is the three-way OR: strcmp(buf.ref,ref)
// OR strncmp(buf.ref,ref,strlen(buf.ref)-1) OR strncmp(buf.ref,
// ref,strlen(ref)-1) - the two prefix arms compare minus the
// blank/NUL tail (kept verbatim; on the blanked record the
// strlen(buf.ref) is 0 after the NUL... the C strncmp with
// strlen 0 compares nothing and returns 0, i.e. a BLANK record
// MATCHES any ref - the vendor quirk that the second rewind
// scan then re-finds; kept, ledger); (3) the makeLock '-' arm
// blanks only ref[0]/pid[0] (single-space stubs, not the full
// blank of cleanLocks) - kept; (4) the '-' arm fdopen/ftell
// dance (L=ftell-sizeof(rec)) is the same back-one-record seek,
// rendered as the seek - (kept, the ftell-after-read position
// fold); (5) makeLock's initializer buf = {"               ",
// "               "} sets ONLY the first 15/16 bytes of each
// field (the trailing ref bytes are UNINITIALIZED C stack) - the
// render zeroes the whole record first (the H-013 stack-read
// divergence ledger); (6) LOCKFILE is /tmp/Mumps.Locks - a
// DIFFERENT file than the CleanAllLocks ./Mumps.Locks remove of
// libmpscpp.cpp:3535 (vendor divergence, both kept at their
// vendor paths; the DAF cleanAllLocksD already carries the
// ./Mumps.Locks pin).
// Dafny: EXEMPT (POSIX lockfile I/O; journal row).

private const val LOCKFILE_D = "/tmp/Mumps.Locks" // #define LOCKFILE
private const val REC_LEN_D = 528 // struct rec { char pid[16]; char ref[512]; }

// open(LOCKFILE, O_EXCL|O_RDWR); if (i<0) open(O_CREAT|O_EXCL|
// O_RDWR, 0666); if (i<0) return NULL - the JVM "rw" fold with
// create-on-miss (the race-guard divergence ledgered above).
private fun openLockfileD(): RandomAccessFile? {
    return try {
        val f = RandomAccessFile(LOCKFILE_D, "rw")
        f
    } catch (e: java.io.IOException) {
        null
    }
}

// read one 528-byte record; returns null at EOF (read()==0).
private fun readRecD(f: RandomAccessFile): ByteArray? {
    val b = ByteArray(REC_LEN_D)
    var n = 0
    while (n < REC_LEN_D) {
        val r = f.read(b, n, REC_LEN_D - n)
        if (r < 0) {
            if (n == 0) return null // read(...) != 0 loop exit
            break // partial record: the C read returns short too
        }
        n += r
    }
    return b
}

// struct rec field accessors: pid [0,16), ref [16,528)
private fun recPidD(b: ByteArray, i: Int): Byte = b[i]
private fun recSetPidD(b: ByteArray, i: Int, v: Byte) { b[i] = v }
private fun recRefD(b: ByteArray, i: Int): Byte = b[16 + i]
private fun recSetRefD(b: ByteArray, i: Int, v: Byte) { b[16 + i] = v }

// the NUL-clipped cstring of a record field (strcmp domain)
private fun fieldStrD(b: ByteArray, off: Int, len: Int): String {
    val sb = StringBuilder()
    for (i in 0 until len) {
        val c = b[off + i]
        if (c.toInt() == 0) break
        sb.append(c.toInt().toChar())
    }
    return sb.toString()
}

// char *cleanLocks(char * pid) - vendor :47: remove this
// process's locks. RELEASED from the DafInterpStubsT3.kt:242
// raise at the same name/signature (returns "1"; the Unit fold
// at the stub signature stays - call-site verified
// statement-style over cleanLocksAllD).
fun cleanLocksDaf(a: String): Unit {
    val f = openLockfileD()
    if (f == null) return // return (char *) "0";

    // while (read(i,&buf,sizeof(struct rec))!=0): scan records;
    // pid match -> seek back one record, blank it, rewrite
    var buf = readRecD(f)
    while (buf != null) {
        if (fieldStrD(buf, 0, 16) == a) { // strcmp(buf.pid,pid)==0
            f.seek(f.filePointer - REC_LEN_D) // lseek(-rec,SEEK_CUR)
            for (j in 0 until 15) recSetPidD(buf, j, ' '.code.toByte())
            recSetPidD(buf, 15, 0) // buf.pid[15]='\0' (quirk 1)
            for (j in 0 until 511) recSetRefD(buf, j, ' '.code.toByte())
            recSetRefD(buf, 511, 0)
            f.write(buf) // write(i,&buf,sizeof(struct rec))
        }
        buf = readRecD(f)
    }

    // chmod(LOCKFILE,0666); close(i);
    try { f.close() } catch (e: java.io.IOException) {}
    // return (char *) "1";
}

// char *makeLock(char *ref, char *code, char *pid, char Lf,
// char * timeout) - vendor :82. RELEASED from the
// DafInterpStubsT3.kt:238 raise at the same name/signature.
fun makeLockDaf(a: String, b: String, c: String, d: Char, e: String): String {
    val f = openLockfileD()
    if (f == null) return "0"

    val refA = a.toByteArray()
    val pidA = c.toByteArray()

    // while (read(i,&buf,sizeof(struct rec))!=0): the match scan.
    // The three-way OR kept verbatim (quirk 2): strcmp==0 OR
    // strncmp(...,strlen(buf.ref)-1)==0 OR strncmp(...,
    // strlen(ref)-1)==0 - the strncmp n<=0 arms (the blank
    // record) return 0 = MATCH, vendor quirk
    var buf = readRecD(f)
    while (buf != null) {
        val bufRef = fieldStrD(buf, 16, 512)
        val cmp = (bufRef == a) ||
                strncmp0D(bufRef, a, bufRef.length - 1) ||
                strncmp0D(bufRef, a, a.length - 1)
        if (cmp) {
            // strncmp prefix arms kept verbatim (quirk 2): the
            // C strncmp(x,y,n) with n==0 returns 0 (match); the
            // render binds the same match on the empty-carrier
            if (d == '-') {
                // the unlock arm
                if (fieldStrD(buf, 0, 16) != c) { // pid mismatch
                    try { f.close() } catch (e2: java.io.IOException) {}
                    return "0"
                }
                // fdopen/ftell/L back-one-record seek (quirk 4)
                f.seek(f.filePointer - REC_LEN_D)
                recSetRefD(buf, 0, ' '.code.toByte()) // buf.ref[0]=' '
                recSetPidD(buf, 0, ' '.code.toByte()) // buf.pid[0]=' '
                f.write(buf)
                try { f.close() } catch (e2: java.io.IOException) {}
                return "1"
            }
            try { f.close() } catch (e2: java.io.IOException) {}
            return "0" // lock fails
        }
        buf = readRecD(f)
    }

    // rewind; find the first blank record ("     " 5-space prefix)
    f.seek(0)
    buf = readRecD(f)
    while (buf != null) {
        if (fieldStrD(buf, 16, 512).length >= 5 &&
                bufRef5PrefixBlankD(buf)) {
            f.seek(f.filePointer - REC_LEN_D)
            break
        }
        buf = readRecD(f)
    }
    if (buf == null) {
        // scan ended at EOF: the vendor while loop leaves the fd
        // AT EOF and the add-lock write below APPENDS (the C
        // write at EOF extends the file); the render keeps the
        // append position (no seek back)
    }
    val rec = buf ?: ByteArray(REC_LEN_D)

    // blank-fill the record, strcpy the pid and ref, append
    for (j in 0 until 15) recSetPidD(rec, j, ' '.code.toByte())
    recSetPidD(rec, 15, 0)
    for (j in 0 until 511) recSetRefD(rec, j, ' '.code.toByte())
    recSetRefD(rec, 511, 0)
    var w = 0
    while (w < pidA.size && w < 15) { recSetPidD(rec, w, pidA[w]); w++ }
    recSetPidD(rec, w, 0) // strcpy's terminating NUL (smoke-found:
    // without it the pid field runs on as spaces and the
    // strcmp/unlock arms never match)
    w = 0
    while (w < refA.size && w < 511) { recSetRefD(rec, w, refA[w]); w++ }
    recSetRefD(rec, w, 0) // strcpy's terminating NUL
    f.write(rec) // add lock

    try { f.close() } catch (e2: java.io.IOException) {}
    return "1"
}

// strncmp(x,y,n)==0 over the NUL-clipped cstring domain: n<=0
// returns MATCH (the C strncmp zero-length quirk the blank
// record rides)
private fun strncmp0D(x: String, y: String, n: Int): Boolean {
    if (n <= 0) return true
    for (i in 0 until n) {
        if (i >= x.length && i >= y.length) return true // both NUL
        if (i >= x.length || i >= y.length) return false
        if (x[i] != y[i]) return false
    }
    return true
}

// strncmp(buf.ref,"     ",5)==0 - the blank-record probe of the
// rewind scan
private fun bufRef5PrefixBlankD(buf: ByteArray): Boolean {
    for (i in 0 until 5) {
        if (recRefD(buf, i).toInt() != ' '.code) return false
    }
    return true
}

// ------------------------------------------------------------------
// PRELUDE LEDGER (no new code): the LGPL banner (not replicated),
// the lock.c file comment, LOCKFILE "/tmp/Mumps.Locks" (const
// pin above), the include ladder (stdio/stdlib/string/ctype/
// math/time, sys types/stat/fcntl, unistd vs io.h, defines/fcns/
// global owners), the makeLock/cleanLocks prototypes (also
// prototyped at interp-parse.cpp:96-98 and the mpstime.cpp::<misc>
// prelude roster - the prototype family ledger), and the NFS
// warning comment (the POSIX advisory-lock caveat, source
// residue).
// ------------------------------------------------------------------
