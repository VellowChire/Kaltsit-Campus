package com.tmall.campus.bizwebview.push;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.bean.CardInfo;
import com.tmall.campus.push.protocol.MessageDispatcher;
import com.tmall.campus.push.protocol.MessageSubscriber;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CollectCardPushProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/push/CollectCardPushProcessor;", "Lcom/tmall/campus/push/protocol/MessageSubscriber;", "", "init", "()V", "", "data", "onMessageReceived", "(Ljava/lang/String;)V", "<init>", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CollectCardPushProcessor implements MessageSubscriber {

    @NotNull
    public static final CollectCardPushProcessor INSTANCE = new CollectCardPushProcessor();

    public final void init() {
        MessageDispatcher.INSTANCE.subscribe("CARD", this);
    }

    @Override // com.tmall.campus.push.protocol.MessageSubscriber
    public void onMessageReceived(@Nullable String data) {
        Logger.d$default(Logger.INSTANCE, "CollectCardPushProcessor", String.valueOf(data), null, 4, null);
        if (data == null) {
            return;
        }
        try {
            CardInfo cardInfo = (CardInfo) JSON.parseObject(data, CardInfo.class);
            SimpleDialogManager simpleDialogManager = SimpleDialogManager.INSTANCE;
            Intrinsics.checkNotNull(cardInfo);
            simpleDialogManager.showCardDialog(cardInfo);
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "CollectCardPushProcessor", String.valueOf(e.getMessage()), null, 4, null);
        }
    }
}
