import React, { useState } from 'react';
import Icon from '../../../components/AppIcon';
import Button from '../../../components/ui/Button';

const RentalHistoryTable = () => {
  const [sortField, setSortField] = useState('returnTime');
  const [sortDirection, setSortDirection] = useState('desc');
  const [filterStatus, setFilterStatus] = useState('all');

  const rentalHistory = [
    {
      id: 1,
      equipment: "Premium Boat Package #B01",
      customer: "John Smith",
      phone: "+1 (555) 123-4567",
      startTime: "2025-01-10 08:00",
      endTime: "2025-01-10 16:00",
      returnTime: "2025-01-10 15:45",
      duration: "7h 45m",
      status: "returned",
      condition: "excellent",
      revenue: "$120.00",
      deposit: "$50.00",
      location: "North Pond",
      notes: "Customer very satisfied, equipment in perfect condition"
    },
    {
      id: 2,
      equipment: "Deluxe Fishing Kit #F12",
      customer: "Sarah Johnson",
      phone: "+1 (555) 987-6543",
      startTime: "2025-01-10 09:30",
      endTime: "2025-01-10 17:30",
      returnTime: null,
      duration: "8h",
      status: "active",
      condition: null,
      revenue: "$45.00",
      deposit: "$25.00",
      location: "South Lake",
      notes: "Regular customer, extended rental approved"
    },
    {
      id: 3,
      equipment: "Family Kayak Set #K08",
      customer: "Mike Davis",
      phone: "+1 (555) 456-7890",
      startTime: "2025-01-10 07:00",
      endTime: "2025-01-10 15:00",
      returnTime: "2025-01-10 18:30",
      duration: "11h 30m",
      status: "overdue",
      condition: "good",
      revenue: "$72.00",
      deposit: "$40.00",
      location: "East Creek",
      notes: "Late return, additional charges applied"
    },
    {
      id: 4,
      equipment: "Tackle Box Premium #T15",
      customer: "Lisa Wilson",
      phone: "+1 (555) 321-0987",
      startTime: "2025-01-10 10:00",
      endTime: "2025-01-10 18:00",
      returnTime: "2025-01-10 17:30",
      duration: "7h 30m",
      status: "returned",
      condition: "fair",
      revenue: "$36.00",
      deposit: "$20.00",
      location: "West Reservoir",
      notes: "Minor wear on tackle box, cleaning required"
    },
    {
      id: 5,
      equipment: "Fishing Chair Set #C09",
      customer: "Robert Brown",
      phone: "+1 (555) 654-3210",
      startTime: "2025-01-10 06:00",
      endTime: "2025-01-10 14:00",
      returnTime: "2025-01-10 13:45",
      duration: "7h 45m",
      status: "returned",
      condition: "excellent",
      revenue: "$24.00",
      deposit: "$15.00",
      location: "Main Facility",
      notes: "Early return, partial refund processed"
    }
  ];

  const statusOptions = [
    { value: 'all', label: 'All Status' },
    { value: 'active', label: 'Active' },
    { value: 'returned', label: 'Returned' },
    { value: 'overdue', label: 'Overdue' }
  ];

  const getStatusColor = (status) => {
    switch (status) {
      case 'active':
        return 'bg-success/10 text-success border-success/20';
      case 'overdue':
        return 'bg-error/10 text-error border-error/20';
      case 'returned':
        return 'bg-muted text-muted-foreground border-border';
      default:
        return 'bg-secondary/10 text-secondary border-secondary/20';
    }
  };

  const getConditionColor = (condition) => {
    switch (condition) {
      case 'excellent':
        return 'text-success';
      case 'good':
        return 'text-secondary';
      case 'fair':
        return 'text-warning';
      case 'poor':
        return 'text-error';
      default:
        return 'text-muted-foreground';
    }
  };

  const getConditionIcon = (condition) => {
    switch (condition) {
      case 'excellent':
        return 'CheckCircle2';
      case 'good':
        return 'CheckCircle';
      case 'fair':
        return 'AlertCircle';
      case 'poor':
        return 'XCircle';
      default:
        return 'HelpCircle';
    }
  };

  const handleSort = (field) => {
    if (sortField === field) {
      setSortDirection(sortDirection === 'asc' ? 'desc' : 'asc');
    } else {
      setSortField(field);
      setSortDirection('asc');
    }
  };

  const filteredData = rentalHistory?.filter(rental => 
    filterStatus === 'all' || rental?.status === filterStatus
  );

  const formatDateTime = (dateTime) => {
    if (!dateTime) return '-';
    const date = new Date(dateTime);
    return date?.toLocaleString('en-US', {
      month: 'short',
      day: 'numeric',
      hour: '2-digit',
      minute: '2-digit'
    });
  };

  return (
    <div className="bg-card border border-border rounded-lg p-6">
      <div className="flex flex-col lg:flex-row lg:items-center lg:justify-between mb-6 space-y-4 lg:space-y-0">
        <div>
          <h3 className="text-lg font-heading font-semibold text-foreground">Rental History</h3>
          <p className="text-sm text-muted-foreground">Comprehensive rental tracking and analysis</p>
        </div>
        
        <div className="flex flex-col sm:flex-row space-y-2 sm:space-y-0 sm:space-x-4">
          <select
            value={filterStatus}
            onChange={(e) => setFilterStatus(e?.target?.value)}
            className="px-3 py-2 text-sm border border-border rounded-md bg-card text-foreground focus:outline-none focus:ring-2 focus:ring-primary"
          >
            {statusOptions?.map((option) => (
              <option key={option?.value} value={option?.value}>
                {option?.label}
              </option>
            ))}
          </select>
          
          <Button variant="outline" iconName="Download" iconPosition="left">
            Export
          </Button>
        </div>
      </div>
      <div className="overflow-x-auto">
        <table className="w-full">
          <thead>
            <tr className="border-b border-border">
              <th className="text-left py-3 px-4 font-medium text-muted-foreground">
                <button
                  onClick={() => handleSort('equipment')}
                  className="flex items-center space-x-1 hover:text-foreground transition-smooth"
                >
                  <span>Equipment</span>
                  <Icon name="ArrowUpDown" size={14} />
                </button>
              </th>
              <th className="text-left py-3 px-4 font-medium text-muted-foreground">Customer</th>
              <th className="text-left py-3 px-4 font-medium text-muted-foreground">
                <button
                  onClick={() => handleSort('startTime')}
                  className="flex items-center space-x-1 hover:text-foreground transition-smooth"
                >
                  <span>Start Time</span>
                  <Icon name="ArrowUpDown" size={14} />
                </button>
              </th>
              <th className="text-left py-3 px-4 font-medium text-muted-foreground">
                <button
                  onClick={() => handleSort('returnTime')}
                  className="flex items-center space-x-1 hover:text-foreground transition-smooth"
                >
                  <span>Return Time</span>
                  <Icon name="ArrowUpDown" size={14} />
                </button>
              </th>
              <th className="text-left py-3 px-4 font-medium text-muted-foreground">Duration</th>
              <th className="text-left py-3 px-4 font-medium text-muted-foreground">Status</th>
              <th className="text-left py-3 px-4 font-medium text-muted-foreground">Condition</th>
              <th className="text-left py-3 px-4 font-medium text-muted-foreground">
                <button
                  onClick={() => handleSort('revenue')}
                  className="flex items-center space-x-1 hover:text-foreground transition-smooth"
                >
                  <span>Revenue</span>
                  <Icon name="ArrowUpDown" size={14} />
                </button>
              </th>
              <th className="text-left py-3 px-4 font-medium text-muted-foreground">Actions</th>
            </tr>
          </thead>
          <tbody>
            {filteredData?.map((rental) => (
              <tr key={rental?.id} className="border-b border-border hover:bg-muted/50 transition-smooth">
                <td className="py-4 px-4">
                  <div>
                    <p className="font-medium text-foreground">{rental?.equipment}</p>
                    <p className="text-sm text-muted-foreground">{rental?.location}</p>
                  </div>
                </td>
                <td className="py-4 px-4">
                  <div>
                    <p className="font-medium text-foreground">{rental?.customer}</p>
                    <p className="text-sm text-muted-foreground">{rental?.phone}</p>
                  </div>
                </td>
                <td className="py-4 px-4 text-sm text-foreground">
                  {formatDateTime(rental?.startTime)}
                </td>
                <td className="py-4 px-4 text-sm text-foreground">
                  {formatDateTime(rental?.returnTime)}
                </td>
                <td className="py-4 px-4 text-sm text-foreground">
                  {rental?.duration}
                </td>
                <td className="py-4 px-4">
                  <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium border ${getStatusColor(rental?.status)}`}>
                    {rental?.status?.charAt(0)?.toUpperCase() + rental?.status?.slice(1)}
                  </span>
                </td>
                <td className="py-4 px-4">
                  {rental?.condition ? (
                    <div className="flex items-center space-x-1">
                      <Icon 
                        name={getConditionIcon(rental?.condition)} 
                        size={16} 
                        className={getConditionColor(rental?.condition)} 
                      />
                      <span className={`text-sm ${getConditionColor(rental?.condition)}`}>
                        {rental?.condition?.charAt(0)?.toUpperCase() + rental?.condition?.slice(1)}
                      </span>
                    </div>
                  ) : (
                    <span className="text-sm text-muted-foreground">-</span>
                  )}
                </td>
                <td className="py-4 px-4">
                  <div>
                    <p className="font-medium text-foreground">{rental?.revenue}</p>
                    <p className="text-xs text-muted-foreground">Deposit: {rental?.deposit}</p>
                  </div>
                </td>
                <td className="py-4 px-4">
                  <div className="flex items-center space-x-2">
                    {rental?.status === 'active' && (
                      <>
                        <Button variant="ghost" size="sm" iconName="Phone">
                          Call
                        </Button>
                        <Button variant="ghost" size="sm" iconName="Clock">
                          Extend
                        </Button>
                      </>
                    )}
                    {rental?.status === 'overdue' && (
                      <>
                        <Button variant="ghost" size="sm" iconName="AlertTriangle">
                          Alert
                        </Button>
                        <Button variant="ghost" size="sm" iconName="Phone">
                          Call
                        </Button>
                      </>
                    )}
                    <Button variant="ghost" size="sm" iconName="Eye">
                      View
                    </Button>
                  </div>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
      <div className="flex items-center justify-between mt-6 pt-6 border-t border-border">
        <p className="text-sm text-muted-foreground">
          Showing {filteredData?.length} of {rentalHistory?.length} rentals
        </p>
        
        <div className="flex items-center space-x-2">
          <Button variant="outline" size="sm" iconName="ChevronLeft">
            Previous
          </Button>
          <Button variant="outline" size="sm" iconName="ChevronRight">
            Next
          </Button>
        </div>
      </div>
    </div>
  );
};

export default RentalHistoryTable;