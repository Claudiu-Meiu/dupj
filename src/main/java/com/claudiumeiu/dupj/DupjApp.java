package com.claudiumeiu.dupj;

import java.nio.file.Path;

import com.claudiumeiu.dupj.command.option.Help;
import com.claudiumeiu.dupj.command.option.Scan;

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

            case "s", "scan":
                if (args.length < 2) {
                    System.out.println("\nMissing directory!");
                    help.execute();
                    return;
                }

                Path directoryPath = Path.of(args[1]);

                Scan scan = new Scan(directoryPath);
                scan.execute();
                break;

            default:
                System.out.println("\nUnknown command: " + args[0]);
                help.execute();
                break;
        }
    }
}
