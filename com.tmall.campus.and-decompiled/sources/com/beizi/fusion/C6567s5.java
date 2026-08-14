package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.C6765xi;
import java.io.File;

/* JADX INFO: renamed from: com.beizi.fusion.s5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6567s5 {

    /* JADX INFO: renamed from: a */
    private InterfaceC6628ua f26291a;

    /* JADX INFO: renamed from: c */
    private EnumC6206fm f26293c;

    /* JADX INFO: renamed from: d */
    private String f26294d;

    /* JADX INFO: renamed from: e */
    private byte[] f26295e;

    /* JADX INFO: renamed from: g */
    private File f26297g;

    /* JADX INFO: renamed from: b */
    private final C6428n5 f26292b = C6428n5.m23283a();

    /* JADX INFO: renamed from: f */
    private boolean f26296f = true;

    /* JADX INFO: renamed from: a */
    public C6567s5 m24423a(byte[] bArr) {
        this.f26295e = bArr;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m24429b(String str) {
        this.f26293c = EnumC6206fm.GET;
        this.f26294d = str;
    }

    /* JADX INFO: renamed from: c */
    public void m24430c(String str) {
        this.f26293c = EnumC6206fm.POST;
        this.f26294d = str;
    }

    /* JADX INFO: renamed from: d */
    public void m24431d(String str) {
        this.f26293c = EnumC6206fm.STREAM;
        this.f26294d = str;
    }

    /* JADX INFO: renamed from: a */
    public C6567s5 m24422a(boolean z) {
        this.f26296f = z;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m24428a(String str, String str2) {
        this.f26292b.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m24427a(String str, File file) {
        this.f26293c = EnumC6206fm.DOWNLOAD;
        this.f26294d = str;
        this.f26297g = file;
    }

    /* JADX INFO: renamed from: a */
    public void m24426a(String str) {
        this.f26293c = EnumC6206fm.CACHE_IMAGE;
        this.f26294d = str;
    }

    /* JADX INFO: renamed from: a */
    public C6567s5 m24421a(InterfaceC6628ua interfaceC6628ua) {
        this.f26291a = interfaceC6628ua;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m24425a(Context context) {
        InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(context);
        AbstractRunnableC6572sa abstractRunnableC6572saM22716a = AbstractC6360l9.m22716a(new C6388m9(this.f26294d, this.f26293c, this.f26295e, this.f26292b, this.f26296f), this.f26291a);
        if (abstractRunnableC6572saM22716a != null) {
            if (abstractRunnableC6572saM22716a instanceof C6312jh) {
                ((C6312jh) abstractRunnableC6572saM22716a).m22425a(this.f26297g);
            }
            interfaceC6251hb.mo21093b(abstractRunnableC6572saM22716a);
            return;
        }
        m24420a(C6765xi.a.ERROR_METHOD);
    }

    /* JADX INFO: renamed from: a */
    public AbstractRunnableC6572sa m24424a() {
        AbstractRunnableC6572sa abstractRunnableC6572saM22716a = AbstractC6360l9.m22716a(new C6388m9(this.f26294d, this.f26293c, this.f26295e, this.f26292b, this.f26296f), this.f26291a);
        if (abstractRunnableC6572saM22716a instanceof C6312jh) {
            ((C6312jh) abstractRunnableC6572saM22716a).m22425a(this.f26297g);
        }
        return abstractRunnableC6572saM22716a;
    }

    /* JADX INFO: renamed from: a */
    private void m24420a(InterfaceC6491pc interfaceC6491pc) {
        InterfaceC6628ua interfaceC6628ua = this.f26291a;
        if (interfaceC6628ua != null) {
            interfaceC6628ua.mo19408a(interfaceC6491pc);
        }
    }
}
