package com.tmall.campus.push.protocol;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProtocolMessageReceiver.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/push/protocol/ProtocolMessageReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "Companion", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ProtocolMessageReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        MessageInfo messageInfo = intent != null ? (MessageInfo) intent.getParcelableExtra("message") : null;
        if (messageInfo != null) {
            MessageDispatcher.INSTANCE.dispatchMessage(messageInfo);
            Logger logger = Logger.INSTANCE;
            String jSONString = JSON.toJSONString(messageInfo);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            Logger.d$default(logger, "ProtocolMessageReceiver", jSONString, null, 4, null);
        }
    }
}
