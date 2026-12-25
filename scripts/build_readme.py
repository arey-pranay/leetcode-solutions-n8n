"""Assemble root README.md from template + generated slug catalog."""
import os

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))


def ensure_catalog():
    from collections import defaultdict

    slug_paths = defaultdict(list)
    for dirpath, _dirnames, filenames in os.walk(ROOT):
        rel = os.path.relpath(dirpath, ROOT)
        if rel == ".":
            continue
        if "README.md" not in filenames and "solution.java" not in filenames:
            continue
        slug = os.path.basename(dirpath)
        rel_norm = rel.replace(os.sep, "/")
        parts = rel_norm.split("/")
        if len(parts) < 2:
            continue
        if slug in {f"{i:02d}" for i in range(1, 13)} | {str(i) for i in range(1, 13)}:
            if "solution.java" not in filenames:
                continue
        slug_paths[slug].append(rel_norm)

    def pick_canonical(paths):
        priority = [
            "mindBlown",
            "WOW",
            "top150",
            "grind75",
            "MAANG",
            "designQuest",
            "classic",
            "classix",
            "dbQuest",
            "dailyQues",
            "problems",
        ]
        return sorted(
            paths,
            key=lambda p: (
                next((i for i, t in enumerate(priority) if p.startswith(t)), 99),
                len(p),
            ),
        )[0]

    rows = []
    for slug, paths in sorted(slug_paths.items()):
        can = pick_canonical(paths)
        rows.append(f"| [{slug}]({can}) | {len(paths)} | {can} |\n")
    return "".join(rows)


def main():
    catalog_rows = ensure_catalog()

    header_path = os.path.join(os.path.dirname(__file__), "readme_header.md")
    footer_path = os.path.join(os.path.dirname(__file__), "readme_footer.md")
    with open(header_path, encoding="utf-8") as f:
        header = f.read()
    with open(footer_path, encoding="utf-8") as f:
        footer = f.read()

    out_path = os.path.join(ROOT, "README.md")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(header)
        f.write(catalog_rows)
        f.write(footer)
    print(f"Wrote {out_path} ({os.path.getsize(out_path)} bytes)")


if __name__ == "__main__":
    main()