package com.tmall.campus.community;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.community.bean.CertificateResult;
import com.tmall.campus.community.community.bean.CommunityTabResourceCode;
import com.tmall.campus.community.community.p1487ui.ShareAuthInfoDialog;
import com.tmall.campus.community.community.p1487ui.StudentAuthDialog;
import com.tmall.campus.community.portrait.bean.InspirationResource;
import com.tmall.campus.community.post.enums.AIType;
import com.tmall.campus.community.publish.AsyncPublishHelper;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.CertificationResult;
import com.tmall.campus.utils.MD5Utils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u001b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00172\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00020\u001f¢\u0006\u0004\b#\u0010!J\r\u0010$\u001a\u00020\u001f¢\u0006\u0004\b$\u0010!J\r\u0010%\u001a\u00020\u001f¢\u0006\u0004\b%\u0010!J\r\u0010&\u001a\u00020\u001f¢\u0006\u0004\b&\u0010!J\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0017¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u0004\u0018\u00010\u00102\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u0004\u0018\u00010*¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u0010¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u001f¢\u0006\u0004\b5\u0010!J\r\u00106\u001a\u00020\u001f¢\u0006\u0004\b6\u0010!J\u001d\u00107\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b7\u0010\u000bR\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00100\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010:\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010!\"\u0004\b=\u0010>R\"\u0010?\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010;\u001a\u0004\b?\u0010!\"\u0004\b@\u0010>R\"\u0010A\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b\u001d\u0010C\"\u0004\bD\u0010ER\"\u0010F\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010B\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER\u001d\u0010N\u001a\u0004\u0018\u00010I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020'0\u00178\u0006¢\u0006\f\n\u0004\bO\u00109\u001a\u0004\bP\u0010)R$\u0010R\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020\u001f8F@BX\u0086\u000e¢\u0006\f\n\u0004\bR\u0010;\u001a\u0004\bR\u0010!R\"\u0010S\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010B\u001a\u0004\bT\u0010C\"\u0004\bU\u0010ER$\u0010V\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010\\\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006d"}, m86443d2 = {"Lcom/tmall/campus/community/CommunityUtils;", "", "", "getActiveTimeGap", "()J", "Lcom/tmall/campus/user/biz/CertificationResult;", "result", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "toShareStudentAuth", "(Lcom/tmall/campus/user/biz/CertificationResult;Landroidx/fragment/app/FragmentActivity;)V", "certificationResult", "oneKeyCertificate", "", "tabType", "", "getCategoryKey", "(Ljava/lang/Integer;)Ljava/lang/String;", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "getCommunityPageInfo", "(Ljava/lang/Integer;)Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "findPartnerResourceCode", "", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "getLocationList", "(Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;)Ljava/util/List;", "Lcom/tmall/campus/ui/bean/PostInfo;", "getPostList", "getTopPostCount", "(Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;)I", "", "hasAlreadyShowTabGuide", "()Z", "hasAlreadyShowCampusGuide", "containsCommunityTab", "enableCommunityModule", "enableAISwitchOpen", "isActiveOverAnHour", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;", "getTabCache", "()Ljava/util/List;", "Lcom/tmall/campus/community/portrait/bean/InspirationResource;", "data", "getInspirationStyleMD5", "(Lcom/tmall/campus/community/portrait/bean/InspirationResource;)Ljava/lang/String;", "getInspirationData", "()Lcom/tmall/campus/community/portrait/bean/InspirationResource;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, ContentProviderManager.PROVIDER_URI, "navigate", "(Landroid/content/Context;Ljava/lang/String;)V", "enableInviteCertificate", "lastIsMoreThan7days", "showStudentAuthDialog", "randomTips", "Ljava/util/List;", "inspirationUpdate", "Z", "getInspirationUpdate", "setInspirationUpdate", "(Z)V", "isCommunityActivityClicked", "setCommunityActivityClicked", "topPostCount", "I", "()I", "setTopPostCount", "(I)V", "bannerCount", "getBannerCount", "setBannerCount", "Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "Lkotlin/Lazy;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator", "defaultTabList", "getDefaultTabList", "<set-?>", "isPartnerSquareAndFindTab", "curTabIndex", "getCurTabIndex", "setCurTabIndex", "curTabInfo", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;", "getCurTabInfo", "()Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;", "setCurTabInfo", "(Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;)V", "curTabType", "Ljava/lang/Integer;", "getCurTabType", "()Ljava/lang/Integer;", "setCurTabType", "(Ljava/lang/Integer;)V", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCommunityUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityUtils.kt\ncom/tmall/campus/community/CommunityUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,318:1\n1855#2,2:319\n1855#2,2:321\n1855#2,2:323\n1855#2,2:325\n1855#2:327\n1855#2:328\n1856#2:330\n1856#2:331\n1#3:329\n*S KotlinDebug\n*F\n+ 1 CommunityUtils.kt\ncom/tmall/campus/community/CommunityUtils\n*L\n131#1:319,2\n142#1:321,2\n152#1:323,2\n163#1:325,2\n232#1:327\n235#1:328\n235#1:330\n232#1:331\n*E\n"})
public final class CommunityUtils {
    public static int bannerCount;
    public static int curTabIndex;

