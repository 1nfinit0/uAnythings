import os

output_dir = "projects/video_game_algorithm_20261201/svg_output"
os.makedirs(output_dir, exist_ok=True)

slides = [
    {
        "filename": "01_cover.svg",
        "title": "NexusPath Engine",
        "subtitle": "Dynamic Solution Path Tracking in Player-Modified Environments",
        "meta": "CyberWeave Studios | Next-Gen AI &amp; Gameplay Architecture",
        "role": "cover"
    },
    {
        "filename": "02_company.svg",
        "title": "CyberWeave Studios",
        "subtitle": "Pushing the Boundaries of Immersive Sandbox Simulations",
        "content": [
            "Founded in 2024 by veteran game developers and AI researchers.",
            "Specialized in emergent gameplay systems where player actions permanently alter world topology.",
            "Flagship IP: Aetheria: Chronicles - a fully destructible open-world RPG.",
            "Mission: Eliminate friction between player freedom and reliable NPC pathfinding."
        ],
        "role": "content"
    },
    {
        "filename": "03_problem.svg",
        "title": "The Core Problem",
        "subtitle": "Emergent Gameplay vs. Static Pathfinding",
        "content": [
            "In modern sandbox games, players modify environments (destroying walls, building bridges, digging).",
            "Traditional pathfinders (A*, NavMesh) rely on pre-computed static geometry graphs.",
            "When a player alters the world, recalculating global paths from scratch causes massive CPU spikes.",
            "Result: NPCs get stuck, puzzle logic breaks, and player immersion is shattered."
        ],
        "role": "content"
    },
    {
        "filename": "04_objectives.svg",
        "title": "Project Objectives",
        "subtitle": "Goals of the NexusPath Algorithm",
        "content": [
            "1. Real-Time Delta Sensing: Instantly capture voxel and terrain changes made by players.",
            "2. Solution Path Caching: Store and index historical and optimal solution paths for dynamic puzzles.",
            "3. Incremental Graph Patching: Update only affected sub-graphs rather than rebuilding global NavMesh.",
            "4. Sub-millisecond NPC Re-routing: Ensure 500+ agents navigate modified terrain seamlessly at 60 FPS."
        ],
        "role": "content"
    },
    {
        "filename": "05_classes.svg",
        "title": "Architecture &amp; Core Classes",
        "subtitle": "Object-Oriented Design of the Algorithm",
        "content": [
            "EnvironmentGraph: Manages spatial nodes and adjacency lists; updates weights on voxel changes.",
            "SolutionPathCache: Maintains a hash-indexed repository of known solution paths tied to state signatures.",
            "PathOptimizer: Evaluates heuristics and computes delta patches using localized A* search.",
            "StateTracker: Listens to physics and building events to trigger asynchronous graph invalidation."
        ],
        "role": "content"
    },
    {
        "filename": "06_execution_steps.svg",
        "title": "Step-by-Step Program Execution",
        "subtitle": "How NexusPath Processes World Changes",
        "content": [
            "Step 1 (Modification): Player destroys a bridge or constructs a wall in the game world.",
            "Step 2 (Event Interception): StateTracker detects bounding box of modified voxel cluster.",
            "Step 3 (Graph Patching): EnvironmentGraph locks local sub-grid and updates node connectivity.",
            "Step 4 (Cache Lookup): SolutionPathCache checks if alternative cached route exists for quests.",
            "Step 5 (Agent Dispatch): NPCs receive updated waypoint vectors without task interruption."
        ],
        "role": "content"
    },
    {
        "filename": "07_results.svg",
        "title": "Results &amp; Performance",
        "subtitle": "Quantitative Validation &amp; Benchmarks",
        "content": [
            "94% reduction in path recalculation latency compared to full NavMesh rebaking.",
            "Stable 60 FPS performance maintained in fully destructible environments with 500+ active agents.",
            "100% success rate in dynamic puzzle solving across 12 rigorous sandbox test scenarios.",
            "Zero memory leaks observed over 24-hour continuous stress testing."
        ],
        "role": "content"
    },
    {
        "filename": "08_conclusion.svg",
        "title": "Conclusion &amp; Future Outlook",
        "subtitle": "The Future of Intelligent Sandbox Worlds",
        "content": [
            "NexusPath successfully bridges absolute player freedom with robust, deterministic AI navigation.",
            "Eliminates NPC pathfinding failures in user-generated content (UGC) and survival crafting genres.",
            "Future Work: Integrating machine learning predictors for player intent and GPU graph acceleration."
        ],
        "role": "content"
    }
]

for i, slide in enumerate(slides, 1):
    filepath = os.path.join(output_dir, slide["filename"])
    is_cover = (i == 1)
    
    if is_cover:
        svg_content = f'''<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1280 720" width="1280" height="720" data-pptx-page-role="{slide["role"]}">
  <defs>
    <linearGradient id="bgGrad" x1="0%" y1="0%" x2="100%" y2="100%">
      <stop offset="0%" stop-color="#0F172A"/>
      <stop offset="100%" stop-color="#1E293B"/>
    </linearGradient>
  </defs>
  <rect id="bgRect" width="1280" height="720" fill="url(#bgGrad)" data-pptx-role="background"/>
  <rect id="decRect" x="80" y="80" width="1120" height="560" rx="16" fill="#1E293B" fill-opacity="0.6" stroke="#334155" stroke-width="2" data-pptx-role="decoration"/>
  
  <g id="coverGroup" data-pptx-bounds="140 180 1000 360">
    <text x="140" y="240" font-family="Arial" font-size="52" font-weight="bold" fill="#FFFFFF">{slide["title"]}</text>
    <text x="140" y="310" font-family="Arial" font-size="28" fill="#38BDF8">{slide["subtitle"]}</text>
    <line x1="140" y1="370" x2="1140" y2="370" stroke="#334155" stroke-width="2"/>
    <text x="140" y="440" font-family="Arial" font-size="20" fill="#94A3B8">{slide["meta"]}</text>
  </g>
</svg>
'''
    else:
        items_svg = ""
        content_items = slide.get("content", [])
        y_start = 220
        for idx, item in enumerate(content_items):
            items_svg += f'''    <g id="item_{idx}" transform="translate(80, {y_start + idx * 95})">
      <rect id="card_{idx}" width="1120" height="80" rx="8" fill="#F1F5F9" stroke="#E2E8F0" stroke-width="1"/>
      <circle cx="30" cy="40" r="10" fill="#2563EB"/>
      <text x="60" y="48" font-family="Arial" font-size="20" fill="#0F172A">{item}</text>
    </g>\n'''

        svg_content = f'''<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1280 720" width="1280" height="720" data-pptx-page-role="{slide["role"]}">
  <rect id="bgRect" width="1280" height="720" fill="#F8FAFC" data-pptx-role="background"/>
  <rect id="headerRect" x="0" y="0" width="1280" height="130" fill="#0F172A" data-pptx-role="header"/>
  
  <g id="headerGroup" data-pptx-bounds="80 20 1120 90">
    <text x="80" y="55" font-family="Arial" font-size="36" font-weight="bold" fill="#FFFFFF">{slide["title"]}</text>
    <text x="80" y="95" font-family="Arial" font-size="18" fill="#38BDF8">{slide["subtitle"]}</text>
  </g>
  
  <g id="contentGroup" data-pptx-bounds="80 160 1120 520">
{items_svg}  </g>
</svg>
'''

    with open(filepath, "w", encoding="utf-8") as f:
        f.write(svg_content)

print(f"Successfully regenerated {len(slides)} presentation slides with escaped ampersands.")
