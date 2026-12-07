# CardFight Games

Crayon games: **Card Duel** and **Memory Match**.

- **Vs Computer** (single player): both games, with Easy / Normal / Hard levels.
- **With friends** (hotspot): everyone joins the same hotspot and opens the app. Up to 4 phones
  can play **Memory Match**; **Card Duel** is for exactly 2 phones. The phone hosting the
  hotspot picks the game. Relay mode (below) is 2 phones only.
Standalone: no file access, no background service, no photo or notification permissions.

Edit `app/src/main/java/com/dcimdrop/RelayConfig.kt` to play from different places through a
relay (set `URL` and `ROOM`, the same on both phones). With both left empty, both phones join
the same hotspot instead. To mark the host phone in relay mode, long-press the title on the
menu screen once on that phone.
