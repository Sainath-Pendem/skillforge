import React from "react";

const SearchHistory = () => {
  const history = JSON.parse(localStorage.getItem("searchHistory")) || [];

  return (
    <div>
      <h2>Search History</h2>
      <ul>
        {history.map((item, index) => (
          <li key={index}>{item}</li>
        ))}
      </ul>
    </div>
  );
};

export default SearchHistory;
