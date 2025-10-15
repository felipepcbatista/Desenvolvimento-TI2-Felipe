import React, { useState, useEffect } from 'react';
import { Helmet } from 'react-helmet';
import Header from '../../components/ui/Header';
import GlobalFilterBar from '../../components/ui/GlobalFilterBar';
import AlertNotificationCenter from '../../components/ui/AlertNotificationCenter';
import ExportControlPanel from '../../components/ui/ExportControlPanel';
import ActiveRentalsOverview from './components/ActiveRentalsOverview';
import RentalTimelineVisualization from './components/RentalTimelineVisualization';
import PriorityAlertsSidebar from './components/PriorityAlertsSidebar';
import EquipmentUtilizationHeatmap from './components/EquipmentUtilizationHeatmap';
import RentalHistoryTable from './components/RentalHistoryTable';
import GPSTrackingPanel from './components/GPSTrackingPanel';

const RentalOperationsDashboard = () => {
  const [filters, setFilters] = useState({
    dateRange: 'last-30-days',
    location: 'all-locations',
    customStartDate: '',
    customEndDate: '',
  });

  const [refreshInterval, setRefreshInterval] = useState(15000); // 15 seconds
  const [lastRefresh, setLastRefresh] = useState(new Date());

  useEffect(() => {
    const interval = setInterval(() => {
      setLastRefresh(new Date());
    }, refreshInterval);

    return () => clearInterval(interval);
  }, [refreshInterval]);

  const handleFiltersChange = (newFilters) => {
    setFilters(newFilters);
  };

  const handleExport = async (format) => {
    // Mock export functionality
    console.log(`Exporting rental operations data in ${format} format`);
    
    // Simulate export delay
    await new Promise(resolve => setTimeout(resolve, 2000));
    
    // In a real application, this would trigger the actual export
    const filename = `rental-operations-${new Date()?.toISOString()?.split('T')?.[0]}.${format}`;
    console.log(`Export completed: ${filename}`);
  };

  return (
    <>
      <Helmet>
        <title>Rental Operations Dashboard - FishPark Analytics</title>
        <meta name="description" content="Comprehensive equipment tracking and utilization analytics for fishing park rental operations with real-time monitoring and GPS tracking." />
      </Helmet>
      <div className="min-h-screen bg-background">
        <Header />
        
        <GlobalFilterBar 
          onFiltersChange={handleFiltersChange}
          className="bg-card"
        />

        <main className="pt-32 pb-8">
          <div className="px-8">
            {/* Page Header */}
            <div className="flex flex-col lg:flex-row lg:items-center lg:justify-between mb-8 space-y-4 lg:space-y-0">
              <div>
                <h1 className="text-3xl font-heading font-bold text-foreground">Rental Operations Dashboard</h1>
                <p className="text-muted-foreground mt-2">
                  Comprehensive equipment tracking and utilization analytics for operational excellence
                </p>
                <div className="flex items-center space-x-4 mt-2 text-sm text-muted-foreground">
                  <span>Last updated: {lastRefresh?.toLocaleTimeString()}</span>
                  <span className="flex items-center space-x-1">
                    <div className="w-2 h-2 bg-success rounded-full animate-pulse"></div>
                    <span>Live data</span>
                  </span>
                </div>
              </div>
              
              <div className="flex items-center space-x-4">
                <AlertNotificationCenter />
                <ExportControlPanel 
                  onExport={handleExport}
                  availableFormats={['pdf', 'excel', 'csv']}
                  title="Export Rental Data"
                />
              </div>
            </div>

            {/* Active Rentals Overview */}
            <ActiveRentalsOverview />

            {/* Main Content Grid */}
            <div className="grid grid-cols-1 xl:grid-cols-4 gap-8 mb-8">
              {/* Rental Timeline - 3 columns */}
              <div className="xl:col-span-3">
                <RentalTimelineVisualization />
              </div>
              
              {/* Priority Alerts Sidebar - 1 column */}
              <div className="xl:col-span-1 h-full">
                <PriorityAlertsSidebar />
              </div>
            </div>

            {/* Equipment Utilization Heatmap */}
            <EquipmentUtilizationHeatmap />

            {/* GPS Tracking Panel */}
            {/* <div className="mb-8">
              <GPSTrackingPanel />
            </div> */}

            {/* Rental History Table */}
            <RentalHistoryTable />
          </div>
        </main>
      </div>
    </>
  );
};

export default RentalOperationsDashboard;