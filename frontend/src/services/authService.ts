import axiosClient from "../api/axiosClient";

import type {
  LoginRequest,
} from "../types/LoginRequest";

import type {
  LoginResponse,
} from "../types/LoginResponse";

export const login = async (
  request: LoginRequest
): Promise<LoginResponse> => {

  const response =
    await axiosClient.post<LoginResponse>(
      "/auth/login",
      request
    );

  return response.data;
};