# TP Jenkins Pipeline — EMSI 5DDSIT

**Élément de Module :** DevOps  
**Encadré par :** Pr. KOUISSI Mohamed  
**Année Universitaire :** 2026/2027  
**Réalisé par :** Hala El Hmaidi (`halaelhmaidi1@gmail.com`)

---

## 1. Objectif du TP

L'objectif de ce TP est de mettre en place un **Pipeline CI/CD déclaratif** avec **Jenkins** à l'aide d'un fichier `Jenkinsfile` versionné sur GitHub (approche *Pipeline as Code*), afin d'automatiser la récupération du code source, la compilation, l'exécution des tests unitaires JUnit et le packaging d'une application Java Maven.

---

## 2. Prérequis & Structure du Projet

* **Java :** JDK 17+
* **Build Tool :** Apache Maven 3.9+
* **CI/CD :** Jenkins (configuré avec un outil Maven nommé `Maven3`)
* **Gestionnaire de version :** Git & GitHub

```text
TPPipeLine-ElHmaidiHala/
├── pom.xml
├── Jenkinsfile
├── README.md
├── Rapport_TPPipeLine.docx
├── images/
│   ├── 01-configuration-pipeline.png
│   ├── 02-stage-view.png
│   └── 03-console-output.png
└── src/
    ├── main/java/com/emsi/devops/App.java
    └── test/java/com/emsi/devops/AppTest.java
```

---

## 3. Description des Étapes du `Jenkinsfile`

Le fichier `Jenkinsfile` suit une syntaxe **Declarative Pipeline** structurée en 4 étapes principales :

1. **Checkout :** Récupère automatiquement le code source depuis le dépôt GitHub configuré (`checkout scm`).
2. **Build :** Compile les classes Java du projet avec `mvn clean compile`.
3. **Test :** Exécute les tests unitaires JUnit 5 avec `mvn test` (3 tests sur la classe `App`).
4. **Package & Run :** Génère l'archive exécutable `.jar` avec `mvn package -DskipTests` puis exécute l'application (`java -jar target/tp-pipeline-1.0-SNAPSHOT.jar`).

Un bloc `post` affiche un message de confirmation en cas de succès ou d'alerte en cas d'échec.

---

## 4. Procédure de Configuration dans Jenkins

1. Dans Jenkins, vérifier que l'outil Maven `Maven3` est configuré dans **Manage Jenkins → Tools → Maven installations** (avec installation automatique ou chemin local).
2. Cliquer sur **New Item**, saisir le nom `TPPipeLine`, sélectionner **Pipeline** puis valider avec **OK**.
3. Dans la section **Pipeline** :
   * **Definition :** `Pipeline script from SCM`
   * **SCM :** `Git`
   * **Repository URL :** `https://github.com/HalaClickCraft/TPPipeLine-ElHmaidiHala.git`
   * **Branch Specifier :** `*/main`
   * **Script Path :** `Jenkinsfile`
4. Cliquer sur **Save**, puis lancer le pipeline via **Build Now**.

---

## 5. Captures d'Exécution

### 5.1. Configuration du Pipeline dans Jenkins
![Configuration du Pipeline](images/01-configuration-pipeline.png)

### 5.2. Vue des Étapes (Stage View)
![Stage View](images/02-stage-view.png)

### 5.3. Sortie Console (Console Output)
![Console Output](images/03-console-output.png)

---

## 6. Conclusion

Ce TP nous a permis de maîtriser l'automatisation du cycle de build et de test d'un projet Java Maven avec **Jenkins Pipeline** et le concept de **Pipeline as Code** via `Jenkinsfile`, garantissant un retour rapide (*feedback loop*) et une meilleure fiabilité à chaque modification du code.
