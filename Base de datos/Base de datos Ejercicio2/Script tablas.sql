CREATE TABLE usuarios (
	id_usuarios INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	nombre_usuario VARCHAR(30) NOT NULL UNIQUE,
	nombre VARCHAR(50) NOT NULL,
	apellidos VARCHAR(100) NOT NULL,
	telefono  VARCHAR(15) CHECK (telefono ~ '^\+?[0-9]+$'),
	email VARCHAR(100) NOT NULL,
	notificaciones BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE colecciones (
	cod_coleccion INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	nombre VARCHAR(100) NOT NULL
);

CREATE TABLE historiadores (
	id_historiador INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	nombre VARCHAR(100) NOT NULL
);

CREATE TABLE monumentos (
	id_monumento INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	nombre VARCHAR(150) NOT NULL,
	fecha_construccion SMALLINT,
	estilo VARCHAR(50),
	id_conjunto INTEGER,
		CONSTRAINT fk_monumentos_monumentos
			FOREIGN KEY (id_conjunto) REFERENCES monumentos
				ON DELETE CASCADE
)



CREATE TABLE identificaciones (
	id_usuarios INTEGER NOT NULL,
	id_monumento INTEGER NOT NULL,
	fecha_hora TIMESTAMP NOT NULL DEFAULT NOW(),
	provincia VARCHAR(50) NOT NULL,
	localidad VARCHAR(100) NOT NULL,
	CONSTRAINT fk_usuarios_identificaciones
		FOREIGN KEY (id_usuarios) REFERENCES usuarios
			ON DELETE CASCADE,
	CONSTRAINT fk_monumentos_identificaciones
		FOREIGN KEY (id_monumento) REFERENCES monumentos
			ON DELETE CASCADE,
	PRIMARY KEY (id_usuarios, id_monumento)
);

CREATE TABLE publicaciones (
	id_publicacion INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	titulo VARCHAR(20) NOT NULL,
	imagen_portada VARCHAR(255),
	anio_publicacion SMALLINT NOT NULL CHECK (anio_publicacion <= EXTRACT(YEAR FROM CURRENT_DATE)),
	id_historiador INT NOT NULL,
	CONSTRAINT fk_historiador_publicaciones
		FOREIGN KEY (id_historiador) REFERENCES historiadores
			ON DELETE RESTRICT
);

CREATE TABLE seguimientos (
	id_usuario INTEGER NOT NULL,
	id_historiador INTEGER NOT NULL,
	CONSTRAINT fk_usuarios_seguimientos
		FOREIGN KEY (id_usuario) REFERENCES usuarios
			ON DELETE CASCADE,
	CONSTRAINT fk_historiadores_seguimientos
		FOREIGN KEY (id_historiador) REFERENCES historiadores
			ON DELETE CASCADE,
	PRIMARY KEY (id_usuario, id_historiador)
)

CREATE TABLE inclusiones (
	id_publicacion INTEGER NOT NULL,
	id_monumento INTEGER NOT NULL,
	CONSTRAINT fk_publicaciones_inclusiones
		FOREIGN KEY (id_publicacion) REFERENCES publicaciones
			ON DELETE CASCADE,
	CONSTRAINT fk_monumento_inclusiones
		FOREIGN KEY (id_monumento) REFERENCES monumentos
			ON DELETE CASCADE,
	PRIMARY KEY (id_publicacion, id_monumento)
)

CREATE TABLE composiciones (
	cod_coleccion INTEGER NOT NULL,
	id_monumento INTEGER NOT NULL,
	CONSTRAINT fk_colecciones_composiciones
		FOREIGN KEY (cod_coleccion) REFERENCES colecciones
			ON DELETE CASCADE,
	CONSTRAINT fk_monumentos_composiciones
		FOREIGN KEY (id_monumento) REFERENCES monumentos
			ON DELETE CASCADE,
	PRIMARY KEY (cod_coleccion, id_monumento)
)
