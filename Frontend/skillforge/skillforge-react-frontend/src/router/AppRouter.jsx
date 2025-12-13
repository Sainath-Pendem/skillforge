import React from "react";
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";

import Login from "../components/Login";
import Courses from "../components/Courses";
import CourseDetails from "../components/CourseDetails";
import Learning from "../components/Learning";
import Quiz from "../components/Quiz";
import Educate from "../components/Educate";

import ProtectedRoute from "./ProtectedRoute";

const AppRouter = () => {
  return (
    <Router>
      <Routes>

        {/* Public */}
        <Route path="/" element={<Login />} />

        {/* Student Routes */}
        <Route
          path="/courses"
          element={
            <ProtectedRoute role="STUDENT">
              <Courses />
            </ProtectedRoute>
          }
        />

        <Route
          path="/course/:id"
          element={
            <ProtectedRoute role="STUDENT">
              <CourseDetails />
            </ProtectedRoute>
          }
        />

        <Route
          path="/learning/:courseId"
          element={
            <ProtectedRoute role="STUDENT">
              <Learning />
            </ProtectedRoute>
          }
        />

        <Route
          path="/quiz/:courseId"
          element={
            <ProtectedRoute role="STUDENT">
              <Quiz />
            </ProtectedRoute>
          }
        />

        {/* Instructor Routes */}
        <Route
          path="/educate"
          element={
            <ProtectedRoute role="INSTRUCTOR">
              <Educate />
            </ProtectedRoute>
          }
        />

      </Routes>
    </Router>
  );
};

export default AppRouter;
