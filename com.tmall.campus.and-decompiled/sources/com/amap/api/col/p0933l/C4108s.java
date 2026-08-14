package com.amap.api.col.p0933l;

import android.content.Context;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import java.util.Hashtable;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.s */
/* JADX INFO: compiled from: AuthRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4108s extends AbstractC3936ey<String, a> {

    /* JADX INFO: renamed from: f */
    public boolean f7929f;

    /* JADX INFO: renamed from: g */
    public int[] f7930g;

    /* JADX INFO: renamed from: com.amap.api.col.3l.s$a */
    /* JADX INFO: compiled from: AuthRequest.java */
    public static class a {

        /* JADX INFO: renamed from: b */
        public String f7932b;

        /* JADX INFO: renamed from: c */
        public String f7933c;

        /* JADX INFO: renamed from: a */
        public int f7931a = -1;

        /* JADX INFO: renamed from: d */
        public boolean f7934d = false;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final boolean isSupportIPV6() {
        return true;
    }

    public C4108s(Context context, String str) {
        super(context, str);
        this.f7930g = new int[]{10000, 0, 10018, 10019, WXExceptionConfig.EXCEPTION_IMAGE_ERROR, WXExceptionConfig.EXCEPTION_VIDEO_ERROR, 10022, WXExceptionConfig.EXCEPTION_FATAL};
        ((AbstractC3936ey) this).f6618d = "/feedback";
        this.isPostFlag = false;
        this.f7929f = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        r2.f7934d = true;
     */
    @Override // com.amap.api.col.p0933l.AbstractC3936ey
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a mo3685a(String str) throws C3935ex {
        String strOptString;
        int iOptInt;
        String strOptString2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("errcode")) {
                strOptString = "";
                iOptInt = -1;
                strOptString2 = "";
            } else {
                iOptInt = jSONObject.optInt("errcode");
                strOptString = jSONObject.optString("errmsg");
                strOptString2 = jSONObject.optString("errdetail");
            }
            a aVar = new a();
            aVar.f7931a = iOptInt;
            aVar.f7932b = strOptString;
            aVar.f7933c = strOptString2;
            int i = 0;
            aVar.f7934d = false;
            int[] iArr = this.f7930g;
            int length = iArr.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (iArr[i] == iOptInt) {
                    break;
                }
                i++;
            }
            return aVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractC3887db, com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getParams() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", C3945fg.m4293f(((AbstractC3936ey) this).f6617c));
        if (this.f7929f) {
            hashtable.put("pname", "3dmap");
        }
        String strM4359a = C3947fi.m4359a();
        String strM4361a = C3947fi.m4361a(((AbstractC3936ey) this).f6617c, strM4359a, C3957fs.m4540b(hashtable));
        hashtable.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM4359a);
        hashtable.put("scode", strM4361a);
        return hashtable;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getURL() {
        return "http://restsdk.amap.com/v4" + ((AbstractC3936ey) this).f6618d;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getIPV6URL() {
        return C3908dx.m3947a(getURL());
    }
}
