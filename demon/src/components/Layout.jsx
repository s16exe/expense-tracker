import React, { useState } from "react";
import { Outlet, NavLink, useLocation } from "react-router-dom";
import toast, { Toaster } from "react-hot-toast";
import {
  LayoutDashboard,
  Receipt,
  PieChart,
  Settings,
  Wallet,
  Plus,
} from "lucide-react";

const SidebarItem = ({ icon: Icon, label, to }) => {
  const location = useLocation();
  const isActive = location.pathname.includes(to);

  return (
    <NavLink
      to={to}
      className={`w-full flex items-center gap-3 px-4 py-3 rounded-xl transition-all duration-200 ${
        isActive
          ? "bg-indigo-600 text-white shadow-md"
          : "text-gray-500 hover:text-gray-900"
      }`}
    >
      <Icon size={20} className={isActive ? "text-white" : "text-gray-400"} />
      <span className="font-medium">{label}</span>
    </NavLink>
  );
};

export default function Layout() {
  const [isModalOpen, setIsModalOpen] = useState(false);

  return (
    <div className="flex h-screen bg-gray-50 font-sans">
      {/* SIDEBAR */}
      {/* Toast Container */}
      <Toaster
        position="top-right"
        toastOptions={{
          style: {
            background: "rgba(255, 255, 255, 0.90)",
            color: "#333",
            backdropFilter: "blur(8px)",
          },
          // Force it on success toasts specifically
          success: {
            style: {
              background: "rgba(255, 255, 255, 0.90)",
              color: "#333",
            },
          },
          // Force it on error toasts specifically
          error: {
            style: {
              background: "rgba(255, 255, 255, 0.90)",
              color: "#333",
            },
          },
        }}
      />
      <aside className="w-64 bg-white border-r border-gray-200 flex flex-col hidden md:flex">
        <div className="h-20 flex items-center px-8 border-b border-gray-100">
          <div className="w-8 h-8 bg-indigo-600 rounded-lg flex items-center justify-center mr-3">
            <Wallet size={20} className="text-white" />
          </div>
          <h1 className="text-xl font-bold text-gray-900 tracking-tight">
            Expensify
          </h1>
        </div>

        <nav className="flex-1 px-4 py-6 space-y-2">
          <SidebarItem
            icon={LayoutDashboard}
            label="Dashboard"
            to="/dashboard"
          />
          <SidebarItem icon={Receipt} label="Transactions" to="/transactions" />
          <SidebarItem icon={PieChart} label="Analytics" to="/analytics" />
          <SidebarItem icon={Settings} label="Settings" to="/settings" />
        </nav>

        <div className="p-4 border-t border-gray-100">
          <div className="flex items-center gap-3 px-4 py-2">
            <div className="w-10 h-10 rounded-full bg-indigo-100 border-2 border-white shadow-sm"></div>
            <div>
              <p className="text-sm font-semibold text-gray-900">Alex Doe</p>
              <p className="text-xs text-gray-500">Free Plan</p>
            </div>
          </div>
        </div>
      </aside>

      {/* MAIN CONTENT WRAPPER */}
      <main className="flex-1 flex flex-col overflow-hidden">
        <header className="h-20 flex items-center justify-between px-8 bg-white/50 backdrop-blur-sm border-b border-gray-100">
          <div>
            <h2 className="text-2xl font-bold text-gray-900">Overview</h2>
            <p className="text-sm text-gray-500">
              Manage your finances seamlessly.
            </p>
          </div>
          <button
            onClick={() => setIsModalOpen(true)}
            className="bg-indigo-600 hover:bg-indigo-700 text-white px-5 py-2.5 rounded-xl font-medium flex items-center gap-2 transition-colors shadow-sm shadow-indigo-200"
          >
            <Plus size={20} />
            Add Expense
          </button>
        </header>

        {/* PAGE CONTENT */}
        <div className="flex-1 overflow-y-auto p-8">
          <Outlet />
          {/* Modal Popup */}
          {isModalOpen && (
            <DataFormModal onClose={() => setIsModalOpen(false)} />
          )}
        </div>
      </main>
    </div>
  );
}

function DataFormModal({ onClose }) {
  const [formData, setFormData] = useState({ name: "", email: "" });
  const [isSubmitting, setIsSubmitting] = useState(false);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setIsSubmitting(true);

    try {
      // --- INSERT API/DB POST REQUEST BELOW ---

      // --- INSERT API/DB POST REQUEST ABOVE ---

      // 1. Toast Success
      toast.success("Data saved successfully!");

      // 2. Close the popup window
      onClose();
    } catch (error) {
      // Toast Failure (Modal remains open so user can try again)
      toast.error("Failed to save data. Please try again.");
    } finally {
      setIsSubmitting(false);
    }
  };

  return (
    <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
      <div className="bg-white rounded-lg p-6 w-full max-w-md shadow-xl">
        <h2 className="text-xl font-bold mb-4">Enter Data</h2>

        <form onSubmit={handleSubmit} className="space-y-4">
          <div>
            <label className="block text-sm font-medium text-gray-700">
              Name
            </label>
            <input
              type="text"
              name="name"
              required
              value={formData.name}
              onChange={handleChange}
              className="mt-1 block w-full border border-gray-300 rounded p-2 focus:ring-blue-500 focus:border-blue-500"
              placeholder="John Doe"
            />
          </div>

          <div>
            <label className="block text-sm font-medium text-gray-700">
              Email
            </label>
            <input
              type="email"
              name="email"
              required
              value={formData.email}
              onChange={handleChange}
              className="mt-1 block w-full border border-gray-300 rounded p-2 focus:ring-blue-500 focus:border-blue-500"
              placeholder="john@example.com"
            />
          </div>

          <div className="flex justify-end space-x-3 mt-6">
            <button
              type="button"
              onClick={onClose}
              disabled={isSubmitting}
              className="px-4 py-2 text-gray-600 bg-gray-200 rounded hover:bg-gray-300 transition disabled:opacity-50"
            >
              Cancel
            </button>
            <button
              type="submit"
              disabled={isSubmitting}
              className="px-4 py-2 text-white bg-green-600 rounded hover:bg-green-700 transition disabled:opacity-50 flex items-center"
            >
              {isSubmitting ? "Saving..." : "Submit"}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
