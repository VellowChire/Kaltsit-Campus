package com.baidu.oauth.sdkbqt.auth;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.baidu.oauth.sdkbqt.p233a.C5824a;
import com.baidu.oauth.sdkbqt.p233a.C5830b;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.p233a.C5835h;
import com.baidu.passbqt.common.SecurityUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5845h {
    /* JADX INFO: renamed from: a */
    public Intent m18769a(Context context, HashMap<String, String> map, boolean z) {
        String strM18746b = C5835h.m18746b(z ? "YmFpZHUuaW50ZW50LmFjdGlvbi5hY2NvdW50Lk9BVVRIX1NJTEVOVF9BQ1RJVklUWQ==" : "YmFpZHUuaW50ZW50LmFjdGlvbi5hY2NvdW50Lk9BVVRIX0FDVElWSVRZ");
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent(strM18746b), 32);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() != 0) {
            ArrayList<Intent> arrayList = new ArrayList();
            try {
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = it.next().activityInfo;
                    String str = activityInfo.permission;
                    Intent intent = new Intent(strM18746b);
                    intent.setClassName(((ComponentInfo) activityInfo).packageName, ((ComponentInfo) activityInfo).name);
                    intent.addFlags(32);
                    if (TextUtils.isEmpty(str) || context.checkCallingOrSelfPermission(str) == 0) {
                        if (m18771a(context, intent.getComponent().getPackageName()) && !context.getPackageName().equals(intent.getComponent().getPackageName())) {
                            arrayList.add(intent);
                        }
                    }
                }
                for (String str2 : map.keySet()) {
                    for (Intent intent2 : arrayList) {
                        String packageName = intent2.getComponent().getPackageName();
                        if (!TextUtils.isEmpty(packageName) && packageName.matches(str2)) {
                            return intent2;
                        }
                    }
                }
            } catch (Throwable th) {
                C5832d.m18730a(th);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18771a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            LinkedHashMap<String, String> linkedHashMap = C5830b.f21923d;
            String strM18735a = C5835h.m18735a(context, str);
            if (TextUtils.isEmpty(strM18735a)) {
                return false;
            }
            for (String str2 : linkedHashMap.keySet()) {
                if (str.matches(str2) && strM18735a.equals(linkedHashMap.get(str2))) {
                    return true;
                }
            }
        }
        return false;
    }

    @TargetApi(8)
    /* JADX INFO: renamed from: a */
    public String m18770a(Long l) {
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "native");
            jSONObject.put("timestamp", l);
            jSONObject.put("host_api_key", authInfo.getAppKey());
            jSONObject.put("host_pkgname", authInfo.getPackageName());
            jSONObject.put("host_key_hash", authInfo.getPackSign());
            jSONObject.put("bduss_sign", SecurityUtil.m18851a(new C5837a().m18758a(authInfo.getContext()).getBytes(), false));
            jSONObject.put("pkgname", authInfo.getPackageName());
            jSONObject.put("key_hash", authInfo.getPackSign());
            jSONObject.put("app_id", authInfo.getAppKey());
        } catch (JSONException e) {
            C5832d.m18730a(e);
        }
        String strM18851a = SecurityUtil.m18851a(("as#JU*342ns" + authInfo.getAppKey() + "#$FW34sfs").getBytes(), false);
        try {
            return C5835h.m18737a(new C5824a().m18702a(jSONObject.toString(), strM18851a.substring(0, 16), new StringBuffer(strM18851a.substring(strM18851a.length() - 16, strM18851a.length())).reverse().toString()));
        } catch (Exception e2) {
            C5832d.m18730a(e2);
            return "";
        }
    }
}
