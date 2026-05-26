import './App.css'
import { useFuncionarioData } from './hooks/funcionario/useFuncionarioData'
import { useFuncionarioCreate } from './hooks/funcionario/useFuncionarioCreate'
import { useState } from 'react';
import { useFuncionarioDelete } from './hooks/funcionario/useFuncionarioDelete';

function App() {
  const {data : funcionarios} = useFuncionarioData();
  const {mutate : criarFuncionario, isPending} = useFuncionarioCreate();
  const {mutate : deletarFuncionario, error} = useFuncionarioDelete();
  const [nome, setNome] = useState("");
  const [idFuncionario, setIdFuncionario] = useState("");

  return (
    <>
      {funcionarios?.map((e) => (

        <div>
          <p>Id: {e.idFuncionario}</p>
          <p>Nome: {e.nome}</p>
        </div>
      ))}
      <input type="text" value={nome} placeholder='Nome do Funcionario' onChange={e => setNome(e.target.value)}/>
      <button onClick={() => {
        criarFuncionario(nome)
        setNome("")
      }}>{isPending ? "Criando..." : "Criar"}</button>

      <input type="text" value={idFuncionario} placeholder='ID do Funcionario' onChange={e => setIdFuncionario(e.target.value)}/>
      <button onClick={() => {
        deletarFuncionario(idFuncionario)
        setIdFuncionario("")
      }}>{isPending ? "Removendo..." : "Deletar"}</button>
      {error && <p>{error.message}</p>}
    </>
  )
}

export default App
