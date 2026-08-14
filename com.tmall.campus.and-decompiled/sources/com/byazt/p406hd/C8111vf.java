package com.byazt.p406hd;

import android.content.Context;
import android.content.IntentFilter;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;

/* JADX INFO: renamed from: com.byazt.hd.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1575, 16})
public class C8111vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C8111vf f35078vf;

    /* JADX INFO: renamed from: a */
    public String f35079a = "";

    private C8111vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8111vf m36471vf() {
        if (f35078vf == null) {
            synchronized (C8111vf.class) {
                try {
                    if (f35078vf == null) {
                        f35078vf = new C8111vf();
                    }
                } finally {
                }
            }
        }
        return f35078vf;
    }

    public void registerReceiver(Context context) {
        MiniAppBroadcastReceiver miniAppBroadcastReceiver = new MiniAppBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter("com.byted.pma.PMA_DATA");
        intentFilter.addDataScheme("package");
        intentFilter.addDataAuthority(context.getPackageName(), null);
        try {
            context.registerReceiver(miniAppBroadcastReceiver, intentFilter, C11136po.m54542td(), null);
        } catch (Throwable th) {
            C8826qa.m41125dt("MiniAppManager", "register BroadcastReceiver : " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public String m36472a() {
        return this.f35079a;
    }

    /* JADX INFO: renamed from: vf */
    public void m36473vf(String str) {
        this.f35079a = str;
    }
}
