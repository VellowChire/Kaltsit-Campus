package com.meizu.cloud.pushsdk.handler.p1204a.p1207c;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16664b implements Parcelable {
    public static final Parcelable.Creator<C16664b> CREATOR = new Parcelable.Creator<C16664b>() { // from class: com.meizu.cloud.pushsdk.handler.a.c.b.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16664b createFromParcel(Parcel parcel) {
            return new C16664b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16664b[] newArray(int i) {
            return new C16664b[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f62039a;

    /* JADX INFO: renamed from: b */
    private C16663a f62040b;

    /* JADX INFO: renamed from: c */
    private C16668f f62041c;

    public C16664b() {
    }

    public C16664b(Parcel parcel) {
        this.f62039a = parcel.readString();
        this.f62040b = (C16663a) parcel.readParcelable(C16663a.class.getClassLoader());
        this.f62041c = (C16668f) parcel.readParcelable(C16668f.class.getClassLoader());
    }

    public C16664b(String str, String str2, String str3) {
        this.f62039a = str;
        if (TextUtils.isEmpty(str)) {
            this.f62040b = new C16663a();
            this.f62041c = new C16668f();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f62040b = C16663a.m72999a(jSONObject.getJSONObject("ctl"));
            C16668f c16668fM73055a = C16668f.m73055a(jSONObject.getJSONObject("statics"));
            this.f62041c = c16668fM73055a;
            c16668fM73055a.m73061c(str2);
            this.f62041c.m73064d(str3);
        } catch (JSONException e) {
            this.f62040b = new C16663a();
            this.f62041c = new C16668f();
            DebugLogger.m72305e("ControlMessage", "parse control message error " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static C16664b m73006a(String str) {
        C16664b c16664b = new C16664b();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c16664b.m73008a(C16663a.m72999a(jSONObject.getJSONObject("ctl")));
            c16664b.m73009a(C16668f.m73055a(jSONObject.getJSONObject("statics")));
        } catch (Exception e) {
            DebugLogger.m72305e("ControlMessage", "parse control message error " + e.getMessage());
            c16664b.m73009a(new C16668f());
            c16664b.m73008a(new C16663a());
        }
        return c16664b;
    }

    /* JADX INFO: renamed from: a */
    public C16663a m73007a() {
        return this.f62040b;
    }

    /* JADX INFO: renamed from: a */
    public void m73008a(C16663a c16663a) {
        this.f62040b = c16663a;
    }

    /* JADX INFO: renamed from: a */
    public void m73009a(C16668f c16668f) {
        this.f62041c = c16668f;
    }

    /* JADX INFO: renamed from: b */
    public C16668f m73010b() {
        return this.f62041c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ControlMessage{controlMessage='" + this.f62039a + DinamicTokenizer.TokenSQ + ", control=" + this.f62040b + ", statics=" + this.f62041c + DinamicTokenizer.TokenRBR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f62039a);
        parcel.writeParcelable(this.f62040b, i);
        parcel.writeParcelable(this.f62041c, i);
    }
}
