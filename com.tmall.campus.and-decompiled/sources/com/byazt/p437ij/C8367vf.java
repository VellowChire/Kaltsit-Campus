package com.byazt.p437ij;

import android.content.Context;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p575oy.C9416vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ij.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1141, 16})
public class C8367vf extends AbstractViewOnTouchListenerC8137t<PageWebView> {

    /* JADX INFO: renamed from: vf */
    public String f36828vf;

    public C8367vf(Context context) {
        super(context);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public PageWebView mo29260vf() {
        return new PageWebView(this.f35222a);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        ((PageWebView) this.f35261i).setMeta(C9416vf.m44827vf(m36676fo()));
        ((PageWebView) this.f35261i).m38318a(m36676fo());
        ((PageWebView) this.f35261i).setUGenContext(this.f35252g);
        ((PageWebView) this.f35261i).m38319vf();
        ((PageWebView) this.f35261i).m38320vf(this.f36828vf);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        if (str.equals("src")) {
            this.f36828vf = str2;
        }
    }
}
