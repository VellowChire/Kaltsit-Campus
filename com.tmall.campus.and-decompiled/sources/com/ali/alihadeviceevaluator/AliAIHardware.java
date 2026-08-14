package com.ali.alihadeviceevaluator;

import android.util.Log;
import com.ali.alihadeviceevaluator.util.Global;
import com.ali.alihadeviceevaluator.util.KVStorageUtils;

/* JADX INFO: loaded from: classes.dex */
public class AliAIHardware {
    public volatile float remoteDeviceScore = -1.0f;
    public volatile float localDeviceScore = -1.0f;
    public volatile Float immutableDeviceScore = null;
    public volatile float deviceScore = -1.0f;
    public volatile boolean isPending = false;

    public void lazyLoad() {
        loadFromStorage();
    }

    public float getDeviceScore() {
        float f = -1.0f;
        if (this.deviceScore != -1.0f) {
            f = this.deviceScore;
        } else if (this.localDeviceScore != -1.0f) {
            f = this.localDeviceScore;
        }
        if (f < 0.0f) {
            f = 80.0f;
        }
        if (Global.isRunning64Bit) {
            return f;
        }
        return 10.0f;
    }

    public float getDeviceScoreByImmutable() {
        if (this.immutableDeviceScore == null) {
            synchronized (this) {
                try {
                    if (this.immutableDeviceScore == null) {
                        if (this.remoteDeviceScore != -1.0f) {
                            this.immutableDeviceScore = Float.valueOf(this.remoteDeviceScore);
                        } else if (this.localDeviceScore != -1.0f) {
                            this.immutableDeviceScore = Float.valueOf(this.localDeviceScore);
                        } else {
                            this.immutableDeviceScore = Float.valueOf(-1.0f);
                        }
                        Log.d("DeviceEvaluator", "load ai score from immutable score = " + this.immutableDeviceScore);
                    }
                } finally {
                }
            }
        }
        float fFloatValue = this.immutableDeviceScore != null ? this.immutableDeviceScore.floatValue() : -1.0f;
        if (fFloatValue < 0.0f) {
            fFloatValue = 80.0f;
        }
        if (Global.isRunning64Bit) {
            return fFloatValue;
        }
        return 10.0f;
    }

    public static int getDeviceLevel(float f) {
        if (KVStorageUtils.getSP() != null && !KVStorageUtils.getSP().getBoolean("switch", true)) {
            return -3;
        }
        if (f >= 80.0f) {
            return 0;
        }
        if (f >= 20.0f) {
            return 1;
        }
        return f >= 0.0f ? 2 : -2;
    }

    public final void loadFromStorage() {
        if (KVStorageUtils.getSP() != null && KVStorageUtils.getSP().contains("score")) {
            this.localDeviceScore = KVStorageUtils.getSP().getFloat("score", 100.0f);
        }
        Log.d("DeviceEvaluator", "load ai score from local. score = " + this.localDeviceScore);
    }
}
