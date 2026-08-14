package com.taobao.android.dinamicx;

import android.content.Context;
import android.util.Log;
import com.taobao.android.dinamic.DRegisterCenter;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamicx.DXGlobalInitConfig;

/* JADX INFO: loaded from: classes6.dex */
public class AliDinamicX {
    private static boolean init = false;

    public static void init(Context context, DXGlobalInitConfig.Builder builder, boolean z) {
        if (init) {
            return;
        }
        if (builder != null) {
            builder.withWebImageInterface(new AliDXImageViewImpl());
            builder.withRichTextImageInterface(new AliDXRichTextImageImpl());
            builder.withHardwareInterface(new AliDXHardwareInterfaceImpl());
            builder.withAppMonitor(new DXAppMonitorImpl());
            builder.withRemoteDebugLog(new DXRemoteLogImpl());
            builder.withDxDownloader(new DXHttpLoader());
            builder.withUmbrellaImpl(new DXUmbrellaImpl());
        }
        init(context, builder, true, z);
        init = true;
    }

    public static void initV3(Context context, DXGlobalInitConfig.Builder builder, boolean z) {
        if (init) {
            return;
        }
        init(context, builder, false, z);
        init = true;
    }

    private static void init(Context context, DXGlobalInitConfig.Builder builder, boolean z, boolean z2) {
        boolean z3;
        if (z) {
            try {
                initV2(context, z2);
            } catch (Exception e) {
                Log.e("DinamicException", "AliDinamicX v2 init failed", e);
            }
        }
        try {
            if (builder != null) {
                builder.withDebug(z2);
                DXGlobalInitConfig dXGlobalInitConfigBuild = builder.build();
                boolean z4 = true;
                if (dXGlobalInitConfigBuild.dxWebImageInterface == null) {
                    builder.withWebImageInterface(new AliDXImageViewImpl());
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (dXGlobalInitConfigBuild.dxRichTextImageInterface == null) {
                    builder.withRichTextImageInterface(new AliDXRichTextImageImpl());
                    z3 = true;
                }
                if (dXGlobalInitConfigBuild.appMonitor == null) {
                    builder.withAppMonitor(new DXAppMonitorImpl());
                    z3 = true;
                }
                if (dXGlobalInitConfigBuild.remoteDebugLog == null) {
                    builder.withRemoteDebugLog(new DXRemoteLogImpl());
                    z3 = true;
                }
                if (dXGlobalInitConfigBuild.dxDownloader == null) {
                    builder.withDxDownloader(new DXHttpLoader());
                    z3 = true;
                }
                if (dXGlobalInitConfigBuild.umbrellaImpl == null) {
                    builder.withUmbrellaImpl(new DXUmbrellaImpl());
                } else {
                    z4 = z3;
                }
                if (dXGlobalInitConfigBuild.dxHardwareInterface == null) {
                    builder.withHardwareInterface(new AliDXHardwareInterfaceImpl());
                } else {
                    if (z4) {
                    }
                    DinamicXEngine.initialize(context, dXGlobalInitConfigBuild);
                    return;
                }
                dXGlobalInitConfigBuild = builder.build();
                DinamicXEngine.initialize(context, dXGlobalInitConfigBuild);
                return;
            }
            DinamicXEngine.initialize(context, null);
        } catch (Exception e2) {
            Log.e("DinamicException", "AliDinamicX registerView failed", e2);
        }
    }

    private static void initV2(Context context, boolean z) {
        Dinamic.init(context.getApplicationContext(), z);
        DRegisterCenter.shareCenter().registerHttpLoader(new HttpLoader());
        DRegisterCenter.shareCenter().registerImageInterface(new AliImageViewImpl());
        DRegisterCenter.shareCenter().registerAppMonitor(new AppMonitorImpl());
        DRegisterCenter.shareCenter().registerRemoteDebugLog(new RemoteLogImpl());
    }

    public static void launcherV3(Context context, DXGlobalInitConfig.Builder builder, boolean z) {
        if (init) {
            return;
        }
        if (builder != null) {
            builder.withWebImageInterface(new AliDXImageViewImpl());
            builder.withRichTextImageInterface(new AliDXRichTextImageImpl());
            builder.withAppMonitor(new DXAppMonitorImpl());
            builder.withRemoteDebugLog(new DXRemoteLogImpl());
            builder.withDxDownloader(new DXHttpLoader());
            builder.withUmbrellaImpl(new DXUmbrellaImpl());
        }
        init(context, builder, false, z);
        init = true;
    }

    public static void launcherV2(Context context, boolean z) {
        try {
            initV2(context, z);
        } catch (Exception e) {
            Log.e("DinamicException", "AliDinamicX v2 init failed", e);
        }
    }
}
