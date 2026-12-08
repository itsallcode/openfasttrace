# GH-639 Add Section About Accessibility in the User Guide

## Goal

Make OFT's accessibility properties visible to users. OFT takes accessibility seriously:
it is a command-line tool without an interactive mode, which makes it a good match for
assistance tools used by people with visual impairments. Its reports are plain text that
scale well and never rely on color alone to transport information, and the website is
readable with a text browser.

None of this is currently documented anywhere in the user guide, so users who depend on
assistive technology have no way of knowing that OFT was built with them in mind. The
issue asks for a top-level user guide section that points this out together with the
related features.

## Scope

In scope:

* A new top-level "Accessibility" section in the user guide
  (`doc/user_guide/accessibility/accessibility.md`) linked from the user guide overview
  page and placed before "Product Lifecycle" in the navigation.
* Documenting the accessibility-related features that already exist:
  * command-line-only operation with no interactive mode,
  * the plain text report as the default report format, available on STDOUT or as a file,
  * the available color schemes (`color`, `monochrome`, `black_and_white`) and when to use
    which,
  * the fact that report status information is also transported as text and symbols, not
    only by color,
  * the text-browser friendly website.
* Naming the accessibility goal in the introduction of the system requirements so the
  user guide section has a normative anchor.
* A changelog entry under "Documentation".

Out of scope:

* Changing behavior of the reporters, the CLI, or the website.
* Adding new color schemes or accessibility options.
* Adding new specification items for individual accessibility properties; the features
  described are already traced (e.g. `req~monochrome-plain-text-report-with-font-style~1`,
  `req~colored-plain-text-report~1`, and the color scheme CLI requirements).
* Auditing the HTML report and website against WCAG, and fixing findings that such an
  audit would produce.

## Design References

* [System Requirements](../spec/system_requirements.md) — "Introduction" / "Goals",
  "Plain Text Report"
* [Quality Requirements](../spec/design/quality_requirements.md)
* [Design](../spec/design.md) — "Plain Text Report ANSI Color",
  "Plain Text Report ANSI Font Style", "HTML Report"

## Strategy

This is a documentation-only change: no behavior changes, so no new traced specification
items are needed. The user guide is not part of the OFT self-trace
(`oft-self-trace.sh` covers `doc/spec` and the code, not `doc/user_guide`), so the trace
stays clean by construction as long as the existing items keep their coverage.

Structure the new page the way a user with assistive tooling would approach OFT:

1. State the accessibility stance and the reasoning behind the CLI-only,
   non-interactive design.
2. Describe the reports: plain text by default, text and symbols in addition to color,
   and the color scheme options with concrete command lines.
3. Mention the text-browser friendly website.
4. Link to the existing detailed reference pages (`OFT Command Line`,
   `Console Tracing Report`) instead of duplicating them.

Use the color scheme value `black_and_white` as the user guide reference page does; that
is the value the CLI accepts (`ColorScheme` enum names, matched case-insensitively by
`CommandLineInterpreter`).

## Task List

- [x] Create and checkout a new Git branch
      `documentation/639_accessibility_section_in_user_guide`

### Requirements And Design

- [x] Add "Accessible" to the goals list in the "Goals" section of
      `doc/spec/system_requirements.md`, with a short rationale covering the CLI-only,
      non-interactive design and text-only reports
- [x] Stop and ask user for a review of the system requirements
- [x] No design changes needed: the design already documents the color and font style
      rendering of the plain text report and the HTML report

### Implementation

- [x] Add `doc/user_guide/accessibility/accessibility.md` with the new section
- [x] Add the section to the list on `doc/user_guide/user_guide.md`
- [x] Give the new page `nav_order: 7` and move `product_lifecycle.md` to `nav_order: 8`
      so "Accessibility" sits before "Product Lifecycle"

### Verification

- [x] Keep the OpenFastTrace trace clean (`./oft-self-trace.sh`)
- [x] Keep required build and plugin verification tasks green (`mvn -T 1C verify`)
- [x] Check the new and changed Markdown against the repository markdownlint config
- [x] Check the new relative links resolve (broken links checker runs in CI)

### Update user documentation

- [x] The user guide section itself is the deliverable
      (`doc/user_guide/accessibility/accessibility.md`)
- [x] Cross-link from `doc/user_guide/reference/oft_command_line.md` and
      `doc/user_guide/reference/console_tracing_report.md`

## Version and Changelog Update

- [x] No version raise: documentation-only change, goes into the unreleased 4.12.2
- [x] Write the changelog entry for 4.12.2 in `doc/changes/changes_4.12.2.md` under
      "Documentation"
