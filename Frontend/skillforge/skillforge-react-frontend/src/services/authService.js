import API from "./api";

export const login = async (data) => {
  const res = await API.post("/auth/login", data);
  if (res.data.token) {
    localStorage.setItem("token", res.data.token);
    localStorage.setItem("role", res.data.role);
  }
  return res.data;
};

export const register = (data) =>
  API.post("/auth/register", data);

export const logout = () => {
  localStorage.clear();
};
