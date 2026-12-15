
# Compliance Management Platform

---

## Requirement Analysis

### Requirement

- Staff should be able to start inspection, record results, save inspection results, and retrieve inspection records
- System should maintain inspection state, enforce business rules, and persist records.

### Functional requirements

#### Start fire safety inspection

**Description:** The system shall allow staff to start a new fire safety inspection for a residential home.
##### Acceptance criteria:

- A staff member can initiate a fire safety inspection.
- The inspection is associated with a residential home.
- The system records the inspection start timestamp.
- A newly created inspection has the status `IN_PROGRESS`.
- The inspection contains the predefined fire safety check items.

#### Record inspection item results

**Description:** The system shall allow staff to record a result for each item in an ongoing inspection.

Example inspection items:

| Check item         | Description                                                          |
| ------------------ | -------------------------------------------------------------------- |
| Fire exits         | Check that emergency exits are unobstructed.                         |
| Fire door guards   | Check that fire door guards work correctly.                          |
| Fire doors         | Check that fire doors close correctly.                               |
| Fire alarm panel   | Check the panel for visible faults or warnings.                      |
| Emergency lighting | Check the required indicator or test result.                         |
| Fire extinguishers | Check that extinguishers are accessible and show no obvious defects. |

Each inspection item shall support:

- A result of `PASS`, `FAIL`, or `NOT_APPLICABLE`.
- An optional observation or comment.
- Modification while the inspection remains in progress.

#### Save inspection progress

**Description:** The system shall persist recorded results without requiring the inspection to be completed.
##### Acceptance criteria:

- Staff can save partially completed inspections.
- Saved inspections retain the status `IN_PROGRESS`.
- Previously recorded results can be retrieved.
- Staff can continue an existing inspection.

#### Complete inspection

**Description:** The system shall allow staff to submit an inspection after recording all required results.
##### Acceptance criteria:

- All required inspection items must have a recorded result.
- The system rejects completion when required results are missing.
- The inspection status changes to `COMPLETED`.
- The system records the completion timestamp.
- A completed inspection cannot be modified.
- Failed check items do not automatically prevent completion, provided they have a valid recorded result.

#### Retrieve an inspection

**Description:** The system shall allow staff to retrieve a previously created inspection.
##### Acceptance criteria:

- An inspection can be retrieved using its unique identifier.
- The response includes inspection details, status, timestamps, and item results.
- Both `IN_PROGRESS` and `COMPLETED` inspections can be retrieved.
- A non-existent inspection returns an appropriate not-found response.

#### Retrieve inspection history

**Description:** The system shall allow staff to view inspections associated with a residential home.

##### Acceptance criteria:

- Staff can retrieve a list of inspections for a specified home.
- Each result includes the inspection identifier, status, start time, and completion time where available.
- Results are ordered by most recently started.
- An empty history returns an empty collection.