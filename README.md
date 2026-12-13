# revert-the-revert-poc

PoC showing that a change merged and then reverted can be brought back with `git revert <revert-commit>` ("revert the revert"), with no cherry-picks, no re-opened PRs and no manual re-coding.

## Scenario

A minimal Spring Boot REST API with this history on `main`:

| # | Commit | What it does |
|---|--------|--------------|
| 1 | Initial commit | API with `GET /api/products` |
| 2 | Add GET /api/products/{id} endpoint | New endpoint (the "feature") |
| 3 | Revert "Add GET /api/products/{id} endpoint" | `git revert` of commit 2: the endpoint is removed |
| 4 | Reapply "Add GET /api/products/{id} endpoint" | `git revert` of commit 3: the endpoint is back |

## How it was done

```bash
# commit 2: add the endpoint
git commit -m "Add GET /api/products/{id} endpoint"

# commit 3: revert the feature
git revert --no-edit HEAD

# commit 4: revert the revert
git revert --no-edit HEAD
```

## How to verify

```bash
# full history
git log --oneline

# commit 3 removes exactly what commit 2 added
git show HEAD~1

# commit 4 restores it: no difference between the feature commit and the reapply commit
git diff HEAD~2 HEAD          # empty output

# the reverted state matches the initial state
git diff HEAD~3 HEAD~1        # empty output
```

Run the API:

```bash
mvn spring-boot:run
curl http://localhost:8080/api/products
curl http://localhost:8080/api/products/2
```

Check out each commit to see the endpoint present (commits 2 and 4) or gone (commits 1 and 3), where it returns 404.

## Why revert the revert

Once a revert of a merge is merged, re-merging the original branch does nothing: git considers those commits already in the history. Reverting the revert is the clean way to bring the change back, keeping the full audit trail (feature, revert, reapply) on the target branch.
