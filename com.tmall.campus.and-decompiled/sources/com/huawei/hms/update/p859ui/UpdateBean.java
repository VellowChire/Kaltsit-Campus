package com.huawei.hms.update.p859ui;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class UpdateBean implements Serializable {

    /* JADX INFO: renamed from: a */
    public boolean f53672a;

    /* JADX INFO: renamed from: b */
    public String f53673b;

    /* JADX INFO: renamed from: c */
    public int f53674c;

    /* JADX INFO: renamed from: d */
    public String f53675d;

    /* JADX INFO: renamed from: e */
    public String f53676e;

    /* JADX INFO: renamed from: f */
    public ArrayList f53677f;

    /* JADX INFO: renamed from: g */
    public boolean f53678g = true;

    /* JADX INFO: renamed from: a */
    public static <T> T m57355a(T t) {
        return t;
    }

    /* JADX INFO: renamed from: a */
    public String m57356a() {
        return (String) m57355a(this.f53675d);
    }

    /* JADX INFO: renamed from: b */
    public String m57357b() {
        return (String) m57355a(this.f53673b);
    }

    /* JADX INFO: renamed from: c */
    public int m57358c() {
        return ((Integer) m57355a(Integer.valueOf(this.f53674c))).intValue();
    }

    /* JADX INFO: renamed from: d */
    public boolean m57359d() {
        return ((Boolean) m57355a(Boolean.valueOf(this.f53672a))).booleanValue();
    }

    public String getClientAppName() {
        return (String) m57355a(this.f53676e);
    }

    public ArrayList getTypeList() {
        return (ArrayList) m57355a(this.f53677f);
    }

    public boolean isNeedConfirm() {
        return ((Boolean) m57355a(Boolean.valueOf(this.f53678g))).booleanValue();
    }

    public void setClientAppId(String str) {
        this.f53675d = str;
    }

    public void setClientAppName(String str) {
        this.f53676e = str;
    }

    public void setClientPackageName(String str) {
        this.f53673b = str;
    }

    public void setClientVersionCode(int i) {
        this.f53674c = i;
    }

    public void setHmsOrApkUpgrade(boolean z) {
        this.f53672a = z;
    }

    public void setNeedConfirm(boolean z) {
        this.f53678g = z;
    }

    public void setTypeList(ArrayList arrayList) {
        this.f53677f = arrayList;
    }
}
