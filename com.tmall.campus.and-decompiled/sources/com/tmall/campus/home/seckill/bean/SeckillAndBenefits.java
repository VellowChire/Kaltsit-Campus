package com.tmall.campus.home.seckill.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.main.bean.MemberBenefitsResourceCode;
import com.tmall.campus.home.seckill.bean.SeckillResourceCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SeckillAndBenefits.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/bean/SeckillAndBenefits;", "", "newMemberBenefitsList", "Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsList;", "seckillActivities", "Lcom/tmall/campus/home/seckill/bean/SeckillResourceCode$SeckillActivities;", "(Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsList;Lcom/tmall/campus/home/seckill/bean/SeckillResourceCode$SeckillActivities;)V", "getNewMemberBenefitsList", "()Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsList;", "setNewMemberBenefitsList", "(Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsList;)V", "getSeckillActivities", "()Lcom/tmall/campus/home/seckill/bean/SeckillResourceCode$SeckillActivities;", "setSeckillActivities", "(Lcom/tmall/campus/home/seckill/bean/SeckillResourceCode$SeckillActivities;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SeckillAndBenefits {

    @Nullable
    private MemberBenefitsResourceCode.MemberBenefitsList newMemberBenefitsList;

    @Nullable
    private SeckillResourceCode.SeckillActivities seckillActivities;

    public static /* synthetic */ SeckillAndBenefits copy$default(SeckillAndBenefits seckillAndBenefits, MemberBenefitsResourceCode.MemberBenefitsList memberBenefitsList, SeckillResourceCode.SeckillActivities seckillActivities, int i, Object obj) {
        if ((i & 1) != 0) {
            memberBenefitsList = seckillAndBenefits.newMemberBenefitsList;
        }
        if ((i & 2) != 0) {
            seckillActivities = seckillAndBenefits.seckillActivities;
        }
        return seckillAndBenefits.copy(memberBenefitsList, seckillActivities);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MemberBenefitsResourceCode.MemberBenefitsList getNewMemberBenefitsList() {
        return this.newMemberBenefitsList;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SeckillResourceCode.SeckillActivities getSeckillActivities() {
        return this.seckillActivities;
    }

    @NotNull
    public final SeckillAndBenefits copy(@Nullable MemberBenefitsResourceCode.MemberBenefitsList newMemberBenefitsList, @Nullable SeckillResourceCode.SeckillActivities seckillActivities) {
        return new SeckillAndBenefits(newMemberBenefitsList, seckillActivities);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeckillAndBenefits)) {
            return false;
        }
        SeckillAndBenefits seckillAndBenefits = (SeckillAndBenefits) other;
        return Intrinsics.areEqual(this.newMemberBenefitsList, seckillAndBenefits.newMemberBenefitsList) && Intrinsics.areEqual(this.seckillActivities, seckillAndBenefits.seckillActivities);
    }

    public int hashCode() {
        MemberBenefitsResourceCode.MemberBenefitsList memberBenefitsList = this.newMemberBenefitsList;
        int iHashCode = (memberBenefitsList == null ? 0 : memberBenefitsList.hashCode()) * 31;
        SeckillResourceCode.SeckillActivities seckillActivities = this.seckillActivities;
        return iHashCode + (seckillActivities != null ? seckillActivities.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SeckillAndBenefits(newMemberBenefitsList=" + this.newMemberBenefitsList + ", seckillActivities=" + this.seckillActivities + DinamicTokenizer.TokenRPR;
    }

    public SeckillAndBenefits(@Nullable MemberBenefitsResourceCode.MemberBenefitsList memberBenefitsList, @Nullable SeckillResourceCode.SeckillActivities seckillActivities) {
        this.newMemberBenefitsList = memberBenefitsList;
        this.seckillActivities = seckillActivities;
    }

    @Nullable
    public final MemberBenefitsResourceCode.MemberBenefitsList getNewMemberBenefitsList() {
        return this.newMemberBenefitsList;
    }

    public final void setNewMemberBenefitsList(@Nullable MemberBenefitsResourceCode.MemberBenefitsList memberBenefitsList) {
        this.newMemberBenefitsList = memberBenefitsList;
    }

    @Nullable
    public final SeckillResourceCode.SeckillActivities getSeckillActivities() {
        return this.seckillActivities;
    }

    public final void setSeckillActivities(@Nullable SeckillResourceCode.SeckillActivities seckillActivities) {
        this.seckillActivities = seckillActivities;
    }
}
