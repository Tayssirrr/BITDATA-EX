package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class WriteHDFS {
    public static void main(String[] args) throws IOException {

        if (args.length < 2) {
            System.out.println("Usage: WriteHDFS <chemin_hdfs> <texte>");
            System.exit(1);
        }

        Configuration conf = new Configuration();
        conf.addResource(new Path("/usr/local/hadoop/etc/hadoop/core-site.xml"));
        conf.addResource(new Path("/usr/local/hadoop/etc/hadoop/hdfs-site.xml"));
        conf.set("fs.defaultFS", "hdfs://hadoop-master:9000");

        FileSystem fs = FileSystem.get(conf);

        Path filePath = new Path(args[0]);

        if (!fs.exists(filePath)) {
            FSDataOutputStream out = fs.create(filePath);
            out.writeUTF(args[1]);
            out.close();
            System.out.println("Fichier créé : " + filePath.toString());
        } else {
            System.out.println("Le fichier existe déjà !");
        }

        fs.close();
    }
}
