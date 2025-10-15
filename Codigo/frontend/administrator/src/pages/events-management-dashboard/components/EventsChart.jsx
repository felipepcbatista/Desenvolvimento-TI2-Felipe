import React, { useState } from 'react';
import {
  ComposedChart,
  Bar,
  Line,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  Legend,
  ResponsiveContainer,
} from 'recharts';
import Button from '../../../components/ui/Button';

const EventsChart = ({ chartData, className = '' }) => {
  const [chartType, setChartType] = useState('combined');

  const formatCurrency = (value) =>
    new Intl.NumberFormat('pt-BR', {
      style: 'currency',
      currency: 'BRL',
  }).format(value ?? 0);

  const formatCurrencyK = (value) => {
      if (value >= 1000) {
        return `${(value / 1000).toFixed(0)}K`;
      }
      return value;
  };
  const formatNumber = (value) => value?.toLocaleString('pt-BR') ?? '0';

  const CustomTooltip = ({ active, payload, label }) => {
    if (active && payload?.length) {
      return (
        <div className="bg-card border border-border rounded-lg p-3 shadow-soft-lg">
          <p className="font-medium mb-2">{label}</p>
          {payload.map((entry, index) => (
            <div key={index} className="flex justify-between text-sm">
              <span>{entry.name}</span>
              <span>
                {entry.dataKey === 'revenue'
                  ? formatCurrency(entry.value)
                  : formatNumber(entry.value)}
              </span>
            </div>
          ))}
        </div>
      );
    }
    return null;
  };

  const totalRevenue = chartData.reduce((sum, e) => sum + (e.revenue ?? 0), 0);
  const totalParticipants = chartData.reduce((sum, e) => sum + (e.participants ?? 0), 0);
  const totalProfit = chartData.reduce(
    (sum, e) => sum + ((e.revenue ?? 0) - (e.expenses ?? 0)),
    0
  );

  return (
    <div className={`bg-card border border-border rounded-lg p-6 ${className}`}>
      <div className="flex flex-col lg:flex-row lg:items-center lg:justify-between mb-6">
        <div>
          <h3 className="text-lg font-semibold">Event Statistics</h3>
          <p className="text-sm text-muted-foreground">
            Participantes, receitas e lucros por evento
          </p>
        </div>

        <div className="flex space-x-2 mt-4 lg:mt-0">
          <Button
            variant={chartType === 'combined' ? 'default' : 'outline'}
            size="sm"
            onClick={() => setChartType('combined')}
            iconName="BarChart3"
          >
            Combinado
          </Button>
          <Button
            variant={chartType === 'revenue' ? 'default' : 'outline'}
            size="sm"
            onClick={() => setChartType('revenue')}
            iconName="TrendingUp"
          >
            Receita
          </Button>
        </div>
      </div>

      <div className="h-80">
        <ResponsiveContainer width="100%" height="100%">
          <ComposedChart data={chartData} margin={{ top: 20, right: 30, left: 10, bottom: 5 }}>
            <CartesianGrid strokeDasharray="3 3" stroke="var(--color-border)" />
            <XAxis dataKey="title" stroke="var(--color-muted-foreground)" />
            <YAxis
              yAxisId="left"
              tickFormatter={formatCurrencyK}
              stroke="var(--color-muted-foreground)"
            />
            <YAxis
              yAxisId="right"
              orientation="right"
              tickFormatter={formatNumber}
              stroke="var(--color-muted-foreground)"
            />
            <Tooltip content={<CustomTooltip />} />
            <Legend />

            {(chartType === 'combined' || chartType === 'revenue') && (
              <Bar
                yAxisId="left"
                dataKey="revenue"
                fill="var(--color-primary)"
                name="Receita"
                radius={[4, 4, 0, 0]}
              />
            )}

            {chartType === 'combined' && (
              <Line
                yAxisId="right"
                type="monotone"
                dataKey="participants"
                stroke="var(--color-accent)"
                strokeWidth={3}
                dot={{ fill: 'var(--color-accent)', r: 4 }}
                name="Participantes"
              />
            )}
          </ComposedChart>
        </ResponsiveContainer>
      </div>

      <div className="mt-6 grid grid-cols-1 md:grid-cols-3 gap-4 pt-4 border-t border-border">
        <div className="text-center">
          <div className="text-2xl font-bold">{formatCurrency(totalRevenue)}</div>
          <div className="text-sm text-muted-foreground">Receita Total</div>
        </div>
        <div className="text-center">
          <div className="text-2xl font-bold">{formatNumber(totalParticipants)}</div>
          <div className="text-sm text-muted-foreground">Participantes Totais</div>
        </div>
        <div className="text-center">
          <div className="text-2xl font-bold text-success">{formatCurrency(totalProfit)}</div>
          <div className="text-sm text-muted-foreground">Lucro Total</div>
        </div>
      </div>
    </div>
  );
};

export default EventsChart;
