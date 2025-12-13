import React, { useEffect, useState } from "react";
import axios from "axios";

const Quiz = () => {
  const [questions, setQuestions] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/api/quiz")
      .then(res => setQuestions(res.data));
  }, []);

  return (
    <div>
      <h2>Quiz</h2>
      {questions.map((q, i) => (
        <div key={i}>
          <p>{q.question}</p>
        </div>
      ))}
    </div>
  );
};

export default Quiz;
