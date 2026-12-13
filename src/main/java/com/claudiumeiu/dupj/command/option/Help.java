package com.claudiumeiu.dupj.command.option;

import com.claudiumeiu.dupj.command.Command;

public class Help extends Command {

    @Override
    public void execute() {
        System.out.println("\nUsage: dupj [COMMAND]... [DIRECTORY]...\n");
        System.out.println("\n[COMMANDS]");
        System.out.println("(h, help): Prints this help message");
        System.out.println("(s, scan): Scan for duplicate files in the specified directory");
        System.out.println("(r, remove): Removes duplicate files from the specified directory\n");
    }

}
