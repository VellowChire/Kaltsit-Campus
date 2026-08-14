package com.meizu.cloud.pushsdk.handler.p1204a.p1207c;

import android.os.Parcel;
import android.os.Parcelable;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16665c implements Parcelable {
    public static final Parcelable.Creator<C16665c> CREATOR = new Parcelable.Creator<C16665c>() { // from class: com.meizu.cloud.pushsdk.handler.a.c.c.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16665c createFromParcel(Parcel parcel) {
            return new C16665c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16665c[] newArray(int i) {
            return new C16665c[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private MessageV3 f62042a;

    /* JADX INFO: renamed from: b */
    private String f62043b;

    /* JADX INFO: renamed from: c */
    private int f62044c;

    /* JADX INFO: renamed from: d */
    private int f62045d;

    public C16665c(Parcel parcel) {
        this.f62042a = (MessageV3) parcel.readParcelable(MessageV3.class.getClassLoader());
        this.f62043b = parcel.readString();
        this.f62044c = parcel.readInt();
        this.f62045d = parcel.readInt();
    }

    public C16665c(MessageV3 messageV3) {
        this.f62042a = messageV3;
    }

    /* JADX INFO: renamed from: a */
    public MessageV3 m73013a() {
        return this.f62042a;
    }

    /* JADX INFO: renamed from: a */
    public void m73014a(int i) {
        this.f62044c = i;
    }

    /* JADX INFO: renamed from: a */
    public void m73015a(String str) {
        this.f62043b = str;
    }

    /* JADX INFO: renamed from: b */
    public int m73016b() {
        return this.f62044c;
    }

    /* JADX INFO: renamed from: b */
    public void m73017b(int i) {
        this.f62045d = i;
    }

    /* JADX INFO: renamed from: c */
    public int m73018c() {
        return this.f62045d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "NotificationState{messageV3=" + this.f62042a + ", notificationPkg='" + this.f62043b + DinamicTokenizer.TokenSQ + ", notificationId='" + this.f62044c + DinamicTokenizer.TokenSQ + ", state='" + this.f62045d + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f62042a, i);
        parcel.writeString(this.f62043b);
        parcel.writeInt(this.f62044c);
        parcel.writeInt(this.f62045d);
    }
}
