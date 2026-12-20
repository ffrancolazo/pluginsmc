# Proyecto Minecraft

Entorno de desarrollo personal con foco en Java y plugins de minecraft usando la API de Paper.

## Acerca de

Este repositorio contiene plugins de Minecraft desarrollados de manera independiente, documentación técnica, notas de desarrollo y configuraciones de infraestructura.

El objetivo principal es aprender, experimentar y aplicar principios de desarrollo de software a través de proyectos prácticos.

El desarrollo es llevado a cabo localmente usando VSCodium, mientras una maquina virtual con Ubuntu aloja el servidor Paper de Minecraft.

Los plugins son compilados con Gradle y desplegados remotamente usando SSH/SCP.


## Tecnologias

- Java
- Paper API
- Gradle
- Git / GitHub
- Linux / Ubuntu
- SSH / SCP
- tmux

## virsh

Utilizamos `virsh` para administrar máquinas virtuales a través de `libvirt`, la libreria/API que funciona como capa de gestión sobre distintos hipervisores (KVM/QEMU principalmente, pero también Xen, LXC, VirtualBox, etc.).

Nos permite hacer desde la terminal lo que hariamos con una interfaz grafica como virt-manager: Crear, iniciar, apagar, reiniciar y eliminar VMs. Ver el estado y recursos de cada una. Administrar redes virtuales y almacenamiento, y algunas cosas mas. 

KVM se encarga de la virtualización del CPU y la memoria (vive en el kernel).
QEMU emula el resto del hardware de la VM: disco, placa de red, video, USB, etc.
libvirt/virsh/virt-manager son las herramientas de gestión que se usan por encima.

## tmux

tmux (terminal multiplexer) es un programa que nos permite tener varias terminales dentro de una sola ventana, y sobre todo, dejar sesiones corriendo en segundo plano aunque cerremos la terminal o se corte la conexion por SSH.

Ejemplo típico:

tmux new -s minecraft     # creás la sesión<br>
java -jar server.jar      # arrancás el servidor<br>
Ctrl+b y después d      # te desconectás, el servidor sigue vivo<br>
tmux attach -t minecraft  # más tarde volvés y ves la consola

## The Towers plugin

| Funcionalidad | Descripción |
|---|---|
| `1. Fila de espera` | Los jugadores que entran al server ingresan a una fila automaticamente. |
| `2. Gestión de equipos` | Los jugadores pueden acceder a un equipo en particular con el comando `/team`. El mismo tiene un suggest que indica los parámetros del autocompletado: `/team list`, `/team red`, `/team blue` o `/team exit`.
| `3. Puntos de aparición` | Establecí los puntos de aparición de los equipos, equipo azul & equipo rojo. |

