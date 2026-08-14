package com.bykv.p828vk.component.ttvideo.log;

import android.content.Context;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.byazt.p545nl.PluginConstants;
import com.bykv.p828vk.component.ttvideo.utils.C11378b;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.log.c */
/* JADX INFO: loaded from: classes4.dex */
public class C11341c {

    /* JADX INFO: renamed from: a */
    public InterfaceC11339a f51832a;

    /* JADX INFO: renamed from: b */
    public String f51833b;

    /* JADX INFO: renamed from: g */
    public String f51838g;

    /* JADX INFO: renamed from: c */
    public String f51834c = "";

    /* JADX INFO: renamed from: d */
    public String f51835d = "";

    /* JADX INFO: renamed from: e */
    public String f51836e = "";

    /* JADX INFO: renamed from: h */
    public int f51839h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f */
    public String f51837f = C11378b.m55299a(null);

    public C11341c(InterfaceC11339a interfaceC11339a, Context context) {
        this.f51832a = interfaceC11339a;
    }

    /* JADX INFO: renamed from: a */
    public void m55257a() {
        m55259b();
    }

    /* JADX INFO: renamed from: a */
    public void m55258a(String str) {
        this.f51833b = str;
        this.f51837f = C11378b.m55300b(str);
    }

    /* JADX INFO: renamed from: b */
    public void m55259b() {
        Map mapVersionInfo;
        InterfaceC11339a interfaceC11339a = this.f51832a;
        if (interfaceC11339a == null || (mapVersionInfo = interfaceC11339a.versionInfo()) == null) {
            return;
        }
        this.f51834c = (String) mapVersionInfo.get(C13009t.f54763x);
        this.f51835d = (String) mapVersionInfo.get(C3770a.f5518t);
        this.f51836e = (String) mapVersionInfo.get(PluginConstants.KEY_SDK_VERSION);
    }

    /* JADX INFO: renamed from: b */
    public void m55260b(String str) {
    }
}
