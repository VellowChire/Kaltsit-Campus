package com.meizu.cloud.pushsdk.handler.p1204a.p1207c;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c.h */
/* JADX INFO: loaded from: classes5.dex */
public class C16670h implements Parcelable {
    public static final Parcelable.Creator<C16670h> CREATOR = new Parcelable.Creator<C16670h>() { // from class: com.meizu.cloud.pushsdk.handler.a.c.h.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16670h createFromParcel(Parcel parcel) {
            return new C16670h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16670h[] newArray(int i) {
            return new C16670h[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private C16664b f62073a;

    /* JADX INFO: renamed from: b */
    private String f62074b;

    /* JADX INFO: renamed from: c */
    private int f62075c;

    public C16670h(Parcel parcel) {
        this.f62073a = (C16664b) parcel.readParcelable(C16664b.class.getClassLoader());
        this.f62074b = parcel.readString();
        this.f62075c = parcel.readInt();
    }

    public C16670h(String str, String str2, String str3, String str4, String str5) {
        this.f62074b = str2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull(RemoteMessageConst.Notification.NOTIFY_ID)) {
                this.f62075c = jSONObject.getInt(RemoteMessageConst.Notification.NOTIFY_ID);
            }
        } catch (JSONException e) {
            DebugLogger.m72305e("WithDrawMessage", "parse WithDrawMessage error " + e.getMessage());
        }
        this.f62073a = new C16664b(str3, str4, str5);
    }

    /* JADX INFO: renamed from: a */
    public C16664b m73074a() {
        return this.f62073a;
    }

    /* JADX INFO: renamed from: b */
    public int m73075b() {
        return this.f62075c;
    }

    /* JADX INFO: renamed from: c */
    public String m73076c() {
        return this.f62074b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "WithDrawMessage{controlMessage=" + this.f62073a + ", revokePackageName='" + this.f62074b + DinamicTokenizer.TokenSQ + ", notifyId=" + this.f62075c + DinamicTokenizer.TokenRBR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f62073a, i);
        parcel.writeString(this.f62074b);
        parcel.writeInt(this.f62075c);
    }
}
