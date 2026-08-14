package com.byazt.xjd;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.log.ZeusLogger;

/* JADX INFO: renamed from: com.byazt.xjd.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2469, 63})
public class C10736a {

    /* JADX INFO: renamed from: a */
    public String f49146a;

    /* JADX INFO: renamed from: dt */
    public long f49147dt;

    /* JADX INFO: renamed from: i */
    public long f49148i;

    /* JADX INFO: renamed from: t */
    public String f49149t;

    /* JADX INFO: renamed from: vf */
    public String f49150vf;

    /* JADX INFO: renamed from: vf */
    public static C10736a m52731vf(String str, String str2, String str3) {
        return new C10736a(str, str2, str3);
    }

    private C10736a(String str, String str2, String str3) {
        this.f49150vf = str;
        this.f49146a = str2;
        this.f49149t = str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f49148i = jCurrentTimeMillis;
        this.f49147dt = jCurrentTimeMillis;
        ZeusLogger.m55330i(this.f49150vf, this.f49146a + String.format(" watcher[%s]-start", str3));
    }

    /* JADX INFO: renamed from: vf */
    public long m52733vf(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f49148i;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f49147dt;
        ZeusLogger.m55330i(this.f49150vf, this.f49146a + String.format(" watcher[%s]-%s cost=%s, total=%s", this.f49149t, str, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2)));
        return jCurrentTimeMillis2;
    }

    /* JADX INFO: renamed from: vf */
    public long m52732vf() {
        return System.currentTimeMillis() - this.f49147dt;
    }
}
