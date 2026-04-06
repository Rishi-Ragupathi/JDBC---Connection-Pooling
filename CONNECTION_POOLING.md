# Connection Pooling in Java

## What is Connection Pooling?

Connection pooling is a technique where a pool of database connections is created and reused instead of creating a new connection for every request.

---

## Why is it Needed?

Creating a database connection is:

* Expensive
* Time-consuming
* Resource-heavy

Without pooling:

* Every request opens a new connection
* Leads to performance bottlenecks

---

## Advantages

*  Faster performance
*  Reuse of connections
*  Better resource management
*  Supports high concurrency

---

## Disadvantages

*  Slight memory overhead
*  Requires configuration tuning
*  Risk of connection leaks (if not closed properly)

---

## Experiment Results

### 1. Single Connection DataSource

* Threads: 5
* Query: `SELECT SLEEP(2)`
* Total Time: ~10 seconds

Reason:

* Only one connection
* Queries executed sequentially

---

### 2. HikariCP Connection Pool

* Threads: 5
* Pool Size: 5
* Total Time: ~2–3 seconds

Reason:

* Multiple connections available
* Queries executed in parallel

---

## Conclusion

Connection pooling significantly improves performance in multithreaded applications.

Using a single connection is not scalable and should be avoided in production systems.

HikariCP provides:

* High performance
* Low latency
* Efficient resource usage

---

## Recommendation

Always use a connection pool like:

* HikariCP (Recommended)
* c3p0
* Apache DBCP

for production-grade applications.
