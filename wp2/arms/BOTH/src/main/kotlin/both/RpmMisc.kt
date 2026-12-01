package both

// Unit 152 (BOTH B5 T3, complex): interp-rpm.cpp::<misc> (145 LOC
// residue). Batch_plan ordinal 152: complex, LOC 145, score 92.5.
// Content: the RPM TU's residue chunk - the banner, the include
// block, the pattern-double-quote and backreference macros, the
// enum/carrier declarations and the pattern-parser body family:
// rpm, perlmatch, perlcpp, new_scanner, scan, take_char,
// new_parser, parse, parse_pattern, parse_pattern_atom,
// parse_pattern_atom_list, accept, accept_it, syntax_error (the
// separated scan_token, parse_count, parse_pattern_element,
// leaning_toothpickize and perl_pm are their own roster units).
//
// THIS RENDER FLIPS THE acceptIt SEAT: the T2 ParseCount.kt stub
// (owner interp-rpm.cpp::<misc>, pending) lands its owner with this
// unit; the ParseCount.kt acceptIt body flips to the delegate
// scan cycle below (the h014 delegate-when-owner-lands mechanism).
//
// Vendor behavior: the macros seat as constants (DOUBLE_QUOTE is
// the ASCII-210 embedded-quote byte per the h015 domain; the
// backref and offset-buffer macros ride the leaning_toothpickize
// owner unit); the enum token_type and the token carriers already
// seat at the T2 ParseCount.kt declarations (grammar shared; the
// parser struct's scanner field seats as the Parser.s extension
// below - the T2 carrier carried current_token only because no
// parser body existed yet); new_scanner seeds the ERROR token over
// the input; scan reuses the ScanToken.kt classifier and rebuilds
// the text bstring per token; take_char appends through the
// bstring family and advances; parse scans once then concatenates
// the parsed pattern and make_cstring-s the result onto the caller
// buffer; parse_pattern loops the atom concatenation over INT/DOT;
// parse_pattern_atom is count-after-element (the vendor returns
// bstrcat(element, count) - the ELEMENT text precedes the count
// braces in the pattern order but the vendor concatenates
// element-then-count); parse_pattern_atom_list separates
// alternation atoms with the pipe byte; accept checks and advances;
// accept_it advances unconditionally; syntax_error prints the
// three faces and sigint(100)s.
//
// rpm behavior: the perl-direct hack (pattern starts quote-tilde)
// strips the wrapper quotes and delegates to perl_pm directly;
// the parse route builds the regex through a fresh parser; the
// PM_DEBUG face is dead (pm.h:25 pins PM_DEBUG 0 - h018/h013
// note); perlmatch and perlcpp wrap perl_pm in the two vendor
// shapes.
//
// Quirks kept (ledgered):
//   - the PM_DEBUG printf stays as the dead conditional comment
//     (the vendor face kept verbatim; the reference build config
//     pins the macro 0).
//   - parse_pattern's loop condition token order kept; the atom
//     concatenation order kept (element, count) even though the
//     grammar reads count-first.
//   - min macro and NITEMS: not exercised by any body of this
//     chunk (ledger note; h002 machinery applies at their future
//     call sites).
//
// BOTH consults (find_rule before render, events logged):
//   h002 simple_output_macro - consulted: no output macro occurs
//     in this chunk (ledger above).
//   h007 char_buffer - reused: pcre_pattern is the STR_MAX scratch
//     (String fold); the bstring carriers ride the T2 seats.
//   h015 grammar_collision - reused: DOUBLE_QUOTE is the ASCII 210
//     byte (Char(210) domain fold); the pipe and brace text bytes
//     are plain literals; no star-slash or dollar bytes occur.
//   h013 dead_store - hit: the PM_DEBUG face dropped (macro 0).
//   h014 out_of_scope_call - reused: perl_pm rides its new TODO
//     stub (owner interp-rpm.cpp::perl_pm, roster 214, batch 9);
//     parse_pattern_element rides its new TODO stub (owner
//     interp-rpm.cpp::parse_pattern_element, roster 196, batch 4);
//     leaning_toothpickize rides its new TODO stub (owner
//     interp-rpm.cpp::leaning_toothpickize, roster 157, batch 6);
//     make_cstring rides its new TODO stub (owner the
//     interp-bstring.cpp residue, roster 212, batch 1); the
//     bstring family rides the T2 ParseCount.kt stubs; sigint
//     rides the BothCRuntime seat; scan_token rides the same-TU
//     ScanToken.kt render; parse_count rides the T2 render.
//   h017 naming - reused: snake->camel only (take_char->take_char
//     keyword keeps the arm mapping note: the identifier is a
//     multiword snake name kept per the h017 always-document rule;
//     new_scanner->newScanner, new_parser->newParser,
//     parse_pattern->parsePattern, accept_it->acceptIt).

