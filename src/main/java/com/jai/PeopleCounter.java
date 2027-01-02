package com.jai;

import org.opencv.core.*;
import org.opencv.dnn.Dnn;
import org.opencv.dnn.Net;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import java.util.ArrayList;
import java.util.List;

public class PeopleCounter {
    private Net net;

    public PeopleCounter(String modelPth) {
        this.net = Dnn.readNetFromONNX(modelPth);
    }

    public int count(Mat frame){
        int longer = Math.max(frame.cols() , frame.rows());
        double scale = 640.0/longer;
        int newWidth = (int) Math.round(frame.cols()*scale);
        int newHeight = (int) Math.round(frame.rows()*scale);
        Mat resized = new Mat();
        Imgproc.resize(frame , resized , new Size(newWidth , newHeight));
        Mat padded = new Mat();
        int padtop = 640-newHeight;
        int padleft = 640-newWidth;
        Core.copyMakeBorder(resized , padded , padtop , 0 , padleft, 0 , Core.BORDER_CONSTANT, new Scalar(114 , 114 , 114));
        int count = 0;
        Mat blob = Dnn.blobFromImage(padded , 1.0/255 , new Size(640 , 640), new Scalar(0 , 0 , 0) , true , false);
        Imgcodecs.imwrite("padded.jpg", padded);
        net.setInput(blob);
        Mat output = net.forward();
        Mat table = output.reshape(1 , 84);
        double max = -1.0;
        List<Rect2d> boxes = new ArrayList<>();
        List<Float> scores = new ArrayList<>();
        for(int i = 0 ; i < 8400 ; i++){
            double prob = table.get(4 , i)[0];
            if(prob>max){
                max = prob;
            }
            if(prob>0.2){
                count++;
                double cx = table.get(0, i)[0];
                double cy = table.get(1, i)[0];
                double w = table.get(2, i)[0];
                double h = table.get(3, i)[0];
                double x = cx-w/2;
                double y = cy-h/2;
                boxes.add(new Rect2d(x , y , w , h));
                scores.add((float)prob);
            }
        }
        if (boxes.isEmpty()) {
            System.out.println(max);
            return 0;
        }
        MatOfRect2d boxesMat = new MatOfRect2d();
        boxesMat.fromList(boxes);
        MatOfFloat matOfFloat = new MatOfFloat();
        matOfFloat.fromList(scores);
        MatOfInt indices = new MatOfInt();
        Dnn.NMSBoxes(boxesMat , matOfFloat , 0.2f , 0.45f , indices);
        int[] kept = indices.toArray();
        for (int k : kept) {
            Rect2d b = boxes.get(k);
            double realX = (b.x - padleft) / scale;
            double realY = (b.y - padtop) / scale;
            double realW = b.width / scale;
            double realH = b.height / scale;
            Imgproc.rectangle(frame, new Point(realX, realY), new Point(realX + realW, realY + realH), new Scalar(0, 255, 0), 2);
            Imgproc.putText(frame, String.format("%.2f", scores.get(k)), new Point(realX, realY + 20), Imgproc.FONT_HERSHEY_SIMPLEX, 0.7, new Scalar(0, 255, 0), 2);
        }
        Imgcodecs.imwrite("boxes.jpg", frame);
        return (int)indices.total();
    }
}
