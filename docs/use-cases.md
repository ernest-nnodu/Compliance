
# Compliance Management Platform

---

## Use Cases

### Start fire safety inspection

| Attribute     | Description                                               |
| ------------- | --------------------------------------------------------- |
| Primary actor | Staff or Manager                                          |
| Goal          | Initiate a fire safety inspection for a residential home. |
| Preconditions | The residential home exists in the system.                |
| Postcondition | An inspection exists with status `IN_PROGRESS`.           |
#### Main success scenario

1. Staff request to start a fire safety inspection.
2. The system validates the residential home.
3. The system creates a new inspection.
4. The system assigns a unique identifier.
5. The system initialises the required checklist items.
6. The system records the start timestamp.
7. The system saves the inspection.
8. The system returns the newly created inspection.
#### Alternative flow

The system rejects the request with appropriate response when:

- Residential home does not exist.
- Database operation fails. The system does not leave a partially created inspection.

### Record inspection results

| Attribute     | Description                                          |
| ------------- | ---------------------------------------------------- |
| Primary actor | Staff or Manager                                     |
| Goal          | Record the outcome of an individual inspection item. |
| Preconditions | Inspection exists and is `IN_PROGRESS`.              |
| Postcondition | The inspection item result is persisted.             |
#### Main success scenario

1. Staff retrieve an ongoing inspection.
2. The system displays the inspection checklist.
3. Staff select an inspection item.
4. Staff record a result (`PASS`, `FAIL`, or `NOT_APPLICABLE`).
5. Staff optionally provide an observation.
6. The system validates the result.
7. The system saves the result.
8. The system confirms the update.

#### Alternative flows

The system rejects the request with appropriate response when:

-  Inspection does not exist.
-  Inspection is already completed.
-  Inspection item does not belong to the inspection.
-  Submitted result is invalid.

### Save and resume inspection

| Attribute     | Description                                                        |
| ------------- | ------------------------------------------------------------------ |
| Primary actor | Staff or Manager                                                   |
| Goal          | Continue an inspection without losing previously recorded results. |
| Preconditions | An `IN_PROGRESS` inspection exists.                                |
| Postcondition | Previously recorded results remain available and editable.         |
#### Main success scenario

1. Staff record one or more inspection results.
2. The system persists those results.
3. Staff leave the inspection workflow.
4. Staff later retrieve the inspection.
5. The system returns the saved results.
6. Staff continue recording the remaining results.
#### Alternative flow

- Inspection has been completed by another process or user. The system prevents further modifications.

### Complete fire safety inspection

| Attribute     | Description                                            |
| ------------- | ------------------------------------------------------ |
| Primary actor | Staff or Manager                                       |
| Goal          | Finalise an inspection and preserve its record.        |
| Preconditions | Inspection exists and is `IN_PROGRESS`.                |
| Postcondition | Inspection is `COMPLETED` with a completion timestamp. |

#### Main success scenario

1. Staff request to complete an inspection.
2. The system retrieves the inspection.
3. The system verifies that the inspection is `IN_PROGRESS`.
4. The system validates that all required items have recorded results.
5. The system changes the status to `COMPLETED`.
6. The system records number of check items with PASS status and number of check items with FAIL status
7. The system records the completion timestamp.
8. The system persists the changes.
9. The system returns confirmation of completion.

#### Alternative flows

The system rejects the request with appropriate response when:

- One or more required inspection items are incomplete.
- Inspection is already completed.
- Inspection does not exist.

### View inspection history

| Attribute     | Description                                         |
| ------------- | --------------------------------------------------- |
| Primary actor | Staff or Manager                                    |
| Goal          | Review inspections recorded for a residential home. |
| Preconditions | Residential home exists.                            |
| Postcondition | Inspection history is returned.                     |

#### Main success scenario

1. User requests inspection history for a residential home.
2. The system validates the home identifier.
3. The system retrieves associated inspections.
4. The system orders the results by start timestamp, newest first.
5. The system returns the paginated results.

#### Alternative flows

- The residential home does not exist. The system rejects request with appropriate response.
- No inspections have been recorded. The system returns an empty collection.