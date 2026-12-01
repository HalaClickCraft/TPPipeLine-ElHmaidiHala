pipeline {
    agent any

    // Alternative avec un agent Docker dédié :
    // agent {
    //     docker {
    //         image 'maven:3.9-eclipse-temurin-17'
    //         args '-v $HOME/.m2:/root/.m2'
    //     }
    // }

    tools {
        maven 'Maven3'
    }

    options {
        skipDefaultCheckout(true)
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Récupération du code source depuis GitHub...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compilation du projet Maven...'
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Exécution des tests unitaires JUnit...'
                sh 'mvn test'
            }
        }

        stage('Package & Run') {
            steps {
                echo 'Création du JAR exécutable et exécution...'
                sh 'mvn package -DskipTests'
                sh 'java -jar target/tp-pipeline-1.0-SNAPSHOT.jar'
            }
        }
    }

    post {
        success {
            echo 'Pipeline exécuté avec succès !'
        }
        failure {
            echo 'Échec du pipeline. Vérifiez les logs dans Console Output.'
        }
    }
}
