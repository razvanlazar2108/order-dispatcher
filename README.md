# order-dispatcher

Multi-threaded Java app for parallel order processing (`EXPRESS` -> `STANDARD` -> `ECONOMY`), using a 3-stage pipeline (`AgentC`, `AgentD`, `Livrare`), `CyclicBarrier`, custom monitors (`CoadaSarcini`, `Rampa`), and `ForkJoinPool` for reporting.

## Run
`make run` or `java -cp bin Main <input_dir> <num_threads>`