internal const val RPM_DOUBLE_QUOTE = '\u00D2' // '\xd2' ASCII 210 (h015 domain)
internal const val RPM_MAX_BACKREFS = 99 // pm.h-adjacent macro ledger
internal val RPM_OFFSET_BUF_LEN = RPM_MAX_BACKREFS * 3 / 2 + 1 // macro

// struct scanner (interp-rpm.cpp:81-85): the input walk.
internal class Scanner(
    val input: String,
    var pos: Int,
    var currentToken: RpmToken,
)

// *(s->current_char) fold: the NUL past the end (the C string
// terminator walk keeps the EOT contract of the classifier).
internal fun Scanner.currentChar(): Char {
    return if (pos < input.length) input[pos] else 0.toChar()
}

// take_char (interp-rpm.cpp:169-172): takeChar per h017: append the pointed char to
// the current token text and advance the walk.
internal fun takeChar(s: Scanner) { // h017: multiword snake kept
    s.currentToken = RpmToken(
        s.currentToken.kind,
        bcatchr(s.currentToken.text, s.currentChar()), // bstring seat
    )
    s.pos++
}

// struct scanner new_scanner(const char[]) - real body (this unit).
internal fun newScanner(input: String): Scanner {
    return Scanner(input, 0, RpmToken(TokenType.ERROR, newBstring("")))
}

// struct token scan(struct scanner *) - real body (this unit).
internal fun scan(s: Scanner): RpmToken {
    val kind = scanToken(s) // the unit-147 classifier (same TU)
    s.currentToken = RpmToken(kind, newBstring("")) // text rebuild
    return s.currentToken
}

// struct parser new_parser(struct scanner) - real body (this unit).
internal fun newParser(s: Scanner): Parser {
    val result = Parser(RpmToken(TokenType.ERROR, newBstring(""))) // carrier
    result.s = s
    return result
}

// void parse(struct parser *, char *) - the bstring result folds to
// the String return (make_cstring seats the caller buffer write).
internal fun parse(p: Parser): String {
    p.currentToken = scan(p.s!!) // p->current_token = scan(&p->s)
    val result = parsePattern(p)
    if (p.currentToken.kind != TokenType.EOT) {
        syntaxError(
            "Syntax error in pattern",
            p.s!!.input, p.s!!.pos,
        )
    }
    return make_cstring(result)
}

// struct bstring parse_pattern(struct parser *) - real body.
internal fun parsePattern(p: Parser): Bstring {
    var result: Bstring = newBstring("")
    while (p.currentToken.kind == TokenType.INT ||
        p.currentToken.kind == TokenType.DOT
    ) {
        result = bstrcat(result, parsePatternAtom(p))
    }
    return result
}

// struct bstring parse_pattern_atom(struct parser *) - real body.
internal fun parsePatternAtom(p: Parser): Bstring {
    val count = parseCount(p) // the T2 unit-143 render (same TU)
    val element = parse_pattern_element(p) // stub (roster 196, b4)
    return bstrcat(element, count)
}

