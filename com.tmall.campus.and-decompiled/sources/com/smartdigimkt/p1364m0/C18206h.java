package com.smartdigimkt.p1364m0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.smartdigimkt.p1315e0.AbstractC17743a;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1315e0.C17776t;
import com.smartdigimkt.p1315e0.SurfaceHolderCallbackC17760i0;
import com.smartdigimkt.p1370n0.C18301c;
import com.smartdigimkt.p1376o0.C18382n;
import com.smartdigimkt.p1382p0.C18429d;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.m0.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18206h extends AbstractC17743a implements Handler.Callback {

    /* JADX INFO: renamed from: i */
    public final C18203e f67623i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC18205g f67624j;

    /* JADX INFO: renamed from: k */
    public final Handler f67625k;

    /* JADX INFO: renamed from: l */
    public final C17776t f67626l;

    /* JADX INFO: renamed from: m */
    public final C18204f f67627m;

    /* JADX INFO: renamed from: n */
    public final C18201c[] f67628n;

    /* JADX INFO: renamed from: o */
    public final long[] f67629o;

    /* JADX INFO: renamed from: p */
    public int f67630p;

    /* JADX INFO: renamed from: q */
    public int f67631q;

    /* JADX INFO: renamed from: r */
    public InterfaceC18202d f67632r;

    /* JADX INFO: renamed from: s */
    public boolean f67633s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18206h(SurfaceHolderCallbackC17760i0 surfaceHolderCallbackC17760i0, Looper looper) {
        super(4);
        C18203e c18203e = C18203e.f67621a;
        this.f67624j = surfaceHolderCallbackC17760i0;
        this.f67625k = looper == null ? null : new Handler(looper, this);
        this.f67623i = c18203e;
        this.f67626l = new C17776t();
        this.f67627m = new C18204f();
        this.f67628n = new C18201c[5];
        this.f67629o = new long[5];
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    public final int mo76632a(C17775s c17775s) {
        this.f67623i.getClass();
        String str = c17775s.f65788f;
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return c17775s.f65791i == null ? 4 : 2;
        }
        return 0;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: d */
    public final boolean mo76639d() {
        return this.f67633s;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: e */
    public final boolean mo76640e() {
        return true;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: f */
    public final void mo76641f() {
        Arrays.fill(this.f67628n, (Object) null);
        this.f67630p = 0;
        this.f67631q = 0;
        this.f67632r = null;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        this.f67624j.mo76678a((C18201c) message.obj);
        return true;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    public final void mo76637a(C17775s[] c17775sArr, long j) {
        InterfaceC18202d c18382n;
        C18203e c18203e = this.f67623i;
        C17775s c17775s = c17775sArr[0];
        c18203e.getClass();
        String str = c17775s.f65788f;
        str.getClass();
        switch (str) {
            case "application/id3":
                c18382n = new C18382n();
                break;
            case "application/x-emsg":
                c18382n = new C18301c();
                break;
            case "application/x-scte35":
                c18382n = new C18429d();
                break;
            default:
                throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
        }
        this.f67632r = c18382n;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    public final void mo76635a(long j, long j2) {
        if (!this.f67633s && this.f67631q < 5) {
            this.f67627m.m77008a();
            if (m76633a(this.f67626l, this.f67627m, false) == -4) {
                if (this.f67627m.m77009b(4)) {
                    this.f67633s = true;
                } else if (!this.f67627m.m77009b(Integer.MIN_VALUE)) {
                    C18204f c18204f = this.f67627m;
                    c18204f.f67622f = this.f67626l.f65809a.f65792j;
                    c18204f.f66569c.flip();
                    int i = (this.f67630p + this.f67631q) % 5;
                    this.f67628n[i] = this.f67632r.mo77273a(this.f67627m);
                    this.f67629o[i] = this.f67627m.f66570d;
                    this.f67631q++;
                }
            }
        }
        if (this.f67631q > 0) {
            long[] jArr = this.f67629o;
            int i2 = this.f67630p;
            if (jArr[i2] <= j) {
                C18201c c18201c = this.f67628n[i2];
                Handler handler = this.f67625k;
                if (handler != null) {
                    handler.obtainMessage(0, c18201c).sendToTarget();
                } else {
                    this.f67624j.mo76678a(c18201c);
                }
                C18201c[] c18201cArr = this.f67628n;
                int i3 = this.f67630p;
                c18201cArr[i3] = null;
                this.f67630p = (i3 + 1) % 5;
                this.f67631q--;
            }
        }
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    public final void mo76636a(long j, boolean z) {
        Arrays.fill(this.f67628n, (Object) null);
        this.f67630p = 0;
        this.f67631q = 0;
        this.f67633s = false;
    }
}
