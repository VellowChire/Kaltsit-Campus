package com.tmall.campus.members;

import com.tmall.campus.members.StoreMemberInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberStatusManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/members/MemberStatusManager;", "", "()V", "data", "Lcom/tmall/campus/members/StoreMemberInfo;", "getStoreId", "", "isShowOpenGuide", "", "isShowPaidMember", "setData", "", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MemberStatusManager {

    @NotNull
    public static final MemberStatusManager INSTANCE = new MemberStatusManager();

    @Nullable
    public static StoreMemberInfo data;

    public final void setData(@Nullable StoreMemberInfo data2) {
        data = data2;
    }

    public final boolean isShowOpenGuide() {
        StoreMemberInfo.StoreInfo storeInfo;
        String paidMemberStore;
        StoreMemberInfo storeMemberInfo = data;
        return (storeMemberInfo == null || (storeInfo = storeMemberInfo.getStoreInfo()) == null || (paidMemberStore = storeInfo.getPaidMemberStore()) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(paidMemberStore), Boolean.TRUE) || isShowPaidMember()) ? false : true;
    }

    public final boolean isShowPaidMember() {
        StoreMemberInfo.PaidMemberInfo paidMemberInfo;
        String opening;
        StoreMemberInfo storeMemberInfo = data;
        if (storeMemberInfo == null || (paidMemberInfo = storeMemberInfo.getPaidMemberInfo()) == null || (opening = paidMemberInfo.getOpening()) == null) {
            return false;
        }
        return Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(opening), Boolean.TRUE);
    }

    @Nullable
    public final String getStoreId() {
        StoreMemberInfo.StoreInfo storeInfo;
        StoreMemberInfo storeMemberInfo = data;
        if (storeMemberInfo == null || (storeInfo = storeMemberInfo.getStoreInfo()) == null) {
            return null;
        }
        return storeInfo.getStoreId();
    }
}
