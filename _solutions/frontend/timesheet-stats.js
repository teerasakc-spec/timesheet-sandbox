'use strict';

angular.module('timesheetApp')
  .component('timesheetStats', {

    template: [
      '<div class="stats-bar">',
      '  <div class="stat-card stat-card--draft">',
      '    <div class="stat-card__number">{{ vm.counts.draft }}</div>',
      '    <div class="stat-card__label">Draft</div>',
      '  </div>',
      '  <div class="stat-card stat-card--submitted">',
      '    <div class="stat-card__number">{{ vm.counts.submitted }}</div>',
      '    <div class="stat-card__label">Pending</div>',
      '  </div>',
      '  <div class="stat-card stat-card--approved">',
      '    <div class="stat-card__number">{{ vm.counts.approved }}</div>',
      '    <div class="stat-card__label">Approved</div>',
      '  </div>',
      '  <div class="stat-card stat-card--rejected">',
      '    <div class="stat-card__number">{{ vm.counts.rejected }}</div>',
      '    <div class="stat-card__label">Rejected</div>',
      '  </div>',
      '</div>'
    ].join('\n'),

    controllerAs: 'vm',

    controller: ['TimesheetService', '$rootScope', function(TimesheetService, $rootScope) {
      var vm = this;

      vm.$onInit = function() {
        vm.counts = { draft: 0, submitted: 0, approved: 0, rejected: 0 };
        vm.loadCounts();

        $rootScope.$on('timesheet:created', function() { vm.loadCounts(); });
        $rootScope.$on('timesheet:statusChanged', function() { vm.loadCounts(); });
      };

      vm.loadCounts = function() {
        TimesheetService.getAll()
          .then(function(response) {
            var entries = response.data.data || [];
            vm.counts = { draft: 0, submitted: 0, approved: 0, rejected: 0 };
            entries.forEach(function(e) {
              var key = (e.status || '').toLowerCase();
              if (vm.counts.hasOwnProperty(key)) {
                vm.counts[key]++;
              }
            });
          });
      };
    }]
  });
