# Stage 1 — Foundation

## Goal
Set up the project so that every future step has a clean, professional base.
A good foundation means: anyone can clone the repo and immediately understand
what the project is, how it is structured, and how to contribute.

---

## Lesson 1: Why folder structure matters

When a project grows to thousands of files, you need to find things fast.
We separate concerns into folders:

| Folder | What lives here |
|---|---|
| `src/` | All C# source code |
| `database/` | SQL migration scripts (how the DB was built, step by step) |
| `docs/` | All documentation — for users and developers |
| `tests/` | Automated tests — prove the code works |
| `screenshots/` | UI screenshots for README and portfolio |

**Why not put everything in one folder?**
Because mixing code, docs, and tests makes the project hard to navigate,
hard to test, and hard to explain in an interview.

---

## Lesson 2: What is .gitignore?

Git tracks every file by default. But some files should never be committed:
- `bin/` and `obj/` — compiled output, rebuilt automatically, huge size
- `.vs/` — your personal Visual Studio settings, not the project's
- `*.db` — the live database file (contains real shop data, not source code)

The `.gitignore` file tells Git: "ignore these files, never track them."

**Rule to remember:** Only commit source code and documentation.
Never commit compiled output or personal IDE settings.

---

## Lesson 3: What is a README?

The README is the front page of your GitHub project. It answers:
1. What is this project?
2. What technology does it use?
3. How do I run it?
4. What is the current status?

A good README makes your project look professional and is the first thing
a recruiter or interviewer reads.

---

## Lesson 4: Conventional Commits

Every commit message follows a pattern:
```
type: short description
```

| Type | When to use |
|---|---|
| `feat:` | Adding new functionality |
| `fix:` | Fixing a bug |
| `docs:` | Adding or updating documentation |
| `refactor:` | Restructuring code without changing behavior |
| `test:` | Adding or fixing tests |
| `chore:` | Maintenance tasks (updating .gitignore, etc.) |

**Why?** Because when you have 300+ commits, you can search by type.
Also looks very professional on GitHub and in interviews.

---

## Mini Challenge

Without looking at the files, answer these questions:
1. Which folder would you put a C# class file in?
2. Which folder would you put a SQL script that creates the Products table?
3. Should `*.db` be in .gitignore? Why?
4. What commit type would you use when writing the README?

_(Answers: src/, database/, yes because it's runtime data not source, docs:)_

---

## Interview Questions

**Q: Why do you use a layered folder structure?**
A: It separates concerns — code, data, tests, and docs each have a clear home.
This makes the project easier to navigate, test, and maintain as it grows.

**Q: What is .gitignore and what would you put in it for a .NET project?**
A: .gitignore tells Git which files to never track. For .NET: bin/, obj/,
.vs/, *.user, and any runtime database files.

**Q: What are conventional commits?**
A: A standard for commit messages using prefixes like feat:, fix:, docs:.
They make history readable and show discipline in version control.

---

## Git Tip

After completing this stage, commit with:
```
git add .
git commit -m "docs: complete stage 1 foundation documentation"
git push origin main
```

Then update PROGRESS.md with today's date and commit count.

---

## Stage 1 Review

**What you learned:**
- How to structure a real project from day one
- What .gitignore does and why it matters
- How to write a professional README
- Conventional commit messages

**What is next:**
Stage 2 — Programming Basics. We will install .NET, write your first C# code,
and build a small console app that calculates product prices with GST.
That console app will be the seed of the real application.
