CREATE PROCEDURE IF NOT EXISTS cargar_datos_iniciales()
BEGIN
    IF NOT EXISTS (
        SELECT *
        FROM logs
    ) THEN
        INSERT INTO roles(nombre_rol)
        VALUES
            ('consultor'),
            ('postulante'),
            ('cliente');

        INSERT INTO areas(codigo, nombre)
        VALUES
            (1, 'Logística'),
            (2, 'Ventas'),
            (3, 'Marketing'),
            (4, 'Construcción'),
            (5, 'Atención al cliente'),
            (6, 'Administración'),
            (7, 'Control de calidad'),
            (8, 'Educación'),
            (9, 'Finanzas'),
            (10, 'Atención médica'),
            (11, 'Gestión de proyectos'),
            (12, 'Legal'),
            (13, 'Producción');

        INSERT INTO usuarios(usuario, contrasena, activo)
        VALUES
            ('admin', '$2a$12$ymYajS.SLe6GFVltPA56.esJ5aYAz3v2RJz71iey53K4Oj.p9s6Bm', 1),
            ('cliente1', '$2a$12$Uqg0L6WWSt7Mi8d4dQOcfurN8eQDE/RYqDZkfb2i8suPKCAGup.iW', 1),
            ('cliente2', '$2a$12$GEy8KwyF6BY5Y2ABi1ivteyDSJ/6T..HMoRhoBI3zCWsilQJ2zMCa', 1),
            ('cliente3', '$2a$12$5nlkxengHkORDgForJKtw.ij/Xu7RNf164ft5REueD1T7E8B8S2Xm', 1),
            ('cliente4', '$2a$12$q/gYDHPJUpdV1RXwXPzKxuQp/XkieYT/4s.qhljSw6JPIk2rfLcX2', 1),
            ('cliente5', '$2a$12$Ybid6e/v8SGoxMjUPEDWj.rYtVriYpn.mt67vQNU9SPw8SnNuxNmO', 1),
            ('cliente6', '$2a$12$IeJ0wjuu7Jz.Ll6mxPVIguef6kzDDUEY1Tw28CK79/WzENGCwyIe6', 1),
            ('postulante1', '$2a$12$2rHhivhWf9uASEZCrmGQ7egJA0EnBo/oZRWTNamNAfFwtZjpcQ/MC', 1),
            ('postulante2', '$2a$12$maVNTKDkFnk71K92tuNZjOVmXik8Hu3fKK0nt3W5e3ik8DnHxQbve', 1),
            ('postulante3', '$2a$12$Ke.WE8weVcFkmIW2DkuYnODVQ3TNB2r.yKABdjN3mfsy6uOHhZD0y', 1),
            ('postulante4', '$2a$12$G8lwZbVm5fcbVij3HiUPleDoviGevA0Qm0t7JYtkVRGGDMfacYNo.', 1),
            ('postulante5', '$2a$12$z5nKBEHvjljwPktmvMKnu.oCc1H.fIRCZfVv2wmpR3Sf446PwZv6S', 1),
            ('postulante6', '$2a$12$/rZWKpEwopmt8JYdVwr3aONf9RYoOejvzhaMLiMlu3hG4ILM5xWdW', 1),
            ('postulante7', '$2a$12$66tJe98LYHYhqRAEO26Z5eqPFF3WL0Uzqqg2nsGFPkBRDPe8tkhhG', 1),
            ('postulante8', '$2a$12$35xkymrVa1NcAgE2deme4ufdf2YPXrm2LucTnWXDOA6oLWOdsjzPa', 1),
            ('postulante9', '$2a$12$2XaKVyXJ7HpHZ9idN4FuFuMoqozUjYUIDXZh8C6pKxjqXt6skDnmy', 1),
            ('postulante10', '$2a$12$4F3b0G4u6cieMpqi5FqqN.wDW7tLH.axJe1X9qaq/6IYHTFs5rQqe', 1);


        INSERT INTO postulantes(usuario, cedula, nombre_completo, fecha_nacimiento, departamento, tiene_fotografia)
        VALUES
            ('postulante1', '48239712', 'Lucas Pérez', '1998-07-14', 'Canelones', false),
            ('postulante2', '47219345', 'María López', '1997-05-21', 'Montevideo', false),
            ('postulante3', '47123456', 'José Martínez', '1999-02-03', 'Maldonado', false),
            ('postulante4', '48345678', 'Ana Rodríguez', '1996-11-09', 'SanJose', false),
            ('postulante5', '48456789', 'Martín Fernández', '1995-08-20', 'Durazno', false),
            ('postulante6', '49567890', 'Laura González', '1999-03-05', 'Rocha', false),
            ('postulante7', '48678901', 'Diego Silva', '1996-12-15', 'Rivera', false),
            ('postulante8', '48789012', 'Carolina Souza', '1998-09-25', 'Soriano', false),
            ('postulante9', '49890123', 'Andrés Díaz', '2000-04-17', 'Artigas', false),
            ('postulante10', '48901234', 'Valentina Torres', '1999-06-30', 'Tacuarembo', false);

        
        INSERT INTO clientes(usuario, rut, nombre, url_sitio_web)
        VALUES
            ('cliente1', '214567890012', 'LogiTrans S.A.', 'http://logitrans.com'),
            ('cliente2', '298765432109', 'VentasPlus SRL', 'http://ventasplus.com'),
            ('cliente3', '223456789012', 'MarketUp Digital', 'http://marketup.com'),
            ('cliente4', '254321098765', 'Constructora del Sur', 'http://constructoradelsur.com'),
            ('cliente5', '267890123456', 'AtenciónGlobal Contact Center', 'http://atencionglobal.com'),
            ('cliente6', '278901234567', 'AdminFin Consultores', 'http://adminfin.com');

        
        INSERT INTO consultores(usuario, nombre_completo)
        VALUES
            ('admin', 'Administrador');

        -- OFERTAS VIGENTES (45)
        INSERT INTO ofertas_trabajo(fecha_publicacion, fecha_cierre, titulo, descripcion, puestos_vacantes, area_codigo, cliente_usuario) 
        VALUES
            ('2025-10-10 09:00', '2025-11-20 00:00', 'Auxiliar de logística', 'Asistencia en tareas de carga, descarga y distribución.', 3, 1, 'cliente1'),
            ('2025-10-09 14:30', '2025-12-15 00:00', 'Encargado de depósito', 'Responsable del control de stock y organización del almacén.', 1, 1, 'cliente1'),
            ('2025-10-11 10:00', '2025-11-25 00:00', 'Chofer repartidor', 'Distribución de productos en rutas urbanas y suburbanas.', 2, 1, 'cliente2'),
            ('2025-10-08 11:45', '2025-12-01 00:00', 'Vendedor de salón', 'Atención al cliente y asesoramiento en punto de venta.', 2, 2, 'cliente2'),
            ('2025-10-12 08:15', '2025-11-28 00:00', 'Ejecutivo de ventas', 'Prospección y captación de nuevos clientes corporativos.', 1, 2, 'cliente2'),
            ('2025-10-07 09:50', '2025-11-29 00:00', 'Asistente de marketing', 'Apoyo en campañas digitales y manejo de redes sociales.', 1, 3, 'cliente3'),
            ('2025-10-10 12:30', '2025-11-25 00:00', 'Community Manager', 'Gestión de comunidades online y generación de contenido.', 1, 3, 'cliente3'),
            ('2025-10-05 16:00', '2025-12-05 00:00', 'Diseñador gráfico', 'Diseño de piezas publicitarias para redes y web.', 1, 3, 'cliente3'),
            ('2025-10-13 09:15', '2025-11-30 00:00', 'Oficial de obra', 'Tareas de albañilería y mantenimiento general.', 4, 4, 'cliente4'),
            ('2025-10-10 10:40', '2025-12-10 00:00', 'Peón de construcción', 'Apoyo en tareas generales de obra.', 6, 4, 'cliente4'),
            ('2025-10-09 11:10', '2025-11-29 00:00', 'Capataz de obra', 'Supervisión de cuadrillas y control de materiales.', 1, 4, 'cliente4'),
            ('2025-10-14 13:25', '2025-11-25 00:00', 'Recepcionista', 'Atención al público, gestión de llamadas y correspondencia.', 1, 5, 'cliente5'),
            ('2025-10-15 09:00', '2025-11-27 00:00', 'Atención telefónica', 'Atención de reclamos y consultas vía call center.', 3, 5, 'cliente5'),
            ('2025-10-16 10:20', '2025-12-05 00:00', 'Cajero', 'Cobro de productos y atención en caja.', 2, 5, 'cliente5'),
            ('2025-10-08 08:40', '2025-11-30 00:00', 'Asistente administrativo', 'Tareas de archivo y gestión documental.', 2, 6, 'cliente6'),
            ('2025-10-07 15:50', '2025-12-07 00:00', 'Auxiliar contable', 'Apoyo en tareas contables y conciliaciones bancarias.', 1, 6, 'cliente6'),
            ('2025-10-12 09:00', '2025-12-15 00:00', 'Analista de cuentas', 'Gestión de cuentas por cobrar y pagar.', 1, 6, 'cliente6'),
            ('2025-10-10 09:30', '2025-11-20 00:00', 'Inspector de calidad', 'Control de procesos productivos y normas ISO.', 1, 7, 'cliente1'),
            ('2025-10-11 08:20', '2025-11-22 00:00', 'Técnico en calidad', 'Auditorías internas y documentación técnica.', 2, 7, 'cliente2'),
            ('2025-10-09 14:00', '2025-12-05 00:00', 'Profesor de educación física', 'Clases para nivel inicial y primaria.', 1, 8, 'cliente3'),
            ('2025-10-06 10:30', '2025-12-01 00:00', 'Maestro de apoyo', 'Acompañamiento escolar personalizado.', 1, 8, 'cliente4'),
            ('2025-10-13 13:15', '2025-11-30 00:00', 'Docente de inglés', 'Enseñanza de idioma a nivel secundario.', 1, 8, 'cliente5'),
            ('2025-10-08 09:40', '2025-11-29 00:00', 'Analista financiero', 'Elaboración de reportes financieros y proyecciones.', 1, 9, 'cliente6'),
            ('2025-10-07 12:00', '2025-11-28 00:00', 'Contador junior', 'Tareas de cierre contable y balances mensuales.', 2, 9, 'cliente1'),
            ('2025-10-10 10:15', '2025-12-10 00:00', 'Enfermero/a', 'Atención de pacientes en policlínica privada.', 3, 10, 'cliente2'),
            ('2025-10-14 11:30', '2025-12-14 00:00', 'Auxiliar de enfermería', 'Apoyo en cuidado de pacientes y control de signos vitales.', 2, 10, 'cliente3'),
            ('2025-10-11 08:00', '2025-11-27 00:00', 'Médico general', 'Consultas ambulatorias en clínica de salud.', 1, 10, 'cliente4'),
            ('2025-10-13 09:10', '2025-11-28 00:00', 'Gestor de proyectos', 'Planificación y seguimiento de proyectos corporativos.', 2, 11, 'cliente5'),
            ('2025-10-12 08:50', '2025-11-25 00:00', 'Project Manager IT', 'Gestión de equipos de desarrollo de software.', 1, 11, 'cliente6'),
            ('2025-10-14 15:30', '2025-12-01 00:00', 'Asistente legal', 'Redacción de contratos y apoyo jurídico.', 1, 12, 'cliente1'),
            ('2025-10-16 09:20', '2025-11-29 00:00', 'Abogado junior', 'Gestión de expedientes y documentos legales.', 1, 12, 'cliente2'),
            ('2025-10-08 11:30', '2025-12-05 00:00', 'Operario de producción', 'Control de línea y embalaje de productos.', 4, 13, 'cliente3'),
            ('2025-10-09 09:00', '2025-11-28 00:00', 'Supervisor de planta', 'Supervisión de operarios y control de stock.', 1, 13, 'cliente4'),
            ('2025-10-10 10:00', '2025-12-07 00:00', 'Técnico de mantenimiento', 'Reparación y mantenimiento preventivo de maquinaria.', 2, 13, 'cliente5'),
            ('2025-10-11 08:15', '2025-11-26 00:00', 'Encargado de turno', 'Control de personal y reportes de producción.', 1, 13, 'cliente6'),
            ('2025-10-12 13:00', '2025-11-27 00:00', 'Operario especializado', 'Manejo de maquinaria industrial avanzada.', 3, 13, 'cliente1'),
            ('2025-10-13 09:30', '2025-11-28 00:00', 'Técnico electrónico', 'Instalación y reparación de equipos.', 2, 13, 'cliente2'),
            ('2025-10-14 08:40', '2025-12-03 00:00', 'Encargado de producción', 'Gestión integral de planta productiva.', 1, 13, 'cliente3'),
            ('2025-10-15 10:10', '2025-11-29 00:00', 'Auxiliar de embalaje', 'Empaquetado y etiquetado de productos terminados.', 3, 13, 'cliente4'),
            ('2025-10-16 08:30', '2025-12-10 00:00', 'Analista de procesos', 'Optimización de métodos de producción.', 2, 13, 'cliente5'),
            ('2025-10-17 09:00', '2025-12-15 00:00', 'Técnico mecánico', 'Mantenimiento de maquinaria pesada.', 1, 13, 'cliente6'),
            ('2025-10-18 08:20', '2025-11-30 00:00', 'Coordinador de planta', 'Planificación y control de la producción.', 1, 13, 'cliente1'),
            ('2025-10-19 09:00', '2025-12-05 00:00', 'Ingeniero industrial', 'Optimización de procesos industriales.', 1, 13, 'cliente2'),
            -- === OFERTAS NO VIGENTES (5) ===
            ('2025-07-10 09:00', '2025-08-10 00:00', 'Peón eventual', 'Trabajo temporal en depósito.', 2, 1, 'cliente3'),
            ('2025-06-15 10:30', '2025-07-20 00:00', 'Promotor de ventas', 'Distribución de folletos y atención al público.', 3, 2, 'cliente4'),
            ('2025-08-05 11:00', '2025-09-05 00:00', 'Ayudante de obra', 'Apoyo general en tareas de construcción.', 5, 4, 'cliente5'),
            ('2025-09-01 08:15', '2025-09-30 00:00', 'Auxiliar administrativo', 'Apoyo en archivo y recepción de documentación.', 1, 6, 'cliente6'),
            ('2025-05-25 09:00', '2025-06-15 00:00', 'Asistente legal', 'Pasantía en estudio jurídico.', 1, 12, 'cliente1');

        INSERT INTO usuarios_roles(usuario_usuario, rol_nombre_rol)
        VALUES
            ('admin', 'consultor'),
            ('cliente1', 'cliente'),
            ('cliente2', 'cliente'),
            ('cliente3', 'cliente'),
            ('cliente4', 'cliente'),
            ('cliente5', 'cliente'),
            ('cliente6', 'cliente'),
            ('postulante1', 'postulante'),
            ('postulante2', 'postulante'),
            ('postulante3', 'postulante'),
            ('postulante4', 'postulante'),
            ('postulante5', 'postulante'),
            ('postulante6', 'postulante'),
            ('postulante7', 'postulante'),
            ('postulante8', 'postulante'),
            ('postulante9', 'postulante'),
            ('postulante10', 'postulante');

        INSERT INTO postulaciones_ofertas_trabajo(oferta_trabajo_id, postulante_usuario, fecha_postulacion)
        VALUES
            (1, 'postulante1', '2025-10-02 10:45'),
            (2, 'postulante3', '2025-10-03 09:10'),
            (3, 'postulante5', '2025-10-03 15:20'),
            (5, 'postulante2', '2025-10-04 11:00'),
            (6, 'postulante1', '2025-10-04 13:45'),
            (7, 'postulante4', '2025-10-05 16:30'),
            (8, 'postulante6', '2025-10-06 08:40'),
            (10, 'postulante9', '2025-10-06 14:15'),
            (11, 'postulante3', '2025-10-07 17:50'),
            (13, 'postulante7', '2025-10-08 09:35'),
            (15, 'postulante8', '2025-10-08 18:10'),
            (17, 'postulante10', '2025-10-09 10:25'),
            (20, 'postulante2', '2025-10-09 11:55'),
            (23, 'postulante5', '2025-10-10 13:05'),
            (25, 'postulante6', '2025-10-11 16:40');

        INSERT INTO logs(fecha_hora, mensaje)
        VALUES (NOW(), 'Datos iniciales cargados.');
    END IF;
END^;
 
CALL cargar_datos_iniciales()^;