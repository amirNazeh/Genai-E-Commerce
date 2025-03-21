# Use Nginx as the base image
FROM nginx:alpine

# Create folder if needed
RUN mkdir -p /usr/share/nginx/html/dashboard

# ✅ Copy Angular build to /dashboard
COPY dist/ecommerce-dashboard/ /usr/share/nginx/html/dashboard/

# Copy Nginx config
COPY nginx.conf /etc/nginx/conf.d/default.conf

EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]
