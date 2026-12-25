# leetcode-solutions-n8n

<p align="center">
  <a href="https://github.com/arey-pranay/leetcode-solutions-n8n/stargazers"><img src="https://img.shields.io/github/stars/arey-pranay/leetcode-solutions-n8n?style=social" alt="Stars"></a>
  <img src="https://img.shields.io/badge/LeetCode-000000?style=for-the-badge&logo=leetcode&logoColor=FFA116" alt="LeetCode" />
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/n8n-EA4B71?style=for-the-badge&logo=n8n&logoColor=white" alt="n8n" />
</p>

<p align="center">
  <b>A mapped interview gym — not a dump of files.</b><br/>
  Java solutions + AI study guides, filed the way you actually prepare:<br/>
  <a href="https://www.techinterviewhandbook.org/grind75">Grind 75</a> ·
  <a href="https://leetcode.com/studyplan/top-interview-150/">Top Interview 150</a> ·
  MAANG frequency · daily · design · SQL · classics.
</p>

<p align="center">
  <img src="https://img.shields.io/github/languages/top/arey-pranay/leetcode-solutions-n8n" alt="Top language" />
  <img src="https://img.shields.io/github/repo-size/arey-pranay/leetcode-solutions-n8n" alt="Repo size" />
  <img src="https://img.shields.io/github/last-commit/arey-pranay/leetcode-solutions-n8n" alt="Last commit" />
  <img src="https://img.shields.io/badge/writeups-786-blue" alt="786 writeups" />
  <img src="https://img.shields.io/badge/unique%20slugs-427-informational" alt="427 slugs" />
  <img src="https://img.shields.io/badge/cross--track-231-success" alt="231 overlaps" />
</p>

<p align="center">
  <a href="#start-here-60-seconds"><b>Start here</b></a> ·
  <a href="#why-star-this-repo"><b>Why star?</b></a> ·
  <a href="#study-paths"><b>Roadmaps</b></a> ·
  <a href="#map-of-the-gym"><b>Directory map</b></a> ·
  <a href="#full-unique-catalog--427-slugs"><b>All 427 problems</b></a>
</p>

---

## Table of contents

