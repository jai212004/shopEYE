package com.jai;

import nu.pattern.OpenCV;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.videoio.VideoCapture;
import org.opencv.core.Core;

import java.io.OutputStream;

public class Main {
    public static void main(String[] args) {
        OpenCV.loadLocally();
        System.out.println("OpenCV " + Core.VERSION);
        VideoCapture camera = new VideoCapture(0);
        if(camera.isOpened()){
            Mat frame = new Mat();
            camera.read(frame);
            Imgcodecs.imwrite("jai.jpg" , frame);
            System.out.println("camera opened");
            camera.release();
        }else{
            System.out.println("camera failed");
        }
    }
}