

# ---------- Build Stage ----------
FROM node:20 AS build
WORKDIR /app/frontend

COPY hrms-frontend/package.json frontend/package-lock.json* ./
RUN npm install

COPY frontend/ .
RUN npm run build --configuration production

# ---------- Nginx Stage ----------
FROM nginx:1.25
COPY --from=build /app/hrms-frontend/dist/hrms-frontend /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]

