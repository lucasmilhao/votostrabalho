import axios, { type AxiosPromise } from "axios";
import type { EntidadeProps } from "../../interface/EntidadeProps";
import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";

const API_URL = "http://localhost:8080";

const fetchData = async (nome : string) : AxiosPromise<EntidadeProps> => {
    const response = await axios.post(`${API_URL}/funcionarios`, {
        nome: nome
    })

    return response.data;
}

export function useFuncionarioCreate() {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: fetchData,
        onSuccess: () => {
            queryClient.invalidateQueries({queryKey : ["funcionario-data"]})
        }
    });
}