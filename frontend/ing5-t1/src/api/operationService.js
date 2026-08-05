import axios from "axios";

const baseUrl = 'http://192.168.131.188:8080';

export async function sum(a, b) {
  try {
    const response = await axios.post(`${baseUrl}/sum`, { a: Number(a), b: Number(b) });
    return response.data;
  } catch (error) {
    console.error("Error en la suma:", error);
    throw error;
  }
}

export async function sub(a, b) {
  try {
    const response = await axios.post(`${baseUrl}/sub`, { a: Number(a), b: Number(b) });
    return response.data;
  } catch (error) {
    console.error("Error en la resta:", error);
    throw error;
  }
}

export async function mult(a, b) {
  try {
    const response = await axios.post(`${baseUrl}/mult`, { a: Number(a), b: Number(b) });
    return response.data;
  } catch (error) {
    console.error("Error en la multiplicación:", error);
    throw error;
  }
}

export async function div(a, b) {
  try {
    const response = await axios.post(`${baseUrl}/div`, { a: Number(a), b: Number(b) });
    return response.data;
  } catch (error) {
    console.error("Error en la división:", error);
    throw error;
  }
}
