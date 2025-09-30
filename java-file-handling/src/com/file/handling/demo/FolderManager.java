package com.file.handling.demo;

import java.io.File;

public class FolderManager {
	
	public static void createFolder(String path) {
		File folder = new File(path);
		if(!folder.exists()) {
			 try {
	                // Attempt to create the directory
	                boolean created = folder.mkdir();
	                if (created) {
	                    System.out.println("Folder created successfully at: " + path);
	                } else {
	                    System.out.println("Failed to create the folder at: " + path);
	                }
	            } catch (SecurityException e) {
	                // Handle a security exception if the program doesn't have permission
	                System.out.println("Permission denied: Could not create folder at " + path);
	                e.printStackTrace();
	            }
	        } else {
	            System.out.println("Folder already exists at: " + path);
	        }
	}
	
	  public static void renameFolder(String oldPath, String newPath) {
	        File oldFolder = new File(oldPath);
	        File newFolder = new File(newPath);

	        if (oldFolder.exists()) {
	            boolean renamed = oldFolder.renameTo(newFolder);
	            if (renamed) {
	                System.out.println("Folder successfully renamed from " + oldPath + " to " + newPath);
	            } else {
	                System.out.println("Failed to rename the folder.");
	            }
	        } else {
	            System.out.println("Folder to be renamed does not exist at: " + oldPath);
	        }
	    }
	  
	  public static void deleteFolder(String path) {
	        File folder = new File(path);

	        if (folder.exists()) {
	            // If it's a directory, list its contents and delete them first
	            if (folder.isDirectory()) {
	                File[] contents = folder.listFiles();
	                if (contents != null) {
	                    for (File file : contents) {
	                        deleteFolder(file.getPath()); // Recursive call
	                    }
	                }
	            }

	            // Now that the folder is empty (or it was a file), delete it
	            boolean deleted = folder.delete();
	            if (deleted) {
	                System.out.println("Successfully deleted: " + folder.getPath());
	            } else {
	                System.out.println("Failed to delete: " + folder.getPath());
	            }
	        } else {
	            System.out.println("File or folder does not exist at: " + path);
	        }
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String folderPath = "D:\\TestFolder";
        String newFolderPath = "D:\\RenamedFolder";

        // Step 1: Create the folder
        createFolder(folderPath);

        // Step 2: Rename the folder
        renameFolder(folderPath, newFolderPath);

        // Step 3: Delete the folder and its contents recursively
        deleteFolder(newFolderPath);

	}

}
