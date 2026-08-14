package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.InterfaceC6307jc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;

/* JADX INFO: renamed from: com.beizi.fusion.ca */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6110ca implements InterfaceC6196fc, InterfaceC6785ya {

    /* JADX INFO: renamed from: a */
    protected C6784y9 f23357a;

    /* JADX INFO: renamed from: b */
    protected NativeModel f23358b;

    /* JADX INFO: renamed from: c */
    protected Context f23359c;

    /* JADX INFO: renamed from: d */
    protected String f23360d;

    /* JADX INFO: renamed from: e */
    protected InterfaceC6307jc.a f23361e;

    @Override // com.beizi.fusion.InterfaceC6196fc
    /* JADX INFO: renamed from: a */
    public void mo20437a(Context context, NativeModel nativeModel, String str) {
        this.f23359c = context;
        this.f23357a = mo20436a();
        this.f23358b = nativeModel;
        this.f23360d = str;
    }

    @Override // com.beizi.fusion.InterfaceC6785ya
    /* JADX INFO: renamed from: d */
    public InterfaceC6757xa mo20438d() {
        return this.f23357a;
    }

    /* JADX INFO: renamed from: a */
    public C6784y9 mo20436a() {
        return new C6784y9();
    }
}
