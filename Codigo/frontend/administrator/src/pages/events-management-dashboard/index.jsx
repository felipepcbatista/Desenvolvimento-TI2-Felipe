import React, { useState, useEffect, useCallback } from 'react';
import Header from '../../components/ui/Header';
import GlobalFilterBar from '../../components/ui/GlobalFilterBar';
import AlertNotificationCenter from '../../components/ui/AlertNotificationCenter';
import ExportControlPanel from '../../components/ui/ExportControlPanel';
import EventsKPICards from './components/EventsKPICards';
import EventsChart from './components/EventsChart';
import Button from '../../components/ui/Button';
import EventsDataTable from './components/EventsDataTable';

const EventsManagementDashboard = () => {
  const [globalFilters, setGlobalFilters] = useState({});
  const [isLoading, setIsLoading] = useState(true);

  // 📈 KPI — métricas principais
  const kpiData = [
    {
      id: 1,
      label: "Eventos Ativos",
      value: 12,
      type: "number",
      change: 8.3,
      period: "último mês",
      target: "Meta: 15",
      progress: 80,
      icon: "CalendarDays",
      iconBg: "bg-primary/10",
      iconColor: "text-primary"
    },
    {
      id: 2,
      label: "Participantes Inscritos",
      value: 245,
      type: "number",
      change: 12.1,
      period: "último mês",
      target: "Meta: 300",
      progress: 81,
      icon: "Users",
      iconBg: "bg-success/10",
      iconColor: "text-success"
    },
    {
      id: 3,
      label: "Taxa de Comparecimento",
      value: 89.4,
      type: "percentage",
      change: 2.5,
      period: "último mês",
      target: "Meta: 90%",
      progress: 99,
      icon: "CheckCircle",
      iconBg: "bg-secondary/10",
      iconColor: "text-secondary"
    },
    {
      id: 4,
      label: "Avaliação Média",
      value: 4.7,
      type: "rating",
      change: 0.2,
      period: "último mês",
      target: "Meta: 5.0",
      progress: 94,
      icon: "Star",
      iconBg: "bg-accent/10",
      iconColor: "text-accent"
    }
  ];

  // 📊 Desempenho dos eventos (gráfico)
  const eventsChartData = [
    { period: "Jan", events: 3, participants: 120, revenue: 2800 },
    { period: "Feb", events: 5, participants: 210, revenue: 4300 },
    { period: "Mar", events: 4, participants: 180, revenue: 3900 },
    { period: "Apr", events: 6, participants: 240, revenue: 5200 },
    { period: "May", events: 7, participants: 310, revenue: 6100 },
    { period: "Jun", events: 8, participants: 355, revenue: 7200 },
    { period: "Jul", events: 6, participants: 290, revenue: 5900 },
    { period: "Aug", events: 9, participants: 420, revenue: 8100 },
    { period: "Sep", events: 10, participants: 480, revenue: 9500 },
    { period: "Oct", events: 11, participants: 530, revenue: 10200 }
  ];

  // 🏆 Top eventos
  const topEventsData = [
    {
      id: 1,
      name: "Torneio Lagoa Azul",
      category: "Competição",
      image: "https://images.pexels.com/photos/163796/fishing-lake-nature-angler-163796.jpeg?auto=compress&w=400",
      location: "Lagoa Azul, BH - MG",
      participants: 68,
      rating: 4.9,
      change: 15.2,
      revenue: 5200
    },
    {
      id: 2,
      name: "Pesqueiro do Zé",
      category: "Encontro Amador",
      image: "https://images.pexels.com/photos/21393/pexels-photo.jpg?auto=compress&w=400",
      location: "Pesqueiro do Zé, Contagem - MG",
      participants: 54,
      rating: 4.5,
      change: 9.4,
      revenue: 4300
    },
    {
      id: 3,
      name: "Festival do Tambaqui",
      category: "Competição Regional",
      image: "https://images.pexels.com/photos/1619317/pexels-photo-1619317.jpeg?auto=compress&w=400",
      location: "Parque das Águas, BH - MG",
      participants: 72,
      rating: 4.8,
      change: 12.7,
      revenue: 6100
    }
  ];

  const handleGlobalFiltersChange = useCallback((filters) => {
    setGlobalFilters(filters);
    setIsLoading(false);
  }, []);

  const handleExport = useCallback(async (format) => {
    await new Promise(resolve => setTimeout(resolve, 2000));
    console.log(`Exportando relatório de eventos em formato ${format}`);
  }, []);

  useEffect(() => {
    const timer = setTimeout(() => setIsLoading(false), 800);
    return () => clearTimeout(timer);
  }, []);

  if (isLoading) {
    return (
      <div className="min-h-screen bg-background">
        <Header />
        <div className="pt-16 flex justify-center items-center h-96">
          <div className="flex flex-col items-center space-y-4">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary"></div>
            <p className="text-muted-foreground">Carregando informações dos eventos...</p>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-background">
      <Header />
      <GlobalFilterBar onFiltersChange={handleGlobalFiltersChange} />

      <div className="pt-32 pb-8 max-w mx-auto px-8">
        <div className="flex flex-col lg:flex-row lg:items-center lg:justify-between mb-8">
          <div>
            <h1 className="text-3xl font-bold text-foreground mb-2">Painel de Gerenciamento de Eventos</h1>
            <p className="text-muted-foreground">
              Acompanhe desempenho, receita e estatísticas dos seus eventos de pesca.
            </p>
          </div>

          <div className="flex items-center space-x-4">
            <AlertNotificationCenter />
            <ExportControlPanel
              onExport={handleExport}
              availableFormats={['pdf', 'excel', 'csv', 'png']}
              title="Exportar Relatório de Eventos"
            />
            <Button
              variant="default"
              iconName="RefreshCw"
              iconPosition="left"
              onClick={() => window.location?.reload()}
            >
              Atualizar Dados
            </Button>
          </div>
        </div>

        {/* KPIs */}
        <EventsKPICards kpiData={kpiData} className="mb-8" />

        {/* Gráfico + Tabela + Top Eventos */}
        {/* Gráfico + Tabela */}
        <div className="grid grid-cols-1 gap-8 mb-8 w-full">
          <div className="flex flex-col gap-8 w-full">
            <EventsChart chartData={eventsChartData} className="w-full" />
            <EventsDataTable className="w-full" />
          </div>
        </div>


        {/* Ações Rápidas */}
        <div className="bg-card border border-border rounded-lg p-6">
          <h3 className="text-lg font-semibold text-foreground mb-4">Ações Rápidas</h3>
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
            <Button variant="outline" className="h-16 flex-col space-y-2" iconName="CalendarPlus">
              <span>Novo Evento</span>
              <span className="text-xs text-muted-foreground">Cadastre um novo evento</span>
            </Button>
            <Button variant="outline" className="h-16 flex-col space-y-2" iconName="Users">
              <span>Gerenciar Inscritos</span>
              <span className="text-xs text-muted-foreground">Veja e edite os participantes</span>
            </Button>
            <Button variant="outline" className="h-16 flex-col space-y-2" iconName="MapPin">
              <span>Locais</span>
              <span className="text-xs text-muted-foreground">Gerencie os locais dos eventos</span>
            </Button>
            <Button variant="outline" className="h-16 flex-col space-y-2" iconName="BarChart3">
              <span>Estatísticas</span>
              <span className="text-xs text-muted-foreground">Visualize métricas detalhadas</span>
            </Button>
          </div>
        </div>
      </div>
    </div>
  );
};

export default EventsManagementDashboard;
