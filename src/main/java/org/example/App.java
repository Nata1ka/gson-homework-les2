package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

class FileList {
    int count;
    FileInfo[] files;
}

class FileInfo {
    String name;
    int size;
    String type;

    @Override
    public String toString() {
        return "FileInfo{" +
                "name='" + name + '\'' +
                ", size=" + size +
                ", type='" + type + '\'' +
                '}';
    }


}

public class App {
    //language=JSON
    static final String JSON = """
            {
            "count": 2,
            "files":[{
             "name": "1.txt",
             "size": 1234,
             "type": "txt"
             },{
             "name": "2.png",
             "size": 456,
             "type": "png"
             }]
            }
            """;

    public static void main(String[] args) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        FileList bundle = gson.fromJson(JSON, FileList.class);
        System.out.println(gson.toJson(bundle));
        int actual;

        if (bundle.count < 0) {
            System.out.println("Invalid input: count cannot be negative");
            return;
        }

        if (bundle.files == null) {
            actual = 0;
        } else {
            actual = bundle.files.length;
        }

        if (actual == bundle.count) {
            System.out.println("Counts match: declared = " + bundle.count + " actual = " + actual);
        } else if (actual > bundle.count) {
            System.out.println("Too many files: declared = " + bundle.count + " actual = " + actual);
        } else {
            System.out.println("Too few files: declared = " + bundle.count + " actual = " + actual);
        }

    }
}