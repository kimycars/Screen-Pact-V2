#!/usr/bin/env bash
# Copia las piezas comunes (_comun: estilos y fuentes) dentro de cada vídeo, porque cada
# proyecto de HyperFrames solo sirve los ficheros de su propia carpeta. Las copias no van a git.
cd "$(dirname "$0")"
for d in */; do
  d=${d%/}; [ "$d" = _comun ] && continue; [ -f "$d/index.html" ] || continue
  cp _comun/shared.css _comun/escenas.js "$d/"; mkdir -p "$d/fonts"; cp _comun/fonts/* "$d/fonts/"
done
