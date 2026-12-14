-- Esquema mínimo inferido das consultas SQL do código. Ajuste se o seu banco for diferente.
CREATE TABLE IF NOT EXISTS usuarios (
    id      SERIAL PRIMARY KEY,
    usuario TEXT NOT NULL UNIQUE,
    email   TEXT NOT NULL UNIQUE,
    senha   TEXT NOT NULL            -- hash BCrypt
);

CREATE TABLE IF NOT EXISTS mesas_por_usuario (
    id          SERIAL PRIMARY KEY,
    mestre_mesa INTEGER NOT NULL REFERENCES usuarios(id),
    mesa_nome   TEXT NOT NULL
);