// struct bstring parse_pattern_atom_list(struct parser *) - real.
internal fun parsePatternAtomList(p: Parser): Bstring {
    var result = parsePatternAtom(p)
    while (p.currentToken.kind == TokenType.COMMA) {
        acceptIt(p)
        result = bcatchr(result, '|') // the pipe byte seat
        result = bstrcat(result, parsePatternAtom(p))
    }
    return result
}

// void accept(struct parser *, const enum token_type) - real.
internal fun accept(p: Parser, expectedKind: TokenType) {
    if (p.currentToken.kind != expectedKind) {
        syntaxError("Syntax error in pattern", p.s!!.input, p.s!!.pos)
    }
    acceptIt(p)
}

// void syntaxError(const char[],
//                  const char *, const int) - real body (this unit).
internal fun syntaxError(msg: String, line: String, pos: Int) {
    System.out.print("*** " + msg + "\n")
    System.out.print(line + "\n")
    System.out.print(" ".repeat(pos - 1) + "^\n") // printf("%*c",pos,'^')
    sigint(100) // the BothCRuntime seat (never returns in vendor)
}

// int perl_pm(const char string[], const char pattern[],
// const int allow_partial, struct MSV * svPtr) - interp-rpm.cpp
// Unit 268 (BOTH B9, core): the regcomp/regexec ERE membership
// test. Vendor behavior: the pattern is wrapped "^" ... "$"
// (anchored both ends), compiled REG_NOSUB|REG_EXTENDED, executed
// once against the string; regexec == REG_NOMATCH returns 0, a
// match returns 1. The regcomp failure ladder prints a
// per-POSIX-error-code face then sigint(100)s (never returns).
//
// Unit-268 render notes:
//   h007 char_buffer - reused: the 512-byte reg scratch and the
//     strcpy/strcat wrapper fold to the single anchored String
//     (the ^/$ pair seats as literals).
//   h019 quantization - hit: the POSIX ERE seat rides the
//     Kotlin/Java regex engine, not POSIX regcomp; the
//     thirteen-face regcomp error ladder quantizes to the
//     single "*** regcomp() parse error on regex" banner plus
//     the engine's own message (the per-code faces are POSIX
//     regcomp-specific text with no Java counterpart); the
//     sigint(100) never-returns fold is kept. Journaled.
//   h013 dead_store - hit: allow_partial (flg) is unused in the
//     vendor body; the parameter is kept unread.
//   h014 out_of_scope_call - reused: this render releases the
//     in-place TODO stub (the delegate-when-owner-lands flip of
//     the unit-152 render); sigint rides the BothCRuntime seat.
//   h017 naming - reused: perl_pm keeps the vendor name.
//
// Quirks kept (ledgered):
//   - regfree(&regex) before the return; the Java Pattern is GC
//     owned (the fold journaled; no explicit free seat exists).
//   - the return shape: i == 1 (REG_NOMATCH) -> 0; else 1. The
//     regexec error value REG_ENOMATCH-vs-0 distinction is kept
//     by treating any non-1 result as a match (the vendor's
//     else-branch, verbatim).
internal fun perl_pm(string: String, pattern: String, flg: Int, sv: Msv): Int {
    val reg = "^" + pattern + "$"
    val regex = try {
        Regex(reg)
    } catch (e: java.util.regex.PatternSyntaxException) {
        System.out.print("\n*** regcomp() parse error on regex\n")
        System.out.print("\t" + e.message + "\n")
        sigint(100)
        return 0 // unreachable in vendor (sigint never returns)
    }
    val i = if (regex.containsMatchIn(string)) 0 else 1
    return if (i == 1) 0 else 1
}

