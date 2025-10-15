import React, { useState, useMemo } from 'react';
import Icon from '../../../components/AppIcon';
import Button from '../../../components/ui/Button';
import Input from '../../../components/ui/Input';
import Select from '../../../components/ui/Select';

const InventoryDataTable = () => {
  const [searchTerm, setSearchTerm] = useState('');
  const [sortField, setSortField] = useState('product');
  const [sortDirection, setSortDirection] = useState('asc');
  const [selectedCategory, setSelectedCategory] = useState('all');
  const [currentPage, setCurrentPage] = useState(1);
  const [itemsPerPage, setItemsPerPage] = useState(10);

const [productsData, setProductsData] = useState([
  {
    id: 1,
    sku: "FR-001",
    product: "Premium Fishing Rod",
    category: "Fishing Equipment",
    location: "North Pond",
    currentStock: 45,
    minThreshold: 20,
    maxThreshold: 100,
    unitCost: 45.99,
    sellingPrice: 89.99,
    supplier: "AquaGear Supplies",
    lastRestocked: "2024-08-15",
    status: "good"
  },
  {
    id: 2,
    sku: "TB-002",
    product: "Tackle Box Set",
    category: "Fishing Equipment",
    location: "South Lake",
    currentStock: 0,
    minThreshold: 10,
    maxThreshold: 50,
    unitCost: 24.99,
    sellingPrice: 49.99,
    supplier: "FishMaster Co.",
    lastRestocked: "2024-08-20",
    status: "critical"
  },
  {
    id: 3,
    sku: "BL-003",
    product: "Worm Bait Large Pack",
    category: "Bait & Lures",
    location: "Main Storage",
    currentStock: 150,
    minThreshold: 50,
    maxThreshold: 200,
    unitCost: 4.99,
    sellingPrice: 9.99,
    supplier: "LakePro Fishing",
    lastRestocked: "2024-09-10",
    status: "good"
  },
  {
    id: 4,
    sku: "AL-004",
    product: "Artificial Lure Kit",
    category: "Bait & Lures",
    location: "Warehouse 2",
    currentStock: 35,
    minThreshold: 30,
    maxThreshold: 100,
    unitCost: 14.50,
    sellingPrice: 29.90,
    supplier: "AquaGear Supplies",
    lastRestocked: "2024-07-22",
    status: "low"
  },
  {
    id: 5,
    sku: "NT-005",
    product: "Nylon Fishing Net",
    category: "Accessories",
    location: "North Pond",
    currentStock: 12,
    minThreshold: 15,
    maxThreshold: 60,
    unitCost: 19.90,
    sellingPrice: 39.90,
    supplier: "NetPro Ltd.",
    lastRestocked: "2024-06-15",
    status: "low"
  },
  {
    id: 6,
    sku: "HT-006",
    product: "Fishing Hat UV Protection",
    category: "Accessories",
    location: "Shop Front",
    currentStock: 60,
    minThreshold: 20,
    maxThreshold: 100,
    unitCost: 8.50,
    sellingPrice: 19.90,
    supplier: "Outdoor Essentials",
    lastRestocked: "2024-09-25",
    status: "good"
  },
  {
    id: 7,
    sku: "RE-007",
    product: "Rod Rental (Hourly)",
    category: "Rental Equipment",
    location: "Rental Desk",
    currentStock: 25,
    minThreshold: 10,
    maxThreshold: 30,
    unitCost: 0,
    sellingPrice: 5.00,
    supplier: "Internal",
    lastRestocked: "2024-08-01",
    status: "good"
  },
  {
    id: 8,
    sku: "BC-008",
    product: "Boat Rental (Per Hour)",
    category: "Rental Equipment",
    location: "Boat Dock",
    currentStock: 8,
    minThreshold: 5,
    maxThreshold: 10,
    unitCost: 0,
    sellingPrice: 45.00,
    supplier: "Internal",
    lastRestocked: "2024-07-12",
    status: "good"
  },
  {
    id: 9,
    sku: "GL-009",
    product: "Fishing Gloves",
    category: "Accessories",
    location: "Shop Front",
    currentStock: 4,
    minThreshold: 10,
    maxThreshold: 50,
    unitCost: 6.50,
    sellingPrice: 14.90,
    supplier: "Outdoor Essentials",
    lastRestocked: "2024-05-05",
    status: "critical"
  },
  {
    id: 10,
    sku: "LS-010",
    product: "Life Jacket Standard",
    category: "Accessories",
    location: "Boat Dock",
    currentStock: 25,
    minThreshold: 15,
    maxThreshold: 50,
    unitCost: 22.00,
    sellingPrice: 49.90,
    supplier: "MarineSafe Co.",
    lastRestocked: "2024-08-18",
    status: "good"
  },
  {
    id: 11,
    sku: "RB-011",
    product: "Rubber Boots",
    category: "Accessories",
    location: "Shop Storage",
    currentStock: 9,
    minThreshold: 10,
    maxThreshold: 40,
    unitCost: 16.99,
    sellingPrice: 34.90,
    supplier: "Outdoor Essentials",
    lastRestocked: "2024-06-29",
    status: "low"
  },
  {
    id: 12,
    sku: "FS-012",
    product: "Fishing Seat Chair",
    category: "Accessories",
    location: "Warehouse 1",
    currentStock: 18,
    minThreshold: 15,
    maxThreshold: 40,
    unitCost: 29.99,
    sellingPrice: 59.99,
    supplier: "ComfortGear",
    lastRestocked: "2024-09-02",
    status: "good"
  },
  {
    id: 13,
    sku: "RC-013",
    product: "Reel Cleaning Kit",
    category: "Fishing Equipment",
    location: "Warehouse 2",
    currentStock: 2,
    minThreshold: 5,
    maxThreshold: 25,
    unitCost: 11.99,
    sellingPrice: 24.99,
    supplier: "CleanPro Supplies",
    lastRestocked: "2024-05-25",
    status: "critical"
  },
  {
    id: 14,
    sku: "BP-014",
    product: "Bait Pump Manual",
    category: "Bait & Lures",
    location: "Storage Room",
    currentStock: 40,
    minThreshold: 10,
    maxThreshold: 80,
    unitCost: 9.99,
    sellingPrice: 19.90,
    supplier: "LakePro Fishing",
    lastRestocked: "2024-09-12",
    status: "good"
  },
  {
    id: 15,
    sku: "FL-015",
    product: "Fishing Line 500m",
    category: "Fishing Equipment",
    location: "Warehouse 3",
    currentStock: 120,
    minThreshold: 50,
    maxThreshold: 200,
    unitCost: 5.49,
    sellingPrice: 11.90,
    supplier: "FishMaster Co.",
    lastRestocked: "2024-09-28",
    status: "good"
  },
]);

  const [modalProduct, setModalProduct] = useState(null);
  const [modalType, setModalType] = useState(null); // 'create' | 'edit' | 'view'

  const categoryOptions = [
    { value: 'all', label: 'Todas as Categorias' },
    { value: 'Fishing Equipment', label: 'Fishing Equipment' },
    { value: 'Bait & Lures', label: 'Bait & Lures' },
    { value: 'Accessories', label: 'Accessories' },
    { value: 'Rental Equipment', label: 'Rental Equipment' }
  ];

  // Filtragem e ordenação
  const filteredAndSortedData = useMemo(() => {
    let filtered = productsData.filter(item => {
      const matchesSearch =
        item.product.toLowerCase().includes(searchTerm.toLowerCase()) ||
        item.sku.toLowerCase().includes(searchTerm.toLowerCase()) ||
        item.supplier.toLowerCase().includes(searchTerm.toLowerCase());
      const matchesCategory = selectedCategory === 'all' || item.category === selectedCategory;
      return matchesSearch && matchesCategory;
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
  }, [productsData, searchTerm, selectedCategory, sortField, sortDirection]);

  const paginatedData = useMemo(() => {
    const startIndex = (currentPage - 1) * itemsPerPage;
    return filteredAndSortedData.slice(startIndex, startIndex + itemsPerPage);
  }, [filteredAndSortedData, currentPage, itemsPerPage]);

  const totalPages = Math.ceil(filteredAndSortedData.length / itemsPerPage);

  const openModal = (type, product = null) => {
    setModalType(type);
    setModalProduct(product ? { ...product } : {
      sku: '',
      product: '',
      category: '',
      location: '',
      currentStock: 0,
      minThreshold: 0,
      maxThreshold: 0,
      unitCost: 0,
      sellingPrice: 0,
      supplier: '',
      lastRestocked: '',
      status: 'good'
    });
  };

  const closeModal = () => {
    setModalType(null);
    setModalProduct(null);
  };

  const handleSaveProduct = () => {
    if (modalType === 'create') {
      setProductsData(prev => [...prev, { ...modalProduct, id: Date.now() }]);
    } else if (modalType === 'edit') {
      setProductsData(prev => prev.map(p => p.id === modalProduct.id ? modalProduct : p));
    }
    closeModal();
  };

  const handleDelete = (product) => {
    if (window.confirm(`Deseja realmente deletar o produto "${product.product}"?`)) {
      setProductsData(prev => prev.filter(p => p.id !== product.id));
    }
  };

  const getStatusColor = (status) => {
    switch (status) {
      case 'good': return 'bg-green-500/10 text-green-600';
      case 'low': return 'bg-amber-500/10 text-amber-600';
      case 'critical': return 'bg-red-500/10 text-red-600';
      default: return 'bg-gray-500/10 text-gray-600';
    }
  };

  const getStatusIcon = (status) => {
    switch (status) {
      case 'good': return 'CheckCircle';
      case 'low': return 'AlertTriangle';
      case 'critical': return 'XCircle';
      default: return 'Circle';
    }
  };

  return (
    <div className="bg-card border border-border rounded-lg">
      {/* Header */}
      <div className="p-6 border-b border-border flex flex-col lg:flex-row lg:items-center lg:justify-between gap-4">
        <h2 className="text-xl font-heading font-semibold text-foreground">
          Inventory Management
        </h2>
        <div className="flex flex-col sm:flex-row gap-4">
          <Button variant="default" iconName="PackagePlus" onClick={() => openModal('create')}>
            Novo Produto
          </Button>
          <Input
            type="search"
            placeholder="Buscar por nome, SKU ou fornecedor..."
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            className="w-full sm:w-64"
          />
          <Select
            options={categoryOptions}
            value={selectedCategory}
            onChange={setSelectedCategory}
            className="w-full sm:w-48"
          />
        </div>
      </div>

      {/* Tabela com rolagem responsiva */}
      <div className="overflow-x-auto scrollbar-thin scrollbar-thumb-muted/50 scrollbar-track-transparent">
        <table className="w-full min-w-[800px]">
          <thead className="bg-muted/50">
            <tr>
              {['sku', 'product', 'category', 'location', 'currentStock', 'supplier', 'status'].map(col => (
                <th
                  key={col}
                  className="p-4 text-left text-sm font-medium text-muted-foreground cursor-pointer hover:text-foreground whitespace-nowrap"
                  onClick={() => setSortField(col)}
                >
                  {col.toUpperCase()}
                </th>
              ))}
              <th className="p-4 text-left text-sm font-medium text-muted-foreground whitespace-nowrap">Ações</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-border">
            {paginatedData.map(product => (
              <tr key={product.id} className="hover:bg-muted/50 transition-smooth">
                <td className="p-4 text-sm text-muted-foreground whitespace-nowrap">{product.sku}</td>
                <td className="p-4 font-medium text-foreground whitespace-nowrap">{product.product}</td>
                <td className="p-4 text-sm text-muted-foreground whitespace-nowrap">{product.category}</td>
                <td className="p-4 text-sm text-muted-foreground whitespace-nowrap">{product.location}</td>
                <td className="p-4 text-sm text-muted-foreground whitespace-nowrap">{product.currentStock}</td>
                <td className="p-4 text-sm text-muted-foreground whitespace-nowrap">{product.supplier}</td>
                <td className="p-4 whitespace-nowrap">
                  <span className={`inline-flex items-center px-2 py-1 rounded-full text-xs font-medium ${getStatusColor(product.status)}`}>
                    <Icon name={getStatusIcon(product.status)} size={12} className="mr-1" />
                    {product.status.toUpperCase()}
                  </span>
                </td>
                <td className="p-4 flex space-x-2">
                  <Button variant="ghost" size="sm" iconName="Edit" onClick={() => openModal('edit', product)} />
                  <Button variant="ghost" size="sm" iconName="Eye" onClick={() => openModal('view', product)} />
                  <Button variant="ghost" size="sm" iconName="Trash2" onClick={() => handleDelete(product)} />
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      {/* Modal Responsivo */}
      {modalProduct && (
        <div className="fixed inset-0 z-[1100] flex items-center justify-center">
          <div className="fixed inset-0 bg-black/50" onClick={closeModal} />

          <div
            className="
              relative bg-card border border-border rounded-lg p-6
              w-full max-w-md sm:max-w-lg lg:max-w-3xl
              max-h-[90vh] overflow-y-auto scrollbar-thin scrollbar-thumb-muted/40
              mx-4 transition-all
            "
          >
            <h3 className="text-lg font-heading font-semibold text-foreground mb-4">
              {modalType === 'create'
                ? 'Novo Produto'
                : modalType === 'edit'
                ? 'Editar Produto'
                : 'Visualizar Produto'}
            </h3>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-3">
              {['sku', 'product', 'category', 'location', 'supplier', 'lastRestocked'].map(field => (
                <Input
                  key={field}
                  label={field.charAt(0).toUpperCase() + field.slice(1)}
                  value={modalProduct[field]}
                  onChange={(e) =>
                    modalType !== 'view' &&
                    setModalProduct(prev => ({ ...prev, [field]: e.target.value }))
                  }
                  readOnly={modalType === 'view'}
                />
              ))}

              <Input
                label="Estoque Atual"
                type="number"
                value={modalProduct.currentStock}
                onChange={(e) =>
                  modalType !== 'view' &&
                  setModalProduct(prev => ({ ...prev, currentStock: parseInt(e.target.value) }))
                }
                readOnly={modalType === 'view'}
              />

              <Input
                label="Preço de Venda"
                type="number"
                value={modalProduct.sellingPrice}
                onChange={(e) =>
                  modalType !== 'view' &&
                  setModalProduct(prev => ({ ...prev, sellingPrice: parseFloat(e.target.value) }))
                }
                readOnly={modalType === 'view'}
              />
            </div>

            <div className="flex flex-wrap justify-end gap-2 mt-6">
              {modalType !== 'view' && (
                <Button variant="default" onClick={handleSaveProduct}>Salvar</Button>
              )}
              <Button variant="outline" onClick={closeModal}>Fechar</Button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default InventoryDataTable;
