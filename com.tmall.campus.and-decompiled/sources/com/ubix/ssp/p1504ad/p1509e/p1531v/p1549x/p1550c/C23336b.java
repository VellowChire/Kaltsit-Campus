package com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c;

import android.os.SystemClock;
import android.view.View;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.io.Serializable;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23336b implements Serializable {

    /* JADX INFO: renamed from: a */
    private transient View f73015a;

    /* JADX INFO: renamed from: g */
    private int f73021g;

    /* JADX INFO: renamed from: h */
    private float f73022h;

    /* JADX INFO: renamed from: i */
    private InterfaceC23335a f73023i;

    /* JADX INFO: renamed from: j */
    private InterfaceC23335a f73024j;

    /* JADX INFO: renamed from: k */
    private long f73025k;

    /* JADX INFO: renamed from: l */
    private long f73026l;

    /* JADX INFO: renamed from: n */
    private int f73028n;

    /* JADX INFO: renamed from: b */
    private boolean f73016b = false;

    /* JADX INFO: renamed from: c */
    private boolean f73017c = false;

    /* JADX INFO: renamed from: d */
    private boolean f73018d = true;

    /* JADX INFO: renamed from: e */
    private String f73019e = null;

    /* JADX INFO: renamed from: f */
    private boolean f73020f = false;

    /* JADX INFO: renamed from: m */
    private boolean f73027m = false;

    public C23336b(int i, View view, float f, int i2, InterfaceC23335a interfaceC23335a, InterfaceC23335a interfaceC23335a2) {
        this.f73028n = i;
        this.f73015a = view;
        this.f73021g = i2;
        this.f73023i = interfaceC23335a;
        this.f73024j = interfaceC23335a2;
        this.f73022h = f;
    }

    /* JADX INFO: renamed from: c */
    private void m80256c() {
        if (this.f73027m) {
            InterfaceC23335a interfaceC23335a = this.f73024j;
            if (interfaceC23335a != null) {
                interfaceC23335a.mo80255b(this.f73028n);
                return;
            }
            return;
        }
        int i = this.f73021g;
        boolean z = i > 0 && this.f73026l - this.f73025k > ((long) i);
        if (!(this.f73016b || z) || this.f73024j == null) {
            return;
        }
        C23329t.m80222e("onViewAbility per " + this.f73028n);
        if (this.f73016b) {
            this.f73024j.mo80254a(this.f73028n);
        } else {
            this.f73024j.mo80255b(this.f73028n);
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC23335a m80257a() {
        return this.f73023i;
    }

    /* JADX INFO: renamed from: b */
    public void m80258b() {
        try {
            synchronized (C23336b.class) {
                try {
                    if (this.f73025k == 0) {
                        this.f73025k = SystemClock.elapsedRealtime();
                    }
                    View view = this.f73015a;
                    if (view != null) {
                        if (new C23338d(view).m80277a(this.f73022h)) {
                            this.f73016b = true;
                        }
                        this.f73026l = SystemClock.elapsedRealtime();
                    }
                    m80256c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
