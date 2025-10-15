import React, { useState, useEffect } from 'react';
import { Helmet } from 'react-helmet';
import Header from '../../components/ui/Header';
import GlobalFilterBar from '../../components/ui/GlobalFilterBar';
import AlertNotificationCenter from '../../components/ui/AlertNotificationCenter';
import ExportControlPanel from '../../components/ui/ExportControlPanel';
import InventoryKPICards from './components/InventoryKPICards';
import CriticalAlertsStrip from './components/CriticalAlertsStrip';
import InventoryHeatmap from './components/InventoryHeatmap';
import ReorderSuggestions from './components/ReorderSuggestions';
import InventoryDataTable from './components/InventoryDataTable';
import Icon from '../../components/AppIcon';

const InventoryManagementDashboard = () => {
  const [filters, setFilters] = useState({
    dateRange: 'last-30-days',
    location: 'all-locations',
    customStartDate: '',
    customEndDate: '',
  });
  const [autoRefresh, setAutoRefresh] = useState(true);
  const [refreshInterval, setRefreshInterval] = useState(15); // minutes
  const [lastUpdated, setLastUpdated] = useState(new Date());

  // Auto-refresh functionality
  useEffect(() => {
    if (!autoRefresh) return;

    const interval = setInterval(() => {
      setLastUpdated(new Date());
      console.log('Dashboard data refreshed');
    }, refreshInterval * 60 * 1000);

    return () => clearInterval(interval);
  }, [autoRefresh, refreshInterval]);

  const handleFiltersChange = (newFilters) => {
    setFilters(newFilters);
    console.log('Filters updated:', newFilters);
  };

  const handleExport = async (format) => {
    console.log(`Exporting inventory data in ${format} format`);
    // Simulate export delay
    await new Promise(resolve => setTimeout(resolve, 2000));
    console.log('Export completed');
  };

  const handleRefresh = () => {
    setLastUpdated(new Date());
    console.log('Manual refresh triggered');
  };

  const refreshIntervalOptions = [
    { value: 5, label: '5 minutes' },
    { value: 15, label: '15 minutes' },
    { value: 30, label: '30 minutes' },
    { value: 60, label: '1 hour' }
  ];

  return (
    <>
      <Helmet>
        <title>Inventory Management Dashboard - FishPark Analytics</title>
        <meta name="description" content="Real-time inventory monitoring and predictive analytics for fishing park operations. Track stock levels, manage reorders, and optimize inventory performance." />
      </Helmet>
      <div className="min-h-screen bg-background">
        <Header />
        
        {/* Global Filter Bar */}
        <GlobalFilterBar 
          onFiltersChange={handleFiltersChange}
          className="pt-6"
        />

        {/* Main Content */}
        <main className="px-8 py-20 space-y-8">
          {/* Dashboard Header */}
          <div className="flex flex-col lg:flex-row lg:items-center lg:justify-between space-y-4 lg:space-y-0">
            <div>
              <h1 className="text-3xl font-heading font-bold text-foreground">
                Inventory Management Dashboard
              </h1>
              <p className="text-muted-foreground mt-2">
                Real-time stock monitoring and predictive analytics for operational efficiency
              </p>
            </div>

            <div className="flex items-center space-x-4">

              {/* Manual Refresh */}
              <button
                onClick={handleRefresh}
                className="flex items-center space-x-2 px-3 py-2 bg-card border border-border rounded-lg hover:bg-muted transition-smooth"
              >
                <Icon name="RefreshCw" size={16} className="text-muted-foreground" />
                <span className="text-sm text-muted-foreground">Refresh</span>
              </button>

              {/* Notifications */}
              <AlertNotificationCenter />

              {/* Export Controls */}
              <ExportControlPanel
                onExport={handleExport}
                availableFormats={['pdf', 'excel', 'csv']}
                title="Export Inventory Report"
              />
            </div>
          </div>

          {/* Last Updated Indicator */}
          <div className="flex items-center justify-between p-4 bg-card border border-border rounded-lg">
            <div className="flex items-center space-x-2">
              <div className="w-2 h-2 bg-success rounded-full animate-pulse" />
              <span className="text-sm text-muted-foreground">
                Last updated: {lastUpdated?.toLocaleTimeString()}
              </span>
            </div>
            <div className="flex items-center space-x-4 text-sm text-muted-foreground">
              <span>Real-time data sync active</span>
              <span>•</span>
              <span>Next refresh: {refreshInterval} min</span>
            </div>
          </div>

          {/* KPI Cards */}
          <InventoryKPICards />

          {/* Main Content Grid */}
          <div className="grid grid-cols-1 xl:grid-cols-4 gap-8">
            {/* Inventory Heatmap - 3 columns */}
            <div className="xl:col-span-3">
              <InventoryHeatmap />
            </div>

            {/* Reorder Suggestions - 1 column */}
            <div className="xl:col-span-1">
              <ReorderSuggestions />
            </div>
          </div>

          {/* Inventory Data Table */}
          <InventoryDataTable />

          {/* Dashboard Footer */}
          <div className="flex items-center justify-between p-6 bg-card border border-border rounded-lg">
            <div className="flex items-center space-x-4 text-sm text-muted-foreground">
              <span>Dashboard Version 2.1.0</span>
              <span>•</span>
              <span>Data Source: Live Inventory System</span>
              <span>•</span>
              <span>Uptime: 99.9%</span>
            </div>
            <div className="flex items-center space-x-2">
              <Icon name="Shield" size={16} className="text-success" />
              <span className="text-sm text-success">Secure Connection</span>
            </div>
          </div>
        </main>
      </div>
    </>
  );
};

export default InventoryManagementDashboard;