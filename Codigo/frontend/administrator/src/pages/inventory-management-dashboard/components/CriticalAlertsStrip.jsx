import React, { useState } from 'react';
import Icon from '../../../components/AppIcon';
import Button from '../../../components/ui/Button';

const CriticalAlertsStrip = () => {
  const [isExpanded, setIsExpanded] = useState(false);

  const criticalAlerts = [
    {
      id: 1,
      type: "low-stock",
      product: "Premium Fishing Rods",
      currentStock: 3,
      minThreshold: 10,
      supplier: "AquaGear Supplies",
      leadTime: "5-7 days",
      suggestedOrder: 25,
      priority: "high"
    },
    {
      id: 2,
      type: "out-of-stock",
      product: "Tackle Box Sets",
      currentStock: 0,
      minThreshold: 15,
      supplier: "FishMaster Co.",
      leadTime: "3-5 days",
      suggestedOrder: 30,
      priority: "critical"
    },
    {
      id: 3,
      type: "low-stock",
      product: "Bait Containers",
      currentStock: 8,
      minThreshold: 20,
      supplier: "Marine Supplies Inc.",
      leadTime: "2-3 days",
      suggestedOrder: 40,
      priority: "medium"
    },
    {
      id: 4,
      type: "supplier-delay",
      product: "Fishing Nets",
      currentStock: 12,
      minThreshold: 15,
      supplier: "NetCraft Ltd.",
      leadTime: "10-14 days",
      suggestedOrder: 20,
      priority: "high"
    }
  ];

  const getPriorityColor = (priority) => {
    switch (priority) {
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

  const getAlertIcon = (type) => {
    switch (type) {
      case 'out-of-stock':
        return 'XCircle';
      case 'low-stock':
        return 'AlertTriangle';
      case 'supplier-delay':
        return 'Clock';
      default:
        return 'AlertCircle';
    }
  };

  const handleReorder = (alert) => {
    console.log(`Reordering ${alert?.suggestedOrder} units of ${alert?.product}`);
  };

  const handleDismiss = (alertId) => {
    console.log(`Dismissing alert ${alertId}`);
  };

  return (
    <div className="bg-card border border-border rounded-lg overflow-hidden">
      {/* Header */}
      <div className="flex items-center justify-between p-4 bg-error/5 border-b border-border">
        <div className="flex items-center space-x-3">
          <Icon name="AlertTriangle" size={20} className="text-error" />
          <h2 className="font-heading font-semibold text-foreground">
            Critical Inventory Alerts
          </h2>
          <span className="inline-flex items-center px-2 py-1 rounded-full bg-error text-error-foreground text-xs font-medium">
            {criticalAlerts?.length} Active
          </span>
        </div>
        <div className="flex items-center space-x-2">
          <Button
            variant="ghost"
            size="sm"
            onClick={() => setIsExpanded(!isExpanded)}
            iconName={isExpanded ? 'ChevronUp' : 'ChevronDown'}
            iconPosition="right"
          >
            {isExpanded ? 'Collapse' : 'View All'}
          </Button>
          <Button variant="outline" size="sm" iconName="Settings" iconPosition="left">
            Configure
          </Button>
        </div>
      </div>
      {/* Alerts Content */}
      <div className={`transition-all duration-300 ${isExpanded ? 'max-h-none' : 'max-h-32 overflow-hidden'}`}>
        <div className="divide-y divide-border">
          {criticalAlerts?.map((alert) => (
            <div key={alert?.id} className="p-4 hover:bg-muted/50 transition-smooth">
              <div className="flex items-center justify-between">
                <div className="flex items-center space-x-4 flex-1">
                  <Icon 
                    name={getAlertIcon(alert?.type)} 
                    size={20} 
                    className="text-error flex-shrink-0" 
                  />
                  
                  <div className="flex-1 min-w-0">
                    <div className="flex items-center space-x-2 mb-1">
                      <h3 className="font-body font-medium text-foreground truncate">
                        {alert?.product}
                      </h3>
                      <span className={`inline-flex items-center px-2 py-1 rounded-full text-xs font-medium ${getPriorityColor(alert?.priority)}`}>
                        {alert?.priority?.toUpperCase()}
                      </span>
                    </div>
                    
                    <div className="flex items-center space-x-4 text-sm text-muted-foreground">
                      <span>Stock: {alert?.currentStock} / {alert?.minThreshold}</span>
                      <span>•</span>
                      <span>Supplier: {alert?.supplier}</span>
                      <span>•</span>
                      <span>Lead Time: {alert?.leadTime}</span>
                    </div>
                  </div>
                </div>

                <div className="flex items-center space-x-2 ml-4">
                  <div className="text-right mr-4">
                    <p className="text-sm font-medium text-foreground">
                      Suggested Order: {alert?.suggestedOrder} units
                    </p>
                    <p className="text-xs text-muted-foreground">
                      Est. Cost: ${(alert?.suggestedOrder * 25)?.toLocaleString()}
                    </p>
                  </div>
                  
                  <Button
                    variant="default"
                    size="sm"
                    onClick={() => handleReorder(alert)}
                    iconName="ShoppingCart"
                    iconPosition="left"
                  >
                    Reorder
                  </Button>
                  
                  <Button
                    variant="ghost"
                    size="sm"
                    onClick={() => handleDismiss(alert?.id)}
                    iconName="X"
                  />
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>
      {/* Quick Actions Footer */}
      <div className="p-4 bg-muted/30 border-t border-border">
        <div className="flex items-center justify-between">
          <div className="flex items-center space-x-4 text-sm text-muted-foreground">
            <span>Last updated: 2 minutes ago</span>
            <span>•</span>
            <span>Auto-refresh: Every 5 minutes</span>
          </div>
          <div className="flex items-center space-x-2">
            <Button variant="outline" size="sm" iconName="Download" iconPosition="left">
              Export Report
            </Button>
            <Button variant="outline" size="sm" iconName="Mail" iconPosition="left">
              Email Alerts
            </Button>
          </div>
        </div>
      </div>
    </div>
  );
};

export default CriticalAlertsStrip;