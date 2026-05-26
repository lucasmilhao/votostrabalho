import axios, { type AxiosPromise } from "axios";
import type { EntidadeProps } from "../../interface/EntidadeProps";
import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";

const API_URL = "http://localhost:8080";

const fetchData = async (idFuncionario : string) : AxiosPromise<EntidadeProps> => {
    const response = await axios.delete(`${API_URL}/funcionarios/${idFuncionario}`)

    return response.data;
}

export function useFuncionarioDelete() {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: fetchData,
        onSuccess: () => {
            queryClient.invalidateQueries({queryKey : ["funcionario-data"]})
        }
    });
}