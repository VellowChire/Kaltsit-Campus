package com.byazt.p448iu;

import android.graphics.PointF;
import com.byazt.p302ci.C7359w;
import com.byazt.p302ci.InterfaceC7354ju;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8981w;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.iu.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 63})
public class C8429a implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7354ju<PointF, PointF> f37064a;

    /* JADX INFO: renamed from: dt */
    public final boolean f37065dt;

    /* JADX INFO: renamed from: i */
    public final boolean f37066i;

    /* JADX INFO: renamed from: t */
    public final C7359w f37067t;

    /* JADX INFO: renamed from: vf */
    public final String f37068vf;

    public C8429a(String str, InterfaceC7354ju<PointF, PointF> interfaceC7354ju, C7359w c7359w, boolean z, boolean z2) {
        this.f37068vf = str;
        this.f37064a = interfaceC7354ju;
        this.f37067t = c7359w;
        this.f37065dt = z;
        this.f37066i = z2;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8981w(c8318y, abstractC7487t, this);
    }

    /* JADX INFO: renamed from: vf */
    public String m38520vf() {
        return this.f37068vf;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7354ju<PointF, PointF> m38516a() {
        return this.f37064a;
    }

    /* JADX INFO: renamed from: t */
    public C7359w m38519t() {
        return this.f37067t;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m38517dt() {
        return this.f37065dt;
    }

    /* JADX INFO: renamed from: i */
    public boolean m38518i() {
        return this.f37066i;
    }
}
