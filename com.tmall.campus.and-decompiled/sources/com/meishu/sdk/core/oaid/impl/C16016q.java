package com.meishu.sdk.core.oaid.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.utils.C16096l;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.q */
/* JADX INFO: compiled from: XiaomiImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16016q implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f60006a;

    /* JADX INFO: renamed from: b */
    public Class<?> f60007b;

    /* JADX INFO: renamed from: c */
    public Object f60008c;

    @SuppressLint({"PrivateApi"})
    public C16016q(Context context) {
        this.f60006a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f60007b = cls;
            this.f60008c = cls.newInstance();
        } catch (Exception unused) {
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        return this.f60008c != null;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f60006a == null || interfaceC15995a == null) {
            return;
        }
        Class<?> cls = this.f60007b;
        if (cls == null || this.f60008c == null) {
            ((C16096l) interfaceC15995a).m71925a(new OAIDException("Xiaomi IdProvider not exists"));
            return;
        }
        try {
            String str = (String) cls.getMethod("getOAID", Context.class).invoke(this.f60008c, this.f60006a);
            if (str == null || str.length() == 0) {
                throw new OAIDException("OAID query failed");
            }
            ((C16096l) interfaceC15995a).m71926a(str);
        } catch (Exception e) {
            ((C16096l) interfaceC15995a).m71925a(e);
        }
    }
}
