import React, { useState, useEffect } from "react";
import { Wallet, TrendingUp, TrendingDown } from "lucide-react";
import { Link } from "react-router-dom";
import StatCard from "../components/StatCard";
import { expenseService } from "../services/api";

export default function Dashboard() {
  const [transactions, setTransactions] = useState([]);
  const [expense, setExpense] = useState(0.0);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    // Attempt to fetch from Spring Boot, fallback to mock data on error
    const loadData = async () => {
      try {
        const data = await expenseService.getAllTransactions();
        const totalExpense = await expenseService.getTotalExpense();
        setTransactions(data);
        setExpense(totalExpense);
      } catch (error) {
        console.warn("Backend not connected. Using mock data.");
        setTransactions([]);
      } finally {
        setLoading(false);
      }
    };
    loadData();
  }, []);

  return (
    <>
      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-8">
        <StatCard
          title="Total Balance"
          amount="₹0"
          icon={Wallet}
          trend="+12.5%"
          trendUp={true}
        />
        <StatCard
          title="Total Income"
          amount="₹3,000.00"
          icon={TrendingUp}
          trend="+8.2%"
          trendUp={true}
        />
        <StatCard
          title="Total Expenses"
          amount={expense}
          icon={TrendingDown}
          trend="-2.4%"
          trendUp={false}
        />
      </div>

      <div className="bg-white rounded-2xl border border-gray-100 shadow-sm p-6">
        <div className="flex items-center justify-between mb-6">
          <h3 className="text-lg font-bold text-gray-900">
            Recent Transactions
          </h3>
          <Link
            to="/transactions"
            className="text-sm font-medium text-indigo-600 hover:text-indigo-700"
          >
            View All
          </Link>
        </div>

        {loading ? (
          <p className="text-gray-500 py-4">Loading transactions...</p>
        ) : (
          <div className="overflow-x-auto">
            <table className="w-full text-left border-collapse">
              <thead>
                <tr className="border-b border-gray-100 text-sm text-gray-400">
                  <th className="pb-3 font-medium">Transaction Name</th>
                  <th className="pb-3 font-medium">Category</th>
                  <th className="pb-3 font-medium">Date</th>
                  <th className="pb-3 font-medium text-right">Amount</th>
                </tr>
              </thead>
              <tbody className="text-sm">
                {transactions.map((tx) => (
                  <tr
                    key={tx.id}
                    className="border-b border-gray-50 last:border-0 hover:bg-gray-50/50 transition-colors"
                  >
                    <td className="py-4 font-medium text-gray-900">
                      {tx.name}
                    </td>
                    <td className="py-4 text-gray-500">
                      <span className="bg-gray-100 text-gray-600 px-2.5 py-1 rounded-lg text-xs">
                        {tx.category}
                      </span>
                    </td>
                    <td className="py-4 text-gray-500">{tx.date}</td>
                    <td
                      className={`py-4 text-right font-medium ${tx.amount > 0 ? "text-rose-600" : "text-gray-900"}`}
                    >
                      {/* {tx.amount > 0 ? "+" : ""}$ */}₹
                      {Math.abs(tx.amount).toFixed(2)}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </>
  );
}
