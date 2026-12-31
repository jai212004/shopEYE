package com.jai;

import org.opencv.videoio.VideoCapture;

public class FrameGrabber {
    private VideoCapture videoCapture;

    public FrameGrabber(int cameraIndex) {
        this.videoCapture = new VideoCapture(cameraIndex);
    }
}
