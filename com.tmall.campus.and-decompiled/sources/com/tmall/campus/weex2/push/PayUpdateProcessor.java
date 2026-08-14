package com.tmall.campus.weex2.push;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.ext.WeexInstanceLegacyExt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.push.protocol.MessageDispatcher;
import com.tmall.campus.push.protocol.MessageSubscriber;
import com.tmall.campus.weex2.WeexActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PayUpdateProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/weex2/push/PayUpdateProcessor;", "Lcom/tmall/campus/push/protocol/MessageSubscriber;", "", "init", "()V", "", "data", "onMessageReceived", "(Ljava/lang/String;)V", "Lcom/alibaba/fastjson/JSONObject;", "updatePaySuccessPage", "(Lcom/alibaba/fastjson/JSONObject;)V", "<init>", "campus_weex2_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PayUpdateProcessor implements MessageSubscriber {

    @NotNull
    public static final PayUpdateProcessor INSTANCE = new PayUpdateProcessor();

    public final void init() {
        MessageDispatcher.INSTANCE.subscribe("PAYMENT_SUCCESSFUL_UPDATE", this);
    }

    @Override // com.tmall.campus.push.protocol.MessageSubscriber
    public void onMessageReceived(@Nullable String data) {
        Logger.d$default(Logger.INSTANCE, "PayUpdateProcessor", "onMessageReceived: " + data, null, 4, null);
        if (data == null) {
            return;
        }
        try {
            JSONObject object = JSON.parseObject(data);
            String string = object.getString("outOrderId");
            if (string != null && string.length() != 0) {
                Intrinsics.checkNotNull(object);
                updatePaySuccessPage(object);
            }
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "PayUpdateProcessor", "onMessageReceived error: " + e.getMessage(), null, 4, null);
            e.printStackTrace();
        }
    }

    public final void updatePaySuccessPage(JSONObject data) {
        WeexInstance weexInstance;
        Logger.i$default(Logger.INSTANCE, "PayUpdateProcessor", "updatePaySuccessPage content: " + data, null, 4, null);
        WeakReference<WeexInstance> weexInstanceRef = WeexActivity.INSTANCE.getWeexInstanceRef();
        if (weexInstanceRef == null || (weexInstance = weexInstanceRef.get()) == null) {
            return;
        }
        WeexInstanceLegacyExt weexInstanceLegacyExt = weexInstance instanceof WeexInstanceLegacyExt ? (WeexInstanceLegacyExt) weexInstance : null;
        if (weexInstanceLegacyExt != null) {
            weexInstanceLegacyExt.fireGlobalEvent("payment-successful-update", data);
        }
    }
}
