package com.smartdigimkt.p1306c5;

import android.content.Context;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1313d5.C17724a;
import com.smartdigimkt.p1323f1.C17853g;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1411t3.InterfaceRunnableC18964b;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.c5.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17620a {

    /* JADX INFO: renamed from: a */
    public final Context f65320a;

    /* JADX INFO: renamed from: b */
    public final SDMAdRequest f65321b;

    /* JADX INFO: renamed from: c */
    public final int f65322c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC17505o f65323d;

    /* JADX INFO: renamed from: e */
    public final String f65324e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f65325f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public String f65326g;

    /* JADX INFO: renamed from: h */
    public boolean f65327h;

    /* JADX INFO: renamed from: i */
    public C17724a f65328i;

    /* JADX INFO: renamed from: j */
    public InterfaceRunnableC18964b f65329j;

    /* JADX INFO: renamed from: k */
    public boolean f65330k;

    /* JADX INFO: renamed from: l */
    public C19185e f65331l;

    /* JADX INFO: renamed from: m */
    public C19186f f65332m;

    /* JADX INFO: renamed from: n */
    public C18016a f65333n;

    /* JADX INFO: renamed from: o */
    public C17853g f65334o;

    /* JADX INFO: renamed from: p */
    public C18147b f65335p;

    /* JADX INFO: renamed from: q */
    public C17995a f65336q;

    /* JADX INFO: renamed from: r */
    public C17623d f65337r;

    /* JADX INFO: renamed from: s */
    public C18238a f65338s;

    /* JADX INFO: renamed from: t */
    public final int f65339t;

    public C17620a(Context context, String str, int i, int i2, SDMAdRequest sDMAdRequest, InterfaceC17505o interfaceC17505o) {
        this.f65320a = context.getApplicationContext();
        this.f65321b = sDMAdRequest;
        this.f65339t = i2;
        this.f65323d = interfaceC17505o;
        this.f65324e = str;
        this.f65322c = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m76588a(C17995a c17995a) {
        this.f65336q = c17995a;
        c17995a.f66557a = this.f65338s;
    }
}
