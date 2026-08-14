package com.ali.alihadeviceevaluator;

import android.util.Log;
import com.ali.alihadeviceevaluator.util.KVStorageUtils;

/* JADX INFO: loaded from: classes.dex */
public final class AliHardware {
    public static volatile Boolean immutable;
    public static int lazyLoadCnt;
    public static volatile AliAIHardware mAliAIHardware;

    public static int getDeviceLevel() {
        float deviceScore = getDeviceScore();
        int deviceLevel = AliAIHardware.getDeviceLevel(deviceScore);
        Log.d("DeviceEvaluator", "get device level using ai, score = " + deviceScore + " level = " + deviceLevel);
        return deviceLevel;
    }

    public static float getDeviceScore() {
        lazyLoadCnt++;
        if (immutable == null) {
            lazyLoad();
        }
        if (mAliAIHardware == null) {
            return -2.0f;
        }
        if (immutable.booleanValue()) {
            return mAliAIHardware.getDeviceScoreByImmutable();
        }
        return mAliAIHardware.getDeviceScore();
    }

    public static synchronized void lazyLoad() {
        try {
            if (immutable == null) {
                if (KVStorageUtils.getSP() == null) {
                    immutable = Boolean.FALSE;
                } else {
                    immutable = Boolean.valueOf(KVStorageUtils.getSP().getBoolean("immutable", false));
                }
            }
            if (immutable.booleanValue()) {
                if (mAliAIHardware == null) {
                    AliAIHardware aliAIHardware = new AliAIHardware();
                    aliAIHardware.lazyLoad();
                    mAliAIHardware = aliAIHardware;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
