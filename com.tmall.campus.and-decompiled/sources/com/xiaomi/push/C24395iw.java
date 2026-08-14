package com.xiaomi.push;

import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: com.xiaomi.push.iw */
/* JADX INFO: loaded from: classes8.dex */
public class C24395iw {

    /* JADX INFO: renamed from: a */
    public AbstractC24401jb f77734a;

    /* JADX INFO: renamed from: a */
    public final C24408ji f77735a;

    /* JADX INFO: renamed from: a */
    public final ByteArrayOutputStream f77736a;

    public C24395iw(InterfaceC24403jd interfaceC24403jd) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f77736a = byteArrayOutputStream;
        C24408ji c24408ji = new C24408ji(byteArrayOutputStream);
        this.f77735a = c24408ji;
        this.f77734a = interfaceC24403jd.mo85826a(c24408ji);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m85787a(InterfaceC24389iq interfaceC24389iq) {
        this.f77736a.reset();
        interfaceC24389iq.mo84786b(this.f77734a);
        return this.f77736a.toByteArray();
    }
}
