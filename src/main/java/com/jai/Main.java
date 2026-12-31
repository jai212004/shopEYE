package com.jai;

import nu.pattern.OpenCV;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.videoio.VideoCapture;
import org.opencv.core.Core;



public class Main {
    public static void main(String[] args) throws InterruptedException {
        OpenCV.loadLocally();
        System.out.println("OpenCV " + Core.VERSION);
        FrameGrabber frameGrabber = new FrameGrabber(0);

        if(frameGrabber.isOpened()){
            Mat mat = new Mat();
           while (true){
               if(!frameGrabber.grab(mat)){
                   break;
               }
               Imgcodecs.imwrite("jai.jpg" , mat);
               System.out.println("img saved");
               Thread.sleep(10_000);
           }
           frameGrabber.release();
        }else{
            System.out.println("camera failed");
        }
    }
}