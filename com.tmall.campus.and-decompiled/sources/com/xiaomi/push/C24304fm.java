package com.xiaomi.push;

import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.fm */
/* JADX INFO: loaded from: classes8.dex */
public class C24304fm implements Cloneable {

    /* JADX INFO: renamed from: b */
    public static final String f76691b = C24169af.f76048a;

    /* JADX INFO: renamed from: c */
    public static String f76692c;

    /* JADX INFO: renamed from: a */
    public int f76693a;

    /* JADX INFO: renamed from: a */
    public boolean f76694a = AbstractC24303fl.f76671a;

    /* JADX INFO: renamed from: b */
    public boolean f76695b = true;

    /* JADX INFO: renamed from: d */
    public String f76696d;

    /* JADX INFO: renamed from: e */
    public String f76697e;

    /* JADX INFO: renamed from: f */
    public String f76698f;

    public C24304fm(Map<String, Integer> map, int i, String str, InterfaceC24307fp interfaceC24307fp) {
        m84919a(map, i, str, interfaceC24307fp);
    }

    /* JADX INFO: renamed from: a */
    public static final String m84916a() {
        String str = f76692c;
        return str != null ? str : C24166ac.m84017a() ? "sandbox.xmpush.xiaomi.com" : C24166ac.m84018b() ? f76691b : "app.chat.xiaomi.net";
    }

    /* JADX INFO: renamed from: a */
    public static final void m84917a(String str) {
        f76692c = str;
    }

    /* JADX INFO: renamed from: a */
    public int m84918a() {
        return this.f76693a;
    }

    /* JADX INFO: renamed from: a */
    public final void m84919a(Map<String, Integer> map, int i, String str, InterfaceC24307fp interfaceC24307fp) {
        this.f76693a = i;
        this.f76696d = str;
    }

    /* JADX INFO: renamed from: a */
    public void m84920a(boolean z) {
        this.f76694a = z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m84921a() {
        return this.f76694a;
    }

    /* JADX INFO: renamed from: a */
    public byte[] mo84922a() {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public String m84923b() {
        return this.f76698f;
    }

    /* JADX INFO: renamed from: b */
    public void m84924b(String str) {
        this.f76698f = str;
    }

    /* JADX INFO: renamed from: c */
    public String m84925c() {
        if (this.f76697e == null) {
            this.f76697e = m84916a();
        }
        return this.f76697e;
    }

    /* JADX INFO: renamed from: c */
    public void m84926c(String str) {
        this.f76697e = str;
    }
}
