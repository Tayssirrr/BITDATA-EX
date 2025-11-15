package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {

    public static void main(String[] args) throws IOException {

        if (args.length < 3) {
            System.out.println("Usage: <chemin dossier HDFS> <nom_fichier> <nouveau_nom>");
            System.exit(1);
        }

        String path = args[0];        // ex: /user/root/input
        String nomFichier = args[1];  // ex: achats.txt
        String nouveauNom = args[2];  // ex: achats2.txt

        // CHARGEMENT CONFIG HADOOP
        Configuration conf = new Configuration();
        conf.addResource(new Path("/usr/local/hadoop/etc/hadoop/core-site.xml"));
        conf.addResource(new Path("/usr/local/hadoop/etc/hadoop/hdfs-site.xml"));

        // Force HDFS (important dans Docker)
        conf.set("fs.defaultFS", "hdfs://hadoop-master:9000");

        FileSystem fs = FileSystem.get(conf);

        Path filepath = new Path(path, nomFichier);

        if (!fs.exists(filepath)) {
            System.out.println("File does not exist: " + filepath.toString());
            System.exit(1);
        }

        FileStatus status = fs.getFileStatus(filepath);

        System.out.println("========== INFORMATIONS DU FICHIER ==========");
        System.out.println("File Name: " + filepath.getName());
        System.out.println("File Size: " + status.getLen() + " bytes");
        System.out.println("File Owner: " + status.getOwner());
        System.out.println("File Permission: " + status.getPermission());
        System.out.println("File Replication: " + status.getReplication());
        System.out.println("File Block Size: " + status.getBlockSize());

        BlockLocation[] blocks = fs.getFileBlockLocations(status, 0, status.getLen());

        System.out.println("\n========== INFORMATIONS SUR LES BLOCS ==========");
        for (BlockLocation block : blocks) {
            System.out.println("Block offset: " + block.getOffset());
            System.out.println("Block length: " + block.getLength());
            System.out.println("Block hosts: " + String.join(" ", block.getHosts()));
        }

        Path newFilepath = new Path(path, nouveauNom);
        boolean renamed = fs.rename(filepath, newFilepath);

        System.out.println("\n========== RENOMMAGE DU FICHIER ==========");
        if (renamed) {
            System.out.println("Fichier renommé avec succès : " + filepath.getName() + " -> " + nouveauNom);
        } else {
            System.out.println("Échec du renommage !");
        }

        fs.close();
    }
}
