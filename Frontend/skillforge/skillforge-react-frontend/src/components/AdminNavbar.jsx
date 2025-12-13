import React from "react";
import { Link } from "react-router-dom";

const AdminNavbar = () => (
  <nav>
    <Link to="/courses">Courses</Link>
    <Link to="/users">Users</Link>
  </nav>
);

export default AdminNavbar;
