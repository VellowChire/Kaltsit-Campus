package com.alibaba.android.umbrella.link.util;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.UMStringUtils;
import com.alibaba.fastjson.JSON;
import com.p1450ta.utdid2.device.UTUtdid;
import com.p1580ut.mini.UTPageHitHelper;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public final class UMLinkLogUtils {
    public static String getThreadId() {
        Thread threadCurrentThread = Thread.currentThread();
        String name = UMStringUtils.isEmpty(threadCurrentThread.getName()) ? "default_thread" : threadCurrentThread.getName();
        long id = threadCurrentThread.getId();
        ThreadGroup threadGroup = threadCurrentThread.getThreadGroup();
        String name2 = "default_group";
        if (threadGroup != null && !UMStringUtils.isEmpty(threadGroup.getName())) {
            name2 = threadGroup.getName();
        }
        return name2 + "|" + name + "|" + id;
    }

    public static String getPageName() {
        return UTPageHitHelper.getInstance().getCurrentPageName();
    }

    public static String getLLTimestamp() {
        return String.valueOf(System.currentTimeMillis() - 1546272000433L);
    }

    public static String getUtdid() {
        try {
            return UTUtdid.instance(null).getValue();
        } catch (Throwable unused) {
            return String.valueOf(SystemClock.currentThreadTimeMillis());
        }
    }

    public static String getTraceIds(MtopResponse mtopResponse) {
        Map<String, List<String>> headerFields;
        if (mtopResponse == null || (headerFields = mtopResponse.getHeaderFields()) == null) {
            return "";
        }
        String oneHeader = getOneHeader(headerFields, "mtop-buytraceid");
        if (UMStringUtils.isNotEmpty(oneHeader)) {
            return oneHeader;
        }
        String oneHeader2 = getOneHeader(headerFields, "x-eagleeye-id");
        if (UMStringUtils.isNotEmpty(oneHeader2)) {
            return oneHeader2;
        }
        String oneHeader3 = getOneHeader(headerFields, HttpHeaderConstant.EAGLE_TRACE_ID);
        if (UMStringUtils.isNotEmpty(oneHeader3)) {
            return oneHeader3;
        }
        String oneHeader4 = getOneHeader(headerFields, "EagleEye-TraceId");
        return UMStringUtils.isNotEmpty(oneHeader4) ? oneHeader4 : "";
    }

    public static String getOneHeader(@NonNull Map<String, List<String>> map, @NonNull String str) {
        List<String> list = map.get(str);
        if (list != null && !list.isEmpty()) {
            String strValueOf = String.valueOf(list.get(0));
            return UMStringUtils.isNotEmpty(strValueOf) ? strValueOf : "";
        }
        return "";
    }

    public static String ensureText(@Nullable String str) {
        return UMStringUtils.isEmpty(str) ? "" : str;
    }

    public static String toUnifiedString(@Nullable Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            return obj.toString();
        }
        return JSON.toJSONString(obj);
    }
}
