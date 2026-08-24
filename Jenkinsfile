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
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'target/screenshots/**/*.png', allowEmptyArchive: true
        }
    }
}
