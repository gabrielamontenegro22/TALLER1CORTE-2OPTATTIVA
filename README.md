# Java Concurrency and Parallelism

**Integrantes:** Carlos Castro y Gabriela Montenegro

## Preguntas 

1. **¿Qué diferencia existe entre paralelismo y concurrencia?**  
   **Respuesta:** La concurrencia ocurre cuando varias tareas avanzan en el mismo periodo de tiempo alternando el uso del procesador, mientras que el paralelismo ocurre cuando varias tareas se ejecutan exactamente al mismo tiempo usando múltiples núcleos del procesador.

2. **¿Qué problema ocurre cuando varios hilos acceden al mismo recurso?**  
   **Respuesta:** Puede producirse inconsistencia en los datos, ya que varios hilos podrían modificar el recurso al mismo tiempo y generar resultados incorrectos.

3. **¿Qué es una condición de carrera (Race Condition)?**  
   **Respuesta:** Es una situación en la que varios hilos acceden y modifican un mismo recurso al mismo tiempo, provocando que el resultado dependa del orden en que se ejecuten los hilos.

4. **¿Por qué es importante sincronizar el acceso a recursos compartidos?**  
   **Respuesta:** Porque la sincronización garantiza que solo un hilo pueda acceder o modificar un recurso compartido a la vez, evitando errores, inconsistencias y condiciones de carrera.
