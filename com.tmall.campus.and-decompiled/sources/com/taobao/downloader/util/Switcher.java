package com.taobao.downloader.util;

import android.content.Context;
import com.taobao.downloader.Configuration;
import com.taobao.downloader.download.protocol.DLConfig;
import com.taobao.downloader.download.protocol.DLConnection;
import com.taobao.downloader.download.protocol.huc.HUCConnection;
import com.taobao.downloader.request.Item;

/* JADX INFO: loaded from: classes6.dex */
public class Switcher {
    public static boolean useUniformTmpDir() {
        Context context = Configuration.sContext;
        return false;
    }

    public static DLConnection getConnection(Item item, DLConfig dLConfig) {
        if (Configuration.dlConnectionClazz == null) {
            return new HUCConnection();
        }
        if (canUseAnetConnection(item.size, dLConfig)) {
            try {
                return Configuration.dlConnectionClazz.newInstance();
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e2) {
                e2.printStackTrace();
            }
        }
        return new HUCConnection();
    }

    public static boolean canUseAnetConnection(long j, DLConfig dLConfig) {
        Context context = Configuration.sContext;
        return true;
    }

    public static int getDLReadBufferSize() {
        Context context = Configuration.sContext;
        return DLConfig.LARGE_BUFFER_SIZE;
    }
}
