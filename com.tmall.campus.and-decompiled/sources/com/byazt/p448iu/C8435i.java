package com.byazt.p448iu;

import android.graphics.Path;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7357t;
import com.byazt.p302ci.C7359w;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8982y;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.iu.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 73})
public class C8435i implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final Path.FillType f37102a;

    /* JADX INFO: renamed from: dt */
    public final C7349dt f37103dt;

    /* JADX INFO: renamed from: fo */
    public final boolean f37104fo;

    /* JADX INFO: renamed from: g */
    public final C7348a f37105g;

    /* JADX INFO: renamed from: i */
    public final C7359w f37106i;

    /* JADX INFO: renamed from: mj */
    public final String f37107mj;

    /* JADX INFO: renamed from: t */
    public final C7357t f37108t;

    /* JADX INFO: renamed from: vf */
    public final EnumC8440mj f37109vf;

    /* JADX INFO: renamed from: w */
    public final C7359w f37110w;

    /* JADX INFO: renamed from: y */
    public final C7348a f37111y;

    public C8435i(String str, EnumC8440mj enumC8440mj, Path.FillType fillType, C7357t c7357t, C7349dt c7349dt, C7359w c7359w, C7359w c7359w2, C7348a c7348a, C7348a c7348a2, boolean z) {
        this.f37109vf = enumC8440mj;
        this.f37102a = fillType;
        this.f37108t = c7357t;
        this.f37103dt = c7349dt;
        this.f37106i = c7359w;
        this.f37110w = c7359w2;
        this.f37107mj = str;
        this.f37111y = c7348a;
        this.f37105g = c7348a2;
        this.f37104fo = z;
    }

    /* JADX INFO: renamed from: vf */
    public String m38556vf() {
        return this.f37107mj;
    }

    /* JADX INFO: renamed from: a */
    public EnumC8440mj m38551a() {
        return this.f37109vf;
    }

    /* JADX INFO: renamed from: t */
    public Path.FillType m38555t() {
        return this.f37102a;
    }

    /* JADX INFO: renamed from: dt */
    public C7357t m38552dt() {
        return this.f37108t;
    }

    /* JADX INFO: renamed from: i */
    public C7349dt m38553i() {
        return this.f37103dt;
    }

    /* JADX INFO: renamed from: w */
    public C7359w m38557w() {
        return this.f37106i;
    }

    /* JADX INFO: renamed from: mj */
    public C7359w m38554mj() {
        return this.f37110w;
    }

    /* JADX INFO: renamed from: y */
    public boolean m38558y() {
        return this.f37104fo;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8982y(c8318y, c8317w, abstractC7487t, this);
    }
}
