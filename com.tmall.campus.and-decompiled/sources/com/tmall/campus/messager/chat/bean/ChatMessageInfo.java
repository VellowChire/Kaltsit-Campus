package com.tmall.campus.messager.chat.bean;

import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgContent;
import com.alibaba.dingpaas.aim.AIMMsgContentType;
import com.alibaba.dingpaas.aim.AIMMsgCustomContent;
import com.alibaba.dingpaas.aim.AIMMsgSendStatus;
import com.bumptech.glide.load.model.GlideUrl;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.messager.chat.MessageOp;
import com.tmall.campus.utils.TimeUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatMessageInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003Je\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\u001e\u00100\u001a\u0012\u0012\u0004\u0012\u00020201j\b\u0012\u0004\u0012\u000202`32\u0006\u00104\u001a\u00020\u000bJ\t\u00105\u001a\u000206HÖ\u0001J\u0006\u00107\u001a\u00020\u000bJ\u0006\u00108\u001a\u00020\u000bJ\u0006\u00109\u001a\u00020\u000bJ\u0006\u0010:\u001a\u00020\u000bJ\u0006\u0010;\u001a\u00020\u000bJ\u0006\u0010<\u001a\u00020\u000bJ\u0006\u0010=\u001a\u00020\u000bJ\u0006\u0010>\u001a\u00020\u000bJ\u0006\u0010?\u001a\u00020\u000bJ\u0006\u0010@\u001a\u00020\u000bJ\u0006\u0010A\u001a\u00020\u000bJ\u0006\u0010B\u001a\u00020\u000bJ\u0006\u0010C\u001a\u00020\u000bJ\u0006\u0010D\u001a\u00020\u000bJ\t\u0010E\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014¨\u0006F"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "Ljava/io/Serializable;", "avatar", "", "text", "imageThumb", "Lcom/bumptech/glide/load/model/GlideUrl;", "imageLocal", "timeStr", "isSelf", "", ErrorMessageInfo.KEY, "Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", LiveConfigKey.ORIGIN, "Lcom/alibaba/dingpaas/aim/AIMMessage;", "(Ljava/lang/String;Ljava/lang/String;Lcom/bumptech/glide/load/model/GlideUrl;Ljava/lang/String;Ljava/lang/String;ZLcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;Lcom/alibaba/dingpaas/aim/AIMMessage;)V", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "getErrorMessage", "()Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", "setErrorMessage", "(Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;)V", "getImageLocal", "getImageThumb", "()Lcom/bumptech/glide/load/model/GlideUrl;", "()Z", "getOrigin", "()Lcom/alibaba/dingpaas/aim/AIMMessage;", "setOrigin", "(Lcom/alibaba/dingpaas/aim/AIMMessage;)V", "getText", "getTimeStr", "setTimeStr", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "getMessageOp", "Ljava/util/ArrayList;", "Lcom/tmall/campus/messager/chat/MessageOp;", "Lkotlin/collections/ArrayList;", "isCustomerService", "hashCode", "", "isAIReplyMessage", "isAIThinkingMessage", "isAudioMessage", "isFlowerMessage", "isImageMessage", "isOrderMessage", "isServerTipMessage", "isShareAINoteMessage", "isShareCardMessage", "isShareLinkMessage", "isSharePostMessage", "isTextMessage", "isVideoMessage", "needAiThink", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ChatMessageInfo extends DisplayInfo implements Serializable {

    @Nullable
    private String avatar;

    @Nullable
    private ErrorMessageInfo errorMessage;

    @Nullable
    private final String imageLocal;

    @Nullable
    private final GlideUrl imageThumb;
    private final boolean isSelf;

    @NotNull
    private AIMMessage origin;

    @Nullable
    private final String text;

    @Nullable
    private String timeStr;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GlideUrl getImageThumb() {
        return this.imageThumb;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageLocal() {
        return this.imageLocal;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTimeStr() {
        return this.timeStr;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsSelf() {
        return this.isSelf;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ErrorMessageInfo getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AIMMessage getOrigin() {
        return this.origin;
    }

    @NotNull
    public final ChatMessageInfo copy(@Nullable String avatar, @Nullable String text, @Nullable GlideUrl imageThumb, @Nullable String imageLocal, @Nullable String timeStr, boolean isSelf, @Nullable ErrorMessageInfo errorMessage, @NotNull AIMMessage origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new ChatMessageInfo(avatar, text, imageThumb, imageLocal, timeStr, isSelf, errorMessage, origin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessageInfo)) {
            return false;
        }
        ChatMessageInfo chatMessageInfo = (ChatMessageInfo) other;
        return Intrinsics.areEqual(this.avatar, chatMessageInfo.avatar) && Intrinsics.areEqual(this.text, chatMessageInfo.text) && Intrinsics.areEqual(this.imageThumb, chatMessageInfo.imageThumb) && Intrinsics.areEqual(this.imageLocal, chatMessageInfo.imageLocal) && Intrinsics.areEqual(this.timeStr, chatMessageInfo.timeStr) && this.isSelf == chatMessageInfo.isSelf && Intrinsics.areEqual(this.errorMessage, chatMessageInfo.errorMessage) && Intrinsics.areEqual(this.origin, chatMessageInfo.origin);
    }

    public int hashCode() {
        String str = this.avatar;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        GlideUrl glideUrl = this.imageThumb;
        int iHashCode3 = (iHashCode2 + (glideUrl == null ? 0 : glideUrl.hashCode())) * 31;
        String str3 = this.imageLocal;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timeStr;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.isSelf)) * 31;
        ErrorMessageInfo errorMessageInfo = this.errorMessage;
        return ((iHashCode5 + (errorMessageInfo != null ? errorMessageInfo.hashCode() : 0)) * 31) + this.origin.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChatMessageInfo(avatar=" + this.avatar + ", text=" + this.text + ", imageThumb=" + this.imageThumb + ", imageLocal=" + this.imageLocal + ", timeStr=" + this.timeStr + ", isSelf=" + this.isSelf + ", errorMessage=" + this.errorMessage + ", origin=" + this.origin + DinamicTokenizer.TokenRPR;
    }

    @Nullable
    public final String getAvatar() {
        return this.avatar;
    }

    public final void setAvatar(@Nullable String str) {
        this.avatar = str;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final GlideUrl getImageThumb() {
        return this.imageThumb;
    }

    @Nullable
    public final String getImageLocal() {
        return this.imageLocal;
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

    public final boolean isSelf() {
        return this.isSelf;
    }

    @Nullable
    public final ErrorMessageInfo getErrorMessage() {
        return this.errorMessage;
    }

    public final void setErrorMessage(@Nullable ErrorMessageInfo errorMessageInfo) {
        this.errorMessage = errorMessageInfo;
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
    public ChatMessageInfo(@Nullable String str, @Nullable String str2, @Nullable GlideUrl glideUrl, @Nullable String str3, @Nullable String str4, boolean z, @Nullable ErrorMessageInfo errorMessageInfo, @NotNull AIMMessage origin) {
        super(origin, str4);
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.avatar = str;
        this.text = str2;
        this.imageThumb = glideUrl;
        this.imageLocal = str3;
        this.timeStr = str4;
        this.isSelf = z;
        this.errorMessage = errorMessageInfo;
        this.origin = origin;
    }

    public final boolean isImageMessage() {
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent != null ? aIMMsgContent.contentType : null) == AIMMsgContentType.CONTENT_TYPE_IMAGE;
    }

    public final boolean isVideoMessage() {
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent != null ? aIMMsgContent.contentType : null) == AIMMsgContentType.CONTENT_TYPE_VIDEO;
    }

    public final boolean isAudioMessage() {
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent != null ? aIMMsgContent.contentType : null) == AIMMsgContentType.CONTENT_TYPE_AUDIO;
    }

    public final boolean isTextMessage() {
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent != null ? aIMMsgContent.contentType : null) == AIMMsgContentType.CONTENT_TYPE_TEXT;
    }

    public final boolean isServerTipMessage() {
        AIMMsgCustomContent aIMMsgCustomContent;
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || aIMMsgCustomContent.type != 301) ? false : true;
    }

    public final boolean isOrderMessage() {
        AIMMsgCustomContent aIMMsgCustomContent;
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || aIMMsgCustomContent.type != 302) ? false : true;
    }

    public final boolean isFlowerMessage() {
        AIMMsgCustomContent aIMMsgCustomContent;
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || aIMMsgCustomContent.type != 401) ? false : true;
    }

    public final boolean isSharePostMessage() {
        AIMMsgCustomContent aIMMsgCustomContent;
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || aIMMsgCustomContent.type != 404) ? false : true;
    }

    public final boolean isShareLinkMessage() {
        AIMMsgCustomContent aIMMsgCustomContent;
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || aIMMsgCustomContent.type != 402) ? false : true;
    }

    public final boolean isShareCardMessage() {
        AIMMsgCustomContent aIMMsgCustomContent;
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || aIMMsgCustomContent.type != 403) ? false : true;
    }

    public final boolean isShareAINoteMessage() {
        AIMMsgCustomContent aIMMsgCustomContent;
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || aIMMsgCustomContent.type != 406) ? false : true;
    }

    public final boolean isAIThinkingMessage() {
        AIMMsgCustomContent aIMMsgCustomContent;
        AIMMsgContent aIMMsgContent = getOrigin().content;
        return (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || aIMMsgCustomContent.type != 1000) ? false : true;
    }

    public final boolean isAIReplyMessage() {
        HashMap<String, String> map = getOrigin().extension;
        return map != null && map.containsKey("aiReply");
    }

    public final boolean needAiThink() {
        HashMap<String, String> map = getOrigin().extension;
        return map != null && map.containsKey("needAiThink");
    }

    @NotNull
    public final ArrayList<MessageOp> getMessageOp(boolean isCustomerService) {
        ArrayList<MessageOp> arrayList = new ArrayList<>();
        if (isTextMessage()) {
            arrayList.add(MessageOp.Copy);
        }
        if (this.isSelf && getOrigin().status == AIMMsgSendStatus.SEND_STATUS_SENT_SUCCESS && !TimeUtils.INSTANCE.isThan10Minutes(System.currentTimeMillis(), getOrigin().createdAt) && isCustomerService) {
            arrayList.add(MessageOp.Recall);
        }
        return arrayList;
    }
}
