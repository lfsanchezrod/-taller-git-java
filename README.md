### Taller de Git
* Author: Luis Felipe Sanchez Rodriguez
* Description: This is my first project in IntelliJ, this program displays a greeting

## Comandos Git practicados

### Configuración inicial

- `git --version` — Verifica que Git esté instalado.
- `git config --global user.name "Nombre Apellido"` — Define el autor que aparecerá en los commits.
- `git config --global user.email "correo@ejemplo.com"` — Asocia el correo de GitHub.
- `git config --global init.defaultBranch main` — Establece main como nombre predeterminado de la rama inicial.
- `git config --global --list` — Comprueba la configuración.
### Repositorio local

- `git init` — Inicializa el repositorio en la carpeta actual.
- `git status` — Muestra el estado del área de trabajo y del staging.
- `git branch --show-current` — Indica la rama activa.
- `git branch -M main` — Renombra la rama inicial si aparece como master.
- `git add README.md .gitignore src` — Agrega de forma explícita los archivos al staging.
- `git commit -m "chore: crear estructura inicial del proyecto"` — Registra en el historial lo que está en staging.
- `git log --oneline` — Muestra el historial resumido.
### Revisión de cambios

- `git diff` — Muestra cambios todavía no agregados a staging.
- `git diff --staged` — Muestra lo que se incluirá en el próximo commit.
  La distinción es la que da sentido al staging area: `git diff` compara área de
  trabajo contra staging, mientras que `git diff --staged` compara staging contra el
  último commit. Después de `git add` el primero queda vacío y el segundo muestra el
  cambio.

### Ramas y fusión

- `git switch -c feature/mensaje-despedida` — Crea la rama y cambia a ella.
- `git switch main` — Regresa a la rama principal.
- `git merge feature/mensaje-despedida` — Integra la rama de trabajo en main.
- `git branch -d feature/mensaje-despedida` — Elimina la rama local ya integrada.
- `git log --oneline --graph --decorate --all` — Visualiza el historial y las ramas.
### Repositorio remoto

- `git remote add origin <URL_DEL_REPOSITORIO>` — Vincula el repositorio local con GitHub.
- `git remote -v` — Lista los remotos configurados.
- `git push -u origin main` — Publica main y fija el upstream.
- `git push` — Envía los commits locales al remoto.
- `git pull origin main` — Trae e integra los cambios del remoto.
- `git clone <URL_DEL_REPOSITORIO> TallerGitJava-Clonado` — Copia el repositorio remoto en una carpeta nueva.
  `push` envía commits locales al servidor; `pull` hace lo inverso, descargando los
  commits del remoto e integrándolos en la rama local. Son operaciones en direcciones
  opuestas sobre el mismo historial.

### Deshacer de forma segura

- `git restore src/.../Main.java` — Descarta cambios no preparados del área de trabajo.
- `git restore --staged <archivo>` — Retira un archivo del staging sin borrar sus cambios.
  No se utilizó `git reset --hard`, porque elimina cambios locales sin confirmar y
  puede ocasionar pérdida de trabajo.

#### Aprendizajes
