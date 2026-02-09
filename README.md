# flowable-backend-customizations

This repo is meant to provide an example of how to author custom Java/Spring extensions for Flowable, test them in a local environment, and add those customizations to a Flowable Docker image.

### Runbook

1) `mvn clean install` 
  build the customizations jar file, and the example app
2) `cd flowable-work-customizations-app`
3) `mvn spring-boot:run` 
  This will run an example Flowable spring-boot app that includes the customizations from the flowable-work-customizations directory. 
4) `cd .. && docker build -t my-flowable-work:latest .`
  Return to the parent directory and build the Docker image, which starts from the standard Flowable image at repo.flowable.com, and copy the flowable-work-customizations jar file into /additional-classpath/, where Flowable app will append all jar files in the directory to the classpath, thus injecting the customizations into the runtime env.
