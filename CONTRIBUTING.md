# Development workflow

Use this workflow for each major feature or concept so `main` remains the stable, working version.

## Start a feature

1. Start from the latest `main`:

   ```sh
   git switch main
   git pull --ff-only
   git switch -c feature/<short-concept-name>
   ```

2. Keep the branch focused on one major concept. Use a descriptive name such as `feature/student-search` or `feature/authentication`.

## Implement and commit

- Break the concept into meaningful tasks. Commit when a task forms a coherent, reviewable change, rather than after each line of code.
- Use concise commit messages that describe the completed change, for example `Add student search endpoint`.
- Update `CHANGELOG.md` on the feature branch with what was implemented and learned. Move the item from `Unreleased` into a dated release section when it is merged.

## Verify and publish

1. Run the relevant tests and checks for the feature. Fix failures before merging.
2. Push the feature branch to GitHub:

   ```sh
   git push -u origin feature/<short-concept-name>
   ```

3. Open a pull request from the feature branch into `main`. Summarize the change and the checks you ran. Keep `main` stable by merging only completed, reviewed, passing work.
4. After the pull request is merged, update the local `main` and remove the finished branch:

   ```sh
   git switch main
   git pull --ff-only
   git branch -d feature/<short-concept-name>
   ```

Avoid committing feature work directly to `main`. For documentation-only changes, use a focused `docs/<short-topic>` branch and follow the same publish and merge steps.

## Changelog entry template

Add under `Unreleased` while work is in progress, then move it into a dated section on merge:

```markdown
### Implemented
- <What changed>

### Learned
- <What you learned while implementing it>

### Verification
- <Tests or checks run and their result>
```
