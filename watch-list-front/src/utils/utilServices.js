// Moved to a "helpers" folder for better organization.
import axios from 'axios';

const UtilServices = {
    postRequest: async (url, data, config = {}) => {
        try {
            const response = await axios.post(url, data, config);
            return response.data;
        } catch (error) {
            console.error('Error in postRequest:', error);
            throw error;
        }
    },
};

export default UtilServices;