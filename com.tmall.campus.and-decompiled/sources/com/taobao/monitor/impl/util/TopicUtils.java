package com.taobao.monitor.impl.util;

import com.taobao.monitor.impl.common.Global;

/* JADX INFO: loaded from: classes6.dex */
public class TopicUtils {
    public static String getFullTopic(String str) {
        return Global.instance().getNamespace() + str;
    }
}
