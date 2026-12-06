
import axios from "../axios";
import { useState, useEffect, useCallback, createContext } from "react";

const AppContext = createContext({
  data: [],
  setData: () => {},
  isError: "",
  cart: [],
  addToCart: () => {},
  removeFromCart: () => {},
  refreshData: async () => {},
  clearCart: () => {},
});

export const AppProvider = ({ children }) => {

  const [data, setData] = useState([]);
  const [isError, setIsError] = useState("");

  const [cart, setCart] = useState(() => {
    try {
      const savedCart = localStorage.getItem("cart");
      return savedCart ? JSON.parse(savedCart) : [];
    } catch {
      return [];
    }
  });

  // Fetch products from backend
  const refreshData = useCallback(async () => {
    try {
      const response = await axios.get("/products");
      const products = response.data;

      setData(products);
      setIsError("");

      // Synchronize existing cart quantities with actual stock
      setCart((currentCart) =>
          currentCart.flatMap((item) => {

            const latestProduct = products.find(
                (p) => Number(p.id) === Number(item.id)
            );

            if (!latestProduct) return [];

            const availableStock = Number(
                latestProduct.stockQuantity
            );

            const safeQuantity = Math.min(
                Number(item.quantity),
                availableStock
            );

            if (safeQuantity <= 0) return [];

            const { imageData, ...productWithoutImage } =
                latestProduct;

            return [{
              ...item,
              ...productWithoutImage,
              quantity: safeQuantity
            }];
          })
      );

    } catch (error) {
      console.error("Error fetching products:", error);
      setIsError(error.message);
    }
  }, []);

  // Add product to cart
  const addToCart = (product) => {

    const existingProduct = cart.find(
        (item) => Number(item.id) === Number(product.id)
    );

    const currentQuantity = existingProduct
        ? existingProduct.quantity
        : 0;

    const availableStock = Number(product.stockQuantity);

    // Check product availability
    if (!product.productAvailable || availableStock <= 0) {
      return false;
    }

    // Prevent adding beyond available stock
    if (currentQuantity >= availableStock) {
      return false;
    }

    let updatedCart;

    if (existingProduct) {

      updatedCart = cart.map((item) =>
          Number(item.id) === Number(product.id)
              ? {
                ...item,
                quantity: item.quantity + 1,
                stockQuantity: availableStock
              }
              : item
      );

    } else {

      const { imageData, ...productWithoutImage } = product;

      updatedCart = [
        ...cart,
        {
          ...productWithoutImage,
          quantity: 1,
          stockQuantity: availableStock
        }
      ];

    }

    setCart(updatedCart);

    return true;
  };
  // Remove product from cart
  const removeFromCart = (productId) => {
    setCart((currentCart) =>
        currentCart.filter(
            (item) => String(item.id) !== String(productId)
        )
    );
  };

  // Clear cart
  const clearCart = () => {
    setCart([]);
  };

  // Fetch products when provider mounts
  useEffect(() => {
    refreshData();
  }, [refreshData]);

  // Persist cart in localStorage
  useEffect(() => {
    localStorage.setItem("cart", JSON.stringify(cart));
  }, [cart]);

  return (
      <AppContext.Provider
          value={{
            data,
            setData,
            isError,
            cart,
            addToCart,
            removeFromCart,
            refreshData,
            clearCart
          }}
      >
        {children}
      </AppContext.Provider>
  );
};

export default AppContext;
