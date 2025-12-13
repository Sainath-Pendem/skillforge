import React from "react";
import { Link } from "react-router-dom";

const StudentNavbar = () => (
  <nav>
    <Link to="/courses">Courses</Link>
    <Link to="/learning">Learning</Link>
    <Link to="/quiz">Quiz</Link>
  </nav>
);

export default StudentNavbar;
