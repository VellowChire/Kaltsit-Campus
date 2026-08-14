package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.at */
/* JADX INFO: loaded from: classes2.dex */
public class C5713at {

    /* JADX INFO: renamed from: a */
    private static final String f21107a = C5823z.f21897p;

    /* JADX INFO: renamed from: b */
    private static final String f21108b = "pauseDlByPk";

    /* JADX INFO: renamed from: c */
    private static final String f21109c = "cancelDlByPk";

    /* JADX INFO: renamed from: d */
    private static final String f21110d = "resumeDownload";

    /* JADX INFO: renamed from: e */
    private static final String f21111e = "getDownloadStatus";

    /* JADX INFO: renamed from: g */
    private static C5713at f21112g;

    /* JADX INFO: renamed from: f */
    private C5714au f21113f;

    private C5713at(Context context) {
        this.f21113f = C5714au.m18038a(context, f21107a);
    }

    /* JADX INFO: renamed from: a */
    public static C5713at m18033a(Context context) {
        if (f21112g == null) {
            synchronized (C5713at.class) {
                try {
                    if (f21112g == null) {
                        f21112g = new C5713at(context);
                    }
                } finally {
                }
            }
        }
        return f21112g;
    }

    /* JADX INFO: renamed from: a */
    public void m18035a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f21113f.m18041a(null, f21108b, str, 1);
    }

    /* JADX INFO: renamed from: b */
    public void m18037b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f21113f.m18041a(null, f21109c, str);
    }

    /* JADX INFO: renamed from: a */
    public boolean m18036a(Context context, JSONObject jSONObject, String str, String str2) {
        if (context == null || jSONObject == null) {
            return false;
        }
        Object objM18042b = this.f21113f.m18042b(null, f21110d, context, jSONObject, str, str2);
        if (objM18042b instanceof Boolean) {
            return ((Boolean) objM18042b).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public int m18034a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (C5744bw.m18312a(context, str)) {
            return 103;
        }
        Object objM18042b = this.f21113f.m18042b(null, f21111e, str);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return -1;
    }
}
