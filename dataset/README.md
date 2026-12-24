# Chronicle — course dataset v1

This is a new, completely fictional developer's notebook for **Beyond RAG:
Building and Evaluating Intelligent Knowledge Assistants with Spring AI**.
It is independent of the original Chronicle proof-of-concept dataset. All
project histories, personal observations, log snippets and URLs are synthetic.
No actual passwords, API keys or private notes are included.

## Layout

- notes/YYYY-MM-DD.md: daily Markdown, 120 unique dates (30 per year, 2023–2026).
  First: 2023-01-07. Last: 2026-12-18.
- evaluation/development-questions.json: 30 labeled cases, including four
  explicit-date/range cases and 26 natural-language questions.
- evaluation/development-questions-only.json: matching IDs and question text,
  with labels, answers and evidence removed.
- evaluation/holdout-questions.json: 10 separate labeled questions.
- evaluation/holdout-questions-only.json: matching question-only input.
- evaluation/conversation-scenarios.json: five independent three-turn scenarios.

Notes vary from short paragraphs to longer multi-topic entries with headings,
inline identifiers and indented code. There is no enforced metadata format or
required project heading. The filename is the source date. Only import files
under notes/. Never index this README or evaluation files.

## Main project threads

| Project | Purpose |
| --- | --- |
| Sentinel | Endpoint uptime checks and incident notifications |
| Dockyard | Reproducible developer containers and workshop compose setup |
| TraceLens | Offline log grouping, filtering and export |
| TestPilot | Suggested integration tests, intentionally human-reviewed |
| DocSync | Documentation search and knowledge assistant experiments |
| LinkShelf | Bookmark capture and quick lookup |

Sentinel Jobs deliberately sounds like Sentinel but is a different idea.
Older sketches, changing constraints, unfinished work, personal observations,
and similar terms across projects test whether retrieval can find evidence
rather than always preferring recent documents. No actual benchmark results
are claimed by this dataset.

## Evaluation ground truth

Each labeled question contains:
- id: stable question identifier
- type: date, date_range, exact, keyword, semantic, history, temporal or unanswerable
- question: natural-language input
- expected_answer: human-authored reference answer, not exact-match text
- required_source_dates: target dates for full evidence coverage
- optional_source_dates: other useful or corroborating dates (not exhaustive)
- unsupported_or_incorrect_claims: examples to flag during answer review

Use the question-only JSON as the input for the system under test; labels,
answers and required dates belong only to the evaluator. The scenarios also
contain expected behavior for the evaluator; send only message per turn.

## Suggested use in the course

1. Lesson 2.1: inspect Markdown and filenames; do not introduce benchmark code.
2. Import notes into the chronological knowledge store.
3. Lesson 2.7: inspect development questions and evidence.
4. Lesson 2.9: run explicit-date and range questions D01–D04 as a separate
   date-retrieval test. Derive the date bounds from the question rather than
   using the expected source dates.
5. Modules 3–6: compare retrieval strategies on Q01–Q26 using the same corpus
   and the same fixed distinct-date result budget. Do not automatically give
   a strategy the ground truth or question type. Use stable tie-breaking.
6. Modules 7–9: evaluate the assistant's actual retrieved passages and cited
   sources. Report tool calls, distinct retrieved dates and latency alongside
   evidence recall, because the agent can use a flexible retrieval budget.
7. Use conversation scenarios in Module 8, resetting memory between scenarios.
   Ask follow-ups in order and only pass the messages, not reference behavior.
8. Reserve H01–H10 until final evaluation. Avoid tuning on holdout answers.
   The holdout is a small teaching example, not proof of generalization.

### Metric convention

At the note-date level, deduplicate results before calculating Recall@K and MRR.
Recall@K = required dates retrieved in the first K distinct notes / required dates.
MRR@K = reciprocal rank of the first required date (0 if none in the first K).
Average these per question over cases with at least one required date.
If precision is reported, count required and optional dates as relevant and
divide by the number of returned distinct dates (0 for an empty result on an
answerable query). Optional relevance labels are incomplete, so interpret
precision as an annotated lower-bound indicator rather than exhaustive truth.
Do not equate retrieval recall with answer accuracy.

Q25 and H09 have no required sources; exclude them from recall and MRR and
check abstention separately. Q26 has an evidence-backed negative answer;
include it in source retrieval metrics and check that no provider is invented.
A later note may independently support an answer, even if it omits historical
detail. Required dates measure the intended evidence set, not the only possible
correct answer. If review uncovers an equally valid source, revise the labels
in a versioned update before making comparisons.

All dates use ISO YYYY-MM-DD. For relative-date demonstrations, use
2026-12-18 as the notebook reference date, regardless of the real current date.
No retrieval or model benchmark has been run against this dataset yet.
