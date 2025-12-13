import React, { useEffect, useState } from "react";
import axios from "axios";

const Courses = () => {
  const [courses, setCourses] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/api/courses")
      .then(res => setCourses(res.data));
  }, []);

  return (
    <div className="courses-page">
      <h2>Available Courses</h2>
      <div className="course-grid">
        {courses.map(course => (
          <div className="course-card" key={course.cId}>
            <h3>{course.title}</h3>
            <p>{course.description}</p>
            <button>View</button>
          </div>
        ))}
      </div>
    </div>
  );
};

export default Courses;
