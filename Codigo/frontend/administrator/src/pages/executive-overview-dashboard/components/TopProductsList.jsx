import React from 'react';
import Icon from '../../../components/AppIcon';
import Image from '../../../components/AppImage';

const TopProductsList = ({ products, className = '' }) => {
  const getRankIcon = (rank) => {
    switch (rank) {
      case 1:
        return { icon: 'Trophy', color: 'text-warning' };
      case 2:
        return { icon: 'Medal', color: 'text-muted-foreground' };
      case 3:
        return { icon: 'Award', color: 'text-warning/70' };
      default:
        return { icon: 'Circle', color: 'text-muted-foreground' };
    }
  };

  const getChangeIcon = (change) => {
    if (change > 0) return { icon: 'TrendingUp', color: 'text-success' };
    if (change < 0) return { icon: 'TrendingDown', color: 'text-error' };
    return { icon: 'Minus', color: 'text-muted-foreground' };
  };

  return (
    <div className={`bg-card border border-border rounded-lg p-6 h-full ${className}`}>
      <div className="flex items-center justify-between mb-6">
        <div>
          <h3 className="text-lg font-heading font-semibold text-foreground">Top Performing Products</h3>
          <p className="text-sm text-muted-foreground">Best sellers this month</p>
        </div>
        <button className="text-primary hover:text-primary/80 text-sm font-medium transition-smooth">
          View All
        </button>
      </div>
      <div className="space-y-4">
        {products?.map((product, index) => {
          const rank = index + 1;
          const rankInfo = getRankIcon(rank);
          const changeInfo = getChangeIcon(product?.change);

          return (
            <div key={product?.id} className="flex items-center space-x-4 p-3 rounded-lg hover:bg-muted transition-smooth">
              <div className="flex items-center space-x-3">
                <div className={`${rankInfo?.color}`}>
                  <Icon name={rankInfo?.icon} size={20} />
                </div>
                <div className="w-12 h-12 rounded-lg overflow-hidden bg-muted">
                  <Image
                    src={product?.image}
                    alt={product?.name}
                    className="w-full h-full object-cover"
                  />
                </div>
              </div>
              <div className="flex-1 min-w-0">
                <h4 className="font-body font-medium text-foreground truncate">{product?.name}</h4>
                <p className="text-sm text-muted-foreground">{product?.category}</p>
              </div>
              <div className="text-right">
                <div className="font-body font-semibold text-foreground">${product?.revenue?.toLocaleString()}</div>
                <div className={`flex items-center space-x-1 text-sm ${changeInfo?.color}`}>
                  <Icon name={changeInfo?.icon} size={14} />
                  <span>{Math.abs(product?.change)}%</span>
                </div>
              </div>
            </div>
          );
        })}
      </div>
      <div className="mt-6 pt-4 border-t border-border">
        <div className="flex items-center justify-between text-sm">
          <span className="text-muted-foreground">Total Products Tracked</span>
          <span className="font-medium text-foreground">247 items</span>
        </div>
      </div>
    </div>
  );
};

export default TopProductsList;