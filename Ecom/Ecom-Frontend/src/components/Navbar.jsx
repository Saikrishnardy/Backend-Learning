
import React, {
  useEffect,
  useRef,
  useState,
  useContext
} from "react";

import { Link, useLocation, useNavigate } from "react-router-dom";
import axios from "../axios";
import AppContext from "../Context/Context";

const Navbar = ({ onSelectCategory }) => {

  // Context
  const { setData, refreshData } = useContext(AppContext);

  // Theme
  const getInitialTheme = () => {
    const storedTheme = localStorage.getItem("theme");
    return storedTheme || "light-theme";
  };

  const [theme, setTheme] = useState(getInitialTheme());

  // Search
  const [input, setInput] = useState("");
  const [isLoading, setIsLoading] = useState(false);

  // Category
  const [selectedCategory, setSelectedCategory] = useState("");

  // Responsive Navbar
  const [isNavCollapsed, setIsNavCollapsed] = useState(true);

  const navbarRef = useRef(null);

  // Search request management
  const hasActiveSearch = useRef(false);
  const searchRequestId = useRef(0);

  const navigate = useNavigate();
  const location = useLocation();

  // Available categories
  const categories = [
    "Laptop",
    "Headphone",
    "Mobile",
    "Electronics",
    "Toys",
    "Fashion"
  ];

  // Handle search input
  const handleInputChange = (value) => {

    setInput(value);

    const keyword = value.trim();

    // When search starts, remove category filtering
    if (keyword.length >= 3) {

      setSelectedCategory("");

      if (onSelectCategory) {
        onSelectCategory("");
      }

      // Show search results on Home page
      if (location.pathname !== "/") {
        navigate("/");
      }
    }

    // Return to Home when clearing an active search
    if (
        keyword.length < 3 &&
        hasActiveSearch.current &&
        location.pathname !== "/"
    ) {
      navigate("/");
    }
  };

  // Live search with debounce
  useEffect(() => {

    const keyword = input.trim();

    // Restore all products when search has fewer than 3 characters
    if (keyword.length < 3) {

      searchRequestId.current++;

      if (hasActiveSearch.current) {

        hasActiveSearch.current = false;

        setIsLoading(false);

        refreshData();
      }

      return;
    }

    hasActiveSearch.current = true;

    // Unique ID for each search request
    const requestId = ++searchRequestId.current;

    const controller = new AbortController();

    // Wait until the user stops typing
    const timer = setTimeout(async () => {

      setIsLoading(true);

      try {

        const response = await axios.get("/products/search", {
          params: {
            keyword: keyword
          },
          signal: controller.signal
        });

        // Update products only if this is the latest request
        if (searchRequestId.current === requestId) {

          setData(response.data);

        }

      } catch (error) {

        if (error.code !== "ERR_CANCELED") {

          console.error("Search error:", error);

        }

      } finally {

        if (searchRequestId.current === requestId) {

          setIsLoading(false);

        }
      }

    }, 350);

    // Cancel previous search when input changes
    return () => {

      clearTimeout(timer);

      controller.abort();

    };

  }, [input, setData, refreshData]);

  // Handle category selection
  const handleCategorySelect = (category) => {

    setSelectedCategory(category);

    // Clear search when selecting a category
    setInput("");

    if (onSelectCategory) {
      onSelectCategory(category);
    }

    setIsNavCollapsed(true);
  };

  // Toggle theme
  const toggleTheme = () => {

    const newTheme =
        theme === "dark-theme"
            ? "light-theme"
            : "dark-theme";

    setTheme(newTheme);

    localStorage.setItem("theme", newTheme);
  };

  // Apply theme
  useEffect(() => {

    document.body.className = theme;

  }, [theme]);

  // Toggle mobile navbar
  const handleNavbarToggle = () => {

    setIsNavCollapsed((previous) => !previous);

  };

  // Close navbar after clicking a link
  const handleLinkClick = () => {

    setIsNavCollapsed(true);

  };

  // Close navbar when clicking outside
  useEffect(() => {

    const handleClickOutside = (event) => {

      if (
          navbarRef.current &&
          !navbarRef.current.contains(event.target)
      ) {
        setIsNavCollapsed(true);
      }

    };

    document.addEventListener("mousedown", handleClickOutside);

    return () => {

      document.removeEventListener(
          "mousedown",
          handleClickOutside
      );

    };

  }, []);

  return (

      <nav
          className="navbar navbar-expand-lg fixed-top bg-white shadow-sm"
          ref={navbarRef}
      >

        <div className="container-fluid">

          {/* Brand */}
          <a
              className="navbar-brand"
              href="https://telusko.com/"
          >
            Telusko
          </a>

          {/* Mobile Navbar Toggle */}
          <button
              className="navbar-toggler"
              type="button"
              onClick={handleNavbarToggle}
              aria-controls="navbarSupportedContent"
              aria-expanded={!isNavCollapsed}
              aria-label="Toggle navigation"
          >
            <span className="navbar-toggler-icon"></span>
          </button>

          <div
              className={`${
                  isNavCollapsed ? "collapse" : ""
              } navbar-collapse`}
              id="navbarSupportedContent"
          >

            {/* Navigation Links */}
            <ul className="navbar-nav me-auto mb-2 mb-lg-0">

              <li className="nav-item">

                <Link
                    className="nav-link active"
                    to="/"
                    onClick={handleLinkClick}
                >
                  Home
                </Link>

              </li>

              <li className="nav-item">

                <Link
                    className="nav-link"
                    to="/add_product"
                    onClick={handleLinkClick}
                >
                  Add Product
                </Link>

              </li>

              <li className="nav-item">

                <Link
                    className="nav-link"
                    to="/orders"
                    onClick={handleLinkClick}
                >
                  Orders
                </Link>

              </li>

              {/* Category Dropdown */}
              <li className="nav-item dropdown">

                <button
                    className="nav-link dropdown-toggle"
                    type="button"
                    data-bs-toggle="dropdown"
                    aria-expanded="false"
                >
                  Categories
                </button>

                <ul className="dropdown-menu">

                  <li>
                    <button
                        className="dropdown-item"
                        onClick={() =>
                            handleCategorySelect("")
                        }
                    >
                      All Products
                    </button>
                  </li>

                  {categories.map((category) => (

                      <li key={category}>

                        <button
                            className={`dropdown-item ${
                                selectedCategory === category
                                    ? "active"
                                    : ""
                            }`}
                            onClick={() =>
                                handleCategorySelect(category)
                            }
                        >
                          {category}
                        </button>

                      </li>

                  ))}

                </ul>

              </li>

            </ul>

            {/* Right Side Navbar */}
            <div className="d-flex align-items-center">

              {/* Cart */}
              <Link
                  to="/cart"
                  className="nav-link text-dark me-3"
                  onClick={handleLinkClick}
              >
                <i className="bi bi-cart me-1"></i>
                Cart
              </Link>

              {/* Live Search */}
              <form
                  className="d-flex align-items-center"
                  role="search"
                  id="searchForm"
                  onSubmit={(e) => e.preventDefault()}
              >

                <input
                    className="form-control me-2"
                    type="search"
                    placeholder="Search products..."
                    aria-label="Search products"
                    value={input}
                    onChange={(e) =>
                        handleInputChange(e.target.value)
                    }
                />

                {isLoading && (

                    <span
                        className="spinner-border spinner-border-sm text-primary"
                        role="status"
                    >
                                    <span className="visually-hidden">
                                        Searching...
                                    </span>
                                </span>

                )}

              </form>

              {/* Theme Toggle */}
              <button
                  className="theme-btn"
                  type="button"
                  onClick={toggleTheme}
                  title="Toggle theme"
              >
                <i
                    className={
                      theme === "dark-theme"
                          ? "bi bi-sun"
                          : "bi bi-moon"
                    }
                ></i>
              </button>

            </div>

          </div>

        </div>

      </nav>

  );
};

export default Navbar;
