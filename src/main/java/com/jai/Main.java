package com.jai;

import nu.pattern.OpenCV;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.videoio.VideoCapture;
import org.opencv.core.Core;

import java.awt.*;


public class Main {
    public static void main(String[] args) throws InterruptedException {
        OpenCV.loadLocally();
        System.out.println("OpenCV " + Core.VERSION);
        VideoCapture camera = new VideoCapture(0);
        if(camera.isOpened()){
            Mat mat = new Mat();
           while (true){
               if(!camera.read(mat)){
                   break;
               }
               Imgcodecs.imwrite("jai.jpg" , mat);
               System.out.println("img saved");
               Thread.sleep(10_000);
           }
           camera.release();
        }else{
            System.out.println("camera failed");
        }
    }
}