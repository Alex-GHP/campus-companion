# Campus Companion (Android, Java)

Aplicație Android demo pentru cerințele proiectului (3+ ecrane, Room, RecyclerView, SharedPreferences, meniu, culori/drawable personalizate, două tipuri de layout).

## Ce face
- Ecrane: Login, Home, Notes.
- Room DB cu seed de notițe și operații add/delete.
- RecyclerView pentru listarea notițelor.
- SharedPreferences rețin numele/emailul introdus la autentificare.
- Layout-uri: ConstraintLayout (Login, Home) și LinearLayout (Notes) + carduri în item-ul listei.
- Meniu (3 puncte) pentru navigare Home/Notes și Logout.

## Cum rulezi
1. Deschide Android Studio → **Open** → selectează folderul `campus-companion`.
2. Lasă Gradle să facă sync; dacă lipsesc SDK-urile, instalează Android SDK Platform 34 și Build-Tools 34.x (minSdk 24).
3. Rulează pe emulator sau dispozitiv fizic.

Alternativ CLI:
```bash
cd /home/mora/Work/campus-companion
./gradlew assembleDebug
```

## Flux de utilizare
1. Pornește aplicația, introdu nume + orice parolă, apăsă **Continuă** (date salvate în SharedPreferences).
2. Ecranul Home te salută și are buton către Notes.
3. În Notes:
   - **Adaugă notiță** pentru a salva în Room.
   - Ține apăsat pe o notiță pentru a o șterge.
   - Meniul oferă navigare sau Logout (șterge preferințele).

## Structură
- `app/src/main/java/com/example/campuscompanion/data`: Entity/DAO/DB Room + SessionManager (SharedPreferences).
- `app/src/main/java/com/example/campuscompanion/ui`: Activități, adapter RecyclerView, logică meniu.
- `app/src/main/res/layout`: Layout-urile ecranelor și dialogului.
- `app/src/main/res/drawable`: Iconițe și fundaluri custom.
- `app/src/main/res/menu`: Meniul de navigare.
- `app/src/main/res/values`: Culori, string-uri, teme.

