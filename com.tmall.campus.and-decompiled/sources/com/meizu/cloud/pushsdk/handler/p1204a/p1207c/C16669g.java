package com.meizu.cloud.pushsdk.handler.p1204a.p1207c;

import android.os.Parcel;
import android.os.Parcelable;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c.g */
/* JADX INFO: loaded from: classes5.dex */
public class C16669g implements Parcelable {
    public static final Parcelable.Creator<C16669g> CREATOR = new Parcelable.Creator<C16669g>() { // from class: com.meizu.cloud.pushsdk.handler.a.c.g.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16669g createFromParcel(Parcel parcel) {
            return new C16669g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16669g[] newArray(int i) {
            return new C16669g[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private int f62068a;

    /* JADX INFO: renamed from: b */
    private boolean f62069b;

    /* JADX INFO: renamed from: c */
    private List<String> f62070c;

    /* JADX INFO: renamed from: d */
    private C16664b f62071d;

    /* JADX INFO: renamed from: e */
    private String f62072e;

    public C16669g(Parcel parcel) {
        this.f62068a = parcel.readInt();
        this.f62069b = parcel.readByte() != 0;
        this.f62070c = parcel.createStringArrayList();
        this.f62071d = (C16664b) parcel.readParcelable(C16664b.class.getClassLoader());
        this.f62072e = parcel.readString();
    }

    public C16669g(String str, String str2, String str3, String str4) {
        this.f62072e = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull("max_size")) {
                this.f62068a = jSONObject.getInt("max_size");
            }
            if (!jSONObject.isNull("wifi_upload")) {
                this.f62069b = jSONObject.getBoolean("wifi_upload");
            }
            if (!jSONObject.isNull("upload_files")) {
                JSONArray jSONArray = jSONObject.getJSONArray("upload_files");
                this.f62070c = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.f62070c.add(jSONArray.getString(i));
                }
            }
        } catch (JSONException e) {
            DebugLogger.m72305e("UploadLogMessage", "parse upload message error " + e.getMessage());
        }
        this.f62071d = new C16664b(str2, str3, str4);
    }

    /* JADX INFO: renamed from: a */
    public int m73068a() {
        return this.f62068a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m73069b() {
        return this.f62069b;
    }

    /* JADX INFO: renamed from: c */
    public List<String> m73070c() {
        return this.f62070c;
    }

    /* JADX INFO: renamed from: d */
    public C16664b m73071d() {
        return this.f62071d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "UploadLogMessage{maxSize=" + this.f62068a + ", wifiUpload=" + this.f62069b + ", fileList=" + this.f62070c + ", controlMessage=" + this.f62071d + ", uploadMessage='" + this.f62072e + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f62068a);
        parcel.writeByte(this.f62069b ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.f62070c);
        parcel.writeParcelable(this.f62071d, i);
        parcel.writeString(this.f62072e);
    }
}
