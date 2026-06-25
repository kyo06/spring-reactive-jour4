# 📘 Exercice 1 : Total des factures d'un client

## Endpoint

```
GET /api/v2/clients/{id}/factures/total
```

## Réponse attendue

```json
{
  "clientId": 1,
  "total": 350.50
}
```

## Service

```java
public Mono<Double> calculTotalFactures(Integer idClient) {
    // ...
}
```

## Gestion d'erreur

Si le client n'existe pas :

```java
throw new ClientNotFoundException(idClient);
```

## Controller

```java
@GetMapping("/{id}/factures/total")
public Mono<ResponseEntity<Double>> getTotalFactures(
        @PathVariable Integer id) {
    // ...
}
```

---

# 📘 Exercice 2 : Factures supérieures à un montant

## Endpoint

```
GET /api/v2/factures/search?min=100
```

## Réponse attendue

```json
[
  {
    "id": 4,
    "libelle": "Formation",
    "montant": 450
  }
]
```

## Service

```java
public Flux<FactureDto> getFacturesAbove(Double montant) {
    // ...
}
```

## Controller

```java
@GetMapping("/search")
public Flux<FactureDto> search(@RequestParam Double min) {
    // ...
}
```

---

# 📘 Exercice 3 : Classement des clients

## Endpoint

```
GET /api/v2/clients/top
```

## Réponse attendue

```json
[
  {
    "clientId": 2,
    "totalFactures": 1200
  },
  {
    "clientId": 1,
    "totalFactures": 950
  }
]
```

## Service (Réactif)

Utiliser :

* `groupBy()`
* `flatMap()`
* `reduce()`
* `sort()`

## Exemple

```java
public Flux<ClientTotalDto> getTopClients() {

    // ...
}
```

