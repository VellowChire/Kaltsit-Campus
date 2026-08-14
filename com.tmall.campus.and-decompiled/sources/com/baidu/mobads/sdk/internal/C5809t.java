package com.baidu.mobads.sdk.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import com.baidu.mobads.sdk.api.CustomNotification;
import com.baidu.mobads.sdk.api.ICommonModuleObj;
import com.baidu.mobads.sdk.internal.p232b.C5721a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.t */
/* JADX INFO: loaded from: classes2.dex */
public class C5809t implements ICommonModuleObj {

    /* JADX INFO: renamed from: a */
    private static volatile C5809t f21698a;

    /* JADX INFO: renamed from: b */
    private CustomNotification f21699b = new CustomNotification();

    /* JADX INFO: renamed from: c */
    private C5721a f21700c = new C5721a();

    private C5809t() {
    }

    /* JADX INFO: renamed from: a */
    public static C5809t m18606a() {
        if (f21698a == null) {
            synchronized (C5809t.class) {
                try {
                    if (f21698a == null) {
                        f21698a = new C5809t();
                    }
                } finally {
                }
            }
        }
        return f21698a;
    }

    @Override // com.baidu.mobads.sdk.api.ICommonModuleObj
    public Object createModuleObj(String str, JSONObject jSONObject) {
        if (!ICommonModuleObj.KEY_NOTIFICATION.equals(str)) {
            if (ICommonModuleObj.KEY_RESOURCES.equals(str)) {
                return this.f21700c;
            }
            return null;
        }
        if (jSONObject == null) {
            return null;
        }
        Context context = (Context) jSONObject.opt(AtomString.ATOM_EXT_context);
        int iOptInt = jSONObject.optInt("version", 0);
        String strOptString = jSONObject.optString("channelId");
        String strOptString2 = jSONObject.optString(RemoteMessageConst.Notification.TICKER);
        Bitmap bitmap = (Bitmap) jSONObject.opt(RemoteMessageConst.Notification.ICON);
        String strOptString3 = jSONObject.optString("title");
        String strOptString4 = jSONObject.optString("content");
        String strOptString5 = jSONObject.optString("status");
        boolean zOptBoolean = jSONObject.optBoolean(RemoteMessageConst.Notification.AUTO_CANCEL);
        int iOptInt2 = jSONObject.optInt("progress");
        boolean zOptBoolean2 = jSONObject.optBoolean("indeterminate", false);
        int iOptInt3 = jSONObject.optInt("smallIcon");
        String strOptString6 = jSONObject.optString("action");
        PendingIntent pendingIntent = (PendingIntent) jSONObject.opt("pendingIntent");
        String strOptString7 = jSONObject.optString("action2");
        PendingIntent pendingIntent2 = (PendingIntent) jSONObject.opt("pendingIntent2");
        if (iOptInt == 1) {
            return this.f21699b.getNewNotification(context, strOptString2, zOptBoolean, bitmap, strOptString3, strOptString4, iOptInt2, zOptBoolean2, strOptString6, pendingIntent, strOptString7, pendingIntent2);
        }
        return this.f21699b.getCustomNotification(context, strOptString, strOptString2, bitmap, strOptString3, strOptString4, strOptString5, zOptBoolean, iOptInt2, iOptInt3, strOptString6, pendingIntent);
    }
}
