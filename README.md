# BookWebCATC (`FinalProj_SD1`)
Members: BRAYN ORBIGO, JERELLE FLORES, SEAN RASHID BALIZA, JAY LAURO BASQUINAS, JADE BERNAL

Full-stack Spring Boot and H2-backed online library borrowing portal for CATC students and librarians.

## Project Structure

```text
FinalProj_SD1/
├── .idea/
├── .mvn/
├── data/
├── .gitattributes
├── .gitignore
├── HELP.md
├── mvnw
├── mvnw.cmd
├── pom.xml
├── README.md
├── target/
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── example/
    │   │           └── finalproj_sd1/
    │   │               ├── FinalProjSd1Application.java
    │   │               ├── config/
    │   │               │   ├── DataInitializer.java
    │   │               │   └── SecurityConfig.java
    │   │               ├── controller/
    │   │               │   ├── CurrentUserController.java
    │   │               │   ├── LibraryApiController.java
    │   │               │   └── PortalPageController.java
    │   │               ├── dto/
    │   │               │   ├── BookRequest.java
    │   │               │   ├── BookResponse.java
    │   │               │   ├── BorrowRequest.java
    │   │               │   └── BorrowResponse.java
    │   │               ├── entity/
    │   │               │   ├── AppUser.java
    │   │               │   ├── BorrowRecord.java
    │   │               │   └── LibraryBook.java
    │   │               ├── exception/
    │   │               │   ├── DuplicateResourceException.java
    │   │               │   ├── ErrorResponse.java
    │   │               │   ├── GlobalExceptionHandler.java
    │   │               │   └── ResourceNotFoundException.java
    │   │               ├── repository/
    │   │               │   ├── AppUserRepository.java
    │   │               │   ├── BorrowRecordRepository.java
    │   │               │   └── LibraryBookRepository.java
    │   │               └── service/
    │   │                   ├── DbUserDetailsService.java
    │   │                   └── LibraryService.java
    │   └── resources/
    │       ├── application.properties
    │       ├── static/
    │       │   ├── images/
    │       │   ├── BookWebCATC.html
    │       │   ├── BookWebCATC_Librariandashboard.html
    │       │   ├── BookWebCATC_LoginView.html
    │       │   └── BookWebCATC_Studentdashboard.html
    │       └── templates/
    └── test/
        └── java/
            └── com/
                └── example/
                    └── finalproj_sd1/
                        └── FinalProjSd1ApplicationTests.java
