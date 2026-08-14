package com.p1274qq.p1275e.comm.managers;

import android.content.Context;
import com.p1274qq.p1275e.comm.util.GDTLogger;

/* JADX INFO: loaded from: classes6.dex */
public class GDTAdSdk {

    public interface OnStartListener {
        void onStartFailed(Exception exc);

        void onStartSuccess();
    }

    public static IGDTAdManager getGDTAdManger() {
        return C17398a.m76213b();
    }

    @Deprecated
    public static void init(Context context, String str) {
        GDTLogger.m76285w("该方法已被废弃，请尽快切换初始化接口为GDTAdSdk#initWithoutStart、GDTAdSdk#start，详见接入文档或咨询技术支持。");
        C17398a.m76213b().m76217b(context, str, true);
    }

    public static void initWithoutStart(Context context, String str) {
        C17398a.m76213b().m76217b(context, str, false);
    }

    public static void start(OnStartListener onStartListener) {
        C17398a.m76213b().m76216a(onStartListener);
    }
}
