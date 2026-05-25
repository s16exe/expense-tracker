import React from "react";

export default function StatCard({
  title,
  amount,
  icon: Icon,
  trend,
  trendUp,
}) {
  return (
    <div className="bg-white p-6 rounded-2xl border border-gray-100 shadow-sm flex flex-col justify-between hover:shadow-md transition-shadow">
      <div className="flex justify-between items-start">
        <div>
          <p className="text-sm font-medium text-gray-400 mb-1">{title}</p>
          <h3 className="text-2xl font-bold text-gray-900">{amount}</h3>
        </div>
        <div
          className={`p-3 rounded-xl ${trendUp ? "bg-emerald-100" : "bg-rose-100"}`}
        >
          <Icon
            size={24}
            className={trendUp ? "text-emerald-600" : "text-rose-600"}
          />
        </div>
      </div>
      <div className="mt-4 flex items-center gap-2">
        <span
          className={`text-sm font-medium ${trendUp ? "text-emerald-600" : "text-rose-600"}`}
        >
          {trend}
        </span>
        <span className="text-sm text-gray-400">vs last month</span>
      </div>
    </div>
  );
}
