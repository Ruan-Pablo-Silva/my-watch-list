// Moved to a "services" folder for better organization.
import axios from "axios";
import { setToken } from "../utils/token";



const API_URL = "http://localhost:8080/api/auth/";

export const login = async (email, password) => {
    try {
        const response = await axios.post(`${API_URL}login`, { email, password });
        if (response.data.token) {
            setToken(response.data.token);
        }
        return response.data;
    } catch (error) {
        console.error("Login error:", error);
        throw error;
    }
}
