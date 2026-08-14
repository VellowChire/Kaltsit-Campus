package com.alipay.camera;

import android.hardware.Camera;
import android.os.Message;
import android.os.SystemClock;
import com.alipay.mobile.bqcscanservice.CameraHandler;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.bqcscanservice.behavior.WalletBury;
import com.alipay.sdk.p048m.p087u.C3774b;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class NewAutoFocusManager implements Camera.AutoFocusCallback, CameraHandler.OnMessageHandleCallback {
    public static final long AUTO_FOCUS_CHECK = 2000;
    public static final long AUTO_FOCUS_DELAY = 1000;
    public static final String TAG = "NewAutoFocusManager";
    private Camera camera;
    private boolean enable;
    private CameraHandler mCameraHandler;
    private boolean mFirstFocusEnd;
    private long mFirstStartAutoFocus;
    private int mFocusFailedCount;
    private int mFocusSucceedCount;
    private long mLastFocusingTimestamp;

    public NewAutoFocusManager(Camera camera, CameraHandler cameraHandler) {
        MPaasLogger.m2337d(TAG, "AutoFocus-New:(" + SystemClock.elapsedRealtime() + ")");
        this.camera = camera;
        this.mCameraHandler = cameraHandler;
        if (cameraHandler != null) {
            cameraHandler.addCallback(CameraHandler.AUTO_FOCUS_MESSAGE, this);
            this.mCameraHandler.addCallback(CameraHandler.AUTO_FOCUS_CHECK, this);
        }
    }

    public void startAutoFocus() {
        startAutoFocus(true);
    }

    private void startAutoFocus(boolean z) {
        Camera.Parameters parameters;
        this.enable = true;
        this.mFocusSucceedCount = 0;
        this.mFocusFailedCount = 0;
        if (this.camera != null) {
            if (!this.mFirstFocusEnd) {
                this.mFirstStartAutoFocus = SystemClock.elapsedRealtime();
            }
            if (MPaasLogger.isDebuggable() && (parameters = this.camera.getParameters()) != null) {
                try {
                    MPaasLogger.m2337d(TAG, "AutoFocus-Length:(" + parameters.getFocalLength() + ")");
                    List<Camera.Area> focusAreas = parameters.getFocusAreas();
                    for (int i = 0; focusAreas != null && i < focusAreas.size(); i++) {
                        Camera.Area area = focusAreas.get(i);
                        MPaasLogger.m2337d(TAG, "AutoFocus-Area:(" + area.rect.left + SymbolExpUtil.SYMBOL_COMMA + area.rect.top + SymbolExpUtil.SYMBOL_COMMA + area.rect.right + SymbolExpUtil.SYMBOL_COMMA + area.rect.bottom);
                    }
                    float[] fArr = new float[3];
                    this.camera.getParameters().getFocusDistances(fArr);
                    MPaasLogger.m2337d(TAG, "AutoFocus-Distance:(" + fArr[0] + SymbolExpUtil.SYMBOL_COMMA + fArr[1] + SymbolExpUtil.SYMBOL_COMMA + fArr[2] + ")");
                } catch (Exception e) {
                    MPaasLogger.m2338e(TAG, e.getMessage());
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("AutoFocus-Start:(");
            sb.append(this.camera != null);
            sb.append(")");
            MPaasLogger.m2337d(TAG, sb.toString());
            this.camera.autoFocus(this);
            this.mLastFocusingTimestamp = SystemClock.elapsedRealtime();
            if (z) {
                sendMessageDelayed(CameraHandler.AUTO_FOCUS_CHECK.intValue(), 2000L);
            }
        }
    }

    public void stopAutoFocus() {
        this.enable = false;
        StringBuilder sb = new StringBuilder();
        sb.append("stopAuto_Focus: ");
        sb.append(this.camera != null);
        MPaasLogger.m2337d(TAG, sb.toString());
        Camera camera = this.camera;
        if (camera != null) {
            camera.cancelAutoFocus();
            clearMessage(CameraHandler.AUTO_FOCUS_MESSAGE.intValue());
            clearMessage(CameraHandler.AUTO_FOCUS_CHECK.intValue());
        }
        Class cls = Integer.TYPE;
        WalletBury.addWalletBury("recordCameraFocusError", new Class[]{cls, cls}, new Object[]{Integer.valueOf(this.mFocusFailedCount), Integer.valueOf(this.mFocusSucceedCount)});
        this.mFocusFailedCount = 0;
        this.mFocusSucceedCount = 0;
        this.mFirstStartAutoFocus = 0L;
        this.mFirstFocusEnd = false;
    }

    public void destroy() {
        StringBuilder sb = new StringBuilder();
        sb.append("destroy: ");
        sb.append(this.camera != null);
        MPaasLogger.m2337d(TAG, sb.toString());
        stopAutoFocus();
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            cameraHandler.removeCallback(CameraHandler.AUTO_FOCUS_MESSAGE);
            this.mCameraHandler.removeCallback(CameraHandler.AUTO_FOCUS_CHECK);
        }
        this.camera = null;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z, Camera camera) {
        if (!z) {
            this.mFocusFailedCount++;
        } else {
            this.mFocusSucceedCount++;
        }
        MPaasLogger.m2337d(TAG, "AutoFocus-Callback:(" + z + ")");
        sendMessageDelayed(CameraHandler.AUTO_FOCUS_MESSAGE.intValue(), 1000L);
        if (this.mFirstFocusEnd) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.mFirstStartAutoFocus;
        long j2 = jElapsedRealtime - j;
        if (j2 > 0 && j > 0) {
            WalletBury.addWalletBury("recordFirstAutoFocus", new Class[]{Boolean.TYPE, Long.TYPE}, new Object[]{Boolean.valueOf(z), Long.valueOf(j2)});
        }
        this.mFirstFocusEnd = true;
    }

    public void sendMessageDelayed(int i, long j) {
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            cameraHandler.sendMessageDelayed(i, j);
        }
    }

    public void clearMessage(int i) {
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            cameraHandler.clearMessages(i);
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.CameraHandler.OnMessageHandleCallback
    public void onHandleMessage(Message message) {
        if (message != null) {
            int i = message.what;
            if (i == CameraHandler.AUTO_FOCUS_MESSAGE.intValue()) {
                MPaasLogger.m2337d(TAG, "onGetAuto_FocusMessage");
                if (this.enable) {
                    startAutoFocus(false);
                    return;
                }
                return;
            }
            Integer num = CameraHandler.AUTO_FOCUS_CHECK;
            if (i == num.intValue()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mLastFocusingTimestamp;
                if (this.enable && jElapsedRealtime >= C3774b.f5560a) {
                    startAutoFocus(false);
                }
                MPaasLogger.m2337d(TAG, "onGetAuto_FocusCheck: " + jElapsedRealtime);
                sendMessageDelayed(num.intValue(), 2000L);
            }
        }
    }
}
