package com.huawei.hms.push;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.DateUtil;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.support.api.push.PushException;
import com.huawei.hms.support.log.HMSLog;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class RemoteMessage implements Parcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN = 0;

    /* JADX INFO: renamed from: a */
    public static final String[] f53506a;

    /* JADX INFO: renamed from: b */
    public static final int[] f53507b;

    /* JADX INFO: renamed from: c */
    public static final long[] f53508c;

    /* JADX INFO: renamed from: d */
    public static final HashMap<String, Object> f53509d;

    /* JADX INFO: renamed from: e */
    public static final HashMap<String, Object> f53510e;

    /* JADX INFO: renamed from: f */
    public static final HashMap<String, Object> f53511f;

    /* JADX INFO: renamed from: g */
    public static final HashMap<String, Object> f53512g;

    /* JADX INFO: renamed from: h */
    public static final HashMap<String, Object> f53513h;

    /* JADX INFO: renamed from: i */
    public Bundle f53514i;

    /* JADX INFO: renamed from: j */
    public Notification f53515j;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        public final Bundle f53516a;

        /* JADX INFO: renamed from: b */
        public final Map<String, String> f53517b;

        public Builder(String str) {
            Bundle bundle = new Bundle();
            this.f53516a = bundle;
            this.f53517b = new HashMap();
            bundle.putString("to", str);
        }

        public Builder addData(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("add data failed, key is null.");
            }
            this.f53517b.put(str, str2);
            return this;
        }

        public RemoteMessage build() {
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : this.f53517b.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                try {
                    String string = jSONObject.toString();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(RemoteMessageConst.COLLAPSE_KEY, this.f53516a.getString(RemoteMessageConst.COLLAPSE_KEY));
                    jSONObject2.put(RemoteMessageConst.TTL, this.f53516a.getInt(RemoteMessageConst.TTL));
                    jSONObject2.put(RemoteMessageConst.SEND_MODE, this.f53516a.getInt(RemoteMessageConst.SEND_MODE));
                    jSONObject2.put(RemoteMessageConst.RECEIPT_MODE, this.f53516a.getInt(RemoteMessageConst.RECEIPT_MODE));
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONObject.length() != 0) {
                        jSONObject3.put("data", string);
                    }
                    jSONObject3.put(RemoteMessageConst.MSGID, this.f53516a.getString(RemoteMessageConst.MSGID));
                    jSONObject2.put(RemoteMessageConst.MessageBody.MSG_CONTENT, jSONObject3);
                    bundle.putByteArray(RemoteMessageConst.MSGBODY, jSONObject2.toString().getBytes(C12724w.f53613a));
                    bundle.putString("to", this.f53516a.getString("to"));
                    bundle.putString(RemoteMessageConst.MSGTYPE, this.f53516a.getString(RemoteMessageConst.MSGTYPE));
                    return new RemoteMessage(bundle);
                } catch (JSONException unused) {
                    HMSLog.m57340w("RemoteMessage", "JSONException: parse message body failed.");
                    throw new PushException(PushException.EXCEPTION_SEND_FAILED);
                }
            } catch (JSONException unused2) {
                HMSLog.m57340w("RemoteMessage", "JSONException: parse data to json failed.");
                throw new PushException(PushException.EXCEPTION_SEND_FAILED);
            }
        }

        public Builder clearData() {
            this.f53517b.clear();
            return this;
        }

        public Builder setCollapseKey(String str) {
            this.f53516a.putString(RemoteMessageConst.COLLAPSE_KEY, str);
            return this;
        }

        public Builder setData(Map<String, String> map) {
            this.f53517b.clear();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f53517b.put(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public Builder setMessageId(String str) {
            this.f53516a.putString(RemoteMessageConst.MSGID, str);
            return this;
        }

        public Builder setMessageType(String str) {
            this.f53516a.putString(RemoteMessageConst.MSGTYPE, str);
            return this;
        }

        public Builder setReceiptMode(int i) {
            if (i != 1 && i != 0) {
                throw new IllegalArgumentException("receipt mode can only be 0 or 1.");
            }
            this.f53516a.putInt(RemoteMessageConst.RECEIPT_MODE, i);
            return this;
        }

        public Builder setSendMode(int i) {
            if (i != 0 && i != 1) {
                throw new IllegalArgumentException("send mode can only be 0 or 1.");
            }
            this.f53516a.putInt(RemoteMessageConst.SEND_MODE, i);
            return this;
        }

        public Builder setTtl(int i) {
            if (i < 1 || i > 1296000) {
                throw new IllegalArgumentException("ttl must be greater than or equal to 1 and less than or equal to 1296000");
            }
            this.f53516a.putInt(RemoteMessageConst.TTL, i);
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    public static class Notification implements Serializable {

        /* JADX INFO: renamed from: A */
        public final long[] f53518A;

        /* JADX INFO: renamed from: B */
        public final String f53519B;

        /* JADX INFO: renamed from: a */
        public final String f53520a;

        /* JADX INFO: renamed from: b */
        public final String f53521b;

        /* JADX INFO: renamed from: c */
        public final String[] f53522c;

        /* JADX INFO: renamed from: d */
        public final String f53523d;

        /* JADX INFO: renamed from: e */
        public final String f53524e;

        /* JADX INFO: renamed from: f */
        public final String[] f53525f;

        /* JADX INFO: renamed from: g */
        public final String f53526g;

        /* JADX INFO: renamed from: h */
        public final String f53527h;

        /* JADX INFO: renamed from: i */
        public final String f53528i;

        /* JADX INFO: renamed from: j */
        public final String f53529j;

        /* JADX INFO: renamed from: k */
        public final String f53530k;

        /* JADX INFO: renamed from: l */
        public final String f53531l;

        /* JADX INFO: renamed from: m */
        public final String f53532m;

        /* JADX INFO: renamed from: n */
        public final Uri f53533n;

        /* JADX INFO: renamed from: o */
        public final int f53534o;

        /* JADX INFO: renamed from: p */
        public final String f53535p;

        /* JADX INFO: renamed from: q */
        public final int f53536q;

        /* JADX INFO: renamed from: r */
        public final int f53537r;

        /* JADX INFO: renamed from: s */
        public final int f53538s;

        /* JADX INFO: renamed from: t */
        public final int[] f53539t;

        /* JADX INFO: renamed from: u */
        public final String f53540u;

        /* JADX INFO: renamed from: v */
        public final int f53541v;

        /* JADX INFO: renamed from: w */
        public final String f53542w;

        /* JADX INFO: renamed from: x */
        public final int f53543x;

        /* JADX INFO: renamed from: y */
        public final String f53544y;

        /* JADX INFO: renamed from: z */
        public final String f53545z;

        public /* synthetic */ Notification(Bundle bundle, C12700b c12700b) {
            this(bundle);
        }

        /* JADX INFO: renamed from: a */
        public final Integer m57178a(String str) {
            if (str != null) {
                try {
                    return Integer.valueOf(str);
                } catch (NumberFormatException unused) {
                    HMSLog.m57340w("RemoteMessage", "NumberFormatException: get " + str + " failed.");
                }
            }
            return null;
        }

        public Integer getBadgeNumber() {
            return m57178a(this.f53542w);
        }

        public String getBody() {
            return this.f53523d;
        }

        public String[] getBodyLocalizationArgs() {
            String[] strArr = this.f53525f;
            return strArr == null ? new String[0] : (String[]) strArr.clone();
        }

        public String getBodyLocalizationKey() {
            return this.f53524e;
        }

        public String getChannelId() {
            return this.f53532m;
        }

        public String getClickAction() {
            return this.f53530k;
        }

        public String getColor() {
            return this.f53529j;
        }

        public String getIcon() {
            return this.f53526g;
        }

        public Uri getImageUrl() {
            String str = this.f53535p;
            if (str == null) {
                return null;
            }
            return Uri.parse(str);
        }

        public Integer getImportance() {
            return m57178a(this.f53544y);
        }

        public String getIntentUri() {
            return this.f53531l;
        }

        public int[] getLightSettings() {
            int[] iArr = this.f53539t;
            return iArr == null ? new int[0] : (int[]) iArr.clone();
        }

        public Uri getLink() {
            return this.f53533n;
        }

        public int getNotifyId() {
            return this.f53534o;
        }

        public String getSound() {
            return this.f53527h;
        }

        public String getTag() {
            return this.f53528i;
        }

        public String getTicker() {
            return this.f53545z;
        }

        public String getTitle() {
            return this.f53520a;
        }

        public String[] getTitleLocalizationArgs() {
            String[] strArr = this.f53522c;
            return strArr == null ? new String[0] : (String[]) strArr.clone();
        }

        public String getTitleLocalizationKey() {
            return this.f53521b;
        }

        public long[] getVibrateConfig() {
            long[] jArr = this.f53518A;
            return jArr == null ? new long[0] : (long[]) jArr.clone();
        }

        public Integer getVisibility() {
            return m57178a(this.f53519B);
        }

        public Long getWhen() {
            if (!TextUtils.isEmpty(this.f53540u)) {
                try {
                    return Long.valueOf(DateUtil.parseUtcToMillisecond(this.f53540u));
                } catch (StringIndexOutOfBoundsException unused) {
                    HMSLog.m57340w("RemoteMessage", "StringIndexOutOfBoundsException: parse when failed.");
                } catch (ParseException unused2) {
                    HMSLog.m57340w("RemoteMessage", "ParseException: parse when failed.");
                }
            }
            return null;
        }

        public boolean isAutoCancel() {
            return this.f53543x == 1;
        }

        public boolean isDefaultLight() {
            return this.f53536q == 1;
        }

        public boolean isDefaultSound() {
            return this.f53537r == 1;
        }

        public boolean isDefaultVibrate() {
            return this.f53538s == 1;
        }

        public boolean isLocalOnly() {
            return this.f53541v == 1;
        }

        public Notification(Bundle bundle) {
            this.f53520a = bundle.getString(RemoteMessageConst.Notification.NOTIFY_TITLE);
            this.f53523d = bundle.getString("content");
            this.f53521b = bundle.getString(RemoteMessageConst.Notification.TITLE_LOC_KEY);
            this.f53524e = bundle.getString(RemoteMessageConst.Notification.BODY_LOC_KEY);
            this.f53522c = bundle.getStringArray(RemoteMessageConst.Notification.TITLE_LOC_ARGS);
            this.f53525f = bundle.getStringArray(RemoteMessageConst.Notification.BODY_LOC_ARGS);
            this.f53526g = bundle.getString(RemoteMessageConst.Notification.ICON);
            this.f53529j = bundle.getString("color");
            this.f53527h = bundle.getString(RemoteMessageConst.Notification.SOUND);
            this.f53528i = bundle.getString("tag");
            this.f53532m = bundle.getString("channelId");
            this.f53530k = bundle.getString(RemoteMessageConst.Notification.CLICK_ACTION);
            this.f53531l = bundle.getString(RemoteMessageConst.Notification.INTENT_URI);
            this.f53534o = bundle.getInt(RemoteMessageConst.Notification.NOTIFY_ID);
            String string = bundle.getString("url");
            this.f53533n = !TextUtils.isEmpty(string) ? Uri.parse(string) : null;
            this.f53535p = bundle.getString(RemoteMessageConst.Notification.NOTIFY_ICON);
            this.f53536q = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_LIGHT_SETTINGS);
            this.f53537r = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_SOUND);
            this.f53538s = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_VIBRATE_TIMINGS);
            this.f53539t = bundle.getIntArray(RemoteMessageConst.Notification.LIGHT_SETTINGS);
            this.f53540u = bundle.getString(RemoteMessageConst.Notification.WHEN);
            this.f53541v = bundle.getInt(RemoteMessageConst.Notification.LOCAL_ONLY);
            this.f53542w = bundle.getString(RemoteMessageConst.Notification.BADGE_SET_NUM, null);
            this.f53543x = bundle.getInt(RemoteMessageConst.Notification.AUTO_CANCEL);
            this.f53544y = bundle.getString(RemoteMessageConst.Notification.PRIORITY, null);
            this.f53545z = bundle.getString(RemoteMessageConst.Notification.TICKER);
            this.f53518A = bundle.getLongArray(RemoteMessageConst.Notification.VIBRATE_TIMINGS);
            this.f53519B = bundle.getString("visibility", null);
        }
    }

    public RemoteMessage(Bundle bundle) {
        this.f53514i = m57176a(bundle);
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m57172b(Bundle bundle) {
        try {
            return new JSONObject(AbstractC12723v.m57297a(bundle.getByteArray(RemoteMessageConst.MSGBODY)));
        } catch (JSONException unused) {
            HMSLog.m57340w("RemoteMessage", "JSONException:parse message body failed.");
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m57174c(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.PARAM);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m57175d(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m57176a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        JSONObject jSONObjectM57172b = m57172b(bundle);
        JSONObject jSONObjectM57171a = m57171a(jSONObjectM57172b);
        String string = JsonUtil.getString(jSONObjectM57171a, "data", null);
        bundle2.putString(RemoteMessageConst.DEVICE_TOKEN, bundle.getString(RemoteMessageConst.DEVICE_TOKEN));
        JSONObject jSONObjectM57175d = m57175d(jSONObjectM57171a);
        JSONObject jSONObjectM57173b = m57173b(jSONObjectM57175d);
        JSONObject jSONObjectM57174c = m57174c(jSONObjectM57175d);
        if (bundle.getInt(RemoteMessageConst.INPUT_TYPE) == 1 && AbstractC12717s.m57280a(jSONObjectM57171a, jSONObjectM57175d, string)) {
            bundle2.putString("data", AbstractC12723v.m57297a(bundle.getByteArray(RemoteMessageConst.MSGBODY)));
            return bundle2;
        }
        String string2 = bundle.getString("to");
        String string3 = bundle.getString(RemoteMessageConst.MSGTYPE);
        String string4 = JsonUtil.getString(jSONObjectM57171a, RemoteMessageConst.MSGID, null);
        bundle2.putString("to", string2);
        bundle2.putString("data", string);
        bundle2.putString(RemoteMessageConst.MSGID, string4);
        bundle2.putString(RemoteMessageConst.MSGTYPE, string3);
        JsonUtil.transferJsonObjectToBundle(jSONObjectM57172b, bundle2, f53509d);
        bundle2.putBundle(RemoteMessageConst.NOTIFICATION, m57177a(jSONObjectM57172b, jSONObjectM57171a, jSONObjectM57175d, jSONObjectM57173b, jSONObjectM57174c));
        return bundle2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String getCollapseKey() {
        return this.f53514i.getString(RemoteMessageConst.COLLAPSE_KEY);
    }

    public String getData() {
        return this.f53514i.getString("data");
    }

    public Map<String, String> getDataOfMap() {
        HashMap map = new HashMap();
        String string = this.f53514i.getString("data");
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strValueOf = String.valueOf(itKeys.next());
                    map.put(strValueOf, String.valueOf(jSONObject.get(strValueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.m57340w("RemoteMessage", "JSONException: get data from map failed");
            }
        }
        return map;
    }

    public String getFrom() {
        return this.f53514i.getString("from");
    }

    public String getMessageId() {
        return this.f53514i.getString(RemoteMessageConst.MSGID);
    }

    public String getMessageType() {
        return this.f53514i.getString(RemoteMessageConst.MSGTYPE);
    }

    public Notification getNotification() {
        Bundle bundle = this.f53514i.getBundle(RemoteMessageConst.NOTIFICATION);
        C12700b c12700b = null;
        if (this.f53515j == null && bundle != null) {
            this.f53515j = new Notification(bundle, c12700b);
        }
        if (this.f53515j == null) {
            this.f53515j = new Notification(new Bundle(), c12700b);
        }
        return this.f53515j;
    }

    public int getOriginalUrgency() {
        int i = this.f53514i.getInt(RemoteMessageConst.ORI_URGENCY);
        if (i == 1 || i == 2) {
            return i;
        }
        return 0;
    }

    public int getReceiptMode() {
        return this.f53514i.getInt(RemoteMessageConst.RECEIPT_MODE);
    }

    public int getSendMode() {
        return this.f53514i.getInt(RemoteMessageConst.SEND_MODE);
    }

    public long getSentTime() {
        try {
            String string = this.f53514i.getString(RemoteMessageConst.SEND_TIME);
            if (TextUtils.isEmpty(string)) {
                return 0L;
            }
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            HMSLog.m57340w("RemoteMessage", "NumberFormatException: get sendTime error.");
            return 0L;
        }
    }

    public String getTo() {
        return this.f53514i.getString("to");
    }

    public String getToken() {
        return this.f53514i.getString(RemoteMessageConst.DEVICE_TOKEN);
    }

    public int getTtl() {
        return this.f53514i.getInt(RemoteMessageConst.TTL);
    }

    public int getUrgency() {
        int i = this.f53514i.getInt("urgency");
        if (i == 1 || i == 2) {
            return i;
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.f53514i);
        parcel.writeSerializable(this.f53515j);
    }

    public RemoteMessage(Parcel parcel) {
        this.f53514i = parcel.readBundle();
        this.f53515j = (Notification) parcel.readSerializable();
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m57173b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.NOTIFY_DETAIL);
        }
        return null;
    }

    static {
        String[] strArr = new String[0];
        f53506a = strArr;
        int[] iArr = new int[0];
        f53507b = iArr;
        long[] jArr = new long[0];
        f53508c = jArr;
        HashMap<String, Object> map = new HashMap<>(8);
        f53509d = map;
        map.put("from", "");
        map.put(RemoteMessageConst.COLLAPSE_KEY, "");
        map.put(RemoteMessageConst.SEND_TIME, "");
        map.put(RemoteMessageConst.TTL, 86400);
        map.put("urgency", 2);
        map.put(RemoteMessageConst.ORI_URGENCY, 2);
        map.put(RemoteMessageConst.SEND_MODE, 0);
        map.put(RemoteMessageConst.RECEIPT_MODE, 0);
        HashMap<String, Object> map2 = new HashMap<>(8);
        f53510e = map2;
        map2.put(RemoteMessageConst.Notification.TITLE_LOC_KEY, "");
        map2.put(RemoteMessageConst.Notification.BODY_LOC_KEY, "");
        map2.put(RemoteMessageConst.Notification.NOTIFY_ICON, "");
        map2.put(RemoteMessageConst.Notification.TITLE_LOC_ARGS, strArr);
        map2.put(RemoteMessageConst.Notification.BODY_LOC_ARGS, strArr);
        map2.put(RemoteMessageConst.Notification.TICKER, "");
        map2.put(RemoteMessageConst.Notification.NOTIFY_TITLE, "");
        map2.put("content", "");
        HashMap<String, Object> map3 = new HashMap<>(8);
        f53511f = map3;
        map3.put(RemoteMessageConst.Notification.ICON, "");
        map3.put("color", "");
        map3.put(RemoteMessageConst.Notification.SOUND, "");
        map3.put(RemoteMessageConst.Notification.DEFAULT_LIGHT_SETTINGS, 1);
        map3.put(RemoteMessageConst.Notification.LIGHT_SETTINGS, iArr);
        map3.put(RemoteMessageConst.Notification.DEFAULT_SOUND, 1);
        map3.put(RemoteMessageConst.Notification.DEFAULT_VIBRATE_TIMINGS, 1);
        map3.put(RemoteMessageConst.Notification.VIBRATE_TIMINGS, jArr);
        HashMap<String, Object> map4 = new HashMap<>(8);
        f53512g = map4;
        map4.put("tag", "");
        map4.put(RemoteMessageConst.Notification.WHEN, "");
        map4.put(RemoteMessageConst.Notification.LOCAL_ONLY, 1);
        map4.put(RemoteMessageConst.Notification.BADGE_SET_NUM, "");
        map4.put(RemoteMessageConst.Notification.PRIORITY, "");
        map4.put(RemoteMessageConst.Notification.AUTO_CANCEL, 1);
        map4.put("visibility", "");
        map4.put("channelId", "");
        HashMap<String, Object> map5 = new HashMap<>(3);
        f53513h = map5;
        map5.put(RemoteMessageConst.Notification.CLICK_ACTION, "");
        map5.put(RemoteMessageConst.Notification.INTENT_URI, "");
        map5.put("url", "");
        CREATOR = new C12700b();
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m57177a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        Bundle bundle = new Bundle();
        JsonUtil.transferJsonObjectToBundle(jSONObject3, bundle, f53510e);
        JsonUtil.transferJsonObjectToBundle(jSONObject4, bundle, f53511f);
        JsonUtil.transferJsonObjectToBundle(jSONObject, bundle, f53512g);
        JsonUtil.transferJsonObjectToBundle(jSONObject5, bundle, f53513h);
        bundle.putInt(RemoteMessageConst.Notification.NOTIFY_ID, JsonUtil.getInt(jSONObject2, RemoteMessageConst.Notification.NOTIFY_ID, 0));
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m57171a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
        }
        return null;
    }
}
