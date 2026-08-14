package com.ubixnow.core.api;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ubixnow.ooooo.C23660u;
import com.ubixnow.ooooo.C23662w;
import com.ubixnow.ooooo.C23663x;
import com.ubixnow.ooooo.o0000O0;
import com.ubixnow.ooooo.o0000O0O;
import com.ubixnow.ooooo.o00O0000;
import com.ubixnow.ooooo.o00OOOOo;
import com.ubixnow.ooooo.o0O00o00;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.o0OO0;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.o0oO0Ooo;
import com.ubixnow.ooooo.o0oOOo;
import com.ubixnow.ooooo.oO00OOOo;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.ooooo.oO0O00O;
import com.ubixnow.ooooo.oOo000o0;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: loaded from: classes7.dex */
public class UMNAdManager {
    public static boolean isInit = false;
    public static String localStrategyPath = "ubix_now_strategy";
    private static UMNAdManager manger;
    private UMNAdConfig adConfig;
    private Context mApplicationContext;
    public UMNAdConfig mConfig;

    public static UMNAdManager getInstance() {
        if (manger == null) {
            synchronized (UMNAdManager.class) {
                try {
                    if (manger == null) {
                        manger = new UMNAdManager();
                    }
                } finally {
                }
            }
        }
        return manger;
    }

    public static String getSdkVersion() {
        return o0000O0.OooO0O0;
    }

    private void initDebugTool(Context context) {
        try {
            Class<?> cls = Class.forName("com.ubixnow.debugtool.DebugTool");
            cls.getDeclaredMethod("init", Context.class).invoke(cls, context);
            Log.e("----ubix", "广告调试工具已开启");
        } catch (Throwable unused) {
        }
    }

    private void initDefaultConfig() {
        if (oO00OOOo.OooO00o(o0OO000.o000000O.OooO0OO).booleanValue()) {
            oO00OOOo.OooO00o(o0OO000.o000000O.OooO0O0, o0OO000.o000000O.Oooo00O);
            oO00OOOo.OooO00o(o0OO000.o000000O.OooO0OO, Boolean.FALSE);
        }
        int iOooO00o = oO00OOOo.OooO00o(o0OO000.o000000O.Oooo00o, 20);
        UbixDefaultConstants.cacheLimitCount = iOooO00o != -1 ? iOooO00o : 20;
        int iOooO00o2 = oO00OOOo.OooO00o(o0OO000.o000000O.Oooo0, 30);
        UbixDefaultConstants.cacheLimitTime = iOooO00o2 != -1 ? iOooO00o2 : 30;
        int iOooO00o3 = oO00OOOo.OooO00o(o0OO000.o000000O.Oooo0OO, 0);
        UbixDefaultConstants.strategyCacheExpireTime = iOooO00o3 == -1 ? 0L : iOooO00o3;
        int iOooO00o4 = oO00OOOo.OooO00o(o0OO000.o000000O.Oooo0o0, 0);
        int iOooO00o5 = oO00OOOo.OooO00o(o0OO000.o000000O.Oooo0o, 0);
        UbixDefaultConstants.s2sStrategyInterval = iOooO00o5 == -1 ? 0L : iOooO00o5;
        UbixDefaultConstants.requestStrategyInterval = iOooO00o4 != -1 ? iOooO00o4 : 0L;
    }

