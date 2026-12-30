package org.nikitaforsh.utils.bytepack;

import org.nikitaforsh.utils.bytepack.core.BytePack;

import java.util.ArrayList;

public class TestGetSet {
    public static void main(String[] args){
        double[] data = new double[]{0, 1, 2, 3};
        BytePack bytePack = new BytePack(data, 8);
        System.out.println(bytePack.get(1));
        System.out.println(bytePack.size());
        bytePack.append(4.0);
        System.out.println(bytePack.get(4));
        System.out.println(bytePack.size());
    }
}
