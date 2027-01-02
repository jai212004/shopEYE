package com.jai;

import nu.pattern.OpenCV;
import org.opencv.core.Mat;
import org.opencv.core.Core;
import org.opencv.imgcodecs.Imgcodecs;



public class Main {
    public static void main(String[] args) throws InterruptedException {
        OpenCV.loadLocally();
        System.out.println("OpenCV " + Core.VERSION);
        ChangeDetector changeDetector = new ChangeDetector();
        PeopleCounter peopleCounter = new PeopleCounter("/Users/jaianmol/Movies/shopEYE/yolov8s.onnx");
        FrameGrabber frameGrabber = new FrameGrabber(0);
        Mat mat1 = Imgcodecs.imread("/Users/jaianmol/Movies/WhatsApp Unknown 2026-12-31 at 16.21.53/WhatsApp Image 2027-01-01 at 16.46.45.jpeg");
        Mat camFrame = new Mat();
        for (int i = 0; i < 5; i++) {
            frameGrabber.grab(camFrame);
        }
        int usualPeople = 2;
        System.out.println(peopleCounter.count(camFrame));
        if(frameGrabber.isOpened()){
            Mat mat = new Mat();
            int streak = 0;
            long lastChange = 0;
           while (true){
               if(!frameGrabber.grab(mat)){
                   break;
               }
               if(peopleCounter.count(mat)>usualPeople){
                   streak++;
                   if (streak==2) {
                       if (System.currentTimeMillis() - lastChange >= 10_000) {
                           System.out.println("change");
                           lastChange=System.currentTimeMillis();
                       }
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
        System.out.println(peopleCounter.count(mat1));
    }
}