package com.jai;

import org.opencv.core.Mat;
import org.opencv.imgproc.Imgproc;

public class ChangeDetector {
    private Mat previous;
    public boolean hasChanged(Mat current){
        Mat gray = new Mat();
        if(previous==null){
            previous = current.clone();
            return false;
        }else{
            Imgproc.cvtColor(current , gray , Imgproc.COLOR_BGR2GRAY);

        }
    }
}
