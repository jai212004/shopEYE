package com.jai;

import org.opencv.videoio.VideoCapture;

public class FrameGrabber {
    private VideoCapture videoCapture;

    public FrameGrabber(VideoCapture videoCapture) {
        this.videoCapture = videoCapture;
    }
}
