package com.meishu.sdk.core.uri;

import android.content.Context;
import android.net.Uri;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.utils.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.meishu.sdk.core.uri.c */
/* JADX INFO: compiled from: UriProcessorUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16048c {

    /* JADX INFO: renamed from: c */
    public static C16048c f60031c = new C16048c();

    /* JADX INFO: renamed from: a */
    public final String f60032a = C16048c.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public ArrayList<InterfaceC16047b> f60033b = new ArrayList<>();

    public C16048c() {
        m71792a("com.meishu.sdk.core.uri.LiveProcessor");
        this.f60033b.add(new C16046a());
    }

    /* JADX INFO: renamed from: a */
    public final void m71792a(String str) {
        try {
            this.f60033b.add((InterfaceC16047b) Class.forName(str).newInstance());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m71791a(Context context, String str, AdSlot adSlot) {
        Uri uri = Uri.parse(str);
        if (uri.getScheme() == null) {
            LogUtil.m71802e(this.f60032a, "uri scheme error");
            return;
        }
        Iterator<InterfaceC16047b> it = this.f60033b.iterator();
        while (it.hasNext()) {
            if (it.next().mo71790a(context, uri, adSlot)) {
                return;
            }
        }
        LogUtil.m71802e(this.f60032a, "uri cannot process: " + str);
    }
}
