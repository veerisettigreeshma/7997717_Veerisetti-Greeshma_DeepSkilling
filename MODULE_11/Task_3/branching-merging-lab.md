# Git Branching and Merging Lab

Please follow the instructions below in Git Bash.

## 1. Create a new branch

```bash
git branch GitNewBranch
```

## 2. List branches

```bash
git branch -a
```

Observe the `*` mark to identify the current branch.

## 3. Switch to the new branch

```bash
git checkout GitNewBranch
```

## 4. Add a file and make a change

```bash
echo "This is a new change" > sample.txt
git status
```

## 5. Commit the change

```bash
git add sample.txt
git commit -m "Add sample file"
```

## 6. Check status

```bash
git status
```

## 7. Switch back to the main branch

```bash
git checkout master
```

## 8. Compare branches

```bash
git diff master...GitNewBranch
```

## 9. Merge the branch into the main branch

```bash
git merge GitNewBranch
```

## 10. Review history

```bash
git log --oneline --graph --decorate
```

## 11. Delete the branch after merge

```bash
git branch -d GitNewBranch
```

## 12. GitLab: create a branch

1. Open your GitLab repository.
2. Go to Branches.
3. Click New branch.
4. Enter the branch name.
5. Choose the source branch.
6. Click Create branch.

## 13. GitLab: create a merge request

1. Push your branch to GitLab.
2. Open the repository.
3. Go to Merge requests.
4. Click New merge request.
5. Select the source and target branches.
6. Add a title and description.
7. Click Create merge request.
