package com.jai;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public class ChangeDetector {
    private Mat previous;
    public boolean hasChanged(Mat current){
        Mat gray = new Mat();
        if(previous==null){
            previous = current.clone();
            Imgproc.cvtColor(previous , previous , Imgproc.COLOR_BGR2GRAY);
            return false;
        }else{
            Imgproc.cvtColor(current , gray , Imgproc.COLOR_BGR2GRAY);
            Mat diff = new Mat();
            Core.absdiff(previous , gray , diff);
            Imgproc.threshold(diff , diff , 25 , 255 , Imgproc.THRESH_BINARY);
            int changed = Core.countNonZero(diff);
            long total = diff.total();
            double percent = ((double) changed /total)*100.0;
            System.out.println(percent);
//            Imgcodecs.imwrite("diff.jpg" , diff);
            previous = gray;
            return percent>2.0;
        }
    }
}
