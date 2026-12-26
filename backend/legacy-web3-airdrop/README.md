# WEB3 VISION — Airdrop Campaign API

Backend scaffold untuk menerima pengajuan kampanye dari Airdrop Live Hub dan meninjaunya melalui endpoint admin. Ini **belum aktif/deployed** sampai D1 dan Worker dipasang di akun Cloudflare.

## Isolasi & prasyarat
- Buat **database D1 khusus WEB3 VISION**. Jangan gunakan database LDV Finance yang sudah ada.
- Buat Worker baru, misalnya `web3-vision-airdrop-api`.
- Binding D1 pada Worker: variable name `WEB3_DB`, pilih database khusus tersebut.
- Tambahkan Worker secret bernama `ADMIN_TOKEN` (token acak panjang, minimal 32 karakter). Jangan commit token ke GitHub atau masukkan ke file HTML.
- Worker membatasi CORS ke origin `https://lukiirwansyah76-bot.github.io`. GitHub Pages untuk repo `/web3-vision/` tetap memakai origin host tersebut; path repo tidak menjadi bagian dari header `Origin`. Karena beberapa proyek Pages pada host yang sama berbagi origin, CORS tidak dapat membatasi hanya path `/web3-vision/`.

## Buat database & tabel
Dengan Wrangler:
```bash
npx wrangler d1 create web3-vision-airdrop
npx wrangler d1 execute web3-vision-airdrop --remote --file=./schema.sql
```

Catat database_id dari output create, lalu isi konfigurasi Worker:
```toml
name = "web3-vision-airdrop-api"
main = "worker.js"
compatibility_date = "2026-12-16"

[[d1_databases]]
binding = "WEB3_DB"
database_name = "web3-vision-airdrop"
database_id = "ISI_DATABASE_ID_DARI_CLOUDFLARE"
```

Pasang secret dan deploy:
```bash
npx wrangler secret put ADMIN_TOKEN
npx wrangler deploy
```

## API
- `GET /api/health` — status layanan.
- `POST /api/submissions` — kiriman publik, wajib nama proyek, URL website resmi, URL pengumuman resmi, dan persyaratan.
- `GET /api/admin/submissions` — daftar kiriman, wajib header `Authorization: Bearer <ADMIN_TOKEN>`.
- `GET /api/admin/submissions?status=pending` — filter status.
- `PATCH /api/admin/submissions` — ubah status menjadi `pending|reviewing|approved|rejected`, wajib token admin.

## Pengamanan sebelum dibuka untuk publik
1. Aktifkan Cloudflare rate limiting/WAF untuk `POST /api/submissions` (misalnya batas awal 5 request per IP per 10 menit, sesuaikan setelah pemantauan).
2. Jangan pernah meminta seed phrase, private key, OTP, atau password wallet.
3. Admin token hanya dimasukkan melalui pengaturan secret Worker; jangan taruh di repo, URL, atau localStorage.
4. Persetujuan admin belum otomatis menerbitkan kampanye. Publikasi tetap harus melalui verifikasi manual sumber resmi, syarat, wilayah, biaya, dan tenggat.
5. Periksa backup D1 dan kebijakan retensi data sebelum produksi.

## Status saat ini
File ini adalah fondasi backend. Worker belum dipasang ke akun Cloudflare dan form publik belum diarahkan ke API. Airdrop Live Hub yang sekarang tetap berjalan dengan penyimpanan draft lokal sampai integrasi backend selesai.


## Standalone migration status
This source is preserved only. It is not deployed or integrated with the standalone site's public form. The Worker CORS allowlist uses the GitHub Pages host origin `https://lukiirwansyah76-bot.github.io`, which is also the browser origin for the standalone `/web3-vision/` project; CORS cannot distinguish the repository path. Keep this scaffold undeployed until a dedicated D1 database is created, secrets are configured through Cloudflare, platform-level rate limiting is enabled, and API/security tests pass. If the site later moves to a different host, update the allowlist to that host's exact origin. Never commit the admin token or other secrets to GitHub.
