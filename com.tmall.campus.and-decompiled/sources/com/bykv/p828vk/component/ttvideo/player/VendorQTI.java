package com.bykv.p828vk.component.ttvideo.player;

import android.annotation.TargetApi;
import android.media.MediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public class VendorQTI {
    private static final int LEVEL_HIGH = 2;
    private static final int LEVEL_LITE = 0;
    private static final int LEVEL_MIDIUM = 1;
    private static final String TAG = "VendorQTI";

    @TargetApi(16)
    public static void setupVpp(MediaFormat mediaFormat, int i) {
        if (mediaFormat == null) {
            return;
        }
        mediaFormat.setString("vendor.qti-ext-vpp.mode", "HQV_MODE_MANUAL");
        if (i == 0 || i == 1) {
            mediaFormat.setInteger("vendor.qti-ext-vpp-cade.cade-level", i == 0 ? 10 : 20);
            mediaFormat.setInteger("vendor.qti-ext-vpp-aie.ltm-sat-gain", 65);
            mediaFormat.setInteger("vendor.qti-ext-vpp-aie.ltm-sat-offset", 60);
            mediaFormat.setInteger("vendor.qti-ext-vpp-aie.ltm-ace-str", 50);
        } else {
            if (i != 2) {
                return;
            }
            mediaFormat.setInteger("vendor.qti-ext-vpp-cade.cade-level", 15);
            mediaFormat.setInteger("vendor.qti-ext-vpp-aie.ltm-sat-gain", 70);
            mediaFormat.setInteger("vendor.qti-ext-vpp-aie.ltm-sat-offset", 70);
            mediaFormat.setInteger("vendor.qti-ext-vpp-aie.ltm-ace-str", 50);
        }
        mediaFormat.setInteger("vendor.qti-ext-vpp-aie.ltm-ace-brightness-low", 20);
        mediaFormat.setInteger("vendor.qti-ext-vpp-aie.ltm-ace-brightness-high", 20);
    }

    public static void debugEffect(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            return;
        }
        mediaFormat.setInteger("vendor.qti-ext-vpp-demo.process-percent", 50);
    }

    public static void enableLowLatency(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            return;
        }
        mediaFormat.setInteger("vendor.qti-ext-dec-low-latency.enable", 1);
    }
}
