package com.tmall.campus.messager.service.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OrderDetailStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/messager/service/api/OrderDetailStatus;", "", "msg", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "INIT", "TO_PAY", "REFUNDING", "PRICE_CHANGE", "REFUNDED", "APPEAL", "CLOSED", "WAIT_FULFIL", "FAIL_AND_RETRYABLE", "FULFILLING", "SUCCEED", "FULFIL_FAIL", "FAULT", "PRESETING", "EXPIRED", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class OrderDetailStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OrderDetailStatus[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String msg;
    public static final OrderDetailStatus INIT = new OrderDetailStatus("INIT", 0, "初始化");
    public static final OrderDetailStatus TO_PAY = new OrderDetailStatus("TO_PAY", 1, "待支付");
    public static final OrderDetailStatus REFUNDING = new OrderDetailStatus("REFUNDING", 2, "退款中");
    public static final OrderDetailStatus PRICE_CHANGE = new OrderDetailStatus("PRICE_CHANGE", 3, "改价");
    public static final OrderDetailStatus REFUNDED = new OrderDetailStatus("REFUNDED", 4, "退款成功");
    public static final OrderDetailStatus APPEAL = new OrderDetailStatus("APPEAL", 5, "申诉中");
    public static final OrderDetailStatus CLOSED = new OrderDetailStatus("CLOSED", 6, "已关闭");
    public static final OrderDetailStatus WAIT_FULFIL = new OrderDetailStatus("WAIT_FULFIL", 7, "等待启动");
    public static final OrderDetailStatus FAIL_AND_RETRYABLE = new OrderDetailStatus("FAIL_AND_RETRYABLE", 8, "失败可重试");
    public static final OrderDetailStatus FULFILLING = new OrderDetailStatus("FULFILLING", 9, "运行中");
    public static final OrderDetailStatus SUCCEED = new OrderDetailStatus("SUCCEED", 10, "已完成");
    public static final OrderDetailStatus FULFIL_FAIL = new OrderDetailStatus("FULFIL_FAIL", 11, "订单异常");
    public static final OrderDetailStatus FAULT = new OrderDetailStatus("FAULT", 12, "有故障");
    public static final OrderDetailStatus PRESETING = new OrderDetailStatus("PRESETING", 13, "预约中");
    public static final OrderDetailStatus EXPIRED = new OrderDetailStatus("EXPIRED", 14, "已过期");

    private static final /* synthetic */ OrderDetailStatus[] $values() {
        return new OrderDetailStatus[]{INIT, TO_PAY, REFUNDING, PRICE_CHANGE, REFUNDED, APPEAL, CLOSED, WAIT_FULFIL, FAIL_AND_RETRYABLE, FULFILLING, SUCCEED, FULFIL_FAIL, FAULT, PRESETING, EXPIRED};
    }

    @NotNull
    public static EnumEntries<OrderDetailStatus> getEntries() {
        return $ENTRIES;
    }

    public static OrderDetailStatus valueOf(String str) {
        return (OrderDetailStatus) Enum.valueOf(OrderDetailStatus.class, str);
    }

    public static OrderDetailStatus[] values() {
        return (OrderDetailStatus[]) $VALUES.clone();
    }

    private OrderDetailStatus(String str, int i, String str2) {
        this.msg = str2;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    static {
        OrderDetailStatus[] orderDetailStatusArr$values = $values();
        $VALUES = orderDetailStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(orderDetailStatusArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: OrderDetailStatus.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/messager/service/api/OrderDetailStatus$Companion;", "", "()V", "getMsg", "", "orderDetailStatus", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final String getMsg(@Nullable String orderDetailStatus) {
            if (orderDetailStatus == null) {
                orderDetailStatus = "";
            }
            try {
                return OrderDetailStatus.valueOf(orderDetailStatus).getMsg();
            } catch (IllegalArgumentException unused) {
                return "";
            }
        }
    }
}
