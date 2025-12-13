import React from "react";
import { Link } from "react-router-dom";

const InstructorNavbar = () => (
  <nav>
    <Link to="/educate">Educate</Link>
    <Link to="/courses">My Courses</Link>
  </nav>
);

export default InstructorNavbar;
