---
layout: default
title: Accessibility
parent: User Guide
nav_order: 7
---

# Accessibility

OpenFastTrace (OFT) takes accessibility seriously. Requirement tracing only helps a team if every team member can actually use it, including the ones who work with assistance tools. This section describes the properties of OFT that were chosen with that in mind and the options that are helpful when you rely on assistive technology.

## Command Line Tool With No Interactive Mode

OFT is a command line tool. It has no interactive mode, no text user interface, and no editor of its own. You hand OFT a command, OFT writes a report to the standard output or to a file, and then the process is done.

That is a deliberate design decision and not a missing feature:

* OFT never moves a cursor, never draws a screen, and never redraws anything. Assistance tools for users with visual impairments read a tool like this reliably because the output is plain text that appears once, from the first line to the last, in reading order.
* OFT needs no mouse and puts you under no time pressure. Nothing times out, no dialog blocks you, and you can repeat a trace as often as you like.
* OFT works entirely on files and streams, so you can pipe its output into the tools you use to read, search, magnify, or convert text.
* The [exit code](../oft_api/exit_codes.md) tells you the result of a trace without you having to read a report at all: `0` on success, `1` on OFT error, `2` on command line error. That is handy both for build integration and for users who prefer to be told by a script when something needs their attention.

## Plain Text Reports

The [console tracing report](../reference/console_tracing_report.md) is the default report format. It contains nothing but text, which has a number of consequences that are useful for accessibility:

* It needs no browser and no graphics. Any terminal shows it, and any file viewer, pager, or text-to-speech tool can consume it.
* It scales with the font size you set in your terminal or viewer.
* OFT writes it as UTF-8, so status symbols are plain characters and not graphics.
* Alignment is done with spaces, so the report survives being copied, converted, or reflowed by other tools.

If you want the report in a file instead of on the console, use `-f`:

```bash
oft trace -f trace-report.txt doc/ src/
```

Reports for other purposes are available as well: the [HTML report](../use_cases/html_tracing_reports.md) for browsing with other people and the [XML report](../reference/xml_tracing_report.md) for machine processing.

## Color Schemes

The plain text report comes in three color schemes that you select with `-c` or `--color-scheme`:

| Color scheme    | What you get                                                                     | Useful when                                                                                    |
|-----------------|----------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------|
| `color`         | Colors and font styles. This is the default.                                     | You see colors well and want the fastest orientation.                                          |
| `monochrome`    | Black, white and shades of grey, plus font styles instead of colors.             | You cannot distinguish colors, your terminal color scheme makes colors hard to discern, or you want to print the report. |
| `black_and_white` | Plain text. No colors and no font styles, which means no escape sequences at all. | A screen reader or another assistance tool reads the output, or you pipe the report into another tool. |

```bash
oft trace -c monochrome doc/ src/
oft trace -c black_and_white doc/ src/
```

Please note the following:

* OFT ignores the color scheme if you also set `-f`. A report written to a file never contains escape sequences, so you can read it with any tool without stripping anything.
* The color scheme affects the plain text report only. The HTML and XML reports are not changed by it.

## Information Is Never Transported by Color Alone

Colors in OFT are an additional cue, never the only one. Everything that is highlighted by color is also spelled out in text:

* The status of an item and of the whole report is written as `ok`, `not ok`, or `not ok (transitive)`, in every color scheme.
* The link counters show numbers, e.g. `in:  2 /  2`, and the check and cross marks that follow them are only a quick visual indicator on top of those numbers.
* Artifact types that are missing their coverage get a `-` prefix, artifact types that provide coverage that was not asked for get a `+` prefix.
* In the HTML report, the summary states the number of defects in words, e.g. "3 direct, 2 transitive defects", and the coverage meter element carries the coverage percentage as text.

If colors, font styles, or symbols do not reach you, no information is lost.

## Reading the HTML Report Comfortably

The [HTML report](../use_cases/html_tracing_reports.md) is a single self-contained file: the stylesheet is inlined and the report contains no scripts at all. That makes it readable offline, in restricted environments, and in text browsers.

The details of each specification item start out collapsed. If you read the report linearly, e.g. with a screen reader or when converting it to PDF, let OFT expand them right away:

```bash
oft trace -o html --details-section-display expand -f trace-report.html doc/ src/
```

## Text-Browser Friendly Website

This website is static HTML that is generated from the same Markdown sources that OFT traces. It needs no login and no scripts to be read, so it works in text browsers such as Lynx or w3m. The only part that depends on scripts is the optional full-text search box; the navigation and all content work without it.

## Related Pages

* [Console Tracing Report](../reference/console_tracing_report.md) — how to read the plain text report
* [OFT Command Line](../reference/oft_command_line.md) — all options, including `--color-scheme` and `--details-section-display`
* [Exit Codes](../oft_api/exit_codes.md) — the result of a trace as a number
* [Build Integration](../reference/build_integration.md) — running OFT without human interaction
