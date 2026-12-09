# EXAMEN-TRASNVERSAL
Proyecto "Xpress" Examen Transversal Desarrollo Orientado a Objetos

# Ficha de propuesta (completar y entregar al docente):

Integrantes: Sailé Himcapié, Álvaro Briones.
Nombre del negocio y descripción en tres a cinco líneas: 

La empresa de transporte “Xpress” necesita desarrollar un sistema en Java que permita registrar y gestionar envíos nacionales e internacionales. Todos los envíos comparten información como código, destinatario y peso, pero el costo del servicio dependerá del tipo de envío.

Elemento principal, sus datos comunes y sus tipos, con los datos propios de cada tipo y su rango o lista de opciones (C1):

Envío (Clase Abstracta): con Código, Destinatario, Peso.
EnvioNacional: con Region_destino, tipo_Servicio (estándar - exprés).
EnvioInternacional: con Pais_destino, modo_Envio (aereo - maritimo).

Valor calculado y regla de cálculo de cada tipo (C2):

Costo estimado de envío: 
EnvioNacional: $1.500 por cada kilogramo,
EnvioInternacional: $5.000 por cada kilogramo.

Comportamiento común y tipos que lo comparten (C3):

Una interfaz denominada Rastreable que contenga el método mostrarEstado(). Las clases EnvioNacional y EnvioInternacional deberán implementar esta interfaz mostrando un mensaje con el estado correspondiente del envío.

Entidad relacionada y sus datos (C4):

Cliente: con RUT de 9 dígitos, Nombre, Apellido, Envio_asociado. Un Cliente puede tener varios envíos asociados.

Identificador único: formato y dos ejemplos válidos (C5): 

código. Envío nacional e internacional: dos letras y 4 dígitos (RM4421) o tres letras y 4 dígitos (ARG5526). El código de envío no podrá repetirse ni modificarse una vez registrado.
rut. Cliente: nueve dígitos (22390111-K). El rut del cliente no podrá modificarse una vez registrado.

Valores del estado, en orden (C6): 

Registrado, En preparación, Enviado y Entregado.

Validaciones (manejo de excepciones) (C7): 

Codigo: estará compuesto de dos letras y 4 dígitos (RM4421) o tres letras y 4 dígitos (ARG5526), dependiendo el tipo de envío. No puede estar vacío/ser null ni estar compuesto por espacios. El sistema debe mostrar el mensaje “No puede ingresar un código ya existente.” en caso de repetirse un código, y el mensaje “El código no puede estar vacío ni contener sólo espacios.” en caso de que se ingrese lo señalado.

Peso: debe ser un valor positivo menor a 500, el sistema debe mostrar el mensaje “El peso debe ser un valor positivo.” En caso de que el usuario ingrese un valor menor que cero, y el mensaje “El peso no puede exceder los 500kg.” en caso de ser mayor a 500.

Region_destino: No puede estar vacío/ser null ni estar compuesto por espacios. El sistema debe mostrar el mensaje “La Región de Destino no puede estar vacía ni contener sólo espacios.” en caso de que se ingrese lo señalado.

Pais_destino: No puede estar vacío/ser null ni estar compuesto por espacios. El sistema debe mostrar el mensaje “El País de Destino no puede estar vacío ni contener sólo espacios.” en caso de que se ingrese lo señalado.

RUT: estará compuesto de 9 dígitos. No puede estar vacío/ser null ni estar compuesto por espacios. El sistema debe mostrar el mensaje “El RUT no puede estar vacío ni contener sólo espacios.” en caso de que se ingrese lo señalado, y el mensaje “El RUT debe contener 9 dígitos.” en caso de ser menor a 9.

Nombre: No puede estar vacío/ser null ni estar compuesto por espacios. El sistema debe mostrar el mensaje “El nombre del cliente no puede estar vacío ni contener sólo espacios.” en caso de que se ingrese lo señalado.

Apellido: No puede estar vacío/ser null ni estar compuesto por espacios. El sistema debe mostrar el mensaje “El apellido del cliente no puede estar vacío ni contener sólo espacios.” en caso de que se ingrese lo señalado.

El Envio_asociado estará compuesto por un objeto de la clase Envio que contenga un ArrayList con los datos del envío, mientras que el Destinatario será únicamente el RUT del cliente.

