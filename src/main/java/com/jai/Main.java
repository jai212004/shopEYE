package com.jai;

import nu.pattern.OpenCV;
import org.opencv.core.Mat;
import org.opencv.core.Core;



public class Main {
    public static void main(String[] args) throws InterruptedException {
        OpenCV.loadLocally();
        System.out.println("OpenCV " + Core.VERSION);
        ChangeDetector changeDetector = new ChangeDetector();
        FrameGrabber frameGrabber = new FrameGrabber(0);
        if(frameGrabber.isOpened()){
            Mat mat = new Mat();
           while (true){
               if(!frameGrabber.grab(mat)){
                   break;
               }
               System.out.println(changeDetector.hasChanged(mat));
               Thread.sleep(1_000);
           }
           frameGrabber.release();
        }else{
            System.out.println("camera failed");
        }
    }
}