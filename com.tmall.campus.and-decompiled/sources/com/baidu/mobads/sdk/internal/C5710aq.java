package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mobads.sdk.api.IPromoteInstallAdInfo;
import com.baidu.mobads.sdk.api.PromoteInstallManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.aq */
/* JADX INFO: loaded from: classes2.dex */
public class C5710aq {

    /* JADX INFO: renamed from: a */
    private static final String f21094a = C5823z.f21895n;

    /* JADX INFO: renamed from: b */
    private static final String f21095b = "__sdk_remote_dl_no_install";

    /* JADX INFO: renamed from: c */
    private static final long f21096c = 3600000;

    /* JADX INFO: renamed from: d */
    private Context f21097d;

    /* JADX INFO: renamed from: e */
    private SharedPreferences f21098e;

    /* JADX INFO: renamed from: f */
    private SharedPreferences.Editor f21099f;

    /* JADX INFO: renamed from: g */
    private C5714au f21100g;

    /* JADX INFO: renamed from: h */
    private PromoteInstallManager.PromoteInstallListener f21101h;

    /* JADX INFO: renamed from: i */
    private int f21102i;

    /* JADX INFO: renamed from: j */
    private long f21103j;

    public /* synthetic */ C5710aq(C5711ar c5711ar) {
        this();
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.aq$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C5710aq f21104a = new C5710aq(null);

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5710aq m18020a(Context context, PromoteInstallManager.PromoteInstallListener promoteInstallListener) {
        a.f21104a.m18023b(context, promoteInstallListener);
        return a.f21104a;
    }

    private C5710aq() {
        this.f21102i = 0;
        this.f21103j = 0L;
    }

    /* JADX INFO: renamed from: b */
    private void m18023b(Context context, PromoteInstallManager.PromoteInstallListener promoteInstallListener) {
        this.f21097d = context;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f21095b, 0);
        this.f21098e = sharedPreferences;
        this.f21099f = sharedPreferences.edit();
        this.f21100g = C5714au.m18038a(context, f21094a);
        this.f21101h = promoteInstallListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public boolean m18026a() {
        try {
            Map<String, ?> all = this.f21098e.getAll();
            List<String> listM18021a = m18021a((Map<String, Long>) all);
            if (listM18021a == null) {
                return false;
            }
            for (int i = 0; i < listM18021a.size(); i++) {
                String str = listM18021a.get(i);
                Object objM18042b = this.f21100g.m18042b(null, "getAdDownLoadInfo", this.f21097d, str);
                if ((objM18042b instanceof JSONObject) && ((JSONObject) objM18042b).length() > 0) {
                    Long l = (Long) all.get(str);
                    if (m18022a((JSONObject) objM18042b) && System.currentTimeMillis() - l.longValue() < 3600000 && !C5744bw.m18312a(this.f21097d, str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private List<String> m18021a(Map<String, Long> map) {
        if (map == null || map.size() <= 0) {
            PromoteInstallManager.PromoteInstallListener promoteInstallListener = this.f21101h;
            if (promoteInstallListener != null) {
                promoteInstallListener.onFail("暂无可用物料，请稍后再试");
            }
            return null;
        }
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, new C5711ar(this));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Map.Entry) it.next()).getKey());
        }
        if (map.get(arrayList2.get(0)).longValue() > this.f21103j || this.f21102i < 3) {
            return arrayList2;
        }
        PromoteInstallManager.PromoteInstallListener promoteInstallListener2 = this.f21101h;
        if (promoteInstallListener2 != null) {
            promoteInstallListener2.onFail("暂无可用物料，请稍后再试");
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        r3 = new com.baidu.mobads.sdk.internal.C5709ap(r7, r16.f21097d, r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if (r17 == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        r0 = new org.json.JSONObject(r7.toString());
        r0.put("install_ts", r8);
        r0 = r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0082, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0083, code lost:
    
        r0.printStackTrace();
        r0 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IPromoteInstallAdInfo m18024a(boolean z) {
        String str;
        Long l;
        C5709ap c5709ap;
        String string;
        C5709ap c5709ap2 = null;
        try {
            Map<String, ?> all = this.f21098e.getAll();
            List<String> listM18021a = m18021a((Map<String, Long>) all);
            if (listM18021a != null) {
                int i = 0;
                while (true) {
                    if (i >= listM18021a.size()) {
                        break;
                    }
                    str = listM18021a.get(i);
                    Object objM18042b = this.f21100g.m18042b(null, "getAdDownLoadInfo", this.f21097d, str);
                    if ((objM18042b instanceof JSONObject) && ((JSONObject) objM18042b).length() > 0) {
                        JSONObject jSONObject = (JSONObject) objM18042b;
                        l = (Long) all.get(str);
                        if (m18022a(jSONObject) && System.currentTimeMillis() - l.longValue() < 3600000 && !C5744bw.m18312a(this.f21097d, str)) {
                            break;
                        }
                        this.f21099f.remove(str);
                        this.f21099f.commit();
                    } else {
                        this.f21099f.remove(str);
                        this.f21099f.commit();
                    }
                    i++;
                }
            } else {
                return null;
            }
        } catch (Throwable unused) {
        }
        PromoteInstallManager.PromoteInstallListener promoteInstallListener = this.f21101h;
        if (promoteInstallListener != null) {
            promoteInstallListener.onFail("暂无可用物料，请稍后再试");
        }
        return c5709ap2;
        this.f21100g.m18042b(null, "startInstallDialogActivity", this.f21097d, string);
        int i2 = this.f21102i + 1;
        this.f21102i = i2;
        if (i2 <= 3) {
            this.f21103j = l.longValue();
        }
        this.f21099f.remove(str);
        this.f21099f.commit();
        PromoteInstallManager.PromoteInstallListener promoteInstallListener2 = this.f21101h;
        if (promoteInstallListener2 != null) {
            promoteInstallListener2.onSuccess();
        }
        return c5709ap;
    }

    /* JADX INFO: renamed from: a */
    private boolean m18022a(JSONObject jSONObject) {
        File file = new File(jSONObject.optString("folder") + jSONObject.optString("filename"));
        return file.exists() && file.length() > 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m18027b() {
        Object objM18042b = this.f21100g.m18042b(null, "isInstallPopSwitch", new Object[0]);
        if (objM18042b instanceof Boolean) {
            return ((Boolean) objM18042b).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public int m18028c() {
        Object objM18042b = this.f21100g.m18042b(null, "getInstallPopType", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public void m18025a(Context context, String str) {
        this.f21100g.m18042b(null, "handleAdInstall", context, str);
    }
}
