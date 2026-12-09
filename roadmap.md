# Organic Processing — Development Roadmap

> Status: planning/specification stage. This roadmap records confirmed design decisions and separates unresolved mechanics from implementation tasks. No implementation details or balance values are treated as final unless explicitly confirmed.

## Project baseline

- Target: Minecraft 1.21.1 with NeoForge.
- Core theme: industrial organic processing, plastic production, plasma heating, and renewable ore recovery.
- Processing uses FE-powered machines.
- Fluids are supported; **gases are not part of the design**.

## Phase 1 — Finalize core specifications

- [ ] Consolidate the complete mod specification and registry list.
- [ ] Finalize machine inputs, outputs, recipes, processing times, and FE costs.
- [ ] Finalize item and fluid names, uses, and progression.
- [ ] Decide machine inventory, fluid tank, upgrade, and configuration conventions.
- [ ] Define data/configuration formats and compatibility expectations.

## Phase 2 — Plasma heating system specification

### Confirmed architecture

- The Plasma Controller is a single universal, non-tiered **control and input block**. It does not generate heat.
- Plasma-HeatGen blocks are the heat-generating components and consume FE.
- The heating array is a flat, one-block-thick square on the horizontal plane. The controller occupies its exact centre.
- Supported array sizes are any odd square size, n × n, where n >= 3. The remaining n² - 1 positions are HeatGen positions.
- Mixed HeatGen tiers may be used in one array.
- All chunks required for array validation and operation must be loaded. An unloaded required chunk prevents normal operation; it must not be treated as proof that a block is missing.
- HeatGen blocks have three tiers: Basic (750°C), Advanced (1,500°C), and Ultra (3,000°C).
- Heating coils also have three corresponding tiers.
- Heat-Containment Blocks have three tiers: Basic (750°C), Advanced (1,500°C), and Ultra (3,000°C).
- The containment tier sets the chamber's maximum temperature capacity. HeatGen tiers do not need to match containment tiers.
- Every Heat-Containment Block has six independently configurable sides (north, south, east, west, up, down), each open or sealed.
- Thermal efficiency is 100% for now.
- Delivered heat is constrained by the lowest applicable limit among the coil, HeatGen system, and containment. The precise aggregation rule for mixed HeatGen tiers remains to be specified.
- The Plasma Controller performs the calculations and manages/reports temperatures to machines; it is not a heat source.

### Thermal model

- [ ] Define the heat contribution equation for each HeatGen tier and the way mixed tiers combine.
- [ ] Define the coil's role in the heating calculation, temperature limit, and durability.
- [ ] Define the per-block (one Minecraft block = one metre) dissipation formula and tier-specific containment coefficients.
- [ ] Define chamber thermal capacity and how net heat changes chamber temperature over time.
- [ ] Define how open and sealed faces participate in heat-flow calculations.
- [ ] Define boundary and path traversal rules for connected containment blocks.
- [ ] Preserve the confirmed rule: an open path that reaches a space with neither adjacent Heat-Containment Blocks nor a heat source has an immediate zero-heat endpoint along that path.
- [ ] Define how multiple heat sources, connected chambers, and adjacent chambers interact.
- [ ] Define temperature update frequency, startup, shutdown, and behaviour when FE runs out.
- [ ] Define coil durability and replacement behaviour.
- [ ] Define behaviour during chunk unload/reload and whether chamber heat is retained, recalculated, or dissipated while unloaded.
- [ ] Define chamber shape validation and what happens when a boundary is incomplete.

## Phase 3 — Organic processing and plastic production

- [ ] Finalize accepted organic inputs and biomass yields.
- [ ] Finalize the biomass processing and fermentation recipes.
- [ ] Resolve the exact role and recipe placement of the Ethylene Refinery relative to the Dehydrator and Bio-Ethylene.
- [ ] Finalize fluid amounts, processing times, FE costs, and byproducts for each stage.
- [ ] Finalize catalyst behaviour, including whether catalysts are consumed, reusable, or converted to used catalysts.
- [ ] Finalize plastic progression: pellets, raw/refined plastic, sheets, plates, rods, casings, and reinforced plastic.
- [ ] Confirm which machines require heat and their minimum temperatures.

