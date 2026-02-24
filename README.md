Generative AI notes/documentation:

I used AI for the design/implementation portion of the project as required by the rubric.

Queries included:
Define an interface NotificationMedium with a method send(String message)
Create two classes, EmailService and SMSService, that implement the interface.
Create a class AlertSystem that has a NotificationMedium object as a field.
Include a method setMedium(NotificationMedium medium) that allows you to swap the service at any time.
Include a method notifyUser(String message) that calls the send method of whichever medium is currently active.

Revisions: The JavaDocs documentation was then added to the output that was given to produce the final resulting code file

Commands used:
-For the JavaDoc generation: 
    javadoc NotificationApp.java

-For running the program from the CLI: 
    javac NotificationApp.java
    java NotificationApp
