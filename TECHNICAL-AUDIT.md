# WEB3 VISION — Technical Audit Snapshot

Last reviewed: 2026-12-26
Branch: `web3-separation-work`
Status: staging only; not published.

## Verified
- Local HTML/CSS/asset references across the migrated root pages resolve to files in `web3-vision-site/` (0 unresolved local references in the audit set).
- Legacy LDV host, Google Analytics measurement ID, and AdSense publisher ID/scripts were removed from the migrated public pages checked.
- The Wallet module uses `eth_requestAccounts` only to request explicit wallet address access. Its inspected code reads chain ID and balances; no `eth_sendTransaction`, private-key export, or seed phrase input was found.
- Trade module reads CoinGecko market data and TradingView embeds; watchlists, alerts, and signal history are stored locally in the browser.
- Tools module calls public RPC endpoints for Ethereum, BNB Smart Chain, Polygon, Base, Arbitrum One, and Optimism. Local campaign notes are stored in browser localStorage.
- Six consolidated learning guides are available under `learn/`.
- Airdrop backend Worker and D1 schema have been copied into `backend/` as an isolated draft. Its CORS origin is deliberately a `.invalid` placeholder.

## Not yet verified / blockers
- No browser runtime or mobile-device end-to-end test has been completed.
- Inline JavaScript syntax was compiled for the audited interactive pages; all checked scripts parsed successfully. Duplicate HTML IDs and missing in-page anchors were not found in the audited set.
- The migrated HTML pages checked have no unresolved local file references. This is a static path check, not proof that third-party services respond at runtime.
- Admin API authorization was inspected: it requires a Bearer token from the Worker secret `ADMIN_TOKEN`; the isolated backend still has no production origin or deployment.
- Public RPC and CoinGecko availability, rate limits, CORS, and response consistency must be tested on the final host.
- The final domain and standalone GitHub repository are not yet selected/created.
- Backend is not deployed; no D1 database, production CORS origin, `ADMIN_TOKEN`, Cloudflare rate limit, or form integration is configured.
- Wallet behavior needs manual testing with a test wallet and must remain read-only. No transaction-signing feature is in scope.
- Consolidated guides are initial editorial drafts; further source verification and editorial depth are required before public launch.
- SEO metadata, canonical URLs, sitemap, robots policy, accessibility, and responsive UI need final review.

## Safety constraints
- Never ask for or store seed phrases, private keys, passwords, or OTPs.
- Never deploy the backend while its CORS placeholder is present.
- Keep admin endpoints out of public navigation and require server-side authorization.
- Do not modify production `main` during this migration.

## Editorial depth pass — 2026-12-26
- Rewrote all six learning guides with substantially expanded explanations, practical checks and direct source links: blockchain fundamentals, Web3 basics, smart contracts, wallet security, DeFi fundamentals and airdrop risk verification.
- Guide lengths now range from approximately 449 to 725 words; each has one H1, a page title, description metadata, internal navigation and source links.
- Checked inline JavaScript syntax in all six guides; no inline scripts were present that failed parsing.
- Primary references include Ethereum.org technical documentation and security guidance, plus the US FTC consumer alert on giveaway scams.
- These are editorial/source checks only; links and page rendering still require browser testing on the final host.

## Interactive module review — 2026-12-26
- Wallet page requests explicit account connection, then reads chain ID and native balance. The inspected wallet and tools modules contain no transaction submission or message-signing RPC methods.
- Wallet source recheck (2026-12-26): the current file declares `eventProvider` but does not use it; `accountsChanged` and `chainChanged` listeners are attached on every successful connect. `readWallet()` captures an account variable but still requests balance using the mutable `currentAccount`, so a stale response can race an account switch. Treat the earlier hardening claim as not verified in the current file.
- Token and portfolio tools use public read-only RPC calls. Watchlist rendering builds DOM nodes and assigns stored addresses with `textContent`; no HTML injection from stored watchlist values was identified in the inspected path.
- Trade page uses CoinGecko market/history endpoints and TradingView embeds; requests include timeout handling and visible error states. Availability and CORS still require live-host tests.
- Activity Center currently contains a canonical URL to the standalone GitHub Pages path; verify it against the final chosen public URL before launch.
- No browser/device runtime tests have been performed; static JavaScript parsing is not a substitute for end-to-end testing.

## Data accuracy pass — 2026-12-26
- Transaction fee calculation now prioritizes `effectiveGasPrice` from the transaction receipt. If only the transaction's `gasPrice` is available, the result is explicitly labeled as an estimate rather than confirmed actual fee; removed the previous maximum-across-RPCs selection that could overstate cost.
- ERC-20 total supply formatting now uses integer arithmetic (`BigInt`) rather than floating-point conversion, avoiding precision loss for large token supplies.
- Airdrop Radar is a manual campaign-review worksheet, not a live campaign feed. Its page copy explicitly describes this; no live campaign verification claim is made.
- Live RPC, explorer, CoinGecko and TradingView checks still require runtime testing on the final standalone host.

