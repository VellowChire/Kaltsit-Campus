package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.annotation.SuppressLint;
import android.content.Context;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.p */
/* JADX INFO: compiled from: XiaomiImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17165p implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63060a;

    /* JADX INFO: renamed from: b */
    private Class<?> f63061b;

    /* JADX INFO: renamed from: c */
    private Object f63062c;

    @SuppressLint({"PrivateApi"})
    public C17165p(Context context) {
        this.f63060a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f63061b = cls;
            this.f63062c = cls.newInstance();
        } catch (Exception e) {
            C17169f.m74406a(e);
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        return this.f63062c != null;
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63060a == null || interfaceC17166c == null) {
            return;
        }
        if (this.f63061b == null || this.f63062c == null) {
            interfaceC17166c.mo74331a(new C17168e("Xiaomi IdProvider not exists"));
            return;
        }
        try {
            String strM74405b = m74405b();
            if (strM74405b == null || strM74405b.length() == 0) {
                throw new C17168e("OAID query failed");
            }
            C17169f.m74406a("OAID query success: " + strM74405b);
            interfaceC17166c.mo74332a(strM74405b);
        } catch (Exception e) {
            C17169f.m74406a(e);
            interfaceC17166c.mo74331a(e);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m74405b() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return (String) this.f63061b.getMethod("getOAID", Context.class).invoke(this.f63062c, this.f63060a);
    }
}
