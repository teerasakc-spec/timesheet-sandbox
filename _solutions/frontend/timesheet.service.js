'use strict';

/**
 * TimesheetService — wraps $http calls for the Timesheet API.
 * Created by following Workshop Guide 02, Task 1 — refactor to use a dedicated service.
 *
 * The guide says: "inject TimesheetService (not $http directly)"
 */
angular.module('timesheetApp')
  .service('TimesheetService', ['$http', function($http) {

    var API_BASE = 'http://localhost:8080/api/v1/timesheets';

    this.save = function(entry) {
      return $http.post(API_BASE, entry);
    };

    this.getAll = function() {
      return $http.get(API_BASE);
    };

    this.updateStatus = function(id, status) {
      return $http.patch(API_BASE + '/' + id + '/status', { status: status });
    };

  }]);
