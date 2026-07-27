# Git-T03-HOL_002: Cleanup and Push to Remote

## Overview
This is a friendly guide for cleaning up your local `master` branch and pushing work from `Git-T03-HOL_002` back to the remote repository.

## What to do

1. Make sure `master` is clean
```bash
git checkout master
git status
```
If it says `working tree clean`, you are good to go. If there are changes, commit or stash them first.

2. Check available branches
```bash
git branch -a
```
This shows both local and remote branches.

3. Update your local `master`
```bash
git checkout master
git pull origin master
```
This brings in the latest remote changes.

4. Push the branch `Git-T03-HOL_002`
```bash
git checkout Git-T03-HOL_002
git status
git push origin Git-T03-HOL_002
```
If your goal is to merge into `master` before pushing, use:
```bash
git checkout master
git merge Git-T03-HOL_002
git push origin master
```

5. Confirm the files are on the remote repo
- Refresh the GitHub page for your repository
- Or verify from the terminal:
```bash
git fetch origin
git log --oneline origin/Git-T03-HOL_002
```

## Keep in mind
- Use a personal GitHub account, not Cognizant credentials.
- Make sure the branch and remote names match your repo setup.
