package com.tmall.campus.community.post.bean;

import com.tmall.campus.p1499ui.bean.RankInfo;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostGiftRankInfoMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostGiftRankInfoMapper;", "", "", "Lcom/tmall/campus/ui/bean/RankInfo;", "list", "transform", "(Ljava/util/List;)Ljava/util/List;", "", "flowerCount", "updateLocalData", "(Ljava/util/List;I)Ljava/util/List;", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPostGiftRankInfoMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostGiftRankInfoMapper.kt\ncom/tmall/campus/community/post/bean/PostGiftRankInfoMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1#2:62\n766#3:63\n857#3,2:64\n*S KotlinDebug\n*F\n+ 1 PostGiftRankInfoMapper.kt\ncom/tmall/campus/community/post/bean/PostGiftRankInfoMapper\n*L\n34#1:63\n34#1:64,2\n*E\n"})
public final class PostGiftRankInfoMapper {

    @NotNull
    public static final PostGiftRankInfoMapper INSTANCE = new PostGiftRankInfoMapper();

    @NotNull
    public final List<RankInfo> transform(@NotNull List<RankInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.size() > 4) {
            return CollectionsKt___CollectionsKt.take(list, 4);
        }
        if (list.size() >= 4) {
            return list;
        }
        List<RankInfo> list2 = list;
        int size = 4 - list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(null);
        }
        return CollectionsKt___CollectionsKt.plus((Collection) list2, (Iterable) arrayList);
    }

    @NotNull
    public final List<RankInfo> updateLocalData(@Nullable List<RankInfo> list, int flowerCount) {
        Object next;
        List listPlus;
        Integer intOrNull;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync());
        List<RankInfo> listEmptyList = list == null ? CollectionsKt__CollectionsKt.emptyList() : list;
        List<RankInfo> list2 = listEmptyList;
        Iterator<T> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            RankInfo rankInfo = (RankInfo) next;
            if (Intrinsics.areEqual(rankInfo != null ? rankInfo.getUserId() : null, strEncryptUserId)) {
                break;
            }
        }
        RankInfo rankInfo2 = (RankInfo) next;
        if (rankInfo2 != null) {
            String point = rankInfo2.getPoint();
            RankInfo rankInfoCopy = rankInfo2.copy((1951 & 1) != 0 ? rankInfo2.authStatus : null, (1951 & 2) != 0 ? rankInfo2.avatarUrl : null, (1951 & 4) != 0 ? rankInfo2.campusName : null, (1951 & 8) != 0 ? rankInfo2.campusNickName : null, (1951 & 16) != 0 ? rankInfo2.introduction : null, (1951 & 32) != 0 ? rankInfo2.lastGiveTime : strValueOf, (1951 & 64) != 0 ? rankInfo2.point : String.valueOf(((point == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(point)) == null) ? 0 : intOrNull.intValue()) + flowerCount), (1951 & 128) != 0 ? rankInfo2.rank : null, (1951 & 256) != 0 ? rankInfo2.sex : null, (1951 & 512) != 0 ? rankInfo2.status : null, (1951 & 1024) != 0 ? rankInfo2.userId : null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!Intrinsics.areEqual(((RankInfo) obj) != null ? r5.getUserId() : null, strEncryptUserId)) {
                    arrayList.add(obj);
                }
            }
            listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends RankInfo>) arrayList, rankInfoCopy);
        } else {
            UserCenter userCenter = UserCenter.INSTANCE;
            listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends RankInfo>) listEmptyList, new RankInfo(null, userCenter.getAvatarUrl(), null, userCenter.getNickName(), null, strValueOf, String.valueOf(flowerCount), null, null, null, strEncryptUserId));
        }
        final Comparator comparator = new Comparator() { // from class: com.tmall.campus.community.post.bean.PostGiftRankInfoMapper$updateLocalData$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Integer intOrNull2;
                String point2;
                Integer intOrNull3;
                String point3;
                RankInfo rankInfo3 = (RankInfo) t2;
                Integer num = 0;
                if (rankInfo3 == null || (point3 = rankInfo3.getPoint()) == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(point3)) == null) {
                    intOrNull2 = num;
                }
                RankInfo rankInfo4 = (RankInfo) t;
                if (rankInfo4 != null && (point2 = rankInfo4.getPoint()) != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(point2)) != null) {
                    num = intOrNull3;
                }
                return ComparisonsKt__ComparisonsKt.compareValues(intOrNull2, num);
            }
        };
        return transform(CollectionsKt___CollectionsKt.sortedWith(listPlus, new Comparator() { // from class: com.tmall.campus.community.post.bean.PostGiftRankInfoMapper$updateLocalData$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Long lValueOf;
                Long lValueOf2;
                String lastGiveTime;
                String lastGiveTime2;
                int iCompare = comparator.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                RankInfo rankInfo3 = (RankInfo) t;
                if (rankInfo3 == null || (lastGiveTime2 = rankInfo3.getLastGiveTime()) == null || (lValueOf = StringsKt__StringNumberConversionsKt.toLongOrNull(lastGiveTime2)) == null) {
                    lValueOf = Long.valueOf(LongCompanionObject.MAX_VALUE);
                }
                RankInfo rankInfo4 = (RankInfo) t2;
                if (rankInfo4 == null || (lastGiveTime = rankInfo4.getLastGiveTime()) == null || (lValueOf2 = StringsKt__StringNumberConversionsKt.toLongOrNull(lastGiveTime)) == null) {
                    lValueOf2 = Long.valueOf(LongCompanionObject.MAX_VALUE);
                }
                return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
            }
        }));
    }
}
