package com.baidu.mobads.sdk.internal;

import android.content.SharedPreferences;
import android.os.Handler;
import com.baidu.mobads.sdk.internal.C5750cb;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cj */
/* JADX INFO: loaded from: classes2.dex */
class C5758cj extends AbstractRunnableC5799j {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5750cb.c f21420b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Handler f21421c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C5750cb f21422d;

    public C5758cj(C5750cb c5750cb, C5750cb.c cVar, Handler handler) {
        this.f21422d = c5750cb;
        this.f21420b = cVar;
        this.f21421c = handler;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractRunnableC5799j
    /* JADX INFO: renamed from: i */
    public Object mo17993i() {
        try {
            try {
                synchronized (C5750cb.class) {
                    this.f21422d.m18348b(this.f21420b, this.f21421c);
                }
                SharedPreferences.Editor editorEdit = this.f21422d.m18368m().edit();
                editorEdit.putString(C5750cb.f21383d, this.f21422d.m18372a());
                editorEdit.apply();
                return null;
            } catch (Throwable th) {
                try {
                    this.f21422d.f21408z.m18294a(C5750cb.f21380a, "Load APK Failed: " + th.toString());
                    this.f21422d.m18352b(false);
                    SharedPreferences.Editor editorEdit2 = this.f21422d.m18368m().edit();
                    editorEdit2.putString(C5750cb.f21383d, this.f21422d.m18372a());
                    editorEdit2.apply();
                    return null;
                } catch (Throwable th2) {
                    try {
                        SharedPreferences.Editor editorEdit3 = this.f21422d.m18368m().edit();
                        editorEdit3.putString(C5750cb.f21383d, this.f21422d.m18372a());
                        editorEdit3.apply();
                    } catch (Throwable th3) {
                        this.f21422d.f21408z.m18295a(C5750cb.f21380a, th3);
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            this.f21422d.f21408z.m18295a(C5750cb.f21380a, th4);
            return null;
        }
    }
}
