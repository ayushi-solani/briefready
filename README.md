# BriefReady (Team CodeOfDuty)
Turns a pasted project request into an editable, evidence-backed brief.

## Run
Needs Java 17 and Maven. Set the `GEMINI_API_KEY` environment variable, then:
`mvn spring-boot:run` and open http://localhost:8080

## Deploy
Push to GitHub, create a Docker web service on a host such as Render, and add `GEMINI_API_KEY` as a secret.
Live link: TO ADD

## Architecture
Browser (React) -> POST /api/analyse (Spring Boot) -> Gemini API -> Validator.java -> browser (localStorage)

## Technical decisions
- Code checks every quote; an item without a matching quote cannot be Confirmed.
- A fixed checklist finds missing topics. The model tags each item's topic, so tags can be wrong.
- Questions are built from rules, so they are predictable.
- React loads from a CDN with no separate frontend build, giving one deployable service.
- localStorage instead of a database: no accounts, one browser only.

## Services, models and libraries
Google Gemini API (model alias `gemini-flash-latest`, override with `GEMINI_MODEL`), Spring Boot 3.5.0, React 18.3.1, Babel standalone 7.26.4, cdnjs. No datasets or templates.
AI assistance: an AI assistant (Claude) helped draft the code and documentation.

## Contribution
Ayushi Solani (solo): TO ADD what you did yourself (testing, changes, deployment).

## Known limitations
Verbatim quotes do not guarantee correct interpretation. The vague-word list is small. No rate limiting.

## User testing (fill with real results only)
| Tester | Request tried | What worked | What confused them | Change made |
|---|---|---|---|---|
