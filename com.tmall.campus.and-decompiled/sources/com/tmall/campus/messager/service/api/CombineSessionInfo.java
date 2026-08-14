package com.tmall.campus.messager.service.api;

import androidx.annotation.Keep;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.tmall.campus.messager.session.bean.SessionInfo;
import com.tmall.campus.messager.system.SystemUserInfo;
import com.tmall.campus.route.bean.ExtUserInfo;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CombineSessionInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B[\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012R*\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0014j\b\u0012\u0004\u0012\u00020\u0001`\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/messager/service/api/CombineSessionInfo;", "Lcom/tmall/campus/messager/session/bean/SessionInfo;", "Ljava/io/Serializable;", InnoMain.INNO_KEY_CID, "", "lastMsg", "", "timeStr", "redCount", "", "draft", "selfUserInfo", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "otherUserInfo", "systemUserInfo", "Lcom/tmall/campus/messager/system/SystemUserInfo;", LiveConfigKey.ORIGIN, "Lcom/alibaba/dingpaas/aim/AIMConversation;", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/String;Lcom/tmall/campus/route/bean/ExtUserInfo;Lcom/tmall/campus/route/bean/ExtUserInfo;Lcom/tmall/campus/messager/system/SystemUserInfo;Lcom/alibaba/dingpaas/aim/AIMConversation;)V", "sessionInfoList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getSessionInfoList", "()Ljava/util/ArrayList;", "setSessionInfoList", "(Ljava/util/ArrayList;)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CombineSessionInfo extends SessionInfo implements Serializable {

    @NotNull
    private ArrayList<SessionInfo> sessionInfoList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineSessionInfo(@Nullable String str, @Nullable CharSequence charSequence, @Nullable String str2, int i, @Nullable String str3, @Nullable ExtUserInfo extUserInfo, @Nullable ExtUserInfo extUserInfo2, @Nullable SystemUserInfo systemUserInfo, @NotNull AIMConversation origin) {
        super(str, charSequence, str2, i, str3, extUserInfo, extUserInfo2, systemUserInfo, origin);
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.sessionInfoList = new ArrayList<>();
    }

    @NotNull
    public final ArrayList<SessionInfo> getSessionInfoList() {
        return this.sessionInfoList;
    }

    public final void setSessionInfoList(@NotNull ArrayList<SessionInfo> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.sessionInfoList = arrayList;
    }
}
