package com.tmall.campus.profile.mapper;

import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.tmall.campus.launcher.review.VersionManager;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.profile.bean.ProfileRecyclerItem;
import com.tmall.campus.utils.BaseMapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ProfileRecyclerItemMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/profile/mapper/ProfileRecyclerItemMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "", "Lcom/tmall/campus/profile/bean/ProfileRecyclerItem;", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info;", "data", "", "index", "transform", "(Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info;I)Ljava/util/List;", "", "resultList", "", "checkMineAd", "(Ljava/util/List;)V", "<init>", "()V", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nProfileRecyclerItemMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileRecyclerItemMapper.kt\ncom/tmall/campus/profile/mapper/ProfileRecyclerItemMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1855#2,2:97\n1855#2,2:99\n*S KotlinDebug\n*F\n+ 1 ProfileRecyclerItemMapper.kt\ncom/tmall/campus/profile/mapper/ProfileRecyclerItemMapper\n*L\n32#1:97,2\n90#1:99,2\n*E\n"})
public final class ProfileRecyclerItemMapper extends BaseMapper<List<? extends ProfileRecyclerItem>, ProfileFrameworkV2Info> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public List<ProfileRecyclerItem> transform(@NotNull ProfileFrameworkV2Info data, int index) {
        ProfileFrameworkV2Info.ModuleInfoV2 module;
        ProfileFrameworkV2Info.MemberBenefitNew memberBenefitNew;
        ProfileFrameworkV2Info.OrderInfo order;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        List<String> moduleSorts = data.getModuleSorts();
        if (moduleSorts != null) {
            for (String str : moduleSorts) {
                switch (str.hashCode()) {
                    case -1751809891:
                        if (str.equals("memberBenefit") && (VersionManager.INSTANCE.isLatestVersion() || data.getMemberBenefitNew() == null)) {
                            ProfileFrameworkV2Info.MemberBenefitV2 memberBenefit = data.getMemberBenefit();
                            if (memberBenefit != null) {
                                arrayList.add(new ProfileRecyclerItem(4, memberBenefit));
                            }
                        }
                        break;
                    case -1068784020:
                        if (str.equals("module") && (module = data.getModule()) != null) {
                            arrayList.add(new ProfileRecyclerItem(2, module));
                        }
                        break;
                    case -20770877:
                        if (str.equals("memberBenefitNew") && !VersionManager.INSTANCE.isLatestVersion() && (memberBenefitNew = data.getMemberBenefitNew()) != null) {
                            arrayList.add(new ProfileRecyclerItem(6, memberBenefitNew));
                        }
                        break;
                    case 106006350:
                        if (str.equals(DXDataParserVideoControlConfig.ORDER) && (order = data.getOrder()) != null) {
                            arrayList.add(new ProfileRecyclerItem(5, order));
                        }
                        break;
                    case 110545371:
                        if (str.equals("tools")) {
                            List<ProfileFrameworkV2Info.ToolInfoV2> tools = data.getTools();
                            List<ProfileFrameworkV2Info.ToolInfoV2> list = tools;
                            if (list != null && !list.isEmpty()) {
                                arrayList.add(new ProfileRecyclerItem(1, tools));
                            }
                        }
                        break;
                }
            }
        }
        checkMineAd(arrayList);
        return arrayList;
    }

    public final void checkMineAd(List<ProfileRecyclerItem> resultList) {
        String adid$default = CampusAd.getAdid$default(AdNode.MINEBANNER.getNode(), AdConfigNode.MINEBANNER.getProgramNode(), null, null, 12, null);
        if (adid$default == null || !(!StringsKt__StringsJVMKt.isBlank(adid$default))) {
            return;
        }
        resultList.add(new ProfileRecyclerItem(3, adid$default));
    }
}
