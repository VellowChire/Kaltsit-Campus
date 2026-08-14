package com.meizu.cloud.pushsdk.handler.p1204a.p1207c;

import android.os.Parcel;
import android.os.Parcelable;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c.f */
/* JADX INFO: loaded from: classes5.dex */
public class C16668f implements Parcelable {
    public static final Parcelable.Creator<C16668f> CREATOR = new Parcelable.Creator<C16668f>() { // from class: com.meizu.cloud.pushsdk.handler.a.c.f.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16668f createFromParcel(Parcel parcel) {
            return new C16668f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16668f[] newArray(int i) {
            return new C16668f[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f62063a;

    /* JADX INFO: renamed from: b */
    private String f62064b;

    /* JADX INFO: renamed from: c */
    private boolean f62065c;

    /* JADX INFO: renamed from: d */
    private String f62066d;

    /* JADX INFO: renamed from: e */
    private String f62067e;

    public C16668f() {
        this.f62065c = false;
    }

    public C16668f(Parcel parcel) {
        this.f62065c = false;
        this.f62063a = parcel.readString();
        this.f62064b = parcel.readString();
        this.f62065c = parcel.readByte() != 0;
        this.f62066d = parcel.readString();
        this.f62067e = parcel.readString();
    }

    /* JADX INFO: renamed from: a */
    public static C16668f m73055a(JSONObject jSONObject) {
        String str;
        C16668f c16668f = new C16668f();
        if (jSONObject != null) {
            try {
                if (!jSONObject.isNull("taskId")) {
                    c16668f.m73057a(jSONObject.getString("taskId"));
                }
                if (!jSONObject.isNull("time")) {
                    c16668f.m73060b(jSONObject.getString("time"));
                }
                if (!jSONObject.isNull("pushExtra")) {
                    c16668f.m73058a(jSONObject.getInt("pushExtra") == 0);
                }
            } catch (JSONException e) {
                str = " parse statics message error " + e.getMessage();
                DebugLogger.m72305e("statics", str);
            }
            return c16668f;
        }
        str = "no control statics can parse ";
        DebugLogger.m72305e("statics", str);
        return c16668f;
    }

    /* JADX INFO: renamed from: a */
    public String m73056a() {
        return this.f62063a;
    }

    /* JADX INFO: renamed from: a */
    public void m73057a(String str) {
        this.f62063a = str;
    }

    /* JADX INFO: renamed from: a */
    public void m73058a(boolean z) {
        this.f62065c = z;
    }

    /* JADX INFO: renamed from: b */
    public String m73059b() {
        return this.f62064b;
    }

    /* JADX INFO: renamed from: b */
    public void m73060b(String str) {
        this.f62064b = str;
    }

    /* JADX INFO: renamed from: c */
    public void m73061c(String str) {
        this.f62066d = str;
    }

    /* JADX INFO: renamed from: c */
    public boolean m73062c() {
        return this.f62065c;
    }

    /* JADX INFO: renamed from: d */
    public String m73063d() {
        return this.f62066d;
    }

    /* JADX INFO: renamed from: d */
    public void m73064d(String str) {
        this.f62067e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public String m73065e() {
        return this.f62067e;
    }

    public String toString() {
        return "Statics{taskId='" + this.f62063a + DinamicTokenizer.TokenSQ + ", time='" + this.f62064b + DinamicTokenizer.TokenSQ + ", pushExtra=" + this.f62065c + ", deviceId='" + this.f62066d + DinamicTokenizer.TokenSQ + ", seqId='" + this.f62067e + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f62063a);
        parcel.writeString(this.f62064b);
        parcel.writeByte(this.f62065c ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f62066d);
        parcel.writeString(this.f62067e);
    }
}