Datos ficticios y caso original (C8): 
El sistema utilizará exclusivamente datos ficticios y no dependerá de servicios externos.

# CORRECCIONES PARA TRABAJAR EN EL PROYECTO:

Estado de la solicitud: APROBADO DEFINITIVAMENTE – Segunda revisión.



No obstante, deberán subsanar obligatoriamente las siguientes observaciones pendientes:

C1 – Elemento principal: incorporar expresamente el estado dentro de los atributos comunes de la clase abstracta Envio.
C4 – Entidad relacionada: precisar la representación de la relación de uno a muchos entre Cliente y Envio, revisando la utilización del atributo Envio_asociado y aclarando si el cliente corresponde al remitente o al destinatario del envío.
C6 – Estados: establecer expresamente que todo envío nuevo comenzará en estado Registrado.
C7 – Validaciones: precisar el rango permitido para el peso del envío, estableciendo si el valor máximo de 500 kg será admitido y considerando el rechazo del valor cero. Asimismo, deberán corregir la definición del formato del RUT, considerando su dígito verificador y la posibilidad de que este corresponda a la letra K. Deberán complementar las listas cerradas de regiones y países de destino, la obligatoriedad y validación del tipo de servicio y modo de envío, y precisar el formato de código correspondiente a cada subtipo, incluyendo los respectivos mensajes descriptivos ante datos incorrectos.
R3 – Capacidad por tipo: corregir el código incompleto que aparece en el ejemplo presentado, asegurando que todos los ejemplos sean coherentes con el formato establecido en C5.


Considerando que estas observaciones pueden resolverse sin modificar la estructura general del proyecto, se ha decidido otorgar la aprobación definitiva, sin perjuicio de que deberán realizar obligatoriamente las correcciones señaladas y remitir la ficha actualizada.

A partir de esta aprobación, quedan autorizados para iniciar el desarrollo del proyecto denominado Xpress – Sistema de gestión de envíos nacionales e internacionales.

Asimismo, mediante sorteo, se les han asignado las siguientes variantes, cuya implementación será obligatoria:

# Variante de regla de negocio: R1 – Control de transición de estados.

El sistema deberá permitir que un envío avance únicamente al siguiente estado establecido en su propuesta.
La secuencia de estados deberá respetar estrictamente el siguiente orden: Registrado, En preparación, Enviado y Entregado.
No se permitirá retroceder ni saltar estados.
Una vez que un envío alcance el estado Entregado, no se permitirá modificar ni eliminar su registro.

# Variante de interfaz gráfica: I1 – Temática visual contextualizada.

La aplicación deberá incorporar una temática visual coherente con el contexto del negocio Xpress, correspondiente a una empresa de transporte y distribución de envíos nacionales e internacionales.
Deberán utilizar una paleta de colores apropiada para el contexto del negocio.
Deberán mantener una presentación visual consistente entre las distintas interfaces de la aplicación, utilizando CSS.

Estas variantes son adicionales a los requisitos generales establecidos en el documento oficial y su implementación será considerada como parte de la evaluación.

Repositorio GitHub y control de versiones

Deberán considerar las siguientes instrucciones respecto del repositorio del proyecto:

Crear el repositorio en GitHub, si aún no lo han realizado.
Incorporar a ambos integrantes como participantes del repositorio.
Incorporarme como colaborador y enviarme el enlace correspondiente.
Mantener un historial de commits que permita evidenciar el trabajo y la participación individual de cada integrante.
Realizar los commits desde sus respectivas cuentas de GitHub.
Mantener actualizado el repositorio durante todo el proceso de desarrollo.

Recuerden que, una vez aprobada la propuesta, no podrán modificar ni intercambiar el caso de negocio ni las variantes asignadas, salvo las correcciones expresamente solicitadas en esta comunicación.

Asimismo, deberán cumplir con todos los requisitos funcionales, técnicos y de entrega establecidos en los documentos oficiales del Examen Final Transversal.

Límite de elementos por entidad relacionada (R2): Un cliente puede tener varios envíos asociados, pero no más de 5. En caso de exceder el límite el sistema debe mostrar el mensaje “Solicitud de envío rechazada, el cliente con el RUT “XXXXXXXXX-Y” ya cuenta con 5 envíos asociados.”
