DROP DATABASE IF EXISTS sistemaenvios;
CREATE DATABASE sistemaenvios CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE sistemaenvios;

-- Catálogo de tipos
CREATE TABLE tipo_envio (
                            id_tipo      INT          NOT NULL,
                            descripcion  VARCHAR(30)  NOT NULL,
                            CONSTRAINT pk_tipo_envio PRIMARY KEY (id_tipo),
                            CONSTRAINT uq_tipo_envio_descripcion UNIQUE (descripcion)
);

-- Registros.
-- regionDestino, tiposervicio se usan solo para Interior;
-- paisDestino, modoenvio se usa solo para Exterior.
CREATE TABLE envio (
                       codigo                   VARCHAR(8)    NOT NULL,
                       id_tipo                  INT           NOT NULL,
                       destinatario             VARCHAR(50)   NOT NULL,
                       estado                   VARCHAR(15)   NOT NULL,
                       peso                     DECIMAL(6,2)  NOT NULL,
                       regionDestino            VARCHAR(40)   NULL,
                       tipoServicio             BOOLEAN       NULL,
                       paisDestino              VARCHAR(40)   NULL,
                       modoEnvio                BOOLEAN       NULL,
                       CONSTRAINT pk_envio PRIMARY KEY (codigo),
                       CONSTRAINT fk_envio_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_envio (id_tipo),
                       CONSTRAINT ck_envio_peso CHECK (peso BETWEEN 0 AND 500),
                       CONSTRAINT ck_envio_estado CHECK (estado IN ('Registrado','En preparación','Enviado', 'Entregado'))
);

-- Datos iniciales
INSERT INTO tipo_envio (id_tipo, descripcion) VALUES (1, 'Nacional');
INSERT INTO tipo_envio (id_tipo, descripcion) VALUES (2, 'Internacional');