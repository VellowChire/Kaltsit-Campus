package com.meizu.cloud.pushsdk.handler.p1204a.p1207c;

import android.os.Parcel;
import android.os.Parcelable;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16663a implements Parcelable {
    public static final Parcelable.Creator<C16663a> CREATOR = new Parcelable.Creator<C16663a>() { // from class: com.meizu.cloud.pushsdk.handler.a.c.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16663a createFromParcel(Parcel parcel) {
            return new C16663a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16663a[] newArray(int i) {
            return new C16663a[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private int f62036a;

    /* JADX INFO: renamed from: b */
    private int f62037b;

    /* JADX INFO: renamed from: c */
    private int f62038c;

    public C16663a() {
    }

    public C16663a(Parcel parcel) {
        this.f62036a = parcel.readInt();
        this.f62037b = parcel.readInt();
        this.f62038c = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    public static C16663a m72999a(JSONObject jSONObject) {
        String str;
        C16663a c16663a = new C16663a();
        if (jSONObject != null) {
            try {
                if (!jSONObject.isNull("pushType")) {
                    c16663a.m73001a(jSONObject.getInt("pushType"));
                }
                if (!jSONObject.isNull("cached")) {
                    c16663a.m73002b(jSONObject.getInt("cached"));
                }
                if (!jSONObject.isNull("cacheNum")) {
                    c16663a.m73003c(jSONObject.getInt("cacheNum"));
                }
            } catch (JSONException e) {
                str = " parse control message error " + e.getMessage();
                DebugLogger.m72305e("ctl", str);
            }
            return c16663a;
        }
        str = "no control message can parse ";
        DebugLogger.m72305e("ctl", str);
        return c16663a;
    }

    /* JADX INFO: renamed from: a */
    public int m73000a() {
        return this.f62036a;
    }

    /* JADX INFO: renamed from: a */
    public void m73001a(int i) {
        this.f62036a = i;
    }

    /* JADX INFO: renamed from: b */
    public void m73002b(int i) {
        this.f62037b = i;
    }

    /* JADX INFO: renamed from: c */
    public void m73003c(int i) {
        this.f62038c = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "Control{pushType=" + this.f62036a + ", cached=" + this.f62037b + ", cacheNum=" + this.f62038c + DinamicTokenizer.TokenRBR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f62036a);
        parcel.writeInt(this.f62037b);
        parcel.writeInt(this.f62038c);
    }
}