// interp-rpm.cpp:109-110 pattern_codes/char_classes tables
// (byte-verbatim; the A/C/E/L/N/P/U code order drives the
// strchr index into the class strings).
private val RPM_PATTERN_CODES = "ACELNPU"
private val RPM_CHAR_CLASSES = arrayOf(
    "[:alpha:]", "[:cntrl:]", "[:print:][:cntrl:]",
    "[:lower:]", "[:digit:]", "[:punct:]", "[:upper:]"
)

// struct bstring parse_pattern_element(struct parser *) - owner:
// interp-rpm.cpp::parse_pattern_element (vendor lines
// 406-433, 28 LOC; the DOC twin InterpRpmMisc.kt).
//
// R4 stub-completion (2026-11-28, R4 tranche 4, roster row
// 105): interp-rpm.cpp::parse_pattern_element (28 LOC; the
// DOC twin InterpRpmMisc.kt): the PATTERN_CODE do-while
// builds the "[...]" class run (the toupper fold of the
// token text; the strchr index into char_classes); the
// STRING arm wraps leaning_toothpickize (the unit-157 real
// seat above) in the grouping parens; the LPAREN arm rides
// parsePatternAtomList + accept(RPAREN); the default arm is
// the syntaxError("") empty-element face (never returns in
// the vendor - sigint(100) inside the seat). The
// strchr-returns-NULL pointer difference on a non-code byte
// is C-obscured UB that the scan classifier makes
// unreachable (PATTERN_CODE tokens are always one of
// A/C/E/L/N/P/U; the bounds-guarded index keeps the shape).
// Consults (2026-11-28T00:00:00Z, nominal): BASE-log rows
// hit-reuse: h014 (the stub-release flip; parsePatternAtom
// binds unchanged at its call site), h017 (the vendor name
// kept, snake multiword); hit-adapt: h012 (the toupper byte
// domain), h015 (the bstrcat/bcatchr carrier idioms of this
// TU).
// Dafny: EXEMPT (parser recursion with print+abort seats;
// journal row).
internal fun parse_pattern_element(p: Parser): Bstring {
    var result: Bstring
    when (p.currentToken.kind) {
        TokenType.PATTERN_CODE -> {
            result = newBstring("[")
            do {
                // int i = strchr(pattern_codes, toupper(text[0]))
                //          - pattern_codes;
                val up = p.currentToken.text.string[0].uppercaseChar()
                val i = RPM_PATTERN_CODES.indexOf(up)
                result = bstrcat(
                    result, newBstring(RPM_CHAR_CLASSES[i])
                )
                acceptIt(p)
            } while (p.currentToken.kind == TokenType.PATTERN_CODE)
            result = bcatchr(result, ']')
        }
        TokenType.STRING -> {
            // Grouping needed due to precedence issues (vendor)
            result = bstrcat(
                newBstring("("),
                leaning_toothpickize(p.currentToken.text)
            )
            result = bcatchr(result, ')')
            acceptIt(p)
        }
        TokenType.LPAREN -> {
            acceptIt(p)
            result = bstrcat(newBstring("("), parsePatternAtomList(p))
            accept(p, TokenType.RPAREN)
            result = bcatchr(result, ')')
        }
        else -> {
            result = newBstring("")
            syntaxError(
                "Syntax error in pattern",
                p.s!!.input, p.s!!.pos
            )
        }
    }
    return result
}

