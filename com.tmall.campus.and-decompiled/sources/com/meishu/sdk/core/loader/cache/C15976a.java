package com.meishu.sdk.core.loader.cache;

import android.os.SystemClock;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.cache.a */
/* JADX INFO: compiled from: CacheEntity.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15976a implements Comparable<C15976a> {

    /* JADX INFO: renamed from: a */
    public String f59904a;

    /* JADX INFO: renamed from: b */
    public SdkAdInfo f59905b;

    /* JADX INFO: renamed from: c */
    public int f59906c;

    /* JADX INFO: renamed from: d */
    public Object f59907d;

    /* JADX INFO: renamed from: e */
    public boolean f59908e;

    /* JADX INFO: renamed from: f */
    public long f59909f;

    /* JADX INFO: renamed from: g */
    public long f59910g;

    /* JADX INFO: renamed from: h */
    public MeishuAdInfo f59911h;

    /* JADX INFO: renamed from: a */
    public boolean m71712a() {
        long expire_timestamp;
        long j = 1740000;
        if (!this.f59908e) {
            expire_timestamp = this.f59905b.getExpire_timestamp();
            String sdk = this.f59905b.getSdk();
            sdk.getClass();
            switch (sdk) {
                case "KS":
                case "CSJ":
                    j = 3540000;
                    break;
            }
        } else {
            expire_timestamp = this.f59910g;
        }
        if (expire_timestamp > 0) {
            j = 1000 * expire_timestamp;
        }
        return SystemClock.uptimeMillis() - (this.f59908e ? this.f59909f : this.f59905b.getLoadedTime()) < j;
    }

    @Override // java.lang.Comparable
    public int compareTo(C15976a c15976a) {
        return c15976a.f59906c - this.f59906c;
    }

    public String toString() {
        StringBuilder sbM71655a = C15897a.m71655a("CacheEntity{key =");
        sbM71655a.append(this.f59904a);
        sbM71655a.append(",ad =");
        sbM71655a.append(this.f59907d);
        sbM71655a.append(",sdkAdInfo=");
        sbM71655a.append(this.f59905b.getSdk());
        sbM71655a.append(", cacheScore=");
        sbM71655a.append(this.f59906c);
        sbM71655a.append(DinamicTokenizer.TokenRBR);
        return sbM71655a.toString();
    }
}
