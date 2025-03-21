# Step 1: Use Nginx to serve the pre-built Angular frontend (SSR optional)
FROM nginx:alpine

# Set working directory to Nginx's root directory
WORKDIR /usr/share/nginx/html

# Copy pre-built Angular app from local dist folder
COPY ECommerceFrontend/dist/ecommerce-frontend/ ./

# Copy custom Nginx config for Angular routing
COPY ECommerceFrontend/nginx.config /etc/nginx/nginx.conf

# Expose port 80 for web traffic
EXPOSE 80

# Start Nginx in foreground
CMD ["nginx", "-g", "daemon off;"]
