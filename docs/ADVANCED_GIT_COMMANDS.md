# Advanced Git Commands Guide

This document provides an overview and examples of advanced Git commands that can greatly enhance your version control workflow.

## git stash

`git stash` is a useful command that allows you to save your uncommitted changes temporarily.

### Example:
1. Make changes to your files.
2. Run the command:
   ```bash
   git stash
   ```
3. You can see your stashed changes using:
   ```bash
   git stash list
   ```
4. To reapply the changes:
   ```bash
   git stash apply
   ```

## git cherry-pick

`git cherry-pick` allows you to apply changes from a specific commit into your current branch.

### Example:
1. Find the commit hash that you want to cherry-pick:
   ```bash
   git log
   ```
2. Run the command:
   ```bash
   git cherry-pick <commit-hash>
   ```

## git revert

`git revert` is a command that creates a new commit, which undoes the changes made by a previous commit.

### Example:
1. Find the commit hash you want to revert:
   ```bash
   git log
   ```
2. Run the command:
   ```bash
   git revert <commit-hash>
   ```

## git reset

`git reset` is used to undo changes by resetting your repository to a previous commit. It can be done in three ways: soft, mixed, and hard.

### Example:
1. To soft reset, keeping changes in the working directory:
   ```bash
   git reset --soft <commit-hash>
   ```
2. To mixed reset, which resets the index but not the working directory:
   ```bash
   git reset --mixed <commit-hash>
   ```
3. To hard reset, which resets the index and working directory to the specified commit:
   ```bash
   git reset --hard <commit-hash>
   ```

By using these advanced Git commands, you can manage your workflow more effectively and handle complex version control scenarios with ease.