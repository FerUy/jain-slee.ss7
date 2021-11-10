pipeline {
	agent any

	tools {
	    jdk 'JDK 11'
		maven 'Maven_3.6.3'
	}
	parameters {
	    string(name: 'JAIN_SLEE_SS7_MAJOR_VERSION', defaultValue: '8.0.0', description: 'The major version for JAIN-SLEE.SS7 version')
	    string(name: 'JSS7_VERSION', defaultValue: '8.3.0-259', description: 'The version number of RestComm-jSS7 for JAIN-SLEE.SS7')
	}

	stages{

	    stage('Set Version') {
	        steps{
				sh "mvn versions:set -DnewVersion=${params.JAIN_SLEE_SS7_MAJOR_VERSION}-${BUILD_NUMBER}"
				sh 'mvn versions:commit'
	        }
	    }

		stage("Build project with Maven") {
			steps {
				echo "Building JAIN SLEE SS7 version (#${params.JAIN_SLEE_SS7_MAJOR_VERSION}-${BUILD_NUMBER})"
				script {
					currentBuild.displayName = "#${params.JAIN_SLEE_SS7_MAJOR_VERSION}-${BUILD_NUMBER}"
					currentBuild.description = "Jain Slee SS7 build"
				}
				sh "mvn clean install -Dss7.version=${params.JSS7_VERSION} -Dmaven.test.skip=true"
				echo "Maven build completed."
			}
		}

		stage("Build a Wildfly release version") {
			steps {
				echo "Building a wildfly release version of #${params.JAIN_SLEE_SS7_MAJOR_VERSION}-${BUILD_NUMBER}"
       	        sh "mvn clean install -Dss7.version=${params.JSS7_VERSION} -Prelease-wildfly -Drelease.dir=../../../${params.JAIN_SLEE_SS7_MAJOR_VERSION}-${BUILD_NUMBER}"
				echo "Building wildfly version completed."
			}
		}

		stage("Zip Resources") {
			steps{
                dir("${params.JAIN_SLEE_SS7_MAJOR_VERSION}-${BUILD_NUMBER}/resources") {
                    sh 'zip -r cap.zip cap'
                    sh 'zip -r map.zip map'
                    sh 'zip -r tcap.zip tcap'
                    sh 'zip -r isup.zip isup'
                    echo 'Deleting sub folders'
                    sh 'rm -rf cap map tcap isup'
                }
            }
		}

		stage('Save Artifacts') {
            when {
                branch 'master'
            }
            steps {
                echo "Archiving JAIN SLEE SS7 version ${params.JAIN_SLEE_SS7_MAJOR_VERSION}-${BUILD_NUMBER}"
                archiveArtifacts artifacts: "${params.JAIN_SLEE_SS7_MAJOR_VERSION}-${BUILD_NUMBER}/", followSymlinks: false, onlyIfSuccessful: true
            }
        }

		stage('Push to Repo') {
		    when {
		        branch 'master'
		    }
			steps {
				sshagent(['ssh_grafana']) {
					sh "scp -r ${params.JAIN_SLEE_SS7_MAJOR_VERSION}-${BUILD_NUMBER}/ root@127.0.0.1:/var/www/html/RestComm/jain-slee.ss7"
				}
				sh "rm -rf ${params.JAIN_SLEE_SS7_MAJOR_VERSION}-${BUILD_NUMBER}"
			}
		}

		stage('Push to jFrog') {
		    when{anyOf{branch 'master'; branch 'release'}}
		    steps{
		        sh 'mvn deploy -Dmaven.test.skip=true'
		    }
		}
	}

	post {
		success {
			echo "Successfully build"
		}

		always {
			echo "This will be called always. After testing do clean up"
		}
	}
}
