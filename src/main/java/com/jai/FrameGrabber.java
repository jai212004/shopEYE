package com.jai;

import org.opencv.core.Mat;
import org.opencv.videoio.VideoCapture;

public class FrameGrabber {
    private VideoCapture videoCapture;

    public FrameGrabber(int cameraIndex) {
        this.videoCapture = new VideoCapture(cameraIndex);
    }

    public boolean isOpened(){
        return videoCapture.isOpened();
    }

    public boolean grab(Mat mat){
        return videoCapture.read(mat);
    }

    public void release(){
        videoCapture.release();
    }
}
