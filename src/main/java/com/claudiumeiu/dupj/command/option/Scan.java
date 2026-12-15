package com.claudiumeiu.dupj.command.option;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import com.claudiumeiu.dupj.command.Command;

public class Scan extends Command {

    private Path directoryPath;

    public Scan(Path directoryPath) {
        this.directoryPath = directoryPath;
    }

    @Override
    public void execute() {
        Map<String, List<Path>> filesByChecksumHash = new HashMap<>();

        try (Stream<Path> entries = Files.list(directoryPath)) {
            // TODO: Handle symbolic links and hard links separately

            for (Path filePath : entries.toList()) {
                if (Files.isRegularFile(filePath)) {
                    try {
                        String fileChecksumHash = generateFileChecksumHash(filePath);

                        filesByChecksumHash
                                .computeIfAbsent(fileChecksumHash, key -> new ArrayList<>())
                                .add(filePath);

                    } catch (IOException | NoSuchAlgorithmException e) {
                        System.err.println(
                                "Error processing " + filePath + ": " + e.getMessage());
                    }
                }
            }

            int duplicateCount = filesByChecksumHash.values()
                    .stream()
                    .mapToInt(files -> files.size() - 1)
                    .sum();

            System.out.println("\nTARGET PATH : " + directoryPath);
            System.out.println("DUPLICATE COUNT (total) : " + duplicateCount + "\n");

            filesByChecksumHash.forEach((checksumHash, files) -> {
                if (files.size() > 1) {
                    System.out.println("\nCHECKSUM HASH (shared by all files) : " + checksumHash);
                    System.out.println("DUPLICATE COUNT : " + (files.size() - 1));
                    System.out.println("FILES:");
                    files.forEach(file -> System.out.println(" " + file));
                    System.out.println();
                }
            });

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String generateFileChecksumHash(Path filePath)
            throws NoSuchAlgorithmException, IOException {

        MessageDigest mesageDigest = MessageDigest.getInstance("MD5");

        try (InputStream inputStream = Files.newInputStream(filePath);
                DigestInputStream digestInputStream = new DigestInputStream(inputStream, mesageDigest)) {

            byte[] buffer = new byte[8192];

            while (digestInputStream.read(buffer) != -1) {
                // Reading updates the digest automatically.
            }
        }

        byte[] checksum = mesageDigest.digest();

        return HexFormat.of().formatHex(checksum);
    }

}
