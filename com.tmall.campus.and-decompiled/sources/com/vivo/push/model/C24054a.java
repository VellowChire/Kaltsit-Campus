package com.vivo.push.model;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.vivo.push.model.a */
/* JADX INFO: compiled from: ConfigItem.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24054a {

    /* JADX INFO: renamed from: a */
    private String f75765a;

    /* JADX INFO: renamed from: b */
    private String f75766b;

    public C24054a(String str, String str2) {
        this.f75765a = str;
        this.f75766b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m83550a() {
        return this.f75765a;
    }

    /* JADX INFO: renamed from: b */
    public final String m83551b() {
        return this.f75766b;
    }

    public final int hashCode() {
        String str = this.f75765a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C24054a.class != obj.getClass()) {
            return false;
        }
        C24054a c24054a = (C24054a) obj;
        String str = this.f75765a;
        if (str == null) {
            if (c24054a.f75765a != null) {
                return false;
            }
        } else if (!str.equals(c24054a.f75765a)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return "ConfigItem{mKey='" + this.f75765a + DinamicTokenizer.TokenSQ + ", mValue='" + this.f75766b + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