### Current intended machine temperature progression

| Machine | Heat requirement |
|---|---:|
| Biomass Processor | None |
| Fermenter | None |
| Ore Scrap Processor | None |
| Ore Separator | None |
| Dehydrator | 750°C |
| Ethylene Refinery | 1,500°C |
| Polymerizer | 3,000°C |

These requirements are the current design direction; recipes and balance values still need finalization.

## Phase 4 — Renewable ore recovery

- [ ] Finalize the Stone + Iron input recipe for Ore Scrap.
- [ ] Define the Ore Separator's processing time, FE cost, and output form.
- [ ] Implement the guaranteed-one-ore selection model using an unsigned 64-bit random value.
- [ ] Use half-open ranges: minimum inclusive, maximum exclusive ([min, max)).
- [ ] Ensure configured ranges partition the full unsigned 64-bit domain with no gaps or overlaps, so every roll selects exactly one eligible ore.
- [ ] Keep Coal Ore explicitly excluded.
- [ ] Define default ore weights/ranges and how rarity maps to range size.
- [ ] Decide how modded ores register and how pack makers configure weights/ranges.
- [ ] Decide any additional exclusions and whether output quantity or Fortune-style modifiers are supported.

## Phase 5 — Industrial materials and progression

- [ ] Finalize material progression for steel, circuits, machine frames, plasma components, and containment materials.
- [ ] Finalize crafting recipes and unlock progression for each machine and heating tier.
- [ ] Check that the 750°C, 1,500°C, and 3,000°C milestones fit the intended early-, mid-, and endgame progression.

## Phase 6 — Implementation

- [ ] Establish the NeoForge mod structure, registries, data generation, and configuration.
- [ ] Implement shared machine infrastructure (FE, item/fluid handling, recipe processing, persistence, and menus).
- [ ] Implement organic processing machines and recipes.
- [ ] Implement the Plasma Controller, array validation, HeatGens, coils, containment configuration, and thermal simulation.
- [ ] Implement Ore Scrap and the Ore Separator's weighted ore selection.
- [ ] Add descriptions, tooltips, feedback, and configuration screens.

## Phase 7 — Testing and balancing

- [ ] Test array validation for multiple odd square sizes, mixed HeatGen tiers, and chunk boundaries.
- [ ] Test containment side configuration, chamber detection, heat paths, and dissipation.
- [ ] Test thermal caps for every coil/HeatGen/containment tier combination.
- [ ] Test chunk unload/reload, power loss, coil depletion, and incomplete structures.
- [ ] Test ore range boundaries, including zero and the upper end of the unsigned 64-bit domain.
- [ ] Test recipe progression, FE costs, throughput, and renewable resource balance.
- [ ] Test compatibility with other mods' ores and fluids where supported.

## Open design questions

The following are intentionally not invented or locked in by this roadmap:

1. Exact HeatGen contribution and mixed-tier aggregation formula.
2. Exact coil calculation and durability model.
3. Per-tier containment dissipation coefficients and full thermal equation.
4. Chamber geometry, boundary validation, and interactions between multiple heat sources/chambers.
5. Chamber temperature behaviour while chunks are unloaded.
6. Final machine recipes, yields, processing times, and FE costs.
7. Ethylene Refinery's precise role in the plastic chain.
8. Ore Scrap recipe, ore weights/ranges, output form, and modded-ore configuration.
9. Final item/fluid registry and crafting progression.

---

**Roadmap note:** This is a living design document. Confirmed mechanics should be updated here as decisions are made; provisional examples and unapproved balance suggestions should not be presented as settled requirements.
