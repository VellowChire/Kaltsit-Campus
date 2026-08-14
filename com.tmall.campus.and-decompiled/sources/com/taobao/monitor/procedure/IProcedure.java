package com.taobao.monitor.procedure;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IProcedure {
    public static final IProcedure DEFAULT = new Default();

    IProcedure addBiz(String str, Map<String, Object> map);

    IProcedure addProperty(String str, Object obj);

    IProcedure addStatistic(String str, Object obj);

    IProcedure begin();

    IProcedure end();

    IProcedure end(boolean z);

    IProcedure event(String str, Map<String, Object> map);

    boolean isAlive();

    IProcedure onSubTaskBegin(String str, long j);

    IProcedure onSubTaskSuccess(String str, long j, Map<String, Object> map);

    IProcedure stage(String str, long j);

    IProcedure stageIfAbsent(String str, long j);

    String topicSession();
}
