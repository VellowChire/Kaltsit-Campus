package com.alipay.mobile.bqcscanservice.impl;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageFormat;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.alipay.camera.CameraManager;
import com.alipay.camera.CameraPreControl;
import com.alipay.camera.compatible.CompatibleManager;
import com.alipay.camera.open.OpenCameraInterface;
import com.alipay.camera.util.CameraConfigurationUtils;
import com.alipay.camera.util.FocusWhiteList;
import com.alipay.camera.util.FpsWhiteList;
import com.alipay.camera.util.ManufacturerPermissionChecker;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.BQCScanCallback;
import com.alipay.mobile.bqcscanservice.BQCScanEngine;
import com.alipay.mobile.bqcscanservice.BQCScanError;
import com.alipay.mobile.bqcscanservice.CameraHandler;
import com.alipay.mobile.bqcscanservice.Constants;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.bqcscanservice.MPaasScanService;
import com.alipay.mobile.bqcscanservice.behavior.WalletBury;
import com.alipay.mobile.bqcscanservice.executor.ScanRecognizedExecutor;
import com.alipay.mobile.bqcscanservice.monitor.ScanCodeState;
import com.alipay.mobile.bqcscanservice.monitor.ScanExceptionHandler;
import com.alipay.performance.ScanPerformanceConfig;
import com.alipay.performance.memory.DeviceMemoryUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MPaasScanServiceImpl implements MPaasScanService {
    public static final String TAG = "MPaasScanServiceImpl";
    private long avgFrameDuration;
    protected CameraHandler cameraHandler;
    private CameraPreControl cameraPreControl;
    private Context mContext;
    protected Map<String, Object> mEngineParameters;
    private boolean mInDebugMode;
    private Camera.Parameters mParameters;
    private Point mPreviewViewSize;
    private SurfaceHolder mSurfaceHolder;
    private SurfaceView mSurfaceView;
    private boolean mSyncScanRecognize;
    private Camera.Parameters mUploadCameraParameters;
    private boolean mUseNewSurface;
    private Point previewResolution;
    private ScanCodeState scanCodeState;
    private Point screenResolution;
    private TextureView.SurfaceTextureListener surfaceCallback;
    protected boolean firstSetup = true;
    private CameraManager cameraManager = null;
    private BQCScanController scanController = null;
    private TextureView textureView = null;
    private SurfaceTexture surfaceTexture = null;
    private volatile long statisticCamera = 0;
    private volatile long postcodeScan = 0;
    private volatile boolean enableCameraOpenWatcher = true;
    private boolean cameraOpenSuccess = false;
    private boolean isPreviewing = false;
    private boolean isTorchOn = false;
    private boolean surfaceAlreadySet = false;
    private int cameraFacingType = 0;
    private boolean mPreStopTextureView = false;
    private boolean mUseCameraparamsCache = false;
    private long mStartCameraFrameTimestamp = 0;
    private long mFrameNum = 0;
    private int retryNum = 0;

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void changeCameraFeature(BQCCameraParam.CameraConfigType cameraConfigType, Object... objArr) {
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public boolean getFirstSetup() {
        return false;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setCameraId(int i) {
    }

    public static /* synthetic */ long access$608(MPaasScanServiceImpl mPaasScanServiceImpl) {
        long j = mPaasScanServiceImpl.mFrameNum;
        mPaasScanServiceImpl.mFrameNum = 1 + j;
        return j;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void serviceInit(Bundle bundle) {
        CameraHandler cameraHandler = new CameraHandler();
        this.cameraHandler = cameraHandler;
        cameraHandler.setBqcScanService(this);
        this.mParameters = null;
        this.screenResolution = null;
        this.previewResolution = null;
        if (TextUtils.equals(bundle != null ? bundle.getString(BQCCameraParam.ServicePropertyParam.NOT_SELF_DIAGNOSE, null) : null, BQCCameraParam.VALUE_YES) || this.scanCodeState != null) {
            return;
        }
        this.scanCodeState = new ScanCodeState();
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void serviceOut(Bundle bundle) {
        this.cameraHandler.destroy();
        this.mParameters = null;
        this.screenResolution = null;
        this.previewResolution = null;
        this.scanCodeState = null;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public boolean checkEngineRegister(String str) {
        BQCScanController bQCScanController = this.scanController;
        if (bQCScanController != null) {
            return bQCScanController.checkEngineRegister(str);
        }
        return false;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setTraceLogger(MPaasLogger.BqcLogger bqcLogger) {
        if (bqcLogger != null) {
            MPaasLogger.registerBqcLogger(bqcLogger);
        } else {
            MPaasLogger.unRegisterBqcLogger();
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void preOpenCamera() {
        CameraHandler cameraHandler = this.cameraHandler;
        if (cameraHandler != null) {
            cameraHandler.preOpenCamera();
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void tryPreOpenCamera() {
        if (this.cameraPreControl != null) {
            MPaasLogger.m2337d(TAG, "cameraPreControl is not null");
            return;
        }
        CameraPreControl cameraPreControl = new CameraPreControl();
        this.cameraPreControl = cameraPreControl;
        cameraPreControl.openCamera();
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void postCloseCamera() {
        CameraHandler cameraHandler = this.cameraHandler;
        if (cameraHandler != null) {
            cameraHandler.postCloseCamera();
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void tryPostCloseCamera() {
        CameraPreControl cameraPreControl = this.cameraPreControl;
        if (cameraPreControl != null) {
            cameraPreControl.closeCamera();
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setup(Context context, BQCScanCallback bQCScanCallback, int i) {
        MPaasLogger.m2337d(TAG, "setup()");
        if (context == null) {
            return;
        }
        this.mContext = context;
        this.cameraManager = new CameraManager(context, this.mParameters, this.screenResolution, this.previewResolution, this.cameraHandler, this.mPreviewViewSize);
        CameraPreControl cameraPreControl = this.cameraPreControl;
        if (cameraPreControl != null && cameraPreControl.getTheCamera() != null) {
            this.cameraManager.setCameraOpened(this.cameraPreControl.getTheCamera());
        }
        BQCScanController bQCScanController = new BQCScanController(context, this.mEngineParameters, this.cameraHandler, this.firstSetup, this.mSyncScanRecognize);
        this.scanController = bQCScanController;
        bQCScanController.setResultCallback(bQCScanCallback);
        if (!this.mUseNewSurface) {
            this.surfaceCallback = new BQCSurfaceCallback();
        }
        this.textureView = null;
        this.surfaceTexture = null;
        this.mSurfaceView = null;
        this.mSurfaceHolder = null;
        ScanRecognizedExecutor.open();
        ScanCodeState scanCodeState = this.scanCodeState;
        if (scanCodeState != null) {
            scanCodeState.reset();
        }
        this.scanController.reportParametersSet(0L);
        this.cameraFacingType = i;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setup(Context context, BQCScanCallback bQCScanCallback) {
        setup(context, bQCScanCallback, 0);
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setDisplay(TextureView textureView) {
        if (textureView == null) {
            MPaasLogger.m2337d(TAG, "setDisplay(): view = null");
            TextureView textureView2 = this.textureView;
            if (textureView2 != null) {
                textureView2.setSurfaceTextureListener(null);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("setDisplay():surfaceCallback is null:");
        sb.append(this.surfaceCallback == null);
        MPaasLogger.m2337d(TAG, sb.toString());
        textureView.setSurfaceTextureListener(this.surfaceCallback);
        if (textureView.isAvailable()) {
            this.surfaceTexture = textureView.getSurfaceTexture();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("setDisplay: surfaceTexture is null : ");
            sb2.append(this.surfaceTexture == null);
            MPaasLogger.m2337d(TAG, sb2.toString());
        } else {
            this.surfaceTexture = null;
        }
        this.textureView = textureView;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setDisplay(TextureView textureView, boolean z) {
        MPaasLogger.m2337d(TAG, "setDisplay(): view:" + textureView + ", surfaceTextureSet:" + z);
        if (textureView == null) {
            TextureView textureView2 = this.textureView;
            if (textureView2 != null) {
                textureView2.setSurfaceTextureListener(null);
                return;
            }
            return;
        }
        MPaasLogger.m2337d(TAG, "setDisplay():surfaceCallback:" + this.surfaceCallback);
        textureView.setSurfaceTextureListener(this.surfaceCallback);
        if (!z) {
            boolean zIsAvailable = textureView.isAvailable();
            if (zIsAvailable) {
                this.surfaceTexture = textureView.getSurfaceTexture();
            } else {
                this.surfaceTexture = null;
            }
            MPaasLogger.m2337d(TAG, "setDisplay():texture.isAvailable()" + zIsAvailable + "surfaceTexture is " + this.surfaceTexture);
        }
        this.textureView = textureView;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setDisplay(SurfaceView surfaceView) {
        MPaasLogger.m2337d(TAG, "setDisplay(): view:" + surfaceView);
        if (this.mUseNewSurface) {
            this.mSurfaceView = surfaceView;
            this.mSurfaceHolder = surfaceView.getHolder();
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setDisplayTexture(SurfaceTexture surfaceTexture) {
        if (surfaceTexture == null) {
            return;
        }
        this.surfaceTexture = surfaceTexture;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void cleanup(long j) {
        this.mContext = null;
        this.firstSetup = false;
        this.cameraPreControl = null;
        this.cameraManager = null;
        BQCScanController bQCScanController = this.scanController;
        if (bQCScanController != null) {
            bQCScanController.setResultCallback(null);
            this.scanController.destroy();
            this.scanController = null;
        }
        TextureView textureView = this.textureView;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
            this.textureView = null;
        }
        if (this.mUseNewSurface) {
            this.mSurfaceHolder = null;
            this.mSurfaceView = null;
        }
        this.surfaceTexture = null;
        if (this.mSurfaceView != null) {
            this.mSurfaceView = null;
        }
        MPaasLogger.m2337d(TAG, "cleanUp: surfaceTexture = null, textureView = null");
        this.surfaceAlreadySet = false;
        this.surfaceCallback = null;
        this.cameraOpenSuccess = false;
        this.isPreviewing = false;
        this.isTorchOn = false;
        ScanRecognizedExecutor.close();
        ScanCodeState scanCodeState = this.scanCodeState;
        if (scanCodeState != null) {
            scanCodeState.reset();
        }
        this.cameraFacingType = 0;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void regScanEngine(String str, Class<? extends BQCScanEngine> cls, BQCScanEngine.EngineCallback engineCallback) {
        MPaasLogger.m2337d(TAG, "regScanEngine()");
        BQCScanController bQCScanController = this.scanController;
        if (bQCScanController != null) {
            bQCScanController.regScanEngine(str, cls, engineCallback);
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public boolean setScanType(String str) {
        return setScanType(str, null, null);
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public boolean setScanType(String str, BQCCameraParam.MaEngineType maEngineType) {
        return setScanType(str, maEngineType, null);
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public boolean setScanType(String str, BQCCameraParam.MaEngineType maEngineType, String str2) {
        BQCScanController bQCScanController;
        MPaasLogger.m2337d(TAG, "setScanType(" + str + ", " + maEngineType + ", " + str2 + ")");
        synchronized (this) {
            try {
                if (this.cameraManager == null || (bQCScanController = this.scanController) == null) {
                    return false;
                }
                try {
                    return bQCScanController.setScanType(str, maEngineType, str2);
                } catch (Exception unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0263 A[Catch: all -> 0x026b, TRY_LEAVE, TryCatch #4 {all -> 0x026b, blocks: (B:119:0x0254, B:121:0x0263), top: B:166:0x0254 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    @TargetApi(19)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void startPreview() {
        BQCScanError bQCScanError;
        BQCScanController bQCScanController;
        ScanCodeState scanCodeState;
        CameraManager cameraManager;
        boolean z;
        String str = "";
        this.mStartCameraFrameTimestamp = 0L;
        this.mFrameNum = 0L;
        this.avgFrameDuration = 0L;
        MPaasLogger.m2337d(TAG, "startPreviewing,cameraFacingType= " + this.cameraFacingType);
        CameraManager cameraManager2 = this.cameraManager;
        if (cameraManager2 == null) {
            MPaasLogger.m2338e(TAG, "startPreview(): cameraManager is null");
            return;
        }
        try {
            cameraManager2.setInDebugMode(this.mInDebugMode);
            this.cameraManager.setBqcScanController(this.scanController);
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, "startPreview: cameraManagerControl", e);
        }
        if (this.isPreviewing) {
            MPaasLogger.m2338e(TAG, "startPreview(): camera is previewing");
            return;
        }
        ?? message = 1;
        this.isPreviewing = true;
        this.statisticCamera = 0L;
        this.postcodeScan = System.currentTimeMillis();
        try {
            int iTryToFetchCameraPermissionStatus = ManufacturerPermissionChecker.tryToFetchCameraPermissionStatus();
            if (iTryToFetchCameraPermissionStatus != 0) {
                try {
                    if (iTryToFetchCameraPermissionStatus == 2) {
                        MPaasLogger.m2337d(ManufacturerPermissionChecker.TAG, "detect permission is denied success,permissionDenied_timeout");
                        CameraManager cameraManager3 = this.cameraManager;
                        if (cameraManager3 == null || !cameraManager3.isOpen()) {
                            this.cameraOpenSuccess = false;
                            MPaasLogger.m2338e(TAG, "camera open false");
                        }
                        if (this.cameraOpenSuccess) {
                            return;
                        }
                        this.isPreviewing = false;
                        this.mParameters = null;
                        this.screenResolution = null;
                        this.previewResolution = null;
                        if (this.scanController == null || !this.enableCameraOpenWatcher) {
                            return;
                        }
                        this.scanController.reportError(new BQCScanError(BQCScanError.ErrorType.CameraOpenError, "permissionDenied_timeout"));
                        return;
                    }
                    if (iTryToFetchCameraPermissionStatus == 1) {
                        MPaasLogger.m2337d(ManufacturerPermissionChecker.TAG, "detect permission is denied success,permissionDenied_openError");
                        CameraManager cameraManager4 = this.cameraManager;
                        if (cameraManager4 == null || !cameraManager4.isOpen()) {
                            this.cameraOpenSuccess = false;
                            MPaasLogger.m2338e(TAG, "camera open false");
                        }
                        if (this.cameraOpenSuccess) {
                            return;
                        }
                        this.isPreviewing = false;
                        this.mParameters = null;
                        this.screenResolution = null;
                        this.previewResolution = null;
                        if (this.scanController == null || !this.enableCameraOpenWatcher) {
                            return;
                        }
                        this.scanController.reportError(new BQCScanError(BQCScanError.ErrorType.CameraOpenError, "permissionDenied_openError"));
                        return;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        this.cameraOpenSuccess = false;
                        message = th.getMessage();
                        MPaasLogger.m2338e(TAG, "camera open error");
                        scanCodeState = this.scanCodeState;
                        if (scanCodeState != null) {
                            scanCodeState.setCameraErrorCode(ScanExceptionHandler.getCameraErrorCode(message));
                        }
                        cameraManager = this.cameraManager;
                        if (cameraManager != null || !cameraManager.isOpen()) {
                            this.cameraOpenSuccess = false;
                            MPaasLogger.m2338e(TAG, "camera open false");
                        }
                        if (!this.cameraOpenSuccess) {
                            return;
                        }
                        this.isPreviewing = false;
                        this.mParameters = null;
                        this.screenResolution = null;
                        this.previewResolution = null;
                        if (this.scanController == null || !this.enableCameraOpenWatcher) {
                            return;
                        }
                        bQCScanController = this.scanController;
                        BQCScanError.ErrorType errorType = BQCScanError.ErrorType.CameraOpenError;
                        ?? r0 = str;
                        if (message != 0) {
                            r0 = message;
                        }
                        bQCScanError = new BQCScanError(errorType, r0);
                    } catch (Throwable th2) {
                        CameraManager cameraManager5 = this.cameraManager;
                        if (cameraManager5 == null || !cameraManager5.isOpen()) {
                            this.cameraOpenSuccess = false;
                            MPaasLogger.m2338e(TAG, "camera open false");
                        }
                        if (!this.cameraOpenSuccess) {
                            this.isPreviewing = false;
                            this.mParameters = null;
                            this.screenResolution = null;
                            this.previewResolution = null;
                            if (this.scanController != null && this.enableCameraOpenWatcher) {
                                BQCScanController bQCScanController2 = this.scanController;
                                BQCScanError.ErrorType errorType2 = BQCScanError.ErrorType.CameraOpenError;
                                ?? r02 = str;
                                if (message != 0) {
                                    r02 = message;
                                }
                                bQCScanController2.reportError(new BQCScanError(errorType2, r02));
                            }
                        }
                        throw th2;
                    }
                }
            }
            BQCScanController bQCScanController3 = this.scanController;
            if (bQCScanController3 != null) {
                bQCScanController3.reportPreOpenCamera();
            }
            if (this.retryNum <= 0) {
                this.cameraManager.openDriver(this.cameraFacingType);
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int i = this.retryNum;
                String message2 = "";
                while (i > 0) {
                    try {
                        MPaasLogger.m2337d(TAG, "retry open camera Num:#" + ((this.retryNum - i) + 1));
                        this.cameraManager.openDriver(this.cameraFacingType);
                        z = false;
                    } catch (Exception e2) {
                        message2 = e2.getMessage();
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (Throwable th3) {
                        MPaasLogger.m2338e(TAG, "retry sleep error:" + th3.getMessage());
                    }
                    i--;
                }
                if (i <= 0) {
                    MPaasLogger.m2337d(TAG, "retry end and finally failed, throws Exception");
                    WalletBury.addWalletBury("recordOpenCameraRetryInfo", new Class[]{Boolean.TYPE, Integer.TYPE}, new Object[]{Boolean.FALSE, Integer.valueOf(this.retryNum)});
                    throw new RuntimeException(message2);
                }
                WalletBury.addWalletBury("recordOpenCameraRetryInfo", new Class[]{Boolean.TYPE, Integer.TYPE, Long.TYPE}, new Object[]{Boolean.TRUE, Integer.valueOf(this.retryNum - i), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)});
            }
            BQCScanController bQCScanController4 = this.scanController;
            if (bQCScanController4 != null) {
                bQCScanController4.setCameraValid(true);
                this.scanController.reportCameraOpened();
            }
            if (!this.mUseCameraparamsCache) {
                this.cameraManager.resetCurCameraParameters();
                MPaasLogger.m2337d(TAG, "resetCurCameraParameters");
            }
            this.cameraManager.setPreviewParameters();
            setPreviewCallback();
            this.cameraOpenSuccess = true;
            this.mParameters = this.cameraManager.getCameraParameters();
            this.screenResolution = this.cameraManager.getScreenResolution();
            this.previewResolution = this.cameraManager.getPreviewResolution();
            MPaasLogger.m2337d(TAG, "setPreviewParameters: surfaceTexture is : " + this.surfaceTexture);
            this.scanController.setmCurParameters(this.mParameters);
            if (this.mUseNewSurface) {
                if (this.mSurfaceHolder != null) {
                    onSurfaceAvailable();
                }
            } else if (this.surfaceTexture != null) {
                onSurfaceAvailable();
            }
            if (this.enableCameraOpenWatcher && !this.mUseNewSurface) {
                final int i2 = this.firstSetup ? 20 : 10;
                new Thread(new Runnable() { // from class: com.alipay.mobile.bqcscanservice.impl.MPaasScanServiceImpl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        long j = MPaasScanServiceImpl.this.postcodeScan;
                        int i3 = 0;
                        do {
                            try {
                                TimeUnit.SECONDS.sleep(2L);
                                i3 += 2;
                            } catch (Exception e3) {
                                MPaasLogger.m2339e(MPaasScanServiceImpl.TAG, e3.getMessage(), e3);
                            }
                        } while (i3 < i2);
                        if (!MPaasScanServiceImpl.this.enableCameraOpenWatcher) {
                            MPaasLogger.m2337d(MPaasScanServiceImpl.TAG, "enableCameraOpenWatcher is false, not check camera open status");
                            return;
                        }
                        MPaasLogger.m2337d(MPaasScanServiceImpl.TAG, "The Postcode is " + MPaasScanServiceImpl.this.postcodeScan + ", the bqcCode is " + j + ", the statisticCamera is " + MPaasScanServiceImpl.this.statisticCamera);
                        if (j == MPaasScanServiceImpl.this.postcodeScan && MPaasScanServiceImpl.this.statisticCamera == 0 && MPaasScanServiceImpl.this.scanController != null) {
                            MPaasScanServiceImpl.this.scanController.reportError(new BQCScanError(BQCScanError.ErrorType.CameraOpenError, "preview_error"));
                        }
                    }
                }).start();
            }
            CameraManager cameraManager6 = this.cameraManager;
            if (cameraManager6 == null || !cameraManager6.isOpen()) {
                this.cameraOpenSuccess = false;
                MPaasLogger.m2338e(TAG, "camera open false");
            }
        } catch (Throwable th4) {
            th = th4;
            message = 0;
            this.cameraOpenSuccess = false;
            message = th.getMessage();
            MPaasLogger.m2338e(TAG, "camera open error");
            scanCodeState = this.scanCodeState;
            if (scanCodeState != null) {
            }
            cameraManager = this.cameraManager;
            if (cameraManager != null) {
                this.cameraOpenSuccess = false;
                MPaasLogger.m2338e(TAG, "camera open false");
                if (!this.cameraOpenSuccess) {
                }
            }
            bQCScanController.reportError(bQCScanError);
        }
        if (this.cameraOpenSuccess) {
            return;
        }
        this.isPreviewing = false;
        this.mParameters = null;
        this.screenResolution = null;
        this.previewResolution = null;
        if (this.scanController == null || !this.enableCameraOpenWatcher) {
            return;
        }
        bQCScanController = this.scanController;
        bQCScanError = new BQCScanError(BQCScanError.ErrorType.CameraOpenError, "");
        bQCScanController.reportError(bQCScanError);
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void stopPreview() {
        synchronized (this) {
            try {
                this.postcodeScan = 0L;
                BQCScanController bQCScanController = this.scanController;
                if (bQCScanController != null) {
                    bQCScanController.setScanEnable(false);
                    this.scanController.setCameraValid(false);
                    ScanCodeState scanCodeState = this.scanCodeState;
                    if (scanCodeState != null) {
                        scanCodeState.setRecognizeFailed(this.scanController.getScanResultMonitor());
                    }
                }
                CameraManager cameraManager = this.cameraManager;
                if (cameraManager != null) {
                    this.mUploadCameraParameters = cameraManager.getCameraParameters();
                    try {
                        this.cameraManager.setBqcScanController(null);
                        if (this.mPreStopTextureView) {
                            MPaasLogger.m2337d(TAG, "先关闭TextureView");
                            if (!this.mUseNewSurface) {
                                this.cameraManager.setPreviewTextureNull();
                            } else {
                                this.cameraManager.setPreviewDisplayNull();
                            }
                        }
                        this.cameraManager.requestPreviewFrameWithBuffer(null);
                        this.cameraManager.stopPreview();
                        this.surfaceAlreadySet = false;
                        if (!this.mUseNewSurface) {
                            this.surfaceTexture = null;
                            this.textureView = null;
                        } else {
                            this.mSurfaceHolder = null;
                            this.mSurfaceView = null;
                        }
                        MPaasLogger.m2337d(TAG, "stopPreview(), surfaceTexture = null; textureView=null");
                        this.cameraManager.closeDriver();
                    } catch (Throwable th) {
                        MPaasLogger.m2338e(TAG, "camera stopPreview error: " + th.getMessage());
                    }
                }
                this.cameraOpenSuccess = false;
                this.isPreviewing = false;
                this.isTorchOn = false;
                this.statisticCamera = 0L;
                ScanCodeState scanCodeState2 = this.scanCodeState;
                if (scanCodeState2 != null) {
                    WalletBury.addWalletBury("recordScanDiagnose", new Class[]{ScanCodeState.class}, new Object[]{scanCodeState2});
                    this.scanCodeState.reset();
                }
                BQCScanController bQCScanController2 = this.scanController;
                if (bQCScanController2 != null) {
                    bQCScanController2.reportCameraClosed();
                    this.scanController.destroy();
                }
                if (this.mStartCameraFrameTimestamp != 0 && this.mFrameNum != 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mStartCameraFrameTimestamp;
                    this.avgFrameDuration = jElapsedRealtime / this.mFrameNum;
                    MPaasLogger.m2337d(TAG, "The Camera FrameRate: mFrameNum = " + this.mFrameNum + ", duration = " + jElapsedRealtime + ", frame(ms)=" + this.avgFrameDuration);
                    WalletBury.addWalletBury("recordCameraFrameRate", new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf((int) this.avgFrameDuration)});
                } else {
                    MPaasLogger.m2337d(TAG, "Cannot get the Camera Frame Rate");
                    this.avgFrameDuration = 0L;
                }
                this.mStartCameraFrameTimestamp = 0L;
                this.mFrameNum = 0L;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public boolean isPreviewing() {
        throw new UnsupportedOperationException("Do not use this");
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setScanEnable(boolean z) {
        BQCScanController bQCScanController;
        try {
            MPaasLogger.m2337d(TAG, "setScanEnable(enable=" + z + ", cameraManager=" + this.cameraManager + ", scanController=" + this.scanController);
            if (this.cameraManager == null || (bQCScanController = this.scanController) == null) {
                return;
            }
            bQCScanController.setScanEnable(z);
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public boolean isScanEnable() {
        try {
            BQCScanController bQCScanController = this.scanController;
            if (bQCScanController != null) {
                return bQCScanController.isScanEnable();
            }
            return false;
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "isScanEnable()" + e.getMessage());
            return false;
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void release() {
        this.mPreviewViewSize = null;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setScanRegion(Rect rect) {
        setScanRegion(rect, this.mPreviewViewSize);
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setScanRegion(Rect rect, Point point) {
        BQCScanController bQCScanController;
        try {
            this.mPreviewViewSize = point;
            if (this.cameraManager == null || (bQCScanController = this.scanController) == null) {
                return;
            }
            bQCScanController.setScanRegion(rect);
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "setScanRegion()" + e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setTorch(boolean z) {
        CameraManager cameraManager = this.cameraManager;
        if (cameraManager == null || !cameraManager.isOpen()) {
            return;
        }
        this.cameraManager.setTorch(z);
        this.isTorchOn = z;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public boolean isTorchOn() {
        return this.isTorchOn;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public int getCurrentZoom() {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager == null || !cameraManager.isOpen()) {
                return -1;
            }
            return this.cameraManager.getZoomParameter();
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "getCurrentZoom: " + e.getMessage());
            return -1;
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setZoom(int i) {
        CameraManager cameraManager = this.cameraManager;
        if (cameraManager == null || !cameraManager.isOpen()) {
            return;
        }
        try {
            this.cameraManager.setZoomParameter(i);
            setEngineExtInfo(Constants.EXT_INFO_KEY_ZOOM, Float.valueOf(this.cameraManager.getZoomFactor()));
        } catch (Exception unused) {
            MPaasLogger.m2338e(TAG, "setZoom exception");
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public int getMaxZoom() {
        CameraManager cameraManager = this.cameraManager;
        if (cameraManager != null && cameraManager.isOpen()) {
            try {
                return this.cameraManager.getMaxZoom();
            } catch (Exception unused) {
                MPaasLogger.m2338e(TAG, "getMaxZoom exception");
            }
        }
        return -1;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setCameraParam(String str, Object obj) {
        String[] strArrSplit;
        CameraManager cameraManager;
        CameraManager cameraManager2;
        CameraManager cameraManager3;
        CameraManager cameraManager4;
        CameraManager cameraManager5;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (!this.mInDebugMode && str.equalsIgnoreCase(BQCCameraParam.ConfigParam.KEY_MERGE_CAMERA_PARAM)) {
                if (obj == null || !(obj instanceof String) || (strArrSplit = ((String) obj).split(SymbolExpUtil.SYMBOL_COMMA)) == null) {
                    return;
                }
                if (strArrSplit.length >= 1) {
                    FpsWhiteList.refreshCurrentDeviceInList(strArrSplit[0]);
                }
                if (strArrSplit.length >= 4) {
                    CameraConfigurationUtils.reducePreviewSize(strArrSplit[3]);
                }
                if (strArrSplit.length >= 6) {
                    CameraConfigurationUtils.setPreviewOptimize(strArrSplit[5]);
                }
                CameraManager cameraManager6 = this.cameraManager;
                if (cameraManager6 != null) {
                    if (strArrSplit.length >= 3) {
                        cameraManager6.setAutoFocusDelayTime(strArrSplit[2]);
                    }
                    if (strArrSplit.length >= 5 && (cameraManager5 = this.cameraManager) != null) {
                        cameraManager5.setSupportFocusArea(BQCCameraParam.VALUE_YES.equalsIgnoreCase(strArrSplit[4]));
                    }
                    if (strArrSplit.length >= 7 && (cameraManager4 = this.cameraManager) != null) {
                        cameraManager4.setConfigSupportMeteringArea(BQCCameraParam.VALUE_YES.equalsIgnoreCase(strArrSplit[6]));
                    }
                    if (strArrSplit.length >= 8 && (cameraManager3 = this.cameraManager) != null) {
                        cameraManager3.setConfigFocusMode(strArrSplit[7]);
                    }
                    if (strArrSplit.length >= 9 && (cameraManager2 = this.cameraManager) != null) {
                        cameraManager2.setConfigFocusRadius(strArrSplit[8]);
                    }
                    if (strArrSplit.length >= 10 && (cameraManager = this.cameraManager) != null) {
                        cameraManager.setConfigSupportExposure(BQCCameraParam.VALUE_YES.equalsIgnoreCase(strArrSplit[9]));
                    }
                }
                if (strArrSplit.length >= 11) {
                    this.mPreStopTextureView = BQCCameraParam.VALUE_YES.equalsIgnoreCase(strArrSplit[10]);
                }
                if (strArrSplit.length >= 12 && BQCCameraParam.VALUE_YES.equalsIgnoreCase(strArrSplit[11])) {
                    this.mUseCameraparamsCache = true;
                    MPaasLogger.m2337d(TAG, "mUseCameraParamsCache is true");
                }
                if (strArrSplit.length >= 13) {
                    boolean zEqualsIgnoreCase = BQCCameraParam.VALUE_YES.equalsIgnoreCase(strArrSplit[12]);
                    CameraManager cameraManager7 = this.cameraManager;
                    if (cameraManager7 != null) {
                        cameraManager7.setNeedCancelAutoFocus(zEqualsIgnoreCase);
                        return;
                    }
                    return;
                }
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_SUPPORT_FRAME_CALLBACK) && (obj instanceof String)) {
                BQCScanController bQCScanController = this.scanController;
                if (bQCScanController != null) {
                    bQCScanController.setSupportFrameCallback(TextUtils.equals(BQCCameraParam.VALUE_YES, (String) obj));
                    return;
                }
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_CAMERA_PERMISSION_DETECT) && (obj instanceof String)) {
                ManufacturerPermissionChecker.setCheckerSwitcher(BQCCameraParam.VALUE_YES.equalsIgnoreCase((String) obj));
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_STOP_CANCEL_FOCUS) && (obj instanceof String)) {
                CameraManager cameraManager8 = this.cameraManager;
                if (cameraManager8 != null) {
                    cameraManager8.setStopCancelFocus(BQCCameraParam.VALUE_YES.equalsIgnoreCase((String) obj));
                    return;
                }
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_OPEN_CAMERA_FAULT_TOLERANT) && (obj instanceof String)) {
                OpenCameraInterface.setEnableCameraDefaultTolerant(BQCCameraParam.VALUE_YES.equalsIgnoreCase((String) obj));
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_CAMERA_ID_BACKUP) && (obj instanceof String)) {
                OpenCameraInterface.setCameraIdBackup((String) obj);
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_DYNAMICAL_PREVIEWSIZE) && (obj instanceof String)) {
                CameraConfigurationUtils.setEnableDynamicPreviewSize((String) obj);
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_MIN_PREVIEW) && (obj instanceof String)) {
                CameraConfigurationUtils.setPreviewSize(null, (String) obj);
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_MAX_PREVIEW) && (obj instanceof String)) {
                CameraConfigurationUtils.setPreviewSize((String) obj, null);
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_SUPPORT_PICTURE_SIZE) && (obj instanceof String)) {
                CameraManager cameraManager9 = this.cameraManager;
                if (cameraManager9 != null) {
                    cameraManager9.setSupportPictureSize(BQCCameraParam.VALUE_YES.equalsIgnoreCase((String) obj));
                    return;
                }
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_ENABLE_COMPATIBLE) && (obj instanceof String)) {
                CompatibleManager.setEnable(BQCCameraParam.VALUE_YES.equalsIgnoreCase((String) obj));
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_NEW_FOCUS_CONFIG) && (obj instanceof String)) {
                FocusWhiteList.useNewFocusWhiteList = BQCCameraParam.VALUE_YES.equalsIgnoreCase((String) obj);
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.LOCAL_MAX_PICTURE_VALID) && (obj instanceof String)) {
                FocusWhiteList.maxPictureSizeValid = BQCCameraParam.VALUE_YES.equalsIgnoreCase((String) obj);
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_CAMERA_FINGERPRINT) && (obj instanceof String)) {
                FocusWhiteList.updateDeviceFingerPrint((String) obj);
                return;
            }
            if (TextUtils.equals(str, ScanPerformanceConfig.DownGrade.KEY_DOWN_GRADE_PREVIEW_SIZE) && (obj instanceof String)) {
                CameraConfigurationUtils.setForceChooseLessPreviewPixels((String) obj);
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_OPEN_CAMERA_RETRY_TIME) && (obj instanceof String)) {
                try {
                    this.retryNum = Integer.parseInt((String) obj);
                } catch (Exception unused) {
                    this.retryNum = 0;
                }
                MPaasLogger.m2337d(TAG, "retryNum =" + this.retryNum);
                return;
            }
            if (TextUtils.equals(str, BQCCameraParam.ConfigParam.KEY_PREVIEW_SIZE_AB_TEST_RULE) && (obj instanceof String)) {
                CameraConfigurationUtils.setPreviewSizeRule((String) obj);
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "setCameraParam: " + e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public Object getCameraParam(String str) {
        CameraManager cameraManager;
        if (TextUtils.equals(str, BQCCameraParam.CameraPropertyParam.PREVIEW_HEIGHT)) {
            CameraManager cameraManager2 = this.cameraManager;
            if (cameraManager2 != null) {
                try {
                    return Integer.valueOf(cameraManager2.getPreviewHeight());
                } catch (Exception unused) {
                }
            }
            return -1;
        }
        if (TextUtils.equals(str, BQCCameraParam.CameraPropertyParam.PREVIEW_WIDTH)) {
            CameraManager cameraManager3 = this.cameraManager;
            if (cameraManager3 != null) {
                try {
                    return Integer.valueOf(cameraManager3.getPreviewWidth());
                } catch (Exception unused2) {
                }
            }
            return -1;
        }
        if (TextUtils.equals(str, BQCCameraParam.CameraPropertyParam.MAX_EXPOSURE_INDEX)) {
            CameraManager cameraManager4 = this.cameraManager;
            if (cameraManager4 != null) {
                try {
                    return cameraManager4.getMaxExposureIndex();
                } catch (Exception unused3) {
                    return null;
                }
            }
        } else if (TextUtils.equals(str, BQCCameraParam.CameraPropertyParam.MIN_EXPOSURE_INDEX)) {
            CameraManager cameraManager5 = this.cameraManager;
            if (cameraManager5 != null) {
                try {
                    return cameraManager5.getMinExposureIndex();
                } catch (Exception unused4) {
                    return null;
                }
            }
        } else if (TextUtils.equals(str, BQCCameraParam.CameraPropertyParam.BACK_CAMERA_INDEX)) {
            CameraManager cameraManager6 = this.cameraManager;
            if (cameraManager6 != null) {
                try {
                    return Integer.valueOf(cameraManager6.getBackCameraIndex());
                } catch (Exception unused5) {
                    return null;
                }
            }
        } else if (TextUtils.equals(str, BQCCameraParam.CameraPropertyParam.MAX_PICUTRE_SIZE_VALID) && (cameraManager = this.cameraManager) != null) {
            try {
                return Boolean.valueOf(cameraManager.getMaxPictureSizeValid());
            } catch (Exception unused6) {
            }
        }
        return null;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public Camera getCamera() {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                return cameraManager.getCamera();
            }
            return null;
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "getCamera(): " + e.getMessage());
            return null;
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void onSurfaceAvailable() {
        SurfaceView surfaceView;
        if (!this.mUseNewSurface) {
            StringBuilder sb = new StringBuilder();
            sb.append("onSurfaceAvailable:surfaceTexture:");
            sb.append(this.surfaceTexture == null);
            sb.append(", is surfaceAvailable ");
            sb.append(this.surfaceTexture);
            sb.append(", surfaceAlreadySet:");
            sb.append(this.surfaceAlreadySet);
            MPaasLogger.m2337d(TAG, sb.toString());
            if (this.surfaceTexture == null || this.surfaceAlreadySet || this.cameraManager == null || !this.cameraOpenSuccess) {
                return;
            }
            MPaasLogger.m2337d(TAG, "Start to set preview surface");
            this.surfaceAlreadySet = true;
            try {
                BQCScanController bQCScanController = this.scanController;
                if (bQCScanController != null) {
                    bQCScanController.reportStartingPreview();
                    this.scanController.setFistFrameTimestamp(System.currentTimeMillis());
                }
                this.cameraManager.setPreviewTexture(this.surfaceTexture);
                try {
                    this.cameraManager.startPreview();
                } catch (Exception e) {
                    MPaasLogger.m2338e(TAG, "start Preview error: " + e.getMessage());
                    BQCScanController bQCScanController2 = this.scanController;
                    if (bQCScanController2 != null) {
                        bQCScanController2.reportError(new BQCScanError(BQCScanError.ErrorType.CameraPreviewError, "startPreview_error"));
                    }
                }
                BQCScanController bQCScanController3 = this.scanController;
                if (bQCScanController3 != null) {
                    bQCScanController3.reportCameraReady();
                    return;
                }
                return;
            } catch (Exception e2) {
                MPaasLogger.m2338e(TAG, "Set Preview Exception : " + e2.getMessage());
                ScanCodeState scanCodeState = this.scanCodeState;
                if (scanCodeState != null) {
                    scanCodeState.setPreviewFailed(ScanExceptionHandler.getPreviewErrorCode(ScanExceptionHandler.PREVIEW_START_CAMERA));
                    return;
                }
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onSurfaceAvailable:surfaceHolder is null:");
        sb2.append(this.mSurfaceHolder == null);
        sb2.append("surfaceAlreadySet: ");
        sb2.append(this.surfaceAlreadySet);
        MPaasLogger.m2337d(TAG, sb2.toString());
        if ((this.mSurfaceHolder == null && ((surfaceView = this.mSurfaceView) == null || surfaceView.getHolder().getSurface() == null || !this.mSurfaceView.getHolder().getSurface().isValid())) || this.surfaceAlreadySet || this.cameraManager == null || !this.cameraOpenSuccess) {
            return;
        }
        MPaasLogger.m2337d(TAG, "Start to set preview surface");
        this.surfaceAlreadySet = true;
        try {
            BQCScanController bQCScanController4 = this.scanController;
            if (bQCScanController4 != null) {
                bQCScanController4.reportStartingPreview();
                this.scanController.setFistFrameTimestamp(System.currentTimeMillis());
            }
            this.cameraManager.setPreviewTexture(this.mSurfaceHolder);
            try {
                this.cameraManager.startPreview();
            } catch (Exception e3) {
                MPaasLogger.m2338e(TAG, "start Preview error: " + e3.getMessage());
                BQCScanController bQCScanController5 = this.scanController;
                if (bQCScanController5 != null) {
                    bQCScanController5.reportError(new BQCScanError(BQCScanError.ErrorType.CameraPreviewError, "startPreview_error"));
                }
            }
            BQCScanController bQCScanController6 = this.scanController;
            if (bQCScanController6 != null) {
                bQCScanController6.reportCameraReady();
            }
        } catch (Exception e4) {
            MPaasLogger.m2338e(TAG, "Set Preview Exception : " + e4.getMessage());
            ScanCodeState scanCodeState2 = this.scanCodeState;
            if (scanCodeState2 != null) {
                scanCodeState2.setPreviewFailed(ScanExceptionHandler.getPreviewErrorCode(ScanExceptionHandler.PREVIEW_START_CAMERA));
            }
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setEngineParameters(Map<String, Object> map) {
        try {
            this.mEngineParameters = map;
            BQCScanController bQCScanController = this.scanController;
            if (bQCScanController != null) {
                bQCScanController.setEngineParams(map);
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "setEngineParameters: " + e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public CameraHandler getCameraHandler() {
        return this.cameraHandler;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public int getCameraDisplayOrientation() {
        CameraManager cameraManager = this.cameraManager;
        if (cameraManager != null) {
            try {
                return cameraManager.getCameraDisplayOrientation();
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setPreviewCallback() {
        MPaasLogger.m2337d(TAG, "setPreviewCallback()");
        CameraManager cameraManager = this.cameraManager;
        if (cameraManager == null || cameraManager.getCamera() == null) {
            return;
        }
        int previewWidth = this.cameraManager.getPreviewWidth();
        int previewHeight = this.cameraManager.getPreviewHeight();
        int pictureFormat = this.cameraManager.getPictureFormat();
        if (previewWidth == -1 || previewHeight == -1 || pictureFormat == -1) {
            return;
        }
        try {
            int bitsPerPixel = ((previewWidth * previewHeight) * ImageFormat.getBitsPerPixel(pictureFormat)) / 8;
            byte[] bArr = new byte[bitsPerPixel];
            this.cameraManager.getCamera().addCallbackBuffer(bArr);
            this.scanController.setCameraBuffers(bArr, this.scanController.getDoubleBufferEnable() ? new byte[bitsPerPixel] : null);
            MPaasLogger.m2337d(TAG, "requestPreviewFrameWithBuffer");
            this.cameraManager.requestPreviewFrameWithBuffer(this.scanController);
        } catch (Throwable th) {
            MPaasLogger.m2338e(TAG, "setPreviewCallback error: " + th.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void reconnectCamera() {
        if (this.surfaceTexture != null) {
            Camera camera = getCamera();
            if (this.cameraManager == null || camera == null) {
                return;
            }
            MPaasLogger.m2337d(TAG, "reconnectCamera");
            try {
                this.cameraManager.setPreviewTexture(this.surfaceTexture);
                setPreviewCallback();
                camera.startPreview();
            } catch (Exception e) {
                MPaasLogger.m2337d(TAG, "reconnectCamera Exception : " + e.getMessage());
                ScanCodeState scanCodeState = this.scanCodeState;
                if (scanCodeState != null) {
                    scanCodeState.setPreviewFailed(ScanExceptionHandler.getPreviewErrorCode(ScanExceptionHandler.PREVIEW_RECONNECT_CAMERA));
                }
            }
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void refocus() {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                cameraManager.refocus();
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "refocus: " + e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void stopAutoFocus() {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                cameraManager.stopAutoFocus();
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "stopAutoFocus: " + e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void enableCameraOpenWatcher(boolean z) {
        MPaasLogger.m2337d(TAG, "enableCameraOpenWatcher: enabled=" + z);
        this.enableCameraOpenWatcher = z;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void useViewFrameToRecognize(Bitmap bitmap) {
        BQCScanController bQCScanController = this.scanController;
        if (bQCScanController != null) {
            bQCScanController.useViewFrameToRecognize(bitmap);
        }
    }

    public class BQCSurfaceCallback implements TextureView.SurfaceTextureListener {
        private BQCSurfaceCallback() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            MPaasLogger.m2337d(MPaasScanServiceImpl.TAG, "BQCSurfaceCallback:onSurfaceTextureAvailable(): surface: " + surfaceTexture + ", width: " + i + ", height: " + i2);
            try {
                MPaasScanServiceImpl.this.surfaceTexture = surfaceTexture;
                if (MPaasScanServiceImpl.this.scanController != null) {
                    MPaasScanServiceImpl.this.scanController.reportSurfaceViewAvailable();
                }
            } catch (Exception e) {
                MPaasLogger.m2338e(MPaasScanServiceImpl.TAG, "onSurfaceTextureAvailable: " + e.getMessage());
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            MPaasLogger.m2337d(MPaasScanServiceImpl.TAG, "onSurfaceTextureSizeChanged: " + MPaasScanServiceImpl.this.surfaceTexture);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            MPaasLogger.m2337d(MPaasScanServiceImpl.TAG, "onSurfaceTextureDestroyed: " + surfaceTexture);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            if (MPaasScanServiceImpl.this.mFrameNum == 0) {
                MPaasScanServiceImpl.this.mStartCameraFrameTimestamp = SystemClock.elapsedRealtime();
                try {
                    if (MPaasScanServiceImpl.this.scanController != null) {
                        MPaasScanServiceImpl.this.scanController.reportSurfaceTextureUpdated();
                    }
                } catch (Exception e) {
                    MPaasLogger.m2338e(MPaasScanServiceImpl.TAG, "onSurfaceTextureUpdated: " + e.getMessage());
                }
            }
            MPaasScanServiceImpl.access$608(MPaasScanServiceImpl.this);
            MPaasScanServiceImpl.this.statisticCamera += 10;
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setServiceParameters(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String str = map.get(BQCCameraParam.ServicePropertyParam.USE_NEW_SCAN_EXECUTOR);
        if (str != null) {
            if (TextUtils.equals(str, BQCCameraParam.VALUE_YES)) {
                ScanRecognizedExecutor.sUseNewExecutor = true;
            } else {
                ScanRecognizedExecutor.sUseNewExecutor = false;
            }
        }
        String str2 = map.get(BQCCameraParam.ServicePropertyParam.SERVICE_OPERATION_CONFIG);
        MPaasLogger.m2337d(TAG, "service_operation_configs: " + str2);
        if (str2 != null) {
            byte[] bytes = str2.getBytes();
            if (str2.length() >= 1 && bytes[0] == 49) {
                this.mSyncScanRecognize = true;
            } else {
                this.mSyncScanRecognize = false;
            }
            if (str2.length() >= 2 && bytes[1] == 49) {
                BQCScanController.gcFirstFrame = true;
            } else {
                BQCScanController.gcFirstFrame = false;
            }
            if (str2.length() >= 4 && bytes[3] == 49) {
                CameraHandler.mConsiderContext = true;
            } else {
                CameraHandler.mConsiderContext = false;
            }
        } else {
            this.mSyncScanRecognize = false;
            BQCScanController.gcFirstFrame = false;
            CameraHandler.mConsiderContext = false;
        }
        if (BQCCameraParam.VALUE_YES.equalsIgnoreCase(map.get("debug"))) {
            this.mInDebugMode = true;
        } else {
            this.mInDebugMode = false;
        }
        String str3 = map.get(BQCCameraParam.ServicePropertyParam.USE_NEW_SURFACE);
        if (str3 != null) {
            if (TextUtils.equals(str3, BQCCameraParam.VALUE_YES)) {
                this.mUseNewSurface = true;
            } else {
                this.mUseNewSurface = false;
            }
        }
        String str4 = map.get(BQCCameraParam.ServicePropertyParam.CAMERA_FRAME_DELAY);
        if (TextUtils.isEmpty(str4)) {
            BQCScanController.cameraFrameDelay = 0;
        } else {
            try {
                BQCScanController.cameraFrameDelay = Integer.parseInt(str4);
            } catch (Exception unused) {
                BQCScanController.cameraFrameDelay = 0;
                MPaasLogger.m2337d(TAG, "exception occurred on getValue(camera_frame_delay)" + str4);
            }
        }
        if (BQCCameraParam.VALUE_YES.equalsIgnoreCase(map.get(BQCCameraParam.ServicePropertyParam.SERVICE_STATISTICS_CAMERA))) {
            CameraManager.sStatisticsCameraInfo = true;
        } else {
            CameraManager.sStatisticsCameraInfo = false;
        }
        DeviceMemoryUtils.needMemoryStatistics = BQCCameraParam.VALUE_YES.equalsIgnoreCase(map.get(DeviceMemoryUtils.KEY_MEMORY_STATISTICS));
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public long[] getRecognizeResult() {
        try {
            BQCScanController bQCScanController = this.scanController;
            if (bQCScanController != null) {
                return bQCScanController.getRecognizeResult();
            }
            return null;
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, "getRecognizeResult()", e);
            return null;
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public Map<String, String> getSpecEngineExtInfo(String str) {
        try {
            BQCScanController bQCScanController = this.scanController;
            if (bQCScanController != null) {
                return bQCScanController.getSpecEngineExtInfo(str);
            }
            return null;
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "getSpecEngineExtInfo: " + e.getMessage());
            return null;
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setEngineExtInfo(String str, Object obj) {
        try {
            BQCScanController bQCScanController = this.scanController;
            if (bQCScanController != null) {
                bQCScanController.setEngineExtInfo(str, obj);
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "setSpecEngineExtInfo: " + e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public Map<String, String> getEngineRunningInfo(String str) {
        try {
            BQCScanController bQCScanController = this.scanController;
            if (bQCScanController != null) {
                return bQCScanController.getEngineRunningInfo(str);
            }
            return null;
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "getSpecEngineExtInfo: " + e.getMessage());
            return null;
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void sendOperationCameraInstructions(BQCCameraParam.CameraOperationInstruction cameraOperationInstruction, String str, String str2) {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                cameraManager.sendOperationCameraInstructions(cameraOperationInstruction, str, str2);
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "sendOperationCameraInstructions: " + e);
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setFocusPosition(int i, int i2) {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                cameraManager.setFocusPosition(i, i2);
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "setFocusPosition: " + e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setFocusArea(Rect rect) {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                cameraManager.setFocusRegion(rect);
            }
            CameraManager cameraManager2 = this.cameraManager;
            if (cameraManager2 != null) {
                cameraManager2.setMeteringRegion(rect);
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "setFocusArea: " + e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void setExposureState(int i) {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                cameraManager.setExposureState(i);
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "setExposureState: " + e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void adjustExposureState(int i) {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                cameraManager.adjustExposureState(i);
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "adjustExposureState: " + e.getMessage());
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public boolean getCurrentWhetherUseManualFocus() {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                return cameraManager.getCanInvokeManualFocus();
            }
            return false;
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, "getCurrentWhetherUseManualFocus", e);
            return false;
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public void processWhetherStopMaRecognize(boolean z, Runnable runnable) {
        if (this.scanController != null) {
            MPaasLogger.m2337d(TAG, "ScanNetworkChangeMonitor processWhetherStopMaRecognize stopRecognize=" + z);
            this.scanController.processWhetherStopMaRecognize(z, runnable);
            return;
        }
        MPaasLogger.m2337d(TAG, "ScanNetworkChangeMonitor processWhetherStopMaRecognize error,scanController=null");
    }

    @Override // com.alipay.mobile.bqcscanservice.MPaasScanService
    public String getCurCameraVitalParameters() {
        Rect rect;
        Rect rect2;
        if (this.mUploadCameraParameters != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("focusMode", this.mUploadCameraParameters.getFocusMode());
                List<Camera.Area> focusAreas = this.mUploadCameraParameters.getFocusAreas();
                if (focusAreas != null && focusAreas.size() > 0 && (rect2 = focusAreas.get(0).rect) != null) {
                    jSONObject.put("focusArea", "[" + rect2.left + ", " + rect2.top + ", " + rect2.right + ", " + rect2.bottom + "]");
                }
                List<Camera.Area> meteringAreas = this.mUploadCameraParameters.getMeteringAreas();
                if (meteringAreas != null && meteringAreas.size() > 0 && (rect = meteringAreas.get(0).rect) != null) {
                    jSONObject.put("meteringArea", "[" + rect.left + ", " + rect.top + ", " + rect.right + ", " + rect.bottom + "]");
                }
                Camera.Size previewSize = this.mUploadCameraParameters.getPreviewSize();
                if (previewSize != null) {
                    jSONObject.put("previewSize", "" + previewSize.width + AtomString.ATOM__star_ + previewSize.height);
                }
                Camera.Size pictureSize = this.mUploadCameraParameters.getPictureSize();
                if (pictureSize != null) {
                    jSONObject.put("pictureSize", "" + pictureSize.width + AtomString.ATOM__star_ + pictureSize.height);
                }
                long j = this.avgFrameDuration;
                if (j > 0) {
                    jSONObject.put("inFrameRate", String.valueOf((int) (1000 / j)));
                }
                jSONObject.put("zsl", CompatibleManager.sOpenZsl ? BQCCameraParam.VALUE_YES : BQCCameraParam.VALUE_NO);
                jSONObject.put("paramDetail", this.mUploadCameraParameters.flatten());
                return jSONObject.toString();
            } catch (Exception e) {
                MPaasLogger.m2338e(TAG, "getCurCameraVitalParameters:" + e.getMessage());
                return null;
            }
        }
        MPaasLogger.m2338e(TAG, "getCurCameraVitalParameters: this.parameters=null");
        return null;
    }
}
