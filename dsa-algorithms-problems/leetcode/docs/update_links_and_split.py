import re
from pathlib import Path
from urllib.parse import quote

# Configuration
INPUT_MD = Path(r"D:\Github\Interview_Preparation\dsa_algorithms\leetcode\docs\categorized_problems.md")
OUTPUT_ROOT_MD = Path(r"D:\Github\Interview_Preparation\dsa_algorithms\leetcode\docs\categorized_problemsupdated.md")
BASE_FOLDER = Path(r"D:\Github\Interview_Preparation\dsa_algorithms\leetcode")
MD_FILENAME = "README.md"

def get_file_maps(folder_path: Path) -> tuple[dict[str, str], dict[str, str]]:
    """Scans a category folder and maps problem IDs to their .java and .md filenames."""
    id_to_java = {}
    id_to_md = {}

    if not folder_path.exists():
        return id_to_java, id_to_md

    for file in folder_path.iterdir():
        if not file.is_file():
            continue
        if file.name.lower() == MD_FILENAME.lower():
            continue

        match = re.search(r'(\d+)', file.stem)
        if not match:
            continue

        prob_id = match.group(1)
        if file.suffix == ".java":
            id_to_java[prob_id] = file.name
        elif file.suffix == ".md":
            id_to_md[prob_id] = file.name

    return id_to_java, id_to_md

def transform_tables(section_text: str, id_to_java: dict[str, str], id_to_md: dict[str, str]) -> str:
    """Embeds LeetCode URL into Problem name, adds Solution (.java) and Notes (.md) columns."""
    lines = section_text.splitlines()
    updated_lines = []

    for line in lines:
        if line.startswith("| ID | Problem | Difficulty | LeetCode | Status |"):
            updated_lines.append("| ID | Problem | Difficulty | Solution | Notes (MD) | Status |")
        elif line.startswith("| :-: | :--- | :--- | :-: | :-: |"):
            updated_lines.append("| :-: | :--- | :--- | :-: | :-: | :-: |")
        elif re.match(r'^\|\s*\d+\s*\|', line):
            parts = [p.strip() for p in line.split("|")[1:-1]]
            if len(parts) == 5:
                prob_id, title, diff, lc_col, status = parts

                url_match = re.search(r'\((https?://[^)]+)\)', lc_col)
                if url_match and not title.startswith("["):
                    url = url_match.group(1).replace("problems//problems/", "problems/")
                    linked_title = f"[{title}]({url})"
                else:
                    linked_title = title

                if prob_id in id_to_java:
                    java_cell = f"[Java](./{quote(id_to_java[prob_id])})"
                    status_cell = '<input type="checkbox" checked>'
                else:
                    java_cell = "—"
                    status_cell = status

                if prob_id in id_to_md:
                    md_cell = f"[MD](./{quote(id_to_md[prob_id])})"
                else:
                    md_cell = "—"

                updated_lines.append(
                    f"| {prob_id} | {linked_title} | {diff} | {java_cell} | {md_cell} | {status_cell} |"
                )
            else:
                updated_lines.append(line)
        else:
            updated_lines.append(line)

    return "\n".join(updated_lines)

def process_problem_bank():
    with open(INPUT_MD, "r", encoding="utf-8") as f:
        content = f.read()

    # Split content by category sections
    pattern = re.compile(r'(?=<a id="[^"]+"></a>\s*\n+##\s+([^\n(]+)\s*\(\d+\))')
    parts = pattern.split(content)

    # FIX 1: Grab the string element at index 0
    header_and_toc = parts[0]

    for i in range(1, len(parts), 2):
        category_name = parts[i].strip()
        section_body = parts[i + 1].strip()

        # FIX 2: Point directly to your existing category folders in ...\leetcode\
        folder_path = BASE_FOLDER / category_name
        folder_path.mkdir(parents=True, exist_ok=True)

        id_to_java, id_to_md = get_file_maps(folder_path)
        section_body = transform_tables(section_body, id_to_java, id_to_md)

        # FIX 3: Proper relative link back to docs/categorized_problemsupdated.md
        back_link = f"../docs/{quote(OUTPUT_ROOT_MD.name)}"
        section_body = re.sub(r'\[↑ Back to Top\]\(#top\)\s*---?\s*$', '', section_body).strip()
        section_body += f"\n\n[← Back to All Categories]({back_link})\n"

        target_file = folder_path / MD_FILENAME
        with open(target_file, "w", encoding="utf-8") as out_f:
            out_f.write(section_body)

        # Relative link from docs/ to ../<Category>/README.md
        encoded_path = f"../{quote(category_name)}/{quote(MD_FILENAME)}"
        toc_pattern = re.compile(
            rf'(-\s*\[{re.escape(category_name)}\s*\(\d+\)\])\(#[^)]+\)'
        )
        header_and_toc = toc_pattern.sub(rf'\1({encoded_path})', header_and_toc)

        print(f"Created: {target_file} (Java: {len(id_to_java)}, MD: {len(id_to_md)})")

    header_and_toc = re.sub(r'---\s*$', '', header_and_toc).strip() + "\n"
    with open(OUTPUT_ROOT_MD, "w", encoding="utf-8") as root_f:
        root_f.write(header_and_toc)

    print(f"\nDone! Root index saved to: {OUTPUT_ROOT_MD}")

if __name__ == "__main__":
    process_problem_bank()
