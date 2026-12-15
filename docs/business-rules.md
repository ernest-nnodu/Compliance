
# Compliance Management Platform

---

## Business rules

- A fire safety inspection must be associated with an existing residential home.
- Every newly created fire safety inspection must have the status `IN_PROGRESS`.
- Every fire safety inspection must contain the predefined fire safety checklist items.
- Every fire safety inspection must have a unique identifier and a recorded start timestamp.
- An inspection item result must be one of `PASS`, `FAIL`, or `NOT_APPLICABLE`.
- An inspection item must have an observation or comment when result is FAIL or NOT_APPLICABLE, but optional when result is PASS.
- Inspection results can only be recorded or modified while the associated inspection is `IN_PROGRESS`.
- An inspection result can only be recorded against an item belonging to that inspection.
- An inspection can remain `IN_PROGRESS` even when some checklist items have no recorded results.
- Saving inspection results must not automatically change the inspection status to `COMPLETED`.
- Previously saved inspection results must remain available when an inspection is resumed.
- An inspection can only be completed when all required checklist items have recorded results.
- Only inspections with status `IN_PROGRESS` can transition to `COMPLETED`.
- Completing an inspection must change its status to `COMPLETED` and record a completion timestamp.
- An inspection containing one or more `FAIL` results can still be completed if all required items have valid results.
- Once an inspection is `COMPLETED`, its results cannot be modified.
- Both `IN_PROGRESS` and `COMPLETED` inspections must remain retrievable.
- Inspection history must be associated with a residential home and ordered by inspection start timestamp, newest first.