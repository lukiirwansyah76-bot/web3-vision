(()=>{"use strict";if(document.getElementById("ldv-world-launcher"))return;
const compactStyle=document.createElement("style");compactStyle.id="ldvw-global-launcher-fix";compactStyle.textContent=`
#ldv-world-launcher.ldvw-global-launcher{box-sizing:border-box!important;width:64px!important;height:64px!important;min-height:64px!important;padding:0!important;border-radius:50%!important;overflow:hidden!important;display:grid!important;place-items:center!important}
#ldv-world-launcher.ldvw-global-launcher .ldvw-globe-wrap{width:64px!important;height:64px!important;flex:0 0 64px!important}
#ldv-world-launcher.ldvw-global-launcher .ldvw-globe-wrap>.ldvw-orb{width:38px!important;height:38px!important}
#ldv-world-launcher.ldvw-global-launcher .ldvw-orb-ring{width:64px!important;height:64px!important;font-size:7px!important;letter-spacing:1px!important}
@media(max-width:600px){#ldv-world-launcher.ldvw-global-launcher{top:auto!important;right:12px!important;bottom:14px!important;width:56px!important;height:56px!important;min-height:56px!important}#ldv-world-launcher.ldvw-global-launcher .ldvw-globe-wrap{width:56px!important;height:56px!important;flex-basis:56px!important}#ldv-world-launcher.ldvw-global-launcher .ldvw-globe-wrap>.ldvw-orb{width:33px!important;height:33px!important}#ldv-world-launcher.ldvw-global-launcher .ldvw-orb-ring{width:56px!important;height:56px!important;font-size:6.2px!important;letter-spacing:.8px!important}}
`;document.head.append(compactStyle);
const base="https://lukiirwansyah76-bot.github.io";
const projects=[
{name:"LUKI DIGITAL VISION",desc:"Pusat identitas dan navigasi ekosistem LDV.",status:"ONLINE",kind:"online",url:base+"/"},
{name:"WEB3 VISION",desc:"Platform belajar, eksplorasi, dan alat praktis Web3.",status:"ONLINE",kind:"online",url:base+"/web3-vision/"},
{name:"LDV SMART TOOLS",desc:"Kumpulan alat digital praktis untuk kebutuhan sehari-hari.",status:"ONLINE",kind:"online",url:base+"/smart-tools/"},
{name:"LDV GLOBAL PICKS",desc:"Panduan produk dan pilihan praktis untuk pasar global.",status:"ONLINE",kind:"online",url:base+"/global-tech-picks.html"},
{name:"LDV AI STUDIO",desc:"Workspace kreator; mesin generasi AI belum terhubung.",status:"COMING SOON",kind:"soon",url:base+"/ldv-ai-studio/"},
{name:"LDV QUICKTOOLS",desc:"Layanan QuickTools dan integrasi backend masih dalam tahap penyelesaian dan pengujian.",status:"COMING SOON",kind:"soon"},
{name:"LDV BOT NETWORK",desc:"Pusat navigasi bot Telegram, asisten, dan otomasi LDV.",status:"COMING SOON",kind:"soon"},
{name:"LDV QUICKTOOLS TELEGRAM BOT",desc:"Bot layanan LDV yang masih dalam tahap integrasi dan pengujian.",status:"COMING SOON",kind:"soon"},
{name:"LDV ISLAND",desc:"Dunia interaktif untuk eksplorasi, permainan, dan layanan.",status:"COMING SOON",kind:"soon"},
{name:"VIQUN",desc:"Platform independen dalam tahap perencanaan.",status:"PLANNED",kind:"planned"},
{name:"LDV CREATOR NETWORK",desc:"Ekosistem kreator; peluncuran dan layanan publik belum tersedia.",status:"PLANNED",kind:"planned"}
];
const launcher=document.createElement("button");launcher.id="ldv-world-launcher";launcher.type="button";launcher.setAttribute("aria-haspopup","dialog");launcher.setAttribute("aria-controls","ldv-world-panel");launcher.setAttribute("aria-label","Buka LDV Digital World");launcher.innerHTML='<span class="ldvw-globe-wrap"><span class="ldvw-orb" aria-hidden="true"></span><svg class="ldvw-orb-ring" viewBox="0 0 180 180" aria-hidden="true"><defs><path id="ldvw-ring-top" d="M 18,90 A 72,72 0 0 1 162,90"/><path id="ldvw-ring-bottom" d="M 162,90 A 72,72 0 0 1 18,90"/></defs><text><textPath href="#ldvw-ring-top" startOffset="50%" text-anchor="middle">LDV DIGITAL WORLD</textPath></text><text><textPath href="#ldvw-ring-bottom" startOffset="50%" text-anchor="middle">ONE DIGITAL ECOSYSTEM</textPath></text></svg></span>';
const hero=document.querySelector("#home > .hero");
if(hero){launcher.classList.add("ldvw-inline-launcher","ldvw-hero-launcher");hero.append(launcher);const alignToHeading=()=>{const heading=hero.querySelector("h1");if(heading){launcher.style.setProperty("--ldvw-heading-center",(heading.offsetTop+heading.offsetHeight/2)+"px")}};alignToHeading();window.addEventListener("resize",alignToHeading,{passive:true});if("ResizeObserver"in window){new ResizeObserver(alignToHeading).observe(hero.querySelector("h1"))}}else{launcher.classList.add("ldvw-global-launcher");document.body.append(launcher)}
const panel=document.createElement("div");panel.id="ldv-world-panel";panel.setAttribute("aria-hidden","true");panel.innerHTML='<section class="ldvw-dialog" role="dialog" aria-modal="true" aria-labelledby="ldvw-title"><button class="ldvw-close" type="button" aria-label="Tutup menu">×</button><header class="ldvw-head"><span class="ldvw-orb" aria-hidden="true"></span><h2 id="ldvw-title">LDV DIGITAL WORLD</h2><p>ONE DIGITAL ECOSYSTEM · INDEPENDENT PROJECTS, CONNECTED TOGETHER</p></header><div class="ldvw-grid"></div><footer class="ldvw-foot">ONLINE = READY TO USE · COMING SOON = IN DEVELOPMENT · PLANNED = NOT STARTED</footer></section>';
const grid=panel.querySelector(".ldvw-grid");
projects.forEach(p=>{const card=document.createElement("article");card.className="ldvw-card";const title=document.createElement("h3");title.textContent=p.name;const status=document.createElement("span");status.className="ldvw-status "+p.kind;status.textContent=p.status;const desc=document.createElement("p");desc.textContent=p.desc;card.append(title,status,desc);if(p.url){const link=document.createElement("a");link.href=p.url;link.textContent="BUKA PLATFORM →";card.append(link)}grid.append(card)});
document.body.append(panel);
const close=()=>{panel.setAttribute("aria-hidden","true");launcher.focus()};
launcher.addEventListener("click",()=>{panel.setAttribute("aria-hidden","false");panel.querySelector(".ldvw-close").focus()});
panel.querySelector(".ldvw-close").addEventListener("click",close);
panel.addEventListener("click",e=>{if(e.target===panel)close()});
document.addEventListener("keydown",e=>{if(e.key==="Escape"&&panel.getAttribute("aria-hidden")==="false")close()});
})();
/* LDV responsive heading layer */
(function(){
  if(document.querySelector('link[data-ldv-heading-layer]')) return;
  var link=document.createElement('link');
  link.rel='stylesheet';
  link.href='https://lukiirwansyah76-bot.github.io/web3-vision/assets/ldv-readable-headings.css?v=20261227-mobile-fix1';
  link.setAttribute('data-ldv-heading-layer','');
  document.head.appendChild(link);
})();
