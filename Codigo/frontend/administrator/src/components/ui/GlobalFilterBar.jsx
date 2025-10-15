import React, { useState, useEffect } from 'react';
import Select from './Select';
import Input from './Input';
import Button from './Button';
import Icon from '../AppIcon';

const GlobalFilterBar = ({ onFiltersChange, className = '' }) => {
  const [isExpanded, setIsExpanded] = useState(false);
  const [filters, setFilters] = useState({
    dateRange: 'last-30-days',
    location: 'all-locations',
    customStartDate: '',
    customEndDate: '',
  });

  const dateRangeOptions = [
    { value: 'today', label: 'Today' },
    { value: 'yesterday', label: 'Yesterday' },
    { value: 'last-7-days', label: 'Last 7 Days' },
    { value: 'last-30-days', label: 'Last 30 Days' },
    { value: 'last-90-days', label: 'Last 90 Days' },
    { value: 'this-month', label: 'This Month' },
    { value: 'last-month', label: 'Last Month' },
    { value: 'this-year', label: 'This Year' },
    { value: 'custom', label: 'Custom Range' },
  ];

  const locationOptions = [
    { value: 'all-locations', label: 'All Locations' },
    { value: 'north-pond', label: 'North Pond' },
    { value: 'south-lake', label: 'South Lake' },
    { value: 'east-creek', label: 'East Creek' },
    { value: 'west-reservoir', label: 'West Reservoir' },
    { value: 'main-facility', label: 'Main Facility' },
  ];

  useEffect(() => {
    if (onFiltersChange) {
      onFiltersChange(filters);
    }
  }, [filters, onFiltersChange]);

  const handleFilterChange = (key, value) => {
    setFilters(prev => ({
      ...prev,
      [key]: value,
    }));
  };

  const resetFilters = () => {
    setFilters({
      dateRange: 'last-30-days',
      location: 'all-locations',
      customStartDate: '',
      customEndDate: '',
    });
  };

  const toggleExpanded = () => {
    setIsExpanded(!isExpanded);
  };

  return (
    <div className={`sticky top-16 z-[999] bg-card border-b border-border ${className}`}>
      <div className="px-8 py-4">
        {/* Mobile Filter Toggle */}
        <div className="md:hidden mb-4">
          <Button
            variant="outline"
            onClick={toggleExpanded}
            className="w-full justify-between"
            iconName={isExpanded ? 'ChevronUp' : 'ChevronDown'}
            iconPosition="right"
          >
            Filters
          </Button>
        </div>

        {/* Filter Controls */}
        <div className={`space-y-4 md:space-y-0 md:flex md:items-center md:space-x-6 ${
          isExpanded ? 'block' : 'hidden md:flex'
        }`}>
          {/* Date Range Filter */}
          <div className="flex-1 min-w-0">
            <Select
              label="Date Range"
              options={dateRangeOptions}
              value={filters?.dateRange}
              onChange={(value) => handleFilterChange('dateRange', value)}
              className="w-full"
            />
          </div>

          {/* Custom Date Range */}
          {filters?.dateRange === 'custom' && (
            <>
              <div className="flex-1 min-w-0">
                <Input
                  label="Start Date"
                  type="date"
                  value={filters?.customStartDate}
                  onChange={(e) => handleFilterChange('customStartDate', e?.target?.value)}
                />
              </div>
              <div className="flex-1 min-w-0">
                <Input
                  label="End Date"
                  type="date"
                  value={filters?.customEndDate}
                  onChange={(e) => handleFilterChange('customEndDate', e?.target?.value)}
                />
              </div>
            </>
          )}

          {/* Location Filter */}
          {/* <div className="flex-1 min-w-0">
            <Select
              label="Location"
              options={locationOptions}
              value={filters?.location}
              onChange={(value) => handleFilterChange('location', value)}
              className="w-full"
            />
          </div> */}

          {/* Reset Button */}
          <div className="flex-shrink-0 pt-8 md:pt-0">
            <Button
              variant="outline"
              onClick={resetFilters}
              iconName="RotateCcw"
              iconPosition="left"
              className="w-full md:w-auto"
            >
              Reset
            </Button>
          </div>
        </div>

        {/* Active Filters Summary */}
        <div className="mt-4 flex flex-wrap gap-2">
          {filters?.dateRange !== 'last-30-days' && (
            <div className="inline-flex items-center px-3 py-1 rounded-full bg-muted text-muted-foreground text-sm">
              <Icon name="Calendar" size={14} className="mr-1" />
              {dateRangeOptions?.find(opt => opt?.value === filters?.dateRange)?.label}
              <button
                onClick={() => handleFilterChange('dateRange', 'last-30-days')}
                className="ml-2 hover:text-foreground transition-smooth"
              >
                <Icon name="X" size={12} />
              </button>
            </div>
          )}
          {filters?.location !== 'all-locations' && (
            <div className="inline-flex items-center px-3 py-1 rounded-full bg-muted text-muted-foreground text-sm">
              <Icon name="MapPin" size={14} className="mr-1" />
              {locationOptions?.find(opt => opt?.value === filters?.location)?.label}
              <button
                onClick={() => handleFilterChange('location', 'all-locations')}
                className="ml-2 hover:text-foreground transition-smooth"
              >
                <Icon name="X" size={12} />
              </button>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default GlobalFilterBar;