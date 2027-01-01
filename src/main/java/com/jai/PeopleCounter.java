package com.jai;

import org.opencv.core.Mat;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.dnn.Dnn;
import org.opencv.dnn.Net;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public class PeopleCounter {
    private Net net;

    public PeopleCounter(String modelPth) {
        this.net = Dnn.readNetFromONNX(modelPth);
    }

    public int count(Mat frame){
        int count = 0;
        Mat blob = Dnn.blobFromImage(frame , 1.0/255 , new Size(640 , 640), new Scalar(0 , 0 , 0) , true , false);
        net.setInput(blob);
        Mat output = net.forward();
        Mat table = output.reshape(1 , 84);
        double max = -1.0;
        for(int i = 0 ; i < 8400 ; i++){
            double prob = table.get(4 , i)[0];
            if(prob>max){
                max = prob;
            }
            if(prob>0.5){
                count++;
                double cx = table.get(0, i)[0];
                double cy = table.get(1, i)[0];
                double w = table.get(2, i)[0];
                double h = table.get(3, i)[0];
            }
        }
        System.out.println(max);
        return count;
    }
}
