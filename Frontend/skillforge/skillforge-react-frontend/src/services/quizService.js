import API from "./api";

export const generateQuiz = (courseId) =>
  API.post(`/quiz/generate/${courseId}`);

export const getQuizByCourse = (courseId) =>
  API.get(`/quiz/course/${courseId}`);

export const submitQuiz = (data) =>
  API.post("/quiz/submit", data);
