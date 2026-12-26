# WEB3 VISION — standalone website

WEB3 VISION has been migrated into its own public GitHub repository:
https://github.com/lukiirwansyah76-bot/web3-vision

## Structure
- `index.html` — independent WEB3 homepage.
- `assets/` — isolated CSS and brand icon.
- Root HTML pages — market, tools, wallet, activity, ecosystem, security, airdrop, directory, community and policy modules.
- `learn/` — six learning guides.
- `backend/` — draft Worker, D1 schema and deployment notes.
- `TECHNICAL-AUDIT.md` — technical checks and remaining launch blockers.

## Separation status
- [x] Created a separate public repository.
- [x] Migrated all 32 website files to the repository root and supporting folders.
- [x] Verified the repository tree contains all 32 files.
- [x] Kept the LDV Pusat production repository and its main branch untouched.
- [ ] Enable GitHub Pages or configure the final hosting/domain.
- [ ] Set canonical URLs, sitemap and robots policy after the host is selected.
- [ ] Test browser runtime, mobile layout and external data dependencies on the published host.
- [ ] Configure a dedicated D1 database, final CORS origin, Worker secrets and rate limiting before enabling Airdrop submissions.

## Security rules
Never put admin tokens, wallet secrets, seed phrases, private keys, passwords or OTPs in browser code or Git. Do not deploy the backend while its CORS origin is a placeholder. Keep admin API routes protected server-side.

## Preservation
The original source pages remain in the LDV repository's staging branch until the standalone website has been verified. LDV Pusat production remains untouched.
