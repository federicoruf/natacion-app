package com.practica.natacion.concurrencia;

import com.practica.natacion.dao.NadadorDao;
import com.practica.natacion.dao.PruebaDao;
import com.practica.natacion.dao.TiempoDao;
import com.practica.natacion.model.Estilo;
import com.practica.natacion.model.Nadador;
import com.practica.natacion.model.Prueba;
import com.practica.natacion.model.Tiempo;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

/**
 * Paso 5: varios cronometradores registran tiempos a la vez. Ejecuta el main
 * desde NetBeans (clic derecho > Run File).
 */
public class SimuladorCronometros {

    public static void main1(String[] args) throws InterruptedException {
        // mapa compartido concurrentemente que guarda carlle y tiempo
        Map<Integer, Long> tiemposPorCalle = new HashMap<>();
        //4 hilos reutilizables (4 cronometradores vigilando los 8 carriles
        ExecutorService pool = Executors.newFixedThreadPool(4);
        // iteración sobre los 8 carriles, creando tareas para el  pool
        /// no espera que terminen algunas de las que se estan ejecutando en el pool
        for (int calle = 1; calle <= 1000; calle++) {

            // identificación de la tarea en el hilo
            //a modo de documentacion se le agrega la palabra final
            final int c = calle;

            //cola de tareas a ser consumidas por el pool de threads a medida que estos se van quedando libres
            pool.submit(() -> {
                //ESTE TROZO DE CODIGO SERÍA LA LAMBDA -> función que se ejecutará mas tarde

                //tiempo random en que tarda el nadador
                //ThreadLocalRandom en vez de simplemente random para darle un valor unico a cada hilo
                long tiempoMs = 25_000 + ThreadLocalRandom.current().nextLong(5_000);
                //todos los hilos escribiendo en el mismo mapa concurrentemente
                tiemposPorCalle.put(c, tiempoMs);
                //el orden dependerá de la ejecución de los hilos
                //solo se veran 4 nombres de hilos que representa lo que se definio aqui:  Executors.newFixedThreadPool(4);
                System.out.printf("[%s] Calle %d: %.2f s%n",
                        Thread.currentThread().getName(), c, tiempoMs / 1000.0);
            });
        }

        // no pueden entrar mas tareas, pero las que hay espera a que finalicen
        pool.shutdown();
        // no esperara por siempre, a lo sumo 5 segundos esperar a que finalicen todas
        pool.awaitTermination(5, TimeUnit.SECONDS);

        //debería arrojar como resultado 8 que es la cantidad de calles
        System.out.println("Tiempos registrados: " + tiemposPorCalle.size());

        // EJERCICIOS:
        // 1) Cambia ConcurrentHashMap por HashMap y repite muchas veces: ¿se pierden datos?
        // 2) Calcula el ganador usando CompletableFuture.
        // 3) Guarda los tiempos en la base de datos con el DAO (cuando tengas la entidad Tiempo).
    }

    public static void main(String[] args) throws InterruptedException {

        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            PruebaDao pruebaDao = new PruebaDao();
            NadadorDao nadadorDao = new NadadorDao();
            TiempoDao tiempoDao = new TiempoDao();

            Prueba prueba = pruebaDao.guardar(new Prueba(Estilo.BRAZA, 400, "Master"));
            Map<Integer, Nadador> nadadoresPorCalle = new HashMap<>();
            for (int calle = 1; calle <= 8; calle++) {
                nadadoresPorCalle.put(calle, nadadorDao.guardar(new Nadador("Nadador", "Calle " + calle, 2008, "CN Almeria")));
            }
            Map<Integer, CompletableFuture<Long>> futuros = new HashMap<>();

            for (int calle = 1; calle <= 8; calle++) {
                final int c = calle;
                Nadador nadador = nadadoresPorCalle.get(c);
                CompletableFuture<Long> futuro = CompletableFuture.supplyAsync(() -> {
                    long tiempoMs = 25_000 + ThreadLocalRandom.current().nextLong(5_000);
                    tiempoDao.guardar(new Tiempo(nadador, prueba, tiempoMs, LocalDate.now())
                    );
                    return tiempoMs;
                }, pool);

                futuros.put(calle, futuro);
            }

            //esperar que todos terminen
            CompletableFuture.allOf(futuros.values().toArray(new CompletableFuture[0])).join();   // espera a TODOS

            List<Tiempo> resultados = tiempoDao.listarPorPrueba(prueba.getId());

            resultados.forEach((item) -> {
                System.out.println("Nadador: " + item.getNadador().getNombre() + " Apellido: " + item.getNadador().getApellido() + ", Tiempo: " + item.getMilisegundos());

            });

            Map.Entry<Integer, CompletableFuture<Long>> ganador = futuros.entrySet().stream()
                    .min(Comparator.comparingLong(e -> e.getValue().join()))
                    .orElseThrow();

            System.out.println("Ganador: " + ganador.getKey() + " - Tiempo: " + ganador.getValue().join());
            pool.shutdown();
        } finally {
            pool.shutdown();
        }
    }
}
