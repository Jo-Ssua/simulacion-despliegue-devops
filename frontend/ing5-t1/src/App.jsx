import { useState } from 'react'
import { sum, sub, mult, div } from './api/operationService'

function App() {
  const [num1, setNum1] = useState('')
  const [num2, setNum2] = useState('')
  const [result, setResult] = useState(null)

  async function handleSum(a, b) {
    try {
      const data = await sum(a, b)
      setResult(data.resultado)
    } catch (error) {
      setResult('Error al conectar con el servidor')
    }
  }

  async function handleSubstraction(a, b) {
    try {
      const data = await sub(a, b)
      setResult(data.resultado)
    } catch (error) {
      setResult('Error al conectar con el servidor')
    }
  }

  async function handleMultiplication(a, b) {
    try {
      const data = await mult(a, b)
      setResult(data.resultado)
    } catch (error) {
      setResult('Error al conectar con el servidor')
    }
  }

  async function handleDivision(a, b) {
    if (Number(b) === 0) {
      setResult('No se puede dividir por cero')
      return
    }
    
    try {
      const data = await div(a, b)
      setResult(data.resultado)
    } catch (error) {
      setResult('Error al conectar con el servidor')
    }
  }

  return (
    <>
      <div>
        <h1>Ingrese los números a operar</h1>
        
        <input 
          type="number" 
          placeholder='Numero 1' 
          value={num1}
          onChange={(e) => setNum1(e.target.value)} 
        />
        <input 
          type="number" 
          placeholder='Numero 2' 
          value={num2}
          onChange={(e) => setNum2(e.target.value)} 
        />

        <button onClick={() => handleSum(num1, num2)}>Operar Suma</button>
        <button onClick={() => handleSubstraction(num1, num2)}>Operar Resta</button>
        <button onClick={() => handleMultiplication(num1, num2)}>Operar Multiplicación</button>
        <button onClick={() => handleDivision(num1, num2)}>Operar División</button>
        
        <h2>Result:</h2>
        <h2>{result}</h2>
      </div>
    </>
  )
}

export default App
