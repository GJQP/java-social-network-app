package com.socialnetwork.infrastructure;

import java.util.Scanner;

import com.socialnetwork.account.AccountService;
import com.socialnetwork.application.adapter.ConsoleAdapter;
import com.socialnetwork.application.controller.FollowController;
import com.socialnetwork.application.controller.PostController;
import com.socialnetwork.application.controller.ReadController;
import com.socialnetwork.application.controller.WallController;
import com.socialnetwork.wall.WallService;

public class SocialNetworkConsoleApp {
    
    private static final Scanner scanner = new Scanner(System.in);
    //Infrastructure
    private static final ConsoleAdapter outPort = new ConsoleAdapter();
    private static final InMemoryNewFollowerPublisher newFollowerPublisher = new InMemoryNewFollowerPublisher();
    private static final InMemoryPostCreatedPublisher newPostCreatedPublisher = new InMemoryPostCreatedPublisher();
    private static final InMemoryAccountRepository accountRepository = new InMemoryAccountRepository();
    private static final InMemoryWallRepository wallRepository = new InMemoryWallRepository();

    //Domain Services
    private static final AccountService accountService = new AccountService(accountRepository);
    private static final WallService wallService = new WallService(wallRepository);

    //Controllers
    private static final PostController postController = new PostController(accountService, newPostCreatedPublisher);
    private static final ReadController readController = new ReadController(accountService, outPort);
    private static final FollowController followController = new FollowController(accountService, newFollowerPublisher);
    private static final WallController wallController = new WallController(wallService, accountService, outPort);

    public static void main(String[] args) {
        
        newFollowerPublisher.subscribe(wallService);
        newPostCreatedPublisher.subscribe(wallService);

        System.out.println("Social Network Console App: ");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;
            if (input.equalsIgnoreCase("exit")) break;

            if (input.contains(" ->")) posting(input);
            else if (input.contains(" follows")) following(input);
            else if (input.endsWith(" wall")) wall(input);
            else reading(input);
        }

        scanner.close();

    }

    private static void posting(String input){
        String[] parts = input.split(" ->");
        String accountName = parts[0].trim();
        String message = parts.length > 1? parts[1].trim() : null;
        try{
            postController.postMessage(accountName, message);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void reading(String input){
        readController.getAccountTimeline(input);
    }

    private static void following(String input){
        String[] parts = input.split(" follows");
        String accountName = parts[0].trim();
        String followingName = parts.length > 1? parts[1].trim() : null;
        try {
            followController.followAccount(accountName, followingName);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void wall(String input){
        String accountName = input.replace(" wall", "").trim();
        try {
            wallController.getWall(accountName);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    
}
