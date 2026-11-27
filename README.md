# Santa Hat — Fabric 26.2
Experimental standalone cosmetic mod. H toggles the cosmetic for rendered players locally. No inventory changes. Requires Fabric API.

Upload source files at repository root, including the hidden .github folder. If GitHub omits it, create .github/workflows/build.yml from repository root and paste the included workflow. Download the Actions artifact, extract the JAR, and place it into your Modrinth instance mods folder.

Not compiled or tested: the render mixin descriptor, model submission and model API may need adjustment against 26.2. The current geometry is a textured stepped hat, not a smooth mesh. Animation is sinusoidal with movement amplitude, not true physics. Helmet clipping and rendering on all players need testing.
