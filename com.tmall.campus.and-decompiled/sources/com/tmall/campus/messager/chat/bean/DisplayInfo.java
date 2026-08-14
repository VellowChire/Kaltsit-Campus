package com.tmall.campus.messager.chat.bean;

import com.alibaba.dingpaas.aim.AIMMessage;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DisplayInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "", LiveConfigKey.ORIGIN, "Lcom/alibaba/dingpaas/aim/AIMMessage;", "timeStr", "", "(Lcom/alibaba/dingpaas/aim/AIMMessage;Ljava/lang/String;)V", "getOrigin", "()Lcom/alibaba/dingpaas/aim/AIMMessage;", "setOrigin", "(Lcom/alibaba/dingpaas/aim/AIMMessage;)V", "getTimeStr", "()Ljava/lang/String;", "setTimeStr", "(Ljava/lang/String;)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public class DisplayInfo {

    @NotNull
    private AIMMessage origin;

    @Nullable
    private String timeStr;

    public DisplayInfo(@NotNull AIMMessage origin, @Nullable String str) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
        this.timeStr = str;
    }

    @NotNull
    public AIMMessage getOrigin() {
        return this.origin;
    }

    @Nullable
    public String getTimeStr() {
        return this.timeStr;
    }

    public void setOrigin(@NotNull AIMMessage aIMMessage) {
        Intrinsics.checkNotNullParameter(aIMMessage, "<set-?>");
        this.origin = aIMMessage;
    }

    public void setTimeStr(@Nullable String str) {
        this.timeStr = str;
    }
}
