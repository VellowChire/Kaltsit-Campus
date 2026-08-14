package com.alipay.mobile.bqcscanservice;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.TextureView;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.BQCScanEngine;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface MPaasScanService {
    void adjustExposureState(int i);

    void changeCameraFeature(BQCCameraParam.CameraConfigType cameraConfigType, Object... objArr);

    boolean checkEngineRegister(String str);

    void cleanup(long j);

    void enableCameraOpenWatcher(boolean z);

    Camera getCamera();

    int getCameraDisplayOrientation();

    CameraHandler getCameraHandler();

    Object getCameraParam(String str);

    Context getContext();

    String getCurCameraVitalParameters();

    boolean getCurrentWhetherUseManualFocus();

    int getCurrentZoom();

    Map<String, String> getEngineRunningInfo(String str);

    boolean getFirstSetup();

    int getMaxZoom();

    long[] getRecognizeResult();

    Map<String, String> getSpecEngineExtInfo(String str);

    boolean isPreviewing();

    boolean isScanEnable();

    boolean isTorchOn();

    void onSurfaceAvailable();

    void postCloseCamera();

    void preOpenCamera();

    void processWhetherStopMaRecognize(boolean z, Runnable runnable);

    void reconnectCamera();

    void refocus();

    void regScanEngine(String str, Class<? extends BQCScanEngine> cls, BQCScanEngine.EngineCallback engineCallback);

    void release();

    void sendOperationCameraInstructions(BQCCameraParam.CameraOperationInstruction cameraOperationInstruction, String str, String str2);

    void serviceInit(Bundle bundle);

    void serviceOut(Bundle bundle);

    void setCameraId(int i);

    void setCameraParam(String str, Object obj);

    void setDisplay(SurfaceView surfaceView);

    void setDisplay(TextureView textureView);

    void setDisplay(TextureView textureView, boolean z);

    void setDisplayTexture(SurfaceTexture surfaceTexture);

    void setEngineExtInfo(String str, Object obj);

    void setEngineParameters(Map<String, Object> map);

    void setExposureState(int i);

    void setFocusArea(Rect rect);

    void setFocusPosition(int i, int i2);

    void setPreviewCallback();

    void setScanEnable(boolean z);

    void setScanRegion(Rect rect);

    void setScanRegion(Rect rect, Point point);

    boolean setScanType(String str);

    boolean setScanType(String str, BQCCameraParam.MaEngineType maEngineType);

    boolean setScanType(String str, BQCCameraParam.MaEngineType maEngineType, String str2);

    void setServiceParameters(Map<String, String> map);

    void setTorch(boolean z);

    void setTraceLogger(MPaasLogger.BqcLogger bqcLogger);

    void setZoom(int i);

    void setup(Context context, BQCScanCallback bQCScanCallback);

    void setup(Context context, BQCScanCallback bQCScanCallback, int i);

    void startPreview();

    void stopAutoFocus();

    void stopPreview();

    void tryPostCloseCamera();

    void tryPreOpenCamera();

    void useViewFrameToRecognize(Bitmap bitmap);
}
