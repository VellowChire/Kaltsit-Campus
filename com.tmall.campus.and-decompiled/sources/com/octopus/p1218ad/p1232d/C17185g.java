package com.octopus.p1218ad.p1232d;

import android.content.Context;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;

/* JADX INFO: renamed from: com.octopus.ad.d.g */
/* JADX INFO: compiled from: OnLineState.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17185g {

    /* JADX INFO: renamed from: c */
    private static C17185g f63090c;

    /* JADX INFO: renamed from: a */
    public C17186h f63091a;

    /* JADX INFO: renamed from: b */
    private String f63092b = "OnLineState";

    private C17185g(Context context) {
        if (context == null) {
            C17177f.m74453d("OnLineState", "OnLineState init failed,because context cann't be null ");
            return;
        }
        C17186h c17186h = new C17186h();
        this.f63091a = c17186h;
        c17186h.m74538a(context);
    }

    /* JADX INFO: renamed from: a */
    public static C17185g m74520a(Context context) {
        if (f63090c == null) {
            synchronized (C17185g.class) {
                try {
                    if (f63090c == null) {
                        f63090c = new C17185g(context);
                    }
                } finally {
                }
            }
        }
        return f63090c;
    }

    /* JADX INFO: renamed from: a */
    public void m74521a(InterfaceC17184f interfaceC17184f) {
        C17186h c17186h = this.f63091a;
        if (c17186h != null) {
            c17186h.m74539a(interfaceC17184f);
        } else {
            C17177f.m74449a(this.f63092b, "please init OnLineState first ,you can init it with 'OnLineState.init(context);' in you BaseApplication ");
        }
    }
}
