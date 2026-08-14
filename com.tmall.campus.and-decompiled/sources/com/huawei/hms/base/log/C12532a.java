package com.huawei.hms.base.log;

import android.content.Context;
import android.util.Log;

/* JADX INFO: renamed from: com.huawei.hms.base.log.a */
/* JADX INFO: compiled from: LogAdaptor.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12532a {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC12533b f53090c = new C12535d();

    /* JADX INFO: renamed from: a */
    public int f53091a = 4;

    /* JADX INFO: renamed from: b */
    public String f53092b;

    /* JADX INFO: renamed from: a */
    public void m56386a(Context context, int i, String str) {
        this.f53091a = i;
        this.f53092b = str;
        f53090c.mo56390a(context, "HMSCore");
    }

    /* JADX INFO: renamed from: b */
    public void m56389b(int i, String str, String str2, Throwable th) {
        if (m56388a(i)) {
            C12534c c12534cM56384a = m56384a(i, str, str2, th);
            String str3 = c12534cM56384a.m56399c() + c12534cM56384a.m56395a();
            f53090c.mo56391a(str3, i, str, str2 + '\n' + Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m56388a(int i) {
        return i >= this.f53091a;
    }

    /* JADX INFO: renamed from: a */
    public void m56385a(int i, String str, String str2) {
        if (m56388a(i)) {
            C12534c c12534cM56384a = m56384a(i, str, str2, null);
            f53090c.mo56391a(c12534cM56384a.m56399c() + c12534cM56384a.m56395a(), i, str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56387a(String str, String str2) {
        C12534c c12534cM56384a = m56384a(4, str, str2, null);
        f53090c.mo56391a(c12534cM56384a.m56399c() + '\n' + c12534cM56384a.m56395a(), 4, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final C12534c m56384a(int i, String str, String str2, Throwable th) {
        C12534c c12534c = new C12534c(8, this.f53092b, i, str);
        c12534c.m56393a(str2);
        c12534c.m56394a(th);
        return c12534c;
    }
}
