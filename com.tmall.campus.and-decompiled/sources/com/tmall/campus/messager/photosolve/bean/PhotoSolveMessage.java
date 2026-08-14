package com.tmall.campus.messager.photosolve.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveMessage.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010=J\u0013\u0010>\u001a\u00020\"2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020\u0007HÖ\u0001J\u0006\u0010A\u001a\u00020\"J\u0006\u0010B\u001a\u00020\"J\b\u0010C\u001a\u00020\u0003H\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b3\u0010\u0019¨\u0006D"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "", "content", "", "role", "image", "height", "", "width", "type", "conversationId", "", "conversationKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getConversationId", "()Ljava/lang/Long;", "setConversationId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getConversationKey", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImage", "localImagePath", "getLocalImagePath", "setLocalImagePath", "getRole", "setRole", "saved", "", "getSaved", "()Z", "setSaved", "(Z)V", "status", "Lcom/tmall/campus/messager/photosolve/bean/MessageStatus;", "getStatus", "()Lcom/tmall/campus/messager/photosolve/bean/MessageStatus;", "setStatus", "(Lcom/tmall/campus/messager/photosolve/bean/MessageStatus;)V", "targetQuestion", "getTargetQuestion", "()Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "setTargetQuestion", "(Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;)V", "getType", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "equals", "other", "hashCode", "isAnswer", "isQuestion", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PhotoSolveMessage {

    @Nullable
    private String content;

    @Nullable
    private Long conversationId;

    @Nullable
    private final String conversationKey;

    @Nullable
    private final Integer height;

    @Nullable
    private final String image;

    @Nullable
    private String localImagePath;

    @Nullable
    private String role;
    private boolean saved;

    @Nullable
    private MessageStatus status;

    @Nullable
    private PhotoSolveMessage targetQuestion;

    @Nullable
    private final String type;

    @Nullable
    private final Integer width;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getConversationId() {
        return this.conversationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConversationKey() {
        return this.conversationKey;
    }

    @NotNull
    public final PhotoSolveMessage copy(@Nullable String content, @Nullable String role, @Nullable String image, @Nullable Integer height, @Nullable Integer width, @Nullable String type, @Nullable Long conversationId, @Nullable String conversationKey) {
        return new PhotoSolveMessage(content, role, image, height, width, type, conversationId, conversationKey);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoSolveMessage)) {
            return false;
        }
        PhotoSolveMessage photoSolveMessage = (PhotoSolveMessage) other;
        return Intrinsics.areEqual(this.content, photoSolveMessage.content) && Intrinsics.areEqual(this.role, photoSolveMessage.role) && Intrinsics.areEqual(this.image, photoSolveMessage.image) && Intrinsics.areEqual(this.height, photoSolveMessage.height) && Intrinsics.areEqual(this.width, photoSolveMessage.width) && Intrinsics.areEqual(this.type, photoSolveMessage.type) && Intrinsics.areEqual(this.conversationId, photoSolveMessage.conversationId) && Intrinsics.areEqual(this.conversationKey, photoSolveMessage.conversationKey);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.role;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.image;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.height;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.width;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.conversationId;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.conversationKey;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public PhotoSolveMessage(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable Integer num2, @Nullable String str4, @Nullable Long l, @Nullable String str5) {
        this.content = str;
        this.role = str2;
        this.image = str3;
        this.height = num;
        this.width = num2;
        this.type = str4;
        this.conversationId = l;
        this.conversationKey = str5;
    }

    public /* synthetic */ PhotoSolveMessage(String str, String str2, String str3, Integer num, Integer num2, String str4, Long l, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, num, num2, str4, l, (i & 128) != 0 ? null : str5);
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    @Nullable
    public final String getRole() {
        return this.role;
    }

    public final void setRole(@Nullable String str) {
        this.role = str;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    public final Integer getWidth() {
        return this.width;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final Long getConversationId() {
        return this.conversationId;
    }

    public final void setConversationId(@Nullable Long l) {
        this.conversationId = l;
    }

    @Nullable
    public final String getConversationKey() {
        return this.conversationKey;
    }

    @Nullable
    public final String getLocalImagePath() {
        return this.localImagePath;
    }

    public final void setLocalImagePath(@Nullable String str) {
        this.localImagePath = str;
    }

    @Nullable
    public final MessageStatus getStatus() {
        return this.status;
    }

    public final void setStatus(@Nullable MessageStatus messageStatus) {
        this.status = messageStatus;
    }

    @Nullable
    public final PhotoSolveMessage getTargetQuestion() {
        return this.targetQuestion;
    }

    public final void setTargetQuestion(@Nullable PhotoSolveMessage photoSolveMessage) {
        this.targetQuestion = photoSolveMessage;
    }

    public final boolean getSaved() {
        return this.saved;
    }

    public final void setSaved(boolean z) {
        this.saved = z;
    }

    public final boolean isQuestion() {
        return Intrinsics.areEqual(this.role, Role.USER.getValue());
    }

    public final boolean isAnswer() {
        return Intrinsics.areEqual(this.role, Role.ASSISTANT.getValue());
    }

    @NotNull
    public String toString() {
        String strSubstring;
        String str = this.content;
        if (str != null && str.length() > 200) {
            String str2 = this.content;
            if (str2 != null) {
                strSubstring = str2.substring(0, 200);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
        } else {
            strSubstring = this.content;
        }
        return "PhotoSolveMessage(role=" + this.role + ", image=" + this.image + ", height=" + this.height + ", width=" + this.width + ", type=" + this.type + ", conversationId=" + this.conversationId + ", conversationKey=" + this.conversationKey + ", localImagePath=" + this.localImagePath + ", status=" + this.status + ", targetQuestion=" + this.targetQuestion + ", saved=" + this.saved + ", content=" + strSubstring + DinamicTokenizer.TokenRPR;
    }
}
