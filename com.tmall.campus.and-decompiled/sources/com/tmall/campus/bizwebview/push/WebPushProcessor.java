package com.tmall.campus.bizwebview.push;

import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.push.protocol.MessageDispatcher;
import com.tmall.campus.push.protocol.MessageSubscriber;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebPushProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/push/WebPushProcessor;", "Lcom/tmall/campus/push/protocol/MessageSubscriber;", "", "init", "()V", "", "data", "onMessageReceived", "(Ljava/lang/String;)V", "<init>", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class WebPushProcessor implements MessageSubscriber {

    @NotNull
    public static final WebPushProcessor INSTANCE = new WebPushProcessor();

    public final void init() {
        MessageDispatcher.INSTANCE.subscribe("SHARE", this);
    }

    @Override // com.tmall.campus.push.protocol.MessageSubscriber
    public void onMessageReceived(@Nullable String data) {
        Logger.d$default(Logger.INSTANCE, "WebPushProcessor", String.valueOf(data), null, 4, null);
        if (data == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(data);
        String string = jSONObject.getString("subtype");
        String string2 = jSONObject.getString("content");
        if (Intrinsics.areEqual(string, "UNVARNISHED_TRANSMISSION")) {
            WVStandardEventCenter.postNotificationToJS(string, string2);
        }
    }
}
