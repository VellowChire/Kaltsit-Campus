package com.meizu.cloud.pushsdk.notification.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.model.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16716a implements Parcelable {
    public static final Parcelable.Creator<C16716a> CREATOR = new Parcelable.Creator<C16716a>() { // from class: com.meizu.cloud.pushsdk.notification.model.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16716a createFromParcel(Parcel parcel) {
            return new C16716a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16716a[] newArray(int i) {
            return new C16716a[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private int f62102a;

    /* JADX INFO: renamed from: b */
    private String f62103b;

    public C16716a() {
        this.f62102a = 0;
    }

    public C16716a(Parcel parcel) {
        this.f62102a = 0;
        this.f62102a = parcel.readInt();
        this.f62103b = parcel.readString();
    }

    /* JADX INFO: renamed from: a */
    public static C16716a m73191a(MessageV3 messageV3) {
        C16716a c16716aM73195c;
        try {
            c16716aM73195c = !TextUtils.isEmpty(messageV3.getNotificationMessage()) ? m73192a(new JSONObject(messageV3.getNotificationMessage()).getJSONObject("data").getJSONObject("extra").getJSONObject(BQCCameraParam.VALUE_NO)) : null;
        } catch (Exception e) {
            DebugLogger.m72305e("NotifyOption", "parse flyme NotifyOption setting error " + e.getMessage() + " so get from notificationMessage");
            c16716aM73195c = m73195c(messageV3.getNotificationMessage());
        }
        DebugLogger.m72307i("NotifyOption", "current notify option is " + c16716aM73195c);
        return c16716aM73195c;
    }

    /* JADX INFO: renamed from: a */
    public static C16716a m73192a(JSONObject jSONObject) {
        String str;
        C16716a c16716a = new C16716a();
        if (jSONObject != null) {
            try {
                if (!jSONObject.isNull("ni")) {
                    c16716a.m73197a(jSONObject.getInt("ni"));
                }
                if (!jSONObject.isNull("nk")) {
                    c16716a.m73198a(jSONObject.getString("nk"));
                }
            } catch (JSONException e) {
                str = "parse json obj error " + e.getMessage();
                DebugLogger.m72305e("NotifyOption", str);
            }
            return c16716a;
        }
        str = "no such tag NotifyOption";
        DebugLogger.m72305e("NotifyOption", str);
        return c16716a;
    }

    /* JADX INFO: renamed from: b */
    public static int m73193b(MessageV3 messageV3) {
        C16716a c16716aM73191a = m73191a(messageV3);
        if (c16716aM73191a != null) {
            return c16716aM73191a.m73196a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static C16716a m73194b(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e) {
                DebugLogger.m72305e("NotifyOption", "parse json string error " + e.getMessage());
                jSONObject = null;
            }
        }
        return m73192a(jSONObject);
    }

    /* JADX INFO: renamed from: c */
    private static C16716a m73195c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return m73194b(new JSONObject(str).getString(BQCCameraParam.VALUE_NO));
        } catch (JSONException e) {
            DebugLogger.m72305e("NotifyOption", "parse notificationMessage error " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m73196a() {
        return this.f62102a;
    }

    /* JADX INFO: renamed from: a */
    public void m73197a(int i) {
        this.f62102a = i;
    }

    /* JADX INFO: renamed from: a */
    public void m73198a(String str) {
        this.f62103b = str;
    }

    /* JADX INFO: renamed from: b */
    public String m73199b() {
        return this.f62103b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "NotifyOption{notifyId=" + this.f62102a + ", notifyKey='" + this.f62103b + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f62102a);
        parcel.writeString(this.f62103b);
    }
}
