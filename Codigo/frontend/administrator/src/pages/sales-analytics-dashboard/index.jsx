import React, { useState, useEffect, useCallback } from 'react';
import Header from '../../components/ui/Header';
import GlobalFilterBar from '../../components/ui/GlobalFilterBar';
import AlertNotificationCenter from '../../components/ui/AlertNotificationCenter';
import ExportControlPanel from '../../components/ui/ExportControlPanel';
import SalesKPICards from './components/SalesKPICards';
import SalesChart from './components/SalesChart';
import TopProductsPanel from './components/TopProductsPanel';
import CustomerAnalytics from './components/CustomerAnalytics';
import SalesFilters from './components/SalesFilters';

import Button from '../../components/ui/Button';

const SalesAnalyticsDashboard = () => {
  const [globalFilters, setGlobalFilters] = useState({});
  const [salesFilters, setSalesFilters] = useState({});
  const [isLoading, setIsLoading] = useState(true);

  // Mock KPI data
  const kpiData = [
    {
      id: 1,
      label: "Total Revenue",
      value: 125680,
      type: "currency",
      change: 12.5,
      period: "last month",
      target: "Goal: $130K",
      progress: 96.7,
      icon: "DollarSign",
      iconBg: "bg-primary/10",
      iconColor: "text-primary"
    },
    {
      id: 2,
      label: "Conversion Rate",
      value: 24.8,
      type: "percentage",
      change: 3.2,
      period: "last month",
      target: "Goal: 25%",
      progress: 99.2,
      icon: "TrendingUp",
      iconBg: "bg-success/10",
      iconColor: "text-success"
    },
    {
      id: 3,
      label: "Avg Transaction",
      value: 45.60,
      type: "currency",
      change: -2.1,
      period: "last month",
      target: "Goal: $50",
      progress: 91.2,
      icon: "ShoppingCart",
      iconBg: "bg-secondary/10",
      iconColor: "text-secondary"
    },
    {
      id: 4,
      label: "Customer Retention",
      value: 68.5,
      type: "percentage",
      change: 5.8,
      period: "last month",
      target: "Goal: 70%",
      progress: 97.9,
      icon: "Users",
      iconBg: "bg-accent/10",
      iconColor: "text-accent"
    }
  ];

  // Mock sales chart data
  const salesChartData = [
    { period: "Jan", revenue: 18500, profitMargin: 22.5 },
    { period: "Feb", revenue: 22300, profitMargin: 24.1 },
    { period: "Mar", revenue: 19800, profitMargin: 21.8 },
    { period: "Apr", revenue: 25600, profitMargin: 26.3 },
    { period: "May", revenue: 28900, profitMargin: 28.7 },
    { period: "Jun", revenue: 31200, profitMargin: 29.2 },
    { period: "Jul", revenue: 29800, profitMargin: 27.9 },
    { period: "Aug", revenue: 33500, profitMargin: 31.4 },
    { period: "Sep", revenue: 35200, profitMargin: 32.1 },
    { period: "Oct", revenue: 38900, profitMargin: 33.8 },
    { period: "Nov", revenue: 42100, profitMargin: 35.2 },
    { period: "Dec", revenue: 45300, profitMargin: 36.7 }
  ];

  // Mock top products data
  const topProductsData = [
    {
      id: 1,
      name: "Professional Fishing Rod Set",
      category: "Fishing Rods",
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400",
      revenue: 15680,
      quantity: 156,
      profitMargin: 35.2,
      change: 12.5
    },
    {
      id: 2,
      name: "Spinning Reel Combo",
      category: "Reels",
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400",
      revenue: 12450,
      quantity: 89,
      profitMargin: 28.7,
      change: 8.3
    },
    {
      id: 3,
      name: "Tackle Box Deluxe",
      category: "Tackle Boxes",
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400",
      revenue: 9870,
      quantity: 234,
      profitMargin: 42.1,
      change: -3.2
    },
    {
      id: 4,
      name: "Artificial Lure Set",
      category: "Bait & Lures",
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400",
      revenue: 8650,
      quantity: 445,
      profitMargin: 55.8,
      change: 15.7
    },
    {
      id: 5,
      name: "Braided Fishing Line",
      category: "Fishing Line",
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400",
      revenue: 7890,
      quantity: 678,
      profitMargin: 38.9,
      change: 6.4
    },
    {
      id: 6,
      name: "Fishing Vest Pro",
      category: "Apparel",
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400",
      revenue: 6540,
      quantity: 123,
      profitMargin: 45.3,
      change: 9.8
    },
    {
      id: 7,
      name: "Digital Fish Scale",
      category: "Accessories",
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400",
      revenue: 5430,
      quantity: 267,
      profitMargin: 52.1,
      change: 4.2
    },
    {
      id: 8,
      name: "Annual Fishing License",
      category: "Licenses",
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400",
      revenue: 4320,
      quantity: 892,
      profitMargin: 85.7,
      change: 2.1
    }
  ];

  // Mock customer behavior data
  const customerBehaviorData = [
    { timeSlot: "6-8 AM", purchases: 45 },
    { timeSlot: "8-10 AM", purchases: 125 },
    { timeSlot: "10-12 PM", purchases: 280 },
    { timeSlot: "12-2 PM", purchases: 320 },
    { timeSlot: "2-4 PM", purchases: 195 },
    { timeSlot: "4-6 PM", purchases: 165 },
    { timeSlot: "6-8 PM", purchases: 85 },
    { timeSlot: "8-10 PM", purchases: 35 }
  ];

  // Mock customer segment data
  const customerSegmentData = [
    { name: "Regular Customers", value: 342, description: "Frequent visitors", revenue: "$45,680" },
    { name: "New Customers", value: 156, description: "First-time buyers", revenue: "$18,920" },
    { name: "VIP Customers", value: 89, description: "High-value customers", revenue: "$32,450" },
    { name: "Seasonal Customers", value: 123, description: "Seasonal visitors", revenue: "$12,340" }
  ];

  const handleGlobalFiltersChange = useCallback((filters) => {
    setGlobalFilters(filters);
    // Simulate data refresh
    setIsLoading(false);
    setTimeout(() => setIsLoading(false), 500);
  }, []);

  const handleSalesFiltersChange = useCallback((filters) => {
    setSalesFilters(filters);
  }, []);

  const handleExport = useCallback(async (format) => {
    // Simulate export process
    await new Promise(resolve => setTimeout(resolve, 2000));
    console.log(`Exporting sales analytics in ${format} format`);
  }, []);

  useEffect(() => {
    // Simulate initial data loading
    const timer = setTimeout(() => {
      setIsLoading(false);
    }, 1000);

    return () => clearTimeout(timer);
  }, []);

  if (isLoading) {
    return (
      <div className="min-h-screen bg-background">
        <Header />
        <div className="pt-16">
          <div className="flex items-center justify-center h-96">
            <div className="flex flex-col items-center space-y-4">
              <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary"></div>
              <p className="text-muted-foreground">Loading sales analytics...</p>
            </div>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-background">
      <Header />
      {/* Global Filter Bar */}
      <GlobalFilterBar onFiltersChange={handleGlobalFiltersChange} />
      <div className="pt-32 pb-8">
        <div className="max-w mx-auto px-8">
          {/* Page Header */}
          <div className="flex flex-col lg:flex-row lg:items-center lg:justify-between mb-8 space-y-4 lg:space-y-0">
            <div>
              <h1 className="text-3xl font-bold text-foreground mb-2">Sales Analytics Dashboard</h1>
              <p className="text-muted-foreground">
                Comprehensive performance tracking and customer behavior insights
              </p>
            </div>
            
            <div className="flex items-center space-x-4">
              <AlertNotificationCenter />
              <ExportControlPanel 
                onExport={handleExport}
                availableFormats={['pdf', 'excel', 'csv', 'png']}
                title="Export Sales Report"
              />
              <Button
                variant="default"
                iconName="RefreshCw"
                iconPosition="left"
                onClick={() => window.location?.reload()}
              >
                Refresh Data
              </Button>
            </div>
          </div>

          {/* KPI Cards */}
          <SalesKPICards kpiData={kpiData} className="mb-8" />

          {/* Main Content Grid */}
          <div className="grid grid-cols-1 xl:grid-cols-12 gap-8 mb-8">
            {/* Sales Perfomance */}
            <div className="xl:col-span-9 flex flex-col gap-8">
              <div>
                <SalesChart chartData={salesChartData} />
              </div>

              <div>
                {/* Customer Analytics */}
                <CustomerAnalytics 
                  customerData={customerBehaviorData}
                  segmentData={customerSegmentData}
                />
              </div>
            </div>

            {/*Top Products*/}
            <aside className="xl:col-span-3 h-full">
              <TopProductsPanel productsData={topProductsData} className="h-full" />
            </aside>
          </div>


          {/* Quick Actions */}
          <div className="bg-card border border-border rounded-lg p-6">
            <h3 className="text-lg font-semibold text-foreground mb-4">Quick Actions</h3>
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
              <Button
                variant="outline"
                className="h-16 flex-col space-y-2"
                iconName="FileText"
              >
                <span>Generate Report</span>
                <span className="text-xs text-muted-foreground">Create detailed sales report</span>
              </Button>
              
              <Button
                variant="outline"
                className="h-16 flex-col space-y-2"
                iconName="Target"
              >
                <span>Set Goals</span>
                <span className="text-xs text-muted-foreground">Configure sales targets</span>
              </Button>
              
              <Button
                variant="outline"
                className="h-16 flex-col space-y-2"
                iconName="Users"
              >
                <span>Customer Insights</span>
                <span className="text-xs text-muted-foreground">Analyze customer behavior</span>
              </Button>
              
              <Button
                variant="outline"
                className="h-16 flex-col space-y-2"
                iconName="TrendingUp"
              >
                <span>Forecast</span>
                <span className="text-xs text-muted-foreground">View sales predictions</span>
              </Button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default SalesAnalyticsDashboard;