# Guía de Contribución - Gimnasio de Alejandría

Hola, compañeros. Para mantener nuestro código ordenado y evitar errores en la rama principal (`main`), sigan estas reglas al trabajar:

## 1. Configuración inicial (solo la primera vez)
Clona el repositorio en tu computadora y entra a la carpeta:
```bash
git clone https://github.com/MstrdAstronaut/gimnasio-de-alejandria
cd gimnasio-de-alejandria
```

*Nota:* el proyecto Java está en la carpeta `gimnasio-alejandria`, que es la que se abre en el IDE. Requiere **JDK 25**.
## 2. Flujo de trabajo diario
**Nunca trabajes directamente sobre la rama `main`.** Siempre crea una rama nueva para cada tarea o cambio:

1. **Actualiza tu rama principal:**
   ```bash
   git switch main
   git pull origin main
   ```

2. **Crea tu propia rama** usando un prefijo según el tipo de trabajo que vas a hacer *(usa solo minúsculas, guiones medios `-`, sin espacios, sin acentos y sin `ñ`)*:
   ```bash
   git switch -c tipo/nombre-de-tu-tarea
   ```
   * **`feat/`** (*Feature* = Nueva característica): úsalo cuando agregues algo nuevo que antes no existía (ej. `feat/registro-usuarios`, `feat/menu-principal`).
   * **`fix/`** (*Bug fix* = Corrección de error): úsalo cuando vayas a reparar algo que ya existía pero fallaba, o un texto mal escrito en pantalla (ej. `fix/error-al-guardar`, `fix/boton-desalineado`, `fix/acentos-del-menu`).
   * **`refactor/`** (*Refactorización*): úsalo cuando reorganices la lógica o renombres elementos sin agregar funciones, corregir errores ni cambiar lo que el usuario ve en pantalla (ej. `refactor/simplificar-leer-entero`).
   * **`style/`** (*Estilo*): úsalo cuando solo cambies el formato del código, sin alterar cómo funciona ni lo que se ve en pantalla: espacios, saltos de línea, sangría u orden de las líneas (ej. `style/ordenar-espacios`).
   * **`docs/`** (*Documentation*): úsalo si solo modificas documentación o guías (ej. `docs/actualizar-readme`).
   * **`test/`** (*Pruebas*): úsalo cuando agregues o corrijas pruebas del sistema (ej. `test/pruebas-login`).
   * **`chore/`** (*Mantenimiento*): úsalo para tareas de configuración o mantenimiento que no tocan el código del programa, como `.gitignore`, `pom.xml` o `CODEOWNERS` (ej. `chore/agregar-codeowners`).

3. **Guarda tus cambios localmente** usando el prefijo adecuado en tu mensaje. Revisa primero qué archivos cambiaron y agrega solo los tuyos (evita `git add .`, porque también agrega archivos de `.idea` que cambian en cada computadora):
   ```bash
   git status
   git add gimnasio-alejandria/src/main/java/Main.java
   git commit -m "tipo: descripción clara de lo que hiciste"
   ```
   * **`feat`:** Nueva funcionalidad.
   * **`fix`:** Corrección de un error, incluidos los de lo que se muestra en pantalla (una equivocación, un acento que faltaba o un mensaje incorrecto en un `println`).
   * **`refactor`:** Reorganización del código que no añade funciones, no corrige errores y no cambia lo que el usuario ve en pantalla.
   * **`style`:** Cambios de formato que no alteran el funcionamiento ni lo que se ve en pantalla (espacios, saltos de línea, sangría, orden de las líneas).
   * **`docs`:** Cambios únicamente en documentación.
   * **`test`:** Adición o corrección de pruebas.
   * **`chore`:** Tareas de mantenimiento o configuración que no tocan el código del programa (`.gitignore`, `pom.xml`, `CODEOWNERS`).

   *Regla de redacción:* Escribe el mensaje en **imperativo presente de segunda persona (tú)**: *agrega*, *corrige*, *actualiza*, *elimina*. La regla práctica es que tu mensaje complete la frase: *"Si aplicas este commit, el cambio..."* (en inglés: *"If applied, this commit will..."*).

   *Ejemplo:* `git commit -m "fix: evita cobro duplicado al reintentar transacción"`

4. **Sube tu rama a GitHub:**
   ```bash
   git push -u origin tipo/nombre-de-tu-tarea
   ```
   * **La primera vez** que subas una rama nueva es obligatorio usar el comando completo con `-u origin ...`.
   * **De la segunda vez en adelante** dentro de esa misma rama (si haces otro commit para corregir algo), ya puedes escribir solo `git push`, porque el `-u` de la primera vez ya dejó conectada tu rama local con la de GitHub.

## 3. Reglas al trabajar en un mismo archivo `.java`
Como todo el equipo trabajará dentro del mismo archivo principal, sigue estas 4 reglas para no sobrescribir el código de los demás:

* **Respeta tu bloque asignado:** Escribe únicamente dentro de la función o sección que te corresponde. No borres ni muevas bloques de otros compañeros.
* **Agrega tus variables al final de su sección:** Escribe tus variables estáticas al final de la sección que corresponda (Socios, Clases grupales o Estadísticas del día), una por línea, sin reordenar las de otros.
* **Sube avances cortos y funcionales:** No acumules días de trabajo sin subir. En cuanto tu función compile sin errores, abre tu Pull Request.
* **Actualiza antes de subir:** Revisa si `main` tiene cambios nuevos:
  ```bash
  git fetch origin
  git log --oneline HEAD..origin/main
  ```
  Si no imprime nada, no hay nada que actualizar. Si muestra commits, descárgalos en `main` e intégralos a tu rama antes de hacer `push`:
  ```bash
  git switch main
  git pull origin main
  git switch tipo/nombre-de-tu-tarea
  git merge main
  ```
  Si aparece un conflicto en el editor, selecciona **Accept Both Changes** solo cuando los dos bloques sean de métodos distintos. Si ambos modificaron las mismas líneas (por ejemplo, variables globales o el `switch` del `main`), combínalas a mano para no duplicar código. Antes de hacer commit, comprueba que el proyecto compile.

## 4. Enviar cambios a revisión (Pull Request)
1. Ve al repositorio en GitHub.
2. Haz clic en el botón verde **Compare & pull request** que aparecerá arriba.
3. Describe brevemente qué cambiaste y presiona **Create pull request** para solicitar revisión.
4. Espera a que el líder del proyecto apruebe y fusione (*Merge*) tus cambios en `main`.
5. **Limpia y sincroniza tu repositorio local** una vez aprobado el Pull Request (presiona **Delete branch** en GitHub y luego ejecuta en tu terminal):
   ```bash
   git switch main && git pull origin main && git branch -d tipo/nombre-de-tu-tarea
   ```
