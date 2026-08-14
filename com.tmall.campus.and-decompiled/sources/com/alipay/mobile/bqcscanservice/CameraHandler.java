package com.alipay.mobile.bqcscanservice;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Debug;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Process;
import com.alipay.mobile.bqcscanservice.behavior.WalletBury;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CameraHandler implements Handler.Callback {
    private static final int STATE_CAMERA_CLOSE = 4;
    private static final int STATE_CAMERA_OPEN = 2;
    private static final int STATE_DEAD_STATE = -2;
    private static final int STATE_DEFAULT = -1;
    private static final int STATE_INIT = 1;
    private static final int STATE_POST_CAMERA_CLOSE = 6;
    private static final int STATE_PRE_CAMERAOPEN = 0;
    private static final int STATE_RELEASE = 5;
    private static final int STATE_START_PREVIEW = 3;
    public static final String TAG = "CameraScanHandler";
    public static final String TAG_COST = "CAMERA_HANDLER_COST";
    private static volatile long sTid;
    private MPaasScanService bqcScanService;
    private Handler cameraHandler;
    private HandlerThread cameraHandlerThread;
    private long outTimestamp;
    public static final Integer AUTO_FOCUS_MESSAGE = 1;
    public static final Integer SECOND_FOCUS_DELAY_MESSAGE = 2;
    public static final Integer AUTO_FOCUS_CHECK = 3;
    public static final Integer SET_FOCUS_AREA = 4;
    public static final Integer CLICK_FOCUS_AREA = 5;
    public static final Integer SET_EXPOSURE_STATE = 6;
    public static final Integer ADJUST_EXPOSURE_STATE = 7;
    public static final Integer AUTO_MANUAL_FOCUS = 8;
    public static final Integer SET_METERING_AREA = 9;
    public static boolean mConsiderContext = false;
    private volatile int curCameraState = 0;
    public volatile long mInitRunDuringTime = -2;
    private volatile boolean isException = false;
    public volatile int mThreadRunState = -1;
    public Map<Integer, WeakReference<OnMessageHandleCallback>> callbacks = new HashMap();

    public interface OnMessageHandleCallback {
        void onHandleMessage(Message message);
    }

    public CameraHandler() {
        initCameraHandler();
    }

    private void initCameraHandler() {
        this.isException = false;
        String str = Build.BRAND + "/" + Build.MODEL;
        if (str == null || str.toLowerCase().startsWith("xiaomi/redmi")) {
            this.cameraHandlerThread = new HandlerThread("Camera-Handler");
        } else {
            this.cameraHandlerThread = new HandlerThread("Camera-Handler", -8);
        }
        this.cameraHandlerThread.start();
        Handler handler = new Handler(this.cameraHandlerThread.getLooper(), this);
        this.cameraHandler = handler;
        handler.post(new RunnableWrapper("tid", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.1
            @Override // java.lang.Runnable
            public void run() {
                long unused = CameraHandler.sTid = Process.myTid();
                MPaasLogger.m2337d(CameraHandler.TAG, "Camera-Handler sTid: " + CameraHandler.sTid);
            }
        }));
        MPaasLogger.m2337d(TAG, "initCameraHandler");
    }

    public int getCameraHandlerState() {
        if (this.cameraHandlerThread.isAlive()) {
            return this.mThreadRunState;
        }
        return -2;
    }

    public void destroy() {
        this.cameraHandlerThread.quit();
        MPaasLogger.m2338e(TAG, "cameraHandlerThread is quit");
    }

    public static long getTid() {
        return sTid;
    }

    public void setBqcScanService(final MPaasScanService mPaasScanService) {
        this.cameraHandler.post(new RunnableWrapper("setBqcScanService", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.2
            @Override // java.lang.Runnable
            public void run() {
                CameraHandler.this.bqcScanService = mPaasScanService;
            }
        }));
    }

    public void preOpenCamera() {
        this.cameraHandler.post(new RunnableWrapper("preOpenCamera", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.3
            @Override // java.lang.Runnable
            public void run() {
                MPaasLogger.m2337d(CameraHandler.TAG, "In PreOpenCamera()" + CameraHandler.this.curCameraState);
                if (CameraHandler.this.curCameraState != 0) {
                    return;
                }
                CameraHandler.this.mThreadRunState = 0;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jThreadCpuTimeNanos = Debug.threadCpuTimeNanos();
                CameraHandler.this.bqcScanService.tryPreOpenCamera();
                CameraHandler.this.curCameraState = 0;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                long jThreadCpuTimeNanos2 = (Debug.threadCpuTimeNanos() - jThreadCpuTimeNanos) / C11367C.MICROS_PER_SECOND;
                MPaasLogger.m2337d(CameraHandler.TAG_COST, "preOpenCamera cost time: " + jCurrentTimeMillis2 + " cpu cost time: " + jThreadCpuTimeNanos2);
                Class cls = Long.TYPE;
                WalletBury.addWalletBury("recordCameraHandlerRunnableCost", new Class[]{String.class, cls, cls}, new Object[]{"preOpenCamera", Long.valueOf(jCurrentTimeMillis2), Long.valueOf(jThreadCpuTimeNanos2)});
            }
        }));
    }

    public void postCloseCamera() {
        this.cameraHandler.post(new RunnableWrapper("postCloseCamera", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.4
            @Override // java.lang.Runnable
            public void run() {
                MPaasLogger.m2337d(CameraHandler.TAG, "In postCloseCamera()" + CameraHandler.this.curCameraState);
                if (CameraHandler.this.curCameraState != 0) {
                    return;
                }
                CameraHandler.this.mThreadRunState = 6;
                CameraHandler.this.bqcScanService.tryPostCloseCamera();
                CameraHandler.this.curCameraState = 0;
            }
        }));
    }

    public void init(Context context, BQCScanCallback bQCScanCallback) {
        init(context, bQCScanCallback, 0);
    }

    public void init(final Context context, final BQCScanCallback bQCScanCallback, final int i) {
        boolean z;
        if (this.cameraHandlerThread.isAlive()) {
            z = true;
        } else {
            MPaasLogger.m2338e(TAG, "WARNING! Camera-Handler Thread is died, reStart it");
            initCameraHandler();
            z = false;
        }
        boolean z2 = z;
        this.mInitRunDuringTime = -1L;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final int iHandlerState = handlerState();
        boolean zPost = this.cameraHandler.post(new RunnableWrapper("init", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.5
            @Override // java.lang.Runnable
            public void run() {
                CameraHandler.this.mThreadRunState = 1;
                CameraHandler.this.mInitRunDuringTime = System.currentTimeMillis() - jCurrentTimeMillis;
                MPaasLogger.m2337d(CameraHandler.TAG, "mInitRunDuringTime: " + CameraHandler.this.mInitRunDuringTime + ", state = " + iHandlerState);
                WalletBury.addWalletBury("recordCameraHandlerState", new Class[]{Long.TYPE, Integer.TYPE}, new Object[]{Long.valueOf(CameraHandler.this.mInitRunDuringTime), Integer.valueOf(iHandlerState)});
                Context context2 = CameraHandler.this.bqcScanService.getContext();
                MPaasLogger.m2337d(CameraHandler.TAG, "In init()" + CameraHandler.this.curCameraState + "isException " + CameraHandler.this.isException + ", considerContext: " + CameraHandler.mConsiderContext + ", oldBqcContext:" + context2 + ", context:" + context);
                if ((CameraHandler.mConsiderContext && context2 != null) || CameraHandler.this.isException) {
                    CameraHandler.this.isException = false;
                    if (CameraHandler.this.curCameraState >= 1) {
                        CameraHandler.this.closeCamera();
                        CameraHandler.this.release(0L);
                    }
                }
                MPaasLogger.m2337d(CameraHandler.TAG, "In init()" + CameraHandler.this.curCameraState + ", context: " + context + " cameraFacingType: " + i);
                if (1 <= CameraHandler.this.curCameraState) {
                    return;
                }
                CameraHandler.this.bqcScanService.setup(context, bQCScanCallback, i);
                CameraHandler.this.curCameraState = 1;
            }
        }));
        Class cls = Boolean.TYPE;
        WalletBury.addWalletBury("recordCameraHandlerDeadState", new Class[]{cls, cls}, new Object[]{Boolean.valueOf(z2), Boolean.valueOf(zPost)});
        MPaasLogger.m2337d(TAG, "init runnable post result: " + zPost);
    }

    public void configAndOpenCamera(final Context context, final Map<String, Object> map) {
        this.cameraHandler.post(new RunnableWrapper("configAndOpenCamera", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.6
            @Override // java.lang.Runnable
            public void run() {
                CameraHandler.this.mThreadRunState = 2;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jThreadCpuTimeNanos = Debug.threadCpuTimeNanos();
                MPaasLogger.m2337d(CameraHandler.TAG, "In configAndOpenCamera(): " + CameraHandler.this.curCameraState + ", considerContext: " + CameraHandler.mConsiderContext + ", " + context);
                if (!CameraHandler.mConsiderContext || context == CameraHandler.this.bqcScanService.getContext()) {
                    CameraHandler.this.configAndOpenCamera(map);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                long jThreadCpuTimeNanos2 = (Debug.threadCpuTimeNanos() - jThreadCpuTimeNanos) / C11367C.MICROS_PER_SECOND;
                MPaasLogger.m2337d(CameraHandler.TAG_COST, "configAndOpenCamera cost time: " + jCurrentTimeMillis2 + " cpu cost time: " + jThreadCpuTimeNanos2);
                Class cls = Long.TYPE;
                WalletBury.addWalletBury("recordCameraHandlerRunnableCost", new Class[]{String.class, cls, cls}, new Object[]{"configAndOpenCamera", Long.valueOf(jCurrentTimeMillis2), Long.valueOf(jThreadCpuTimeNanos2)});
            }
        }));
    }

    public void configAndOpenCamera(final Map<String, Object> map) {
        if (Looper.myLooper() == this.cameraHandler.getLooper()) {
            MPaasLogger.m2337d(TAG, "In configAndOpenCamera()" + this.curCameraState);
            if (2 <= this.curCameraState) {
                return;
            }
            if (map != null) {
                for (String str : map.keySet()) {
                    this.bqcScanService.setCameraParam(str, map.get(str));
                }
            }
            this.curCameraState = 2;
            openCamera();
            return;
        }
        this.cameraHandler.post(new RunnableWrapper("configAndOpenCamera2", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.7
            @Override // java.lang.Runnable
            public void run() {
                MPaasLogger.m2337d(CameraHandler.TAG, "In configAndOpenCamera()" + CameraHandler.this.curCameraState);
                if (2 <= CameraHandler.this.curCameraState) {
                    return;
                }
                Map map2 = map;
                if (map2 != null) {
                    for (String str2 : map2.keySet()) {
                        CameraHandler.this.bqcScanService.setCameraParam(str2, map.get(str2));
                    }
                }
                CameraHandler.this.curCameraState = 2;
                CameraHandler.this.openCamera();
            }
        }));
    }

    public void postViewFrameToRecognize(final Bitmap bitmap) {
        if (Looper.myLooper() == this.cameraHandler.getLooper()) {
            MPaasLogger.m2337d(TAG, "In postViewFrameToRecognize()");
            MPaasScanService mPaasScanService = this.bqcScanService;
            if (mPaasScanService != null) {
                mPaasScanService.useViewFrameToRecognize(bitmap);
                return;
            }
            return;
        }
        this.cameraHandler.post(new RunnableWrapper("postViewFrameToRecognize", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.8
            @Override // java.lang.Runnable
            public void run() {
                MPaasLogger.m2337d(CameraHandler.TAG, "In postViewFrameToRecognize()" + CameraHandler.this.curCameraState);
                if (CameraHandler.this.bqcScanService != null) {
                    CameraHandler.this.bqcScanService.useViewFrameToRecognize(bitmap);
                }
            }
        }));
    }

    public void preProcessScanPageQuit() {
        if (Looper.myLooper() == this.cameraHandler.getLooper()) {
            MPaasLogger.m2337d(TAG, "In processScanPagePreQuit()" + this.curCameraState);
            MPaasScanService mPaasScanService = this.bqcScanService;
            if (mPaasScanService != null) {
                mPaasScanService.release();
                return;
            }
            return;
        }
        this.cameraHandler.post(new RunnableWrapper("processScanPagePreQuit", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.9
            @Override // java.lang.Runnable
            public void run() {
                MPaasLogger.m2337d(CameraHandler.TAG, "In processScanPagePreQuit()" + CameraHandler.this.curCameraState);
                if (CameraHandler.this.bqcScanService != null) {
                    CameraHandler.this.bqcScanService.release();
                }
            }
        }));
    }

    public void openCamera() {
        MPaasLogger.m2337d(TAG, "In openCamera()" + this.curCameraState);
        if (Looper.myLooper() == this.cameraHandler.getLooper()) {
            if (3 <= this.curCameraState) {
                return;
            }
            this.outTimestamp = System.currentTimeMillis();
            this.bqcScanService.startPreview();
            this.curCameraState = 3;
            return;
        }
        this.cameraHandler.post(new RunnableWrapper("openCamera", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.10
            @Override // java.lang.Runnable
            public void run() {
                MPaasLogger.m2337d(CameraHandler.TAG, "post In openCamera()" + CameraHandler.this.curCameraState);
                if (3 <= CameraHandler.this.curCameraState) {
                    return;
                }
                CameraHandler.this.outTimestamp = System.currentTimeMillis();
                CameraHandler.this.bqcScanService.startPreview();
                CameraHandler.this.curCameraState = 3;
            }
        }));
    }

    public void onSurfaceViewAvailable() {
        this.cameraHandler.post(new RunnableWrapper("surfaceViewAvailable", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.11
            @Override // java.lang.Runnable
            public void run() {
                MPaasLogger.m2337d(CameraHandler.TAG, "In onSurfaceViewAvailable()" + CameraHandler.this.curCameraState);
                if (CameraHandler.this.curCameraState == 3) {
                    CameraHandler.this.mThreadRunState = 3;
                    CameraHandler.this.bqcScanService.onSurfaceAvailable();
                }
            }
        }));
    }

    public void closeCamera(final Context context) {
        StackTraceElement[] stackTrace;
        this.cameraHandler.post(new RunnableWrapper("closeCamera", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.12
            @Override // java.lang.Runnable
            public void run() {
                CameraHandler.this.mThreadRunState = 4;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jThreadCpuTimeNanos = Debug.threadCpuTimeNanos();
                MPaasLogger.m2337d(CameraHandler.TAG, "In closeCamera()" + CameraHandler.this.curCameraState + ", considerContext: " + CameraHandler.mConsiderContext + ", " + context);
                if (!CameraHandler.mConsiderContext || context == CameraHandler.this.bqcScanService.getContext()) {
                    CameraHandler.this.closeCamera();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                long jThreadCpuTimeNanos2 = (Debug.threadCpuTimeNanos() - jThreadCpuTimeNanos) / C11367C.MICROS_PER_SECOND;
                MPaasLogger.m2337d(CameraHandler.TAG_COST, "closeCamera cost time: " + jCurrentTimeMillis2 + " cpu cost time: " + jThreadCpuTimeNanos2);
                Class cls = Long.TYPE;
                WalletBury.addWalletBury("recordCameraHandlerRunnableCost", new Class[]{String.class, cls, cls}, new Object[]{"closeCamera", Long.valueOf(jCurrentTimeMillis2), Long.valueOf(jThreadCpuTimeNanos2)});
            }
        }));
        if (this.mInitRunDuringTime != -1 || (stackTrace = this.cameraHandlerThread.getStackTrace()) == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("dump Camera-Handler stackTrace: ");
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(String.valueOf(stackTraceElement));
            sb.append("\n");
        }
        MPaasLogger.m2337d(TAG, sb.toString());
        WalletBury.addWalletBury("recordCameraHandlerConsumeTimeCallStack", new Class[]{Integer.TYPE, String.class}, new Object[]{Integer.valueOf(this.mThreadRunState), sb.toString()});
    }

    public void closeCamera() {
        if (Looper.myLooper() == this.cameraHandler.getLooper()) {
            MPaasLogger.m2337d(TAG, "In closeCamera()" + this.curCameraState);
            if (4 <= this.curCameraState) {
                return;
            }
            this.outTimestamp = System.currentTimeMillis();
            this.curCameraState = 4;
            this.bqcScanService.stopPreview();
            this.curCameraState = 1;
            return;
        }
        this.cameraHandler.post(new RunnableWrapper("closeCamera2", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.13
            @Override // java.lang.Runnable
            public void run() {
                MPaasLogger.m2337d(CameraHandler.TAG, "In closeCamera()" + CameraHandler.this.curCameraState);
                if (4 <= CameraHandler.this.curCameraState) {
                    return;
                }
                CameraHandler.this.outTimestamp = System.currentTimeMillis();
                CameraHandler.this.curCameraState = 4;
                CameraHandler.this.bqcScanService.stopPreview();
                CameraHandler.this.curCameraState = 1;
            }
        }));
    }

    public void post(Runnable runnable) {
        this.cameraHandler.post(new RunnableWrapper("post1", new CameraPostRunnable(this.outTimestamp, runnable)));
    }

    public void postDelayed(final Runnable runnable, long j) {
        this.cameraHandler.postDelayed(new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.14
            @Override // java.lang.Runnable
            public void run() {
                if (CameraHandler.this.curCameraState == 3) {
                    MPaasLogger.m2337d(CameraHandler.TAG, "The curCameraState is " + CameraHandler.this.curCameraState);
                    runnable.run();
                }
            }
        }, j);
    }

    public void post(Runnable runnable, boolean z) {
        if (this.curCameraState == 3) {
            if (z) {
                this.cameraHandler.removeCallbacks(runnable);
            }
            this.cameraHandler.post(new RunnableWrapper("post2", runnable));
        }
    }

    public void postRunnableToCameraThread(Runnable runnable, long j) {
        if (runnable != null) {
            this.cameraHandler.postDelayed(new CameraPostRunnable(this.outTimestamp, runnable), j);
        }
    }

    public void removeCallbacks(Runnable runnable) {
        Handler handler = this.cameraHandler;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public void release(final Context context, final long j) {
        this.cameraHandler.post(new RunnableWrapper("release", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.15
            @Override // java.lang.Runnable
            public void run() {
                CameraHandler.this.mThreadRunState = 5;
                MPaasLogger.m2337d(CameraHandler.TAG, "In release()" + CameraHandler.this.curCameraState + ", considerContext: " + CameraHandler.mConsiderContext + ", " + context);
                if (CameraHandler.mConsiderContext) {
                    if (context == CameraHandler.this.bqcScanService.getContext() || CameraHandler.this.bqcScanService.getContext() == null) {
                        CameraHandler.this.release(j);
                        return;
                    }
                    return;
                }
                CameraHandler.this.release(j);
            }
        }));
    }

    public void release(final long j) {
        if (Looper.myLooper() == this.cameraHandler.getLooper()) {
            MPaasLogger.m2337d(TAG, "In release()" + this.curCameraState);
            if (5 <= this.curCameraState) {
                return;
            }
            this.bqcScanService.cleanup(j);
            this.curCameraState = 0;
            return;
        }
        this.cameraHandler.post(new RunnableWrapper("release2", new Runnable() { // from class: com.alipay.mobile.bqcscanservice.CameraHandler.16
            @Override // java.lang.Runnable
            public void run() {
                MPaasLogger.m2337d(CameraHandler.TAG, "In release()" + CameraHandler.this.curCameraState);
                if (5 <= CameraHandler.this.curCameraState) {
                    return;
                }
                CameraHandler.this.bqcScanService.cleanup(j);
                CameraHandler.this.curCameraState = 0;
            }
        }));
    }

    public Handler getCameraHandler() {
        return this.cameraHandler;
    }

    public boolean curCameraStateValid() {
        return this.curCameraState == 3;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.curCameraState != 3) {
            MPaasLogger.m2337d(TAG, "handleMessage while camera state is not 3: " + message);
            return true;
        }
        try {
            WeakReference<OnMessageHandleCallback> weakReference = this.callbacks.get(Integer.valueOf(message.what));
            if (weakReference == null) {
                MPaasLogger.m2337d(TAG, "handleMessage, weakReference is null. The what is " + message.what);
                return true;
            }
            OnMessageHandleCallback onMessageHandleCallback = weakReference.get();
            if (onMessageHandleCallback == null) {
                MPaasLogger.m2337d(TAG, "handleMessage, callback is null. The what is " + message.what);
                return true;
            }
            onMessageHandleCallback.onHandleMessage(message);
            return true;
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "handleMessage: " + e.getMessage());
            return false;
        }
    }

    public class RunnableWrapper implements Runnable {
        private Runnable runnable;
        private String runnableName;

        public RunnableWrapper(String str, Runnable runnable) {
            this.runnableName = str;
            this.runnable = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Runnable runnable = this.runnable;
                if (runnable != null) {
                    runnable.run();
                }
            } catch (Throwable th) {
                CameraHandler.this.isException = true;
                WalletBury.addWalletBury("recordCameraHandlerException", new Class[]{String.class, String.class}, new Object[]{this.runnableName, th.getMessage()});
                MPaasLogger.m2338e(CameraHandler.TAG, "Camera-Handler " + this.runnableName + " is error: " + th.getMessage());
            }
        }
    }

    public class CameraPostRunnable implements Runnable {
        long curTimeStamp;
        private Runnable innerRunnable;

        public CameraPostRunnable(long j, Runnable runnable) {
            this.curTimeStamp = j;
            this.innerRunnable = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.curTimeStamp == CameraHandler.this.outTimestamp && this.innerRunnable != null && CameraHandler.this.curCameraStateValid()) {
                try {
                    this.innerRunnable.run();
                } catch (Throwable th) {
                    MPaasLogger.m2338e(CameraHandler.TAG, th.getMessage());
                }
            }
        }
    }

    private int handlerState() {
        if (this.cameraHandler.getLooper() == null) {
            return -9;
        }
        MessageQueue messageQueueMyQueue = Looper.myQueue();
        if (messageQueueMyQueue == null) {
            return -1;
        }
        return messageQueueMyQueue.isIdle() ? 0 : 3;
    }

    public void addCallback(Integer num, OnMessageHandleCallback onMessageHandleCallback) {
        if (num == null || onMessageHandleCallback == null) {
            return;
        }
        this.callbacks.put(num, new WeakReference<>(onMessageHandleCallback));
    }

    public void sendMessage(int i) {
        Handler handler = this.cameraHandler;
        if (handler != null) {
            handler.sendEmptyMessage(i);
        }
    }

    public void sendMessage(Message message) {
        Handler handler = this.cameraHandler;
        if (handler == null || message == null) {
            return;
        }
        handler.sendMessage(message);
    }

    public void sendMessageDelayed(int i, long j) {
        Handler handler = this.cameraHandler;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(i, j);
        }
    }

    public void clearMessages(int i) {
        Handler handler = this.cameraHandler;
        if (handler != null) {
            handler.removeMessages(i);
        }
    }

    public void removeCallback(Integer num) {
        if (num == null) {
            return;
        }
        this.callbacks.remove(num);
    }
}
