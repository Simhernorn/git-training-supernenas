# git-training-supernenas

## Equipo

- Antuan: Scrum Master
- Hugo: Encargado de Marketing y Desarrollador de Full-Stack
- Samu: Desarrollador de Back-End
- Joan: Desarrollador de Back-End

## Objetivo

Práctica de introducción al trabajo colaborativo con Git y GitHub

## Funcionalidades

De momento, esta seccion esta destinada a mostrar que rama ha de usar cada uno. Se cambiará mas tarde

| Miembro | Rama |
| --- | --- |
| Antuan | feature/info |
| Hugo | feature/menu |
| Samu | feature/tecnologias |
| Joan | feature/miembros |

Descripcion: Herramienta colaborativa desarrollada en Java.

## ¿Qué hemos aprendido?

### ¿Para qué sirve una rama?
Una rama sirve para trabajar en una funcionalidad por separado sin tocar main. Así cada uno puede hacer sus cambios y probarlos sin romper lo que ya funciona, y cuando está terminado se integra.

### ¿Para qué sirve una Pull Request?
Una Pull Request sirve para proponer que los cambios de una rama se metan en main. Antes de hacer el merge otro compañero revisa el código, puede dejar comentarios y pedir cambios, y así se detectan errores antes de que lleguen a main.

### ¿Qué diferencia existe entre Git y GitHub?
Git es el programa que controla las versiones del código en nuestro ordenador (commits, ramas, merges...). GitHub es una web donde se guarda el repositorio en remoto y que añade herramientas para trabajar en equipo como las Issues, las Pull Requests y los Code Reviews.

### ¿Qué es un conflicto?
Un conflicto pasa cuando dos personas cambian la misma parte de un fichero de forma distinta y Git no sabe cuál quedarse. No es un fallo de Git, simplemente necesita que una persona decida cómo tiene que quedar el resultado final, como nos pasó con la descripción del README.

### ¿Por qué no deberíamos trabajar todos directamente sobre main?
Porque si todos subimos cambios a main a la vez nos pisamos el trabajo, aparecen más conflictos y es fácil que main deje de funcionar. Trabajando con ramas y Pull Requests, main siempre tiene una versión revisada y que funciona.
