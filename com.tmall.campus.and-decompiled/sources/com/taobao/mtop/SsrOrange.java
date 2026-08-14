package com.taobao.mtop;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class SsrOrange {
    public static Context sContext = null;
    public static boolean sOrangeValid = true;
    public static volatile SsrOrange sSsrOrange;
    public Map<String, String> mSsrConfig = new HashMap();
    public AtomicBoolean mInit = new AtomicBoolean(false);

    public static SsrOrange getConfigInstance() {
        if (sSsrOrange == null) {
            synchronized (SsrOrange.class) {
                try {
                    if (sSsrOrange == null) {
                        sSsrOrange = new SsrOrange();
                    }
                } finally {
                }
            }
        }
        return sSsrOrange;
    }

    public void initOrange(Context context) {
        if (this.mInit.compareAndSet(false, true)) {
            sContext = context;
            if (context == null) {
                sContext = getContext();
            }
            if (!sOrangeValid || sContext == null) {
                Log.d("ssr_SsrOrange", "SsrOrange === initOrange params invalid");
                return;
            }
            Log.d("ssr_SsrOrange", "SsrOrange === initOrange === groupName: mtop_ssr_adapter");
            OrangeConfig.getInstance().registerListener(new String[]{"mtop_ssr_adapter"}, new OConfigListener() { // from class: com.taobao.mtop.SsrOrange.1
                @Override // com.taobao.orange.OConfigListener
                public void onConfigUpdate(String str, Map<String, String> map) {
                    Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
                    Log.d("ssr_SsrOrange", "SsrOrange === registerListener === nameSpace为：" + str + " === 获取到的configs: " + configs);
                    SsrOrange.this.mSsrConfig = configs;
                    SsrSPUtil.getInstance(SsrOrange.sContext).putMapData("mtop_ssr_adapter", configs);
                }
            }, false);
            OrangeConfig.getInstance().getConfigs("mtop_ssr_adapter");
        }
    }

    public String getConfig(String str, String str2) {
        if (!sOrangeValid) {
            return "";
        }
        Map<String, String> map = this.mSsrConfig;
        if (map == null || map.size() == 0) {
            this.mSsrConfig = SsrSPUtil.getInstance(sContext).getMapData("mtop_ssr_adapter");
        }
        Map<String, String> map2 = this.mSsrConfig;
        if (map2 == null || map2.size() == 0) {
            return str2;
        }
        String str3 = this.mSsrConfig.get(str);
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    public static Context getContext() {
        Context context = sContext;
        if (context != null) {
            return context;
        }
        synchronized (SsrOrange.class) {
            Context context2 = sContext;
            if (context2 != null) {
                return context2;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                sContext = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return sContext;
        }
    }
}
