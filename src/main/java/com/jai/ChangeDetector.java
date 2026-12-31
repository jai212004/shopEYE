package com.jai;

import org.opencv.core.Mat;

public class ChangeDetector {
    Mat previous;
    public boolean hasChanged(Mat current){
        if(previous.empty()){
            previous = current;
        }else{

        }
    }
}
