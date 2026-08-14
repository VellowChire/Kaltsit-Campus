package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.local.model.CountryCodeBean;
import com.huawei.hms.framework.network.grs.p849a.C12566a;
import com.huawei.hms.framework.network.grs.p849a.C12567b;
import com.huawei.hms.framework.network.grs.p849a.C12568c;
import com.huawei.hms.framework.network.grs.p850b.C12571b;
import com.huawei.hms.framework.network.grs.p851c.C12587f;
import com.huawei.hms.framework.network.grs.p851c.C12594m;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12582c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12565a {

    /* JADX INFO: renamed from: a */
    private static final String f53117a = "a";

    /* JADX INFO: renamed from: b */
    private GrsBaseInfo f53118b;

    /* JADX INFO: renamed from: c */
    private C12566a f53119c;

    /* JADX INFO: renamed from: d */
    private C12594m f53120d;

    /* JADX INFO: renamed from: e */
    private C12568c f53121e;

    /* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.a$a */
    public static class a implements InterfaceC12569b {

        /* JADX INFO: renamed from: a */
        String f53122a;

        /* JADX INFO: renamed from: b */
        Map<String, String> f53123b;

        /* JADX INFO: renamed from: c */
        IQueryUrlsCallBack f53124c;

        /* JADX INFO: renamed from: d */
        Context f53125d;

        /* JADX INFO: renamed from: e */
        GrsBaseInfo f53126e;

        /* JADX INFO: renamed from: f */
        C12566a f53127f;

        public a(String str, Map<String, String> map, IQueryUrlsCallBack iQueryUrlsCallBack, Context context, GrsBaseInfo grsBaseInfo, C12566a c12566a) {
            this.f53122a = str;
            this.f53123b = map;
            this.f53124c = iQueryUrlsCallBack;
            this.f53125d = context;
            this.f53126e = grsBaseInfo;
            this.f53127f = c12566a;
        }

        @Override // com.huawei.hms.framework.network.grs.InterfaceC12569b
        /* JADX INFO: renamed from: a */
        public void mo56479a() {
            Map<String, String> map = this.f53123b;
            if (map != null && !map.isEmpty()) {
                this.f53124c.onCallBackSuccess(this.f53123b);
            } else {
                if (this.f53123b != null) {
                    this.f53124c.onCallBackFail(-3);
                    return;
                }
                Logger.m56457i(C12565a.f53117a, "access local config for return a domain.");
                this.f53124c.onCallBackSuccess(C12571b.m56519a(this.f53125d.getPackageName(), this.f53126e).m56523a(this.f53125d, this.f53127f, this.f53126e, this.f53122a, true));
            }
        }

        @Override // com.huawei.hms.framework.network.grs.InterfaceC12569b
        /* JADX INFO: renamed from: a */
        public void mo56480a(C12587f c12587f) {
            Map<String, String> mapM56471a = C12565a.m56471a(c12587f.m56593i(), this.f53122a);
            if (mapM56471a.isEmpty()) {
                Map<String, String> map = this.f53123b;
                if (map != null && !map.isEmpty()) {
                    this.f53124c.onCallBackSuccess(this.f53123b);
                    return;
                } else if (this.f53123b != null) {
                    this.f53124c.onCallBackFail(-5);
                    return;
                } else {
                    Logger.m56457i(C12565a.f53117a, "access local config for return a domain.");
                    mapM56471a = C12571b.m56519a(this.f53125d.getPackageName(), this.f53126e).m56523a(this.f53125d, this.f53127f, this.f53126e, this.f53122a, true);
                }
            }
            this.f53124c.onCallBackSuccess(mapM56471a);
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.a$b */
    public static class b implements InterfaceC12569b {

        /* JADX INFO: renamed from: a */
        String f53128a;

        /* JADX INFO: renamed from: b */
        String f53129b;

        /* JADX INFO: renamed from: c */
        IQueryUrlCallBack f53130c;

        /* JADX INFO: renamed from: d */
        String f53131d;

        /* JADX INFO: renamed from: e */
        Context f53132e;

        /* JADX INFO: renamed from: f */
        GrsBaseInfo f53133f;

        /* JADX INFO: renamed from: g */
        C12566a f53134g;

        public b(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, String str3, Context context, GrsBaseInfo grsBaseInfo, C12566a c12566a) {
            this.f53128a = str;
            this.f53129b = str2;
            this.f53130c = iQueryUrlCallBack;
            this.f53131d = str3;
            this.f53132e = context;
            this.f53133f = grsBaseInfo;
            this.f53134g = c12566a;
        }

        @Override // com.huawei.hms.framework.network.grs.InterfaceC12569b
        /* JADX INFO: renamed from: a */
        public void mo56479a() {
            if (!TextUtils.isEmpty(this.f53131d)) {
                this.f53130c.onCallBackSuccess(this.f53131d);
            } else {
                if (!TextUtils.isEmpty(this.f53131d)) {
                    this.f53130c.onCallBackFail(-3);
                    return;
                }
                Logger.m56457i(C12565a.f53117a, "access local config for return a domain.");
                this.f53130c.onCallBackSuccess(C12571b.m56519a(this.f53132e.getPackageName(), this.f53133f).m56522a(this.f53132e, this.f53134g, this.f53133f, this.f53128a, this.f53129b, true));
            }
        }

        @Override // com.huawei.hms.framework.network.grs.InterfaceC12569b
        /* JADX INFO: renamed from: a */
        public void mo56480a(C12587f c12587f) {
            String strM56468a = C12565a.m56468a(c12587f.m56593i(), this.f53128a, this.f53129b);
            if (TextUtils.isEmpty(strM56468a)) {
                if (!TextUtils.isEmpty(this.f53131d)) {
                    this.f53130c.onCallBackSuccess(this.f53131d);
                    return;
                } else if (!TextUtils.isEmpty(this.f53131d)) {
                    this.f53130c.onCallBackFail(-5);
                    return;
                } else {
                    Logger.m56457i(C12565a.f53117a, "access local config for return a domain.");
                    strM56468a = C12571b.m56519a(this.f53132e.getPackageName(), this.f53133f).m56522a(this.f53132e, this.f53134g, this.f53133f, this.f53128a, this.f53129b, true);
                }
            }
            this.f53130c.onCallBackSuccess(strM56468a);
        }
    }

    public C12565a(GrsBaseInfo grsBaseInfo, C12566a c12566a, C12594m c12594m, C12568c c12568c) {
        this.f53118b = grsBaseInfo;
        this.f53119c = c12566a;
        this.f53120d = c12594m;
        this.f53121e = c12568c;
    }

    /* JADX INFO: renamed from: a */
    public static CountryCodeBean m56465a(Context context, boolean z) {
        return new CountryCodeBean(context, z);
    }

    /* JADX INFO: renamed from: a */
    private String m56467a(String str, String str2, C12567b c12567b, Context context) {
        String strM56484a = this.f53119c.m56484a(this.f53118b, str, str2, c12567b, context);
        if (TextUtils.isEmpty(strM56484a)) {
            return C12571b.m56519a(context.getPackageName(), this.f53118b).m56522a(context, this.f53119c, this.f53118b, str, str2, false);
        }
        Logger.m56457i(f53117a, "get url from sp is not empty.");
        C12571b.m56520a(context, this.f53118b);
        return strM56484a;
    }

    /* JADX INFO: renamed from: a */
    public static String m56468a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new JSONObject(str).getJSONObject(str2).getString(str3);
        } catch (JSONException e) {
            Logger.m56462w(f53117a, "Method{getServiceNameUrl} query url from SP occur an JSONException", e);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, Map<String, String>> m56469a(String str) {
        HashMap map = new HashMap(16);
        if (TextUtils.isEmpty(str)) {
            Logger.m56459v(f53117a, "isSpExpire jsonValue is null.");
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                map.put(string, m56472a(jSONObject.getJSONObject(string)));
            }
            return map;
        } catch (JSONException e) {
            Logger.m56462w(f53117a, "getServicesUrlsMap occur a JSONException", e);
            return map;
        }
    }

    /* JADX INFO: renamed from: a */
    private Map<String, String> m56470a(String str, C12567b c12567b, Context context) {
        Map<String, String> mapM56485a = this.f53119c.m56485a(this.f53118b, str, c12567b, context);
        if (mapM56485a == null || mapM56485a.isEmpty()) {
            return C12571b.m56519a(context.getPackageName(), this.f53118b).m56523a(context, this.f53119c, this.f53118b, str, false);
        }
        Logger.m56457i(f53117a, "get url from sp is not empty.");
        C12571b.m56520a(context, this.f53118b);
        return mapM56485a;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m56471a(String str, String str2) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            Logger.m56459v(f53117a, "isSpExpire jsonValue is null.");
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject(str2);
            if (jSONObject == null) {
                Logger.m56459v(f53117a, "getServiceNameUrls jsObject null.");
                return map;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                map.put(string, jSONObject.get(string).toString());
            }
            return map;
        } catch (JSONException e) {
            Logger.m56462w(f53117a, "Method{getServiceNameUrls} query url from SP occur an JSONException", e);
            return map;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m56472a(JSONObject jSONObject) {
        HashMap map = new HashMap(16);
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                map.put(string, jSONObject.get(string).toString());
            }
            return map;
        } catch (JSONException e) {
            Logger.m56462w(f53117a, "getServiceUrls occur a JSONException", e);
            return map;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m56473a(String str, Map<String, String> map, IQueryUrlsCallBack iQueryUrlsCallBack, Context context) {
        this.f53120d.m56607a(new C12582c(this.f53118b, context), new a(str, map, iQueryUrlsCallBack, context, this.f53118b, this.f53119c), str, this.f53121e);
    }

    /* JADX INFO: renamed from: a */
    public String m56474a(Context context, String str) {
        C12587f c12587fM56605a = this.f53120d.m56605a(new C12582c(this.f53118b, context), str, this.f53121e);
        return c12587fM56605a == null ? "" : c12587fM56605a.m56593i();
    }

    /* JADX INFO: renamed from: a */
    public String m56475a(String str, String str2, Context context) {
        C12567b c12567b = new C12567b();
        String strM56467a = m56467a(str, str2, c12567b, context);
        if (c12567b.m56492a() && !TextUtils.isEmpty(strM56467a)) {
            Logger.m56460v(f53117a, "get unexpired cache localUrl{%s}", strM56467a);
            C12571b.m56520a(context, this.f53118b);
            return strM56467a;
        }
        String strM56468a = m56468a(m56474a(context, str), str, str2);
        if (!TextUtils.isEmpty(strM56468a)) {
            Logger.m56457i(f53117a, "get url is from remote server");
            C12571b.m56520a(context, this.f53118b);
            return strM56468a;
        }
        if (!TextUtils.isEmpty(strM56467a)) {
            return strM56467a;
        }
        Logger.m56457i(f53117a, "access local config for return a domain.");
        return C12571b.m56519a(context.getPackageName(), this.f53118b).m56522a(context, this.f53119c, this.f53118b, str, str2, true);
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m56476a(String str, Context context) {
        C12567b c12567b = new C12567b();
        Map<String, String> mapM56470a = m56470a(str, c12567b, context);
        if (c12567b.m56492a() && mapM56470a != null && !mapM56470a.isEmpty()) {
            C12571b.m56520a(context, this.f53118b);
            return mapM56470a;
        }
        Map<String, String> mapM56471a = m56471a(m56474a(context, str), str);
        if (!mapM56471a.isEmpty()) {
            C12571b.m56520a(context, this.f53118b);
            return mapM56471a;
        }
        if (mapM56470a == null || !mapM56470a.isEmpty()) {
            return mapM56470a;
        }
        Logger.m56457i(f53117a, "access local config for return a domain.");
        return C12571b.m56519a(context.getPackageName(), this.f53118b).m56523a(context, this.f53119c, this.f53118b, str, true);
    }

    /* JADX INFO: renamed from: a */
    public void m56477a(String str, IQueryUrlsCallBack iQueryUrlsCallBack, Context context) {
        C12567b c12567b = new C12567b();
        Map<String, String> mapM56470a = m56470a(str, c12567b, context);
        if (!c12567b.m56492a()) {
            m56473a(str, mapM56470a, iQueryUrlsCallBack, context);
        } else if (mapM56470a == null || mapM56470a.isEmpty()) {
            iQueryUrlsCallBack.onCallBackFail(-5);
        } else {
            C12571b.m56520a(context, this.f53118b);
            iQueryUrlsCallBack.onCallBackSuccess(mapM56470a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56478a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, Context context) {
        C12567b c12567b = new C12567b();
        String strM56467a = m56467a(str, str2, c12567b, context);
        if (!c12567b.m56492a()) {
            this.f53120d.m56607a(new C12582c(this.f53118b, context), new b(str, str2, iQueryUrlCallBack, strM56467a, context, this.f53118b, this.f53119c), str, this.f53121e);
        } else if (TextUtils.isEmpty(strM56467a)) {
            iQueryUrlCallBack.onCallBackFail(-5);
        } else {
            C12571b.m56520a(context, this.f53118b);
            iQueryUrlCallBack.onCallBackSuccess(strM56467a);
        }
    }
}
