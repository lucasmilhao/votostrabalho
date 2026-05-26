import axios, { type AxiosPromise } from "axios";
import type { EntidadeProps } from "../../interface/EntidadeProps";
import { useQuery } from "@tanstack/react-query";

const API_URL = "http://localhost:8080";

const fetchData = async () : AxiosPromise<EntidadeProps[]> => {
    const response = await axios.get(`${API_URL}/funcionarios`)

    return response.data;
}

export function useFuncionarioData() {
    return useQuery({
        queryFn: fetchData,
        queryKey: ["funcionario-data"],
        retry: 2
    });
}