import React from "react";
import { BrowserRouter, Routes as RouterRoutes, Route } from "react-router-dom";
import ScrollToTop from "./components/ScrollToTop";
import ErrorBoundary from "./components/ErrorBoundary";
import NotFound from "./pages/Not\Found";
import InventoryManagementDashboard from './pages/inventory-management-dashboard';
import RentalOperationsDashboard from './pages/rental-operations-dashboard';
import ExecutiveOverviewDashboard from './pages/executive-overview-dashboard';
import SalesAnalyticsDashboard from './pages/sales-analytics-dashboard';
import EventsManagementDashboard from "./pages/events-management-dashboard";

const Routes = () => {
  return (
    <BrowserRouter>
      <ErrorBoundary>
      <ScrollToTop />
      <RouterRoutes>
        {/* Define your route here */}
        <Route path="/" element={<ExecutiveOverviewDashboard />} />
        <Route path="/inventory-management-dashboard" element={<InventoryManagementDashboard />} />
        <Route path="/rental-operations-dashboard" element={<RentalOperationsDashboard />} />
        <Route path="/executive-overview-dashboard" element={<ExecutiveOverviewDashboard />} />
        <Route path="/sales-analytics-dashboard" element={<SalesAnalyticsDashboard />} />
        <Route path="/events-management-dashboard" element={<EventsManagementDashboard />} />
        <Route path="*" element={<NotFound />} />
      </RouterRoutes>
      </ErrorBoundary>
    </BrowserRouter>
  );
};

export default Routes;
