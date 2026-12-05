# PROJECT FREEZE MEMO — Study 1 (machine-assisted source code translation)

Registered decision date: 2026-12-05. Authority: PI (Mark Andrews).
Companion registry entry: C-023 in wp2/PROTOCOL_CLARIFICATIONS.md
(same commit). This memo registers the freeze; it does NOT amend
the SAP, the registered contrasts, the exclusion rules, or any
C-001..C-022 instrument. No confirmatory claim anywhere in this
memo.

## 1. Decision

The PI freezes Study 1 at its current state. Phase 2 (BOTH
no-render rounds R5-R7, 47 units), Phase 3 (raised-row rework),
Phase 4 (DAF closure, 55 units), and Phase 5 (C-021 claim-based
re-audit; S1 check pass; S2-S4) are NOT executed. The work-to-date
is preserved as a frozen, versioned corpus and mined for methods
findings, negative/partial results, and pilot evidence per the
mining plan (section 5).

Freeze pin: mjandrews1/mumps-research master at commit
d3575a8 (R4T4-B3 close), plus this memo's commit. Unfreezing
(resuming any Phase 2-5 work) requires a new, dated PI ruling
registered like any other protocol clarification; the frozen
corpus is never edited in place after the freeze commit.

Supersession note: the 2026-12-04 morning PI consult (render
row 74, RAISE row 225) is SUPERSEDED by this freeze ruling:
rows 74 AND 225 are both RAISED at freeze. The consult record
stands in the session ledger as a superseded ruling.

## 2. Completion census (per arm, at freeze)

Roster: 308 units per arm (wp2/analysis/data/unit_id_crosswalk
.csv; per_unit_checks.csv is the pre-check registry, all-todo by
the C-001/C-002 backfill decision, not a completion ledger).

- BASE: rows ~1-51 graded-ok (55 kt files); rows 52-308
  untranslated by PI Ruling 4 (2026-12-01, SAP Amendment 2
  point 2 exclusion, counted in the N excluded line). Scope
  closed permanently.
- DOC: complete. 287 kt files rendered B1-B10; arm accepted
  2026-11-27. Not challenged by the C-020 erratum (DAF/BOTH
  scope). Events ledger: wp2/logs/DOC_knowledge_events.csv
  (1,501 data rows).
- PRO: complete and verified (PI acceptance 2026-11-27;
  "PRO arm verified complete" audit disproved the 60-todo
  misread). Events ledger: wp2/logs/PRO_knowledge_events.csv
  (3,688 data rows).
- DAF: PARTIAL at freeze. C-018-era ledger (analysis/data/
  daf_both_coverage_audit.csv, superseded in part by C-020):
  248 rendered / 32 stub-only / 28 no-render. Planned closure
  (55 units: R1 remainder 28 stub-completions, R2 14, R3 13)
  NOT executed. Heuristic log: wp2/logs/DAF_heuristic_log.csv
  (329 data rows). 257 kt files.
- BOTH: PARTIAL at freeze. C-020 erratum demoted 57 false
  "rendered" positives from the C-018 classifier (name-matcher
  substring pathology); the claim-based method governs. Render
  rounds R1-R3 CLOSED; R4 CLOSED at 49/51 with rows 74+225
  RAISED (see section 3); R5-R7 (47 no-render units) NOT
  rendered. C-018-era ledger: 209 rendered / 51 stub-only /
  48 no-render (pre-erratum, superseded in part). Events
  ledger: wp2/logs/BOTH_knowledge_events.csv (1,230 data
  rows). 180 kt files.

Verification status at freeze: whole-arm kotlinc gates green at
each closed tranche (recorded per-tranche in wp2/arms/
ARM_WORKING_NOTES.md); the C-021 claim-based re-audit and the
S1 code-check pass over the full 1,540-row instrument were NOT
run. Completion counts above are journal-verified, not
re-audited at freeze.

## 3. RAISED ledger (frozen, with recorded reasons)

- Row 11 newBstring/bcatchr (ParseCount.kt:71/:82): raised;
  blocks the rpm/perlmatch runtime path (compile-verified-only
  for that family). Reason per R4T1 journal.
- Row 18 extract2C: raised; name-adjacent false-clear risk vs
  Extract2a (extract2Daf stays a raised roster-b1 relay);
  raised bindings disclosed in the R4T2 journal rows.
