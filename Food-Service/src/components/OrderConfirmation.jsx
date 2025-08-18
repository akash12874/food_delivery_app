import React from 'react';
import { CheckCircle, Clock, MapPin, CreditCard } from 'lucide-react';
import { motion } from 'framer-motion';

const OrderConfirmation = ({ orderDetails, onViewChange }) => {
  if (!orderDetails) {
    return (
      <div className="text-center py-12">
        <p>No order details found.</p>
        <button
          onClick={() => onViewChange('menu')}
          className="mt-4 bg-orange-500 text-white px-6 py-3 rounded-lg hover:bg-orange-600 transition-colors"
        >
          Back to Menu
        </button>
      </div>
    );
  }

  return (
    <div className="max-w-2xl mx-auto">
      <motion.div
        initial={{ opacity: 0, scale: 0.9 }}
        animate={{ opacity: 1, scale: 1 }}
        className="bg-white rounded-lg shadow-lg p-8 text-center"
      >
        <motion.div
          initial={{ scale: 0 }}
          animate={{ scale: 1 }}
          transition={{ delay: 0.2 }}
          className="w-20 h-20 bg-green-100 rounded-full flex items-center justify-center mx-auto mb-6"
        >
          <CheckCircle className="w-12 h-12 text-green-500" />
        </motion.div>
        
        <h2 className="text-3xl font-bold text-gray-800 mb-4">Order Confirmed!</h2>
        <p className="text-gray-600 mb-6">Thank you for your order. Your food is being prepared.</p>
        
        <div className="bg-gray-50 rounded-lg p-6 mb-6">
          <h3 className="text-lg font-semibold mb-4">Order Details</h3>
          
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4 text-sm">
            <div className="flex items-center space-x-2">
              <span className="font-medium">Order ID:</span>
              <span className="text-gray-600">{orderDetails.orderId}</span>
            </div>
            
            <div className="flex items-center space-x-2">
              <span className="font-medium">Payment ID:</span>
              <span className="text-gray-600">{orderDetails.paymentId}</span>
            </div>
            
            <div className="flex items-center space-x-2">
              <span className="font-medium">Amount Paid:</span>
              <span className="text-green-600 font-bold">₹{orderDetails.amount.toFixed(2)}</span>
            </div>
            
            <div className="flex items-center space-x-2">
              <Clock className="w-4 h-4 text-gray-500" />
              <span className="text-gray-600">Estimated delivery: 30-45 mins</span>
            </div>
          </div>
        </div>
        
        <div className="bg-gray-50 rounded-lg p-6 mb-6">
          <h3 className="text-lg font-semibold mb-4 flex items-center">
            <MapPin className="w-5 h-5 mr-2" />
            Delivery Address
          </h3>
          <div className="text-left text-gray-600">
            <p className="font-medium">{orderDetails.customerInfo.name}</p>
            <p>{orderDetails.customerInfo.phone}</p>
            <p>{orderDetails.customerInfo.address}</p>
            {orderDetails.customerInfo.landmark && (
              <p>Near: {orderDetails.customerInfo.landmark}</p>
            )}
            <p>Pincode: {orderDetails.customerInfo.pincode}</p>
          </div>
        </div>
        
        <div className="bg-gray-50 rounded-lg p-6 mb-6">
          <h3 className="text-lg font-semibold mb-4">Items Ordered</h3>
          <div className="space-y-3">
            {orderDetails.items.map((item) => (
              <div key={item.id} className="flex items-center justify-between">
                <div className="flex items-center space-x-3">
                  <img
                    src={item.image}
                    alt={item.name}
                    className="w-12 h-12 object-cover rounded"
                  />
                  <div>
                    <p className="font-medium text-sm">{item.name}</p>
                    <p className="text-gray-600 text-xs">Qty: {item.quantity}</p>
                  </div>
                </div>
                <span className="font-medium">₹{(item.price * item.quantity).toFixed(2)}</span>
              </div>
            ))}
          </div>
        </div>
        
        <div className="space-y-3">
          <button
            onClick={() => onViewChange('menu')}
            className="w-full bg-orange-500 text-white py-3 rounded-lg font-semibold hover:bg-orange-600 transition-colors"
          >
            Order More Food
          </button>
          
          <button
            onClick={() => window.print()}
            className="w-full bg-gray-200 text-gray-800 py-3 rounded-lg font-semibold hover:bg-gray-300 transition-colors"
          >
            Print Receipt
          </button>
        </div>
        
        <div className="mt-6 text-xs text-gray-500">
          <p>You will receive an SMS confirmation shortly.</p>
          <p>For any queries, call our support: +91-12345-67890</p>
        </div>
      </motion.div>
    </div>
  );
};

export default OrderConfirmation;
