import axios from "axios";

const baseUrl = 'http://ip_contenedor_backend:8080';

export async function sum(a, b) {
  try {
    const response = await axios.post(`${baseUrl}/sumar`, { a: Number(a), b: Number(b) });
    return response.data;
  } catch (error) {
    console.error("Error en la suma:", error);
    throw error;
  }
}

export async function sub(a, b) {
  try {
    const response = await axios.post(`${baseUrl}/restar`, { a: Number(a), b: Number(b) });
    return response.data;
  } catch (error) {
    console.error("Error en la resta:", error);
    throw error;
  }
}

export async function mult(a, b) {
  try {
    const response = await axios.post(`${baseUrl}/multiplicar`, { a: Number(a), b: Number(b) });
    return response.data;
  } catch (error) {
    console.error("Error en la multiplicación:", error);
    throw error;
  }
}

export async function div(a, b) {
  try {
    const response = await axios.post(`${baseUrl}/dividir`, { a: Number(a), b: Number(b) });
    return response.data;
  } catch (error) {
    console.error("Error en la división:", error);
    throw error;
  }
}
