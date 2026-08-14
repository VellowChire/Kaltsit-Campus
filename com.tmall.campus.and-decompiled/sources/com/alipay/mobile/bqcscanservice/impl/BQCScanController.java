package com.alipay.mobile.bqcscanservice.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.BQCScanCallback;
import com.alipay.mobile.bqcscanservice.BQCScanEngine;
import com.alipay.mobile.bqcscanservice.BQCScanError;
import com.alipay.mobile.bqcscanservice.BQCScanResult;
import com.alipay.mobile.bqcscanservice.CameraHandler;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.bqcscanservice.behavior.WalletBury;
import com.alipay.mobile.bqcscanservice.executor.ScanRecognizedExecutor;
import com.alipay.mobile.bqcscanservice.monitor.ScanResultMonitor;
import com.alipay.mobile.bqcscanservice.perf.WalletPerformanceBooster;
import com.alipay.performance.memory.DeviceMemoryUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BQCScanController implements Camera.PreviewCallback {
    private static final String TAG = "BQCScanController";
    public static int cameraFrameDelay;
    public static boolean gcFirstFrame;
    public static PerfCompute mPerfCompute = new PerfCompute();
    private ArrayMap<String, BQCScanEngine.EngineCallback> callbackMap;
    private volatile boolean cameraValid;
    private Context ctx;
    private boolean doubleBufferEnabled;
    private ArrayMap<String, Class<? extends BQCScanEngine>> engineClassMap;
    private CameraHandler mCameraHandler;
    private Camera mControlCamera;
    private Camera.Parameters mCurParameters;
    private Map<String, Object> mEngineParams;
    public long mEngineWaitDuration;
    private boolean mFirstSetup;
    private int mFrameOmit;
    private boolean mPreviewGotReport;
    private volatile boolean mRecognizeEnd;
    private boolean mSupportFrameCallback;
    private volatile boolean mSurfaceAvailable;
    private boolean mSyncScanRecognize;
    public long mTaskEndTimestamp;
    private Camera.Size previewSize;
    private BQCScanCallback resultCallback;
    private ScanTask scanTask;
    private BQCScanEngine currEngine = null;
    private String scanType = null;
    private Rect scanRegion = null;
    private volatile boolean scanEnable = false;
    private volatile byte[] cameraBuffer1 = null;
    private volatile byte[] cameraBuffer2 = null;
    private int taskIdx = 1;
    private int previewFormat = -1;
    public long mFirstFrameTimestamp = -1;
    private volatile long mEngineStartTimestamp = -1;
    private volatile boolean mPerformanceGetMarked = false;
    private volatile boolean stopMaRecognize = false;
    private volatile boolean isSystemFrameCallback = false;
    private volatile ScanResultMonitor scanResultMonitor = new ScanResultMonitor();
    private TaskPool taskPool = new TaskPool();

    public BQCScanController(Context context, Map<String, Object> map, CameraHandler cameraHandler, boolean z, boolean z2) {
        this.ctx = context;
        this.mEngineParams = map;
        this.mCameraHandler = cameraHandler;
        this.mFirstSetup = z;
        this.doubleBufferEnabled = !z;
        this.mSyncScanRecognize = z2;
    }

    public void processWhetherStopMaRecognize(final boolean z, final Runnable runnable) {
        Runnable runnable2 = new Runnable() { // from class: com.alipay.mobile.bqcscanservice.impl.BQCScanController.1
            @Override // java.lang.Runnable
            public void run() {
                BQCScanController.this.stopMaRecognize = z;
                if (runnable != null && !BQCScanController.this.mRecognizeEnd) {
                    runnable.run();
                }
                MPaasLogger.m2337d(BQCScanController.TAG, "ScanNetworkChangeMonitor mRecognizeEnd=" + BQCScanController.this.mRecognizeEnd + "^stopMaRecognize=" + BQCScanController.this.stopMaRecognize);
            }
        };
        if (this.mSyncScanRecognize) {
            CameraHandler cameraHandler = this.mCameraHandler;
            if (cameraHandler != null) {
                cameraHandler.post(runnable2);
                return;
            }
            return;
        }
        ScanRecognizedExecutor.execute(false, runnable2);
    }

    public void setmCurParameters(Camera.Parameters parameters) {
        this.mCurParameters = parameters;
    }

    public void setCameraBuffers(byte[] bArr, byte[] bArr2) {
        this.cameraBuffer1 = bArr;
        this.cameraBuffer2 = bArr2;
    }

    public void setEngineParams(Map<String, Object> map) {
        this.mEngineParams = map;
    }

    public void regScanEngine(String str, Class<? extends BQCScanEngine> cls, BQCScanEngine.EngineCallback engineCallback) {
        if (str == null || cls == null) {
            return;
        }
        if (this.engineClassMap == null) {
            this.engineClassMap = new ArrayMap<>();
        }
        this.engineClassMap.put(str, cls);
        if (this.callbackMap == null) {
            this.callbackMap = new ArrayMap<>();
        }
        this.callbackMap.put(str, engineCallback);
    }

    public boolean checkEngineRegister(String str) {
        ArrayMap<String, Class<? extends BQCScanEngine>> arrayMap;
        return (TextUtils.isEmpty(str) || (arrayMap = this.engineClassMap) == null || arrayMap.get(str) == null) ? false : true;
    }

    public void setResultCallback(BQCScanCallback bQCScanCallback) {
        this.resultCallback = bQCScanCallback;
    }

    public void useViewFrameToRecognize(final Bitmap bitmap) {
        MPaasLogger.m2337d(TAG, "useViewFrameToRecognize() bitmap=" + bitmap);
        if (this.isSystemFrameCallback) {
            MPaasLogger.m2337d(TAG, "useViewFrameToRecognize systemFrameCallback  is got,return");
            return;
        }
        if (bitmap == null) {
            return;
        }
        if (this.mRecognizeEnd) {
            MPaasLogger.m2337d(TAG, "useViewFrameToRecognize mRecognizeEnd = true");
            return;
        }
        if (!this.scanEnable || this.scanType == null) {
            MPaasLogger.m2337d(TAG, "useViewFrameToRecognize scanEnable=" + this.scanEnable + " scanType = " + this.scanType);
            return;
        }
        if (!ScanRecognizedExecutor.isEmpty(this.mSyncScanRecognize)) {
            MPaasLogger.m2337d(TAG, "useViewFrameToRecognize mSyncScanRecognize is not empty");
        } else {
            ScanRecognizedExecutor.execute(this.mSyncScanRecognize, new Runnable() { // from class: com.alipay.mobile.bqcscanservice.impl.BQCScanController.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!BQCScanController.this.stopMaRecognize && BQCScanController.this.scanEnable) {
                        try {
                            MPaasLogger.m2337d(BQCScanController.TAG, "useViewFrameToRecognize scan engine process");
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            if (BQCScanController.this.currEngine != null) {
                                boolean zOnProcessFinish = BQCScanController.this.currEngine.onProcessFinish(BQCScanController.this.currEngine.process(bitmap));
                                if (zOnProcessFinish) {
                                    BQCScanController.this.scanEnable = false;
                                    BQCScanController.this.mRecognizeEnd = true;
                                }
                                MPaasLogger.m2337d(BQCScanController.TAG, "useViewFrameToRecognizeuse BitmapRecognize isSuccess=" + zOnProcessFinish + "cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                                bitmap.recycle();
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            MPaasLogger.m2338e(BQCScanController.TAG, "useViewFrameToRecognize scan task doInBackground exception:" + e.getMessage());
                            return;
                        }
                    }
                    MPaasLogger.m2337d(BQCScanController.TAG, "useViewFrameToRecognize ScanTask scanEnable=" + BQCScanController.this.scanEnable + "^stopMaRecognize=" + BQCScanController.this.stopMaRecognize);
                }
            });
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        MPaasLogger.m2337d(TAG, "onPreviewFrame()");
        if (!this.isSystemFrameCallback) {
            this.isSystemFrameCallback = true;
        }
        PerfCompute perfCompute = mPerfCompute;
        if (perfCompute != null) {
            perfCompute.addFrame();
        }
        if (!this.mPreviewGotReport) {
            reportPreviewFrameShow();
            this.mFrameOmit = 0;
        }
        if (!this.cameraValid) {
            this.mControlCamera = null;
            this.mPreviewGotReport = true;
            MPaasLogger.m2337d(TAG, "onPreviewFrame cameraValid:" + this.cameraValid);
            return;
        }
        this.mControlCamera = camera;
        if (bArr == null || camera == null) {
            this.mPreviewGotReport = true;
            MPaasLogger.m2337d(TAG, "onPreviewFrame bytes == null || camera == null");
            return;
        }
        if (this.mCameraHandler == null) {
            this.mPreviewGotReport = true;
            MPaasLogger.m2337d(TAG, "onPreviewFrame mCameraHandler == null");
            return;
        }
        if (this.mRecognizeEnd) {
            this.mPreviewGotReport = true;
            MPaasLogger.m2337d(TAG, "onPreviewFrame mRecognizeEnd = true");
            return;
        }
        if (!this.scanEnable || this.scanType == null) {
            addPreviewBufferToCamera(cameraFrameDelay);
            this.mPreviewGotReport = true;
            MPaasLogger.m2337d(TAG, "onPreviewFrame scanEnable=" + this.scanEnable + " scanType = " + this.scanType);
            return;
        }
        this.scanResultMonitor.startScan();
        if (this.previewSize == null || this.previewFormat < 0) {
            if (!this.mCameraHandler.curCameraStateValid()) {
                this.mPreviewGotReport = true;
                MPaasLogger.m2337d(TAG, "onPreviewFrame !mCameraHandler.curCameraStateValid()");
                return;
            } else {
                Camera.Parameters parameters = this.mCurParameters;
                if (parameters == null) {
                    parameters = camera.getParameters();
                }
                this.previewSize = parameters.getPreviewSize();
                this.previewFormat = parameters.getPreviewFormat();
            }
        }
        if (!ScanRecognizedExecutor.isEmpty(this.mSyncScanRecognize)) {
            addPreviewBufferToCamera(cameraFrameDelay);
            this.mFrameOmit++;
            this.mPreviewGotReport = true;
            MPaasLogger.m2337d(TAG, "onPreviewFrame(): ScanRecognizedExecutor is Not Empty");
            if (this.mFrameOmit >= 20) {
                MPaasLogger.m2337d(TAG, "onPreviewFrame: mFrameOmit is 20");
                WalletBury.addWalletBury("recordScanFrameOmit", new Class[0], new Object[0]);
                this.mFrameOmit = 0;
            }
            MPaasLogger.m2337d(TAG, "onPreviewFrame mSyncScanRecognize is not empty");
            return;
        }
        this.mFrameOmit = 0;
        TaskPool taskPool = this.taskPool;
        if (taskPool != null) {
            ScanTask task = taskPool.getTask();
            this.scanTask = task;
            if (task != null) {
                long j = this.mFirstFrameTimestamp;
                if (j > 0) {
                    this.currEngine.markFirstFrameIn(j);
                }
                this.currEngine.markEachEngineFrameIn(System.currentTimeMillis());
                this.scanTask.setEngine(this.currEngine);
                this.scanTask.setData(bArr, camera, this.previewSize, this.previewFormat);
                if (this.taskIdx == 1) {
                    ScanRecognizedExecutor.execute(this.mSyncScanRecognize, new Runnable() { // from class: com.alipay.mobile.bqcscanservice.impl.BQCScanController.3
                        @Override // java.lang.Runnable
                        public void run() {
                            WalletPerformanceBooster.execute("turnOnBoost", new Class[]{String.class}, new Object[]{Thread.currentThread().getName()});
                        }
                    });
                }
                ScanRecognizedExecutor.execute(this.mSyncScanRecognize, this.scanTask);
                if (this.mTaskEndTimestamp > 0) {
                    this.mEngineWaitDuration += System.currentTimeMillis() - this.mTaskEndTimestamp;
                    this.mTaskEndTimestamp = 0L;
                }
                this.taskIdx++;
            } else {
                MPaasLogger.m2338e(TAG, "scanTask is null");
            }
        }
        addPreviewBufferToCamera(cameraFrameDelay);
        if (this.mPreviewGotReport) {
            return;
        }
        this.mPreviewGotReport = true;
        if (gcFirstFrame) {
            System.gc();
            MPaasLogger.m2337d(TAG, "Start to SCAN_GC");
        }
    }

    public boolean getDoubleBufferEnable() {
        return this.doubleBufferEnabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] getCallbackBuffer() {
        if (this.doubleBufferEnabled && this.cameraBuffer2 != null) {
            if (this.taskIdx % 2 == 0) {
                return this.cameraBuffer1;
            }
            return this.cameraBuffer2;
        }
        return this.cameraBuffer1;
    }

    public void reportError(BQCScanError bQCScanError) {
        try {
            if (this.resultCallback != null) {
                MPaasLogger.m2341p(TAG, "The bqcCallBack is " + this.resultCallback);
                this.resultCallback.onError(bQCScanError);
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "reportError msg: " + e.getMessage());
        }
    }

    public void reportParametersSet(long j) {
        BQCScanCallback bQCScanCallback = this.resultCallback;
        if (bQCScanCallback != null) {
            bQCScanCallback.onParametersSetted(j);
        }
    }

    public void reportSurfaceViewAvailable() {
        BQCScanCallback bQCScanCallback = this.resultCallback;
        if (bQCScanCallback != null) {
            bQCScanCallback.onSurfaceAvaliable();
        }
    }

    public void reportSurfaceTextureUpdated() {
        try {
            BQCScanCallback bQCScanCallback = this.resultCallback;
            if (bQCScanCallback != null) {
                bQCScanCallback.onSurfaceUpdated();
            }
        } catch (NullPointerException e) {
            MPaasLogger.m2339e(TAG, e.getMessage(), e);
        }
    }

    public void reportCameraOpened() {
        BQCScanCallback bQCScanCallback = this.resultCallback;
        if (bQCScanCallback != null) {
            bQCScanCallback.onCameraOpened();
            mPerfCompute.reset();
        }
    }

    public void reportPreOpenCamera() {
        try {
            BQCScanCallback bQCScanCallback = this.resultCallback;
            if (bQCScanCallback != null) {
                bQCScanCallback.onPreOpenCamera();
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "reportPreOpenCamera: " + e.getMessage());
        }
    }

    public void reportCameraClosed() {
        BQCScanCallback bQCScanCallback = this.resultCallback;
        if (bQCScanCallback != null) {
            bQCScanCallback.onCameraClose();
        }
    }

    public void reportStartingPreview() {
        this.mSurfaceAvailable = true;
        BQCScanCallback bQCScanCallback = this.resultCallback;
        if (bQCScanCallback != null) {
            bQCScanCallback.onStartingPreview();
        }
    }

    public void reportPreviewFrameShow() {
        try {
            BQCScanCallback bQCScanCallback = this.resultCallback;
            if (bQCScanCallback != null) {
                bQCScanCallback.onPreviewFrameShow();
            }
        } catch (NullPointerException e) {
            MPaasLogger.m2339e(TAG, e.getMessage(), e);
        }
    }

    public void reportCameraFrameRecognized(boolean z, long j) {
        try {
            BQCScanCallback bQCScanCallback = this.resultCallback;
            if (bQCScanCallback != null) {
                bQCScanCallback.onCameraFrameRecognized(z, j);
            }
        } catch (NullPointerException e) {
            MPaasLogger.m2339e(TAG, e.getMessage(), e);
        }
    }

    public void reportCameraReady() {
        try {
            if (this.resultCallback != null) {
                MPaasLogger.m2341p(TAG, "reportCameraReady: callback=" + this.resultCallback);
                this.resultCallback.onCameraReady();
            }
        } catch (NullPointerException e) {
            MPaasLogger.m2339e(TAG, e.getMessage(), e);
        }
    }

    public void reportOnSetEnable() {
        try {
            if (this.resultCallback != null) {
                MPaasLogger.m2341p(TAG, "reportCameraReady: callback=" + this.resultCallback);
                this.resultCallback.onSetEnable();
            }
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, e.getMessage(), e);
        }
    }

    public void reportOnEngineLoad() {
        try {
            if (this.resultCallback != null) {
                MPaasLogger.m2341p(TAG, "reportCameraReady: callback=" + this.resultCallback);
                this.resultCallback.onEngineLoadSuccess();
            }
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, e.getMessage(), e);
        }
    }

    public void reportOnManualFocusResult(boolean z) {
        try {
            if (this.resultCallback != null) {
                MPaasLogger.m2341p(TAG, "reportOnManualFocusResult: callback=" + this.resultCallback);
                this.resultCallback.onCameraManualFocusResult(z);
            }
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, e.getMessage(), e);
        }
    }

    public void reportCameraParametersSetFailed() {
        try {
            if (this.resultCallback != null) {
                MPaasLogger.m2341p(TAG, "reportCameraParametersSetFailed: callback=" + this.resultCallback);
                this.resultCallback.onCameraParametersSetFailed();
            }
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, e.getMessage(), e);
        }
    }

    public boolean setScanType(String str, BQCCameraParam.MaEngineType maEngineType) {
        return setScanType(str, maEngineType, null);
    }

    public boolean setScanType(String str, BQCCameraParam.MaEngineType maEngineType, String str2) {
        boolean z;
        MPaasLogger.m2337d(TAG, "scanType=" + this.scanType + ", type=" + str + ", engineClassMap=" + this.engineClassMap + ", extraType=" + str2);
        if (str == null || this.engineClassMap == null) {
            MPaasLogger.m2337d(TAG, "setScanType engineClassMap == null");
            return false;
        }
        if (str.equals(this.scanType)) {
            MPaasLogger.m2337d(TAG, "setScanType scanType is exist");
            return true;
        }
        try {
            Class<? extends BQCScanEngine> cls = this.engineClassMap.get(str);
            if (cls == null) {
                MPaasLogger.m2337d(TAG, "EngineClazz is null : type = " + str);
                return false;
            }
            if (this.scanEnable) {
                this.scanEnable = false;
                z = true;
            } else {
                z = false;
            }
            BQCScanError bQCScanError = null;
            try {
                if (this.scanTask != null) {
                    MPaasLogger.m2337d(TAG, "setScanType(): scanTask:" + this.scanTask);
                    this.scanTask.autoDestroyEngine();
                } else {
                    destroyEngine(this.currEngine);
                }
                this.currEngine = cls.newInstance();
                this.scanResultMonitor.enabled = this.currEngine.isQrCodeEngine();
                if (!this.currEngine.init(this.ctx, this.mEngineParams)) {
                    this.currEngine = null;
                    bQCScanError = new BQCScanError(BQCScanError.ErrorType.initEngineError, "init engine fail");
                } else {
                    ArrayMap<String, BQCScanEngine.EngineCallback> arrayMap = this.callbackMap;
                    if (arrayMap != null) {
                        this.currEngine.setResultCallback(arrayMap.get(str));
                    }
                }
            } catch (Exception e) {
                this.currEngine = null;
                bQCScanError = new BQCScanError(BQCScanError.ErrorType.initEngineError, "init engine fail:" + e.getMessage());
            }
            if (bQCScanError != null) {
                reportError(bQCScanError);
                MPaasLogger.m2337d(TAG, "setScanType error != null");
                return false;
            }
            this.scanType = str;
            BQCScanEngine bQCScanEngine = this.currEngine;
            if (bQCScanEngine != null) {
                bQCScanEngine.setSubScanType(maEngineType, str2);
                this.currEngine.setWhetherFirstSetup(this.mFirstSetup);
            }
            if (z) {
                this.scanEnable = true;
            }
            if (this.scanEnable) {
                this.mRecognizeEnd = false;
                this.currEngine.start();
            }
            this.scanResultMonitor.startScan();
            reportOnEngineLoad();
            return true;
        } catch (Exception e2) {
            MPaasLogger.m2339e(TAG, "Set ScanType failed", e2);
            return false;
        }
    }

    private void addPreviewBufferToCamera(long j) {
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            cameraHandler.postDelayed(new Runnable() { // from class: com.alipay.mobile.bqcscanservice.impl.BQCScanController.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        byte[] callbackBuffer = BQCScanController.this.getCallbackBuffer();
                        if (!BQCScanController.this.mSurfaceAvailable || BQCScanController.this.mControlCamera == null || callbackBuffer == null || !BQCScanController.this.cameraValid) {
                            return;
                        }
                        BQCScanController.this.mControlCamera.addCallbackBuffer(callbackBuffer);
                    } catch (Exception e) {
                        MPaasLogger.m2339e(BQCScanController.TAG, "Add Preview Buffer Error", e);
                    }
                }
            }, j);
        }
    }

    public void preSetScanRegion(Rect rect) {
        if (this.scanRegion == null) {
            this.scanRegion = rect;
        }
    }

    public class ScanTask extends BQCScanTask<BQCScanResult> {
        private boolean autoDestroy = false;
        private BQCScanEngine engine;
        private boolean isBusy;

        public ScanTask() {
        }

        public void setEngine(BQCScanEngine bQCScanEngine) {
            this.engine = bQCScanEngine;
        }

        public ScanTask(BQCScanEngine bQCScanEngine) {
            this.engine = bQCScanEngine;
        }

        public void autoDestroyEngine() {
            if (!this.isBusy) {
                BQCScanController.this.destroyEngine(this.engine);
            } else {
                this.autoDestroy = true;
            }
        }

        @Override // com.alipay.mobile.bqcscanservice.impl.BQCScanTask
        public void onPreExecute() {
            if ("MA".equals(BQCScanController.this.scanType) && !BQCScanController.this.mPerformanceGetMarked && BQCScanController.this.mEngineStartTimestamp > 0 && SystemClock.elapsedRealtime() - BQCScanController.this.mEngineStartTimestamp >= C3774b.f5560a) {
                MPaasLogger.m2337d(BQCScanController.TAG, "onPreExecute: In GetSystemMemory");
                DeviceMemoryUtils.ScanMemoryInfo systemMemoryInfo = DeviceMemoryUtils.getSystemMemoryInfo(BQCScanController.this.ctx);
                MPaasLogger.m2337d(BQCScanController.TAG, "onPreExecute: needDownGrade, " + systemMemoryInfo);
                if (systemMemoryInfo != null && systemMemoryInfo.needDownGrade()) {
                    BQCScanController.this.currEngine.setEngineMemoryDownGrade();
                }
                BQCScanController.this.mPerformanceGetMarked = true;
            }
        }

        public BQCScanResult doInBackground() {
            Rect defaultRect;
            Rect defaultRect2;
            if (!BQCScanController.this.stopMaRecognize && BQCScanController.this.scanEnable && this.engine != null) {
                try {
                    MPaasLogger.m2341p(BQCScanController.TAG, "scan engine process");
                    if (!this.engine.whetherBqcScanCallbackRegisted()) {
                        try {
                            this.engine.setResultCallback((BQCScanEngine.EngineCallback) BQCScanController.this.callbackMap.get(BQCScanController.this.scanType));
                        } catch (Exception e) {
                            MPaasLogger.m2338e(BQCScanController.TAG, e.getMessage());
                        }
                    }
                    if (BQCScanController.this.mSupportFrameCallback) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        BQCScanEngine bQCScanEngine = this.engine;
                        byte[] bArr = this.mData;
                        Camera camera = this.mCamera;
                        if (BQCScanController.this.scanRegion != null) {
                            defaultRect2 = BQCScanController.this.scanRegion;
                        } else {
                            Camera.Size size = this.mPreviewSize;
                            defaultRect2 = getDefaultRect(size.width, size.height);
                        }
                        BQCScanResult bQCScanResultProcess = bQCScanEngine.process(bArr, camera, defaultRect2, this.mPreviewSize, this.mPreviewFormat);
                        BQCScanController.this.reportCameraFrameRecognized(bQCScanResultProcess != null, System.currentTimeMillis() - jCurrentTimeMillis);
                        return bQCScanResultProcess;
                    }
                    BQCScanEngine bQCScanEngine2 = this.engine;
                    byte[] bArr2 = this.mData;
                    Camera camera2 = this.mCamera;
                    if (BQCScanController.this.scanRegion != null) {
                        defaultRect = BQCScanController.this.scanRegion;
                    } else {
                        Camera.Size size2 = this.mPreviewSize;
                        defaultRect = getDefaultRect(size2.width, size2.height);
                    }
                    return bQCScanEngine2.process(bArr2, camera2, defaultRect, this.mPreviewSize, this.mPreviewFormat);
                } catch (Exception unused) {
                    MPaasLogger.m2338e(BQCScanController.TAG, "scan task doInBackground exception");
                    return null;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("ScanNetworkChangeMonitor ScanTask scanEnable=");
            sb.append(BQCScanController.this.scanEnable);
            sb.append("^stopMaRecognize=");
            sb.append(BQCScanController.this.stopMaRecognize);
            sb.append("^engineisNull=");
            sb.append(this.engine != null);
            MPaasLogger.m2337d(BQCScanController.TAG, sb.toString());
            return null;
        }

        private Rect getDefaultRect(int i, int i2) {
            int i3 = (i / 2) - 400;
            int i4 = (i2 / 2) - 400;
            if (i3 < 0) {
                i3 = 0;
            }
            if (i4 < 0) {
                i4 = 0;
            }
            Rect rect = new Rect(i3, i4, 800, 800);
            MPaasLogger.m2337d(BQCScanController.TAG, "scanRegion is null, getDefaultRect rect: " + rect);
            return rect;
        }

        @Override // com.alipay.mobile.bqcscanservice.impl.BQCScanTask
        public void onPostExecute(BQCScanResult bQCScanResult) {
            if (BQCScanController.this.scanEnable && this.engine != null) {
                try {
                    BQCScanController.this.scanResultMonitor.setCodeSize(this.engine.getCodeSize());
                    if (this.engine.onProcessFinish(bQCScanResult)) {
                        long j = BQCScanController.this.mEngineWaitDuration;
                        if (j > 0) {
                            WalletBury.addWalletBury("recordEngineWaitDuration", new Class[]{Long.TYPE}, new Object[]{Long.valueOf(j)});
                            MPaasLogger.m2337d(BQCScanController.TAG, "recordEngineWaitDuration: " + BQCScanController.this.mEngineWaitDuration);
                        }
                        BQCScanController.this.scanEnable = false;
                        BQCScanController.this.mRecognizeEnd = true;
                        BQCScanController.this.scanResultMonitor.endScan(true);
                    }
                } catch (Exception unused) {
                    MPaasLogger.m2338e(BQCScanController.TAG, "scan task onPostExecute exception");
                }
            }
            if (this.autoDestroy) {
                BQCScanController.this.destroyEngine(this.engine);
            }
            this.isBusy = false;
            this.mData = null;
            this.mCamera = null;
            this.mPreviewSize = null;
            if (BQCScanController.this.taskPool != null) {
                BQCScanController.this.taskPool.returnTask();
            }
            BQCScanController.this.mTaskEndTimestamp = System.currentTimeMillis();
        }

        @Override // java.lang.Runnable
        public void run() {
            onPreExecute();
            BQCScanResult bQCScanResultDoInBackground = doInBackground();
            MPaasLogger.m2337d(BQCScanController.TAG, "ScanResult == " + bQCScanResultDoInBackground);
            onPostExecute(bQCScanResultDoInBackground);
        }
    }

    public void setScanEnable(boolean z) {
        MPaasLogger.m2337d(TAG, "setScanEnable(enable=" + z + ", scanEnable=" + this.scanEnable + ")");
        if (z) {
            this.mEngineWaitDuration = 0L;
        }
        this.mTaskEndTimestamp = 0L;
        this.scanEnable = z;
        if (this.scanEnable && this.currEngine != null) {
            this.mRecognizeEnd = false;
            this.currEngine.start();
            this.mEngineStartTimestamp = SystemClock.elapsedRealtime();
        } else {
            this.mEngineStartTimestamp = -1L;
            this.mPerformanceGetMarked = false;
        }
        if (!this.scanEnable) {
            this.scanResultMonitor.disableScan();
        } else {
            this.mRecognizeEnd = false;
            addPreviewBufferToCamera(0L);
            this.scanResultMonitor.startScan();
        }
        if (z) {
            reportOnSetEnable();
        }
    }

    public void setSupportFrameCallback(boolean z) {
        this.mSupportFrameCallback = z;
    }

    public boolean isScanEnable() {
        return this.scanEnable;
    }

    public void setScanRegion(Rect rect) {
        this.scanRegion = rect;
    }

    public void destroy() {
        ScanTask scanTask = this.scanTask;
        if (scanTask != null) {
            scanTask.autoDestroyEngine();
        } else {
            destroyEngine(this.currEngine);
        }
        this.currEngine = null;
        this.ctx = null;
        this.scanTask = null;
        this.resultCallback = null;
        this.callbackMap = null;
        this.mControlCamera = null;
        this.cameraBuffer1 = null;
        this.cameraBuffer2 = null;
        this.mSurfaceAvailable = false;
        this.mPerformanceGetMarked = false;
        this.mEngineStartTimestamp = -1L;
        WalletPerformanceBooster.execute("turnOffBoost", new Class[0], new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroyEngine(BQCScanEngine bQCScanEngine) {
        if (bQCScanEngine != null) {
            try {
                bQCScanEngine.destroy();
            } catch (Exception unused) {
                MPaasLogger.m2338e(TAG, "engine destroy exception");
            }
        }
    }

    public void setFistFrameTimestamp(long j) {
        this.mFirstFrameTimestamp = j;
    }

    public void setCameraValid(boolean z) {
        this.mFirstFrameTimestamp = -1L;
        this.cameraValid = z;
    }

    public ScanResultMonitor getScanResultMonitor() {
        return this.scanResultMonitor;
    }

    public class TaskPool {
        private ScanTask[] pool = new ScanTask[3];
        private volatile int availNum = 3;
        private volatile int availPos = 0;

        public TaskPool() {
            for (int i = 0; i < 3; i++) {
                this.pool[i] = BQCScanController.this.new ScanTask();
            }
        }

        public ScanTask getTask() {
            if (this.availNum == 0) {
                return null;
            }
            this.availNum--;
            int i = this.availPos;
            this.availPos = (this.availPos + 1) % 3;
            return this.pool[i];
        }

        public void returnTask() {
            this.availNum++;
        }
    }

    public static class PerfCompute {
        long beginTimestamp;
        long endTimeStamp;
        long frameNum;
        String frameRecord;

        public PerfCompute() {
            reset();
        }

        public void reset() {
            this.beginTimestamp = 0L;
            this.frameNum = 0L;
            this.endTimeStamp = 0L;
            this.frameRecord = "";
        }

        public void addFrame() {
            if (this.beginTimestamp == 0) {
                this.beginTimestamp = System.currentTimeMillis();
            }
            this.frameNum++;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = this.frameRecord;
            if (str != null && str.length() < 120) {
                long j = this.endTimeStamp;
                if (j != 0) {
                    long j2 = this.beginTimestamp;
                    if ((jCurrentTimeMillis - j2) / 1000 > (j - j2) / 1000) {
                        this.frameRecord += this.frameNum + SymbolExpUtil.SYMBOL_COMMA;
                    }
                } else if (jCurrentTimeMillis - this.beginTimestamp >= 1000) {
                    this.frameRecord += "0,";
                }
            }
            this.endTimeStamp = jCurrentTimeMillis;
        }

        public long getFrameNumPerSecond() {
            long j = this.endTimeStamp;
            if (j > 0) {
                long j2 = this.beginTimestamp;
                if (j2 > 0 && j - j2 > 0) {
                    long j3 = this.frameNum;
                    if (j3 > 1) {
                        return (j3 * 1000) / (j - j2);
                    }
                }
            }
            return 0L;
        }

        public String getFrameRecord() {
            long j = this.endTimeStamp;
            if (j <= 0) {
                return null;
            }
            long j2 = this.beginTimestamp;
            if (j2 <= 0 || j - j2 <= 0 || this.frameNum <= 1) {
                return null;
            }
            return this.frameRecord;
        }
    }

    public long[] getRecognizeResult() {
        BQCScanEngine bQCScanEngine = this.currEngine;
        if (bQCScanEngine == null || !bQCScanEngine.isQrCodeEngine()) {
            return null;
        }
        return this.currEngine.getRecognizeResult();
    }

    public Map<String, String> getSpecEngineExtInfo(String str) {
        BQCScanEngine bQCScanEngine;
        if (TextUtils.isEmpty(str) || !TextUtils.equals(this.scanType, str) || (bQCScanEngine = this.currEngine) == null) {
            return null;
        }
        return bQCScanEngine.getResultExtInfo();
    }

    public void setEngineExtInfo(String str, Object obj) {
        BQCScanEngine bQCScanEngine = this.currEngine;
        if (bQCScanEngine != null) {
            bQCScanEngine.setExtInfo(str, obj);
        }
    }

    public Map<String, String> getEngineRunningInfo(String str) {
        BQCScanEngine bQCScanEngine;
        if (TextUtils.isEmpty(str) || !TextUtils.equals(this.scanType, str) || (bQCScanEngine = this.currEngine) == null) {
            return null;
        }
        return bQCScanEngine.getRunningInfo();
    }
}
