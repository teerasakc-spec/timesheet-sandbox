'use strict';

angular.module('timesheetApp')
  .component('timesheetList', {

    template: [
      '<div class="card">',
      '  <div class="card__header">',
      '    <div class="card__title">',
      '      <span class="card__title-icon card__title-icon--list">📊</span>',
      '      Timesheet Entries',
      '    </div>',
      '    <div class="card__subtitle">Review, submit, and approve timesheet records</div>',
      '  </div>',
      '',
      '  <div ng-if="vm.loading" class="loading-bar"></div>',
      '',
      '  <div ng-if="!vm.loading && vm.entries.length === 0" class="empty-state">',
      '    <div class="empty-state__icon">📋</div>',
      '    <div class="empty-state__text">No timesheet entries yet. Submit one above!</div>',
      '  </div>',
      '',
      '  <table class="ts-table" ng-if="!vm.loading && vm.entries.length > 0">',
      '    <thead>',
      '      <tr>',
      '        <th>#</th>',
      '        <th>Date</th>',
      '        <th>User</th>',
      '        <th>Project</th>',
      '        <th>Description</th>',
      '        <th>Hours</th>',
      '        <th>Status</th>',
      '        <th>Actions</th>',
      '      </tr>',
      '    </thead>',
      '    <tbody>',
      '      <tr ng-repeat="entry in vm.entries track by entry.id">',
      '        <td class="td-id">{{ entry.id }}</td>',
      '        <td class="td-date">{{ entry.workDate }}</td>',
      '        <td class="td-user" style="font-weight: 500;">{{ entry.userName }}</td>',
      '        <td>{{ entry.projectCode }}</td>',
      '        <td class="td-desc">{{ entry.description || \'—\' }}</td>',
      '        <td class="td-hours">{{ entry.hoursWorked }}h</td>',
      '        <td>',
      '          <span class="badge badge--{{ entry.status | lowercase }}">{{ entry.status }}</span>',
      '        </td>',
      '        <td>',
      '          <button class="btn-action btn-action--submit" ',
      '                  ng-if="entry.status === \'DRAFT\'" ',
      '                  ng-click="vm.changeStatus(entry.id, \'SUBMITTED\')">Submit</button>',
      '          <button class="btn-action btn-action--approve" ',
      '                  ng-if="entry.status === \'SUBMITTED\'" ',
      '                  ng-click="vm.changeStatus(entry.id, \'APPROVED\')">Approve</button>',
      '          <button class="btn-action btn-action--reject" ',
      '                  ng-if="entry.status === \'SUBMITTED\'" ',
      '                  ng-click="vm.changeStatus(entry.id, \'REJECTED\')">Reject</button>',
      '          <span ng-if="entry.status === \'APPROVED\' || entry.status === \'REJECTED\'" ',
      '                style="font-size:0.75rem; color:#475569;">—</span>',
      '        </td>',
      '      </tr>',
      '    </tbody>',
      '  </table>',
      '</div>',
      '',
      '<!-- Toast notifications -->',
      '<div class="toast-container">',
      '  <div ng-repeat="toast in vm.toasts track by toast.id"',
      '       class="toast toast--{{ toast.type }}">',
      '    <span>{{ toast.icon }}</span> {{ toast.message }}',
      '  </div>',
      '</div>'
    ].join('\n'),

    controllerAs: 'vm',

    controller: ['TimesheetService', '$rootScope', '$timeout', function(TimesheetService, $rootScope, $timeout) {
      var vm = this;
      var toastId = 0;

      vm.$onInit = function() {
        vm.entries = [];
        vm.loading = true;
        vm.toasts = [];
        vm.loadEntries();

        $rootScope.$on('timesheet:created', function() {
          vm.loadEntries();
        });
      };

      vm.loadEntries = function() {
        vm.loading = true;
        TimesheetService.getAll()
          .then(function(response) {
            vm.entries = response.data.data || [];
          })
          .catch(function() {
            vm.showToast('error', '⚠️', 'Failed to load timesheets');
          })
          .finally(function() {
            vm.loading = false;
          });
      };

      vm.changeStatus = function(id, newStatus) {
        TimesheetService.updateStatus(id, newStatus)
          .then(function() {
            var labels = { SUBMITTED: 'submitted', APPROVED: 'approved', REJECTED: 'rejected' };
            var icons = { SUBMITTED: '📤', APPROVED: '✅', REJECTED: '❌' };
            vm.showToast('success', icons[newStatus] || '✓', 'Timesheet #' + id + ' ' + (labels[newStatus] || newStatus));
            vm.loadEntries();
            $rootScope.$emit('timesheet:statusChanged');
          })
          .catch(function(response) {
            var msg = (response.data && response.data.message) ? response.data.message : 'Action failed';
            vm.showToast('error', '⚠️', msg);
          });
      };

      vm.showToast = function(type, icon, message) {
        var id = ++toastId;
        var toast = { id: id, type: type, icon: icon, message: message };
        vm.toasts.push(toast);
        $timeout(function() {
          vm.toasts = vm.toasts.filter(function(t) { return t.id !== id; });
        }, 3500);
      };
    }]
  });
