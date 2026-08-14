package com.tmall.campus.messager.session.bean;

import androidx.annotation.Keep;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.tmall.campus.messager.system.SystemUserInfo;
import com.tmall.campus.route.bean.ExtUserInfo;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \b\u0017\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0013\"\u0004\b/\u0010\u0015¨\u00060"}, m86443d2 = {"Lcom/tmall/campus/messager/session/bean/SessionInfo;", "Ljava/io/Serializable;", InnoMain.INNO_KEY_CID, "", "lastMsg", "", "timeStr", "redCount", "", "draft", "selfUserInfo", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "otherUserInfo", "systemUserInfo", "Lcom/tmall/campus/messager/system/SystemUserInfo;", LiveConfigKey.ORIGIN, "Lcom/alibaba/dingpaas/aim/AIMConversation;", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/String;Lcom/tmall/campus/route/bean/ExtUserInfo;Lcom/tmall/campus/route/bean/ExtUserInfo;Lcom/tmall/campus/messager/system/SystemUserInfo;Lcom/alibaba/dingpaas/aim/AIMConversation;)V", "getCid", "()Ljava/lang/String;", "setCid", "(Ljava/lang/String;)V", "getDraft", "setDraft", "getLastMsg", "()Ljava/lang/CharSequence;", "setLastMsg", "(Ljava/lang/CharSequence;)V", "getOrigin", "()Lcom/alibaba/dingpaas/aim/AIMConversation;", "setOrigin", "(Lcom/alibaba/dingpaas/aim/AIMConversation;)V", "getOtherUserInfo", "()Lcom/tmall/campus/route/bean/ExtUserInfo;", "setOtherUserInfo", "(Lcom/tmall/campus/route/bean/ExtUserInfo;)V", "getRedCount", "()I", "setRedCount", "(I)V", "getSelfUserInfo", "setSelfUserInfo", "getSystemUserInfo", "()Lcom/tmall/campus/messager/system/SystemUserInfo;", "setSystemUserInfo", "(Lcom/tmall/campus/messager/system/SystemUserInfo;)V", "getTimeStr", "setTimeStr", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public class SessionInfo implements Serializable {

    @Nullable
    private String cid;

    @Nullable
    private String draft;

    @Nullable
    private CharSequence lastMsg;

    @NotNull
    private AIMConversation origin;

    @Nullable
    private ExtUserInfo otherUserInfo;
    private int redCount;

    @Nullable
    private ExtUserInfo selfUserInfo;

    @Nullable
    private SystemUserInfo systemUserInfo;

    @Nullable
    private String timeStr;

    public SessionInfo(@Nullable String str, @Nullable CharSequence charSequence, @Nullable String str2, int i, @Nullable String str3, @Nullable ExtUserInfo extUserInfo, @Nullable ExtUserInfo extUserInfo2, @Nullable SystemUserInfo systemUserInfo, @NotNull AIMConversation origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.cid = str;
        this.lastMsg = charSequence;
        this.timeStr = str2;
        this.redCount = i;
        this.draft = str3;
        this.selfUserInfo = extUserInfo;
        this.otherUserInfo = extUserInfo2;
        this.systemUserInfo = systemUserInfo;
        this.origin = origin;
    }

    @Nullable
    public final String getCid() {
        return this.cid;
    }

    public final void setCid(@Nullable String str) {
        this.cid = str;
    }

    @Nullable
    public final CharSequence getLastMsg() {
        return this.lastMsg;
    }

    public final void setLastMsg(@Nullable CharSequence charSequence) {
        this.lastMsg = charSequence;
    }

    @Nullable
    public final String getTimeStr() {
        return this.timeStr;
    }

    public final void setTimeStr(@Nullable String str) {
        this.timeStr = str;
    }

    public final int getRedCount() {
        return this.redCount;
    }

    public final void setRedCount(int i) {
        this.redCount = i;
    }

    @Nullable
    public final String getDraft() {
        return this.draft;
    }

    public final void setDraft(@Nullable String str) {
        this.draft = str;
    }

    @Nullable
    public final ExtUserInfo getSelfUserInfo() {
        return this.selfUserInfo;
    }

    public final void setSelfUserInfo(@Nullable ExtUserInfo extUserInfo) {
        this.selfUserInfo = extUserInfo;
    }

    @Nullable
    public final ExtUserInfo getOtherUserInfo() {
        return this.otherUserInfo;
    }

    public final void setOtherUserInfo(@Nullable ExtUserInfo extUserInfo) {
        this.otherUserInfo = extUserInfo;
    }

    @Nullable
    public final SystemUserInfo getSystemUserInfo() {
        return this.systemUserInfo;
    }

    public final void setSystemUserInfo(@Nullable SystemUserInfo systemUserInfo) {
        this.systemUserInfo = systemUserInfo;
    }

    @NotNull
    public final AIMConversation getOrigin() {
        return this.origin;
    }

    public final void setOrigin(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<set-?>");
        this.origin = aIMConversation;
    }
}
