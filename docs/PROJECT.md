# Project record

## Objective

ArchUnit rule library for hexagonal architecture and DDD: framework-free domain, inward dependencies, aggregates, ports and adapters

## Scope

- In scope: the public API documented in [README.md](../README.md), documented and tested.
- Out of scope: anything that needs dependencies or I/O without an accepted ADR.

## Timeline

| Date | Event |
|---|---|
| 2026 | Repository created from the factory utility template. |

## Effort metrics

Measured values only; a value that has not been measured stays "pending measurement".

| Metric | Value |
|---|---|
| Tokens (input / output) | 1063588 / 244318 |
| Hours (human) | pending measurement |
| Cost (USD) | 0.5031 |

## Factory run u1327 (measured from API usage)

| Date (UTC) | Phase | Model | Batch | Input | Output | Cache write | Cache read | Cost (USD) |
|---|---|---|---|---|---|---|---|---|
| 2026-12-16 | generation | deepseek-v4.1-flash-1017 | yes | 6532 | 108640 | 0 | 0 | 0.1323 |
| 2026-12-16 | generation | deepseek-v4.1-flash-1017 | yes | 6597 | 115940 | 0 | 0 | 0.1411 |
| 2026-12-16 | fix-1 | glm-5.3 | no | 87096 | 1872 | 0 | 90304 | 0.1536 |
| 2026-12-16 | audit | deepseek-v4.1-flash-1017 | no | 167779 | 17866 | 0 | 705280 | 0.0760 |

Total: $0.5031. Prices: huawei line, as measured by its adapter. Providers serve the current version of each model id, so the date tells which version answered; versions, launch stages and price sources per line are in the factory's model register (docs/MODELS.md).

### Run summary

| Field | Value |
|---|---|
| Configuration | config-3 |
| Generation model | deepseek-v4.1-flash-1017 |
| Generation effort | high |
| Fix rounds | 1 |
| Elapsed (queue to ready) | 170.8 min |

| Round | Gate results |
|---|---|
| 0 | format ok, lint ok, semgrep ok, tests ok, docs ok, secrets ok, audit ok, osv ok |
| 1 | format ok, lint ok, semgrep ok, tests ok, docs ok, secrets ok, audit ok, osv ok |
