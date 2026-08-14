package com.taobao.accs.net;

import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import com.taobao.accs.connection.ConnectionServiceManager;

/* JADX INFO: loaded from: classes6.dex */
public class AccsSessionCenter {
    private static final String TAG = "AccsSessionCenter";

    public static Session getThrowsException(SessionCenter sessionCenter, String str, long j) throws Exception {
        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            return sessionCenter.getThrowsException(str, j);
        }
        return null;
    }

    public static Session getThrowsException(SessionCenter sessionCenter, String str, ConnType.TypeLevel typeLevel, long j) throws Exception {
        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            return sessionCenter.getThrowsException(str, typeLevel, j);
        }
        return null;
    }

    public static Session get(SessionCenter sessionCenter, String str, long j) {
        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            return sessionCenter.get(str, j);
        }
        return null;
    }

    public static Session get(SessionCenter sessionCenter, String str, ConnType.TypeLevel typeLevel, long j) {
        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            return sessionCenter.get(str, typeLevel, j);
        }
        return null;
    }
}
