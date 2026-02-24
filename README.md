Generative AI notes/documentation:

I used AI for the design/implementation portion of the project as required by the rubric.

Queries included:
Define an interface NotificationMedium with a method send(String message)
Create two classes, EmailService and SMSService, that implement the interface.
Create a class AlertSystem that has a NotificationMedium object as a field.
Include a method setMedium(NotificationMedium medium) that allows you to swap the service at any time.
Include a method notifyUser(String message) that calls the send method of whichever medium is currently active.

Revisions: The JavaDocs documentation was then added to the output that was given to produce the final resulting code file

Project Purpose:
    -This is a project that helped with learning conposition. We implemented a notification system in Java. Instead of creating a complex inheritance tree, we used composition to allow the system to change behavior.

Quick Start:
    -Ensure the system environment has all requirements (mentioned in section below)
    -Download the code manually/extract the ZIP file, or clone the repository using Git commands.
    -Open a terminal and navigate to the correct directory location.
    -For running the program from the CLI, use: 
        javac NotificationApp.java
        java NotificationApp
    -For the JavaDoc generation, use: 
        javadoc NotificationApp.java

Requirements:
    -Computer with command line interface
    -Java/JDK installed on system, PATH System Environment Variable set
        -Tested on Windows 11, with Visual Studio Code terminal
