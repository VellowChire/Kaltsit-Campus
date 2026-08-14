package com.tmall.campus.bizwebview.plugin.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PayChannel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/bean/PayChannel;", "", "(Ljava/lang/String;I)V", "UNIONPAY", "ALIPAY", "WECHAT", "TAOBAO", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PayChannel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PayChannel[] $VALUES;
    public static final PayChannel UNIONPAY = new PayChannel("UNIONPAY", 0);
    public static final PayChannel ALIPAY = new PayChannel("ALIPAY", 1);
    public static final PayChannel WECHAT = new PayChannel("WECHAT", 2);
    public static final PayChannel TAOBAO = new PayChannel("TAOBAO", 3);

    private static final /* synthetic */ PayChannel[] $values() {
        return new PayChannel[]{UNIONPAY, ALIPAY, WECHAT, TAOBAO};
    }

    @NotNull
    public static EnumEntries<PayChannel> getEntries() {
        return $ENTRIES;
    }

    public static PayChannel valueOf(String str) {
        return (PayChannel) Enum.valueOf(PayChannel.class, str);
    }

    public static PayChannel[] values() {
        return (PayChannel[]) $VALUES.clone();
    }

    private PayChannel(String str, int i) {
    }

    static {
        PayChannel[] payChannelArr$values = $values();
        $VALUES = payChannelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(payChannelArr$values);
    }
}
