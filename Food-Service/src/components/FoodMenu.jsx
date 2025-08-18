import React, { useState, useEffect } from 'react';
import { Plus, Star, Clock, Truck } from 'lucide-react';
import { faker } from '@faker-js/faker';
import { motion } from 'framer-motion';
import { useCart } from '../context/CartContext';

const FoodMenu = () => {
  const [foodItems, setFoodItems] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState('All');
  const { addItem } = useCart();

  const categories = ['All', 'Pizza', 'Burger', 'Chinese', 'Indian', 'Desserts'];

  useEffect(() => {
    // Generate mock food data
    const generateFoodItems = () => {
      const items = [];
      const foodTypes = ['Pizza', 'Burger', 'Chinese', 'Indian', 'Desserts'];
      
      for (let i = 0; i < 20; i++) {
        const category = faker.helpers.arrayElement(foodTypes);
        items.push({
          id: faker.string.uuid(),
          name: `${category} ${faker.commerce.productName()}`,
          description: faker.commerce.productDescription(),
          price: parseFloat(faker.commerce.price({ min: 150, max: 800 })),
          image: `https://picsum.photos/300/200?random=${i}`,
          category,
          rating: parseFloat(faker.number.float({ min: 3.5, max: 5.0, fractionDigits: 1 })),
          deliveryTime: faker.number.int({ min: 20, max: 45 }),
          isVeg: faker.datatype.boolean()
        });
      }
      return items;
    };

    setFoodItems(generateFoodItems());
  }, []);

  const filteredItems = selectedCategory === 'All' 
    ? foodItems 
    : foodItems.filter(item => item.category === selectedCategory);

  const handleAddToCart = (item) => {
    addItem(item);
  };

  return (
    <div className="space-y-6">
      {/* Hero Section */}
      <div className="bg-gradient-to-r from-orange-500 to-red-500 rounded-lg p-8 text-white">
        <h2 className="text-3xl font-bold mb-2">Delicious Food Delivered Fast!</h2>
        <p className="text-orange-100">Order your favorite meals with secure Razorpay payment</p>
      </div>

      {/* Categories */}
      <div className="flex flex-wrap gap-3">
        {categories.map((category) => (
          <button
            key={category}
            onClick={() => setSelectedCategory(category)}
            className={`px-4 py-2 rounded-full transition-colors ${
              selectedCategory === category
                ? 'bg-orange-500 text-white'
                : 'bg-white text-gray-700 hover:bg-orange-100'
            }`}
          >
            {category}
          </button>
        ))}
      </div>

      {/* Food Items Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {filteredItems.map((item, index) => (
          <motion.div
            key={item.id}
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ delay: index * 0.1 }}
            className="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-lg transition-shadow"
          >
            <div className="relative">
              <img
                src={item.image}
                alt={item.name}
                className="w-full h-48 object-cover"
              />
              <div className="absolute top-3 left-3">
                <span className={`px-2 py-1 rounded-full text-xs font-medium ${
                  item.isVeg ? 'bg-green-100 text-green-800' : 'bg-red-100 text-red-800'
                }`}>
                  {item.isVeg ? 'VEG' : 'NON-VEG'}
                </span>
              </div>
            </div>
            
            <div className="p-4">
              <h3 className="font-semibold text-lg mb-2">{item.name}</h3>
              <p className="text-gray-600 text-sm mb-3 line-clamp-2">{item.description}</p>
              
              <div className="flex items-center justify-between mb-3">
                <div className="flex items-center space-x-2">
                  <div className="flex items-center space-x-1">
                    <Star className="w-4 h-4 text-yellow-500 fill-current" />
                    <span className="text-sm text-gray-600">{item.rating}</span>
                  </div>
                  <div className="flex items-center space-x-1 text-gray-500">
                    <Clock className="w-4 h-4" />
                    <span className="text-sm">{item.deliveryTime} min</span>
                  </div>
                </div>
                <div className="flex items-center space-x-1 text-green-600">
                  <Truck className="w-4 h-4" />
                  <span className="text-sm">Free delivery</span>
                </div>
              </div>
              
              <div className="flex items-center justify-between">
                <span className="text-xl font-bold text-gray-800">₹{item.price.toFixed(2)}</span>
                <button
                  onClick={() => handleAddToCart(item)}
                  className="bg-orange-500 text-white px-4 py-2 rounded-lg flex items-center space-x-2 hover:bg-orange-600 transition-colors"
                >
                  <Plus className="w-4 h-4" />
                  <span>Add</span>
                </button>
              </div>
            </div>
          </motion.div>
        ))}
      </div>
    </div>
  );
};

export default FoodMenu;
