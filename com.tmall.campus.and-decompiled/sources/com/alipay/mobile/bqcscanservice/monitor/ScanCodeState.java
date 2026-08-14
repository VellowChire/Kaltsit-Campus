package com.alipay.mobile.bqcscanservice.monitor;

import com.alipay.mobile.bqcscanservice.MPaasLogger;

/* JADX INFO: loaded from: classes2.dex */
public class ScanCodeState {
    public static final String TAG = "ScanCodeState";
    private float codeSize;
    private int frameNumRound;
    private long recognizeSpent;
    private boolean torchState;
    private int errorCode = Error.f4835OK;
    private int subErrorCode = 0;

    public static class Error {
        public static int CameraHasNoFrames = 1002;
        public static int CameraOpenError = 1000;
        public static int CanNotOpenTorch = 1004;
        public static int CanNotRecognized = 1003;

        /* JADX INFO: renamed from: OK */
        public static int f4835OK = 0;
        public static int PreviewError = 1001;
    }

    public void reset() {
        int i = Error.f4835OK;
        this.errorCode = i;
        this.subErrorCode = i;
        this.frameNumRound = 0;
        this.recognizeSpent = 0L;
        this.codeSize = 0.0f;
        this.torchState = false;
    }

    public void setCameraErrorCode(int i) {
        this.errorCode = Error.CameraOpenError;
        this.subErrorCode = i;
    }

    public void setPreviewFailed(int i) {
        this.errorCode = Error.PreviewError;
        this.subErrorCode = i;
    }

    public void setTorchFailed(boolean z, int i) {
        this.errorCode = Error.CanNotOpenTorch;
        this.subErrorCode = i;
        this.torchState = z;
    }

    public void setRecognizeFailed(ScanResultMonitor scanResultMonitor) {
        if (scanResultMonitor == null || scanResultMonitor.succeed) {
            return;
        }
        if (scanResultMonitor.scanFrameNum == 0 && scanResultMonitor.scanDuration > 0) {
            this.errorCode = Error.CameraHasNoFrames;
            this.recognizeSpent = scanResultMonitor.scanDuration;
        } else {
            if (scanResultMonitor.size <= 0.0f || scanResultMonitor.scanFrameNum <= 0 || scanResultMonitor.scanDuration <= 0) {
                return;
            }
            this.errorCode = Error.CanNotRecognized;
            this.frameNumRound = scanResultMonitor.scanFrameNum;
            this.recognizeSpent = scanResultMonitor.scanDuration;
            this.codeSize = scanResultMonitor.size;
        }
    }

    public boolean needUploadBuryInfo() {
        return this.errorCode != Error.f4835OK;
    }

    public String dumpBuryInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("errorCode=");
        sb.append(this.errorCode);
        sb.append("^");
        sb.append("subErrorCode=");
        sb.append(this.subErrorCode);
        sb.append("^");
        sb.append("frameNumRound=");
        sb.append(this.frameNumRound);
        sb.append("^");
        sb.append("recognizeSpent=");
        sb.append(this.recognizeSpent);
        sb.append("^");
        sb.append("codeSize=");
        sb.append(this.codeSize);
        sb.append("^");
        sb.append("torchState=");
        sb.append(this.torchState);
        MPaasLogger.m2337d(TAG, "dumpBuryInfo(" + sb.toString() + ")");
        return sb.toString();
    }
}
