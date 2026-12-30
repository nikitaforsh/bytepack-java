package org.nikitaforsh.utils.bytepack.core;

import org.nikitaforsh.utils.bytepack.operations.BitPacking;

import java.util.List;

public class BytePack {
    private final BitPacking bitPacking;
    public BytePack(List<Double> data, int nBit){
        this.bitPacking = new BitPacking(nBit).fromList(data);
    }
    public BytePack(double[] data, int nBit){
        this.bitPacking = new BitPacking(nBit).fromPrimArray(data);
    }
    public double get(int index){
        if (index >= this.bitPacking.getSize()){
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.bitPacking.get(index);
    }
    public void set(int index, double value){
        this.bitPacking.set(index, (long) value);
    }
    public void append(double value){
        this.bitPacking.append((long) value);
    }
    public int size(){
        return this.bitPacking.getSize();
    }
}
