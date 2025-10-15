import React from 'react';
import Icon from '../../../components/AppIcon';

const ActiveRentalsOverview = () => {
  const overviewStats = [
    {
      id: 1,
      title: "Current Utilization",
      value: "78%",
      change: "+5.2%",
      changeType: "positive",
      icon: "Activity",
      description: "Equipment in use",
      color: "text-success"
    },
    {
      id: 2,
      title: "Overdue Items",
      value: "12",
      change: "-3",
      changeType: "positive",
      icon: "AlertTriangle",
      description: "Items past return time",
      color: "text-warning"
    },
    {
      id: 3,
      title: "Revenue/Hour",
      value: "$45.80",
      change: "+$2.30",
      changeType: "positive",
      icon: "DollarSign",
      description: "Average hourly rate",
      color: "text-success"
    },
    {
      id: 4,
      title: "Available Equipment",
      value: "156",
      change: "-24",
      changeType: "neutral",
      icon: "Package",
      description: "Ready for rental",
      color: "text-secondary"
    }
  ];

  const getChangeColor = (type) => {
    switch (type) {
      case 'positive':
        return 'text-success';
      case 'negative':
        return 'text-error';
      default:
        return 'text-muted-foreground';
    }
  };

  return (
    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">
      {overviewStats?.map((stat) => (
        <div key={stat?.id} className="bg-card border border-border rounded-lg p-6 hover:shadow-soft-md transition-smooth">
          <div className="flex items-center justify-between mb-4">
            <div className={`flex items-center justify-center w-12 h-12 rounded-lg bg-muted ${stat?.color}`}>
              <Icon name={stat?.icon} size={24} />
            </div>
            <div className={`flex items-center space-x-1 text-sm font-medium ${getChangeColor(stat?.changeType)}`}>
              <Icon 
                name={stat?.changeType === 'positive' ? 'TrendingUp' : stat?.changeType === 'negative' ? 'TrendingDown' : 'Minus'} 
                size={16} 
              />
              <span>{stat?.change}</span>
            </div>
          </div>
          
          <div className="space-y-2">
            <h3 className="text-2xl font-heading font-bold text-foreground">{stat?.value}</h3>
            <p className="text-sm font-body font-medium text-foreground">{stat?.title}</p>
            <p className="text-xs text-muted-foreground">{stat?.description}</p>
          </div>
        </div>
      ))}
    </div>
  );
};

export default ActiveRentalsOverview;