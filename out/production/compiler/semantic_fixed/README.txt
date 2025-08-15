Angular Semantic Error Test Pack — Fixed Versions

These files are the clean counterparts to the failing cases. They should compile without
Angular semantic errors.

- missing_selector_fixed.ts: added 'selector'.
- duplicate_selector_*_fixed.ts + parent_uses_dup_fixed.ts: unique selectors.
- bad_interpolation_fixed.ts: defines the referenced property.
- bad_click_fixed.ts: defines the called method.
- needs_common_fixed.ts: imports CommonModule for *ngIf/*ngFor.
