import axios from "axios";

// Update this to match your Spring Boot port and context path
const API_BASE_URL = "http://localhost:6969/api/user";

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    "Content-Type": "application/json",
  },
});

apiClient.interceptors.request.use(
  (config) => {
    // Grab the token from storage (localStorage, sessionStorage, state, etc.)
    const token =
      "eyJhbGciOiJIUzM4NCJ9.eyJzdWIiOiJtYWlsQHN1YnJhbWFueWFjaGFyLmluIiwiaWF0IjoxNzc5MjI4ODg5LCJleHAiOjE3NzkzMTUyODksImhlbGxvIjoid29ybGQifQ.4cpTaVFELWXSMLmbkNSYrv_h3R8u1Ml8Kaq8WKMy_S4piiaOKNftDXSN-oeO2bqC";
    // If the token exists, attach it to the Authorization header
    if (token) {
      config.headers["Authorization"] = `Bearer ${token}`;
    }

    return config;
  },
  (error) => {
    return Promise.reject(error);
  },
);

export const expenseService = {
  getTotalExpense: async () => {
    // Example: GET /api/summary
    const response = await apiClient.get("/expense");
    return response.data;
  },

  getRecentTransactions: async (limit = 5) => {
    // Example: GET /api/expenses?limit=5
    const response = await apiClient.get(`/transactions?limit=${limit}`);
    return response.data;
  },

  getAllTransactions: async () => {
    const response = await apiClient.get("/transactions");
    return response.data;
  },

  createExpense: async (expenseData) => {
    const response = await apiClient.post("/transactions", expenseData);
    return response.data;
  },
};