    @Nullable
    public static CommunityTabResourceCode.CommunityTabInfo curTabInfo;

    @Nullable
    public static Integer curTabType;

    @NotNull
    public static final List<CommunityTabResourceCode.CommunityTabInfo> defaultTabList;
    public static boolean inspirationUpdate;
    public static boolean isCommunityActivityClicked;
    public static boolean isPartnerSquareAndFindTab;
    public static int topPostCount;

    @NotNull
    public static final CommunityUtils INSTANCE = new CommunityUtils();

    @NotNull
    public static final List<String> randomTips = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{Resource.getString(R$string.share_student_auth_first_tip), Resource.getString(R$string.share_student_auth_second_tip), Resource.getString(R$string.share_student_auth_third_tip)});

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.community.CommunityUtils$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });

    static {
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        Boolean bool = Boolean.FALSE;
        isCommunityActivityClicked = ((Boolean) kVPreferences.get("community_activity_jumped", bool)).booleanValue();
        defaultTabList = CollectionsKt__CollectionsKt.listOf((Object[]) new CommunityTabResourceCode.CommunityTabInfo[]{new CommunityTabResourceCode.CommunityTabInfo(Resource.getString(R$string.tab_partner_square_name), Resource.getString(R$string.tab_partner_square_key), null, "PARTNER_SQUARE", Integer.valueOf(R$drawable.ic_tab_partner_square_logo), bool, new CommunityTabResourceCode.CommunityTabInfo.TopUiParams(null, Integer.valueOf(R$drawable.ic_bg_tab_partner_square), null), null), new CommunityTabResourceCode.CommunityTabInfo(Resource.getString(R$string.hot_topic_title), Resource.getString(R$string.hot_topic_key), null, "HOT_TOPIC", Integer.valueOf(R$drawable.ic_tab_hot_topic_logo), bool, new CommunityTabResourceCode.CommunityTabInfo.TopUiParams(null, Integer.valueOf(R$drawable.ic_bg_tab_hot_topic), null), null)});
        isPartnerSquareAndFindTab = true;
        curTabType = Integer.valueOf(PostTabType.FIND_TAB.getType());
    }

    public final boolean getInspirationUpdate() {
        return inspirationUpdate;
    }

    public final void setInspirationUpdate(boolean z) {
        inspirationUpdate = z;
    }

    public final boolean isCommunityActivityClicked() {
        return isCommunityActivityClicked;
    }

    public final void setCommunityActivityClicked(boolean z) {
        isCommunityActivityClicked = z;
    }

    public final int getTopPostCount() {
        return topPostCount;
    }

    public final int getBannerCount() {
        return bannerCount;
    }

    public final void setBannerCount(int i) {
        bannerCount = i;
    }

    public final INavigator getNavigator() {
        return (INavigator) navigator.getValue();
    }

    @NotNull
    public final List<CommunityTabResourceCode.CommunityTabInfo> getDefaultTabList() {
        return defaultTabList;
    }

    public final boolean isPartnerSquareAndFindTab() {
        if (curTabIndex == 0) {
            Integer num = curTabType;
            int type = PostTabType.FIND_TAB.getType();
            if (num != null && num.intValue() == type) {
                return true;
            }
        }
        return false;
    }

    public final void setCurTabIndex(int i) {
        curTabIndex = i;
    }

    @Nullable
    public final CommunityTabResourceCode.CommunityTabInfo getCurTabInfo() {
        return curTabInfo;
    }

    public final void setCurTabInfo(@Nullable CommunityTabResourceCode.CommunityTabInfo communityTabInfo) {
        curTabInfo = communityTabInfo;
    }

    public final void setCurTabType(@Nullable Integer num) {
        curTabType = num;
    }

    @NotNull
    public final String getCategoryKey(@Nullable Integer tabType) {
        return "community_page_info_" + tabType;
    }

    @Nullable
    public final FindPartnerResourceCode getCommunityPageInfo(@Nullable Integer tabType) {
        try {
            return (FindPartnerResourceCode) JSON.parseObject((String) KVPreferences.INSTANCE.get(getCategoryKey(tabType), ""), FindPartnerResourceCode.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final List<FindPartnerResourceCode.LocationInfo> getLocationList(@NotNull FindPartnerResourceCode findPartnerResourceCode) {
        Intrinsics.checkNotNullParameter(findPartnerResourceCode, "findPartnerResourceCode");
        ArrayList arrayList = new ArrayList();
        List<FindPartnerResourceCode.LocationInfo> location = findPartnerResourceCode.getLocation();
        if (location != null) {
            for (FindPartnerResourceCode.LocationInfo locationInfo : location) {
                if (locationInfo != null) {
                    arrayList.add(locationInfo);
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<PostInfo> getPostList(@NotNull FindPartnerResourceCode findPartnerResourceCode) {
        Intrinsics.checkNotNullParameter(findPartnerResourceCode, "findPartnerResourceCode");
        ArrayList arrayList = new ArrayList();
        List<PostInfo> posts = findPartnerResourceCode.getPosts();
        if (posts != null) {
            for (PostInfo postInfo : posts) {
                if (postInfo != null) {
                    arrayList.add(postInfo);
                }
            }
        }
        return arrayList;
    }

    public final int getTopPostCount(@Nullable FindPartnerResourceCode findPartnerResourceCode) {
        List<PostInfo> posts;
        String strIsRealTop;
        int i = 0;
        if (findPartnerResourceCode != null && (posts = findPartnerResourceCode.getPosts()) != null) {
            for (PostInfo postInfo : posts) {
                if (postInfo != null && (strIsRealTop = postInfo.isRealTop()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsRealTop), Boolean.TRUE)) {
                    i++;
                }
            }
        }
        topPostCount = i;
        return i;
    }

    public final boolean hasAlreadyShowTabGuide() {
        return ((Boolean) KVPreferences.INSTANCE.get("show_switch_tab_guide", Boolean.FALSE)).booleanValue();
    }

    public final boolean hasAlreadyShowCampusGuide() {
        return ((Boolean) KVPreferences.INSTANCE.get("already_show_campus_guide", Boolean.FALSE)).booleanValue();
    }

    public final boolean containsCommunityTab() {
        return Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull((String) KVPreferences.INSTANCE.get("community_tab_visible", "true")), Boolean.TRUE);
    }

    public final boolean enableCommunityModule() {
        return ConfigUtils.readBoolConfig("community_switch_enable", true);
    }

    public final boolean enableAISwitchOpen() {
        return ConfigUtils.readBoolConfig("enable_post_ai", true) && ((Boolean) KVPreferences.INSTANCE.get("ai_switch_server", Boolean.TRUE)).booleanValue();
    }

    public final boolean isActiveOverAnHour() {
        return System.currentTimeMillis() - ((Number) KVPreferences.INSTANCE.get("last_active_time", 0L)).longValue() > getActiveTimeGap();
    }

    public final long getActiveTimeGap() {
        return ConfigUtils.readLongConfig("config_active_time_gap", 0L);
    }

    @NotNull
    public final List<CommunityTabResourceCode.CommunityTabInfo> getTabCache() {
        CommunityTabResourceCode.CommunityTabs planData;
        List<CommunityTabResourceCode.CommunityTabInfo> communityTabs;
        CommunityTabResourceCode.CommunityTabs planData2;
        String str = (String) KVPreferences.INSTANCE.get("community_tab_cache", "");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(defaultTabList);
        try {
            CommunityTabResourceCode communityTabResourceCode = (CommunityTabResourceCode) JSON.parseObject(str, CommunityTabResourceCode.class);
            List<CommunityTabResourceCode.ResourceFrame> resourceFrameList = communityTabResourceCode.getResourceFrameList();
            if (resourceFrameList != null && !resourceFrameList.isEmpty()) {
                CommunityTabResourceCode.ResourceFrame resourceFrame = communityTabResourceCode.getResourceFrameList().get(0);
                List<CommunityTabResourceCode.CommunityTabInfo> communityTabs2 = (resourceFrame == null || (planData2 = resourceFrame.getPlanData()) == null) ? null : planData2.getCommunityTabs();
                if (communityTabs2 != null && !communityTabs2.isEmpty() && resourceFrame != null && (planData = resourceFrame.getPlanData()) != null && (communityTabs = planData.getCommunityTabs()) != null) {
                    arrayList.addAll(CollectionsKt___CollectionsKt.filterNotNull(communityTabs));
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    @Nullable
    public final String getInspirationStyleMD5(@Nullable InspirationResource data) {
        List<InspirationResource.AIPhotoItem> items;
        List<InspirationResource.AIPhotoStyle> subItems;
        String id;
        ArrayList arrayList = new ArrayList();
        if (data != null && (items = data.getItems()) != null) {
            for (InspirationResource.AIPhotoItem aIPhotoItem : items) {
                if (aIPhotoItem != null && Intrinsics.areEqual(aIPhotoItem.getType(), AIType.AI_PHOTO.getType()) && (subItems = aIPhotoItem.getSubItems()) != null) {
                    for (InspirationResource.AIPhotoStyle aIPhotoStyle : subItems) {
                        if (aIPhotoStyle != null && (id = aIPhotoStyle.getId()) != null) {
                            arrayList.add(id);
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return MD5Utils.INSTANCE.md5(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.sorted(arrayList), "", null, null, 0, null, null, 62, null));
    }

    @Nullable
    public final InspirationResource getInspirationData() {
        try {
            return (InspirationResource) JSON.parseObject((String) KVPreferences.INSTANCE.get("community_inspiration_style", ""), InspirationResource.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void navigate(@Nullable Context context, @NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            INavigator navigator2 = getNavigator();
            if (navigator2 != null) {
                Uri uri2 = Uri.parse(uri);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                navigator2.openPage(context, uri2);
            }
        } catch (Exception unused) {
        }
    }

    public final boolean enableInviteCertificate() {
        return ConfigUtils.readBoolConfig("enable_invitation_certification", true);
    }

    public final boolean lastIsMoreThan7days() {
        return System.currentTimeMillis() - ((Number) KVPreferences.INSTANCE.get("last_student_auth_time", 0L)).longValue() > 604800000;
    }

    public final void showStudentAuthDialog(@NotNull final CertificationResult certificationResult, @NotNull final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(certificationResult, "certificationResult");
        Intrinsics.checkNotNullParameter(activity, "activity");
        StudentAuthDialog studentAuthDialogNewInstance = StudentAuthDialog.INSTANCE.newInstance(certificationResult);
        studentAuthDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.CommunityUtils$showStudentAuthDialog$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    CommunityUtils.INSTANCE.toShareStudentAuth(certificationResult, activity);
                }
            }
        });
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        studentAuthDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final void toShareStudentAuth(final CertificationResult result, final FragmentActivity activity) {
        if (!Intrinsics.areEqual(result.getTaobaoAuthPass(), Boolean.TRUE)) {
            UserCenter.INSTANCE.bindTaoBao(activity, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.community.CommunityUtils.toShareStudentAuth.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, String str) {
                    invoke(num.intValue(), str);
                    return Unit.INSTANCE;
                }

                public final void invoke(int i, @Nullable String str) {
                    if (i == 0) {
                        CommunityUtils.INSTANCE.oneKeyCertificate(result, activity);
                    }
                }
            });
        } else {
            oneKeyCertificate(result, activity);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.CommunityUtils$oneKeyCertificate$1 */
    /* JADX INFO: compiled from: CommunityUtils.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.CommunityUtils$oneKeyCertificate$1", m86453f = "CommunityUtils.kt", m86454i = {}, m86455l = {302}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ CertificationResult $certificationResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215771(FragmentActivity fragmentActivity, CertificationResult certificationResult, Continuation<? super C215771> continuation) {
            super(2, continuation);
            this.$activity = fragmentActivity;
            this.$certificationResult = certificationResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215771(this.$activity, this.$certificationResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CertificateResult certificateResult;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunityRepository communityRepository = CommunityRepository.INSTANCE;
                this.label = 1;
                obj = communityRepository.oneKeyCertificate(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful() && (certificateResult = (CertificateResult) baseResponse.getData()) != null && Intrinsics.areEqual(certificateResult.getSuccess(), Boxing.boxBoolean(true))) {
                ShareAuthInfoDialog shareAuthInfoDialog = new ShareAuthInfoDialog();
                final CertificationResult certificationResult = this.$certificationResult;
                shareAuthInfoDialog.setOnDismissListener(new Function2<Boolean, String, Unit>() { // from class: com.tmall.campus.community.CommunityUtils$oneKeyCertificate$1$1$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, String str) {
                        invoke(bool.booleanValue(), str);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z, @Nullable String str) {
                        String string;
                        String campusName;
                        if (!z || str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                            return;
                        }
                        int iRandom = RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(CommunityUtils.randomTips), Random.INSTANCE);
                        if (iRandom != 1) {
                            string = (String) CommunityUtils.randomTips.get(iRandom);
                        } else {
                            int i2 = R$string.share_student_auth_second_tip;
                            CertificationResult.CertificationCampus certificationInfo = certificationResult.getCertificationInfo();
                            if (certificationInfo == null || (campusName = certificationInfo.getCampusName()) == null) {
                                campusName = "";
                            }
                            string = Resource.getString(i2, campusName);
                        }
                        AsyncPublishHelper.INSTANCE.publishStudentAuthInfo(string, str);
                    }
                });
                FragmentManager supportFragmentManager = this.$activity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                shareAuthInfoDialog.show(supportFragmentManager, (String) null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void oneKeyCertificate(CertificationResult certificationResult, FragmentActivity activity) {
        CoroutineExtensionsKt.launch$default(activity, Dispatchers.getMain(), (CoroutineStart) null, new C215771(activity, certificationResult, null), 2, (Object) null);
    }
}
