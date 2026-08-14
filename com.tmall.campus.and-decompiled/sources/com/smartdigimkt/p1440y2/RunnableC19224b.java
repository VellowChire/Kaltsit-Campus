package com.smartdigimkt.p1440y2;

import android.content.Context;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.y2.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19224b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70843a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f70844b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f70845c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19229g f70846d;

    public RunnableC19224b(C19229g c19229g, String str, String str2, Context context) {
        this.f70846d = c19229g;
        this.f70843a = str;
        this.f70844b = str2;
        this.f70845c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19229g c19229g = this.f70846d;
        String str = this.f70843a;
        String str2 = this.f70844b;
        AbstractC19261y.m78365a(c19229g.f70868c, "sdm_adx_rp_sdk", "sdm_adx_rp_appid", str);
        AbstractC19261y.m78365a(c19229g.f70868c, "sdm_adx_rp_sdk", "sdm_adx_rp_appkey", str2);
        C19229g.m78209a(this.f70846d);
        C18932l.m77862a().m77865a(this.f70845c, this.f70846d.f70877l);
        Context context = this.f70845c;
        if (context != null) {
            C19229g c19229g2 = this.f70846d;
            File file = new File(context.getDir("database", 0), "sdm_adx_rp_webview_db");
            if (!file.exists()) {
                file.mkdirs();
            }
            c19229g2.f70864J = file.getAbsolutePath();
        }
        this.f70846d.getClass();
    }
}
