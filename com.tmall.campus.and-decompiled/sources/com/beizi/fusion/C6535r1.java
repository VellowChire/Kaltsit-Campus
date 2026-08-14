package com.beizi.fusion;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.beizi.fusion.r1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6535r1 {

    /* JADX INFO: renamed from: b */
    private String f25969b;

    /* JADX INFO: renamed from: l */
    private WeakReference f25979l;

    /* JADX INFO: renamed from: a */
    private EnumC6691wh f25968a = EnumC6691wh.PREFETCH;

    /* JADX INFO: renamed from: c */
    private int f25970c = 3;

    /* JADX INFO: renamed from: d */
    private boolean f25971d = false;

    /* JADX INFO: renamed from: e */
    private int f25972e = -1;

    /* JADX INFO: renamed from: f */
    private int f25973f = -1;

    /* JADX INFO: renamed from: g */
    private int f25974g = -1;

    /* JADX INFO: renamed from: h */
    private int f25975h = -1;

    /* JADX INFO: renamed from: i */
    private boolean f25976i = false;

    /* JADX INFO: renamed from: j */
    private boolean f25977j = false;

    /* JADX INFO: renamed from: k */
    private boolean f25978k = false;

    /* JADX INFO: renamed from: m */
    private String f25980m = "";

    public C6535r1(Context context) {
        this.f25979l = new WeakReference(context);
    }

    /* JADX INFO: renamed from: a */
    public void m24059a(String str) {
        this.f25969b = str;
    }

    /* JADX INFO: renamed from: b */
    public void m24060b(String str) {
        this.f25980m = str;
    }

    /* JADX INFO: renamed from: a */
    public void m24058a(EnumC6691wh enumC6691wh) {
        this.f25968a = enumC6691wh;
    }

    /* JADX INFO: renamed from: a */
    public EnumC6691wh m24057a() {
        return this.f25968a;
    }
}
