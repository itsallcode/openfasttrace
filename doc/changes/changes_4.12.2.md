# OpenFastTrace 4.12.2, Unreleased on GitHub

Code name: Reject Unknown Specification-Item Statuses

## Summary

OpenFastTrace now reports unknown `Status:` values in Markdown and reStructuredText specification items instead of silently treating the affected items as approved.

## Bugfixes

* #646: Reject unknown specification-item statuses in lightweight markup

## Documentation

* Moved the AI skills to the MIT-licensed [OpenFastTrace AI Skills repository](https://github.com/itsallcode/openfasttrace-ai-skills).
* #639: Added a section about [Accessibility](../user_guide/accessibility/accessibility.md) to the user guide. It describes the command line only design without interactive mode, the plain text reports, the available color schemes, and the text-browser friendly website.
* Fixed the color scheme value documented for `-c` / `--color-scheme` in the command line usage text and the man page. The CLI accepts the `ColorScheme` enum names, so the value is `black_and_white`, not `black-and-white`.
