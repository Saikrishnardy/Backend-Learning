
import React, { useState, useEffect, useContext } from "react";
import { useNavigate, useParams } from "react-router-dom";
import axios from "../axios";
import { toast } from "react-toastify";
import AppContext from "../Context/Context";
import unplugged from "../assets/unplugged.png";

const UpdateProduct = () => {

  const { id } = useParams();
  const navigate = useNavigate();

  const { refreshData } = useContext(AppContext);

  const [product, setProduct] = useState({
    name: "",
    description: "",
    brand: "",
    price: "",
    category: "",
    releaseDate: "",
    productAvailable: false,
    stockQuantity: ""
  });

  const [newImage, setNewImage] = useState(null);
  const [newImagePreview, setNewImagePreview] = useState("");

  const [loading, setLoading] = useState(false);
  const [fetching, setFetching] = useState(true);
  const [validated, setValidated] = useState(false);
  const [imageFailed, setImageFailed] = useState(false);

  // Fetch existing product details
  useEffect(() => {

    let cancelled = false;

    const fetchProduct = async () => {

      try {

        const response = await axios.get(`/product/${id}`);

        if (cancelled) return;

        const existingProduct = response.data;

        setProduct({
          name: existingProduct.name ?? "",
          description: existingProduct.description ?? "",
          brand: existingProduct.brand ?? "",
          price: existingProduct.price ?? "",
          category: existingProduct.category ?? "",
          releaseDate: existingProduct.releaseDate
              ? existingProduct.releaseDate.slice(0, 10)
              : "",
          productAvailable: existingProduct.productAvailable ?? false,
          stockQuantity: existingProduct.stockQuantity ?? 0
        });

      } catch (error) {

        if (!cancelled) {
          console.error("Error fetching product:", error);
          toast.error("Unable to load product details.");
        }

      } finally {

        if (!cancelled) {
          setFetching(false);
        }

      }
    };

    fetchProduct();

    return () => {
      cancelled = true;
    };

  }, [id]);

  // Preview selected replacement image
  useEffect(() => {

    if (!newImage) {
      setNewImagePreview("");
      return;
    }

    const previewUrl = URL.createObjectURL(newImage);

    setNewImagePreview(previewUrl);

    return () => {
      URL.revokeObjectURL(previewUrl);
    };

  }, [newImage]);

  // Handle text, number, date and select inputs
  const handleChange = (e) => {

    const { name, value } = e.target;

    setProduct((previous) => ({
      ...previous,
      [name]: value
    }));

  };

  // Handle availability checkbox
  const handleAvailabilityChange = (e) => {

    setProduct((previous) => ({
      ...previous,
      productAvailable: e.target.checked
    }));

  };

  // Handle replacement image
  const handleImageChange = (e) => {

    const file = e.target.files?.[0];

    if (!file) return;

    const validTypes = ["image/jpeg", "image/png"];

    if (!validTypes.includes(file.type)) {
      toast.error("Please select a JPEG or PNG image.");
      e.target.value = "";
      return;
    }

    if (file.size > 5 * 1024 * 1024) {
      toast.error("Image size must be less than 5MB.");
      e.target.value = "";
      return;
    }

    setNewImage(file);
    setImageFailed(false);

  };

  // Submit updated product
  const handleSubmit = async (e) => {

    e.preventDefault();

    const form = e.currentTarget;

    setValidated(true);

    if (!form.checkValidity()) {
      e.stopPropagation();
      return;
    }

    setLoading(true);

    try {

      const formData = new FormData();

      const updatedProduct = {
        ...product,
        price: product.price,
        stockQuantity: Number(product.stockQuantity)
      };

      // Product JSON part
      formData.append(
          "product",
          new Blob(
              [JSON.stringify(updatedProduct)],
              { type: "application/json" }
          )
      );

      // Send image only when the user selects a replacement
      if (newImage) {
        formData.append("imageFile", newImage);
      }

      // PUT request to Spring Boot
      await axios.put(`/product/${id}`, formData);

      toast.success("Product updated successfully!");

      // Refresh shared product list
      await refreshData();

      // Open updated product details
      navigate(`/product/${id}`);

    } catch (error) {

      console.error("Error updating product:", error);

      const message =
          typeof error.response?.data === "string"
              ? error.response.data
              : "Failed to update product. Please try again.";

      toast.error(message);

    } finally {

      setLoading(false);

    }

  };

  // Loading screen
  if (fetching) {

    return (
        <div className="container mt-5 pt-5">
          <div
              className="d-flex justify-content-center align-items-center"
              style={{ height: "300px" }}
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

  return (

      <div className="container mt-5 pt-5">

        <div className="row justify-content-center">

          <div className="col-md-10">

            <div className="card shadow">

              <div className="card-body">

                <h2 className="text-center mb-4">
                  Update Product
                </h2>

                <form
                    className="row g-3"
                    noValidate
                    onSubmit={handleSubmit}
                >

                  {/* Product Name */}
                  <div className="col-md-6">

                    <label htmlFor="name" className="form-label fw-bold">
                      Name
                    </label>

                    <input
                        type="text"
                        className="form-control"
                        name="name"
                        id="name"
                        value={product.name}
                        onChange={handleChange}
                        required
                    />

                    {validated && !product.name.trim() && (
                        <div className="text-danger">
                          Product name is required.
                        </div>
                    )}

                  </div>

                  {/* Brand */}
                  <div className="col-md-6">

                    <label htmlFor="brand" className="form-label fw-bold">
                      Brand
                    </label>

                    <input
                        type="text"
                        className="form-control"
                        name="brand"
                        id="brand"
                        value={product.brand}
                        onChange={handleChange}
                        required
                    />

                    {validated && !product.brand.trim() && (
                        <div className="text-danger">
                          Brand is required.
                        </div>
                    )}

                  </div>

                  {/* Description */}
                  <div className="col-12">

                    <label htmlFor="description" className="form-label fw-bold">
                      Description
                    </label>

                    <textarea
                        className="form-control"
                        name="description"
                        id="description"
                        rows="3"
                        value={product.description}
                        onChange={handleChange}
                        required
                    />

                    {validated && !product.description.trim() && (
                        <div className="text-danger">
                          Description is required.
                        </div>
                    )}

                  </div>

                  {/* Price */}
                  <div className="col-md-4">

                    <label htmlFor="price" className="form-label fw-bold">
                      Price
                    </label>

                    <div className="input-group">

                                        <span className="input-group-text">
                                            ₹
                                        </span>

                      <input
                          type="number"
                          className="form-control"
                          name="price"
                          id="price"
                          value={product.price}
                          onChange={handleChange}
                          min="0.01"
                          step="0.01"
                          required
                      />

                    </div>

                  </div>

                  {/* Category */}
                  <div className="col-md-4">

                    <label htmlFor="category" className="form-label fw-bold">
                      Category
                    </label>

                    <select
                        className="form-select"
                        name="category"
                        id="category"
                        value={product.category}
                        onChange={handleChange}
                        required
                    >

                      <option value="">
                        Select category
                      </option>

                      <option value="Laptop">Laptop</option>
                      <option value="Headphone">Headphone</option>
                      <option value="Mobile">Mobile</option>
                      <option value="Electronics">Electronics</option>
                      <option value="Toys">Toys</option>
                      <option value="Fashion">Fashion</option>

                    </select>

                  </div>

                  {/* Stock Quantity */}
                  <div className="col-md-4">

                    <label htmlFor="stockQuantity" className="form-label fw-bold">
                      Stock Quantity
                    </label>

                    <input
                        type="number"
                        className="form-control"
                        name="stockQuantity"
                        id="stockQuantity"
                        value={product.stockQuantity}
                        onChange={handleChange}
                        min="0"
                        step="1"
                        required
                    />

                  </div>

                  {/* Release Date */}
                  <div className="col-md-6">

                    <label htmlFor="releaseDate" className="form-label fw-bold">
                      Release Date
                    </label>

                    <input
                        type="date"
                        className="form-control"
                        name="releaseDate"
                        id="releaseDate"
                        value={product.releaseDate}
                        onChange={handleChange}
                        required
                    />

                  </div>

                  {/* Product Image */}
                  <div className="col-md-6">

                    <label htmlFor="imageFile" className="form-label fw-bold">
                      Product Image
                    </label>

                    <div className="mb-2">

                      <img
                          src={
                            imageFailed
                                ? unplugged
                                : newImagePreview ||
                                `${axios.defaults.baseURL}/product/${id}/image`
                          }
                          alt={product.name}
                          className="img-fluid rounded"
                          style={{
                            height: "150px",
                            width: "180px",
                            objectFit: "contain"
                          }}
                          onError={() => setImageFailed(true)}
                      />

                    </div>

                    <input
                        className="form-control"
                        type="file"
                        name="imageFile"
                        id="imageFile"
                        onChange={handleImageChange}
                        accept="image/png,image/jpeg"
                    />

                    <div className="form-text">
                      Select a new image to replace the existing image.
                      Leave empty to keep the current image.
                    </div>

                  </div>

                  {/* Availability */}
                  <div className="col-12">

                    <div className="form-check">

                      <input
                          className="form-check-input"
                          type="checkbox"
                          name="productAvailable"
                          id="productAvailable"
                          checked={product.productAvailable}
                          onChange={handleAvailabilityChange}
                      />

                      <label
                          className="form-check-label"
                          htmlFor="productAvailable"
                      >
                        Product Available
                      </label>

                    </div>

                  </div>

                  {/* Buttons */}
                  <div className="col-12 mt-4">

                    <button
                        type="submit"
                        className="btn btn-primary"
                        disabled={loading}
                    >

                      {loading ? (
                          <>
                                                <span
                                                    className="spinner-border spinner-border-sm me-2"
                                                    role="status"
                                                />
                            Updating...
                          </>
                      ) : (
                          "Update Product"
                      )}

                    </button>

                    <button
                        type="button"
                        className="btn btn-outline-secondary ms-2"
                        disabled={loading}
                        onClick={() => navigate("/")}
                    >
                      Cancel
                    </button>

                  </div>

                </form>

              </div>

            </div>

          </div>

        </div>

      </div>

  );

};

export default UpdateProduct;
