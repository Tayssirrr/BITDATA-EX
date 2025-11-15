package edu.supmti.hadoop;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS {
    public static void main(String[] args) throws IOException {

        if (args.length < 1) {
            System.out.println("Usage: ReadHDFS <chemin_fichier_hdfs>");
            System.exit(1);
        }

        // Chargement config Hadoop (ajuster si nécessaire)
        Configuration conf = new Configuration();
        conf.addResource(new Path("/usr/local/hadoop/etc/hadoop/core-site.xml"));
        conf.addResource(new Path("/usr/local/hadoop/etc/hadoop/hdfs-site.xml"));
        conf.set("fs.defaultFS", "hdfs://hadoop-master:9000");

        FileSystem fs = FileSystem.get(conf);

        Path filePath = new Path(args[0]);

        if (!fs.exists(filePath)) {
            System.out.println("File does not exist: " + filePath.toString());
            System.exit(1);
        }

        FSDataInputStream inStream = fs.open(filePath);
        BufferedReader br = new BufferedReader(new InputStreamReader(inStream));

        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
        inStream.close();
        fs.close();
    }
}
