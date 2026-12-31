package com.jai;

import nu.pattern.OpenCV;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.core.Core;
import org.opencv.imgproc.Imgproc;


public class Main {
    public static void main(String[] args) throws InterruptedException {
        OpenCV.loadLocally();
        System.out.println("OpenCV " + Core.VERSION);
        Mat img2 = Imgcodecs.imread("/Users/jaianmol/Movies/WhatsApp Unknown 2026-12-31 at 16.21.53/shop2.jpeg");
        Mat img1 = Imgcodecs.imread("/Users/jaianmol/Movies/WhatsApp Unknown 2026-12-31 at 16.21.53/shop1.jpeg");
        ChangeDetector changeDetector = new ChangeDetector();
        System.out.println(changeDetector.hasChanged(img1));
        System.out.println(changeDetector.hasChanged(img2));
//        FrameGrabber frameGrabber = new FrameGrabber(0);
//        if(frameGrabber.isOpened()){
//            Mat mat = new Mat();
//           while (true){
//               if(!frameGrabber.grab(mat)){
//                   break;
//               }
//               Imgcodecs.imwrite("jai.jpg" , mat);
//               System.out.println("img saved");
//               Thread.sleep(10_000);
//           }
//           frameGrabber.release();
//        }else{
//            System.out.println("camera failed");
//        }
//    }
    }
}