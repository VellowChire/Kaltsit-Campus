package com.tmall.campus.profile.bean;

import androidx.annotation.Keep;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0011-./0123456789:;<=BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0010HÆ\u0003Ji\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u000eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019¨\u0006>"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info;", "", "memberBenefit", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitV2;", "memberBenefitNew", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitNew;", "tools", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ToolInfoV2;", DXDataParserVideoControlConfig.ORDER, "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$OrderInfo;", "module", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ModuleInfoV2;", "moduleSorts", "", "socialInfo", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$SocialInfo;", "(Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitV2;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitNew;Ljava/util/List;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$OrderInfo;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ModuleInfoV2;Ljava/util/List;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$SocialInfo;)V", "getMemberBenefit", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitV2;", "getMemberBenefitNew", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitNew;", "getModule", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ModuleInfoV2;", "getModuleSorts", "()Ljava/util/List;", "getOrder", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$OrderInfo;", "getSocialInfo", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$SocialInfo;", "getTools", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "BenefitItem", "BenefitSection", "EcItem", "EcItemDetail", "ExchangeItem", "ExchangeItemDetail", "FunctionItem", "MemberBenefitNew", "MemberBenefitV2", "MemberInfo", "ModuleInfoV2", "OrderInfo", "PointWithdraw", "PostTopic", "SocialInfo", "ToolInfoV2", "UnpaidOrderItem", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ProfileFrameworkV2Info {

    @Nullable
    private final MemberBenefitV2 memberBenefit;

    @Nullable
    private final MemberBenefitNew memberBenefitNew;

    @Nullable
    private final ModuleInfoV2 module;

    @Nullable
    private final List<String> moduleSorts;

    @Nullable
    private final OrderInfo order;

    @Nullable
    private final SocialInfo socialInfo;

    @Nullable
    private final List<ToolInfoV2> tools;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileFrameworkV2Info copy$default(ProfileFrameworkV2Info profileFrameworkV2Info, MemberBenefitV2 memberBenefitV2, MemberBenefitNew memberBenefitNew, List list, OrderInfo orderInfo, ModuleInfoV2 moduleInfoV2, List list2, SocialInfo socialInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            memberBenefitV2 = profileFrameworkV2Info.memberBenefit;
        }
        if ((i & 2) != 0) {
            memberBenefitNew = profileFrameworkV2Info.memberBenefitNew;
        }
        MemberBenefitNew memberBenefitNew2 = memberBenefitNew;
        if ((i & 4) != 0) {
            list = profileFrameworkV2Info.tools;
        }
        List list3 = list;
        if ((i & 8) != 0) {
            orderInfo = profileFrameworkV2Info.order;
        }
        OrderInfo orderInfo2 = orderInfo;
        if ((i & 16) != 0) {
            moduleInfoV2 = profileFrameworkV2Info.module;
        }
        ModuleInfoV2 moduleInfoV22 = moduleInfoV2;
        if ((i & 32) != 0) {
            list2 = profileFrameworkV2Info.moduleSorts;
        }
        List list4 = list2;
        if ((i & 64) != 0) {
            socialInfo = profileFrameworkV2Info.socialInfo;
        }
        return profileFrameworkV2Info.copy(memberBenefitV2, memberBenefitNew2, list3, orderInfo2, moduleInfoV22, list4, socialInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MemberBenefitV2 getMemberBenefit() {
        return this.memberBenefit;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MemberBenefitNew getMemberBenefitNew() {
        return this.memberBenefitNew;
    }

    @Nullable
    public final List<ToolInfoV2> component3() {
        return this.tools;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrderInfo getOrder() {
        return this.order;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ModuleInfoV2 getModule() {
        return this.module;
    }

    @Nullable
    public final List<String> component6() {
        return this.moduleSorts;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SocialInfo getSocialInfo() {
        return this.socialInfo;
    }

    @NotNull
    public final ProfileFrameworkV2Info copy(@Nullable MemberBenefitV2 memberBenefit, @Nullable MemberBenefitNew memberBenefitNew, @Nullable List<ToolInfoV2> tools, @Nullable OrderInfo order, @Nullable ModuleInfoV2 module, @Nullable List<String> moduleSorts, @Nullable SocialInfo socialInfo) {
        return new ProfileFrameworkV2Info(memberBenefit, memberBenefitNew, tools, order, module, moduleSorts, socialInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileFrameworkV2Info)) {
            return false;
        }
        ProfileFrameworkV2Info profileFrameworkV2Info = (ProfileFrameworkV2Info) other;
        return Intrinsics.areEqual(this.memberBenefit, profileFrameworkV2Info.memberBenefit) && Intrinsics.areEqual(this.memberBenefitNew, profileFrameworkV2Info.memberBenefitNew) && Intrinsics.areEqual(this.tools, profileFrameworkV2Info.tools) && Intrinsics.areEqual(this.order, profileFrameworkV2Info.order) && Intrinsics.areEqual(this.module, profileFrameworkV2Info.module) && Intrinsics.areEqual(this.moduleSorts, profileFrameworkV2Info.moduleSorts) && Intrinsics.areEqual(this.socialInfo, profileFrameworkV2Info.socialInfo);
    }

    public int hashCode() {
        MemberBenefitV2 memberBenefitV2 = this.memberBenefit;
        int iHashCode = (memberBenefitV2 == null ? 0 : memberBenefitV2.hashCode()) * 31;
        MemberBenefitNew memberBenefitNew = this.memberBenefitNew;
        int iHashCode2 = (iHashCode + (memberBenefitNew == null ? 0 : memberBenefitNew.hashCode())) * 31;
        List<ToolInfoV2> list = this.tools;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        OrderInfo orderInfo = this.order;
        int iHashCode4 = (iHashCode3 + (orderInfo == null ? 0 : orderInfo.hashCode())) * 31;
        ModuleInfoV2 moduleInfoV2 = this.module;
        int iHashCode5 = (iHashCode4 + (moduleInfoV2 == null ? 0 : moduleInfoV2.hashCode())) * 31;
        List<String> list2 = this.moduleSorts;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        SocialInfo socialInfo = this.socialInfo;
        return iHashCode6 + (socialInfo != null ? socialInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProfileFrameworkV2Info(memberBenefit=" + this.memberBenefit + ", memberBenefitNew=" + this.memberBenefitNew + ", tools=" + this.tools + ", order=" + this.order + ", module=" + this.module + ", moduleSorts=" + this.moduleSorts + ", socialInfo=" + this.socialInfo + DinamicTokenizer.TokenRPR;
    }

    public ProfileFrameworkV2Info(@Nullable MemberBenefitV2 memberBenefitV2, @Nullable MemberBenefitNew memberBenefitNew, @Nullable List<ToolInfoV2> list, @Nullable OrderInfo orderInfo, @Nullable ModuleInfoV2 moduleInfoV2, @Nullable List<String> list2, @Nullable SocialInfo socialInfo) {
        this.memberBenefit = memberBenefitV2;
        this.memberBenefitNew = memberBenefitNew;
        this.tools = list;
        this.order = orderInfo;
        this.module = moduleInfoV2;
        this.moduleSorts = list2;
        this.socialInfo = socialInfo;
    }

    @Nullable
    public final MemberBenefitV2 getMemberBenefit() {
        return this.memberBenefit;
    }

    @Nullable
    public final MemberBenefitNew getMemberBenefitNew() {
        return this.memberBenefitNew;
    }

    @Nullable
    public final List<ToolInfoV2> getTools() {
        return this.tools;
    }

    @Nullable
    public final OrderInfo getOrder() {
        return this.order;
    }

    @Nullable
    public final ModuleInfoV2 getModule() {
        return this.module;
    }

    @Nullable
    public final List<String> getModuleSorts() {
        return this.moduleSorts;
    }

    @Nullable
    public final SocialInfo getSocialInfo() {
        return this.socialInfo;
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitNew;", "", "memberLevel", "", "memberInfo", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberInfo;", "dailyCoupon", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitSection;", "campusMall", "exclusivePrivilege", "otherBenefits", "moduleSorts", "", "jumpUrl", "(Ljava/lang/String;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberInfo;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitSection;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitSection;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitSection;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitSection;Ljava/util/List;Ljava/lang/String;)V", "getCampusMall", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitSection;", "getDailyCoupon", "getExclusivePrivilege", "getJumpUrl", "()Ljava/lang/String;", "getMemberInfo", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberInfo;", "getMemberLevel", "getModuleSorts", "()Ljava/util/List;", "getOtherBenefits", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberBenefitNew {

        @Nullable
        private final BenefitSection campusMall;

        @Nullable
        private final BenefitSection dailyCoupon;

        @Nullable
        private final BenefitSection exclusivePrivilege;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final MemberInfo memberInfo;

        @Nullable
        private final String memberLevel;

        @Nullable
        private final List<String> moduleSorts;

        @Nullable
        private final BenefitSection otherBenefits;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMemberLevel() {
            return this.memberLevel;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MemberInfo getMemberInfo() {
            return this.memberInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final BenefitSection getDailyCoupon() {
            return this.dailyCoupon;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final BenefitSection getCampusMall() {
            return this.campusMall;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final BenefitSection getExclusivePrivilege() {
            return this.exclusivePrivilege;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final BenefitSection getOtherBenefits() {
            return this.otherBenefits;
        }

        @Nullable
        public final List<String> component7() {
            return this.moduleSorts;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final MemberBenefitNew copy(@Nullable String memberLevel, @Nullable MemberInfo memberInfo, @Nullable BenefitSection dailyCoupon, @Nullable BenefitSection campusMall, @Nullable BenefitSection exclusivePrivilege, @Nullable BenefitSection otherBenefits, @Nullable List<String> moduleSorts, @Nullable String jumpUrl) {
            return new MemberBenefitNew(memberLevel, memberInfo, dailyCoupon, campusMall, exclusivePrivilege, otherBenefits, moduleSorts, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberBenefitNew)) {
                return false;
            }
            MemberBenefitNew memberBenefitNew = (MemberBenefitNew) other;
            return Intrinsics.areEqual(this.memberLevel, memberBenefitNew.memberLevel) && Intrinsics.areEqual(this.memberInfo, memberBenefitNew.memberInfo) && Intrinsics.areEqual(this.dailyCoupon, memberBenefitNew.dailyCoupon) && Intrinsics.areEqual(this.campusMall, memberBenefitNew.campusMall) && Intrinsics.areEqual(this.exclusivePrivilege, memberBenefitNew.exclusivePrivilege) && Intrinsics.areEqual(this.otherBenefits, memberBenefitNew.otherBenefits) && Intrinsics.areEqual(this.moduleSorts, memberBenefitNew.moduleSorts) && Intrinsics.areEqual(this.jumpUrl, memberBenefitNew.jumpUrl);
        }

        public int hashCode() {
            String str = this.memberLevel;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            MemberInfo memberInfo = this.memberInfo;
            int iHashCode2 = (iHashCode + (memberInfo == null ? 0 : memberInfo.hashCode())) * 31;
            BenefitSection benefitSection = this.dailyCoupon;
            int iHashCode3 = (iHashCode2 + (benefitSection == null ? 0 : benefitSection.hashCode())) * 31;
            BenefitSection benefitSection2 = this.campusMall;
            int iHashCode4 = (iHashCode3 + (benefitSection2 == null ? 0 : benefitSection2.hashCode())) * 31;
            BenefitSection benefitSection3 = this.exclusivePrivilege;
            int iHashCode5 = (iHashCode4 + (benefitSection3 == null ? 0 : benefitSection3.hashCode())) * 31;
            BenefitSection benefitSection4 = this.otherBenefits;
            int iHashCode6 = (iHashCode5 + (benefitSection4 == null ? 0 : benefitSection4.hashCode())) * 31;
            List<String> list = this.moduleSorts;
            int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.jumpUrl;
            return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MemberBenefitNew(memberLevel=" + this.memberLevel + ", memberInfo=" + this.memberInfo + ", dailyCoupon=" + this.dailyCoupon + ", campusMall=" + this.campusMall + ", exclusivePrivilege=" + this.exclusivePrivilege + ", otherBenefits=" + this.otherBenefits + ", moduleSorts=" + this.moduleSorts + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public MemberBenefitNew(@Nullable String str, @Nullable MemberInfo memberInfo, @Nullable BenefitSection benefitSection, @Nullable BenefitSection benefitSection2, @Nullable BenefitSection benefitSection3, @Nullable BenefitSection benefitSection4, @Nullable List<String> list, @Nullable String str2) {
            this.memberLevel = str;
            this.memberInfo = memberInfo;
            this.dailyCoupon = benefitSection;
            this.campusMall = benefitSection2;
            this.exclusivePrivilege = benefitSection3;
            this.otherBenefits = benefitSection4;
            this.moduleSorts = list;
            this.jumpUrl = str2;
        }

        @Nullable
        public final String getMemberLevel() {
            return this.memberLevel;
        }

        @Nullable
        public final MemberInfo getMemberInfo() {
            return this.memberInfo;
        }

        @Nullable
        public final BenefitSection getDailyCoupon() {
            return this.dailyCoupon;
        }

        @Nullable
        public final BenefitSection getCampusMall() {
            return this.campusMall;
        }

        @Nullable
        public final BenefitSection getExclusivePrivilege() {
            return this.exclusivePrivilege;
        }

        @Nullable
        public final BenefitSection getOtherBenefits() {
            return this.otherBenefits;
        }

        @Nullable
        public final List<String> getModuleSorts() {
            return this.moduleSorts;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberInfo;", "", "cardName", "", "cardType", AdvertCacheDBModel.COLUMN_EXPIRE_TIME, "expired", "", "upgradeUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getCardName", "()Ljava/lang/String;", "getCardType", "getExpireTime", "getExpired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUpgradeUrl", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberInfo {

        @Nullable
        private final String cardName;

        @Nullable
        private final String cardType;

        @Nullable
        private final String expireTime;

        @Nullable
        private final Boolean expired;

        @Nullable
        private final String upgradeUrl;

        public static /* synthetic */ MemberInfo copy$default(MemberInfo memberInfo, String str, String str2, String str3, Boolean bool, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = memberInfo.cardName;
            }
            if ((i & 2) != 0) {
                str2 = memberInfo.cardType;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = memberInfo.expireTime;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                bool = memberInfo.expired;
            }
            Boolean bool2 = bool;
            if ((i & 16) != 0) {
                str4 = memberInfo.upgradeUrl;
            }
            return memberInfo.copy(str, str5, str6, bool2, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCardName() {
            return this.cardName;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCardType() {
            return this.cardType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getExpireTime() {
            return this.expireTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getExpired() {
            return this.expired;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getUpgradeUrl() {
            return this.upgradeUrl;
        }

        @NotNull
        public final MemberInfo copy(@Nullable String cardName, @Nullable String cardType, @Nullable String expireTime, @Nullable Boolean expired, @Nullable String upgradeUrl) {
            return new MemberInfo(cardName, cardType, expireTime, expired, upgradeUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberInfo)) {
                return false;
            }
            MemberInfo memberInfo = (MemberInfo) other;
            return Intrinsics.areEqual(this.cardName, memberInfo.cardName) && Intrinsics.areEqual(this.cardType, memberInfo.cardType) && Intrinsics.areEqual(this.expireTime, memberInfo.expireTime) && Intrinsics.areEqual(this.expired, memberInfo.expired) && Intrinsics.areEqual(this.upgradeUrl, memberInfo.upgradeUrl);
        }

        public int hashCode() {
            String str = this.cardName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.cardType;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.expireTime;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Boolean bool = this.expired;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str4 = this.upgradeUrl;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MemberInfo(cardName=" + this.cardName + ", cardType=" + this.cardType + ", expireTime=" + this.expireTime + ", expired=" + this.expired + ", upgradeUrl=" + this.upgradeUrl + DinamicTokenizer.TokenRPR;
        }

        public MemberInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4) {
            this.cardName = str;
            this.cardType = str2;
            this.expireTime = str3;
            this.expired = bool;
            this.upgradeUrl = str4;
        }

        @Nullable
        public final String getCardName() {
            return this.cardName;
        }

        @Nullable
        public final String getCardType() {
            return this.cardType;
        }

        @Nullable
        public final String getExpireTime() {
            return this.expireTime;
        }

        @Nullable
        public final Boolean getExpired() {
            return this.expired;
        }

        @Nullable
        public final String getUpgradeUrl() {
            return this.upgradeUrl;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitItem;", "", RemoteMessageConst.Notification.ICON, "", "title", "jumpUrl", "desc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getIcon", "getJumpUrl", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class BenefitItem {

        @Nullable
        private final String desc;

        @Nullable
        private final String icon;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String title;

        public static /* synthetic */ BenefitItem copy$default(BenefitItem benefitItem, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = benefitItem.icon;
            }
            if ((i & 2) != 0) {
                str2 = benefitItem.title;
            }
            if ((i & 4) != 0) {
                str3 = benefitItem.jumpUrl;
            }
            if ((i & 8) != 0) {
                str4 = benefitItem.desc;
            }
            return benefitItem.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @NotNull
        public final BenefitItem copy(@Nullable String icon, @Nullable String title, @Nullable String jumpUrl, @Nullable String desc) {
            return new BenefitItem(icon, title, jumpUrl, desc);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BenefitItem)) {
                return false;
            }
            BenefitItem benefitItem = (BenefitItem) other;
            return Intrinsics.areEqual(this.icon, benefitItem.icon) && Intrinsics.areEqual(this.title, benefitItem.title) && Intrinsics.areEqual(this.jumpUrl, benefitItem.jumpUrl) && Intrinsics.areEqual(this.desc, benefitItem.desc);
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.jumpUrl;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.desc;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BenefitItem(icon=" + this.icon + ", title=" + this.title + ", jumpUrl=" + this.jumpUrl + ", desc=" + this.desc + DinamicTokenizer.TokenRPR;
        }

        public BenefitItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.icon = str;
            this.title = str2;
            this.jumpUrl = str3;
            this.desc = str4;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JK\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitSection;", "", "title", "", "desc", "fullDesc", "jumpUrl", "items", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitItem;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDesc", "()Ljava/lang/String;", "getFullDesc", "getItems", "()Ljava/util/List;", "getJumpUrl", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class BenefitSection {

        @Nullable
        private final String desc;

        @Nullable
        private final String fullDesc;

        @Nullable
        private final List<BenefitItem> items;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BenefitSection copy$default(BenefitSection benefitSection, String str, String str2, String str3, String str4, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = benefitSection.title;
            }
            if ((i & 2) != 0) {
                str2 = benefitSection.desc;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = benefitSection.fullDesc;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                str4 = benefitSection.jumpUrl;
            }
            String str7 = str4;
            if ((i & 16) != 0) {
                list = benefitSection.items;
            }
            return benefitSection.copy(str, str5, str6, str7, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFullDesc() {
            return this.fullDesc;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final List<BenefitItem> component5() {
            return this.items;
        }

        @NotNull
        public final BenefitSection copy(@Nullable String title, @Nullable String desc, @Nullable String fullDesc, @Nullable String jumpUrl, @Nullable List<BenefitItem> items) {
            return new BenefitSection(title, desc, fullDesc, jumpUrl, items);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BenefitSection)) {
                return false;
            }
            BenefitSection benefitSection = (BenefitSection) other;
            return Intrinsics.areEqual(this.title, benefitSection.title) && Intrinsics.areEqual(this.desc, benefitSection.desc) && Intrinsics.areEqual(this.fullDesc, benefitSection.fullDesc) && Intrinsics.areEqual(this.jumpUrl, benefitSection.jumpUrl) && Intrinsics.areEqual(this.items, benefitSection.items);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.desc;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.fullDesc;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.jumpUrl;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<BenefitItem> list = this.items;
            return iHashCode4 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BenefitSection(title=" + this.title + ", desc=" + this.desc + ", fullDesc=" + this.fullDesc + ", jumpUrl=" + this.jumpUrl + ", items=" + this.items + DinamicTokenizer.TokenRPR;
        }

        public BenefitSection(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<BenefitItem> list) {
            this.title = str;
            this.desc = str2;
            this.fullDesc = str3;
            this.jumpUrl = str4;
            this.items = list;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final String getFullDesc() {
            return this.fullDesc;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final List<BenefitItem> getItems() {
            return this.items;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003JW\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitV2;", "", "saveMoney", "", "ecItem", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$EcItem;", "exchangeItem", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ExchangeItem;", "pointWithdraw", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PointWithdraw;", "postTopic", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PostTopic;", "moduleSorts", "", "(Ljava/lang/String;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$EcItem;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ExchangeItem;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PointWithdraw;Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PostTopic;Ljava/util/List;)V", "getEcItem", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$EcItem;", "getExchangeItem", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ExchangeItem;", "getModuleSorts", "()Ljava/util/List;", "getPointWithdraw", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PointWithdraw;", "getPostTopic", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PostTopic;", "getSaveMoney", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberBenefitV2 {

        @Nullable
        private final EcItem ecItem;

        @Nullable
        private final ExchangeItem exchangeItem;

        @Nullable
        private final List<String> moduleSorts;

        @Nullable
        private final PointWithdraw pointWithdraw;

        @Nullable
        private final PostTopic postTopic;

        @Nullable
        private final String saveMoney;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MemberBenefitV2 copy$default(MemberBenefitV2 memberBenefitV2, String str, EcItem ecItem, ExchangeItem exchangeItem, PointWithdraw pointWithdraw, PostTopic postTopic, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = memberBenefitV2.saveMoney;
            }
            if ((i & 2) != 0) {
                ecItem = memberBenefitV2.ecItem;
            }
            EcItem ecItem2 = ecItem;
            if ((i & 4) != 0) {
                exchangeItem = memberBenefitV2.exchangeItem;
            }
            ExchangeItem exchangeItem2 = exchangeItem;
            if ((i & 8) != 0) {
                pointWithdraw = memberBenefitV2.pointWithdraw;
            }
            PointWithdraw pointWithdraw2 = pointWithdraw;
            if ((i & 16) != 0) {
                postTopic = memberBenefitV2.postTopic;
            }
            PostTopic postTopic2 = postTopic;
            if ((i & 32) != 0) {
                list = memberBenefitV2.moduleSorts;
            }
            return memberBenefitV2.copy(str, ecItem2, exchangeItem2, pointWithdraw2, postTopic2, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSaveMoney() {
            return this.saveMoney;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final EcItem getEcItem() {
            return this.ecItem;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ExchangeItem getExchangeItem() {
            return this.exchangeItem;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PointWithdraw getPointWithdraw() {
            return this.pointWithdraw;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final PostTopic getPostTopic() {
            return this.postTopic;
        }

        @Nullable
        public final List<String> component6() {
            return this.moduleSorts;
        }

        @NotNull
        public final MemberBenefitV2 copy(@Nullable String saveMoney, @Nullable EcItem ecItem, @Nullable ExchangeItem exchangeItem, @Nullable PointWithdraw pointWithdraw, @Nullable PostTopic postTopic, @Nullable List<String> moduleSorts) {
            return new MemberBenefitV2(saveMoney, ecItem, exchangeItem, pointWithdraw, postTopic, moduleSorts);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberBenefitV2)) {
                return false;
            }
            MemberBenefitV2 memberBenefitV2 = (MemberBenefitV2) other;
            return Intrinsics.areEqual(this.saveMoney, memberBenefitV2.saveMoney) && Intrinsics.areEqual(this.ecItem, memberBenefitV2.ecItem) && Intrinsics.areEqual(this.exchangeItem, memberBenefitV2.exchangeItem) && Intrinsics.areEqual(this.pointWithdraw, memberBenefitV2.pointWithdraw) && Intrinsics.areEqual(this.postTopic, memberBenefitV2.postTopic) && Intrinsics.areEqual(this.moduleSorts, memberBenefitV2.moduleSorts);
        }

        public int hashCode() {
            String str = this.saveMoney;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            EcItem ecItem = this.ecItem;
            int iHashCode2 = (iHashCode + (ecItem == null ? 0 : ecItem.hashCode())) * 31;
            ExchangeItem exchangeItem = this.exchangeItem;
            int iHashCode3 = (iHashCode2 + (exchangeItem == null ? 0 : exchangeItem.hashCode())) * 31;
            PointWithdraw pointWithdraw = this.pointWithdraw;
            int iHashCode4 = (iHashCode3 + (pointWithdraw == null ? 0 : pointWithdraw.hashCode())) * 31;
            PostTopic postTopic = this.postTopic;
            int iHashCode5 = (iHashCode4 + (postTopic == null ? 0 : postTopic.hashCode())) * 31;
            List<String> list = this.moduleSorts;
            return iHashCode5 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MemberBenefitV2(saveMoney=" + this.saveMoney + ", ecItem=" + this.ecItem + ", exchangeItem=" + this.exchangeItem + ", pointWithdraw=" + this.pointWithdraw + ", postTopic=" + this.postTopic + ", moduleSorts=" + this.moduleSorts + DinamicTokenizer.TokenRPR;
        }

        public MemberBenefitV2(@Nullable String str, @Nullable EcItem ecItem, @Nullable ExchangeItem exchangeItem, @Nullable PointWithdraw pointWithdraw, @Nullable PostTopic postTopic, @Nullable List<String> list) {
            this.saveMoney = str;
            this.ecItem = ecItem;
            this.exchangeItem = exchangeItem;
            this.pointWithdraw = pointWithdraw;
            this.postTopic = postTopic;
            this.moduleSorts = list;
        }

        @Nullable
        public final String getSaveMoney() {
            return this.saveMoney;
        }

        @Nullable
        public final EcItem getEcItem() {
            return this.ecItem;
        }

        @Nullable
        public final ExchangeItem getExchangeItem() {
            return this.exchangeItem;
        }

        @Nullable
        public final PointWithdraw getPointWithdraw() {
            return this.pointWithdraw;
        }

        @Nullable
        public final PostTopic getPostTopic() {
            return this.postTopic;
        }

        @Nullable
        public final List<String> getModuleSorts() {
            return this.moduleSorts;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$EcItem;", "", "title", "", "desc", "fullDesc", "items", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$EcItemDetail;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDesc", "()Ljava/lang/String;", "getFullDesc", "getItems", "()Ljava/util/List;", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class EcItem {

        @Nullable
        private final String desc;

        @Nullable
        private final String fullDesc;

        @Nullable
        private final List<EcItemDetail> items;

        @Nullable
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EcItem copy$default(EcItem ecItem, String str, String str2, String str3, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ecItem.title;
            }
            if ((i & 2) != 0) {
                str2 = ecItem.desc;
            }
            if ((i & 4) != 0) {
                str3 = ecItem.fullDesc;
            }
            if ((i & 8) != 0) {
                list = ecItem.items;
            }
            return ecItem.copy(str, str2, str3, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFullDesc() {
            return this.fullDesc;
        }

        @Nullable
        public final List<EcItemDetail> component4() {
            return this.items;
        }

        @NotNull
        public final EcItem copy(@Nullable String title, @Nullable String desc, @Nullable String fullDesc, @Nullable List<EcItemDetail> items) {
            return new EcItem(title, desc, fullDesc, items);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EcItem)) {
                return false;
            }
            EcItem ecItem = (EcItem) other;
            return Intrinsics.areEqual(this.title, ecItem.title) && Intrinsics.areEqual(this.desc, ecItem.desc) && Intrinsics.areEqual(this.fullDesc, ecItem.fullDesc) && Intrinsics.areEqual(this.items, ecItem.items);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.desc;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.fullDesc;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<EcItemDetail> list = this.items;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EcItem(title=" + this.title + ", desc=" + this.desc + ", fullDesc=" + this.fullDesc + ", items=" + this.items + DinamicTokenizer.TokenRPR;
        }

        public EcItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<EcItemDetail> list) {
            this.title = str;
            this.desc = str2;
            this.fullDesc = str3;
            this.items = list;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final String getFullDesc() {
            return this.fullDesc;
        }

        @Nullable
        public final List<EcItemDetail> getItems() {
            return this.items;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$EcItemDetail;", "", RemoteMessageConst.Notification.ICON, "", "jumpUrl", "desc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getIcon", "getJumpUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class EcItemDetail {

        @Nullable
        private final String desc;

        @Nullable
        private final String icon;

        @Nullable
        private final String jumpUrl;

        public static /* synthetic */ EcItemDetail copy$default(EcItemDetail ecItemDetail, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ecItemDetail.icon;
            }
            if ((i & 2) != 0) {
                str2 = ecItemDetail.jumpUrl;
            }
            if ((i & 4) != 0) {
                str3 = ecItemDetail.desc;
            }
            return ecItemDetail.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @NotNull
        public final EcItemDetail copy(@Nullable String icon, @Nullable String jumpUrl, @Nullable String desc) {
            return new EcItemDetail(icon, jumpUrl, desc);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EcItemDetail)) {
                return false;
            }
            EcItemDetail ecItemDetail = (EcItemDetail) other;
            return Intrinsics.areEqual(this.icon, ecItemDetail.icon) && Intrinsics.areEqual(this.jumpUrl, ecItemDetail.jumpUrl) && Intrinsics.areEqual(this.desc, ecItemDetail.desc);
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.desc;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EcItemDetail(icon=" + this.icon + ", jumpUrl=" + this.jumpUrl + ", desc=" + this.desc + DinamicTokenizer.TokenRPR;
        }

        public EcItemDetail(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.icon = str;
            this.jumpUrl = str2;
            this.desc = str3;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ExchangeItem;", "", "title", "", "desc", "fullDesc", "items", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ExchangeItemDetail;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDesc", "()Ljava/lang/String;", "getFullDesc", "getItems", "()Ljava/util/List;", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ExchangeItem {

        @Nullable
        private final String desc;

        @Nullable
        private final String fullDesc;

        @Nullable
        private final List<ExchangeItemDetail> items;

        @Nullable
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExchangeItem copy$default(ExchangeItem exchangeItem, String str, String str2, String str3, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = exchangeItem.title;
            }
            if ((i & 2) != 0) {
                str2 = exchangeItem.desc;
            }
            if ((i & 4) != 0) {
                str3 = exchangeItem.fullDesc;
            }
            if ((i & 8) != 0) {
                list = exchangeItem.items;
            }
            return exchangeItem.copy(str, str2, str3, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFullDesc() {
            return this.fullDesc;
        }

        @Nullable
        public final List<ExchangeItemDetail> component4() {
            return this.items;
        }

        @NotNull
        public final ExchangeItem copy(@Nullable String title, @Nullable String desc, @Nullable String fullDesc, @Nullable List<ExchangeItemDetail> items) {
            return new ExchangeItem(title, desc, fullDesc, items);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExchangeItem)) {
                return false;
            }
            ExchangeItem exchangeItem = (ExchangeItem) other;
            return Intrinsics.areEqual(this.title, exchangeItem.title) && Intrinsics.areEqual(this.desc, exchangeItem.desc) && Intrinsics.areEqual(this.fullDesc, exchangeItem.fullDesc) && Intrinsics.areEqual(this.items, exchangeItem.items);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.desc;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.fullDesc;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<ExchangeItemDetail> list = this.items;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ExchangeItem(title=" + this.title + ", desc=" + this.desc + ", fullDesc=" + this.fullDesc + ", items=" + this.items + DinamicTokenizer.TokenRPR;
        }

        public ExchangeItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<ExchangeItemDetail> list) {
            this.title = str;
            this.desc = str2;
            this.fullDesc = str3;
            this.items = list;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final String getFullDesc() {
            return this.fullDesc;
        }

        @Nullable
        public final List<ExchangeItemDetail> getItems() {
            return this.items;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ExchangeItemDetail;", "", RemoteMessageConst.Notification.ICON, "", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "getJumpUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ExchangeItemDetail {

        @Nullable
        private final String icon;

        @Nullable
        private final String jumpUrl;

        public static /* synthetic */ ExchangeItemDetail copy$default(ExchangeItemDetail exchangeItemDetail, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = exchangeItemDetail.icon;
            }
            if ((i & 2) != 0) {
                str2 = exchangeItemDetail.jumpUrl;
            }
            return exchangeItemDetail.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final ExchangeItemDetail copy(@Nullable String icon, @Nullable String jumpUrl) {
            return new ExchangeItemDetail(icon, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExchangeItemDetail)) {
                return false;
            }
            ExchangeItemDetail exchangeItemDetail = (ExchangeItemDetail) other;
            return Intrinsics.areEqual(this.icon, exchangeItemDetail.icon) && Intrinsics.areEqual(this.jumpUrl, exchangeItemDetail.jumpUrl);
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ExchangeItemDetail(icon=" + this.icon + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public ExchangeItemDetail(@Nullable String str, @Nullable String str2) {
            this.icon = str;
            this.jumpUrl = str2;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PointWithdraw;", "", "jumpUrl", "", "title", "desc", "pointAmount", "", "withdrawAmount", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getJumpUrl", "getPointAmount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTitle", "getWithdrawAmount", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PointWithdraw;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PointWithdraw {

        @Nullable
        private final String desc;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final Integer pointAmount;

        @Nullable
        private final String title;

        @Nullable
        private final String withdrawAmount;

        public static /* synthetic */ PointWithdraw copy$default(PointWithdraw pointWithdraw, String str, String str2, String str3, Integer num, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pointWithdraw.jumpUrl;
            }
            if ((i & 2) != 0) {
                str2 = pointWithdraw.title;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = pointWithdraw.desc;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                num = pointWithdraw.pointAmount;
            }
            Integer num2 = num;
            if ((i & 16) != 0) {
                str4 = pointWithdraw.withdrawAmount;
            }
            return pointWithdraw.copy(str, str5, str6, num2, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getPointAmount() {
            return this.pointAmount;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getWithdrawAmount() {
            return this.withdrawAmount;
        }

        @NotNull
        public final PointWithdraw copy(@Nullable String jumpUrl, @Nullable String title, @Nullable String desc, @Nullable Integer pointAmount, @Nullable String withdrawAmount) {
            return new PointWithdraw(jumpUrl, title, desc, pointAmount, withdrawAmount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PointWithdraw)) {
                return false;
            }
            PointWithdraw pointWithdraw = (PointWithdraw) other;
            return Intrinsics.areEqual(this.jumpUrl, pointWithdraw.jumpUrl) && Intrinsics.areEqual(this.title, pointWithdraw.title) && Intrinsics.areEqual(this.desc, pointWithdraw.desc) && Intrinsics.areEqual(this.pointAmount, pointWithdraw.pointAmount) && Intrinsics.areEqual(this.withdrawAmount, pointWithdraw.withdrawAmount);
        }

        public int hashCode() {
            String str = this.jumpUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.desc;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.pointAmount;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            String str4 = this.withdrawAmount;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PointWithdraw(jumpUrl=" + this.jumpUrl + ", title=" + this.title + ", desc=" + this.desc + ", pointAmount=" + this.pointAmount + ", withdrawAmount=" + this.withdrawAmount + DinamicTokenizer.TokenRPR;
        }

        public PointWithdraw(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4) {
            this.jumpUrl = str;
            this.title = str2;
            this.desc = str3;
            this.pointAmount = num;
            this.withdrawAmount = str4;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final Integer getPointAmount() {
            return this.pointAmount;
        }

        @Nullable
        public final String getWithdrawAmount() {
            return this.withdrawAmount;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J?\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PostTopic;", "", "title", "", "jumpUrl", "desc", "topic", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDesc", "()Ljava/lang/String;", "getJumpUrl", "getTitle", "getTopic", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PostTopic {

        @Nullable
        private final String desc;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String title;

        @Nullable
        private final List<String> topic;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PostTopic copy$default(PostTopic postTopic, String str, String str2, String str3, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = postTopic.title;
            }
            if ((i & 2) != 0) {
                str2 = postTopic.jumpUrl;
            }
            if ((i & 4) != 0) {
                str3 = postTopic.desc;
            }
            if ((i & 8) != 0) {
                list = postTopic.topic;
            }
            return postTopic.copy(str, str2, str3, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final List<String> component4() {
            return this.topic;
        }

        @NotNull
        public final PostTopic copy(@Nullable String title, @Nullable String jumpUrl, @Nullable String desc, @Nullable List<String> topic) {
            return new PostTopic(title, jumpUrl, desc, topic);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PostTopic)) {
                return false;
            }
            PostTopic postTopic = (PostTopic) other;
            return Intrinsics.areEqual(this.title, postTopic.title) && Intrinsics.areEqual(this.jumpUrl, postTopic.jumpUrl) && Intrinsics.areEqual(this.desc, postTopic.desc) && Intrinsics.areEqual(this.topic, postTopic.topic);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.desc;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<String> list = this.topic;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PostTopic(title=" + this.title + ", jumpUrl=" + this.jumpUrl + ", desc=" + this.desc + ", topic=" + this.topic + DinamicTokenizer.TokenRPR;
        }

        public PostTopic(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list) {
            this.title = str;
            this.jumpUrl = str2;
            this.desc = str3;
            this.topic = list;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final List<String> getTopic() {
            return this.topic;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012JV\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ToolInfoV2;", "", "jumpUrl", "", "subTitle", "title", RemoteMessageConst.Notification.ICON, "badge", "unpaid", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getBadge", "()Ljava/lang/String;", "getIcon", "getJumpUrl", "getSubTitle", "getTitle", "getUnpaid", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ToolInfoV2;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ToolInfoV2 {

        @Nullable
        private final String badge;

        @Nullable
        private final String icon;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String subTitle;

        @Nullable
        private final String title;

        @Nullable
        private final Boolean unpaid;

        public static /* synthetic */ ToolInfoV2 copy$default(ToolInfoV2 toolInfoV2, String str, String str2, String str3, String str4, String str5, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolInfoV2.jumpUrl;
            }
            if ((i & 2) != 0) {
                str2 = toolInfoV2.subTitle;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = toolInfoV2.title;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = toolInfoV2.icon;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = toolInfoV2.badge;
            }
            String str9 = str5;
            if ((i & 32) != 0) {
                bool = toolInfoV2.unpaid;
            }
            return toolInfoV2.copy(str, str6, str7, str8, str9, bool);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBadge() {
            return this.badge;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getUnpaid() {
            return this.unpaid;
        }

        @NotNull
        public final ToolInfoV2 copy(@Nullable String jumpUrl, @Nullable String subTitle, @Nullable String title, @Nullable String icon, @Nullable String badge, @Nullable Boolean unpaid) {
            return new ToolInfoV2(jumpUrl, subTitle, title, icon, badge, unpaid);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolInfoV2)) {
                return false;
            }
            ToolInfoV2 toolInfoV2 = (ToolInfoV2) other;
            return Intrinsics.areEqual(this.jumpUrl, toolInfoV2.jumpUrl) && Intrinsics.areEqual(this.subTitle, toolInfoV2.subTitle) && Intrinsics.areEqual(this.title, toolInfoV2.title) && Intrinsics.areEqual(this.icon, toolInfoV2.icon) && Intrinsics.areEqual(this.badge, toolInfoV2.badge) && Intrinsics.areEqual(this.unpaid, toolInfoV2.unpaid);
        }

        public int hashCode() {
            String str = this.jumpUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.subTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.icon;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.badge;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Boolean bool = this.unpaid;
            return iHashCode5 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ToolInfoV2(jumpUrl=" + this.jumpUrl + ", subTitle=" + this.subTitle + ", title=" + this.title + ", icon=" + this.icon + ", badge=" + this.badge + ", unpaid=" + this.unpaid + DinamicTokenizer.TokenRPR;
        }

        public ToolInfoV2(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool) {
            this.jumpUrl = str;
            this.subTitle = str2;
            this.title = str3;
            this.icon = str4;
            this.badge = str5;
            this.unpaid = bool;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getBadge() {
            return this.badge;
        }

        @Nullable
        public final Boolean getUnpaid() {
            return this.unpaid;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$OrderInfo;", "", "functions", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$FunctionItem;", "unpaidOrder", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$UnpaidOrderItem;", "title", "", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getFunctions", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getUnpaidOrder", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class OrderInfo {

        @Nullable
        private final List<FunctionItem> functions;

        @Nullable
        private final String title;

        @Nullable
        private final List<UnpaidOrderItem> unpaidOrder;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderInfo copy$default(OrderInfo orderInfo, List list, List list2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = orderInfo.functions;
            }
            if ((i & 2) != 0) {
                list2 = orderInfo.unpaidOrder;
            }
            if ((i & 4) != 0) {
                str = orderInfo.title;
            }
            return orderInfo.copy(list, list2, str);
        }

        @Nullable
        public final List<FunctionItem> component1() {
            return this.functions;
        }

        @Nullable
        public final List<UnpaidOrderItem> component2() {
            return this.unpaidOrder;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final OrderInfo copy(@Nullable List<FunctionItem> functions, @Nullable List<UnpaidOrderItem> unpaidOrder, @Nullable String title) {
            return new OrderInfo(functions, unpaidOrder, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderInfo)) {
                return false;
            }
            OrderInfo orderInfo = (OrderInfo) other;
            return Intrinsics.areEqual(this.functions, orderInfo.functions) && Intrinsics.areEqual(this.unpaidOrder, orderInfo.unpaidOrder) && Intrinsics.areEqual(this.title, orderInfo.title);
        }

        public int hashCode() {
            List<FunctionItem> list = this.functions;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<UnpaidOrderItem> list2 = this.unpaidOrder;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            String str = this.title;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrderInfo(functions=" + this.functions + ", unpaidOrder=" + this.unpaidOrder + ", title=" + this.title + DinamicTokenizer.TokenRPR;
        }

        public OrderInfo(@Nullable List<FunctionItem> list, @Nullable List<UnpaidOrderItem> list2, @Nullable String str) {
            this.functions = list;
            this.unpaidOrder = list2;
            this.title = str;
        }

        @Nullable
        public final List<FunctionItem> getFunctions() {
            return this.functions;
        }

        @Nullable
        public final List<UnpaidOrderItem> getUnpaidOrder() {
            return this.unpaidOrder;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$FunctionItem;", "", RemoteMessageConst.Notification.ICON, "", "jumpUrl", "title", "unpaid", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getIcon", "()Ljava/lang/String;", "getJumpUrl", "getTitle", "getUnpaid", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$FunctionItem;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class FunctionItem {

        @Nullable
        private final String icon;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String title;

        @Nullable
        private final Boolean unpaid;

        public static /* synthetic */ FunctionItem copy$default(FunctionItem functionItem, String str, String str2, String str3, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = functionItem.icon;
            }
            if ((i & 2) != 0) {
                str2 = functionItem.jumpUrl;
            }
            if ((i & 4) != 0) {
                str3 = functionItem.title;
            }
            if ((i & 8) != 0) {
                bool = functionItem.unpaid;
            }
            return functionItem.copy(str, str2, str3, bool);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getUnpaid() {
            return this.unpaid;
        }

        @NotNull
        public final FunctionItem copy(@Nullable String icon, @Nullable String jumpUrl, @Nullable String title, @Nullable Boolean unpaid) {
            return new FunctionItem(icon, jumpUrl, title, unpaid);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FunctionItem)) {
                return false;
            }
            FunctionItem functionItem = (FunctionItem) other;
            return Intrinsics.areEqual(this.icon, functionItem.icon) && Intrinsics.areEqual(this.jumpUrl, functionItem.jumpUrl) && Intrinsics.areEqual(this.title, functionItem.title) && Intrinsics.areEqual(this.unpaid, functionItem.unpaid);
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Boolean bool = this.unpaid;
            return iHashCode3 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FunctionItem(icon=" + this.icon + ", jumpUrl=" + this.jumpUrl + ", title=" + this.title + ", unpaid=" + this.unpaid + DinamicTokenizer.TokenRPR;
        }

        public FunctionItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool) {
            this.icon = str;
            this.jumpUrl = str2;
            this.title = str3;
            this.unpaid = bool;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final Boolean getUnpaid() {
            return this.unpaid;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\rJ>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$UnpaidOrderItem;", "", RemoteMessageConst.Notification.ICON, "", "jumpUrl", "title", "payRemainingTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getIcon", "()Ljava/lang/String;", "getJumpUrl", "getPayRemainingTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTitle", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$UnpaidOrderItem;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class UnpaidOrderItem {

        @Nullable
        private final String icon;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final Long payRemainingTime;

        @Nullable
        private final String title;

        public static /* synthetic */ UnpaidOrderItem copy$default(UnpaidOrderItem unpaidOrderItem, String str, String str2, String str3, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = unpaidOrderItem.icon;
            }
            if ((i & 2) != 0) {
                str2 = unpaidOrderItem.jumpUrl;
            }
            if ((i & 4) != 0) {
                str3 = unpaidOrderItem.title;
            }
            if ((i & 8) != 0) {
                l = unpaidOrderItem.payRemainingTime;
            }
            return unpaidOrderItem.copy(str, str2, str3, l);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getPayRemainingTime() {
            return this.payRemainingTime;
        }

        @NotNull
        public final UnpaidOrderItem copy(@Nullable String icon, @Nullable String jumpUrl, @Nullable String title, @Nullable Long payRemainingTime) {
            return new UnpaidOrderItem(icon, jumpUrl, title, payRemainingTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnpaidOrderItem)) {
                return false;
            }
            UnpaidOrderItem unpaidOrderItem = (UnpaidOrderItem) other;
            return Intrinsics.areEqual(this.icon, unpaidOrderItem.icon) && Intrinsics.areEqual(this.jumpUrl, unpaidOrderItem.jumpUrl) && Intrinsics.areEqual(this.title, unpaidOrderItem.title) && Intrinsics.areEqual(this.payRemainingTime, unpaidOrderItem.payRemainingTime);
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Long l = this.payRemainingTime;
            return iHashCode3 + (l != null ? l.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UnpaidOrderItem(icon=" + this.icon + ", jumpUrl=" + this.jumpUrl + ", title=" + this.title + ", payRemainingTime=" + this.payRemainingTime + DinamicTokenizer.TokenRPR;
        }

        public UnpaidOrderItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l) {
            this.icon = str;
            this.jumpUrl = str2;
            this.title = str3;
            this.payRemainingTime = l;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final Long getPayRemainingTime() {
            return this.payRemainingTime;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ModuleInfoV2;", "", "functions", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ToolInfoV2;", "(Ljava/util/List;)V", "getFunctions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ModuleInfoV2 {

        @Nullable
        private final List<ToolInfoV2> functions;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ModuleInfoV2 copy$default(ModuleInfoV2 moduleInfoV2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = moduleInfoV2.functions;
            }
            return moduleInfoV2.copy(list);
        }

        @Nullable
        public final List<ToolInfoV2> component1() {
            return this.functions;
        }

        @NotNull
        public final ModuleInfoV2 copy(@Nullable List<ToolInfoV2> functions) {
            return new ModuleInfoV2(functions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ModuleInfoV2) && Intrinsics.areEqual(this.functions, ((ModuleInfoV2) other).functions);
        }

        public int hashCode() {
            List<ToolInfoV2> list = this.functions;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "ModuleInfoV2(functions=" + this.functions + DinamicTokenizer.TokenRPR;
        }

        public ModuleInfoV2(@Nullable List<ToolInfoV2> list) {
            this.functions = list;
        }

        @Nullable
        public final List<ToolInfoV2> getFunctions() {
            return this.functions;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkV2Info.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$SocialInfo;", "", "fansCount", "", "followCount", "postPraiseCount", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFansCount", "()Ljava/lang/String;", "getFollowCount", "getPostPraiseCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class SocialInfo {

        @Nullable
        private final String fansCount;

        @Nullable
        private final String followCount;

        @Nullable
        private final String postPraiseCount;

        public static /* synthetic */ SocialInfo copy$default(SocialInfo socialInfo, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = socialInfo.fansCount;
            }
            if ((i & 2) != 0) {
                str2 = socialInfo.followCount;
            }
            if ((i & 4) != 0) {
                str3 = socialInfo.postPraiseCount;
            }
            return socialInfo.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFansCount() {
            return this.fansCount;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFollowCount() {
            return this.followCount;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPostPraiseCount() {
            return this.postPraiseCount;
        }

        @NotNull
        public final SocialInfo copy(@Nullable String fansCount, @Nullable String followCount, @Nullable String postPraiseCount) {
            return new SocialInfo(fansCount, followCount, postPraiseCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SocialInfo)) {
                return false;
            }
            SocialInfo socialInfo = (SocialInfo) other;
            return Intrinsics.areEqual(this.fansCount, socialInfo.fansCount) && Intrinsics.areEqual(this.followCount, socialInfo.followCount) && Intrinsics.areEqual(this.postPraiseCount, socialInfo.postPraiseCount);
        }

        public int hashCode() {
            String str = this.fansCount;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.followCount;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.postPraiseCount;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SocialInfo(fansCount=" + this.fansCount + ", followCount=" + this.followCount + ", postPraiseCount=" + this.postPraiseCount + DinamicTokenizer.TokenRPR;
        }

        public SocialInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.fansCount = str;
            this.followCount = str2;
            this.postPraiseCount = str3;
        }

        @Nullable
        public final String getFansCount() {
            return this.fansCount;
        }

        @Nullable
        public final String getFollowCount() {
            return this.followCount;
        }

        @Nullable
        public final String getPostPraiseCount() {
            return this.postPraiseCount;
        }
    }
}
