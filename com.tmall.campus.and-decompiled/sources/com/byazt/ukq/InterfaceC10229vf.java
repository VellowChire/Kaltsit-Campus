package com.byazt.ukq;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ukq.vf */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10229vf {
    void changeLogLevel(int i);

    /* JADX INFO: renamed from: d */
    void mo49925d(String str, String str2);

    void destroy();

    /* JADX INFO: renamed from: e */
    void mo49926e(String str, String str2);

    /* JADX INFO: renamed from: e */
    void mo49927e(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: e */
    void mo49928e(String str, Throwable th);

    void execCloudManagerSafely();

    void fetchCommand();

    /* JADX INFO: renamed from: i */
    void mo49929i(String str, String str2);

    void initCLog(Context context, JSONObject jSONObject);

    void initCloudMessageManager(Context context, String str, String str2);

    void setOuterExecutorService(ScheduledExecutorService scheduledExecutorService);

    void setUploadHost(String str);

    /* JADX INFO: renamed from: v */
    void mo49930v(String str, String str2);

    /* JADX INFO: renamed from: w */
    void mo49931w(String str, String str2);

    /* JADX INFO: renamed from: w */
    void mo49932w(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: w */
    void mo49933w(String str, Throwable th);
}
