package com.tmall.campus.messager.system;

import com.alibaba.dingpaas.aim.AIMMessage;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.messager.chat.bean.DisplayInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SystemMessageInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b'\u0010(J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004\"\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0004R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0004R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\u0004R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001f\u0010\u0004R\"\u0010!\u001a\u00020 8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/messager/system/SystemMessageInfo;", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "timeStr", "Ljava/lang/String;", "getTimeStr", "setTimeStr", "(Ljava/lang/String;)V", "message", "getMessage", XQRichTextView.IMAGE_URL, "getImageUrl", "actionText", "getActionText", "actionUrl", "getActionUrl", RemoteMessageConst.Notification.ICON, "getIcon", "title", "getTitle", RemoteMessageConst.MSGID, "getMsgId", "Lcom/alibaba/dingpaas/aim/AIMMessage;", LiveConfigKey.ORIGIN, "Lcom/alibaba/dingpaas/aim/AIMMessage;", "getOrigin", "()Lcom/alibaba/dingpaas/aim/AIMMessage;", "setOrigin", "(Lcom/alibaba/dingpaas/aim/AIMMessage;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/dingpaas/aim/AIMMessage;)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class SystemMessageInfo extends DisplayInfo {

    @Nullable
    public final String actionText;

    @Nullable
    public final String actionUrl;

    @Nullable
    public final String icon;

    @Nullable
    public final String imageUrl;

    @Nullable
    public final String message;

    @Nullable
    public final String msgId;

    @NotNull
    public AIMMessage origin;

    @Nullable
    public String timeStr;

    @Nullable
    public final String title;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemMessageInfo)) {
            return false;
        }
        SystemMessageInfo systemMessageInfo = (SystemMessageInfo) other;
        return Intrinsics.areEqual(this.timeStr, systemMessageInfo.timeStr) && Intrinsics.areEqual(this.message, systemMessageInfo.message) && Intrinsics.areEqual(this.imageUrl, systemMessageInfo.imageUrl) && Intrinsics.areEqual(this.actionText, systemMessageInfo.actionText) && Intrinsics.areEqual(this.actionUrl, systemMessageInfo.actionUrl) && Intrinsics.areEqual(this.icon, systemMessageInfo.icon) && Intrinsics.areEqual(this.title, systemMessageInfo.title) && Intrinsics.areEqual(this.msgId, systemMessageInfo.msgId) && Intrinsics.areEqual(this.origin, systemMessageInfo.origin);
    }

    public int hashCode() {
        String str = this.timeStr;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.actionText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.actionUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.icon;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.title;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.msgId;
        return ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.origin.hashCode();
    }

    @NotNull
    public String toString() {
        return "SystemMessageInfo(timeStr=" + this.timeStr + ", message=" + this.message + ", imageUrl=" + this.imageUrl + ", actionText=" + this.actionText + ", actionUrl=" + this.actionUrl + ", icon=" + this.icon + ", title=" + this.title + ", msgId=" + this.msgId + ", origin=" + this.origin + DinamicTokenizer.TokenRPR;
    }

    @Override // com.tmall.campus.messager.chat.bean.DisplayInfo
    @Nullable
    public String getTimeStr() {
        return this.timeStr;
    }

    @Override // com.tmall.campus.messager.chat.bean.DisplayInfo
    public void setTimeStr(@Nullable String str) {
        this.timeStr = str;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final String getActionText() {
        return this.actionText;
    }

    @Nullable
    public final String getActionUrl() {
        return this.actionUrl;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Override // com.tmall.campus.messager.chat.bean.DisplayInfo
    @NotNull
    public AIMMessage getOrigin() {
        return this.origin;
    }

    @Override // com.tmall.campus.messager.chat.bean.DisplayInfo
    public void setOrigin(@NotNull AIMMessage aIMMessage) {
        Intrinsics.checkNotNullParameter(aIMMessage, "<set-?>");
        this.origin = aIMMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemMessageInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @NotNull AIMMessage origin) {
        super(origin, str);
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.timeStr = str;
        this.message = str2;
        this.imageUrl = str3;
        this.actionText = str4;
        this.actionUrl = str5;
        this.icon = str6;
        this.title = str7;
        this.msgId = str8;
        this.origin = origin;
    }
}
