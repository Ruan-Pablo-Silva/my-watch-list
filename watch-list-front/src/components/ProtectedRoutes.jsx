// Moved to the "routes" folder for better organization.
import { Navigate } from "react-router-dom";
import { getToken } from "../utils/token.js"; 

export default function ProtectedRoute({ children }) {
    const token = getToken();
    return token ? children : <Navigate to="/login" />;
  }