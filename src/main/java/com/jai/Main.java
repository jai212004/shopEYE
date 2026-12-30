package com.jai;

import nu.pattern.OpenCV;
import org.opencv.videoio.VideoCapture;
import org.opencv.core.Core;

public class Main {
    public static void main(String[] args) {
        OpenCV.loadLocally();
        System.out.println("OpenCV " + Core.VERSION);
        VideoCapture camera = new VideoCapture(0);
        if(camera.isOpened()){
            System.out.println("camera opened");
        }else{
            System.out.println("camera closed");
        }
    }
}