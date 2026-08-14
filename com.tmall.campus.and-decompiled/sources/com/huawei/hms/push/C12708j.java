package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.anythink.core.common.p202v.C5201o;
import com.byazt.p549nr.BaseConstants;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.huawei.hms.utils.Util;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.huawei.hms.push.j */
/* JADX INFO: compiled from: SelfShowType.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12708j {

    /* JADX INFO: renamed from: a */
    public static final String[] f53553a = {"url", "app", "cosa", "rp"};

    /* JADX INFO: renamed from: b */
    public Context f53554b;

    /* JADX INFO: renamed from: c */
    public C12709k f53555c;

    public C12708j(Context context, C12709k c12709k) {
        this.f53554b = context;
        this.f53555c = c12709k;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m57193b(String str) {
        for (String str2 : f53553a) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m57195a() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("enter launchApp, appPackageName =");
            sb.append(this.f53555c.m57208d());
            sb.append(",and msg.intentUri is ");
            sb.append(this.f53555c.m57226n());
            HMSLog.m57339i("PushSelfShowLog", sb.toString());
            if (C12715q.m57273c(this.f53554b, this.f53555c.m57208d())) {
                m57196b();
            } else {
                m57198d();
            }
        } catch (Exception e) {
            HMSLog.m57337e("PushSelfShowLog", "launchApp error:" + e.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m57197c() {
        C12709k c12709k;
        HMSLog.m57334d("PushSelfShowLog", "enter launchNotify()");
        if (this.f53554b == null || (c12709k = this.f53555c) == null) {
            HMSLog.m57334d("PushSelfShowLog", "launchNotify  context or msg is null");
            return;
        }
        if ("app".equals(c12709k.m57218i())) {
            m57195a();
            return;
        }
        if ("cosa".equals(this.f53555c.m57218i())) {
            m57196b();
            return;
        }
        if ("rp".equals(this.f53555c.m57218i())) {
            HMSLog.m57340w("PushSelfShowLog", this.f53555c.m57218i() + " not support rich message.");
            return;
        }
        if ("url".equals(this.f53555c.m57218i())) {
            HMSLog.m57340w("PushSelfShowLog", this.f53555c.m57218i() + " not support URL.");
            return;
        }
        HMSLog.m57334d("PushSelfShowLog", this.f53555c.m57218i() + " is not exist in hShowType");
    }

    /* JADX INFO: renamed from: d */
    public final void m57198d() {
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(this.f53555c.m57226n())) {
                sb.append("&referrer=");
                sb.append(Uri.encode(m57194a(this.f53555c.m57226n())));
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(BaseConstants.MARKET_PREFIX);
            sb2.append(this.f53555c.m57208d());
            sb2.append((Object) sb);
            String string = sb2.toString();
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(string));
            intent.setPackage(PackageConstants.SERVICES_PACKAGE_APPMARKET);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(string));
            intent2.setPackage(C5201o.a.f17775a);
            if (C12715q.m57265a(this.f53554b, C5201o.a.f17775a, intent2).booleanValue()) {
                intent2.setFlags(402653184);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("open google play store's app detail, IntentUrl is:");
                sb3.append(intent2.toURI());
                HMSLog.m57339i("PushSelfShowLog", sb3.toString());
                this.f53554b.startActivity(intent2);
                return;
            }
            if (!C12715q.m57265a(this.f53554b, PackageConstants.SERVICES_PACKAGE_APPMARKET, intent).booleanValue()) {
                HMSLog.m57339i("PushSelfShowLog", "open app detail by browser.");
                m57199e();
                return;
            }
            intent.setFlags(402653184);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("open HiApp's app detail, IntentUrl is:");
            sb4.append(intent.toURI());
            HMSLog.m57339i("PushSelfShowLog", sb4.toString());
            this.f53554b.startActivity(intent);
        } catch (Exception e) {
            HMSLog.m57337e("PushSelfShowLog", "open market app detail failed,exception:" + e);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m57199e() {
        String queryParameter;
        String strDecode;
        String queryParameter2 = "";
        try {
            Uri uri = Uri.parse(Uri.decode(this.f53555c.m57226n()));
            try {
                queryParameter = uri.getQueryParameter("h_w_hiapp_referrer");
            } catch (Exception unused) {
                HMSLog.m57339i("PushSelfShowLog", "parse h_w_hiapp_referrer failed");
                queryParameter = "";
            }
            try {
                try {
                    queryParameter2 = uri.getQueryParameter("h_w_gp_referrer");
                } catch (Exception e) {
                    e = e;
                    HMSLog.m57340w("PushSelfShowLog", "parse intentUri error." + e.toString());
                }
            } catch (Exception unused2) {
                HMSLog.m57339i("PushSelfShowLog", "parse h_w_hiapp_referrer failed");
            }
        } catch (Exception e2) {
            e = e2;
            queryParameter = "";
        }
        if (Util.isEMUI() && Util.isChinaROM()) {
            HMSLog.m57339i("PushSelfShowLog", "It is China device, open Huawei market web, referrer: " + queryParameter);
            strDecode = Uri.decode(queryParameter);
            if (!URLUtil.isValidUrl(strDecode)) {
                Context context = this.f53554b;
                if (context != null) {
                    ResourceLoaderUtil.setmContext(context);
                    strDecode = ResourceLoaderUtil.getString("hms_push_vmall");
                } else {
                    strDecode = null;
                }
            }
        } else {
            HMSLog.m57339i("PushSelfShowLog", "not EMUI system or not in China, open google play web, referrer: " + queryParameter2);
            strDecode = Uri.decode(queryParameter2);
            if (!URLUtil.isValidUrl(strDecode)) {
                ResourceLoaderUtil.setmContext(this.f53554b);
                strDecode = ResourceLoaderUtil.getString("hms_push_google") + this.f53555c.m57208d();
            }
        }
        HMSLog.m57339i("PushSelfShowLog", "open the URL by browser: " + strDecode);
        C12715q.m57275e(this.f53554b, strDecode);
    }

    /* JADX INFO: renamed from: b */
    public final void m57196b() {
        HMSLog.m57339i("PushSelfShowLog", "run into launchCosaApp");
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("enter launchExistApp cosa, appPackageName =");
            sb.append(this.f53555c.m57208d());
            sb.append(",and msg.intentUri is ");
            sb.append(this.f53555c.m57226n());
            HMSLog.m57339i("PushSelfShowLog", sb.toString());
            Intent intentM57272b = C12715q.m57272b(this.f53554b, this.f53555c.m57208d());
            boolean zBooleanValue = false;
            if (this.f53555c.m57226n() != null) {
                try {
                    Intent uri = Intent.parseUri(this.f53555c.m57226n(), 0);
                    uri.setSelector(null);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Intent.parseUri(msg.intentUri, 0), action:");
                    sb2.append(uri.getAction());
                    HMSLog.m57339i("PushSelfShowLog", sb2.toString());
                    zBooleanValue = C12715q.m57265a(this.f53554b, this.f53555c.m57208d(), uri).booleanValue();
                    if (zBooleanValue) {
                        intentM57272b = uri;
                    }
                } catch (Exception e) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("intentUri error.");
                    sb3.append(e.toString());
                    HMSLog.m57340w("PushSelfShowLog", sb3.toString());
                }
            } else {
                if (this.f53555c.m57200a() != null) {
                    Intent intent = new Intent(this.f53555c.m57200a());
                    if (C12715q.m57265a(this.f53554b, this.f53555c.m57208d(), intent).booleanValue()) {
                        intentM57272b = intent;
                    }
                }
                intentM57272b.setPackage(this.f53555c.m57208d());
            }
            if (intentM57272b == null) {
                HMSLog.m57339i("PushSelfShowLog", "launchCosaApp,intent == null");
                return;
            }
            if (zBooleanValue) {
                intentM57272b.addFlags(268435456);
            } else {
                intentM57272b.setFlags(805437440);
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append("start ");
            sb4.append(intentM57272b.toURI());
            HMSLog.m57339i("PushSelfShowLog", sb4.toString());
            this.f53554b.startActivity(intentM57272b);
        } catch (Exception e2) {
            HMSLog.m57337e("PushSelfShowLog", "launch Cosa App exception." + e2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m57194a(String str) {
        try {
            int iIndexOf = str.indexOf(63);
            if (iIndexOf == -1) {
                return str;
            }
            int i = iIndexOf + 1;
            String[] strArrSplit = str.substring(i).split("&");
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                if (!str2.startsWith("h_w_hiapp_referrer") && !str2.startsWith("h_w_gp_referrer")) {
                    arrayList.add(str2);
                }
            }
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append((String) arrayList.get(i2));
                if (i2 < arrayList.size() - 1) {
                    sb.append("&");
                }
            }
            String strSubstring = arrayList.size() == 0 ? str.substring(0, iIndexOf) : str.substring(0, i) + sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("after delete referrer, the new IntentUri is:");
            sb2.append(strSubstring);
            HMSLog.m57334d("PushSelfShowLog", sb2.toString());
            return strSubstring;
        } catch (Exception e) {
            HMSLog.m57337e("PushSelfShowLog", "delete referrer exception." + e.toString());
            return str;
        }
    }
}
