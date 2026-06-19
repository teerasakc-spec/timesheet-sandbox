'use strict';

/**
 * timesheetApp — AngularJS 1.7 Module
 *
 * Refactored by following Workshop Guide 02:
 *   Task 1 — Refactor from $scope controller to component (controllerAs: 'vm')
 *   Task 2 — Fix Issue #20: add ng-disabled, validation, disabled styling
 *   Fix — Added userId selector (backend requires userId in the POST body)
 */
angular.module('timesheetApp', []);

angular.module('timesheetApp')
  .component('timesheetForm', {

    template: [
      '<div class="card">',
      '  <div class="card__header">',
      '    <div class="card__title">',
      '      <span class="card__title-icon card__title-icon--form">📝</span>',
      '      New Timesheet Entry',
      '    </div>',
      '    <div class="card__subtitle">Log your hours and submit for approval</div>',
      '  </div>',
      '',
      '  <form name="vm.timesheetForm" novalidate>',
      '',
      '    <div class="form-group">',
      '      <label for="userId">User</label>',
      '      <select id="userId"',
      '              ng-model="vm.entry.userId"',
      '              name="userId"',
      '              required>',
      '        <option value="" disabled>Select user…</option>',
      '        <option value="1">Alice Trainer</option>',
      '        <option value="2">Bob Developer</option>',
      '        <option value="3">Carol Designer</option>',
      '      </select>',
      '    </div>',
      '',
      '    <div class="form-row">',
      '      <div class="form-group">',
      '        <label for="workDate">Work Date</label>',
      '        <input id="workDate" type="date"',
      '               ng-model="vm.entry.workDate"',
      '               ng-model-options="{ timezone: \'utc\' }"',
      '               name="workDate"',
      '               required />',
      '      </div>',
      '      <div class="form-group">',
      '        <label for="hoursWorked">Hours</label>',
      '        <input id="hoursWorked" type="number"',
      '               ng-model="vm.entry.hoursWorked"',
      '               name="hoursWorked"',
      '               placeholder="0.5 – 8"',
      '               step="0.5"',
      '               min="0.5"',
      '               max="8"',
      '               required />',
      '      </div>',
      '    </div>',
      '',
      '    <div class="form-group">',
      '      <label for="projectCode">Project Code</label>',
      '      <input id="projectCode" type="text"',
      '             ng-model="vm.entry.projectCode"',
      '             name="projectCode"',
      '             placeholder="e.g. PROJ-001"',
      '             required />',
      '    </div>',
      '',
      '    <div class="form-group">',
      '      <label for="description">Description</label>',
      '      <textarea id="description"',
      '                ng-model="vm.entry.description"',
      '                name="description"',
      '                rows="2"',
      '                placeholder="What did you work on?"></textarea>',
      '    </div>',
      '',
      '    <button',
      '      id="btn-submit-timesheet"',
      '      type="button"',
      '      class="btn-submit"',
      '      ng-click="vm.submit()"',
      '      ng-disabled="vm.isSubmitting',
      '        || !vm.entry.userId',
      '        || !vm.entry.workDate',
      '        || !vm.entry.projectCode',
      '        || vm.timesheetForm.hoursWorked.$invalid"',
      '      ng-class="{',
      "        'btn--disabled': vm.isSubmitting",
      '          || !vm.entry.userId',
      '          || !vm.entry.workDate',
      '          || !vm.entry.projectCode',
      '          || vm.timesheetForm.hoursWorked.$invalid',
      '      }"',
      '    >',
      "      {{ vm.isSubmitting ? 'Submitting...' : 'Submit Timesheet' }}",
      '    </button>',
      '',
      '  </form>',
      '',
      '  <div class="status-msg status-msg--error" ng-show="vm.errorMessage">',
      '    {{ vm.errorMessage }}',
      '  </div>',
      '',
      '  <div class="status-msg status-msg--success" ng-show="vm.successMessage">',
      '    {{ vm.successMessage }}',
      '  </div>',
      '</div>'
    ].join('\n'),

    controllerAs: 'vm',

    controller: ['TimesheetService', '$rootScope', '$filter', function(TimesheetService, $rootScope, $filter) {
      var vm = this;

      vm.$onInit = function() {
        vm.entry = {
          userId: '',
          workDate: null,
          hoursWorked: null,
          projectCode: '',
          description: ''
        };
        vm.isSubmitting   = false;
        vm.errorMessage   = '';
        vm.successMessage = '';
      };

      vm.submit = function() {
        vm.isSubmitting = true;
        vm.errorMessage = '';
        vm.successMessage = '';

        // Format date to local YYYY-MM-DD using AngularJS native $filter
        var formattedDate = vm.entry.workDate ? $filter('date')(vm.entry.workDate, 'yyyy-MM-dd') : null;

        // Build payload — userId from select is a string, backend expects Long
        var payload = {
          userId: parseInt(vm.entry.userId, 10),
          workDate: formattedDate,
          hoursWorked: vm.entry.hoursWorked,
          projectCode: vm.entry.projectCode,
          description: vm.entry.description
        };

        TimesheetService.save(payload)
          .then(function(response) {
            var data = response.data.data;
            vm.successMessage = 'Timesheet saved! ID: ' + data.id
              + ' — Status: ' + data.status;
            $rootScope.$broadcast('timesheet:created');
            vm.entry.workDate = null;
            vm.entry.hoursWorked = null;
            vm.entry.projectCode = '';
            vm.entry.description = '';
          })
          .catch(function(response) {
            vm.errorMessage = (response.data && response.data.message)
              ? response.data.message
              : 'An unexpected error occurred.';
          })
          .finally(function() {
            vm.isSubmitting = false;
          });
      };
    }]
  });
