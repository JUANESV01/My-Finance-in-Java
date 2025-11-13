-- Estructura de la base (H2). La app la crea automáticamente al arrancar.
CREATE TABLE IF NOT EXISTS expenses (
  id IDENTITY PRIMARY KEY,
  descripcion VARCHAR(255) NOT NULL,
  valor DOUBLE NOT NULL,
  fecha DATE NOT NULL,
  categoria VARCHAR(100) NOT NULL,
  activo BOOLEAN NOT NULL DEFAULT TRUE
);
CREATE TABLE IF NOT EXISTS incomes (
  id IDENTITY PRIMARY KEY,
  descripcion VARCHAR(255) NOT NULL,
  valor DOUBLE NOT NULL,
  fecha DATE NOT NULL,
  categoria VARCHAR(100) NOT NULL,
  activo BOOLEAN NOT NULL DEFAULT TRUE
);
