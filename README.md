# BriefReady

Turn a messy client request into a clear, editable project brief.

**Live demo:** https://briefready-seven-iota.vercel.app/

## Features
- Labels points as Confirmed, Unclear or Missing
- Highlights the client's own words
- Flags vague terms like "modern" and "ASAP"
- Creates a brief, checklist and client questions
- Records answers and client replies
- Saves projects in your browser

## Tech stack
Java 17, Spring Boot, React, Google Gemini API, JUnit, Vercel

## Run locally
1. Set `GEMINI_API_KEY` as an environment variable.
2. Run `mvn spring-boot:run`, or run `App` in IntelliJ.
3. Open http://localhost:8080

## Test
Run `mvn test` (5 tests for the quote checker).

## Limitations
- Only differing deadlines are flagged as contradictions.
- Analysis can fail when Gemini is busy.
- Don't paste confidential details; text is sent to Google Gemini.

## Author
Ayushi Solani