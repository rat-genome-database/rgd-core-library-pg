package edu.mcw.rgd.stats;

import java.io.*;
import java.text.DecimalFormat;
import java.util.HashMap;

public class BBall {

    public static void main(String[] args) throws Exception {


        BBall bball = new BBall();
        //bball.generateBCStats();
       // bball.generateGCStats("heat12U2.csv");
       // bball.generateGCStats("heat12U.csv");
       // bball.generateGCStats("spartans14u.csv");
       // bball.generateBCStatsDrive("Lancers14URoyal.csv");

        System.out.println("All Games including Scrimage");
        bball.generateGCStats("angels2023.csv");
        System.out.println("Just games that count");
        bball.generateGCStats("angels2023LastMonth.csv");

    }

    public void generateGCStats(String fileName) throws Exception {


        HashMap<String, Integer> pa = new HashMap<String, Integer>();
        HashMap<String, Integer> ab = new HashMap<String, Integer>();
        HashMap<String, Integer> r = new HashMap<String, Integer>();
        HashMap<String, Integer> h = new HashMap<String, Integer>();
        HashMap<String, Integer> bb = new HashMap<String, Integer>();
        HashMap<String, Integer> k = new HashMap<String, Integer>();
        HashMap<String, Integer> rbi = new HashMap<String, Integer>();

        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("/Users/jdepons/baseballStatsGC/" + fileName)));
        String line = "";
        while ((line = br.readLine()) != null) {
            if (line.startsWith("!")) {
                continue;
            }
            String[] str = line.split(",");

            if (str.length < 2 ) continue;

            if (pa.get(str[0]) == null) {
                pa.put(str[0], Integer.parseInt(str[1]) + Integer.parseInt(str[5]));
                ab.put(str[0], Integer.parseInt(str[1]));
                r.put(str[0], Integer.parseInt(str[2]));
                h.put(str[0], Integer.parseInt(str[3]));
                bb.put(str[0], Integer.parseInt(str[5]));
                k.put(str[0], Integer.parseInt(str[6]));
                rbi.put(str[0], Integer.parseInt(str[4]));
            } else {
                pa.put(str[0], pa.get(str[0]) + Integer.parseInt(str[1]) + Integer.parseInt(str[5]));
                ab.put(str[0], ab.get(str[0]) + Integer.parseInt(str[1]));
                r.put(str[0], r.get(str[0]) + Integer.parseInt(str[2]));
                h.put(str[0], h.get(str[0]) + Integer.parseInt(str[3]));
                bb.put(str[0], bb.get(str[0]) + Integer.parseInt(str[5]));
                k.put(str[0], k.get(str[0]) + Integer.parseInt(str[6]));
                rbi.put(str[0], rbi.get(str[0]) + Integer.parseInt(str[4]));
            }

        }

        System.out.println("kiddo-----\t\t\tPA\tAB\tR\tH\tBB\tK\tRBI\tAVE\t\tOBP\n");

        for (String kid: pa.keySet()) {

            System.out.print((kid + "              ").substring(0,15) + "\t\t");
            System.out.print(pa.get(kid) + "\t");
            System.out.print(ab.get(kid) + "\t");
            System.out.print(r.get(kid) + "\t");
            System.out.print(h.get(kid) + "\t");
            System.out.print(bb.get(kid) + "\t");
            System.out.print(k.get(kid) + "\t");
            System.out.print(rbi.get(kid) + "\t");

            if (ab.get(kid) > 0) {
                double ave = (double) h.get(kid) / (double) ab.get(kid);
                DecimalFormat df = new DecimalFormat(".000");
                System.out.print(df.format(ave));
                System.out.print("\t");

                double obp = ((double) h.get(kid) + (double) bb.get(kid)) / (double) pa.get(kid);

                System.out.print(df.format(obp));
            }
            System.out.print("\n");
        }
        System.out.print("\n\n");
    }

    public int findKid (String line) {

        int index = line.indexOf("Bobby King");
        if (index > -1) return index;
         index = line.indexOf("Brendan Lange");
        if (index > -1) return index;
         index = line.indexOf("Braylan Bigler");
        if (index > -1) return index;
         index = line.indexOf("Vance Holtz");
        if (index > -1) return index;
         index = line.indexOf("Jordan Haise");
        if (index > -1) return index;
         index = line.indexOf("Luke Daline");
        if (index > -1) return index;
         index = line.indexOf("Nate Huntley");
        if (index > -1) return index;
         index = line.indexOf("Sean Needham");
        if (index > -1) return index;
         index = line.indexOf("Vinnie Curasi");
        if (index > -1) return index;
         index = line.indexOf("Leo Kroncich");
        if (index > -1) return index;
         index = line.indexOf("Scotty Deskins");
        if (index > -1) return index;
         index = line.indexOf("Connor McGowan");
        if (index > -1) return index;
        index = line.indexOf("Brady Mohns");
        if (index > -1) return index;



        return -1;

    }


    public void generateBCStatsDrive(String fileName) throws Exception {

        HashMap<String, Integer> pa = new HashMap<String, Integer>();
        HashMap<String, Integer> ab = new HashMap<String, Integer>();
        HashMap<String, Integer> r = new HashMap<String, Integer>();
        HashMap<String, Integer> h = new HashMap<String, Integer>();
        HashMap<String, Integer> bb = new HashMap<String, Integer>();
        HashMap<String, Integer> k = new HashMap<String, Integer>();
        HashMap<String, Integer> rbi = new HashMap<String, Integer>();

        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("/Users/jdepons/baseballStatsGC/" + fileName)));
        String line = "";
        while ((line = br.readLine()) != null) {
            if (line.startsWith("!")) {
                continue;
            }

            line = line.replaceAll(",","");

            line = line.replaceAll("Van ","");


            int kidIndex = findKid(line);


            if (kidIndex!=0) {
                line = line.substring(kidIndex);
            }


            String[] str = line.split("\\s");


            String kid = str[0] + "-" + str[1];

            /*
            int abT = Integer.parseInt(str[3]);
            int runsT= Integer.parseInt(str[4]);
            int hT= Integer.parseInt(str[5]);
            int rbiT = Integer.parseInt(str[6]);
            */
            if (ab.get(kid) == null) {
                //pa.put(kid, Integer.parseInt(str[1]) + Integer.parseInt(str[5]));
                ab.put(kid, Integer.parseInt(str[2]));
                r.put(kid, Integer.parseInt(str[3]));
                h.put(kid, Integer.parseInt(str[4]));
                //bb.put(kid, Integer.parseInt(str[5]));
                //k.put(kid, Integer.parseInt(str[6]));
                rbi.put(kid, Integer.parseInt(str[5]));
            } else {
                //pa.put(str[0], pa.get(str[0]) + Integer.parseInt(str[1]) + Integer.parseInt(str[5]));
                ab.put(kid, ab.get(kid) + Integer.parseInt(str[2]));
                r.put(kid, r.get(kid) + Integer.parseInt(str[3]));
                h.put(kid, h.get(kid) + Integer.parseInt(str[4]));
                //bb.put(str[0], bb.get(kid) + Integer.parseInt(str[5]));
                //k.put(str[0], k.get(kid) + Integer.parseInt(str[6]));
                rbi.put(kid, rbi.get(kid) + Integer.parseInt(str[5]));
            }

        }

        System.out.println("kiddo-----\t\t\tAB\tR\tH\tRBI\tAVE");

        for (String kid: ab.keySet()) {

            System.out.print((kid + "              ").substring(0,15) + "\t\t");
            //System.out.print(pa.get(kid) + "\t");
            System.out.print(ab.get(kid) + "\t");
            System.out.print(r.get(kid) + "\t");
            System.out.print(h.get(kid) + "\t");
            //System.out.print(bb.get(kid) + "\t");
            //System.out.print(k.get(kid) + "\t");
            System.out.print(rbi.get(kid) + "\t");

            if (ab.get(kid) > 0) {
                double ave = (double) h.get(kid) / (double) ab.get(kid);
                DecimalFormat df = new DecimalFormat(".###");
                System.out.print(df.format(ave));
                System.out.print("\t");

                //double obp = ((double) h.get(kid) + (double) bb.get(kid)) / (double) pa.get(kid);

               // System.out.print(df.format(obp));
            }
            System.out.print("\n");
        }
        System.out.print("\n\n");
    }



    public void generateBCStats() throws Exception{
        HashMap<String, Integer> pa = new HashMap<String, Integer>();
        HashMap<String, Integer> ab = new HashMap<String, Integer>();
        HashMap<String, Integer> r = new HashMap<String, Integer>();
        HashMap<String, Integer> h = new HashMap<String, Integer>();
        HashMap<String, Integer> bb = new HashMap<String, Integer>();
        HashMap<String, Integer> k = new HashMap<String, Integer>();
        HashMap<String, Integer> hr = new HashMap<String, Integer>();
        HashMap<String, Integer> rbi = new HashMap<String, Integer>();
        HashMap<String, Integer> sac = new HashMap<String, Integer>();

        File dir = new File("/Users/jdepons/baseballStats");
        File[] directoryListing = dir.listFiles();
        if (directoryListing != null) {
            for (File child : directoryListing) {

                System.out.println(child.getName());
                BufferedReader br = new BufferedReader(new FileReader(child));
                String line = br.readLine();
                while ((line=br.readLine()) != null) {
                    String[] str = line.split(",");

                    if (pa.get(str[0]) == null) {
                        pa.put(str[0],Integer.parseInt(str[1]));
                        ab.put(str[0],Integer.parseInt(str[2]));
                        r.put(str[0],Integer.parseInt(str[3]));
                        h.put(str[0],Integer.parseInt(str[4]));
                        bb.put(str[0],Integer.parseInt(str[5]));
                        k.put(str[0],Integer.parseInt(str[6]));
                        hr.put(str[0],Integer.parseInt(str[7]));
                        rbi.put(str[0],Integer.parseInt(str[8]));
                        sac.put(str[0],Integer.parseInt(str[9]));
                    }else {
                        pa.put(str[0],pa.get(str[0]) + Integer.parseInt(str[1]));
                        ab.put(str[0],ab.get(str[0]) + Integer.parseInt(str[2]));
                        r.put(str[0],r.get(str[0]) + Integer.parseInt(str[3]));
                        h.put(str[0],h.get(str[0]) + Integer.parseInt(str[4]));
                        bb.put(str[0],bb.get(str[0]) + Integer.parseInt(str[5]));
                        k.put(str[0],k.get(str[0]) + Integer.parseInt(str[6]));
                        hr.put(str[0],hr.get(str[0]) + Integer.parseInt(str[7]));
                        rbi.put(str[0],rbi.get(str[0]) + Integer.parseInt(str[8]));
                        sac.put(str[0],sac.get(str[0]) + Integer.parseInt(str[9]));
                    }
                }
            }
        }

        System.out.println("Kiddd0\tPA\tAB\tR\tH\tBB\tK\tHR\tRBI\tSAC\tAVE\tOBP\n");

        for (String kid: pa.keySet()) {
            System.out.print(kid + "\t");
            System.out.print(pa.get(kid) + "\t");
            System.out.print(ab.get(kid) + "\t");
            System.out.print(r.get(kid) + "\t");
            System.out.print(h.get(kid) + "\t");
            System.out.print(bb.get(kid) + "\t");
            System.out.print(k.get(kid) + "\t");
            System.out.print(hr.get(kid) + "\t");
            System.out.print(rbi.get(kid) + "\t");
            System.out.print(sac.get(kid) + "\t");

            if (ab.get(kid) > 0) {
                double ave = (double) h.get(kid) / (double) ab.get(kid);
                DecimalFormat df = new DecimalFormat(".###");
                System.out.print(df.format(ave));
                System.out.print("\t");

                double obp = ((double)h.get(kid) + (double)bb.get(kid)) / (double) pa.get(kid);

                System.out.print(df.format(obp));
            }
            System.out.print("\n");
        }
        System.out.println("\n\n");
    }


}
