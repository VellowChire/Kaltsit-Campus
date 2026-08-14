package com.alibaba.android.ultron.trade.utils;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.UMLinkLog;
import com.alibaba.android.umbrella.link.export.UMUserData;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UmbrellaUtils {
    public static void commitOpenUrlFail(String str, String str2, Map<String, String> map) {
        UmbrellaTracker.commitFailureStability("umbrella.event.openurl", "ultron.trade.open.url", "1.0", "ultronTrade", "biz_unknow", map, str, str2);
    }

    public static void logUIAction(@Nullable String str, @Nullable Object obj, @Nullable Object obj2, @Nullable ArrayList arrayList) {
        try {
            UMLinkLog.logUIAction("ultronTrade", TextUtils.isEmpty(str) ? "" : str, null, "1", "", IAKPopRender.RenderType.ULTRON, null, null, UMUserData.fromArg("data", obj).putArg("cellModule", obj2).putArg("viewParams", arrayList));
        } catch (Throwable th) {
            Log.e("BIZ_CODE_UNKNOW", "", th);
        }
    }
}
