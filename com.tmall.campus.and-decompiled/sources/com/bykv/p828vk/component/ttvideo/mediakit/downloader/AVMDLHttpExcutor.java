package com.bykv.p828vk.component.ttvideo.mediakit.downloader;

import android.annotation.SuppressLint;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7899lg;
import com.byazt.p378fv.C7904w;
import com.byazt.p378fv.EnumC7897ju;
import com.byazt.p378fv.InterfaceC7889a;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLLog;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class AVMDLHttpExcutor {
    private static final String TAG = "AVMDLHttpExcutor";
    private static C7898l okHttpClient;

    private static synchronized C7898l getOkHttpClient() {
        long j;
        try {
            if (okHttpClient == null) {
                AVMDLDataLoaderConfigure config = AVMDLDataLoader.getInstance().getConfig();
                if (config != null) {
                    long j2 = config.mOpenTimeOut > 0 ? r4 * 1000 : 10000L;
                    j = j2;
                    j = config.mRWTimeOut > 0 ? r1 * 1000 : 10000L;
                } else {
                    j = 10000;
                }
                C7898l.vf vfVar = new C7898l.vf();
                vfVar.m34942vf(Collections.singletonList(EnumC7897ju.HTTP_1_1));
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                vfVar.m34938vf(j, timeUnit).m34936a(j, timeUnit).m34937t(j, timeUnit);
                okHttpClient = vfVar.m34944vf();
            }
        } catch (Throwable th) {
            throw th;
        }
        return okHttpClient;
    }

    @SuppressLint({"CI_DefaultLocale"})
    public static AVMDLResponse excute(AVMDLRequest aVMDLRequest, int i) throws Exception {
        AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
        vfVar.m34927vf(aVMDLRequest.urls[i]);
        vfVar.m34928vf("GET", (C7899lg) null);
        vfVar.m34925vf(toOkHttpHeaders(aVMDLRequest));
        InterfaceC7889a interfaceC7889aMo34934vf = getOkHttpClient().mo34934vf(vfVar.m34920a());
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            AbstractC7901qa abstractC7901qaMo34890a = interfaceC7889aMo34934vf.mo34890a();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            aVMDLRequest.mCurlUrlIndex = i;
            String.format("http open cost time:%d url:%s", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), aVMDLRequest.urls[i]);
            return new AVMDLResponse(aVMDLRequest, abstractC7901qaMo34890a, interfaceC7889aMo34934vf);
        } catch (Exception e) {
            AVMDLLog.m55274e(TAG, "request exception is " + e.getLocalizedMessage());
            throw e;
        }
    }

    private static C7904w toOkHttpHeaders(AVMDLRequest aVMDLRequest) {
        C7904w.vf vfVar = new C7904w.vf();
        HashMap<String, String> map = aVMDLRequest.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                entry.getKey();
                entry.getValue();
                vfVar.m35006a(entry.getKey(), entry.getValue());
            }
        }
        String strBuildRangeHeader = buildRangeHeader(aVMDLRequest.reqOff, aVMDLRequest.size);
        if (strBuildRangeHeader != null) {
            vfVar.m35006a("Range", strBuildRangeHeader);
        }
        vfVar.m35006a("Accept-Encoding", "identity");
        return vfVar.m35008vf();
    }

    public static String buildRangeHeader(long j, long j2) {
        String strFormRangeStrBySize = formRangeStrBySize(j, j2);
        if (strFormRangeStrBySize == null) {
            return null;
        }
        return "bytes=".concat(strFormRangeStrBySize);
    }

    public static String formRangeStrBySize(long j, long j2) {
        return formRangeStrByPos(j, j2 > 0 ? (j2 + j) - 1 : -1L);
    }

    public static String formRangeStrByPos(long j, long j2) {
        if (j >= 0 && j2 > 0) {
            return j + "-" + j2;
        }
        if (j >= 0) {
            return j + "-";
        }
        if (j >= 0 || j2 <= 0) {
            return null;
        }
        return "-".concat(String.valueOf(j2));
    }
}
