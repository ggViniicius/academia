como rodar:

cd backend/api-gateway-academia/usuarios-service
mvn spring-boot:run

cd backend/api-gateway-academia/pagamentos-service
mvn spring-boot:run

cd backend/api-gateway-academia/api-gateway
mvn spring-boot:run

cd frontend/
npm start -- --host 0.0.0.0