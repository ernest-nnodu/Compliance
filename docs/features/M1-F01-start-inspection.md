
# M1-F01 — Start Fire Safety Inspection

## Business Objective

Allow an authorised staff member to initiate a fire safety inspection for a residential home and preserve the inspection record for subsequent updates.

## User Story

As a staff member, I want to start a fire safety inspection so that I can record the required safety checks.

## Acceptance Criteria

- Staff can initiate an inspection for an existing residential home.
- The inspection has a unique identifier.
- The inspection is associated with the residential home.
- The inspection identifies the staff member who initiated it.
- The inspection has the status `IN_PROGRESS`.
- The inspection contains the predefined checklist items.
- The system records the start timestamp.
- The inspection is saved successfully.
- An invalid residential home is rejected.
- A failed persistence operation does not leave a partially created inspection.

## Business Rules

- An inspection must belong to a residential home.
- An inspection must identify its initiating staff member.
- A newly started inspection must be `IN_PROGRESS`.
- Required checklist items must be initialised.
- Checklist items must not contain fabricated inspection results.

## Design Decisions

To be completed by the developer before implementation.

## Out of Scope

- Recording check results.
- Completing inspections.
- Issue management.
- Inspection scheduling.
- Compliance reporting.

## Verification

- Domain unit tests.
- Persistence integration tests.
- API tests.
- Manual verification using Postman.

## Open Questions

- Are checklist items category-based or individual asset-based?
- Can multiple inspections be in progress for the same home?
- How should repeated start requests be handled?
- What access rules apply to the initiating staff member?
