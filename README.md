# Social Network App

The goal is to code a social networking application on a console-based application. To start it has 4 main use cases:

- Posting: Write any message on their timeline.
- Reading: Retrieve anyone's timeline with the message and how old the message was written.
- Following: Subscribe to someone's timeline
- Wall: Retrieve the list of its timeline and who the account follows.

## Running the Social Network App with Docker

Try the app using the docker image and run it inside the console.

```bash
docker build -t social-network-app .

docker run -it --rm social-network-app
```

## Goals

- Focus on core logic: Best way to start a hexagonal architecture application. 
    - The domain part will be agnostic to frameworks or libraries, and the console is just part of many possible architectures that the app can run.
    - Persistence or event publishers are as well part of the architecture not the domain part.
- The app in any moment can add or remove new features.
- Testing: *JUnit* and *AssertJ* libraries will be used and managed using *Gradle*. 
- TDD: Test will be written first following a red, green, refactor approach.
    - Each iteration will be committed on git to have granular changes.

## Approach / Evolution

The directory structure will have a screaming architecture pattern, this means the directory structure itself will tell what the software is about. But also, maintaining a hexagonal architecture centered on dependency inversion.

Now that Posting and Reading are ready, and each user can follow another account. Each time an account writes a message must be seen to every follower, which hints to a domain event. So every time a user writes each follower can read it on the wall. Currently the WallService will create the list iterating on each account which is not scalable, but introduced a common interface to go format how a timeline or wall can be printed.

The old WallPost class now turns into an Event, and events will be published as the accounts write messages. Also appears the scenario where the existing posts must be notified to the new follower's wall.

The WallPost reappears to handle the initial responsibility of formatting the Wall's output, but also maintaining the event.

The wall service required multiple events and were placed in the correct folder. Now any service can handle many events implementing the required interface that will be used by the publisher. The previous test was reused and handled both scenarios at the same time.

It is still needed to prevent an Account to follow itself to prevent a loop. Our core will be ready to be assembled to the infrastructure which in this case will be the console and the publisher. 

Now that domain services are ready, the controller needs to implement the full use case. It begins to appear the output port to call the method that will implement the printing in the console and the interfaces to call the publisher. 

Controllers now implement the interfaces to reproduce the use cases. New edge cases scenarios were added to prevent following an account that does not exist, or post empty messages. Domain class exceptions are omitted but can be introduced, and for the moment IllegalArgumentException is used.

Inside the infrastructure implementation will call the controllers using the publisher implementations, console's output and the app itself.

The application will evolve and abstract where the information is being stored and extract it from the initial domain services, and will bring new architectural elements that can be replaced.

In the last refactor, the dependency of the storage inside the domain services was inverted to the repository interfaces, which were migrated to the infrastructure and easily be replaced for another type of implementation like databases, java serialization or any other form of persistence. The behaviour of the tests remained unchanged, ensuring the refactor.

Finally, the application is a balanced approach of clean architecture and not a purist approach with all hexagonal architecture aspects and modular directories. The file structure details what the app does and when more functions appear the directories will not become a massive list of adapters, use cases, and ports.

## Trade-offs

While the WallService will have in memory all accounts wall. It will be faster to obtain the wall of the given account because it will already be ready to read, instead of computing the result.

Controllers are orchestrating the application services while maintaining the dependency to the domain classes. Instead of creating more adapters for the use cases required.