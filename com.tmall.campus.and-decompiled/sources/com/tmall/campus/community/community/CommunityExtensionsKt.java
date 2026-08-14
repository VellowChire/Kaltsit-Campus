package com.tmall.campus.community.community;

import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.bean.PostInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CommunityExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "getLocationList", "(Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;)Ljava/util/List;", "Lcom/tmall/campus/ui/bean/PostInfo;", "getPostList", "biz_community_release"}, m86444k = 2, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCommunityExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityExtensions.kt\ncom/tmall/campus/community/community/CommunityExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,21:1\n1549#2:22\n1620#2,3:23\n*S KotlinDebug\n*F\n+ 1 CommunityExtensions.kt\ncom/tmall/campus/community/community/CommunityExtensionsKt\n*L\n16#1:22\n16#1:23,3\n*E\n"})
public final class CommunityExtensionsKt {
    @NotNull
    public static final List<FindPartnerResourceCode.LocationInfo> getLocationList(@NotNull FindPartnerResourceCode findPartnerResourceCode) {
        Intrinsics.checkNotNullParameter(findPartnerResourceCode, "<this>");
        return CommunityUtils.INSTANCE.getLocationList(findPartnerResourceCode);
    }

    @NotNull
    public static final List<PostInfo> getPostList(@NotNull FindPartnerResourceCode findPartnerResourceCode) {
        Intrinsics.checkNotNullParameter(findPartnerResourceCode, "<this>");
        return CommunityUtils.INSTANCE.getPostList(findPartnerResourceCode);
    }
}
