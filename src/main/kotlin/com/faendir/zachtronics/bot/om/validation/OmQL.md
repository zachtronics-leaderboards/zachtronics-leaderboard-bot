# OmQL

OmQL is the overengineered query language for filtering and selecting Opus Magnum records.

## Elements syntax

- `X`: Select records with the minimum value of metric `X`.
- `(XYZ)`: Select records on the Pareto frontier of metrics `X`, `Y`, and `Z`.
- `{X=val}`: Select records where the inner expression is true, in this case if metric `X` equals `val`.

Overlap is treated specially, if the query starts with `O` constraints are removed
(as opposed to minimizing O, aka forcing non overlap).
If no Overlap-related constraint or minimization is specified, `{O=false}` is added automatically.

## Metrics syntax

- `C`/`C@V`/`G@0`/`R@INF`/`B@∞`: Native metrics (see below).
- `[A*B]`: Define a custom metric. Can be used anywhere a native metric could, e.g. `{[A+B]<100}` or `[A*B]`.
- `"omsim expression"`: Call any valid [Omsim metric](https://events.critelli.technology/static/metrics.html),
  with some restrictions to avoid excessive computation.
- `true`/`false`: Boolean constants.
- `123`: Numeric constants.
- `null`: Value of untracked metrics, like B in production.

Metrics are identified by their display names (e.g., `C`, `G`, `A`, `R`, `L`, `I`), common aliases are supported.
The measure point can be appended to a metric name to disambiguate them or just because (e.g. `A@INF`, `C@V`).

Custom metrics and expressions support the following operators. Precedence can be overridden by nesting `[]`:

- Logical: `&&`, `||`, `!`
- Comparison: `=`/`==`, `!=`, `<`, `>`, `<=`, `>=`
- Arithmetic: `+`, `-`, `*`, `/`, `%`, `**`
- Functions: `abs/log/exp(x)`, `min/max(a,b)`

## Examples

- `GC{A<8}`: Among records with minimum Cost then minimum Cycles, filter for Area < 8.
- `(C Sum)`: Find the Pareto frontier of Cycles and Sum.
- `{[C+G]<500}A@V`: Among records where Cost + Cycles < 500, find the minimum Area.
- `[C*G]`: Find the record(s) with the minimum product of Cost and Cycles.
- `{"parts of type bonder-speed"=0}H@INF`: Pretend tribonders do not exist, find the minimum Height @INF.
