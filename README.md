# BriefReady

**From a messy project request to a clear, evidence-backed brief.**
CodeOfDuty 

## The problem
Freelancers and small teams receive requests like *"Build a modern website quickly."* Pages, features, content and deadlines are often missing. Guessing them leads to rework and disputes.

## What BriefReady does
- Labels each point **Confirmed**, **Unclear** or **Missing**.
- Highlights the client's own words behind quoted points.
- Flags vague terms such as "modern", "simple" and "ASAP".
- Builds an editable brief and checklist, with unknowns marked *To be confirmed*.
- Lets you pick, edit and reorder questions, then copy a chat message or email.
- Records client answers, labelled as added from the client.
- Analyses follow-up replies within the same request (basic version).
- Saves named requests in your browser, with a sidebar and print/PDF export.

## How it works
```
React UI -> POST /api/analyse (Spring Boot) -> Gemini API
         <- Validator.java (checks quotes, adds missing topics) <-
```
1. Gemini returns items with a topic, status and quote.
2. Java checks that each quote exists in the text. An item without a match cannot be marked Confirmed by the analysis.
3. A fixed checklist adds missing topics: deadline, pages, features, content and definition of done.
4. The browser builds the brief and questions using rules.

## Run locally
**Requirements:** Java 17+, Maven (or IntelliJ IDEA) and a Gemini API key.

| Variable | Required | Purpose |
|---|---|---|
| `GEMINI_API_KEY` | Yes | Your key from Google AI Studio |
| `GEMINI_MODEL` | No | Defaults to `gemini-flash-latest` |

```bash
export GEMINI_API_KEY="your-key"          # Mac/Linux
$env:GEMINI_API_KEY="your-key"            # Windows PowerShell
mvn spring-boot:run
```
In IntelliJ, add the variables under **Edit Configurations** and run `App`. Then open http://localhost:8080.

## Deploy
Create a Docker web service from this repository (for example on Vercel) and add `GEMINI_API_KEY` as a secret.

## Project structure
| File | Role |
|---|---|
| `App.java` | API endpoint and Gemini call |
| `Validator.java` | Quote checking, vague terms, missing topics |
| `static/index.html` | React interface |
| `Dockerfile` | Deployment build |

## Technology
Java 17, Spring Boot 3.5.0, React 18.3.1, Babel standalone 7.26.4, Google Gemini API, Google Fonts, cdnjs and browser localStorage. No datasets or templates.

## Privacy
Request text is sent to Google Gemini. On the free tier, Google may use it to improve products and human reviewers may read it. Do not paste confidential details. Saved requests stay in your browser, unencrypted.

## Known limitations
- A matching quote does not guarantee the interpretation is correct.
- Only differing deadlines are flagged as contradictions in client replies.
- The vague-word list is small, and some questions read awkwardly or overlap.
- No accounts, sync or rate limiting.

## Roadmap (Round 3)
- Update the brief from client replies without losing your edits.
- Make analysis more reliable, with wider testing and error and rate-limit handling.
- Improve accessibility and privacy, including keyboard highlighting and deleting saved projects.

## Testing
**Automated:** `mvn test` (or right-click `src/test/java` in IntelliJ and run all tests). `ValidatorTest` covers quote matching, rejection of unmatched quotes, vague terms and missing topics. It does not test Gemini or the interface.


## Contribution
Ayushi Solani (solo participant): TO ADD your own work.