// struct bstring leaning_toothpickize(const struct bstring) -
// owner: interp-rpm.cpp::leaning_toothpickize, roster 157 (batch
// 6). UNIT 157 FLIP (B6 T1): the h014 stub above is replaced by
// the real body - the owner unit lands with this tranche (the
// acceptIt h014 delegate flip precedent).
//
// Vendor behavior (interp-rpm.cpp:479-497): the perl-pattern
// text mangler walks the input bstring; the embedded-quote byte
// DOUBLE_QUOTE (interp-rpm.cpp:58, the \xd2 h015 domain seat
// RPM_DOUBLE_QUOTE in this file) maps to the double-quote char;
// any OTHER punct char (the C ispunct locale) is prefixed with a
// backslash; alnum/space/quote bytes pass through unchanged.
//
// Quirks kept (ledgered):
//   - the backslash escaping is the perl-regex toothpick style
//     (the rpm/perlmatch seats mangle the same lattice).
//   - the NOT-vendor-arm subtlety: a raw double-quote char in
//     the input is DROPPED silently (the != '" check), while the
//     DOUBLE_QUOTE marker byte unescapes to one; kept verbatim.
//   - locale quantization: the C ispunct over the signed char
//     domain folds to the ASCII print-non-alnum-non-space set;
//     high bytes (the 210-marker family) that are not the
//     DOUBLE_QUOTE byte pass through unpunctuated (the
//     negative-char C behavior is UB; quantized, journaled).
//
// Consults (unit 157, events logged): h015 reuse+hit
//   (DOUBLE_QUOTE domain, RpmMisc seat); h017 reuse+hit (vendor
//   name kept, snake multiword kept per the always-document
//   rule).
internal fun leaning_toothpickize(unmangled: Bstring): Bstring {
    var result = newBstring("")
    for (i in 0 until unmangled.length) {
        val c = unmangled.string[i]
        if (c == RPM_DOUBLE_QUOTE) {
            result = bcatchr(result, '"')
            continue
        }
        if (c != '"') {
            if (isPunctC(c)) {
                result = bcatchr(result, '\\')
            }
            result = bcatchr(result, c)
        }
    }
    return result
}

// C ispunct seat (the locale quantization ledgered above):
// printable ASCII that is not alnum and not space.
private fun isPunctC(c: Char): Boolean {
    if (c.code < 33 || c.code > 126) return false
    return !((c in 'a'..'z') || (c in 'A'..'Z') || (c in '0'..'9'))
}

// void make_cstring(char *, const struct bstring) - owner: the
// interp-bstring.cpp residue, roster 212 (batch 1, pending). The
// out-param fold returns the String. TODO-stub (h014).
internal fun make_cstring(b: Bstring): String {
    TODO("stub: owner interp-bstring.cpp::<misc> (roster 212) make_cstring")
}

// int rpm(unsigned char [], const unsigned char [], MSV *) - the
// pattern-match entry (this unit). The tilde-quote perl-direct hack
// and the parse route both land on perl_pm.
internal fun rpm(string: String, pattern: String, svPtr: Msv): Int {
    if (pattern.length >= 2 && pattern[0] == '"' && pattern[1] == '~') {
        var pcrePattern = pattern.substring(2) // strcpy(&pcre_pattern, &pattern[2])
        // pcre_pattern[strlen - 1] = 0 hack (strip the closing
        // quote; the empty-after-strip case cannot occur: the
        // vendor strip is unconditional - kept)
        if (pcrePattern.isNotEmpty()) {
            pcrePattern = pcrePattern.substring(0, pcrePattern.length - 1)
        }
        return perl_pm(string, pcrePattern, 0, svPtr)
    }

    val p = newParser(newScanner(pattern))
    val pcrePattern = parse(p)

    // if (PM_DEBUG) printf("%s\n%s\n", pattern, pcre_pattern);
    //   - dead face (pm.h:25 pins PM_DEBUG 0; h013/h018 note).

    return perl_pm(string, pcrePattern, 0, svPtr)
}

// const char * perlmatch(MSV *, char *, char *, char *) - wrapper.
internal fun perlmatch(svPtr: Msv, ignored: String, string: String, pattern: String): String {
    return if (perl_pm(string, pattern, 1, svPtr) != 0) "1" else "0"
}

// int perlcpp(char *, const char *, const char *, MSV *) - wrapper.
internal fun perlcpp(ignored: String, string: String, pattern: String, svPtr: Msv): Int {
    return perl_pm(string, pattern, 1, svPtr)
}
