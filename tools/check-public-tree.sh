#!/usr/bin/env bash
set -euo pipefail

root="$(git rev-parse --show-toplevel)"
cd "$root"

failed=0
mode="${1:---staged}"

list_paths() {
    case "$mode" in
        --staged) git diff --cached --name-only --diff-filter=ACMR ;;
        --tracked) git ls-files ;;
        *)
            printf 'Usage: %s [--staged|--tracked]\n' "$0" >&2
            exit 2
            ;;
    esac
}

while IFS= read -r path; do
    case "$path" in
        private/*|research/*|server/*|*.txt|*.sqlite3|*.db|*.mca|*.nbt|*.jar|*source-index*.json)
            printf 'Blocked private or generated path: %s\n' "$path" >&2
            failed=1
            ;;
    esac
done < <(list_paths)

patterns='\[(I|II)-[0-9]{2}[[:space:]]+L[0-9]+|source-index\.json|novel-index\.yml|corpus\.sqlite3|/Users/[^/]+/'

if git grep --cached -I -n -E "$patterns" -- . \
    ':(exclude).gitignore' \
    ':(exclude)tools/check-public-tree.sh' >/tmp/persistent-rpg-engine-scan.$$ 2>/dev/null; then
    printf 'Blocked private source reference in tracked content:\n' >&2
    cat /tmp/persistent-rpg-engine-scan.$$ >&2
    failed=1
fi
rm -f /tmp/persistent-rpg-engine-scan.$$

if (( failed != 0 )); then
    printf '\nCommit rejected. Remove private material from the index and try again.\n' >&2
    exit 1
fi

printf 'Public-tree scan passed.\n'
