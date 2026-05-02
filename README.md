# 📊 LAB 18 : ViewModel et LiveData en Android

Ce projet est un travail de laboratoire professionnel conçu pour démontrer la puissance de l'architecture **Android Jetpack**, en se concentrant sur le pattern **MVVM (Model-View-ViewModel)**. Il explore en profondeur la gestion d'état robuste et les composants conscients du cycle de vie.

## 🎬Vidéo de démonstration

Vous pouvez visualiser le test de l'application ici :
---
https://github.com/user-attachments/assets/404cd277-787f-4f49-92bf-0c77c0f51ad5


## 🎯 Objectifs du Projet

La mission principale de ce projet est de maîtriser les concepts suivants :

1.  **Compréhension du Changement de Configuration** : Analyser en profondeur pourquoi une variable classique est perdue à chaque rotation d’écran (destruction/re-création de l'Activity).
2.  **Limites du Passé** : Voir concrètement les limites de l'ancienne méthode `onSaveInstanceState()`.
3.  **Maîtrise du ViewModel** : Implémenter un `ViewModel` qui survit automatiquement aux changements de configuration.
4.  **Réactivité avec LiveData** : Utiliser `LiveData` pour garantir que l'interface utilisateur ne soit mise à jour que lorsque l'Activity est active (Lifecycle-aware).
5.  **Concepts Internes et Mécanismes** : Découvrir les rouages de Jetpack :
    - Pattern `LifecycleOwner` et `Observer`.
    - Fonctionnement du `ViewModelStore`.
    - Distinction `MutableLiveData` vs `LiveData` (Encapsulation).
    - Utilisation de `setValue()` (Thread principal) vs `postValue()` (Thread d'arrière-plan).
6.  **Scénarios de Tests Réels** : Valider l'implémentation face à :
    - Des rotations multiples et changements de thème (Sombre/Clair).
    - La mort du processus (Process death).
    - Des mises à jour via des threads en arrière-plan.
7.  **Standards 2026** : Appliquer les meilleures pratiques Android avec **Jetpack 2.10.0**.

---

## 🏗️ Architecture et Fonctionnement

L'application suit une séparation stricte des responsabilités via deux couches principales :

### 1. La Couche Logique (`CounterViewModel.java`)
- **Persistance** : Gère l'état `nia_countState`. Grâce au `ViewModelStore`, cette instance est conservée tant que l'Activity n'est pas définitivement terminée.
- **Intégrité des Données** : Utilise `MutableLiveData` en interne mais expose un `LiveData` immuable à la Vue pour empêcher toute modification non autorisée.
- **Logique Métier** : Effectue les calculs (incrémentation, décrémentation, remise à zéro) indépendamment du thread UI.

### 2. La Couche Vue (`MainActivity.java`)
- **Réactivité** : Observe le ViewModel via un observer `nia_updatedVal`.
- **Efficacité** : L'interface (`nia_txtDisplay`) n'est mise à jour que lorsque les données changent réellement et que la vue est visible.
- **Interaction** : Lie les actions utilisateur (clics sur `nia_btnPlus`, `nia_btnMinus`) directement aux méthodes du ViewModel.

---

## 🎨 Design et Personnalisation

- **Thème Visuel** : Un design soigné avec un arrière-plan **Rose Clair** (`#F8BBD0`) et des boutons **Rose Foncé** (`#C2185B`).
- **Lisibilité** : Le compteur central utilise une couleur **Mauve/Violette** (`#7B1FA2`) pour un contraste et un impact visuel optimal.
- **Localisation** : L'interface utilisateur est entièrement en **Anglais** pour répondre aux standards professionnels internationaux.

---

## ⚙️ Spécifications Techniques

- **Compile SDK** : 36
- **Min SDK** : 24
- **Langage** : Java 11
- **Version Jetpack** : 2.10.0 (Stable)

### Dépendances :
```gradle
implementation "androidx.lifecycle:lifecycle-viewmodel:2.10.0"
implementation "androidx.lifecycle:lifecycle-livedata:2.10.0"
```

---

## ✍️ Réalisation

Ce projet a été conçu et documenté dans le cadre d'une étude approfondie sur le développement mobile Android.

**Réalisé par :**  
**Niama Naftaoui**  
