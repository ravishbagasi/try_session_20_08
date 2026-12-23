pipeline {
    agent any

    options {
        timestamps()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Run Test Suite') {
            steps {
                bat 'mvn -B test "-Dtest=tests.LoginTest,tests.LoginSuccessTest,tests.ComplexUiTest,tests.ExceptionHandlingTest,tests.FrameworkTrainingTest"'
            }
        }
        stage('Sonar Analysis') {
                steps {
                   withSonarQubeEnv("Nagp_DevTestOps_Session_Sonar")
                    {
                        bat "mvn org.sonarsource.scanner.maven:sonar-maven-plugin:4.0.0.4121:sonar"
                    }
                }
            }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'target/screenshots/**/*.png', allowEmptyArchive: true
        }
    }
}