- Rows 74+225 GtkTreeAdd (interp-zfcns.cpp / interp-bifs.cpp):
  raised at freeze; GTK platform edge (gtk_tree_store_append/
  set have no JVM counterpart; %p handle decode is the opaque
  native-handle idiom). Platform-edge ledger lives in the
  BOTH arm's GtkTreeAdd.kt roster-224 stub face; the
  2026-12-04 render-74 ruling is superseded (section 1).
- GlobalNode order/kill/data/value/setValue seats (owner
  roster 89): still TODO at freeze; blocked the R4T3 row-19/42/
  106 member bodies at runtime (compile-verified-only).
- C-018 classifier method: superseded by the claim-based
  method (C-020). Recorded as a methods finding, not an open
  work item.

## 4. What the frozen corpus is (artifact inventory)

1. Four translated Kotlin trees (BASE/DOC/DAF/BOTH) plus the
   PRO events corpus: 55/287/257/180 kt files, arm-appropriate
   gates green at close-of-tranche.
2. The consult instrument: per-arm rules_v0.pl + knowledge_
   tooling.pl (h-rule base, find_rule/consult discipline).
3. The knowledge-events corpus: DOC 1,501 / PRO 3,688 /
   BOTH 1,230 consult hit/reuse/miss event rows; heuristic
   logs BASE 112 / DAF 329 rows.
4. The audit chain: C-018 ledger -> C-020 erratum ->
   (C-021 pending, not run) plus daf_both_coverage_audit.csv
   (616 rows) and per-arm coverage classifications.
5. The journal: wp2/arms/ARM_WORKING_NOTES.md (per-unit render
   records, consult stamps, quirks ledgers, gate evidence) and
   the PI ruling record in wp2/PROTOCOL_CLARIFICATIONS.md
   (C-001..C-022).
6. The registered instruments: SAP (Amendments 1-3),
   PROTOCOL_CLARIFICATIONS.md, CHECK_PASS_PLAN.md,
   PER_UNIT_CHECKS.md, PILOT_TRACKING.md, PILOT_RETROSPECTIVE.md.
7. The replication planning docs: docs/REPLICATION_ROADMAP.md
   and docs/REPLICATION_PREREG_SKELETON.md (explicitly planning
   notes, not instruments).

## 5. Mining plan (contribution types -> artifacts)

(a) Methods / process contribution. The instrumented
    translation workflow as the finding: the h-rule consult
    system (hit/reuse/miss discipline), the claim-based vs
    name-matching verification contrast (C-018 -> C-020), the
    PI-consult protocol, the gate/mirror/push discipline.
    Artifacts: item 2-3 above. Venue genre: experience report /
    SEIP-style practice track / tooling paper. No incomplete
    cells are presented as results; the process is the result.

(b) Negative and partial results. The RAISED ledger (section
    3) with reasons; the 57-false-positive classifier failure;
    the platform-edge finding (GTK tree-store glue is not a
    translation problem but a platform-binding problem);
    the two-arm incompleteness (DAF/BOTH) honestly counted.
    Genre: negative-results venues, lessons-learned sections.

(c) Pilot evidence for the replications. The frozen corpus
    feeds the RSM (Q4 2027) and GT.M (Q4 2028) pre-registrations
    per the standing rules (replication data only after the
    Dec 2027 analysis window; fresh pre-registration). Direct
    input: D-7 power analysis from Study 1 BASE variance;
    arm-coverage sizing; consult-vocabulary reuse. Label
    everywhere: "unpublished pilot data, project frozen
    2026-12-05, data available."

(d) C-022 exploratory aims A1/A2 run unchanged on the frozen
    corpus. The freeze FIXES the A2 input set (a benefit: the
    artifact set can no longer drift). Claim-fidelity measures
    (A2) are bounded by C-020 (C-021 not run) and must be
    reported with that bound. Exploratory label and all
    C-022 caveats carry over; nothing enters confirmatory
    tables.

(e) Archived, labeled artifact. After the freeze commit: tag
    the pin, optionally mint a repository DOI, and label the
    release "frozen research corpus, not peer-reviewed;
    completion census in PROJECT_FREEZE_MEMO.md." Preprint of
    any mining output carries the same status line.

## 6. Standing exclusions preserved

- BASE rows 52-308 stay excluded (Ruling 4; SAP Amendment 2
  point 2).
- Incomplete DAF/BOTH cells are excluded from any confirmatory
  contrast and counted in the N excluded line; no frozen cell
  is promoted to confirmatory.
- The C-002 check columns stay todo (backfill decision); no
  post-freeze instrument edits.
- This memo adds no new analysis. Any analysis on the frozen
  corpus beyond the registered SAP/C-022 scope requires its
  own registration first.

End of memo.
