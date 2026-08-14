package com.taobao.monitor.impl.util;

import android.text.TextUtils;
import com.taobao.monitor.procedure.IProcedure;

/* JADX INFO: loaded from: classes6.dex */
public class ProcedureUtils {
    public static void addPropertyIfNotNull(IProcedure iProcedure, String str, Object obj) {
        if (iProcedure == null || TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        iProcedure.addProperty(str, obj);
    }

    public static void addPropertyIfNotNullStr(IProcedure iProcedure, String str, Object obj) {
        if (iProcedure == null || TextUtils.isEmpty(str) || obj == null || TextUtils.isEmpty(obj.toString())) {
            return;
        }
        iProcedure.addProperty(str, obj);
    }

    public static void addStageIfGreaterZero(IProcedure iProcedure, String str, long j) {
        if (iProcedure == null || TextUtils.isEmpty(str) || j <= 0) {
            return;
        }
        iProcedure.stage(str, j);
    }
}
