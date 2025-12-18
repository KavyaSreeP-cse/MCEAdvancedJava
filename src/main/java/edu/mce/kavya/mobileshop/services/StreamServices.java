package edu.mce.kavya.mobileshop.services;

import edu.mce.kavya.mobileshop.models.Mobile;
import edu.mce.kavya.mobileshop.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;



public class StreamServices {
    private MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices(){
        repo = new MobileRepository();
        scan = new Scanner (System.in);
        mobiles = repo.readMobiles();
    }
    public void showAllmobiles(){
        for (int index =0; index < mobiles.size();index++)
             System.out.println(mobiles.get(index));
    }
    }


