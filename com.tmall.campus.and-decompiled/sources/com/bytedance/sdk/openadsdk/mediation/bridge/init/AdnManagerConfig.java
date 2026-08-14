package com.bytedance.sdk.openadsdk.mediation.bridge.init;

import android.util.SparseArray;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 309, 98, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TOTAL_CACHED_LEN})
public class AdnManagerConfig {

    /* JADX INFO: renamed from: a */
    private static volatile Function<SparseArray<Object>, Object> f52380a;

    /* JADX INFO: renamed from: dt */
    private static volatile Function<SparseArray<Object>, Object> f52381dt;

    /* JADX INFO: renamed from: i */
    private static volatile Function<SparseArray<Object>, Object> f52382i;

    /* JADX INFO: renamed from: mj */
    private static volatile Function<SparseArray<Object>, Object> f52383mj;

    /* JADX INFO: renamed from: t */
    private static volatile Function<SparseArray<Object>, Object> f52384t;

    /* JADX INFO: renamed from: vf */
    private static volatile Function<SparseArray<Object>, Object> f52385vf;

    /* JADX INFO: renamed from: w */
    private static volatile Function<SparseArray<Object>, Object> f52386w;

    public static boolean initAdnManager(String str, String str2) {
        return m55654vf(str, str2);
    }

    public static Function<SparseArray<Object>, Object> getAdapterManager(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m55654vf(String str, String str2) {
        Function<SparseArray<Object>, Object> function;
        if (str2 == null) {
            return false;
        }
        try {
            Object objNewInstance = Class.forName(str).newInstance();
            if (objNewInstance instanceof Function) {
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(-99999987, 9000);
                sparseArray.put(-99999985, Object.class);
                Object objApply = ((Function) objNewInstance).apply(sparseArray);
                if (objApply instanceof Function) {
                    function = (Function) objApply;
                    switch (str2) {
                        case "ks":
                            f52384t = function;
                            return true;
                        case "gdt":
                            f52380a = function;
                            return true;
                        case "baidu":
                            f52385vf = function;
                            return true;
                        case "mintegral":
                            f52381dt = function;
                            return true;
                        case "sigmob":
                            f52382i = function;
                            return true;
                        case "unity":
                            f52386w = function;
                            return true;
                        case "xiaomi":
                            f52383mj = function;
                            return true;
                        default:
                            return true;
                    }
                }
            }
        } catch (Throwable th) {
            C7565w.m32366vf(th);
        }
        return false;
    }
}
