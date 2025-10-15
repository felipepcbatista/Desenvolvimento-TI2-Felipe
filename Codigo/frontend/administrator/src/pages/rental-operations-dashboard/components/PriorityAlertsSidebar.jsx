import React, { useState } from 'react';
import Icon from '../../../components/AppIcon';
import Button from '../../../components/ui/Button';

const PriorityAlertsSidebar = () => {
  const [activeTab, setActiveTab] = useState('overdue');

  const overdueAlerts = [
    {
      id: 1,
      type: 'overdue',
      equipment: "Kayak #K07",
      customer: "Sarah Johnson",
      phone: "+1 (555) 123-4567",
      overdueBy: "2h 15m",
      location: "South Lake",
      severity: "high",
      lastContact: "1h ago"
    },
    {
      id: 2,
      type: 'overdue',
      equipment: "Tackle Box Premium #T15",
      customer: "Mike Davis",
      phone: "+1 (555) 987-6543",
      overdueBy: "45m",
      location: "East Creek",
      severity: "medium",
      lastContact: "30m ago"
    },
    {
      id: 3,
      type: 'overdue',
      equipment: "Fishing Rod Set #A25",
      customer: "Tom Wilson",
      phone: "+1 (555) 456-7890",
      overdueBy: "3h 30m",
      location: "North Pond",
      severity: "critical",
      lastContact: "2h ago"
    }
  ];

  const maintenanceAlerts = [
    {
      id: 4,
      type: 'maintenance',
      equipment: "Boat #B03",
      issue: "Engine service due",
      dueDate: "Tomorrow",
      priority: "high",
      estimatedDowntime: "4-6 hours",
      lastService: "3 months ago"
    },
    {
      id: 5,
      type: 'maintenance',
      equipment: "Kayak #K12",
      issue: "Hull inspection required",
      dueDate: "In 3 days",
      priority: "medium",
      estimatedDowntime: "2 hours",
      lastService: "6 months ago"
    },
    {
      id: 6,
      type: 'maintenance',
      equipment: "Fishing Chair Set #C15",
      issue: "Fabric replacement needed",
      dueDate: "Next week",
      priority: "low",
      estimatedDowntime: "1 hour",
      lastService: "1 year ago"
    }
  ];

  const waitlistAlerts = [
    {
      id: 7,
      type: 'waitlist',
      equipment: "Premium Boat Package",
      waitingCustomers: 8,
      nextAvailable: "2:30 PM",
      avgWaitTime: "45 minutes",
      revenue: "$960.00"
    },
    {
      id: 8,
      type: 'waitlist',
      equipment: "Deluxe Fishing Kit",
      waitingCustomers: 5,
      nextAvailable: "1:15 PM",
      avgWaitTime: "30 minutes",
      revenue: "$225.00"
    },
    {
      id: 9,
      type: 'waitlist',
      equipment: "Family Kayak Set",
      waitingCustomers: 12,
      nextAvailable: "4:00 PM",
      avgWaitTime: "1.5 hours",
      revenue: "$864.00"
    }
  ];

  const tabs = [
    { id: 'overdue', label: 'Overdue', count: overdueAlerts?.length, icon: 'AlertTriangle' },
    { id: 'maintenance', label: 'Maintenance', count: maintenanceAlerts?.length, icon: 'Wrench' },
    { id: 'waitlist', label: 'Waitlist', count: waitlistAlerts?.length, icon: 'Users' }
  ];

  const getSeverityColor = (severity) => {
    switch (severity) {
      case 'critical':
        return 'bg-error text-error-foreground';
      case 'high':
        return 'bg-warning text-warning-foreground';
      case 'medium':
        return 'bg-secondary text-secondary-foreground';
      default:
        return 'bg-muted text-muted-foreground';
    }
  };

  const getPriorityColor = (priority) => {
    switch (priority) {
      case 'high':
        return 'text-error';
      case 'medium':
        return 'text-warning';
      default:
        return 'text-muted-foreground';
    }
  };

  const renderOverdueAlerts = () => (
    <div className="space-y-4">
      {overdueAlerts?.map((alert) => (
        <div key={alert?.id} className="border border-border rounded-lg p-4 bg-error/5">
          <div className="flex items-start justify-between mb-3">
            <div className="flex-1">
              <h4 className="font-body font-medium text-foreground">{alert?.equipment}</h4>
              <p className="text-sm text-muted-foreground">{alert?.customer}</p>
            </div>
            <span className={`text-xs font-medium px-2 py-1 rounded-full ${getSeverityColor(alert?.severity)}`}>
              {alert?.severity}
            </span>
          </div>
          
          <div className="space-y-2 mb-4">
            <div className="flex items-center justify-between text-sm">
              <span className="text-muted-foreground">Overdue by:</span>
              <span className="font-medium text-error">{alert?.overdueBy}</span>
            </div>
            <div className="flex items-center justify-between text-sm">
              <span className="text-muted-foreground">Location:</span>
              <span className="text-foreground">{alert?.location}</span>
            </div>
            <div className="flex items-center justify-between text-sm">
              <span className="text-muted-foreground">Last contact:</span>
              <span className="text-foreground">{alert?.lastContact}</span>
            </div>
          </div>

          <div className="flex space-x-2">
            <Button variant="outline" size="sm" iconName="Phone" iconPosition="left" className="flex-1">
              Call
            </Button>
            <Button variant="default" size="sm" iconName="MessageSquare" iconPosition="left" className="flex-1">
              SMS
            </Button>
          </div>
        </div>
      ))}
    </div>
  );

  const renderMaintenanceAlerts = () => (
    <div className="space-y-4">
      {maintenanceAlerts?.map((alert) => (
        <div key={alert?.id} className="border border-border rounded-lg p-4 bg-warning/5">
          <div className="flex items-start justify-between mb-3">
            <div className="flex-1">
              <h4 className="font-body font-medium text-foreground">{alert?.equipment}</h4>
              <p className="text-sm text-muted-foreground">{alert?.issue}</p>
            </div>
            <Icon name="Wrench" size={16} className={getPriorityColor(alert?.priority)} />
          </div>
          
          <div className="space-y-2 mb-4">
            <div className="flex items-center justify-between text-sm">
              <span className="text-muted-foreground">Due:</span>
              <span className="font-medium text-warning">{alert?.dueDate}</span>
            </div>
            <div className="flex items-center justify-between text-sm">
              <span className="text-muted-foreground">Downtime:</span>
              <span className="text-foreground">{alert?.estimatedDowntime}</span>
            </div>
            <div className="flex items-center justify-between text-sm">
              <span className="text-muted-foreground">Last service:</span>
              <span className="text-foreground">{alert?.lastService}</span>
            </div>
          </div>

          <Button variant="outline" size="sm" iconName="Calendar" iconPosition="left" className="w-full">
            Schedule Maintenance
          </Button>
        </div>
      ))}
    </div>
  );

  const renderWaitlistAlerts = () => (
    <div className="space-y-4">
      {waitlistAlerts?.map((alert) => (
        <div key={alert?.id} className="border border-border rounded-lg p-4 bg-secondary/5">
          <div className="flex items-start justify-between mb-3">
            <div className="flex-1">
              <h4 className="font-body font-medium text-foreground">{alert?.equipment}</h4>
              <p className="text-sm text-muted-foreground">{alert?.waitingCustomers} customers waiting</p>
            </div>
            <Icon name="Users" size={16} className="text-secondary" />
          </div>
          
          <div className="space-y-2 mb-4">
            <div className="flex items-center justify-between text-sm">
              <span className="text-muted-foreground">Next available:</span>
              <span className="font-medium text-secondary">{alert?.nextAvailable}</span>
            </div>
            <div className="flex items-center justify-between text-sm">
              <span className="text-muted-foreground">Avg wait:</span>
              <span className="text-foreground">{alert?.avgWaitTime}</span>
            </div>
            <div className="flex items-center justify-between text-sm">
              <span className="text-muted-foreground">Potential revenue:</span>
              <span className="font-medium text-success">{alert?.revenue}</span>
            </div>
          </div>

          <Button variant="outline" size="sm" iconName="Bell" iconPosition="left" className="w-full">
            Notify Customers
          </Button>
        </div>
      ))}
    </div>
  );

  return (
    <div className="bg-card border border-border rounded-lg p-6 h-fit">
      <div className="flex items-center justify-between mb-6">
        <h3 className="text-lg font-heading font-semibold text-foreground">Priority Alerts</h3>
        <Button variant="ghost" size="icon">
          <Icon name="Settings" size={16} />
        </Button>
      </div>
      <div className="flex space-x-1 mb-6 bg-muted rounded-lg p-1">
        {tabs?.map((tab) => (
          <button
            key={tab?.id}
            onClick={() => setActiveTab(tab?.id)}
            className={`flex-1 flex items-center justify-center space-x-2 px-3 py-2 rounded-md text-sm font-medium transition-smooth ${
              activeTab === tab?.id
                ? 'bg-card text-foreground shadow-soft'
                : 'text-muted-foreground hover:text-foreground'
            }`}
          >
            <Icon name={tab?.icon} size={14} />
            <span>{tab?.label}</span>
            {tab?.count > 0 && (
              <span className={`text-xs px-1.5 py-0.5 rounded-full ${
                activeTab === tab?.id ? 'bg-primary text-primary-foreground' : 'bg-muted-foreground text-white'
              }`}>
                {tab?.count}
              </span>
            )}
          </button>
        ))}
      </div>
      <div className="max-h-96 overflow-y-auto">
        {activeTab === 'overdue' && renderOverdueAlerts()}
        {activeTab === 'maintenance' && renderMaintenanceAlerts()}
        {activeTab === 'waitlist' && renderWaitlistAlerts()}
      </div>
    </div>
  );
};

export default PriorityAlertsSidebar;