import React from 'react';
import Icon from '../../../components/AppIcon';

const InventoryKPICards = () => {
  const kpiData = [
    {
      id: 1,
      title: "Total Inventory Value",
      value: "$847,250",
      change: "+12.5%",
      changeType: "positive",
      icon: "DollarSign",
      description: "Current stock valuation",
      lastUpdated: "2 min ago"
    },
    {
      id: 2,
      title: "Inventory Turnover Rate",
      value: "4.2x",
      change: "+0.3x",
      changeType: "positive",
      icon: "RotateCcw",
      description: "Annual turnover ratio",
      lastUpdated: "5 min ago"
    },
    {
      id: 3,
      title: "Stockout Frequency",
      value: "2.1%",
      change: "-0.8%",
      changeType: "positive",
      icon: "AlertTriangle",
      description: "Items out of stock",
      lastUpdated: "1 min ago"
    },
    {
      id: 4,
      title: "Pending Orders",
      value: "47",
      change: "+12",
      changeType: "neutral",
      icon: "ShoppingCart",
      description: "Orders awaiting delivery",
      lastUpdated: "3 min ago"
    },
    {
      id: 5,
      title: "Aging Inventory",
      value: "$23,450",
      change: "-$2,100",
      changeType: "positive",
      icon: "Clock",
      description: "Stock over 90 days",
      lastUpdated: "4 min ago"
    },
    {
      id: 6,
      title: "Low Stock Items",
      value: "18",
      change: "+3",
      changeType: "negative",
      icon: "Package",
      description: "Below minimum threshold",
      lastUpdated: "1 min ago"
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

  const getChangeIcon = (type) => {
    switch (type) {
      case 'positive':
        return 'TrendingUp';
      case 'negative':
        return 'TrendingDown';
      default:
        return 'Minus';
    }
  };

  return (
    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-6 gap-6">
      {kpiData?.map((kpi) => (
        <div
          key={kpi?.id}
          className="bg-card border border-border rounded-lg p-6 hover:shadow-soft-md transition-smooth"
        >
          <div className="flex items-center justify-between mb-4">
            <div className="flex items-center justify-center w-12 h-12 bg-primary/10 rounded-lg">
              <Icon name={kpi?.icon} size={24} className="text-primary" />
            </div>
            <div className="flex items-center space-x-1">
              <div className="w-2 h-2 bg-success rounded-full animate-pulse" />
              <span className="text-xs text-muted-foreground">Live</span>
            </div>
          </div>

          <div className="space-y-2">
            <h3 className="text-sm font-body font-medium text-muted-foreground">
              {kpi?.title}
            </h3>
            <div className="flex items-baseline space-x-2">
              <span className="text-2xl font-heading font-bold text-foreground">
                {kpi?.value}
              </span>
              <div className={`flex items-center space-x-1 ${getChangeColor(kpi?.changeType)}`}>
                <Icon name={getChangeIcon(kpi?.changeType)} size={14} />
                <span className="text-sm font-medium">{kpi?.change}</span>
              </div>
            </div>
            <p className="text-xs text-muted-foreground">{kpi?.description}</p>
            <div className="flex items-center justify-between pt-2">
              <span className="text-xs text-muted-foreground">
                Updated {kpi?.lastUpdated}
              </span>
              <button className="text-xs text-primary hover:text-primary/80 transition-smooth">
                View Details
              </button>
            </div>
          </div>
        </div>
      ))}
    </div>
  );
};

export default InventoryKPICards;