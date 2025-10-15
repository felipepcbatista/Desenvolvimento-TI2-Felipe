import React, { useState } from 'react';
import Icon from '../../../components/AppIcon';

const RentalTimelineVisualization = () => {
  const [selectedTimeframe, setSelectedTimeframe] = useState('today');
  
  const timeframeOptions = [
    { value: 'today', label: 'Today' },
    { value: 'week', label: 'This Week' },
    { value: 'month', label: 'This Month' }
  ];

  const rentalTimeline = [
    {
      id: 1,
      equipment: "Fishing Rod Set #A12",
      customer: "John Smith",
      startTime: "08:00",
      endTime: "16:00",
      duration: "8h",
      status: "active",
      progress: 65,
      location: "North Pond",
      revenue: "$45.00"
    },
    {
      id: 2,
      equipment: "Kayak #K07",
      customer: "Sarah Johnson",
      startTime: "09:30",
      endTime: "15:30",
      duration: "6h",
      status: "active",
      progress: 80,
      location: "South Lake",
      revenue: "$72.00"
    },
    {
      id: 3,
      equipment: "Tackle Box Premium #T15",
      customer: "Mike Davis",
      startTime: "07:00",
      endTime: "19:00",
      duration: "12h",
      status: "overdue",
      progress: 105,
      location: "East Creek",
      revenue: "$36.00"
    },
    {
      id: 4,
      equipment: "Boat #B03",
      customer: "Lisa Wilson",
      startTime: "10:00",
      endTime: "18:00",
      duration: "8h",
      status: "active",
      progress: 45,
      location: "West Reservoir",
      revenue: "$120.00"
    },
    {
      id: 5,
      equipment: "Fishing Chair Set #C09",
      customer: "Robert Brown",
      startTime: "06:00",
      endTime: "14:00",
      duration: "8h",
      status: "returned",
      progress: 100,
      location: "Main Facility",
      revenue: "$24.00"
    }
  ];

  const getStatusColor = (status) => {
    switch (status) {
      case 'active':
        return 'bg-success';
      case 'overdue':
        return 'bg-error';
      case 'returned':
        return 'bg-muted-foreground';
      default:
        return 'bg-secondary';
    }
  };

  const getStatusIcon = (status) => {
    switch (status) {
      case 'active':
        return 'Play';
      case 'overdue':
        return 'AlertTriangle';
      case 'returned':
        return 'CheckCircle';
      default:
        return 'Clock';
    }
  };

  return (
    <div className="bg-card border border-border rounded-lg p-6">
      <div className="flex items-center justify-between mb-6">
        <div>
          <h3 className="text-lg font-heading font-semibold text-foreground">Rental Timeline</h3>
          <p className="text-sm text-muted-foreground">Real-time equipment tracking and scheduling</p>
        </div>
        
        <div className="flex items-center space-x-2">
          {timeframeOptions?.map((option) => (
            <button
              key={option?.value}
              onClick={() => setSelectedTimeframe(option?.value)}
              className={`px-3 py-1.5 text-sm font-medium rounded-md transition-smooth ${
                selectedTimeframe === option?.value
                  ? 'bg-primary text-primary-foreground'
                  : 'text-muted-foreground hover:text-foreground hover:bg-muted'
              }`}
            >
              {option?.label}
            </button>
          ))}
        </div>
      </div>
      <div className="space-y-4">
        {rentalTimeline?.map((rental) => (
          <div key={rental?.id} className="border border-border rounded-lg p-4 hover:shadow-soft transition-smooth">
            <div className="flex items-center justify-between mb-3">
              <div className="flex items-center space-x-3">
                <div className={`flex items-center justify-center w-8 h-8 rounded-full ${getStatusColor(rental?.status)}`}>
                  <Icon name={getStatusIcon(rental?.status)} size={16} className="text-white" />
                </div>
                <div>
                  <h4 className="font-body font-medium text-foreground">{rental?.equipment}</h4>
                  <p className="text-sm text-muted-foreground">{rental?.customer}</p>
                </div>
              </div>
              
              <div className="text-right">
                <p className="text-sm font-medium text-foreground">{rental?.revenue}</p>
                <p className="text-xs text-muted-foreground">{rental?.duration}</p>
              </div>
            </div>

            <div className="flex items-center justify-between mb-2">
              <div className="flex items-center space-x-4 text-sm text-muted-foreground">
                <span>{rental?.startTime} - {rental?.endTime}</span>
                <span className="flex items-center space-x-1">
                  <Icon name="MapPin" size={14} />
                  <span>{rental?.location}</span>
                </span>
              </div>
              <span className={`text-xs font-medium px-2 py-1 rounded-full ${
                rental?.status === 'active' ? 'bg-success/10 text-success' :
                rental?.status === 'overdue'? 'bg-error/10 text-error' : 'bg-muted text-muted-foreground'
              }`}>
                {rental?.status?.charAt(0)?.toUpperCase() + rental?.status?.slice(1)}
              </span>
            </div>

            <div className="relative">
              <div className="w-full bg-muted rounded-full h-2">
                <div 
                  className={`h-2 rounded-full transition-all duration-300 ${
                    rental?.progress > 100 ? 'bg-error' : 'bg-success'
                  }`}
                  style={{ width: `${Math.min(rental?.progress, 100)}%` }}
                />
              </div>
              <div className="flex justify-between text-xs text-muted-foreground mt-1">
                <span>Start</span>
                <span>{rental?.progress}%</span>
                <span>End</span>
              </div>
            </div>
          </div>
        ))}
      </div>
      <div className="mt-6 flex items-center justify-between">
        <div className="flex items-center space-x-4 text-sm">
          <div className="flex items-center space-x-2">
            <div className="w-3 h-3 bg-success rounded-full"></div>
            <span className="text-muted-foreground">Active</span>
          </div>
          <div className="flex items-center space-x-2">
            <div className="w-3 h-3 bg-error rounded-full"></div>
            <span className="text-muted-foreground">Overdue</span>
          </div>
          <div className="flex items-center space-x-2">
            <div className="w-3 h-3 bg-muted-foreground rounded-full"></div>
            <span className="text-muted-foreground">Returned</span>
          </div>
        </div>
        
        <button className="flex items-center space-x-2 text-sm text-secondary hover:text-secondary/80 transition-smooth">
          <Icon name="RefreshCw" size={16} />
          <span>Auto-refresh: ON</span>
        </button>
      </div>
    </div>
  );
};

export default RentalTimelineVisualization;