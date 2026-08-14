package com.anythink.core.common.p145l.p151d;

import android.content.Context;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.IATBaseAdAdapter;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.p147b.p148a.InterfaceC4826b;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b;

/* JADX INFO: renamed from: com.anythink.core.common.l.d.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4834a {

    /* JADX INFO: renamed from: a */
    private Context f14789a;

    /* JADX INFO: renamed from: b */
    private BaseAd f14790b;

    /* JADX INFO: renamed from: c */
    private C4672n f14791c;

    /* JADX INFO: renamed from: d */
    private ATNativeAdCustomRender f14792d;

    /* JADX INFO: renamed from: e */
    private InterfaceC4838b f14793e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4826b f14794f;

    /* JADX INFO: renamed from: g */
    private boolean f14795g;

    /* JADX INFO: renamed from: h */
    private C4835b f14796h;

    /* JADX INFO: renamed from: i */
    private int f14797i;

    /* JADX INFO: renamed from: j */
    private int f14798j;

    public /* synthetic */ C4834a(byte b) {
        this();
    }

    private C4834a() {
    }

    /* JADX INFO: renamed from: a */
    public final Context m11465a() {
        return this.f14789a;
    }

    /* JADX INFO: renamed from: b */
    public final BaseAd m11467b() {
        return this.f14790b;
    }

    /* JADX INFO: renamed from: c */
    public final ATNativeAdCustomRender m11468c() {
        return this.f14792d;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC4838b m11469d() {
        return this.f14793e;
    }

    /* JADX INFO: renamed from: e */
    public final int m11470e() {
        C4835b c4835b = this.f14796h;
        if (c4835b != null) {
            return c4835b.m11498e();
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    private int m11463l() {
        C4835b c4835b = this.f14796h;
        if (c4835b != null) {
            return c4835b.m11495b();
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public final IATBaseAdAdapter m11471f() {
        C4835b c4835b = this.f14796h;
        if (c4835b != null) {
            return c4835b.m11511r();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final C4672n m11472g() {
        return this.f14791c;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m11473h() {
        return this.f14795g;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC4826b m11474i() {
        return this.f14794f;
    }

    /* JADX INFO: renamed from: a */
    public final void m11466a(C4835b c4835b) {
        this.f14796h = c4835b;
    }

    /* JADX INFO: renamed from: a */
    public final int m11464a(String str) {
        C4835b c4835b = this.f14796h;
        return Math.max(c4835b != null ? ((Integer) c4835b.m11491a(str, 5)).intValue() : 5, 3);
    }

    /* JADX INFO: renamed from: j */
    public final int m11475j() {
        return this.f14797i;
    }

    /* JADX INFO: renamed from: k */
    public final int m11476k() {
        return this.f14798j;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.l.d.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private Context f14799a;

        /* JADX INFO: renamed from: b */
        private BaseAd f14800b;

        /* JADX INFO: renamed from: c */
        private C4672n f14801c;

        /* JADX INFO: renamed from: d */
        private ATNativeAdCustomRender f14802d;

        /* JADX INFO: renamed from: e */
        private InterfaceC4838b f14803e;

        /* JADX INFO: renamed from: f */
        private InterfaceC4826b f14804f;

        /* JADX INFO: renamed from: g */
        private boolean f14805g;

        /* JADX INFO: renamed from: h */
        private int f14806h;

        /* JADX INFO: renamed from: i */
        private int f14807i;

        /* JADX INFO: renamed from: a */
        public final a m11478a(Context context) {
            this.f14799a = context;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11480a(BaseAd baseAd) {
            this.f14800b = baseAd;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11479a(ATNativeAdCustomRender aTNativeAdCustomRender) {
            this.f14802d = aTNativeAdCustomRender;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11483a(InterfaceC4838b interfaceC4838b) {
            this.f14803e = interfaceC4838b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11481a(C4672n c4672n) {
            this.f14801c = c4672n;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11484a(boolean z) {
            this.f14805g = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11482a(InterfaceC4826b interfaceC4826b) {
            this.f14804f = interfaceC4826b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11477a(int i) {
            this.f14806h = i;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m11486b(int i) {
            this.f14807i = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C4834a m11485a() {
            C4834a c4834a = new C4834a((byte) 0);
            c4834a.f14789a = this.f14799a;
            c4834a.f14790b = this.f14800b;
            c4834a.f14792d = this.f14802d;
            c4834a.f14793e = this.f14803e;
            c4834a.f14794f = this.f14804f;
            c4834a.f14791c = this.f14801c;
            c4834a.f14795g = this.f14805g;
            c4834a.f14797i = this.f14806h;
            c4834a.f14798j = this.f14807i;
            return c4834a;
        }
    }
}
