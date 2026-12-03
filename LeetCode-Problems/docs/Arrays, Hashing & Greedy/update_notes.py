import re
from collections import defaultdict
from pathlib import Path
from urllib.parse import quote

# Configuration (all files in the same directory)
README_PATH = "README.md"
NOTES_DIR = "."


def get_notes_by_id(notes_dir: str, readme_name: str) -> dict[str, list[str]]:
    """Scans the current directory for note .md files and groups links by problem ID."""
    notes_map = defaultdict(list)
    notes_path = Path(notes_dir)

    if not notes_path.exists():
        print(f"Error: Directory '{notes_dir}' not found.")
        return notes_map

    # Use glob("*.md") for the same folder (or rglob("*.md") if you also have subfolders)
    for file_path in sorted(notes_path.glob("*.md")):
        # Skip README.md itself
        if file_path.name.lower() == readme_name.lower():
            continue

        # Extract leading digits as the problem ID (e.g., "0021_notes.md" -> "21")
        match = re.match(r"^0*(\d+)", file_path.stem)
        if not match:
            continue

        problem_id = match.group(1)
        # Convert to relative POSIX path and URL-encode spaces/special characters
        rel_path = quote(file_path.as_posix(), safe="/")

        # Strip leading ID and separators for a clean link label (fallback to "Notes")
        clean_name = re.sub(r"^0*\d+[\s_-]*", "", file_path.stem)
        label = (
            clean_name.replace("_", " ").replace("-", " ").strip()
            if clean_name
            else "Notes"
        )

        notes_map[problem_id].append(f"[{label}]({rel_path})")

    return notes_map


def update_readme(readme_path: str, notes_map: dict[str, list[str]]) -> None:
    """Updates the Notes (MD) column in README.md."""
    readme = Path(readme_path)
    if not readme.exists():
        print(f"Error: File '{readme_path}' not found.")
        return

    with readme.open("r", encoding="utf-8") as f:
        lines = f.readlines()

    # Matches: | ID | Problem | Difficulty | DSA Pattern | Solution | Notes (MD) | Status |
    row_pattern = re.compile(
        r"^\|\s*(\d+)\s*\|(.*?)\|(.*?)\|(.*?)\|(.*?)\|(.*?)\|(.*?)\|\s*$"
    )

    updated_lines = []
    updated_count = 0

    for line in lines:
        match = row_pattern.match(line)
        if match:
            prob_id = match.group(1)
            if prob_id in notes_map:
                cols = [match.group(i).strip() for i in range(1, 8)]
                # Update column 6 (index 5): Notes (MD)
                cols[5] = "<br>".join(notes_map[prob_id])
                line = f"| {' | '.join(cols)} |\n"
                updated_count += 1
        updated_lines.append(line)

    with readme.open("w", encoding="utf-8") as f:
        f.writelines(updated_lines)

    print(f"Success: Updated {updated_count} problem row(s) in '{readme_path}'.")


if __name__ == "__main__":
    notes = get_notes_by_id(NOTES_DIR, README_PATH)
    print(f"Found notes for {len(notes)} unique problem ID(s).")
    update_readme(README_PATH, notes)
