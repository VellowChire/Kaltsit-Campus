package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import com.xiaomi.push.C24173aj;

/* JADX INFO: renamed from: com.xiaomi.push.service.af */
/* JADX INFO: loaded from: classes8.dex */
public final class C24446af extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f77894a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Notification f77895a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f77896a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f77897a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f77898b;

    public C24446af(int i, String str, Context context, String str2, Notification notification) {
        this.f77894a = i;
        this.f77897a = str;
        this.f77896a = context;
        this.f77898b = str2;
        this.f77895a = notification;
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return C24445ad.m86001b(this.f77894a, this.f77897a);
    }

    @Override // java.lang.Runnable
    @TargetApi(19)
    public void run() {
        C24445ad.m86005b(this.f77896a, this.f77898b, this.f77894a, this.f77897a, this.f77895a);
    }
}
