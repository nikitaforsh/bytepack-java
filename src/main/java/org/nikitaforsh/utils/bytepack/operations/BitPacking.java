package org.nikitaforsh.utils.bytepack.operations;

import java.util.List;

public class BitPacking {
    private long pack = 0;
    private int nBit = 8;
    private int size = 0;
    public BitPacking(int nBit){
        this.nBit = nBit;
    }
    public BitPacking fromList(List<Double> data){
        this.size = data.size();

        for (int i = 0; i < size; i++){
            long value = (long) data.get(i).doubleValue();
            set(i, value);
        }
        return this;
    }
    public BitPacking fromPrimArray(double[] data){
        this.size = data.length;

        for (int i = 0; i < size; i++){
            long value = (long) data[i];
            set(i, value);
        }
        return this;
    }
    public void append(long value){
        this.size += 1;
        this.pack = this.pack << this.nBit | value;
    }
    public double get(int index){
        return (this.pack >> (this.nBit* (this.size - index - 1)) & ((long) Math.pow(2, this.nBit) - 1));
    }
    public void set(int index, long value){
        long mask = (long) (Math.pow(2, (this.nBit * index)) - 1) <<
                            ((long) this.nBit * (this.size - index)) |
                            ((long) Math.pow(2, (this.size - index - 1) * this.nBit) - 1);
        this.pack = this.pack & mask | (value << (this.nBit * (this.size - index - 1)));
    }
    public int getSize(){return size;}
    public int getnBit(){return  nBit;}
    public long getPack(){return  pack;}
}
