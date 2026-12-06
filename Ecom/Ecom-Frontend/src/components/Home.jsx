
import React, { useContext, useEffect, useState } from "react";
import { Link } from "react-router-dom";
import AppContext from "../Context/Context";
import unplugged from "../assets/unplugged.png";
import { toast } from "react-toastify";

const Home = ({ selectedCategory }) => {

  // Get data and functions from Context
  const { data, isError, addToCart, cart } = useContext(AppContext);

  const [showToast, setShowToast] = useState(false);
  const [toastProduct, setToastProduct] = useState(null);

  // Automatically hide toast after 3 seconds
  useEffect(() => {

    if (!showToast) return;

    const toastTimer = setTimeout(() => {
      setShowToast(false);
    }, 3000);

    return () => clearTimeout(toastTimer);

  }, [showToast]);

  // Convert Base64 image data into a browser image URL
  const convertBase64ToDataURL = (imageData, mimeType = "image/jpeg") => {

    if (!imageData) {
      return unplugged;
    }

    if (
        imageData.startsWith("data:") ||
        imageData.startsWith("http")
    ) {
      return imageData;
    }

    return `data:${mimeType};base64,${imageData}`;
  };

  // Fallback when product image cannot load
  const handleImageError = (e) => {

    e.currentTarget.onerror = null;
    e.currentTarget.src = unplugged;

  };

  // Add product to cart with stock validation
  const handleAddToCart = (product) => {

    const added = addToCart(product);

    if (!added) {

      toast.info(
          "You've reached the available stock limit for this product."
      );

      return;
    }

    setToastProduct(product);
    setShowToast(true);

  };

  // Make sure products and cart are arrays
  const products = Array.isArray(data) ? data : [];
  const cartItems = Array.isArray(cart) ? cart : [];

  // Filter products based on selected category
  const filteredProducts = selectedCategory
      ? products.filter(
          (product) => product.category === selectedCategory
      )
      : products;

  // Error handling
  if (isError) {

    return (

        <div
            className="container d-flex justify-content-center align-items-center"
            style={{ height: "100vh" }}
        >

          <div className="text-center">

            <img
                src={unplugged}
                alt="Error"
                className="img-fluid"
                width="100"
            />

            <h4 className="mt-3">
              Something went wrong
            </h4>

            <p className="text-muted">
              Unable to load products. Please try again.
            </p>

          </div>

        </div>

    );

  }

  return (

      <>

        {/* Add to Cart Toast */}
        <div
            className="position-fixed top-0 end-0 p-3"
            style={{ zIndex: 1050 }}
        >

          <div
              className={`toast ${showToast ? "show" : "hide"}`}
              role="alert"
              aria-live="assertive"
              aria-atomic="true"
          >

            <div className="toast-header bg-success text-white">

              <strong className="me-auto">
                Added to Cart
              </strong>

              <button
                  type="button"
                  className="btn-close btn-close-white"
                  onClick={() => setShowToast(false)}
                  aria-label="Close"
              />

            </div>

            <div className="toast-body">

              {toastProduct && (

                  <div className="d-flex align-items-center">

                    <img
                        src={convertBase64ToDataURL(
                            toastProduct.imageData
                        )}
                        alt={toastProduct.name}
                        className="me-2 rounded"
                        width="40"
                        height="40"
                        onError={handleImageError}
                    />

                    <div>

                      <div className="fw-bold">
                        {toastProduct.name}
                      </div>

                      <small>
                        Successfully added to your cart!
                      </small>

                    </div>

                  </div>

              )}

            </div>

          </div>

        </div>

        {/* Product Listing */}
        <div className="container mt-5 pt-5">

          <div className="row row-cols-1 row-cols-sm-2 row-cols-md-3 row-cols-lg-4 g-4">

            {filteredProducts.length === 0 ? (

                <div className="col-12 text-center my-5">

                  <h4>No Products Available</h4>

                  <p className="text-muted">
                    Try searching with a different keyword.
                  </p>

                </div>

            ) : (

                filteredProducts.map((product) => {

                  const {
                    id,
                    brand,
                    name,
                    price,
                    productAvailable,
                    imageData,
                    stockQuantity
                  } = product;

                  // Quantity of this product already in cart
                  const cartQuantity =
                      cartItems.find(
                          (item) =>
                              Number(item.id) === Number(id)
                      )?.quantity || 0;

                  // Remaining available stock
                  const availableStock = Number(stockQuantity) || 0;

                  const remainingStock = Math.max(
                      0,
                      availableStock - Number(cartQuantity)
                  );

                  // Button state
                  const isOutOfStock =
                      !productAvailable || availableStock <= 0;

                  const stockLimitReached =
                      !isOutOfStock && remainingStock <= 0;

                  return (

                      <div className="col" key={id}>

                        <div
                            className={`card h-100 shadow-sm ${
                                !productAvailable ? "bg-light" : ""
                            }`}
                        >

                          {/* Product Details Link */}
                          <Link
                              to={`/product/${id}`}
                              className="text-decoration-none text-dark"
                          >

                            <img
                                src={convertBase64ToDataURL(imageData)}
                                alt={name}
                                className="card-img-top p-2"
                                style={{
                                  height: "150px",
                                  objectFit: "cover"
                                }}
                                onError={handleImageError}
                            />

                            <div className="card-body">

                              <h5 className="card-title">
                                {name?.toUpperCase()}
                              </h5>

                              <p className="card-text text-muted fst-italic">
                                ~ {brand}
                              </p>

                              <hr />

                              <h5 className="mb-2 fw-bold">
                                <i className="bi bi-currency-rupee"></i>
                                {price}
                              </h5>

                            </div>

                          </Link>

                          {/* Stock Information */}
                          <div className="px-3">

                            <small className="text-muted">
                              Available stock: {availableStock}
                            </small>

                            {cartQuantity > 0 && (

                                <small className="d-block text-primary">
                                  In cart: {cartQuantity}
                                </small>

                            )}

                            {availableStock > 0 && (

                                <small className="d-block text-success">
                                  Remaining: {remainingStock}
                                </small>

                            )}

                          </div>

                          {/* Add to Cart Button */}
                          <div className="px-3 pb-3 mt-auto">

                            <button
                                className="btn btn-primary w-100"
                                onClick={() => handleAddToCart(product)}
                                disabled={
                                    isOutOfStock ||
                                    stockLimitReached
                                }
                            >

                              {isOutOfStock
                                  ? "Out of Stock"
                                  : stockLimitReached
                                      ? "Stock Limit Reached"
                                      : "Add to Cart"}

                            </button>

                          </div>

                        </div>

                      </div>

                  );

                })

            )}

          </div>

        </div>

      </>

  );

};

export default Home;
