package com.kwad.sdk.collector.model.jni;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.collector.AppStatusNative;
import com.kwad.sdk.collector.model.C14462c;
import com.kwad.sdk.collector.model.InterfaceC14461b;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class AppRunningInfoNative extends NativeObject implements InterfaceC14461b<AppRunningInfoNative> {
    private static SimpleDateFormat asa = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss");

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
    }

    public AppRunningInfoNative(long j, String str, String str2) {
        this.mPtr = AppStatusNative.nativeCreateAppRunningInfo(j, str, str2);
    }

    public AppRunningInfoNative(long j) {
        this.mPtr = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    /* JADX INFO: renamed from: If, reason: merged with bridge method [inline-methods] */
    public AppRunningInfoNative clone() {
        AppRunningInfoNative appRunningInfoNative = new AppRunningInfoNative(AppStatusNative.appRunningInfoGetGranularity(this), AppStatusNative.appRunningInfoGetName(this), AppStatusNative.appRunningInfoGetPackageName(this));
        C14462c.m66723a(appRunningInfoNative, AppStatusNative.appRunningInfoGetLastRunningTime(this));
        return appRunningInfoNative;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AppRunningInfoNative appRunningInfoNative = (AppRunningInfoNative) obj;
        long jAppRunningInfoGetGranularity = AppStatusNative.appRunningInfoGetGranularity(this);
        if (jAppRunningInfoGetGranularity != AppStatusNative.appRunningInfoGetGranularity(appRunningInfoNative)) {
            return false;
        }
        long jAppRunningInfoGetLastRunningTime = AppStatusNative.appRunningInfoGetLastRunningTime(this);
        String strAppRunningInfoGetName = AppStatusNative.appRunningInfoGetName(this);
        String strAppRunningInfoGetPackageName = AppStatusNative.appRunningInfoGetPackageName(this);
        if (jAppRunningInfoGetGranularity == 0) {
            jAppRunningInfoGetGranularity = 1;
        }
        if (jAppRunningInfoGetLastRunningTime / jAppRunningInfoGetGranularity == AppStatusNative.appRunningInfoGetLastRunningTime(appRunningInfoNative) / jAppRunningInfoGetGranularity && strAppRunningInfoGetName.equals(AppStatusNative.appRunningInfoGetName(appRunningInfoNative))) {
            return strAppRunningInfoGetPackageName.equals(AppStatusNative.appRunningInfoGetPackageName(appRunningInfoNative));
        }
        return false;
    }

    public int hashCode() {
        long jAppRunningInfoGetGranularity = AppStatusNative.appRunningInfoGetGranularity(this);
        if (jAppRunningInfoGetGranularity == 0) {
            jAppRunningInfoGetGranularity = 1;
        }
        long jAppRunningInfoGetLastRunningTime = AppStatusNative.appRunningInfoGetLastRunningTime(this) / jAppRunningInfoGetGranularity;
        return (((AppStatusNative.appRunningInfoGetName(this).hashCode() * 31) + AppStatusNative.appRunningInfoGetPackageName(this).hashCode()) * 31) + ((int) (jAppRunningInfoGetLastRunningTime ^ (jAppRunningInfoGetLastRunningTime >>> 32)));
    }

    public String toString() {
        return "AppRunningInfo{packageName='" + C14462c.m66724b(this) + DinamicTokenizer.TokenSQ + ", lastRunningTime=" + m66732aw(C14462c.m66726c(this)) + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: aw */
    private static String m66732aw(long j) {
        return asa.format(new Date(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AppRunningInfoNative appRunningInfoNative) {
        if (appRunningInfoNative == null) {
            return 1;
        }
        long jAppRunningInfoGetLastRunningTime = AppStatusNative.appRunningInfoGetLastRunningTime(this) - C14462c.m66726c(appRunningInfoNative);
        if (jAppRunningInfoGetLastRunningTime == 0) {
            return 0;
        }
        return jAppRunningInfoGetLastRunningTime > 0 ? 1 : -1;
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "name", AppStatusNative.appRunningInfoGetName(this));
        C15548ac.putValue(jSONObject, "packageName", AppStatusNative.appRunningInfoGetPackageName(this));
        C15548ac.putValue(jSONObject, "lastRunningTime", AppStatusNative.appRunningInfoGetLastRunningTime(this));
        return jSONObject;
    }

    @Override // com.kwad.sdk.collector.model.jni.NativeObject
    public void destroy() {
        long j = this.mPtr;
        if (j != 0) {
            AppStatusNative.nativeDeleteAppRunningInfo(j);
            this.mPtr = 0L;
        }
    }
}
