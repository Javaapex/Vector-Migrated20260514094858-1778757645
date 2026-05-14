**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AccessibilityUtils.isAnimationEnabled(ContentResolver cr)` | Returns true if animation is enabled | `true` when animation is enabled, `false` otherwise |
| `ActivityManager` constants | Returns static constants for activity manager states | Correct values for `UID_OBSERVER_GONE`, `UID_OBSERVER_ACTIVE`, etc. |
| `ActivityManagerService.Lifecycle.getService()` | Returns the activity manager service | Throws `UnsupportedOperationException` |
| `ActivityManagerService.Lifecycle.findProcessLocked(String process, int userId, String callName)` | Finds a process locked by the given process, user ID, and call name | Throws `UnsupportedOperationException` |

### Automated Test Plan

#### Integration/API Checks

* Verify that `AccessibilityUtils.isAnimationEnabled(ContentResolver cr)` returns the correct result for different animation settings
* Verify that `ActivityManager` constants have the correct values
* Verify that `ActivityManagerService.Lifecycle.getService()` throws `UnsupportedOperationException`
* Verify that `ActivityManagerService.Lifecycle.findProcessLocked(String process, int userId, String callName)` throws `UnsupportedOperationException`

#### Regression Suite

* Run the entire test suite to ensure no regressions were introduced during the migration

### Manual Test Cases

#### Top User Flows

1. **Animation Enablement**
	* Steps:
		1. Set animation settings to enabled
		2. Call `AccessibilityUtils.isAnimationEnabled(ContentResolver cr)`
	* Expected Result: `true`
2. **Activity Manager States**
	* Steps:
		1. Get the current activity manager state using `ActivityManager` constants
		2. Verify that the state is correct
	* Expected Result: Correct activity manager state
3. **Activity Manager Service**
	* Steps:
		1. Call `ActivityManagerService.Lifecycle.getService()`
		2. Verify that an `UnsupportedOperationException` is thrown
	* Expected Result: `UnsupportedOperationException` thrown

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ `AccessibilityUtils.isAnimationEnabled(ContentResolver cr)` may break if the `Settings` API changes
	+ `ActivityManager` constants may break if the activity manager state changes
	+ `ActivityManagerService.Lifecycle.getService()` and `findProcessLocked(String process, int userId, String callName)` may break if the activity manager service changes