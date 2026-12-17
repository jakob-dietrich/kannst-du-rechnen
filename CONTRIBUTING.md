# How we work together

These are our team rules. They keep `main` working and stop us from overwriting each other's code.

## The golden rules

1. **Never commit directly to `main`.** `main` is the version that always works.
2. **One task = one issue = one branch = one pull request.**
3. **Pull before you start working.** Every time.
4. **Someone else reviews and merges your pull request.** Not you.
5. **Small changes, often.** A pull request should be reviewable in 10 minutes.

## Step by step (GitHub Desktop)

### 1. Pick a task
Go to the repo on GitHub → **Issues**. Pick one, and under **Assignees** assign yourself so nobody else works on it.

### 2. Get the latest code
In GitHub Desktop: make sure **Current Branch** is `main`, click **Fetch origin**, then **Pull origin** if it appears.

### 3. Make a branch
**Current Branch → New Branch**. Name it after the task:

| Kind | Name example |
|---|---|
| New feature | `feature/timer` |
| Bug fix | `fix/score-not-updating` |
| Docs | `docs/readme-screenshots` |

Use lowercase and dashes, no spaces.

### 4. Write code and commit
Make your changes in VS Code. In GitHub Desktop, check the changed files, write a **Summary**, and click **Commit to feature/…**.

Good summaries say what the commit does:
- ✅ `Add 60-second timer to each round`
- ✅ `Fix score not resetting on new game`
- ❌ `changes`, `stuff`, `asdf`

Commit whenever one small step works. Several commits per branch is normal.

### 5. Push and open a pull request
Click **Publish branch** (first time) or **Push origin**. Then click **Create Pull Request**. GitHub opens in the browser. Fill in the template, write `Closes #12` (your issue number), and pick a teammate as **Reviewer**.

### 6. Review
The reviewer opens the PR → **Files changed**, reads the code, and leaves comments or clicks **Review changes → Approve**. The green check from GitHub Actions must pass.

If changes are requested, fix them on the same branch, commit and push again. The PR updates by itself.

### 7. Merge
The reviewer clicks **Squash and merge**, then **Delete branch**.

### 8. Back to main
Everyone switches **Current Branch** to `main` and pulls. Then start again at step 1.

## When something goes wrong

- **Merge conflict:** two people changed the same lines. GitHub Desktop shows the files. Open each one in VS Code, choose which version to keep (or combine them), save, and commit. Ask the other person if unsure.
- **Committed to `main` by accident (not pushed yet):** click **Undo** at the bottom left in GitHub Desktop. Your changes come back as uncommitted. Make a branch and commit there.
- **Not sure:** ask in the team chat before pushing. Nothing is lost while it's only on your computer.
