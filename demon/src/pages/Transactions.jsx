import React from "react";

export default function Transactions() {
  return (
    <div className="bg-white rounded-2xl border border-gray-100 shadow-sm p-6 min-h-[600px]">
      <div className="flex items-center justify-between mb-6">
        <h3 className="text-lg font-bold text-gray-900">All Transactions</h3>
        <div className="flex gap-2">
          <input
            type="text"
            placeholder="Search expenses..."
            className="px-4 py-2 border border-gray-200 rounded-lg text-sm focus:outline-none focus:ring-2 focus:ring-indigo-500"
          />
          <button className="px-4 py-2 bg-gray-100 text-gray-700 rounded-lg text-sm font-medium hover:bg-gray-200 transition-colors">
            Filter
          </button>
        </div>
      </div>

      <div className="flex flex-col items-center justify-center h-64 text-gray-400">
        <p>Full transaction list goes here.</p>
        <p className="text-sm">
          Connect your Spring Boot API in api.js to populate this table.
        </p>
      </div>
    </div>
  );
}
