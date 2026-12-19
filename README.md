# 📱 PrésenceManager — Application Android de Gestion des Présences

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Material Design](https://img.shields.io/badge/Material%20Design-757575?style=for-the-badge&logo=materialdesign&logoColor=white)
![OFPPT / CMC](https://img.shields.io/badge/OFPPT-CMC-003366?style=for-the-badge)

> **Module :** M203 — Développer des interfaces utilisateurs sous Android  
> **Filière :** Développement Digital — Option Applications Mobiles  
> **Établissement :** Cité des Métiers et des Compétences (CMC) / OFPPT  
> **Auteur / Développeur :** Aymen El yaakoubi  
> **Dépôt GitHub :** [https://github.com/Aymen-ELYAAKOUBI/PresenceManager](https://github.com/Aymen-ELYAAKOUBI/PresenceManager)

---

## 📋 Table des matières
1. [À propos du projet](#-à-propos-du-projet)
2. [Aperçu des Travaux Pratiques (TP01 à TP08)](#-aperçu-des-travaux-pratiques-tp01-à-tp08)
3. [Concepts clés et Architecture](#-concepts-clés-et-architecture)
4. [Structure du Projet](#-structure-du-projet)
5. [Installation et Exécution](#-installation-et-exécution)
6. [Auteur & Licence](#-auteur--licence)

---

## 🚀 À propos du projet
**PrésenceManager** est une application Android moderne conçue pour les établissements de formation afin de faciliter la gestion des présences et des absences des stagiaires. 

Le projet regroupe les réalisations des travaux pratiques (TP01 à TP08) du module M203, allant de la conception des layouts de base à la création de composants personnalisés (*Custom Views*) et l'intégration des normes **Material Design**.

---

## 📊 Aperçu des Travaux Pratiques (TP01 à TP08)

### 🏠 TP01 — Écran d'accueil (`MainActivity`)
* **Layout :** `LinearLayout` vertical avec padding de `24dp` et fond `#F8FAFC`.
* **Composants :** Logo, Titre (`28sp`, bold), Description, Bouton d'action et Pied de page.
* **Fonctionnalité :** Navigation vers le tableau de bord au clic sur *"Commencer l'appel"*.

---

### 📈 TP02 — Tableau de Bord (`DashboardActivity`)
* **Layouts Combinés :**
  * `ConstraintLayout` (`layoutDashboard`) : Conteneur principal.
  * `RelativeLayout` (`layoutHeader`) : En-tête supérieur bleu marine (`#1E3A5F`).
  * `GridLayout` (`gridFonctionnalites`) : Grille 2×2 regroupant 4 cartes de fonctionnalités (*Groupes*, *Faire l'appel*, *Historique*, *Statistiques*).
  * `FrameLayout` (`frameAppel`) : Superposition du badge de notification rouge sur l'icône d'appel.

---

### ⚡ TP03 — Gestion des Événements & Interactions
* **Clic Simple (`OnClickListener`) :** Navigation immédiate vers chaque activité de destination.
* **Appui Long (`OnLongClickListener`) :** Affichage de messages `Toast` informatifs sur les cartes.
* **Double-Clic (`GestureDetector` + `onDoubleTap`) :** Double-taper l'icône de profil ouvre la boîte de dialogue *"À propos"*.
* **Liens Cliquables (`Linkify`) :** Clic sur le pied de page affiche les *"Informations du développeur"* avec lien GitHub interactif.

---

### 🎯 TP04 — Menus Android & Actions Contextuelles
* **Menu d'options (`menu_options_dashboard.xml`) :** Intégré à la `MaterialToolbar` avec navigation rapide et confirmation de sortie.
* **Menu Contextuel Flottant (`menu_context_dashboard.xml`) :** Accessible par appui maintenu sur les cartes du tableau de bord.
* **Contextual Action Bar (CAB) (`menu_cab_dashboard.xml`) :** Déclenché par le bouton *"Activer CAB"*.
* **PopupMenu (`menu_popup_dashboard.xml`) :** Déclenché par le bouton *"Menu Pop-up"*.

---

### 📜 TP05 — ListView & Comparaison des Adaptateurs (`GroupesActivity`)
* **Objectif :** Comparer l'utilisation de deux adaptateurs sur la même `ListView` (`lvGroupes`) :
  1. **Mode `ArrayAdapter` :** Affichage simple de chaînes de caractères (`DEVAM201` à `DEVAM210`) avec `simple_list_item_1` et réaction par `Toast`.
  2. **Mode `BaseAdapter` (`GroupeAdapter`) :** Affichage d'une liste structurée de données ([`Groupe.kt`](file:///C:/Users/user/AndroidStudioProjects/PresenceManager/app/src/main/java/com/example/presencemanager/Groupe.kt)) via [`item_groupe.xml`](file:///C:/Users/user/AndroidStudioProjects/PresenceManager/app/src/main/res/layout/item_groupe.xml). Utilise le patron **ViewHolder** et le recyclage `convertView`. Le clic ouvre un `AlertDialog` affichant l'effectif des stagiaires.

---

### 🎨 TP07 — Ressources, Styles & Material Design
* **Centralisation des Couleurs ([`colors.xml`](file:///C:/Users/user/AndroidStudioProjects/PresenceManager/app/src/main/res/values/colors.xml)) :** Déclaration des couleurs officielles (`navy` `#1E3A5F`, `red` `#CB1111`, `white` `#FFFFFF`, `screen_bg` `#F5F7FB`).
* **Ressources Textuelles ([`strings.xml`](file:///C:/Users/user/AndroidStudioProjects/PresenceManager/app/src/main/res/values/strings.xml)) :** Déclaration de toutes les chaînes pour la réutilisation et l'internationalisation (`validate_attendance`, `dashboard_title`).
* **Style Réutilisable ([`styles.xml`](file:///C:/Users/user/AndroidStudioProjects/PresenceManager/app/src/main/res/values/styles.xml)) :** Création du style `TitleStyle` (22sp, bold, `@color/navy`) appliqué sur les titres d'activités.
* **Material Components :** Intégration du thème Material3 / MaterialComponents, cartes d'élévation et bouton de validation `MaterialButton` rouge (`@color/red`, `app:cornerRadius="12dp"`) dans [`activity_appel.xml`](file:///C:/Users/user/AndroidStudioProjects/PresenceManager/app/src/main/res/layout/activity_appel.xml).

---

### ✏️ TP08 — Canvas & Vues Personnalisées (`ProgressionView`)
* **Custom View ([`ProgressionView.kt`](file:///C:/Users/user/AndroidStudioProjects/PresenceManager/app/src/main/java/com/example/presencemanager/ProgressionView.kt)) :** Composant graphique personnalisé héritant de `View`.
* **Dessin sur Canvas :** Utilisation de كائنات `Paint` (`bgPaint`, `arcPaint`, `textPaint`) pour dessiner un anneau de fond, un arc de progression (0 % à 100 %) et un pourcentage centré.
* **Mise à jour dynamique :** La méthode `setProgressionValeur(valeur)` utilise `invalidate()` pour forcer le redessin par `onDraw()`.
* **Interaction ([`StatistiquesActivity.kt`](file:///C:/Users/user/AndroidStudioProjects/PresenceManager/app/src/main/java/com/example/presencemanager/StatistiquesActivity.kt)) :** Deux boutons de test (`-10 %` et `+10 %`) permettent de modifier la valeur de progression en temps réel.

---

## 🏗️ Structure du Projet

```text
PresenceManager/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/presencemanager/
│   │   │   │   ├── MainActivity.kt          # Accueil (TP01 + TP03)
│   │   │   │   ├── DashboardActivity.kt     # Tableau de bord (TP02 + TP03 + TP04)
│   │   │   │   ├── GroupesActivity.kt       # Liste des groupes (TP05)
│   │   │   │   ├── Groupe.kt                # Modèle de données Groupe (TP05)
│   │   │   │   ├── GroupeAdapter.kt         # Adaptateur sur-mesure BaseAdapter (TP05)
│   │   │   │   ├── AppelActivity.kt         # Saisie de l'appel (TP07)
│   │   │   │   ├── HistoriqueActivity.kt    # Historique des séances
│   │   │   │   ├── StatistiquesActivity.kt  # Statistiques de présence (TP08)
│   │   │   │   └── ProgressionView.kt       # Custom View avec Canvas & Paint (TP08)
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml         # Layout Accueil
│   │   │   │   │   ├── activity_dashboard.xml    # Layout Tableau de Bord
│   │   │   │   │   ├── activity_groupes.xml      # Layout Liste des Groupes
│   │   │   │   │   ├── item_groupe.xml           # Ligne personnalisée de ListView
│   │   │   │   │   ├── activity_appel.xml        # Layout Validation d'Appel
│   │   │   │   │   ├── activity_historique.xml   # Layout Historique
│   │   │   │   │   └── activity_statistiques.xml # Layout Statistiques & Custom View
│   │   │   │   ├── menu/
│   │   │   │   │   ├── menu_options_dashboard.xml
│   │   │   │   │   ├── menu_context_dashboard.xml
│   │   │   │   │   ├── menu_cab_dashboard.xml
│   │   │   │   │   └── menu_popup_dashboard.xml
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml                # Centralisation des couleurs (TP07)
│   │   │   │   │   ├── strings.xml               # Centralisation des nصوص (TP07)
│   │   │   │   │   ├── styles.xml                # TitleStyle (TP07)
│   │   │   │   │   └── themes.xml                # Thème Material Components (TP07)
│   │   │   │   └── drawable/
│   │   │   │       ├── ic_launcher_background.xml # Fond de l'icône adaptative
│   │   │   │       └── ic_launcher_foreground.xml # Icône adaptative PrésenceManager
│   │   │   └── AndroidManifest.xml
└── README.md
```

---

## ⚙️ Installation et Exécution

1. **Cloner le dépôt GitHub :**
   ```bash
   git clone https://github.com/Aymen-ELYAAKOUBI/PresenceManager.git
   ```
2. **Ouvrir le projet dans Android Studio.**
3. **Synchroniser avec Gradle** (`File > Sync Project with Gradle Files`).
4. **Lancer l'application** sur un émulateur Android (API 29+) ou un appareil physique (`Run 'app'`).

---

## 👤 Auteur

* **Aymen El yaakoubi**
* **Dépôt GitHub :** [PresenceManager](https://github.com/Aymen-ELYAAKOUBI/PresenceManager)
* **Filière :** Développement Digital — Option Applications Mobiles (OFPPT / CMC)
