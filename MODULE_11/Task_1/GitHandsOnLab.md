# Git Hands-On Lab on Windows with VS Code and Git Bash

This document contains all the steps requested for the Git hands-on lab, including the command, explanation, and expected output.

---

1. Check whether Git is installed

Command:
```bash
git --version
```

Explanation:
This verifies that Git is installed and shows the installed version.

Expected output:
```text
git version 2.50.1.windows.1
```

---

2. Configure Git globally

Commands:
```bash
git config --global user.name "Your Name"
git config --global user.email "your_email@example.com"
```

Explanation:
These commands set your global Git identity, which will be used for commits.

Expected output:
```text
(no output)
```

---

3. Verify the Git configuration

Command:
```bash
git config --list
```

Explanation:
This displays the current Git configuration values.

Expected output:
```text
user.name=Your Name
user.email=your_email@example.com
```

---

4. Set Visual Studio Code as the default Git editor

Command:
```bash
git config --global core.editor "code --wait"
```

Explanation:
This tells Git to open VS Code when it needs an editor, such as for commit messages.

Expected output:
```text
(no output)
```

---

5. Create a project folder named GitDemo on the Desktop

Command (PowerShell):
```powershell
$desktop = [Environment]::GetFolderPath('Desktop')
$repoPath = Join-Path $desktop 'GitDemo'
New-Item -ItemType Directory -Path $repoPath -Force | Out-Null
```

Explanation:
This creates a folder named GitDemo on the Desktop.

Expected output:
```text
(no output)
```

---

6. Open the GitDemo folder in VS Code

Command:
```bash
code "C:\Users\YourUser\Desktop\GitDemo"
```

Explanation:
This opens the GitDemo folder in Visual Studio Code.

Expected output:
```text
(no output)
```

---

7. Initialize a Git repository

Command:
```bash
cd "C:\Users\YourUser\Desktop\GitDemo"
git init
```

Explanation:
This creates a new Git repository in the GitDemo folder.

Expected output:
```text
Initialized empty Git repository in C:/Users/YourUser/Desktop/GitDemo/.git/
```

---

8. Create a file named welcome.txt with the content Welcome to Git

Command (PowerShell):
```powershell
Set-Content -Path .\welcome.txt -Value 'Welcome to Git'
```

Explanation:
This creates the file welcome.txt with the requested text.

Expected output:
```text
(no output)
```

---

9. Verify the file exists and display its contents

Commands:
```bash
dir
cat welcome.txt
```

Explanation:
These commands confirm that the file exists and show its contents.

Expected output:
```text
welcome.txt

Welcome to Git
```

---

10. Check Git status

Command:
```bash
git status
```

Explanation:
This shows the current state of the repository.

Expected output:
```text
On branch master

No commits yet

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        welcome.txt
```

---

11. Stage the file

Command:
```bash
git add welcome.txt
```

Explanation:
This stages the file so it is ready to be committed.

Expected output:
```text
(no output)
```

---

12. Commit the file with the message Initial Commit

Command:
```bash
git commit -m "Initial Commit"
```

Explanation:
This creates the first commit in the repository.

Expected output:
```text
[master (root-commit) <commit-id>] Initial Commit
 1 file changed, 1 insertion(+)
  create mode 100644 welcome.txt
```

---

13. Check Git status again to confirm the working tree is clean

Command:
```bash
git status
```

Explanation:
This confirms that there are no pending changes after the commit.

Expected output:
```text
On branch master
nothing to commit, working tree clean
```

---

14. Create a remote repository on GitHub or GitLab and connect it

### GitHub example

1. Create a new repository on GitHub named GitDemo.
2. Do not initialize it with a README if you already created local files.
3. Run:

```bash
git remote add origin https://github.com/YOUR_USERNAME/GitDemo.git
```

### GitLab example

```bash
git remote add origin https://gitlab.com/YOUR_USERNAME/GitDemo.git
```

Explanation:
This connects your local Git repository to the remote repository.

Expected output:
```text
(no output)
```

---

15. Push the code to the remote repository

If your default branch is main:

```bash
git branch -M main
git push -u origin main
```

If your remote uses master instead:

```bash
git push -u origin master
```

Explanation:
This uploads your local commit to the remote repository.

Expected output:
```text
Enumerating objects: ...
Counting objects: ...
Writing objects: ...
To https://github.com/YOUR_USERNAME/GitDemo.git
 * [new branch]      main -> main
```

---

## Troubleshooting

### If you see an authentication error

Fix:
- Use a personal access token instead of a password.
- Sign in to GitHub or GitLab and authorize the connection.

### If the remote already exists

Command:
```bash
git remote -v
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/GitDemo.git
```

### If the branch name is wrong

Command:
```bash
git branch -M main
```

---

## Final Notes

At this point, your local repository has:
- a Git repository initialized,
- a committed file named welcome.txt,
- and a remote repository connected (once the remote commands are run).
