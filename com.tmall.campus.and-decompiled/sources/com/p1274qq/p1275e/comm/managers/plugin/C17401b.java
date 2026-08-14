package com.p1274qq.p1275e.comm.managers.plugin;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.p1274qq.p1275e.comm.constants.CustomPkgConstants;
import com.p1274qq.p1275e.comm.constants.Sig;
import com.p1274qq.p1275e.comm.managers.status.SDKStatus;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.qq.e.comm.managers.plugin.b */
/* JADX INFO: loaded from: classes6.dex */
class C17401b {
    /* JADX INFO: renamed from: a */
    public static void m76245a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76244a(Context context, File file, File file2) throws Exception {
        FileOutputStream fileOutputStream;
        InputStream inputStreamOpen;
        boolean zM76267a;
        AssetManager assets = context.getAssets();
        InputStream inputStream = null;
        try {
            String[] list = assets.list(C17407h.m76261a());
            if (Arrays.binarySearch(list, C17407h.m76270b()) < 0) {
                String str = "Asset Error " + ((list == null || list.length <= 0) ? "no asset" : TextUtils.join(SymbolExpUtil.SYMBOL_COMMA, list));
                GDTLogger.m76282e(str);
                throw new Exception(str);
            }
            String str2 = C17407h.m76261a() + File.separator + C17407h.m76270b();
            String str3 = Sig.ASSET_PLUGIN_SIG;
            if (str3 == null) {
                str3 = "";
            }
            C17407h.m76263a(context);
            C17407h.m76266a(SDKStatus.getBuildInPluginVersion() + "#####" + str3, file2);
            if (TextUtils.isEmpty(CustomPkgConstants.getAssetPluginXorKey())) {
                zM76267a = C17407h.m76269a(assets.open(str2), file);
                fileOutputStream = null;
            } else {
                inputStreamOpen = assets.open(str2);
                try {
                    if (!file.canWrite()) {
                        file.setWritable(true);
                    }
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bytes = CustomPkgConstants.getAssetPluginXorKey().getBytes(Charset.forName("UTF-8"));
                        byte[] bArr = new byte[1024];
                        int length = bytes.length;
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            int i3 = inputStreamOpen.read(bArr);
                            if (i3 <= 0) {
                                break;
                            }
                            int i4 = 0;
                            while (i4 < i3) {
                                int i5 = i2 + 1;
                                if (i2 >= 64) {
                                    bArr[i4] = (byte) (bytes[i % length] ^ bArr[i4]);
                                    i++;
                                }
                                i4++;
                                i2 = i5;
                            }
                            fileOutputStream.write(bArr, 0, i3);
                        }
                        inputStream = inputStreamOpen;
                        zM76267a = true;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            GDTLogger.m76283e("插件加载失败", th);
                            throw th;
                        } finally {
                            m76245a(inputStreamOpen);
                            m76245a(fileOutputStream);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                    inputStream = inputStreamOpen;
                    inputStreamOpen = inputStream;
                    GDTLogger.m76283e("插件加载失败", th);
                    throw th;
                }
            }
            if (zM76267a) {
                try {
                    zM76267a = C17407h.m76267a(file, context);
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamOpen = inputStream;
                    GDTLogger.m76283e("插件加载失败", th);
                    throw th;
                }
            }
            if (!zM76267a) {
                throw new Exception("Plugin prepare failed");
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }
}
