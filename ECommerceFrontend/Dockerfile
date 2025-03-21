# Step 1: Use Nginx to serve the pre-built Angular frontend (SSR optional)
FROM nginx:alpine

# Set working directory to Nginx's root directory
WORKDIR /usr/share/nginx/html

COPY dist/ECommerceFrontend/browser ./

# Copy custom Nginx config for Angular routing
COPY nginx.conf /etc/nginx/conf.d/default.conf


# Expose port 80 for web traffic
EXPOSE 80

# Start Nginx in foreground
CMD ["nginx", "-g", "daemon off;"]