- Final static recheck after these edits: inline JavaScript syntax passed for Trade, Wallet, Tools, Activity Center and Airdrop Radar; no duplicate HTML IDs; no `_blank` links missing `rel=noopener` in these five modules.
- Tools and Wallet chain IDs match for Ethereum (1), BNB Smart Chain (56), Polygon (137), Base (8453), Arbitrum One (42161), and Optimism (10).
- Airdrop Radar header and editorial note now identify WEB3 VISION as the product brand, while retaining LUKI DIGITAL VISION as the parent organization.


## Trade, Wallet and external-data audit — 2026-12-26
- Repository inspected: `web3-vision-trade.html`, `web3-vision-wallet.html`, `web3-tools.html`, and `web3-activity-center.html`. No source files in the LDV repository were changed.
- Trade: CoinGecko `/coins/markets` and `/market_chart` are used for IDR quotes and historical analysis; requests have a 15-second abort timeout and visible failure states. TradingView is an embedded chart using Binance USDT pairs, so chart quotes may differ from the IDR CoinGecko table. The ten market assets include AVAX as a market asset; this does not add Avalanche to the six supported EVM wallet/RPC networks.
- Trade limitations: price alerts and market-movement notifications are evaluated only when `loadMarket()` runs (initial page load or manual refresh); there is no periodic polling or background alert service. Browser notifications require permission and the page to be active. Watchlists, alerts and signal history are device-local. The risk calculator is a simulation, not exchange execution.
- Wallet: explicit `eth_requestAccounts` connection, `eth_chainId`, and `eth_getBalance` reads only. The inspected page contains no transaction submission or signing methods and no seed/private-key/password fields. Six configured networks match Tools: Ethereum, BNB Smart Chain, Polygon, Arbitrum One, Optimism and Base.
- Wallet reliability issues identified: provider event listeners could be attached repeatedly after reconnects; account-change races were possible in `readWallet()` and concurrent portfolio scans; the six-chain native-balance RPC and twelve fixed token-balance RPC requests had no timeout or fallback endpoint. The token list is a fixed subset (two listed tokens per network), not a complete portfolio indexer.
- Tools: RPC calls have 12-second timeouts and fallback endpoints, and chain IDs are checked by the network test. Transaction explorer, gas estimate, contract metadata, and public-address balance checks are read-only. Contract metadata/bytecode checks are not security audits; proxy detection checks only the EIP-1967 implementation slot.
- Portfolio limitation: the Tools page reads native balances across six chains; token balance checks require a manually supplied contract address. The Wallet page separately reads twelve hard-coded token contracts. Neither page calculates a complete fiat portfolio valuation or discovers arbitrary tokens/NFTs.
- Activity Center is a navigation hub and local checklist, not a live activity aggregator. Checklist state is local to the browser.
- Initial audit pass made no code changes; a subsequent Wallet hardening pass is recorded below. Live provider availability, CORS and browser/mobile end-to-end behavior remain unverified. Remaining recommendations: add vetted fallback endpoints to Wallet RPC calls if appropriate; make UI coverage and manual-refresh limits prominent.


## Wallet reliability hardening — 2026-12-26
- Updated `web3-vision-wallet.html` to attach `accountsChanged` and `chainChanged` listeners once per provider and remove prior listeners when switching providers where `removeListener` is supported.
- `readWallet()` now uses a captured account for the balance request and discards a response if the selected account changed while the request was in flight.
- Six-chain native-balance and twelve fixed-token RPC reads now have 12-second abort timeouts and visible per-item failure states.
- Multi-chain and token scans now snapshot the selected account and warn rather than presenting stale results if the account changes during a scan.
- Wallet code remains read-only: no transaction submission, message-signing, seed phrase, private-key, password or OTP collection was introduced.
- Changes committed in two small commits: `9291b919a756fcd277298861cc4b86f8bd517c72` and `e81163af338aadfbc1bd466e0533ad7daa9ec823`.
- Fallback RPCs are not yet configured for the Wallet page. No live browser/mobile test has been completed; code-level review is not proof of runtime success.

- Trade indicator correction: MACD histogram contribution to the alignment score previously used different scaling multipliers for positive and negative values (100 versus 8). It now uses a symmetric magnitude and sign, avoiding a built-in bullish/bearish weighting imbalance. This is a scoring consistency fix, not a validation that the signal is predictive.
