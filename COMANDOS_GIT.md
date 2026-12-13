# Comandos Git para subir a GitHub

## Ejecuta estos comandos en la terminal de VS Code (Ctrl+`)
## Asegúrate de estar en la carpeta: demo-uisrael/demo

---

### PASO 1 - Inicializar git (si no está inicializado)
```bash
git init
```

### PASO 2 - Configurar tu identidad (solo si no lo has hecho antes)
```bash
git config user.name "Halfcors"
git config user.email "tu-correo@gmail.com"
```

### PASO 3 - Agregar el remote de GitHub
```bash
git remote add origin https://github.com/Halfcors/farmacia-saludvida.git
```

### PASO 4 - Traer el contenido que ya tiene GitHub (README inicial)
```bash
git fetch origin
```

### PASO 5 - Agregar todos los archivos del proyecto
```bash
git add .
```

### PASO 6 - Hacer el commit con mensaje descriptivo
```bash
git commit -m "feat(semana2): Arquitectura Limpia - entidades, repositorios, servicios y controllers"
```

### PASO 7 - Subir el código a GitHub
```bash
git push --force origin main
```

> Si pide usuario y contraseña, usa tu usuario de GitHub y un Personal Access Token
> (no tu contraseña normal). Ve a GitHub → Settings → Developer settings → Personal access tokens

---

## Si ya tienes el remote configurado, usa solo:
```bash
git add .
git commit -m "feat(semana2): Arquitectura Limpia completa"
git push origin main
