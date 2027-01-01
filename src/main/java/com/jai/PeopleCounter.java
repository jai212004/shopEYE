package com.jai;

import org.opencv.dnn.Dnn;
import org.opencv.dnn.Net;

public class PeopleCounter {
    private Net net;

    public PeopleCounter(String modelPth) {
        this.net = Dnn.readNetFromONNX(modelPth);
    }
}
