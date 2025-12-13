import React, { useEffect, useState } from "react";
import axios from "axios";

const Learning = () => {
  const [content, setContent] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/api/subcontent")
      .then(res => setContent(res.data));
  }, []);

  return (
    <div>
      <h2>Learning Dashboard</h2>
      {content.map(item => (
        <div key={item.sId}>
          <h4>{item.s_title}</h4>
        </div>
      ))}
    </div>
  );
};

export default Learning;