| Section | What you get |
|---|---|
| [Why this exists](#why-this-repo-exists) | Philosophy vs. typical solution repos |
| [Why star this repo](#why-star-this-repo) | Bookmark value for newcomers |
| [Start here (60 seconds)](#start-here-60-seconds) | Pick your entry point |
| [How this compares](#how-this-compares-to-other-leetcode-repos) | Feature matrix |
| [Anatomy of one problem](#anatomy-of-one-problem) | README skeleton + examples |
| [Map of the gym](#map-of-the-gym) | Tree + cross-track graph |
| [Study paths](#study-paths) | Grind 75 · Top 150 · MAANG · more |
| [Track indexes](#track-indexes) | Deep links by folder |
| [12-minute study loop](#how-to-use-a-writeup-in-12-minutes) | Revision ritual |
| [Full catalog](#full-unique-catalog--427-slugs) | Every slug → best first read |
| [Contributing](#contributing) | How to add problems |

---

## Why this repo exists

Most LeetCode folders are a pile of `.java` files named after the last contest. This one is a **curriculum graph**.

The same problem can live in more than one track on purpose. `lru-cache` is not “done” when it compiles — it is a **design** question, a **linked-list** question, a **Grind 75 week 9** question, and a **Top 150** question. Here those identities sit next to each other, each with the same study-guide skeleton: intuition, algorithm, pitfalls, interview talk-track, similar problems.

The **`n8n`** in the name is the pipeline idea: turn a solution into a **revision artifact**, then file it under the lists interviewers actually use.

| Stat | Meaning |
|---:|---|
| **786** problem folders | each with a `README.md` study guide |
| **779** `solution.java` files | plus **8** `solution.js` |
| **427** unique LeetCode slugs | folder name = LeetCode URL slug |
| **231** slugs in 2+ tracks | overlap is the navigation index |

---

## Why star this repo

Star it if you want **one bookmark** instead of five scattered lists:

1. **Official lists, pre-mapped** — [`grind75/12w`](grind75/12w) and [`top150`](top150) with full writeups.
2. **Company-pressure shelf** — [`MAANG/freq/1`](MAANG/freq/1) through [`freq/5`](MAANG/freq/5) (**108** problems).
3. **Pattern library** — [`mindBlown`](mindBlown), [`WOW`](WOW), [`classic`](classic), [`classix`](classix).
4. **Other rounds** — [`designQuest`](designQuest), [`dbQuest`](dbQuest), [`mock/layrs`](mock/layrs).
5. **Zero install** — clone, read, paste Java into [LeetCode](https://leetcode.com/) to verify.

---

## Start here (60 seconds)

| If you are… | Open this | Why |
|---|---|---|
| Starting a 12-week sprint | [`grind75/12w`](grind75/12w) | Matches [Grind 75](https://www.techinterviewhandbook.org/grind75) pacing |
| Covering topics systematically | [`top150`](top150) | Mirrors [Top Interview 150](https://leetcode.com/studyplan/top-interview-150/) |
| Hunting company-style hards | [`MAANG/freq`](MAANG/freq) | Tiers **1 → 5** (lower = higher pressure in this collection) |
| Chasing famous tricks | [`mindBlown`](mindBlown) · [`WOW`](WOW) · [`classic`](classic) | Pattern-first shelves |
| Daily streak | [`dailyQues`](dailyQues) | Months `03`–`12` |
| LLD / caches / streams | [`designQuest`](designQuest) | Design-shaped grouping |
| SQL round | [`dbQuest`](dbQuest) | Joins, aggregates, windows |
| Timed mock | [`mock/layrs`](mock/layrs) | 13 problems, ~90 minutes |
| Traversal craft | [`classix`](classix) | Morris, views, BIT bonus |
| By difficulty only | [`problems`](problems) | Easy / medium / hard overflow |

```text
grind75 (reps) → top150 (topics) → MAANG/freq (pressure)
        → mindBlown / WOW (aha) → designQuest + dbQuest + mock
```

---

## How this compares to other LeetCode repos

| | Typical repo | **This repo** |
|---|---|---|
| Layout | By date or contest | By **interview lists + patterns** |
| README | Often missing | **Full study guide** per problem |
| Duplicates | Accidental | **Intentional** cross-track index |
| Design / SQL | Rare | [`designQuest`](designQuest), [`dbQuest`](dbQuest) |
| Company hards | Random `hard/` | [`MAANG/freq`](MAANG/freq) tiers |
| Next problem | You guess | **Similar Problems** + catalog below |

---

## Anatomy of one problem

Every writeup is meant to be **re-read the night before**, not reverse-engineered from code.

```text
slug/
  README.md          # study guide (source of truth)
  solution.java      # what you submit
  solution.js        # rare alternate
```

| # | Section | Purpose |
|---:|---|---|
| 1 | Header | Difficulty, tags, time/space |
| 2 | Solution | Submit-ready code |
| 3 | Quick revision | One-screen recap |
| 4 | Intuition | Verbal “aha” |
| 5 | Algorithm | Steps before coding |
| 6 | Concept to remember | Reusable pattern |
| 7 | Common mistakes | 45-minute failure modes |
| 8 | Complexity | When memoization misleads |
| 9 | Commented code | Line narration |
| 10 | Interview tips | Talk track |
| 11 | Revision checklist | Pre-mock ticks |
| 12 | Similar problems | **Graph edge** to next node |

**Examples:** Kadane [`classic/kadane/maximum-subarray`](classic/kadane/maximum-subarray) · DP [`top150/mddp/interleaving-string`](top150/mddp/interleaving-string) · SQL [`dbQuest/sql-1/combine-two-tables`](dbQuest/sql-1/combine-two-tables) · Design [`mindBlown/lru-cache`](mindBlown/lru-cache)

---

## Map of the gym

```text
leetcode-solutions-n8n
├── grind75/12w/01..12        67  — Grind 75 spine
├── top150/                  147  — 21 topic shelves
├── MAANG/freq/1..5          108  — company frequency tiers
├── mindBlown/               117  — pattern / “wow” shelf
├── WOW/                     136  — large pattern set
├── dailyQues/03..12         121  — daily by calendar month
├── expidition/01..09         25  — expedition batches
├── mock/layrs                13  — mock pack
├── designQuest/               9  — Cache, streaming, CDOS, DSD, business
├── dbQuest/                  10  — sql-1 / fna / gna
├── classix/                  12  — traversals, Morris, views
├── classic/                   4  — Fenwick, Kadane, Moore
├── problems/                 16  — easy / medium / hard overflow
└── topInterview/              1  — extra interview slug
```

### How tracks connect

The same slug is **copied into every list it belongs to**. That is the index.

```mermaid
flowchart TB
  subgraph lists [Interview lists]
    G[grind75/12w]
    T[top150]
    M[MAANG/freq]
  end
  subgraph sparks [Pattern shelves]
    MB[mindBlown]
    W[WOW]
    C[classic / classix]
  end
  subgraph other [Other rounds]
    D[designQuest]
    DB[dbQuest]
    DQ[dailyQues]
    MK[mock/layrs]
  end
  G --> MB
  T --> MB
  M --> W
  M --> MB
  D --> MB
  DQ --> MB
  C --> T
```

### Highest-degree nodes

| Tracks | Slug | Canonical read |
|---:|---|---|
| 6 | `lru-cache` | [`mindBlown/lru-cache`](mindBlown/lru-cache) |
| 5 | `generate-parentheses` | [`mindBlown/generate-parentheses`](mindBlown/generate-parentheses) |
| 5 | `basic-calculator` | [`mindBlown/basic-calculator`](mindBlown/basic-calculator) |
| 5 | `binary-tree-maximum-path-sum` | [`mindBlown/binary-tree-maximum-path-sum`](mindBlown/binary-tree-maximum-path-sum) |
| 5 | `design-add-and-search-words-data-structure` | [`mindBlown/design-add-and-search-words-data-structure`](mindBlown/design-add-and-search-words-data-structure) |
| 5 | `find-median-from-data-stream` | [`mindBlown/find-median-from-data-stream`](mindBlown/find-median-from-data-stream) |
| 5 | `median-of-two-sorted-arrays` | [`mindBlown/median-of-two-sorted-arrays`](mindBlown/median-of-two-sorted-arrays) |
| 5 | `merge-intervals` | [`mindBlown/merge-intervals`](mindBlown/merge-intervals) |
| 5 | `merge-k-sorted-lists` | [`mindBlown/merge-k-sorted-lists`](mindBlown/merge-k-sorted-lists) |
| 5 | `minimum-window-substring` | [`mindBlown/minimum-window-substring`](mindBlown/minimum-window-substring) |
| 5 | `remove-nth-node-from-end-of-list` | [`mindBlown/remove-nth-node-from-end-of-list`](mindBlown/remove-nth-node-from-end-of-list) |
| 5 | `trapping-rain-water` | [`mindBlown/trapping-rain-water`](mindBlown/trapping-rain-water) |

`lru-cache` star (memorize this wiring):

```text
designQuest/Cache/lru-cache
expidition/01/lru-cache
grind75/12w/09/lru-cache
mindBlown/lru-cache
problems/medium/lru-cache
top150/linked/lru-cache
```

---

## Study paths

Career-shaped syllabus: lists people rerun every interview cycle.

### Path A — 12 weeks (Grind 75)

Work [`grind75/12w`](grind75/12w) in order. Once a week: timed mock, then read the study guide.

| Week | Problems |
|---|---|
| [01](grind75/12w/01) | `01-matrix`, `3sum`, `insert-interval`, `k-closest-points-to-origin`, `longest-substring-without-repeating-characters`, `maximum-subarray` |
| [02](grind75/12w/02) | `binary-tree-level-order-traversal`, `clone-graph`, `coin-change`, `course-schedule`, `evaluate-reverse-polish-notation`, `implement-trie-prefix-tree` |
| [03](grind75/12w/03) | `min-stack`, `number-of-islands`, `product-of-array-except-self`, `rotting-oranges`, `search-in-rotated-sorted-array`, `validate-binary-search-tree` |
| [04](grind75/12w/04) | `combination-sum`, `lowest-common-ancestor-of-a-binary-tree`, `minimum-window-substring`, `permutations`, `time-based-key-value-store` |
| [05](grind75/12w/05) | `find-median-from-data-stream`, `serialize-and-deserialize-binary-tree`, `sort-colors` |
| [06](grind75/12w/06) | `binary-tree-right-side-view`, `partition-equal-subset-sum`, `spiral-matrix`, `string-to-integer-atoi`, `subsets`, `word-break` |
| [07](grind75/12w/07) | `basic-calculator`, `longest-palindromic-substring`, `maximum-profit-in-job-scheduling`, `word-ladder` |
| [08](grind75/12w/08) | `construct-binary-tree-from-preorder-and-inorder-traversal`, `container-with-most-water`, `largest-rectangle-in-histogram`, `letter-combinations-of-a-phone-number`, `unique-paths` |
| [09](grind75/12w/09) | `find-all-anagrams-in-a-string`, `lru-cache`, `minimum-height-trees`, `task-scheduler`, `word-search` |
| [10](grind75/12w/10) | `daily-temperatures`, `gas-station`, `group-anagrams`, `house-robber`, `next-permutation`, `valid-sudoku` |
| [11](grind75/12w/11) | `design-add-and-search-words-data-structure`, `find-the-duplicate-number`, `maximum-product-subarray`, `pacific-atlantic-water-flow`, `remove-nth-node-from-end-of-list` |
| [12](grind75/12w/12) | `binary-tree-maximum-path-sum`, `course-schedule-ii`, `decode-string`, `longest-consecutive-sequence`, `maximum-frequency-stack`, `odd-even-linked-list`, `path-sum-ii`, `rotate-array`, `swap-nodes-in-pairs`, `top-k-frequent-words` |

### Path B — topic shelves (Top Interview 150)

| Shelf | Count | Folder |
|---|---:|---|
| Arrays / strings | 22 | [`top150/arr-str`](top150/arr-str) |
| Trees | 20 | [`top150/trees`](top150/trees) |
| Linked lists | 11 | [`top150/linked`](top150/linked) |
| Graphs | 9 | [`top150/graphs`](top150/graphs) |
| Hash maps | 9 | [`top150/hashmap`](top150/hashmap) |
| Multidimensional DP | 9 | [`top150/mddp`](top150/mddp) |
| Binary search | 7 | [`top150/binary-search`](top150/binary-search) |
| Stack | 6 | [`top150/stack`](top150/stack) |
| Two pointers | 6 | [`top150/two-pointer`](top150/two-pointer) |
| Backtracking | 6 | [`top150/backtracking`](top150/backtracking) |
| DP (1D) | 5 | [`top150/dp`](top150/dp) |
| Matrix | 5 | [`top150/matrix`](top150/matrix) |
| Math | 5 | [`top150/math`](top150/math) |
| Bits | 5 | [`top150/bits`](top150/bits) |
| Intervals | 4 | [`top150/intervals`](top150/intervals) |
| Divide & conquer | 4 | [`top150/divide-conquer`](top150/divide-conquer) |
| Sliding window | 4 | [`top150/sliding`](top150/sliding) |
| Heap | 4 | [`top150/heap`](top150/heap) |
| Tries | 3 | [`top150/tries`](top150/tries) |
| Kadane | 2 | [`top150/kadane`](top150/kadane) |
| Extra | 1 | [`top150/mindBlown`](top150/mindBlown) |

### Path C — MAANG frequency

| Bucket | Count | Role | Sample entry |
|---:|---:|---|---|
| [`freq/1`](MAANG/freq/1) | 47 | Deepest / rare hards | [`burst-balloons`](MAANG/freq/1/burst-balloons), [`super-egg-drop`](MAANG/freq/1/super-egg-drop) |
| [`freq/2`](MAANG/freq/2) | 26 | Strong signal | [`bus-routes`](MAANG/freq/2/bus-routes), [`lfu-cache`](MAANG/freq/2/lfu-cache) |
| [`freq/3`](MAANG/freq/3) | 8 | Recurring classics | [`n-queens`](MAANG/freq/3/n-queens), [`sliding-puzzle`](MAANG/freq/3/sliding-puzzle) |
| [`freq/4`](MAANG/freq/4) | 16 | Known hards | [`regular-expression-matching`](MAANG/freq/4/regular-expression-matching), [`sudoku-solver`](MAANG/freq/4/sudoku-solver) |
| [`freq/5`](MAANG/freq/5) | 11 | Staple hards | [`trapping-rain-water`](MAANG/freq/5/trapping-rain-water), [`word-search-ii`](MAANG/freq/5/word-search-ii) |

### Path D — other rounds & second lap

| Goal | Where |
|---|---|
| Design | [`designQuest/Cache`](designQuest/Cache) → [`streaming`](designQuest/streaming) → [`dsd`](designQuest/dsd) → [`cdos`](designQuest/cdos) → [`business`](designQuest/business) |
| SQL | [`dbQuest/sql-1`](dbQuest/sql-1) → [`fna`](dbQuest/fna) → [`gna`](dbQuest/gna) |
| Mock | [`mock/layrs`](mock/layrs) |
| Classics | Fenwick, Kadane, Moore under [`classic/`](classic) |
| Second lap | Re-mock **highest-degree** slugs → `MAANG/freq/2–3` → skim [`WOW`](WOW) avoids → full [`designQuest`](designQuest) |

---

## Track indexes

### `classic` — named algorithms

| Pattern | Problem |
|---|---|
| Fenwick / BIT | [`count-of-smaller-numbers-after-self`](classic/fenwickTree/count-of-smaller-numbers-after-self) |
| Kadane | [`maximum-subarray`](classic/kadane/maximum-subarray) |
| Moore voting | [`majority-element`](classic/moore-voting/majority-element), [`count-subarrays-with-majority-element-i`](classic/moore-voting/count-subarrays-with-majority-element-i) |

### `classix` — traversal & views

| Area | Contents |
|---|---|
| [`classix/binary-tree`](classix/binary-tree) | Level / in / pre order, zigzag, Morris, vertical order |
| [`classix/binary-tree/GFG`](classix/binary-tree/GFG) | Top, bottom, left, right, boundary views |
| [`classix/bonus`](classix/bonus) | BIT — [`range-sum-query-mutable`](classix/bonus/range-sum-query-mutable) |

### `designQuest`

| Area | Problems |
|---|---|
| Cache | [`lru-cache`](designQuest/Cache/lru-cache), [`lfu-cache`](designQuest/Cache/lfu-cache) |
| Streaming | [`data-stream-as-disjoint-intervals`](designQuest/streaming/data-stream-as-disjoint-intervals), [`kth-largest-element-in-a-stream`](designQuest/streaming/kth-largest-element-in-a-stream), [`stream-of-characters`](designQuest/streaming/stream-of-characters) |
| DSD | [`insert-delete-getrandom-o1-duplicates-allowed`](designQuest/dsd/insert-delete-getrandom-o1-duplicates-allowed) |
| CDOS | [`range-frequency-queries`](designQuest/cdos/range-frequency-queries), [`subrectangle-queries`](designQuest/cdos/subrectangle-queries) |
| Business | [`simple-bank-system`](designQuest/business/simple-bank-system) |

### `dbQuest`

| Set | Problems |
|---|---|
| sql-1 | [`combine-two-tables`](dbQuest/sql-1/combine-two-tables), [`customer-placing-the-largest-number-of-orders`](dbQuest/sql-1/customer-placing-the-largest-number-of-orders), [`employees-earning-more-than-their-managers`](dbQuest/sql-1/employees-earning-more-than-their-managers), [`find-customer-referee`](dbQuest/sql-1/find-customer-referee), [`not-boring-movies`](dbQuest/sql-1/not-boring-movies) |
| fna | [`classes-with-at-least-5-students`](dbQuest/fna/classes-with-at-least-5-students), [`customer-placing-the-largest-number-of-orders`](dbQuest/fna/customer-placing-the-largest-number-of-orders), [`monthly-transactions-i`](dbQuest/fna/monthly-transactions-i), [`user-activity-for-the-past-30-days-i`](dbQuest/fna/user-activity-for-the-past-30-days-i) |
| gna | [`students-and-examinations`](dbQuest/gna/students-and-examinations) |

### `expidition` (batches `01`–`09`)

| Batch | Problems |
|---|---|
| [01](expidition/01) | `house-robber`, `lru-cache`, `merge-intervals` |
| [02](expidition/02) | `generate-parentheses`, `number-of-islands`, `rotting-oranges` |
| [03](expidition/03) | `best-time-to-buy-and-sell-stock`, `course-schedule`, `number-of-visible-people-in-a-queue` |
| [04](expidition/04) | `cinema-seat-allocation`, `maximum-product-subarray`, `product-of-array-except-self` |
| [05](expidition/05) | `merge-k-sorted-lists`, `minimum-operations-to-reduce-an-integer-to-0`, `subarray-sum-equals-k` |
| [06](expidition/06) | `maximum-product-of-splitted-binary-tree`, `remove-all-adjacent-duplicates-in-string-ii`, `valid-parentheses` |
| [07](expidition/07) | `group-anagrams`, `median-of-two-sorted-arrays`, `minimum-remove-to-make-valid-parentheses`, `trapping-rain-water` |
| [08](expidition/08) | `top-k-frequent-elements` |
| [09](expidition/09) | `sliding-window-maximum`, `top-k-frequent-elements` |

### `dailyQues` (months `03`–`12`)

| Month | Count | Link |
|---:|---:|---|
| 03 | 7 | [`dailyQues/03`](dailyQues/03) |
| 04 | 7 | [`dailyQues/04`](dailyQues/04) |
| 05 | 19 | [`dailyQues/05`](dailyQues/05) |
| 06 | 19 | [`dailyQues/06`](dailyQues/06) |
| 07 | 16 | [`dailyQues/07`](dailyQues/07) |
| 08 | 10 | [`dailyQues/08`](dailyQues/08) |
| 09 | 13 | [`dailyQues/09`](dailyQues/09) |
| 10 | 17 | [`dailyQues/10`](dailyQues/10) |
| 11 | 12 | [`dailyQues/11`](dailyQues/11) |
| 12 | 1 | [`dailyQues/12`](dailyQues/12) |

### `mock/layrs`

[`bitwise-and-of-numbers-range`](mock/layrs/bitwise-and-of-numbers-range) · [`construct-binary-tree-from-preorder-and-inorder-traversal`](mock/layrs/construct-binary-tree-from-preorder-and-inorder-traversal) · [`find-minimum-in-rotated-sorted-array`](mock/layrs/find-minimum-in-rotated-sorted-array) · [`koko-eating-bananas`](mock/layrs/koko-eating-bananas) · [`longest-increasing-subsequence`](mock/layrs/longest-increasing-subsequence) · [`lowest-common-ancestor-of-a-binary-search-tree`](mock/layrs/lowest-common-ancestor-of-a-binary-search-tree) · [`maximum-subarray`](mock/layrs/maximum-subarray) · [`merge-intervals`](mock/layrs/merge-intervals) · [`palindromic-substrings`](mock/layrs/palindromic-substrings) · [`remove-nth-node-from-end-of-list`](mock/layrs/remove-nth-node-from-end-of-list) · [`single-number-ii`](mock/layrs/single-number-ii) · [`word-break`](mock/layrs/word-break) · [`word-search`](mock/layrs/word-search)

### `problems/` · `topInterview` · large shelves

| Level | Folder |
|---|---|
| Easy / medium / hard | [`problems/easy`](problems/easy) · [`problems/medium`](problems/medium) · [`problems/hard`](problems/hard) (`bus-routes`, etc.) |
| Extra interview | [`topInterview/remove-duplicates-from-sorted-list-ii`](topInterview/remove-duplicates-from-sorted-list-ii) |
| Browse | [`mindBlown/`](mindBlown) (117) · [`WOW/`](WOW) (136) · [`MAANG/freq/`](MAANG/freq) (108) |

---

## Languages and conventions

| Kind | Count | Notes |
|---|---:|---|
| `README.md` | 786+ | Study guide per problem (+ this file) |
| `solution.java` | 779 | Default submit language |
| `solution.js` | 8 | Select problems in `WOW`, `grind75`, `MAANG`, … |
| SQL | in `dbQuest` READMEs | PostgreSQL-style queries |
| Folder names | LeetCode slugs | `trapping-rain-water`, not problem number |

- Tracks keep in-tree spelling: `expidition`, `dailyQues`, `dbQuest`, `mindBlown`.
- Same slug in two tracks = **two study copies**, not symlinks. Prefer [`mindBlown/`](mindBlown) for punchy guides; [`top150/<topic>/`](top150) for syllabus slots; [`MAANG/freq/`](MAANG/freq) for pressure framing.
- Difficulty in READMEs may differ from LeetCode — trust the site when they disagree.

---

## How to use a writeup in 12 minutes

1. Hide the code. Restate the problem and name the pattern.  
2. Write the state (`i`, `j`, heap, rolling sum).  
3. Unhide **Algorithm** — recite complexity.  
4. Open `solution.java` and trace one example.  
5. Follow **Similar Problems**.  
6. Read the `MAANG/freq` or `designQuest` copy last if present.

---

## FAQ

**Do I need n8n?** No — static Markdown + Java. `n8n` describes how guides were produced.

**Why duplicate folders?** So you can enter from the list you are studying. Bookmark via the catalog **canonical path**.

**Can I contribute Python?** Java-first; match existing README sections.

---

## Clone

```bash
git clone https://github.com/arey-pranay/leetcode-solutions-n8n.git
cd leetcode-solutions-n8n
```

No build step. Open any `README.md`. Paste into [LeetCode](https://leetcode.com/) to verify.

---

## Full unique catalog — 427 slugs

<details>
<summary><b>Expand — every slug, track count, canonical first read</b></summary>

<!-- catalog:generated -->

| Slug | Tracks | Canonical path |
|---|---:|---|