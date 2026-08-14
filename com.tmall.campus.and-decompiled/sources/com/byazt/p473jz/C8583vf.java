package com.byazt.p473jz;

import android.content.Context;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.TTVideoEngine;
import com.bykv.p828vk.component.ttvideo.log.VideoEventEngineUploader;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLLog;
import com.bykv.p828vk.component.ttvideo.utils.TTVideoEngineLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.jz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 711, 16})
public class C8583vf {

    /* JADX INFO: renamed from: a */
    public static final AtomicBoolean f38047a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f38048vf = false;

    /* JADX INFO: renamed from: vf */
    public static void m39727vf(Context context, String str, int i, String[] strArr, long[] jArr, VideoEventEngineUploader videoEventEngineUploader) {
        if (f38048vf) {
            return;
        }
        try {
            TTVideoEngine.setCacheInfoLists(strArr, jArr);
            TTVideoEngine.setStringValue(0, str);
            TTVideoEngine.setIntValue(1, i);
            TTVideoEngine.setIntValue(11, 5);
            TTVideoEngine.setIntValue(2, 10);
            TTVideoEngine.setIntValue(3, 10);
            TTVideoEngine.setIntValue(4, 3);
            TTVideoEngine.setVideoEventUploader(videoEventEngineUploader);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        f38048vf = true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m39728vf(boolean z) {
        if (z) {
            TTVideoEngineLog.turnOn(1, 1);
            AVMDLLog.turnOn(1, 1);
        } else {
            TTVideoEngineLog.turnOn(1, 0);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static TTVideoEngine m39726vf(Context context) {
        if (!f38047a.getAndSet(true)) {
            TTVideoEngine.startDataLoader(context);
        }
        TTVideoEngine tTVideoEngine = new TTVideoEngine(context, 0);
        tTVideoEngine.setIntOption(160, 1);
        tTVideoEngine.setIntOption(11, 10);
        tTVideoEngine.setIntOption(12, 10);
        tTVideoEngine.setMaxRetryCount(2);
        tTVideoEngine.setScreenOnWhilePlaying(true);
        return tTVideoEngine;
    }
}
