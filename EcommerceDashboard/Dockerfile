# Use Nginx as the base image
FROM nginx:alpine

# Copy the built Angular Dashboard app to the Nginx serving directory
COPY dist/ecommerce-dashboard /usr/share/nginx/html

# Copy a custom Nginx configuration
COPY nginx.conf /etc/nginx/conf.d/default.conf

# Expose the necessary port
EXPOSE 80

# Start Nginx
CMD ["nginx", "-g", "daemon off;"]
