import React, { useState } from 'react';
import Icon from '../../../components/AppIcon';
import Button from '../../../components/ui/Button';


const InventoryHeatmap = () => {
  const [selectedCategory, setSelectedCategory] = useState('all');
  const [selectedLocation, setSelectedLocation] = useState('all');

  const heatmapData = [
    // Fishing Equipment
    { category: 'Fishing Equipment', location: 'North Pond', product: 'Fishing Rods', stock: 45, threshold: 20, status: 'good' },
    { category: 'Fishing Equipment', location: 'North Pond', product: 'Reels', stock: 8, threshold: 15, status: 'low' },
    { category: 'Fishing Equipment', location: 'North Pond', product: 'Tackle Boxes', stock: 0, threshold: 10, status: 'critical' },
    { category: 'Fishing Equipment', location: 'South Lake', product: 'Fishing Rods', stock: 32, threshold: 20, status: 'good' },
    { category: 'Fishing Equipment', location: 'South Lake', product: 'Reels', stock: 18, threshold: 15, status: 'good' },
    { category: 'Fishing Equipment', location: 'South Lake', product: 'Tackle Boxes', stock: 12, threshold: 10, status: 'good' },
    
    // Bait & Lures
    { category: 'Bait & Lures', location: 'North Pond', product: 'Live Bait', stock: 25, threshold: 30, status: 'low' },
    { category: 'Bait & Lures', location: 'North Pond', product: 'Artificial Lures', stock: 67, threshold: 25, status: 'good' },
    { category: 'Bait & Lures', location: 'South Lake', product: 'Live Bait', stock: 42, threshold: 30, status: 'good' },
    { category: 'Bait & Lures', location: 'South Lake', product: 'Artificial Lures', stock: 15, threshold: 25, status: 'low' },
    
    // Rental Equipment
    { category: 'Rental Equipment', location: 'East Creek', product: 'Boats', stock: 8, threshold: 5, status: 'good' },
    { category: 'Rental Equipment', location: 'East Creek', product: 'Kayaks', stock: 3, threshold: 8, status: 'low' },
    { category: 'Rental Equipment', location: 'West Reservoir', product: 'Boats', stock: 12, threshold: 5, status: 'good' },
    { category: 'Rental Equipment', location: 'West Reservoir', product: 'Kayaks', stock: 15, threshold: 8, status: 'good' },
    
    // Accessories
    { category: 'Accessories', location: 'Main Facility', product: 'Coolers', stock: 28, threshold: 15, status: 'good' },
    { category: 'Accessories', location: 'Main Facility', product: 'Chairs', stock: 6, threshold: 12, status: 'low' },
    { category: 'Accessories', location: 'Main Facility', product: 'Umbrellas', stock: 0, threshold: 8, status: 'critical' }
  ];

  const categories = ['all', ...new Set(heatmapData.map(item => item.category))];
  const locations = ['all', ...new Set(heatmapData.map(item => item.location))];

  const filteredData = heatmapData?.filter(item => {
    const categoryMatch = selectedCategory === 'all' || item?.category === selectedCategory;
    const locationMatch = selectedLocation === 'all' || item?.location === selectedLocation;
    return categoryMatch && locationMatch;
  });

  const getStatusColor = (status) => {
    switch (status) {
      case 'good':
        return 'bg-success text-success-foreground';
      case 'low':
        return 'bg-warning text-warning-foreground';
      case 'critical':
        return 'bg-error text-error-foreground';
      default:
        return 'bg-muted text-muted-foreground';
    }
  };

  const getStatusIcon = (status) => {
    switch (status) {
      case 'good':
        return 'CheckCircle';
      case 'low':
        return 'AlertTriangle';
      case 'critical':
        return 'XCircle';
      default:
        return 'Circle';
    }
  };

  const getStockPercentage = (stock, threshold) => {
    if (threshold === 0) return 100;
    return Math.min((stock / threshold) * 100, 100);
  };

  return (
    <div className="bg-card border border-border rounded-lg">
      {/* Header */}
      <div className="p-6 border-b border-border">
        <div className="flex items-center justify-between mb-4">
          <h2 className="text-xl font-heading font-semibold text-foreground">
            Inventory Heatmap
          </h2>
          <div className="flex items-center space-x-2">
            <Button variant="outline" size="sm" iconName="RefreshCw" iconPosition="left">
              Refresh
            </Button>
            <Button variant="outline" size="sm" iconName="Settings" iconPosition="left">
              Configure
            </Button>
          </div>
        </div>

        {/* Filters */}
        <div className="flex flex-wrap gap-4">
          <div className="flex items-center space-x-2">
            <label className="text-sm font-medium text-muted-foreground">Category:</label>
            <select
              value={selectedCategory}
              onChange={(e) => setSelectedCategory(e?.target?.value)}
              className="px-3 py-1 text-sm border border-border rounded-md bg-background text-foreground focus:outline-none focus:ring-2 focus:ring-primary"
            >
              {categories?.map(category => (
                <option key={category} value={category}>
                  {category === 'all' ? 'All Categories' : category}
                </option>
              ))}
            </select>
          </div>
          
          <div className="flex items-center space-x-2">
            <label className="text-sm font-medium text-muted-foreground">Location:</label>
            <select
              value={selectedLocation}
              onChange={(e) => setSelectedLocation(e?.target?.value)}
              className="px-3 py-1 text-sm border border-border rounded-md bg-background text-foreground focus:outline-none focus:ring-2 focus:ring-primary"
            >
              {locations?.map(location => (
                <option key={location} value={location}>
                  {location === 'all' ? 'All Locations' : location}
                </option>
              ))}
            </select>
          </div>
        </div>
      </div>
      {/* Heatmap Grid */}
      <div className="p-6">
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-4">
          {filteredData?.map((item, index) => (
            <div
              key={index}
              className="border border-border rounded-lg p-4 hover:shadow-soft-md transition-smooth cursor-pointer"
            >
              <div className="flex items-center justify-between mb-3">
                <div className={`inline-flex items-center px-2 py-1 rounded-full text-xs font-medium ${getStatusColor(item?.status)}`}>
                  <Icon name={getStatusIcon(item?.status)} size={12} className="mr-1" />
                  {item?.status?.toUpperCase()}
                </div>
                <Icon name="MoreVertical" size={16} className="text-muted-foreground" />
              </div>

              <div className="space-y-2">
                <h3 className="font-body font-medium text-foreground">{item?.product}</h3>
                <p className="text-sm text-muted-foreground">{item?.location}</p>
                
                <div className="space-y-1">
                  <div className="flex justify-between text-sm">
                    <span className="text-muted-foreground">Stock Level</span>
                    <span className="font-medium text-foreground">{item?.stock} / {item?.threshold}</span>
                  </div>
                  
                  <div className="w-full bg-muted rounded-full h-2">
                    <div
                      className={`h-2 rounded-full transition-all duration-300 ${
                        item?.status === 'good' ? 'bg-success' :
                        item?.status === 'low' ? 'bg-warning' : 'bg-error'
                      }`}
                      style={{ width: `${getStockPercentage(item?.stock, item?.threshold)}%` }}
                    />
                  </div>
                </div>

                <div className="flex items-center justify-between pt-2">
                  <span className="text-xs text-muted-foreground">{item?.category}</span>
                  <button className="text-xs text-primary hover:text-primary/80 transition-smooth">
                    View Details
                  </button>
                </div>
              </div>
            </div>
          ))}
        </div>

        {filteredData?.length === 0 && (
          <div className="text-center py-12">
            <Icon name="Package" size={48} className="text-muted-foreground mx-auto mb-4" />
            <p className="text-muted-foreground">No inventory items match the selected filters.</p>
          </div>
        )}
      </div>
      {/* Legend */}
      <div className="p-6 border-t border-border bg-muted/30">
        <div className="flex items-center justify-between">
          <div className="flex items-center space-x-6">
            <span className="text-sm font-medium text-muted-foreground">Status Legend:</span>
            <div className="flex items-center space-x-4">
              <div className="flex items-center space-x-2">
                <div className="w-3 h-3 bg-success rounded-full" />
                <span className="text-sm text-muted-foreground">Good Stock</span>
              </div>
              <div className="flex items-center space-x-2">
                <div className="w-3 h-3 bg-warning rounded-full" />
                <span className="text-sm text-muted-foreground">Low Stock</span>
              </div>
              <div className="flex items-center space-x-2">
                <div className="w-3 h-3 bg-error rounded-full" />
                <span className="text-sm text-muted-foreground">Critical/Out of Stock</span>
              </div>
            </div>
          </div>
          <div className="text-sm text-muted-foreground">
            Showing {filteredData?.length} items • Updated 3 min ago
          </div>
        </div>
      </div>
    </div>
  );
};

export default InventoryHeatmap;