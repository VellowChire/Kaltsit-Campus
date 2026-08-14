package com.byazt.p448iu;

import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7357t;
import com.byazt.p302ci.C7359w;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8436jq;
import com.byazt.p527mr.C8968g;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.iu.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 80})
public class C8445w implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final EnumC8440mj f37161a;

    /* JADX INFO: renamed from: dt */
    public final C7349dt f37162dt;

    /* JADX INFO: renamed from: fo */
    public final float f37163fo;

    /* JADX INFO: renamed from: g */
    public final C8436jq.a f37164g;

    /* JADX INFO: renamed from: i */
    public final C7359w f37165i;

    /* JADX INFO: renamed from: ju */
    public final boolean f37166ju;

    /* JADX INFO: renamed from: l */
    public final C7348a f37167l;

    /* JADX INFO: renamed from: mj */
    public final C7348a f37168mj;

    /* JADX INFO: renamed from: t */
    public final C7357t f37169t;

    /* JADX INFO: renamed from: vf */
    public final String f37170vf;

    /* JADX INFO: renamed from: w */
    public final C7359w f37171w;

    /* JADX INFO: renamed from: y */
    public final C8436jq.vf f37172y;

    /* JADX INFO: renamed from: z */
    public final List<C7348a> f37173z;

    public C8445w(String str, EnumC8440mj enumC8440mj, C7357t c7357t, C7349dt c7349dt, C7359w c7359w, C7359w c7359w2, C7348a c7348a, C8436jq.vf vfVar, C8436jq.a aVar, float f, List<C7348a> list, C7348a c7348a2, boolean z) {
        this.f37170vf = str;
        this.f37161a = enumC8440mj;
        this.f37169t = c7357t;
        this.f37162dt = c7349dt;
        this.f37165i = c7359w;
        this.f37171w = c7359w2;
        this.f37168mj = c7348a;
        this.f37172y = vfVar;
        this.f37164g = aVar;
        this.f37163fo = f;
        this.f37173z = list;
        this.f37167l = c7348a2;
        this.f37166ju = z;
    }

    /* JADX INFO: renamed from: vf */
    public String m38602vf() {
        return this.f37170vf;
    }

    /* JADX INFO: renamed from: a */
    public EnumC8440mj m38593a() {
        return this.f37161a;
    }

    /* JADX INFO: renamed from: t */
    public C7357t m38601t() {
        return this.f37169t;
    }

    /* JADX INFO: renamed from: dt */
    public C7349dt m38594dt() {
        return this.f37162dt;
    }

    /* JADX INFO: renamed from: i */
    public C7359w m38597i() {
        return this.f37165i;
    }

    /* JADX INFO: renamed from: w */
    public C7359w m38603w() {
        return this.f37171w;
    }

    /* JADX INFO: renamed from: mj */
    public C7348a m38600mj() {
        return this.f37168mj;
    }

    /* JADX INFO: renamed from: y */
    public C8436jq.vf m38604y() {
        return this.f37172y;
    }

    /* JADX INFO: renamed from: g */
    public C8436jq.a m38596g() {
        return this.f37164g;
    }

    /* JADX INFO: renamed from: fo */
    public List<C7348a> m38595fo() {
        return this.f37173z;
    }

    /* JADX INFO: renamed from: z */
    public C7348a m38605z() {
        return this.f37167l;
    }

    /* JADX INFO: renamed from: l */
    public float m38599l() {
        return this.f37163fo;
    }

    /* JADX INFO: renamed from: ju */
    public boolean m38598ju() {
        return this.f37166ju;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8968g(c8318y, abstractC7487t, this);
    }
}
