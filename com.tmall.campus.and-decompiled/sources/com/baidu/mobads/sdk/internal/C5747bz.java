package com.baidu.mobads.sdk.internal;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bz */
/* JADX INFO: loaded from: classes2.dex */
public class C5747bz implements Parcelable {

    /* JADX INFO: renamed from: a */
    public static final String f21368a = "MD5";

    /* JADX INFO: renamed from: b */
    public static final Parcelable.Creator<C5747bz> f21369b = new C5749ca();

    /* JADX INFO: renamed from: c */
    private JSONObject f21370c;

    /* JADX INFO: renamed from: d */
    private double f21371d;

    /* JADX INFO: renamed from: e */
    private String f21372e;

    /* JADX INFO: renamed from: f */
    private String f21373f;

    /* JADX INFO: renamed from: g */
    private String f21374g;

    /* JADX INFO: renamed from: h */
    private int f21375h;

    /* JADX INFO: renamed from: i */
    private int f21376i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public /* synthetic */ C5747bz(Parcel parcel, C5749ca c5749ca) {
        this(parcel);
    }

    public C5747bz(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f21370c = jSONObject;
            this.f21371d = jSONObject.getDouble("version");
            this.f21372e = this.f21370c.getString("url");
            this.f21373f = this.f21370c.getString("sign");
            this.f21376i = 1;
            this.f21374g = "";
            this.f21375h = 0;
        } catch (JSONException unused) {
            this.f21376i = 0;
        }
        this.f21376i = m18325c() == null ? 0 : 1;
    }

    public C5747bz(C5747bz c5747bz, String str, Boolean bool) {
        this.f21371d = c5747bz.m18324b();
        this.f21372e = c5747bz.m18325c();
        this.f21373f = c5747bz.m18326d();
        this.f21376i = c5747bz.m18323a().booleanValue() ? 1 : 0;
        this.f21374g = str;
        this.f21375h = bool.booleanValue() ? 1 : 0;
    }

    private C5747bz(Parcel parcel) {
        this.f21373f = parcel.readString();
        this.f21376i = parcel.readInt();
        this.f21372e = parcel.readString();
        this.f21371d = parcel.readDouble();
        this.f21374g = parcel.readString();
        this.f21375h = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    public Boolean m18323a() {
        return Boolean.valueOf(this.f21376i == 1);
    }

    /* JADX INFO: renamed from: b */
    public double m18324b() {
        return this.f21371d;
    }

    /* JADX INFO: renamed from: c */
    public String m18325c() {
        return C5773cs.m18423a().m18432c(this.f21372e);
    }

    /* JADX INFO: renamed from: d */
    public String m18326d() {
        return this.f21373f;
    }

    /* JADX INFO: renamed from: e */
    public String m18327e() {
        return this.f21374g;
    }

    /* JADX INFO: renamed from: f */
    public Boolean m18328f() {
        return Boolean.valueOf(this.f21375h == 1);
    }

    public String toString() {
        return this.f21370c.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f21373f);
        parcel.writeInt(this.f21376i);
        parcel.writeString(this.f21372e);
        parcel.writeDouble(this.f21371d);
        parcel.writeString(this.f21374g);
        parcel.writeInt(this.f21375h);
    }
}
