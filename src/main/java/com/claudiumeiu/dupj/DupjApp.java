package com.claudiumeiu.dupj;

import com.claudiumeiu.dupj.command.option.Help;

public class DupjApp {
    public static void main(String[] args) {

        Help help = new Help();

        if (args.length == 0) {
            System.out.println("\nMissing command!");
            help.execute();
            return;
        }

        switch (args[0]) {
            case "h", "help":
                help.execute();
                break;

            default:
                System.out.println("\nUnknown command: " + args[0]);
                help.execute();
                break;
        }
    }
}
