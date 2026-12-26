# WEB3 VISION — standalone website

WEB3 VISION is maintained in its own public repository:
https://github.com/lukiirwansyah76-bot/web3-vision

## Website
- GitHub Pages: https://lukiirwansyah76-bot.github.io/web3-vision/
- Independent homepage: `index.html`
- `assets/` — isolated CSS and brand icon.
- Root HTML pages — market, tools, wallet, activity, ecosystem, security, airdrop, directory, community and policy modules.
- `learn/` — nine focused learning guides covering Web3 fundamentals, blockchain, DeFi, smart contracts, wallet security, airdrops, NFT, identity and Web3 gaming.
- `backend/` — draft Worker, D1 schema and deployment notes.
- `sitemap.xml` and `robots.txt` — standalone crawl configuration.

## Separation and publishing
- [x] Created a separate public repository.
- [x] Migrated all 32 original website files.
- [x] Verified all 32 original standalone site files in the repository tree.
- [x] Preserved 99 additional WEB3/blockchain source files under `legacy-web3/` for content review and consolidation.
- [x] Migrated a dedicated WEB3 Academy: landing page, advanced Solidity/EVM lessons, interactive lab, progress script, and Indonesian/English lesson routes.
- [x] Preserved three Academy source-generation scripts under `scripts/legacy-academy/`.
- [x] Preserved the LUKI AIRDROP module under `airdrop-system/` and the separate legacy Worker/D1 source under `backend/legacy-web3-airdrop/`.
- [x] Enabled GitHub Pages; the initial Pages deployment completed successfully. Recent content commits have not yet reported a new Actions workflow run.
- [x] Audited all 31 sitemap entries; each corresponding HTML page has a matching standalone canonical URL.
- [x] Added a sitemap containing 31 indexable pages, including WEB3 Academy and focused NFT, identity and Web3 gaming guides.
- [x] Added robots.txt and excluded draft backend, legacy WEB3 archive, airdrop-system, and archived build scripts from crawling.
- [x] Kept LDV Pusat production repository and its main branch untouched.
- [ ] Verify the rendered site in a real browser and test mobile behavior.
- [x] Audited 30 public HTML pages: 356 local href/src references resolved to files in the repository.
- [x] Cleaned legacy navigation labels and consolidated archive topics into focused learning guides.
- [x] Expanded blockchain fundamentals with consensus, network-attack models, and measurable decentralization dimensions.
- [x] Expanded smart-contract education with common vulnerability classes and audit limitations.
- [ ] Submit the sitemap to Google Search Console after confirming the public URL.
- [ ] Test external data dependencies (CoinGecko, TradingView, public RPC and wallet provider) on the published host.
- [ ] Configure a dedicated D1 database, final CORS origin, Worker secrets and rate limiting before enabling Airdrop submissions.

## Security
Never put admin tokens, wallet secrets, seed phrases, private keys, passwords or OTPs in browser code or Git. The backend is a draft only; do not deploy while its CORS origin is a placeholder. Keep admin API routes protected server-side.

## Preservation
Original source pages remain in the LDV repository's staging branch until the standalone website is fully verified. LDV Pusat production remains untouched.
