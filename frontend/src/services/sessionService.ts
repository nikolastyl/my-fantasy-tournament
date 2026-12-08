import type {
    LoginResponse,
  } from "../types/LoginResponse";

import type { User }  from "../types/User";
  
  const USER_KEY = "fantasy_user";

  
  export const saveUser =
    (
      user: LoginResponse
    ) => {
  
      localStorage.setItem(
        USER_KEY,
        JSON.stringify(user)
      );
    };
  
  export const getUser =(): User | null => {
  
    const data =
      localStorage.getItem(
        USER_KEY
      );
  
    if (!data) {
      return null;
    }
  
    return JSON.parse(data);
  };
  
  export const logout = () => {
  
    localStorage.removeItem(
      USER_KEY
    );
  };