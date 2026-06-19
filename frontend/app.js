'use strict';

/**
 * timesheetApp — AngularJS 1.7 Module
 *
 * ════════════════════════════════════════════════════════════
 *  🛠 WORKSHOP TASK — Part 4, Morning Session (11:00–12:00)
 * ════════════════════════════════════════════════════════════
 *
 * This file uses the OLD AngularJS $scope controller pattern.
 * It is intentionally written in legacy style.
 *
 * Your Task 1 (Issue #20 refactor):
 *   Use AI to refactor TimesheetFormCtrl from $scope syntax
 *   into a proper AngularJS 1.7 COMPONENT with controllerAs: 'vm'.
 *
 * RICH-CONTEXT PROMPT TIP:
 *   Tell the AI: "AngularJS 1.7, no TypeScript, no ES6 imports,
 *   use controllerAs: vm, inject TimesheetService (not $http directly)."
 */
angular.module('timesheetApp', []);

/**
 * TimesheetFormCtrl
 *
 * ⚠️  INTENTIONAL LEGACY CODE — Do not modernise this controller yet.
 *     Attendees will use AI to refactor it in the workshop.
 *
 * Current state:
 *   - Uses $scope instead of controllerAs / vm
 *   - Uses $http directly instead of a dedicated service
 *   - submitTimesheet() only console.logs — no real API call
 *   - No loading state, no error handling
 */
angular.module('timesheetApp')
  .controller('TimesheetFormCtrl', ['$scope', '$http', function($scope, $http) {

    // ── Model ──────────────────────────────────────────────
    $scope.entry = {
      workDate: null,
      hoursWorked: null,
      projectCode: '',
      description: ''
    };

    $scope.errorMessage   = '';
    $scope.successMessage = '';

    // ── Actions ────────────────────────────────────────────

    /**
     * ⚠️  STUB: Just logs to console for now.
     *
     * TODO (Workshop Task — Issue #19):
     *   Replace this with a real $http.post() call to:
     *   POST /api/v1/timesheets
     *   Body: { workDate, hoursWorked, projectCode, description }
     *
     *   On success: show $scope.successMessage
     *   On error:   show $scope.errorMessage with the server's message
     */
    $scope.submitTimesheet = function() {
      console.log('submitTimesheet() called with entry:', $scope.entry);

      // ← Attendees replace this stub with a real API call using AI
    };

  }]);
