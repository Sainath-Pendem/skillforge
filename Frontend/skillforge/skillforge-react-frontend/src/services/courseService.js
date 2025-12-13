import API from "./api";

export const getAllCourses = () =>
  API.get("/courses");

export const getCourseById = (id) =>
  API.get(`/courses/${id}`);

export const createCourse = (data) =>
  API.post("/courses", data);

export const enrollCourse = (courseId) =>
  API.post(`/enroll/${courseId}`);
