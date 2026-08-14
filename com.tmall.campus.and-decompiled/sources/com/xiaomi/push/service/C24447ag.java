package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.push.C24204bn;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.service.ag */
/* JADX INFO: loaded from: classes8.dex */
public class C24447ag {

    /* JADX INFO: renamed from: a */
    public static Object f77899a = new Object();

    /* JADX INFO: renamed from: a */
    public static Map<String, Queue<String>> f77900a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static boolean m86016a(XMPushService xMPushService, String str, String str2) {
        synchronized (f77899a) {
            try {
                SharedPreferences sharedPreferences = xMPushService.getSharedPreferences("push_message_ids", 0);
                Queue<String> queue = f77900a.get(str);
                if (queue == null) {
                    String[] strArrSplit = sharedPreferences.getString(str, "").split(SymbolExpUtil.SYMBOL_COMMA);
                    LinkedList linkedList = new LinkedList();
                    for (String str3 : strArrSplit) {
                        linkedList.add(str3);
                    }
                    f77900a.put(str, linkedList);
                    queue = linkedList;
                }
                if (queue.contains(str2)) {
                    return true;
                }
                queue.add(str2);
                if (queue.size() > 25) {
                    queue.poll();
                }
                String strM84196a = C24204bn.m84196a(queue, SymbolExpUtil.SYMBOL_COMMA);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(str, strM84196a);
                editorEdit.commit();
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
