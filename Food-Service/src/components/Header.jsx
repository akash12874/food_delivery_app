import React from 'react';
import { ShoppingCart, Home, User } from 'lucide-react';
import { useCart } from '../context/CartContext';

const Header = ({ currentView, onViewChange }) => {
  const { getTotalItems } = useCart();

  return (
    <header className="bg-white shadow-md sticky top-0 z-50">
      <div className="container mx-auto px-4 py-4">
        <div className="flex items-center justify-between">
          <div className="flex items-center space-x-2">
            <div className="w-8 h-8 bg-orange-500 rounded-full flex items-center justify-center">
              <span className="text-white font-bold text-sm">FE</span>
            </div>
            <h1 className="text-xl font-bold text-gray-800">FoodieExpress</h1>
          </div>
          
          <nav className="flex items-center space-x-6">
            <button
              onClick={() => onViewChange('menu')}
              className={`flex items-center space-x-1 px-3 py-2 rounded-lg transition-colors ${
                currentView === 'menu'
                  ? 'bg-orange-100 text-orange-600'
                  : 'text-gray-600 hover:text-orange-600'
              }`}
            >
              <Home size={20} />
              <span className="hidden sm:inline">Menu</span>
            </button>
            
            <button
              onClick={() => onViewChange('cart')}
              className={`flex items-center space-x-1 px-3 py-2 rounded-lg transition-colors relative ${
                currentView === 'cart'
                  ? 'bg-orange-100 text-orange-600'
                  : 'text-gray-600 hover:text-orange-600'
              }`}
            >
              <ShoppingCart size={20} />
              <span className="hidden sm:inline">Cart</span>
              {getTotalItems() > 0 && (
                <span className="absolute -top-1 -right-1 bg-red-500 text-white text-xs rounded-full w-5 h-5 flex items-center justify-center">
                  {getTotalItems()}
                </span>
              )}
            </button>
            
            <button className="flex items-center space-x-1 px-3 py-2 rounded-lg text-gray-600 hover:text-orange-600 transition-colors">
              <User size={20} />
              <span className="hidden sm:inline">Profile</span>
            </button>
          </nav>
        </div>
      </div>
    </header>
  );
};

export default Header;
