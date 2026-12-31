package com.jai;

import org.opencv.videoio.VideoCapture;

public class FrameGrabber {
    private VideoCapture videoCapture;

    public FrameGrabber(int i) {
        this.videoCapture = new VideoCapture(i);
    }
}
