package com.tmall.campus.messager.session.bean;

import com.alibaba.dingpaas.aim.AIMConversation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SessionExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0011\u0010\n\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0003\u001a\u0011\u0010\u000b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m86443d2 = {"Lcom/alibaba/dingpaas/aim/AIMConversation;", "", "isSystem", "(Lcom/alibaba/dingpaas/aim/AIMConversation;)Z", "isPraise", "isComment", "isService", "isFollow", "isUser", "isDeepSeek", "isHeader", "isValid", "", "localRank", "(Lcom/alibaba/dingpaas/aim/AIMConversation;)I", "biz_messager_release"}, m86444k = 2, m86445mv = {1, 9, 0})
public final class SessionExtensionsKt {
    public static final boolean isSystem(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<this>");
        return Intrinsics.areEqual(aIMConversation.bizType, "xysys");
    }

    public static final boolean isPraise(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<this>");
        return Intrinsics.areEqual(aIMConversation.bizType, "xypraise");
    }

    public static final boolean isComment(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<this>");
        return Intrinsics.areEqual(aIMConversation.bizType, "xycomment");
    }

    public static final boolean isService(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<this>");
        return Intrinsics.areEqual(aIMConversation.bizType, "TMXY_CONTENT_KF");
    }

    public static final boolean isFollow(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<this>");
        return Intrinsics.areEqual(aIMConversation.bizType, "xyfollow");
    }

    public static final boolean isUser(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<this>");
        return Intrinsics.areEqual(aIMConversation.bizType, "0");
    }

    public static final boolean isDeepSeek(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<this>");
        return Intrinsics.areEqual(aIMConversation.bizType, "DeepSeek") && Intrinsics.areEqual(aIMConversation.cid, "DeepSeek");
    }

    public static final boolean isHeader(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<this>");
        return isPraise(aIMConversation) || isFollow(aIMConversation) || isComment(aIMConversation);
    }

    public static final boolean isValid(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<this>");
        return isPraise(aIMConversation) || isFollow(aIMConversation) || isComment(aIMConversation) || isService(aIMConversation) || isSystem(aIMConversation) || isUser(aIMConversation) || isDeepSeek(aIMConversation);
    }

    public static final int localRank(@NotNull AIMConversation aIMConversation) {
        Intrinsics.checkNotNullParameter(aIMConversation, "<this>");
        if (isPraise(aIMConversation)) {
            return 10;
        }
        if (isFollow(aIMConversation)) {
            return 9;
        }
        if (isComment(aIMConversation)) {
            return 8;
        }
        if (isDeepSeek(aIMConversation)) {
            return 7;
        }
        if (isSystem(aIMConversation)) {
            return 6;
        }
        return isService(aIMConversation) ? 5 : 0;
    }
}