    private boolean initSDK(UMNAdConfig uMNAdConfig) {
        oO00o00O.OooO00o(uMNAdConfig.isDebug);
        C23663x.OooO00o();
        C23663x.OooO00o(uMNAdConfig.privacyConfig, false);
        o0000O0O.OooO00o(this.mConfig);
        C23662w.OooO00o(BaseUtils.getContext());
        o0OO000.o000oOoO.OooO0o0 = oO00OOOo.OooO0o0(o0OO000.o000000O.OooOo00).equals("") ? "all" : oO00OOOo.OooO0o0(o0OO000.o000000O.OooOo00);
        initTracking();
        o0OO0.OooO00o();
        initDefaultConfig();
        o0oOOo.OooO00o(o0O0o.OooO00o, o0oOOo.OooO00o(o0O0o.OooO0O0));
        if (TextUtils.isEmpty(uMNAdConfig.appId)) {
            Log.e(oO00o00O.OooO0O0, "初始化失败-AppID为空");
            o0oOOo.OooO00o(o0O0o.OooO0o0, o0oOOo.OooO00o(o0O0o.OooO0o, "AppID为空", ""));
            return false;
        }
        new o0O00o00(uMNAdConfig).OooO0O0();
        o0oO0Ooo.OooO00o(this.mConfig.appId);
        return true;
    }

    private void initTracking() {
        oOo000o0 ooo000o0 = new oOo000o0(o0OO000.OooO00o.OooO0OO + o0OO000.OooO00o.OooOOOO);
        ooo000o0.OooO0Oo();
        ooo000o0.OooO0O0(false);
        ooo000o0.OooO00o(oO00OOOo.OooO00o(o0OO000.o000000O.OooOOOO, 5));
        ooo000o0.OooO0O0(oO00OOOo.OooO00o(o0OO000.o000000O.OooOOOo, 15000));
        oO0O00O.OooO0O0(BaseUtils.getContext(), ooo000o0);
    }

    private void initWM(Context context) {
        o00OOOOo.OooO00o((Application) context.getApplicationContext());
    }

    public static void setLocalStrategyAssetPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        localStrategyPath = str;
    }

    public static void updatePrivacyConfig(UMNPrivacyConfig uMNPrivacyConfig) {
        C23663x.OooO00o(uMNPrivacyConfig, true);
    }

    public void asyncInit(Context context, UMNAdConfig uMNAdConfig) {
        this.mApplicationContext = context;
        this.adConfig = uMNAdConfig;
    }

    public UMNAdConfig getConfig() {
        return this.mConfig;
    }

    public synchronized void init(Context context, UMNAdConfig uMNAdConfig) {
        if (context == null || uMNAdConfig == null) {
            Log.e(oO00o00O.OooO0O0, "初始化失败，请检查参数是否为空");
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            BaseUtils.init(context.getApplicationContext());
            this.mConfig = uMNAdConfig;
            Log.e("---pub_init_parameter", "setAppId: " + this.mConfig.appId);
            boolean zInitSDK = initSDK(uMNAdConfig);
            try {
                initWM(context);
            } catch (Exception unused) {
            }
            if (zInitSDK) {
                isInit = true;
                o0oOOo.OooO00o(o0O0o.OooO0OO, o0oOOo.OooO00o(o0O0o.OooO0Oo, System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
    }

    public void start(UMNInitCallBack uMNInitCallBack) {
        UMNAdConfig uMNAdConfig;
        final o00O0000 o00o0000 = new o00O0000(uMNInitCallBack);
        if (isInit) {
            o00o0000.OooO00o();
            return;
        }
        if (this.mApplicationContext == null || (uMNAdConfig = this.adConfig) == null) {
            o00o0000.OooO00o(-1, "初始化失败，请检查参数是否为空");
        } else if (TextUtils.isEmpty(uMNAdConfig.appId)) {
            o00o0000.OooO00o(-2, "初始化失败-AppID为空");
        } else {
            C23660u.OooO00o("init_thread").OooO0OO(new Runnable() { // from class: com.ubixnow.core.api.UMNAdManager.1
                @Override // java.lang.Runnable
                public void run() {
                    UMNAdManager uMNAdManager = UMNAdManager.this;
                    uMNAdManager.init(uMNAdManager.mApplicationContext, UMNAdManager.this.adConfig);
                    if (UMNAdManager.isInit) {
                        o00o0000.OooO00o();
                    } else {
                        o00o0000.OooO00o(-3, "初始化失败，请检查参数");
                    }
                }
            });
        }
    }
}
