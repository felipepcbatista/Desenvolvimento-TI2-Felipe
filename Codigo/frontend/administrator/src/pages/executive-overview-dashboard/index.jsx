import React, { useState, useEffect } from 'react';
import Header from '../../components/ui/Header';
import GlobalFilterBar from '../../components/ui/GlobalFilterBar';
import AlertNotificationCenter from '../../components/ui/AlertNotificationCenter';
import ExportControlPanel from '../../components/ui/ExportControlPanel';
import KPICard from './components/KPICard';
import RevenueChart from './components/RevenueChart';
import TopProductsList from './components/TopProductsList';
import AlertsPanel from './components/AlertsPanel';
import CategoryPerformance from './components/CategoryPerformance';
import Icon from '../../components/AppIcon';

const ExecutiveOverviewDashboard = () => {
  const [filters, setFilters] = useState({});
  const [isLoading, setIsLoading] = useState(true);
  const [lastUpdated, setLastUpdated] = useState(new Date());

  // Mock KPI data
  const kpiData = [
    {
      title: "Total Revenue",
      value: "$847,230",
      change: "+12.5%",
      changeType: "positive",
      icon: "DollarSign",
      color: "success",
      trend: [45, 52, 48, 61, 58, 67, 73]
    },
    {
      title: "Inventory Value",
      value: "$234,890",
      change: "-3.2%",
      changeType: "negative",
      icon: "Package",
      color: "warning",
      trend: [67, 58, 62, 55, 48, 52, 45]
    },
    {
      title: "Active Rentals",
      value: "127",
      change: "+8.7%",
      changeType: "positive",
      icon: "Calendar",
      color: "primary",
      trend: [32, 38, 45, 42, 48, 55, 61]
    },
    {
      title: "Profit Margin",
      value: "34.2%",
      change: "+2.1%",
      changeType: "positive",
      icon: "TrendingUp",
      color: "success",
      trend: [28, 32, 35, 31, 34, 37, 42]
    }
  ];

  // Mock revenue chart data
  const revenueData = [
    { month: 'Jan', revenue: 65, turnoverRate: 78 },
    { month: 'Feb', revenue: 72, turnoverRate: 82 },
    { month: 'Mar', revenue: 68, turnoverRate: 75 },
    { month: 'Apr', revenue: 85, turnoverRate: 88 },
    { month: 'May', revenue: 92, turnoverRate: 91 },
    { month: 'Jun', revenue: 88, turnoverRate: 85 },
    { month: 'Jul', revenue: 95, turnoverRate: 94 },
    { month: 'Aug', revenue: 102, turnoverRate: 89 },
    { month: 'Sep', revenue: 98, turnoverRate: 92 },
    { month: 'Oct', revenue: 110, turnoverRate: 95 },
    { month: 'Nov', revenue: 105, turnoverRate: 90 },
    { month: 'Dec', revenue: 115, turnoverRate: 97 }
  ];

  // Mock top products data
  const topProducts = [
    {
      id: 1,
      name: "Premium Fishing Rod Set",
      category: "Fishing Equipment",
      revenue: 45230,
      change: 15.3,
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400"
    },
    {
      id: 2,
      name: "Pontoon Boat Rental",
      category: "Boat Rentals",
      revenue: 38750,
      change: 8.7,
      image: "https://images.pexels.com/photos/1001682/pexels-photo-1001682.jpeg?auto=compress&cs=tinysrgb&w=400"
    },
    {
      id: 3,
      name: "Live Bait Package",
      category: "Bait & Tackle",
      revenue: 28940,
      change: -2.1,
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400"
    },
    {
      id: 4,
      name: "Annual Fishing License",
      category: "Licenses & Permits",
      revenue: 22180,
      change: 12.8,
      image: "https://images.pexels.com/photos/1001682/pexels-photo-1001682.jpeg?auto=compress&cs=tinysrgb&w=400"
    },
    {
      id: 5,
      name: "Tackle Box Deluxe",
      category: "Accessories",
      revenue: 18650,
      change: 5.4,
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400"
    },
    {
      id: 6,
      name: "Snack & Beverage Combo",
      category: "Food & Beverages",
      revenue: 14320,
      change: 3.2,
      image: "https://images.pexels.com/photos/1001682/pexels-photo-1001682.jpeg?auto=compress&cs=tinysrgb&w=400"
    },
    {
      id: 7,
      name: "Kayak Rental",
      category: "Boat Rentals",
      revenue: 13250,
      change: 7.1,
      image: "https://images.pexels.com/photos/1001682/pexels-photo-1001682.jpeg?auto=compress&cs=tinysrgb&w=400"
    },
    {
      id: 8,
      name: "Fishing Hat & Sunglasses Set",
      category: "Accessories",
      revenue: 9800,
      change: -1.5,
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&cs=tinysrgb&w=400"
    }
  ];

  // Mock alerts data
  const alertsData = [
    {
      id: 1,
      type: "critical",
      priority: "high",
      title: "Critical Stock Alert",
      message: "Premium fishing rods inventory critically low - only 3 units remaining",
      details: "Current stock level has fallen below the critical threshold of 5 units. This is our best-selling item with high demand expected this weekend.",
      recommendations: [
        "Contact supplier immediately for emergency restock",
        "Consider temporary price increase to manage demand",
        "Review reorder point settings for this product"
      ],
      timestamp: new Date(Date.now() - 15 * 60 * 1000)
    },
    {
      id: 2,
      type: "warning",
      priority: "medium",
      title: "Equipment Maintenance Due",
      message: "Boat #7 requires scheduled maintenance within 3 days",
      details: "Pontoon boat #7 has reached its maintenance interval of 200 operating hours. Continued use without maintenance may result in equipment failure.",
      recommendations: [
        "Schedule maintenance appointment immediately",
        "Remove boat from rental availability",
        "Notify customers with existing reservations"
      ],
      timestamp: new Date(Date.now() - 2 * 60 * 60 * 1000)
    },
    {
      id: 3,
      type: "warning",
      priority: "medium",
      title: "Weather Advisory Impact",
      message: "Strong winds forecasted - consider rental restrictions for tomorrow",
      details: "Weather service predicts winds of 25-30 mph tomorrow afternoon, which exceeds safe operating conditions for small watercraft.",
      recommendations: [
        "Implement weather-based rental restrictions",
        "Contact customers with afternoon reservations",
        "Prepare alternative indoor activities"
      ],
      timestamp: new Date(Date.now() - 6 * 60 * 60 * 1000)
    }
  ];

  // Mock category performance data
  const categoryData = [
    { name: 'Fishing Equipment', value: 285400, percentage: 33.7, change: 12.5 },
    { name: 'Boat Rentals', value: 234800, percentage: 27.7, change: 8.3 },
    { name: 'Bait & Tackle', value: 156200, percentage: 18.4, change: -2.1 },
    { name: 'Licenses & Permits', value: 89600, percentage: 10.6, change: 15.7 },
    { name: 'Food & Beverages', value: 52300, percentage: 6.2, change: 5.4 },
    { name: 'Accessories', value: 28900, percentage: 3.4, change: -1.8 }
  ];

  useEffect(() => {
    // Simulate data loading
    const timer = setTimeout(() => {
      setIsLoading(false);
    }, 1000);

    // Auto-refresh data every 30 minutes
    const refreshInterval = setInterval(() => {
      setLastUpdated(new Date());
    }, 30 * 60 * 1000);

    return () => {
      clearTimeout(timer);
      clearInterval(refreshInterval);
    };
  }, []);

  const handleFiltersChange = (newFilters) => {
    setFilters(newFilters);
  };

  const handleExport = async (format) => {
    // Simulate export process
    await new Promise(resolve => setTimeout(resolve, 2000));
    console.log(`Exporting dashboard data in ${format} format`);
  };

  if (isLoading) {
    return (
      <div className="min-h-screen bg-background">
        <Header />
        <div className="pt-16">
          <div className="flex items-center justify-center h-96">
            <div className="text-center">
              <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary mx-auto mb-4"></div>
              <p className="text-muted-foreground">Loading dashboard data...</p>
            </div>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-background">
      <Header />
      <div className="pt-16">
        <GlobalFilterBar onFiltersChange={handleFiltersChange} />
        
        <main className="px-8 py-6 space-y-6">
          {/* Dashboard Header */}
          <div className="flex flex-col lg:flex-row lg:items-center lg:justify-between gap-4">
            <div>
              <h1 className="text-3xl font-heading font-bold text-foreground">Executive Overview</h1>
              <p className="text-muted-foreground mt-1">
                Comprehensive business intelligence and key performance indicators
              </p>
            </div>
            
            <div className="flex items-center space-x-4">
              <div className="flex items-center space-x-2 text-sm text-muted-foreground">
                <Icon name="Clock" size={16} />
                <span>Last updated: {lastUpdated?.toLocaleTimeString()}</span>
              </div>
              <AlertNotificationCenter />
              <ExportControlPanel 
                onExport={handleExport}
                title="Export Dashboard"
                availableFormats={['pdf', 'excel', 'png']}
              />
            </div>
          </div>

          {/* KPI Cards */}
          <div className="grid grid-cols-1 md:grid-cols-2 xl:grid-cols-4 gap-6">
            {kpiData?.map((kpi, index) => (
              <KPICard
                key={index}
                title={kpi?.title}
                value={kpi?.value}
                change={kpi?.change}
                changeType={kpi?.changeType}
                icon={kpi?.icon}
                color={kpi?.color}
                trend={kpi?.trend}
              />
            ))}
          </div>

          {/* Main Content Grid */}
          <div className="grid grid-cols-1 xl:grid-cols-3 gap-6">
            {/* RevenueChart*/}
            <div className="xl:col-span-2 flex flex-col gap-6">
              <div>
                <RevenueChart data={revenueData} />
              </div>

              <div>
                {/* CategoryPerformance */}
                <CategoryPerformance categories={categoryData} />
              </div>
            </div>

            {/*Top Products List*/}
            <div className="xl:col-span-1 h-full">
              <TopProductsList products={topProducts} className="h-full" />
            </div>
          </div>


          {/* Quick Actions */}
          <div className="bg-card border border-border rounded-lg p-6">
            <h3 className="text-lg font-heading font-semibold text-foreground mb-4">Quick Actions</h3>
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
              <button className="flex items-center space-x-3 p-4 rounded-lg border border-border hover:bg-muted transition-smooth">
                <Icon name="Package" size={20} className="text-primary" />
                <div className="text-left">
                  <div className="font-medium text-foreground">Inventory Check</div>
                  <div className="text-sm text-muted-foreground">Review stock levels</div>
                </div>
              </button>
              
              <button className="flex items-center space-x-3 p-4 rounded-lg border border-border hover:bg-muted transition-smooth">
                <Icon name="TrendingUp" size={20} className="text-success" />
                <div className="text-left">
                  <div className="font-medium text-foreground">Sales Report</div>
                  <div className="text-sm text-muted-foreground">Generate detailed report</div>
                </div>
              </button>
              
              <button className="flex items-center space-x-3 p-4 rounded-lg border border-border hover:bg-muted transition-smooth">
                <Icon name="Calendar" size={20} className="text-warning" />
                <div className="text-left">
                  <div className="font-medium text-foreground">Rental Schedule</div>
                  <div className="text-sm text-muted-foreground">View bookings</div>
                </div>
              </button>
              
              <button className="flex items-center space-x-3 p-4 rounded-lg border border-border hover:bg-muted transition-smooth">
                <Icon name="Settings" size={20} className="text-muted-foreground" />
                <div className="text-left">
                  <div className="font-medium text-foreground">Settings</div>
                  <div className="text-sm text-muted-foreground">Configure dashboard</div>
                </div>
              </button>
            </div>
          </div>
        </main>
      </div>
    </div>
  );
};

export default ExecutiveOverviewDashboard;