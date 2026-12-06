
import React, { useContext, useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import AppContext from "../Context/Context";
import axios from "../axios";
import { toast } from "react-toastify";
import unplugged from "../assets/unplugged.png";

const Product = () => {

  const { id } = useParams();
  const navigate = useNavigate();

  const {
    addToCart,
    removeFromCart,
    cart,
    refreshData
  } = useContext(AppContext);

  const [product, setProduct] = useState(null);
  const [imageUrl, setImageUrl] = useState("");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  // Fetch product details and image
  useEffect(() => {

    let cancelled = false;
    let createdImageUrl = null;

    const fetchProduct = async () => {

      setLoading(true);
      setError("");
      setProduct(null);
      setImageUrl("");

      try {

        // Fetch product details
        const response = await axios.get(`/product/${id}`);

        if (cancelled) return;

        const productData = response.data;

        setProduct(productData);

        // Fetch product image separately
        if (productData.imageName) {

          try {

            const imageResponse = await axios.get(
                `/product/${id}/image`,
                {
                  responseType: "blob"
                }
            );

            const objectUrl = URL.createObjectURL(
                imageResponse.data
            );

            if (cancelled) {
              URL.revokeObjectURL(objectUrl);
            } else {
              createdImageUrl = objectUrl;
              setImageUrl(objectUrl);
            }

          } catch (imageError) {

            console.error(
                "Error fetching product image:",
                imageError
            );

          }

        }

      } catch (error) {

        console.error("Error fetching product:", error);

        if (!cancelled) {
          setError("Unable to load product details.");
        }

      } finally {

        if (!cancelled) {
          setLoading(false);
        }

      }

    };

    fetchProduct();

    // Cleanup image URL when component unmounts or ID changes
    return () => {

      cancelled = true;

      if (createdImageUrl) {
        URL.revokeObjectURL(createdImageUrl);
      }

    };

  }, [id]);

  // Handle broken product image
  const handleImageError = (e) => {

    e.currentTarget.onerror = null;
    e.currentTarget.src = unplugged;

  };

  // Calculate quantity already in cart
  const cartItem = cart.find(
      (item) => Number(item.id) === Number(id)
  );

  const cartQuantity = Number(cartItem?.quantity || 0);

  // Calculate remaining stock
  const stockQuantity = Number(product?.stockQuantity || 0);

  const remainingStock = Math.max(
      0,
      stockQuantity - cartQuantity
  );

  // Determine product availability
  const isOutOfStock = stockQuantity <= 0;

  const isUnavailable = !product?.productAvailable;

  const stockLimitReached =
      !isOutOfStock &&
      !isUnavailable &&
      remainingStock <= 0;

  // Add product to cart
  const handleAddToCart = () => {

    const added = addToCart(product);

    if (!added) {

      toast.info(
          "You've reached the available stock limit for this product."
      );

      return;
    }

    toast.success("Product added to cart!");

  };

  // Navigate to update page
  const handleEditClick = () => {

    navigate(`/product/update/${id}`);

  };

  // Delete product
  const deleteProduct = async () => {

    const confirmed = window.confirm(
        "Are you sure you want to delete this product?"
    );

    if (!confirmed) return;

    try {

      await axios.delete(`/product/${id}`);

      // Remove deleted product from cart
      removeFromCart(Number(id));

      // Refresh shared product data
      await refreshData();

      toast.success("Product deleted successfully");

      navigate("/");

    } catch (error) {

      console.error("Error deleting product:", error);

      toast.error("Failed to delete product. Please try again.");

    }

  };

  // Loading screen
  if (loading) {

    return (

        <div className="container mt-5 pt-5">

          <div
              className="d-flex justify-content-center align-items-center"
              style={{ height: "400px" }}
          >

            <div className="spinner-border text-primary" role="status">

                        <span className="visually-hidden">
                            Loading...
                        </span>

            </div>

          </div>

        </div>

    );

  }

  // Error screen
  if (error || !product) {

    return (

        <div className="container mt-5 pt-5 text-center">

          <img
              src={unplugged}
              alt="Product unavailable"
              width="100"
          />

          <h4 className="mt-3">
            {error || "Product not found"}
          </h4>

          <button
              className="btn btn-primary mt-3"
              onClick={() => navigate("/")}
          >
            Back to Home
          </button>

        </div>

    );

  }

  // Format release date
  const formattedDate = product.releaseDate
      ? new Date(
          `${product.releaseDate}T00:00:00`
      ).toLocaleDateString("en-IN")
      : "Not specified";

  return (

      <div className="container mt-5 pt-5">

        <div className="row">

          {/* Product Image */}
          <div className="col-md-6 mb-4">

            <div className="card border-0">

              <img
                  src={imageUrl || unplugged}
                  alt={product.name}
                  className="card-img-top img-fluid"
                  style={{
                    maxHeight: "500px",
                    objectFit: "contain"
                  }}
                  onError={handleImageError}
              />

            </div>

          </div>

          {/* Product Details */}
          <div className="col-md-6">

            {/* Category and Release Date */}
            <div className="d-flex justify-content-between align-items-center mb-2">

                        <span className="badge bg-secondary">
                            {product.category}
                        </span>

              <small className="text-muted">
                Listed: {formattedDate}
              </small>

            </div>

            {/* Product Name */}
            <h2 className="text-capitalize mb-1">
              {product.name}
            </h2>

            {/* Brand */}
            <p className="text-muted fst-italic mb-4">
              ~ {product.brand}
            </p>

            {/* Description */}
            <div className="mb-4">

              <h5 className="mb-2">
                Product Description:
              </h5>

              <p>
                {product.description}
              </p>

            </div>

            {/* Price */}
            <h3 className="fw-bold mb-3">
              ₹ {product.price}
            </h3>

            {/* Add to Cart */}
            <div className="d-grid gap-2 mb-3">

              <button
                  className="btn btn-primary btn-lg"
                  onClick={handleAddToCart}
                  disabled={
                      isOutOfStock ||
                      isUnavailable ||
                      stockLimitReached
                  }
              >

                {isOutOfStock
                    ? "Out of Stock"
                    : isUnavailable
                        ? "Currently Unavailable"
                        : stockLimitReached
                            ? "Stock Limit Reached"
                            : "Add to Cart"}

              </button>

            </div>

            {/* Stock Information */}
            <div className="mb-4">

              <p className="mb-2">

                            <span className="me-2">
                                Total Stock:
                            </span>

                <span className="fw-bold">
                                {stockQuantity}
                            </span>

              </p>

              <p className="mb-2">

                            <span className="me-2">
                                Quantity in Cart:
                            </span>

                <span className="fw-bold text-primary">
                                {cartQuantity}
                            </span>

              </p>

              <p className="mb-0">

                            <span className="me-2">
                                Remaining Stock:
                            </span>

                <span className={`fw-bold ${
                    remainingStock > 0
                        ? "text-success"
                        : "text-danger"
                }`}>
                                {remainingStock}
                            </span>

              </p>

            </div>

            {/* Update and Delete */}
            <div className="d-flex gap-2">

              <button
                  className="btn btn-outline-primary"
                  type="button"
                  onClick={handleEditClick}
              >

                <i className="bi bi-pencil me-1"></i>
                Update

              </button>

              <button
                  className="btn btn-outline-danger"
                  type="button"
                  onClick={deleteProduct}
              >

                <i className="bi bi-trash me-1"></i>
                Delete

              </button>

            </div>

          </div>

        </div>

      </div>

  );

};

export default Product;
