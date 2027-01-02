# Testing rules (Origami, Enhanced Glance, Enhanced Feed)

Shared by all three apps and by this repo. Each app's test folder keeps a short README that points
here and doesn't copy it (Origami: `fold/tests/README.md`).

Why: tests were added per build or PR instead of per class, so one rule ended up asserted in several
files and every behaviour change broke 2–4 of them. The goal is one home per rule, not fewer checks.

## Tests: edit before you add

1. **Tests are named after the class they test** (`DockSplitCheckTest`, `GlanceTimerParserTest`), never
   after a build, stage or PR (`…Build313Test`, `…Stage1Test`, `…FixesTest`). Extend that class's
   existing test file; create a new file only when the class is new.
2. **One test per rule.** A bug fix adds a row to the existing table (with the build or log line it
   came from as a comment), not a new test. Several inputs for one rule = one table-driven test.
3. **A rule is asserted in one place.** If a change breaks a test in another class's file, move the
   assertion to its home instead of adding a copy.
4. **Changed behaviour: edit the old test.** Removed code or a retired one-time migration: delete its
   tests in the same PR. Each PR description states tests **added / changed / removed** and the new
   total.
5. **No tests for constants, getters or data-class equality.** Cross-app wire keys and signing pins
   are the exception (they guard the contract between the apps); pin them once, in the test of the
   code that uses them. Assert log wording inside the behaviour test that writes the line, not in a
   test of its own.
6. **A new screenshot golden must show something no existing golden shows.** Dark, "same settings
   off" and other variants only where the layout actually differs. Goldens are the slow part of CI
   (about 1 s each), so each one has to earn its place.

## Shared fixtures

Cases both sides of a contract must agree on (Origami as host, Enhanced Glance / Feed as provider) go
in `fixtures/` here and are read by both apps' tests, rather than being copied into each app.

## Keeping it current

This file is documentation, not wire contract: changing it doesn't need a core tag or a pin bump.
Change a rule with a PR here and list the apps it affects.
