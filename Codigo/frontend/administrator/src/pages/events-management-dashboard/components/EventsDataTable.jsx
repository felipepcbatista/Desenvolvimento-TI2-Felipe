import React, { useState, useMemo } from 'react';
import Icon from '../../../components/AppIcon';
import Button from '../../../components/ui/Button';
import Input from '../../../components/ui/Input';
import Select from '../../../components/ui/Select';

const EventsDataTable = () => {
  const [searchTerm, setSearchTerm] = useState('');
  const [sortField, setSortField] = useState('title');
  const [sortDirection, setSortDirection] = useState('asc');
  const [selectedStatus, setSelectedStatus] = useState('all');
  const [currentPage, setCurrentPage] = useState(1);
  const [itemsPerPage, setItemsPerPage] = useState(10);

const [eventsData, setEventsData] = useState([
  {
    id: 1,
    title: "Torneio de Pesca de Verão",
    date: "2025-11-15",
    time: "08:00 - 17:00",
    location: "BH - Lagoa da Pampulha",
    description: "Competição de pesca esportiva com premiação para os 3 primeiros colocados.",
    organizer: "Duze Pesqueiro",
    status: "scheduled"
  },
  {
    id: 2,
    title: "Festival do Peixe Vivo",
    date: "2025-12-05",
    time: "09:00 - 22:00",
    location: "BH - Parque Municipal",
    description: "Feira gastronômica e cultural com pratos à base de peixe e música ao vivo.",
    organizer: "Prefeitura de BH",
    status: "upcoming"
  },
  {
    id: 3,
    title: "Pesque e Solte Beneficente",
    date: "2025-10-20",
    time: "07:00 - 12:00",
    location: "BH - Clube do Pescador",
    description: "Evento beneficente em prol de instituições locais.",
    organizer: "Associação dos Pescadores",
    status: "completed"
  },
  {
    id: 4,
    title: "Workshop de Técnicas de Pesca",
    date: "2025-11-30",
    time: "13:00 - 18:00",
    location: "BH - Sede Duze Pesqueiro",
    description: "Aulas práticas e teóricas com pescadores profissionais.",
    organizer: "Duze Pesqueiro",
    status: "upcoming"
  },
  {
    id: 5,
    title: "Competição de Tilápia",
    date: "2025-12-10",
    time: "06:00 - 16:00",
    location: "BH - Lagoa da Pampulha",
    description: "Competição aberta com premiações para categorias diversas.",
    organizer: "Clube do Pescador",
    status: "scheduled"
  },
  {
    id: 6,
    title: "Feira Gastronômica do Peixe",
    date: "2025-11-25",
    time: "10:00 - 20:00",
    location: "BH - Parque Municipal",
    description: "Exposição e degustação de pratos à base de peixe.",
    organizer: "Prefeitura de BH",
    status: "upcoming"
  },
  {
    id: 7,
    title: "Encontro de Pescadores Profissionais",
    date: "2025-10-28",
    time: "09:00 - 18:00",
    location: "BH - Clube do Pescador",
    description: "Troca de experiências e técnicas avançadas de pesca.",
    organizer: "Associação dos Pescadores",
    status: "completed"
  },
  {
    id: 8,
    title: "Festival do Peixe e Música",
    date: "2025-12-15",
    time: "12:00 - 23:00",
    location: "BH - Parque Municipal",
    description: "Evento cultural com apresentações musicais e gastronomia de peixe.",
    organizer: "Prefeitura de BH",
    status: "upcoming"
  },
  {
    id: 9,
    title: "Torneio Noturno de Pesca",
    date: "2025-11-20",
    time: "18:00 - 02:00",
    location: "BH - Lagoa da Pampulha",
    description: "Competição noturna de pesca esportiva, com iluminação e segurança.",
    organizer: "Duze Pesqueiro",
    status: "scheduled"
  },
  {
    id: 10,
    title: "Curso de Pesca Sustentável",
    date: "2025-10-25",
    time: "08:00 - 15:00",
    location: "BH - Sede Duze Pesqueiro",
    description: "Workshop educativo sobre pesca sustentável e preservação ambiental.",
    organizer: "Associação Ambiental BH",
    status: "completed"
  }
]);

  const statusOptions = [
    { value: 'all', label: 'Todos os Status' },
    { value: 'scheduled', label: 'Agendado' },
    { value: 'upcoming', label: 'Em breve' },
    { value: 'completed', label: 'Concluído' },
    { value: 'cancelled', label: 'Cancelado' }
  ];

  const itemsPerPageOptions = [
    { value: 10, label: '10 por página' },
    { value: 25, label: '25 por página' },
    { value: 50, label: '50 por página' }
  ];

  const [modalEvent, setModalEvent] = useState(null);
  const [modalType, setModalType] = useState(null); // 'create' | 'edit' | 'view'

  const filteredAndSortedData = useMemo(() => {
    let filtered = eventsData.filter(event => {
      const matchesSearch =
        event.title.toLowerCase().includes(searchTerm.toLowerCase()) ||
        event.location.toLowerCase().includes(searchTerm.toLowerCase()) ||
        event.organizer.toLowerCase().includes(searchTerm.toLowerCase());
      const matchesStatus = selectedStatus === 'all' || event.status === selectedStatus;
      return matchesSearch && matchesStatus;
    });

    filtered.sort((a, b) => {
      let aValue = a[sortField];
      let bValue = b[sortField];
      if (typeof aValue === 'string') {
        aValue = aValue.toLowerCase();
        bValue = bValue.toLowerCase();
      }
      return sortDirection === 'asc'
        ? aValue < bValue ? -1 : aValue > bValue ? 1 : 0
        : aValue > bValue ? -1 : aValue < bValue ? 1 : 0;
    });

    return filtered;
  }, [eventsData, searchTerm, selectedStatus, sortField, sortDirection]);

  const paginatedData = useMemo(() => {
    const startIndex = (currentPage - 1) * itemsPerPage;
    return filteredAndSortedData.slice(startIndex, startIndex + itemsPerPage);
  }, [filteredAndSortedData, currentPage, itemsPerPage]);

  const totalPages = Math.ceil(filteredAndSortedData.length / itemsPerPage);

  const getStatusColor = (status) => {
    switch (status) {
      case 'scheduled': return 'bg-blue-500/10 text-blue-600';
      case 'upcoming': return 'bg-amber-500/10 text-amber-600';
      case 'completed': return 'bg-green-500/10 text-green-600';
      case 'cancelled': return 'bg-red-500/10 text-red-600';
      default: return 'bg-gray-500/10 text-gray-600';
    }
  };

  const getStatusIcon = (status) => {
    switch (status) {
      case 'scheduled': return 'Calendar';
      case 'upcoming': return 'Clock';
      case 'completed': return 'CheckCircle';
      case 'cancelled': return 'XCircle';
      default: return 'Circle';
    }
  };

  const openModal = (type, event = null) => {
    setModalType(type);
    setModalEvent(event ? { ...event } : {
      title: '',
      date: '',
      time: '',
      location: '',
      description: '',
      organizer: '',
      status: 'scheduled'
    });
  };

  const closeModal = () => {
    setModalType(null);
    setModalEvent(null);
  };

  const handleSaveEvent = () => {
    if (modalType === 'create') {
      setEventsData(prev => [...prev, { ...modalEvent, id: Date.now() }]);
    } else if (modalType === 'edit') {
      setEventsData(prev => prev.map(ev => ev.id === modalEvent.id ? modalEvent : ev));
    }
    closeModal();
  };

  const handleDelete = (event) => {
    if (window.confirm(`Deseja realmente deletar o evento "${event.title}"?`)) {
      setEventsData(prev => prev.filter(e => e.id !== event.id));
    }
  };

  return (
    <div className="bg-card border border-border rounded-lg">
      {/* Header */}
      <div className="p-6 border-b border-border flex flex-col lg:flex-row lg:items-center lg:justify-between gap-4">
        <h2 className="text-xl font-heading font-semibold text-foreground">
          Events Management
        </h2>
        <div className="flex flex-col sm:flex-row gap-4">
          <Button variant="default" iconName="CalendarPlus" onClick={() => openModal('create')}>
            Novo Evento
          </Button>
          <Input
            type="search"
            placeholder="Buscar por nome, local ou organizador..."
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            className="w-full sm:w-64"
          />
          <Select
            options={statusOptions}
            value={selectedStatus}
            onChange={setSelectedStatus}
            className="w-full sm:w-48"
          />
        </div>
      </div>

      {/* Table */}
      <div className="overflow-x-auto">
        <table className="w-full">
          <thead className="bg-muted/50">
            <tr>
              {['title', 'date', 'time', 'location', 'organizer', 'status'].map(col => (
                <th key={col} className="p-4 text-left text-sm font-medium text-muted-foreground cursor-pointer"
                    onClick={() => setSortField(col)}>
                  {col.toUpperCase()}
                </th>
              ))}
              <th className="p-4 text-left text-sm font-medium text-muted-foreground">Ações</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-border">
            {paginatedData.map(event => (
              <tr key={event.id} className="hover:bg-muted/50 transition-smooth">
                <td className="p-4 font-medium text-foreground">{event.title}</td>
                <td className="p-4 text-sm text-muted-foreground">{event.date}</td>
                <td className="p-4 text-sm text-muted-foreground">{event.time}</td>
                <td className="p-4 text-sm text-muted-foreground">{event.location}</td>
                <td className="p-4 text-sm text-muted-foreground">{event.organizer}</td>
                <td className="p-4">
                  <span className={`inline-flex items-center px-2 py-1 rounded-full text-xs font-medium ${getStatusColor(event.status)}`}>
                    <Icon name={getStatusIcon(event.status)} size={12} className="mr-1" />
                    {event.status.toUpperCase()}
                  </span>
                </td>
                <td className="p-4 flex space-x-2">
                  <Button variant="ghost" size="sm" iconName="Edit" onClick={() => openModal('edit', event)} />
                  <Button variant="ghost" size="sm" iconName="Eye" onClick={() => openModal('view', event)} />
                  <Button variant="ghost" size="sm" iconName="Trash2" onClick={() => handleDelete(event)} />
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      {/* Pagination */}
      <div className="flex items-center justify-between p-6 border-t border-border">
        <Select
          options={itemsPerPageOptions}
          value={itemsPerPage}
          onChange={setItemsPerPage}
          className="w-32"
        />
      </div>

      {/* Modal */}
      {modalEvent && (
        <div className="fixed inset-0 z-[1100] flex items-center justify-center">
          <div className="fixed inset-0 bg-black/50" onClick={closeModal} />
          <div className="relative bg-card border border-border rounded-lg p-6 w-full max-w-md mx-4">
            <h3 className="text-lg font-heading font-semibold text-foreground mb-4">
              {modalType === 'create' ? 'Novo Evento' : modalType === 'edit' ? 'Editar Evento' : 'Visualizar Evento'}
            </h3>
            <div className="space-y-4">
              {['title', 'date', 'time', 'location', 'organizer', 'description'].map(field => (
                <Input
                  key={field}
                  label={field.charAt(0).toUpperCase() + field.slice(1)}
                  value={modalEvent[field]}
                  onChange={(e) => modalType !== 'view' && setModalEvent(prev => ({ ...prev, [field]: e.target.value }))}
                  readOnly={modalType === 'view'}
                />
              ))}
              <Select
                options={statusOptions.filter(opt => opt.value !== 'all')}
                value={modalEvent.status}
                onChange={(val) => modalType !== 'view' && setModalEvent(prev => ({ ...prev, status: val }))}
                className="w-full"
                isDisabled={modalType === 'view'}
              />
            </div>
            <div className="flex items-center space-x-2 mt-6">
              {modalType !== 'view' && (
                <Button variant="default" onClick={handleSaveEvent}>Salvar</Button>
              )}
              <Button variant="outline" onClick={closeModal}>Fechar</Button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default EventsDataTable;
