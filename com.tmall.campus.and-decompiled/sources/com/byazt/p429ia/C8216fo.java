package com.byazt.p429ia;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.p429ia.InterfaceC8234z;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.ia.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, 88})
public class C8216fo {

    /* JADX INFO: renamed from: a */
    public AbstractC8231vf f35883a;

    /* JADX INFO: renamed from: cz */
    public Looper f35884cz;

    /* JADX INFO: renamed from: dt */
    public C8233y f35885dt;

    /* JADX INFO: renamed from: fo */
    public InterfaceC8218h f35886fo;

    /* JADX INFO: renamed from: g */
    public InterfaceC8221ju f35887g;

    /* JADX INFO: renamed from: h */
    public boolean f35888h;

    /* JADX INFO: renamed from: i */
    public Context f35889i;

    /* JADX INFO: renamed from: lg */
    public boolean f35892lg;

    /* JADX INFO: renamed from: mj */
    public boolean f35893mj;

    /* JADX INFO: renamed from: qa */
    public InterfaceC8234z.a f35894qa;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9139dt f35896vf;

    /* JADX INFO: renamed from: w */
    public boolean f35897w;

    /* JADX INFO: renamed from: y */
    public boolean f35898y;

    /* JADX INFO: renamed from: t */
    public String f35895t = "IESJSBridge";

    /* JADX INFO: renamed from: z */
    public String f35899z = "host";

    /* JADX INFO: renamed from: l */
    public final Set<String> f35891l = new LinkedHashSet();

    /* JADX INFO: renamed from: ju */
    public final Set<String> f35890ju = new LinkedHashSet();

    public C8216fo(InterfaceC9139dt interfaceC9139dt) {
        this.f35896vf = interfaceC9139dt;
    }

    public C8216fo() {
    }

    /* JADX INFO: renamed from: vf */
    public C8216fo m37304vf(AbstractC8231vf abstractC8231vf) {
        this.f35883a = abstractC8231vf;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C8216fo m37305vf(String str) {
        this.f35895t = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C8216fo m37303vf(InterfaceC8222l interfaceC8222l) {
        this.f35885dt = C8233y.m37375vf(interfaceC8222l);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C8216fo m37306vf(boolean z) {
        this.f35897w = z;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C8216fo m37300a(boolean z) {
        this.f35893mj = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C8216fo m37302vf() {
        this.f35892lg = true;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C8213cz m37299a() {
        m37298dt();
        return new C8213cz(this);
    }

    public Context getContext() {
        return this.f35889i;
    }

    /* JADX INFO: renamed from: dt */
    private void m37298dt() {
        if ((this.f35896vf == null && !this.f35888h && this.f35883a == null) || ((TextUtils.isEmpty(this.f35895t) && this.f35896vf != null) || this.f35885dt == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }

    /* JADX INFO: renamed from: t */
    public Looper m37301t() {
        return this.f35884cz;
    }
}
