package edu.mcw.rgd;

import edu.mcw.rgd.dao.impl.GeneDAO;
import edu.mcw.rgd.dao.impl.GenomeSignalDAO;
import edu.mcw.rgd.datamodel.Gene;
import edu.mcw.rgd.datamodel.GenomeSignal;

import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Scanner;

public class LoadSignalTable {

    public static void main (String[] args) throws Exception {

        System.setProperty("spring.config","/Users/jdepons/properties/default_db.xml");

        GenomeSignalDAO gsdao = new GenomeSignalDAO();

        int species =1;

        Scanner scanner = null;
        if (species == 1) {
            scanner = new Scanner(new File("/Users/jdepons/Merged_data_files/Human_ATACseq_Merged_Liver_chr12_6smp.out"));
        }else {
            scanner = new Scanner(new File("/Users/jdepons/Merged_data_files/Rat_ATACseq_Merged_Liver_chr12_4smp.out"));
        }

        scanner.nextLine();

        int count=0;

        while (scanner.hasNext()) {
            String line = scanner.nextLine();

            String[] cols = line.split("\t");
            String chr = cols[0];
            chr = chr.replace("chr","").trim();
            long position = Long.parseLong(cols[1].trim());

            int signal = 0;
            int setId=1;
            if (species==1) {
                signal = Integer.parseInt(cols[8].trim());
                setId=2;
            }else {
                signal = Integer.parseInt(cols[6].trim());
                setId=1;
            }



            if (signal > 0 ) {
                GenomeSignal gs = new GenomeSignal(chr, signal, position, setId);
                gsdao.insertSignal(gs);

                if ((count % 10000) == 0) {
                    System.out.println("record number: " + count + " inserting: " + position);
                }
                count++;
            }
        }
    }

}
