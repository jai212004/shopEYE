package com.jai;

import nu.pattern.OpenCV;
import org.opencv.core.Mat;
import org.opencv.core.Core;



public class Main {
    public static void main(String[] args) throws InterruptedException {
        OpenCV.loadLocally();
        System.out.println("OpenCV " + Core.VERSION);
        ChangeDetector changeDetector = new ChangeDetector();
        PeopleCounter peopleCounter = new PeopleCounter("/Users/jaianmol/Movies/shopEYE/yolov8n.onnx");
        FrameGrabber frameGrabber = new FrameGrabber(0);
        if(frameGrabber.isOpened()){
            Mat mat = new Mat();
            int streak = 0;
           while (true){
               if(!frameGrabber.grab(mat)){
                   break;
               }
               if(changeDetector.hasChanged(mat)){
                   streak++;
                   if (streak==2){
                       System.out.println("change");
                   }
               }else{
                   streak=0;
               }
               Thread.sleep(1_000);
           }
           frameGrabber.release();
        }else{
            System.out.println("camera failed");
        }
    }
}