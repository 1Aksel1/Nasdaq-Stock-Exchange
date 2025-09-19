package raf.entities;

import java.util.Arrays;

public class PriceByHourBuffer {

    private double[] buffer;
    private int nextElementIndex;

    public PriceByHourBuffer() {
        this.buffer = new double[168];
        this.nextElementIndex = 0;
    }

    public synchronized void add(double value){

        buffer[nextElementIndex] = value;
        nextElementIndex = (nextElementIndex + 1) % buffer.length;

    }

    public synchronized double getPriceAnHourAgo(){
        int index = nextElementIndex-1;

        if(index < 0)
            index += buffer.length;

        return buffer[index];

    }

    public synchronized double getPrice24HoursAgo(){

        int index = nextElementIndex-24;

        if(index < 0)
            index += buffer.length;

        return buffer[index];

    }

    public synchronized double getPrice7DaysAgo(){
        int index = nextElementIndex - 168;

        if(index < 0)
            index += buffer.length;

        return buffer[index];

    }

    public synchronized double getPriceSpecifiedHoursDaysAgo(int hoursAgo){
        int index = nextElementIndex - hoursAgo;

        if(index < 0)
            index += buffer.length;

        return buffer[index];

    }

    @Override
    public String toString() {
        return "PriceByHourBuffer{" +
                "buffer=" + Arrays.toString(buffer) +
                '}';
    }
}
