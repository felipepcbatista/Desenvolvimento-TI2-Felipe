import React, { useState } from 'react';
import Icon from '../../../components/AppIcon';
import Button from '../../../components/ui/Button';

const ReorderSuggestions = () => {
  const [selectedItems, setSelectedItems] = useState([]);

  const reorderSuggestions = [
    {
      id: 1,
      product: "Premium Fishing Rods",
      currentStock: 3,
      suggestedQuantity: 25,
      unitCost: 45.99,
      supplier: "AquaGear Supplies",
      leadTime: "5-7 days",
      priority: "high",
      lastOrderDate: "2024-08-15",
      avgMonthlySales: 12,
      seasonalFactor: 1.2
    },
    {
      id: 2,
      product: "Tackle Box Sets",
      currentStock: 0,
      suggestedQuantity: 30,
      unitCost: 24.99,
      supplier: "FishMaster Co.",
      leadTime: "3-5 days",
      priority: "critical",
      lastOrderDate: "2024-08-20",
      avgMonthlySales: 18,
      seasonalFactor: 1.0
    },
    {
      id: 3,
      product: "Bait Containers",
      currentStock: 8,
      suggestedQuantity: 40,
      unitCost: 12.50,
      supplier: "Marine Supplies Inc.",
      leadTime: "2-3 days",
      priority: "medium",
      lastOrderDate: "2024-08-10",
      avgMonthlySales: 22,
      seasonalFactor: 0.9
    },
    {
      id: 4,
      product: "Fishing Nets",
      currentStock: 12,
      suggestedQuantity: 20,
      unitCost: 18.75,
      supplier: "NetCraft Ltd.",
      leadTime: "10-14 days",
      priority: "high",
      lastOrderDate: "2024-07-28",
      avgMonthlySales: 8,
      seasonalFactor: 1.1
    },
    {
      id: 5,
      product: "Coolers",
      currentStock: 6,
      suggestedQuantity: 15,
      unitCost: 89.99,
      supplier: "CoolTech Solutions",
      leadTime: "7-10 days",
      priority: "medium",
      lastOrderDate: "2024-08-05",
      avgMonthlySales: 6,
      seasonalFactor: 1.3
    }
  ];

  const supplierPerformance = [
    {
      id: 1,
      name: "AquaGear Supplies",
      rating: 4.8,
      onTimeDelivery: 95,
      qualityScore: 4.7,
      totalOrders: 24,
      avgLeadTime: "6 days"
    },
    {
      id: 2,
      name: "FishMaster Co.",
      rating: 4.6,
      onTimeDelivery: 92,
      qualityScore: 4.5,
      totalOrders: 18,
      avgLeadTime: "4 days"
    },
    {
      id: 3,
      name: "Marine Supplies Inc.",
      rating: 4.9,
      onTimeDelivery: 98,
      qualityScore: 4.8,
      totalOrders: 32,
      avgLeadTime: "3 days"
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

  const handleSelectItem = (itemId) => {
    setSelectedItems(prev => 
      prev?.includes(itemId) 
        ? prev?.filter(id => id !== itemId)
        : [...prev, itemId]
    );
  };

  const handleSelectAll = () => {
    if (selectedItems?.length === reorderSuggestions?.length) {
      setSelectedItems([]);
    } else {
      setSelectedItems(reorderSuggestions?.map(item => item?.id));
    }
  };

  const handleCreatePO = (items) => {
    const selectedSuggestions = reorderSuggestions?.filter(item => items?.includes(item?.id));
    console.log('Creating purchase order for:', selectedSuggestions);
  };

  const totalSelectedCost = reorderSuggestions?.filter(item => selectedItems?.includes(item?.id))?.reduce((sum, item) => sum + (item?.suggestedQuantity * item?.unitCost), 0);

  return (
    <div className="space-y-6">
      {/* Reorder Suggestions */}
      <div className="bg-card border border-border rounded-lg">
        <div className="p-6 border-b border-border">
          <div className="flex items-center justify-between mb-4">
            <h2 className="text-xl font-heading font-semibold text-foreground">
              Reorder Suggestions
            </h2>
            <div className="flex flex-col items-start space-y-2">
              <Button
                variant="outline"
                size="sm"
                onClick={handleSelectAll}
                iconName={selectedItems?.length === reorderSuggestions?.length ? 'CheckSquare' : 'Square'}
                iconPosition="left"
              >
                {selectedItems?.length === reorderSuggestions?.length ? 'Deselect All' : 'Select All'}
              </Button>
              <Button variant="outline" size="sm" iconName="RefreshCw" iconPosition="left">
                Refresh
              </Button>
            </div>
          </div>

          {selectedItems?.length > 0 && (
            <div className="flex flex-col items-start justify-between p-4 bg-primary/5 border border-primary/20 rounded-lg mb-4 space-y-3">
              <div className="flex flex-col space-y-1">
                <span className="text-sm font-medium text-foreground">
                  {selectedItems?.length} items selected
                </span>
                <span className="text-sm text-muted-foreground">
                  Total: ${totalSelectedCost?.toLocaleString('en-US', { minimumFractionDigits: 2 })}
                </span>
              </div>

              <Button
                variant="default"
                size="sm"
                onClick={() => handleCreatePO(selectedItems)}
                iconName="ShoppingCart"
                iconPosition="left"
              >
                Create Purchase Order
              </Button>
            </div>

          )}
        </div>

        <div className="max-h-96 overflow-y-auto">
          <div className="divide-y divide-border">
            {reorderSuggestions?.map((item) => (
              <div key={item?.id} className="p-4 hover:bg-muted/50 transition-smooth">
                <div className="flex items-start space-x-3">
                  <input
                    type="checkbox"
                    checked={selectedItems?.includes(item?.id)}
                    onChange={() => handleSelectItem(item?.id)}
                    className="mt-1 w-4 h-4 text-primary border-border rounded focus:ring-primary"
                  />
                  
                  <div className="flex-1 space-y-3">
                    <div className="flex items-center justify-between">
                      <div>
                        <h3 className="font-body font-medium text-foreground">{item?.product}</h3>
                        <p className="text-sm text-muted-foreground">Supplier: {item?.supplier}</p>
                      </div>
                      <span className={`inline-flex items-center px-2 py-1 rounded-full text-xs font-medium ${getPriorityColor(item?.priority)}`}>
                        {item?.priority?.toUpperCase()}
                      </span>
                    </div>

                    <div className="grid grid-cols-2 gap-4 text-sm">
                      <div>
                        <span className="text-muted-foreground">Current Stock:</span>
                        <span className="ml-2 font-medium text-foreground">{item?.currentStock}</span>
                      </div>
                      <div>
                        <span className="text-muted-foreground">Suggested Qty:</span>
                        <span className="ml-2 font-medium text-foreground">{item?.suggestedQuantity}</span>
                      </div>
                      <div>
                        <span className="text-muted-foreground">Unit Cost:</span>
                        <span className="ml-2 font-medium text-foreground">${item?.unitCost}</span>
                      </div>
                      <div>
                        <span className="text-muted-foreground">Lead Time:</span>
                        <span className="ml-2 font-medium text-foreground">{item?.leadTime}</span>
                      </div>
                    </div>

                    <div className="flex items-center justify-between pt-2">
                      <div className="text-sm text-muted-foreground">
                        Total Cost: <span className="font-medium text-foreground">
                          ${(item?.suggestedQuantity * item?.unitCost)?.toLocaleString('en-US', { minimumFractionDigits: 2 })}
                        </span>
                      </div>
                      <Button
                        variant="outline"
                        size="sm"
                        onClick={() => handleCreatePO([item?.id])}
                        iconName="ShoppingCart"
                        iconPosition="left"
                      >
                        Quick Order
                      </Button>
                    </div>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </div>
      </div>
      {/* Supplier Performance */}
      {/* <div className="bg-card border border-border rounded-lg">
        <div className="p-6 border-b border-border">
          <h2 className="text-xl font-heading font-semibold text-foreground">
            Supplier Performance
          </h2>
        </div>

        <div className="p-6 space-y-4">
          {supplierPerformance?.map((supplier) => (
            <div key={supplier?.id} className="flex items-center justify-between p-4 border border-border rounded-lg hover:bg-muted/50 transition-smooth">
              <div className="flex-1">
                <h3 className="font-body font-medium text-foreground mb-2">{supplier?.name}</h3>
                <div className="grid grid-cols-2 md:grid-cols-4 gap-4 text-sm">
                  <div>
                    <span className="text-muted-foreground">Rating:</span>
                    <div className="flex items-center space-x-1 mt-1">
                      <Icon name="Star" size={14} className="text-warning fill-current" />
                      <span className="font-medium text-foreground">{supplier?.rating}</span>
                    </div>
                  </div>
                  <div>
                    <span className="text-muted-foreground">On-Time:</span>
                    <p className="font-medium text-foreground">{supplier?.onTimeDelivery}%</p>
                  </div>
                  <div>
                    <span className="text-muted-foreground">Quality:</span>
                    <p className="font-medium text-foreground">{supplier?.qualityScore}/5</p>
                  </div>
                  <div>
                    <span className="text-muted-foreground">Avg Lead:</span>
                    <p className="font-medium text-foreground">{supplier?.avgLeadTime}</p>
                  </div>
                </div>
              </div>
              <Button variant="outline" size="sm" iconName="ExternalLink" iconPosition="left">
                View Details
              </Button>
            </div>
          ))}
        </div>
      </div> */}
    </div>
  );
};

export default ReorderSuggestions;