import React, { useState } from 'react';
import Header from './components/Header';
import FoodMenu from './components/FoodMenu';
import Cart from './components/Cart';
import Checkout from './components/Checkout';
import OrderConfirmation from './components/OrderConfirmation';
import { CartProvider } from './context/CartContext';

function App() {
  const [currentView, setCurrentView] = useState('menu'); // menu, cart, checkout, confirmation
  const [orderDetails, setOrderDetails] = useState(null);

  const handleViewChange = (view) => {
    setCurrentView(view);
  };

  const handleOrderComplete = (details) => {
    setOrderDetails(details);
    setCurrentView('confirmation');
  };

  return (
    <CartProvider>
      <div className="min-h-screen bg-gray-50">
        <Header currentView={currentView} onViewChange={handleViewChange} />
        
        <main className="container mx-auto px-4 py-8">
          {currentView === 'menu' && <FoodMenu />}
          {currentView === 'cart' && <Cart onViewChange={handleViewChange} />}
          {currentView === 'checkout' && (
            <Checkout 
              onViewChange={handleViewChange}
              onOrderComplete={handleOrderComplete}
            />
          )}
          {currentView === 'confirmation' && (
            <OrderConfirmation 
              orderDetails={orderDetails}
              onViewChange={handleViewChange}
            />
          )}
        </main>
      </div>
    </CartProvider>
  );
}

export default App;
