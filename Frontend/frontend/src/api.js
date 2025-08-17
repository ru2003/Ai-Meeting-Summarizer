import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8080/api", // keep /api here so you don’t repeat
});

export const summarizeText = async (transcript, instruction) => {
  const payload = {
    text: transcript,       // Field name MUST match backend
    instruction: instruction || "Summarize key points"
  };

  console.log("Sending payload:", payload); // Debug log

  try {
    const res = await API.post("/summarizer/generate", payload, {
      headers: {
        'Content-Type': 'application/json' // Required header
      }
    });
    return res.data;
  } catch (error) {
    console.error("Full API Error:", {
      status: error.response?.status,
      data: error.response?.data,
      config: error.config
    });
    throw error;
  }
};

// Add this email sending function
export const sendEmail = async (emailRequest) => {
  try {
    const response = await API.post("/email/send", emailRequest);
    return response.data;
  } catch (error) {
    console.error("Email Error:", error.response?.data || error.message);
    throw error;
  }
};