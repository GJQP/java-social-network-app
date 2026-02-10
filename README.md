# Social Network App

The goal is to code a social networking application on a console based application. To start it has 4 main use cases:

- Posting: Write any message on their timeline.
- Reading: Retrieve anyone's timeline with the message and how old the message was written.
- Following: Subscribe to someone's timeline
- Wall: Retrieve the list of its timeline and who the account follows.

## Goals

- Focus on core logic: Best way to start a hexagonal architecture application. 
    - The domain part will be agnostic to frameworks or libraries, and the console is just part of many possible architectures that the app can run.
    - Persistance or event publishers are as well part of the architecture not the domain part.
- The app in any moment can add or remove new features.
- Testing: *JUnit* and *AssertJ* libraries will be used and managed using *Gradle*. 
- TDD: Test will be written first following a red, green, refactor approach.
    - Each iteration will be committed on git to have granular changes.

## Approach

The directory structure will have a screaming architecture pattern, this means the directory structure itself will tell what the software is about. But also, mantaining an hexagonal architecture centered on dependency.

## Trade-offs
