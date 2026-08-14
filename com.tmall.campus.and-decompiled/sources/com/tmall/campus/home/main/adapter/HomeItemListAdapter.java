package com.tmall.campus.home.main.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.commodity.CommodityUtils;
import com.tmall.campus.home.commodity.adapter.CommodityFragmentAdapter;
import com.tmall.campus.home.commodity.p1491ui.CommodityModuleView;
import com.tmall.campus.home.commodity.p1491ui.CommodityRecyclerView;
import com.tmall.campus.home.main.HomeModuleType;
import com.tmall.campus.home.main.adapter.HomeItemListAdapter;
import com.tmall.campus.home.main.bean.FeedsChannelResourceCode;
import com.tmall.campus.home.main.bean.GrandPromotionInfo;
import com.tmall.campus.home.main.bean.HomeListItem;
import com.tmall.campus.home.main.bean.MemberBenefitsResourceCode;
import com.tmall.campus.home.main.bean.NewUserEqualityEntranceCode;
import com.tmall.campus.home.main.bean.NewUserEqualityEntranceCodeSecond;
import com.tmall.campus.home.main.mapper.HomeListItemMapper;
import com.tmall.campus.home.seckill.bean.SeckillAndBenefits;
import com.tmall.campus.home.seckill.p1493ui.NewMemberBenefitsView;
import com.tmall.campus.home.seckill.p1493ui.SeckillAndBenefitsView;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.home.store.associated.AssociateStoreModule;
import com.tmall.campus.home.store.associated.AssociatedStoreList;
import com.tmall.campus.home.store.garden.GardenStoreList;
import com.tmall.campus.home.store.garden.GardenStoreModule;
import com.tmall.campus.home.store.retail.StoreOperationModule;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1481ad.miaozhen.ViewExtensionsKt;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.p1499ui.QuickLinkSource;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.bean.BannerResourceCode;
import com.tmall.campus.p1499ui.bean.ImageBannerInfo;
import com.tmall.campus.p1499ui.bean.NormalBannerResourceCode;
import com.tmall.campus.p1499ui.bean.QuickLinkResourceCode;
import com.tmall.campus.p1499ui.bean.WaistCincherResourceCode;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.MainProductView;
import com.tmall.campus.p1499ui.widget.QuickLinkView;
import com.tmall.campus.p1499ui.widget.banner.Banner;
import com.tmall.campus.p1499ui.widget.banner.BannerAdapter;
import com.tmall.campus.p1499ui.widget.banner.NormalBannerAdapter;
import com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback;
import com.tmall.campus.p1499ui.widget.banner.OnPullRefreshColorCallback;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.campus.webview.event.StandardEventDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: HomeItemListAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0014vwxyz{|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001B\u001f\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bt\u0010uJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ#\u0010\u0011\u001a\u00020\u00032\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u000fJ1\u0010\u0014\u001a\u00020\u00032\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00032\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\u0004\b\u0016\u0010\u000fJ!\u0010\u0017\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u0017\u0010\u000fJ!\u0010\u0018\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u0018\u0010\u000fJ!\u0010\u0019\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u0019\u0010\u000fJ!\u0010\u001a\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u001a\u0010\u000fJ!\u0010\u001b\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u001b\u0010\u000fJ!\u0010\u001c\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u001c\u0010\u000fJ!\u0010\u001d\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u001d\u0010\u000fJ!\u0010\u001e\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u001e\u0010\u000fJ\u001b\u0010 \u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0013¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u00105R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010AR$\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010CR$\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010CR$\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010CR$\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010CR$\u0010H\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010CR$\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010CR$\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010CR\u001e\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010CR$\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010CR$\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010CR2\u0010P\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR$\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010CR\u001b\u0010X\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001b\u0010a\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010U\u001a\u0004\b_\u0010`R\u001b\u0010f\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010U\u001a\u0004\bd\u0010eR\u001b\u0010i\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010U\u001a\u0004\bh\u0010`R(\u0010k\u001a\b\u0018\u00010jR\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0014\u0010q\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bq\u0010ZR\u0014\u0010r\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010s¨\u0006\u0085\u0001"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "registerStoreOperationChange", "()V", "", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "data", "setData", "(Ljava/util/List;)V", "Lkotlin/Function1;", "", "listener", "setOnWaistBannerItemClick", "(Lkotlin/jvm/functions/Function1;)V", "setOnQuickLinkItemClick", "setOnJumpClickListener", "Lkotlin/Function3;", "", "setOnProductImgClickListener", "(Lkotlin/jvm/functions/Function3;)V", "setOnResourceBannerItemClick", "setOnMemberBenefitsItemClick", "setOnMemberBenefitsRootClick", "setOnPullRefreshColorChange", "setOnBgImgClickListener", "setOnSchoolToolsItemClick", "setOnRecommendCommodityClickListener", "setOnOperationCommodityClickListener", "setOnStoreOperateItemClick", "Lkotlin/Function0;", "setOnAllQuickLinkClick", "(Lkotlin/jvm/functions/Function0;)V", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "isDelay", "removeItemAt", "(IZ)V", "Lcom/tmall/campus/home/commodity/ui/CommodityRecyclerView;", "getChildRecyclerView", "()Lcom/tmall/campus/home/commodity/ui/CommodityRecyclerView;", "getCommodityHolderPosition", "()I", "getItemCount", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "", "Ljava/util/List;", "onWaistBannerItemClick", "Lkotlin/jvm/functions/Function1;", "onQuickLinkItemClick", "onMemberBenefitsItemClick", "onMemberBenefitsRootClick", "onSchoolToolsItemClick", "onOperationCommodityItemClick", "onRecommendCommodityItemClick", "onStoreOperateItemClick", "onAllQuickLinkClick", "Lkotlin/jvm/functions/Function0;", "onResourceBannerItemClick", "onPullRefreshColorChange", "onProductJumpClick", "onProductImgClick", "Lkotlin/jvm/functions/Function3;", "onBgImgClickListener", "Lcom/tmall/campus/ui/widget/banner/NormalBannerAdapter;", "normalAdapter$delegate", "Lkotlin/Lazy;", "getNormalAdapter", "()Lcom/tmall/campus/ui/widget/banner/NormalBannerAdapter;", "normalAdapter", "currentNormalBannerUrl", "Ljava/lang/String;", "currentNormalBannerColorIsEmpty", "Z", "Lcom/tmall/campus/ui/widget/banner/BannerAdapter;", "waistBannerAdapter$delegate", "getWaistBannerAdapter", "()Lcom/tmall/campus/ui/widget/banner/BannerAdapter;", "waistBannerAdapter", "Lcom/tmall/campus/home/main/adapter/ProductBannerAdapter;", "productBannerAdapter$delegate", "getProductBannerAdapter", "()Lcom/tmall/campus/home/main/adapter/ProductBannerAdapter;", "productBannerAdapter", "newUserGiftAdapter$delegate", "getNewUserGiftAdapter", "newUserGiftAdapter", "Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$CommodityModuleHolder;", "commodityModuleHolder", "Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$CommodityModuleHolder;", "getCommodityModuleHolder", "()Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$CommodityModuleHolder;", "setCommodityModuleHolder", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$CommodityModuleHolder;)V", "STORE_OPERATION_CHANGE_EVENT", "diamondPositionMargin", "I", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;Landroidx/fragment/app/FragmentManager;)V", "AssociateStoreHolder", "CommodityModuleHolder", "GardenStoreHolder", "GirdleAdHolder", "GrandPromotionHolder", "MemberBenefitsHolder", "NewUserEqualityHolder", "NewUserEqualitySecondHolder", "NoMoreFooterHolder", "NormalBannerHolder", "ProductBannerHolder", "QuickLinkHolder", "SeckillAndBenefitsHolder", "StoreOperateHolder", "WaistBannerHolder", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHomeItemListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeItemListAdapter.kt\ncom/tmall/campus/home/main/adapter/HomeItemListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,733:1\n1864#2,3:734\n*S KotlinDebug\n*F\n+ 1 HomeItemListAdapter.kt\ncom/tmall/campus/home/main/adapter/HomeItemListAdapter\n*L\n707#1:734,3\n*E\n"})
public final class HomeItemListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    @NotNull
    public final String STORE_OPERATION_CHANGE_EVENT;

    @Nullable
    public CommodityModuleHolder commodityModuleHolder;

    @NotNull
    public final Context context;
    public boolean currentNormalBannerColorIsEmpty;

    @Nullable
    public String currentNormalBannerUrl;

    @NotNull
    public List<HomeListItem> data;
    public final int diamondPositionMargin;

    @NotNull
    public final FragmentManager fragmentManager;

    @NotNull
    public final LifecycleOwner lifecycleOwner;

    /* JADX INFO: renamed from: newUserGiftAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy newUserGiftAdapter;

    /* JADX INFO: renamed from: normalAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy normalAdapter;

    @Nullable
    public Function0<Unit> onAllQuickLinkClick;

    @Nullable
    public Function1<? super String, Unit> onBgImgClickListener;

    @Nullable
    public Function1<? super String, Unit> onMemberBenefitsItemClick;

    @Nullable
    public Function1<? super String, Unit> onMemberBenefitsRootClick;

    @Nullable
    public Function1<? super String, Unit> onOperationCommodityItemClick;

    @Nullable
    public Function3<? super String, ? super String, ? super Integer, Unit> onProductImgClick;

    @Nullable
    public Function1<? super String, Unit> onProductJumpClick;

    @Nullable
    public Function1<? super String, Unit> onPullRefreshColorChange;

    @Nullable
    public Function1<? super String, Unit> onQuickLinkItemClick;

    @Nullable
    public Function1<? super String, Unit> onRecommendCommodityItemClick;

    @Nullable
    public Function1<? super String, Unit> onResourceBannerItemClick;

    @Nullable
    public Function1<? super String, Unit> onSchoolToolsItemClick;

    @Nullable
    public Function1<? super String, Unit> onStoreOperateItemClick;

    @Nullable
    public Function1<? super String, Unit> onWaistBannerItemClick;

    /* JADX INFO: renamed from: productBannerAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy productBannerAdapter;

    /* JADX INFO: renamed from: waistBannerAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy waistBannerAdapter;

    public HomeItemListAdapter(@NotNull Context context, @NotNull LifecycleOwner lifecycleOwner, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.context = context;
        this.lifecycleOwner = lifecycleOwner;
        this.fragmentManager = fragmentManager;
        this.data = new ArrayList();
        this.normalAdapter = LazyKt__LazyJVMKt.lazy(new Function0<NormalBannerAdapter>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$normalAdapter$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final NormalBannerAdapter invoke() {
                NormalBannerAdapter normalBannerAdapter = new NormalBannerAdapter();
                final HomeItemListAdapter homeItemListAdapter = this.this$0;
                normalBannerAdapter.setOnColorExtracted(new Function2<String, String, Unit>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$normalAdapter$2$1$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, String str2) {
                        invoke2(str, str2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String url, @NotNull String color) {
                        Function1 function1;
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(color, "color");
                        if (homeItemListAdapter.currentNormalBannerColorIsEmpty && Intrinsics.areEqual(homeItemListAdapter.currentNormalBannerUrl, url) && (function1 = homeItemListAdapter.onPullRefreshColorChange) != null) {
                            function1.invoke(color);
                        }
                    }
                });
                return normalBannerAdapter;
            }
        });
        this.waistBannerAdapter = LazyKt__LazyJVMKt.lazy(new Function0<BannerAdapter>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$waistBannerAdapter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BannerAdapter invoke() {
                return new BannerAdapter();
            }
        });
        this.productBannerAdapter = LazyKt__LazyJVMKt.lazy(new Function0<ProductBannerAdapter>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$productBannerAdapter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ProductBannerAdapter invoke() {
                return new ProductBannerAdapter();
            }
        });
        this.newUserGiftAdapter = LazyKt__LazyJVMKt.lazy(new Function0<BannerAdapter>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$newUserGiftAdapter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BannerAdapter invoke() {
                return new BannerAdapter();
            }
        });
        this.STORE_OPERATION_CHANGE_EVENT = "StorePromotionDataChange";
        this.diamondPositionMargin = (int) Resource.getDimens(R$dimen.dp_105);
        registerStoreOperationChange();
    }

    public final NormalBannerAdapter getNormalAdapter() {
        return (NormalBannerAdapter) this.normalAdapter.getValue();
    }

    public final BannerAdapter getWaistBannerAdapter() {
        return (BannerAdapter) this.waistBannerAdapter.getValue();
    }

    public final ProductBannerAdapter getProductBannerAdapter() {
        return (ProductBannerAdapter) this.productBannerAdapter.getValue();
    }

    public final BannerAdapter getNewUserGiftAdapter() {
        return (BannerAdapter) this.newUserGiftAdapter.getValue();
    }

    @Nullable
    public final CommodityModuleHolder getCommodityModuleHolder() {
        return this.commodityModuleHolder;
    }

    public final void setData(@NotNull List<HomeListItem> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        notifyDataSetChanged();
    }

    public final void setOnWaistBannerItemClick(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onWaistBannerItemClick = listener;
    }

    public final void setOnQuickLinkItemClick(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onQuickLinkItemClick = listener;
    }

    public final void setOnJumpClickListener(@Nullable Function1<? super String, Unit> listener) {
        this.onProductJumpClick = listener;
    }

    public final void setOnProductImgClickListener(@Nullable Function3<? super String, ? super String, ? super Integer, Unit> listener) {
        this.onProductImgClick = listener;
    }

    public final void setOnResourceBannerItemClick(@Nullable Function1<? super String, Unit> listener) {
        this.onResourceBannerItemClick = listener;
    }

    public final void setOnMemberBenefitsItemClick(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMemberBenefitsItemClick = listener;
    }

    public final void setOnMemberBenefitsRootClick(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMemberBenefitsRootClick = listener;
    }

    public final void setOnPullRefreshColorChange(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPullRefreshColorChange = listener;
    }

    public final void setOnBgImgClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onBgImgClickListener = listener;
    }

    public final void setOnSchoolToolsItemClick(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSchoolToolsItemClick = listener;
    }

    public final void setOnRecommendCommodityClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onOperationCommodityItemClick = listener;
    }

    public final void setOnOperationCommodityClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRecommendCommodityItemClick = listener;
    }

    public final void setOnStoreOperateItemClick(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onStoreOperateItemClick = listener;
    }

    public final void setOnAllQuickLinkClick(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onAllQuickLinkClick = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.data.get(position).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == HomeModuleType.TYPE_PRODUCT_BANNER.getType()) {
            View viewInflate = layoutInflaterFrom.inflate(R$layout.header_product_banner, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new ProductBannerHolder(this, viewInflate);
        }
        if (viewType == HomeModuleType.TYPE_NORMAL_BANNER.getType()) {
            View viewInflate2 = layoutInflaterFrom.inflate(R$layout.header_normal_banner, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new NormalBannerHolder(this, viewInflate2);
        }
        if (viewType == HomeModuleType.TYPE_MEMBER_BENEFITS.getType()) {
            View viewInflate3 = layoutInflaterFrom.inflate(R$layout.header_member_benefits, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
            return new MemberBenefitsHolder(this, viewInflate3);
        }
        if (viewType == HomeModuleType.TYPE_WAIST_BANNER.getType()) {
            View viewInflate4 = layoutInflaterFrom.inflate(R$layout.header_waist_banner, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate4, "inflate(...)");
            return new WaistBannerHolder(this, viewInflate4);
        }
        if (viewType == HomeModuleType.TYPE_STORE_OPERATE.getType()) {
            View viewInflate5 = layoutInflaterFrom.inflate(R$layout.header_store_promotion, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate5, "inflate(...)");
            return new StoreOperateHolder(this, viewInflate5);
        }
        if (viewType == HomeModuleType.TYPE_COMMODITY_MODULE.getType()) {
            View viewInflate6 = layoutInflaterFrom.inflate(R$layout.holder_commodity, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate6, "inflate(...)");
            CommodityModuleHolder commodityModuleHolder = new CommodityModuleHolder(this, viewInflate6);
            this.commodityModuleHolder = commodityModuleHolder;
            return commodityModuleHolder;
        }
        if (viewType == HomeModuleType.TYPE_GIRDLE_AD.getType()) {
            View viewInflate7 = layoutInflaterFrom.inflate(R$layout.holder_girdle_ad, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate7, "inflate(...)");
            return new GirdleAdHolder(this, viewInflate7);
        }
        if (viewType == HomeModuleType.TYPE_NEW_USER_EQUALITY_ENTRANCE.getType()) {
            View viewInflate8 = layoutInflaterFrom.inflate(R$layout.holder_new_user_equality, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate8, "inflate(...)");
            return new NewUserEqualityHolder(this, viewInflate8);
        }
        if (viewType == HomeModuleType.TYPE_SECKILL.getType()) {
            View viewInflate9 = layoutInflaterFrom.inflate(R$layout.holder_seckill_benefits, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate9, "inflate(...)");
            return new SeckillAndBenefitsHolder(this, viewInflate9);
        }
        if (viewType == HomeModuleType.TYPE_GRAND_PROMOTION.getType()) {
            View viewInflate10 = layoutInflaterFrom.inflate(R$layout.holder_grand_promotion, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate10, "inflate(...)");
            return new GrandPromotionHolder(this, viewInflate10);
        }
        if (viewType == HomeModuleType.TYPE_NEW_USER_EQUALITY_ENTRANCE_SECOND.getType()) {
            View viewInflate11 = layoutInflaterFrom.inflate(R$layout.holder_new_user_equality_second, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate11, "inflate(...)");
            return new NewUserEqualitySecondHolder(this, viewInflate11);
        }
        if (viewType == HomeModuleType.TYPE_GARDEN_STORE_LIST.getType()) {
            View viewInflate12 = layoutInflaterFrom.inflate(R$layout.holder_garden_store_list, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate12, "inflate(...)");
            return new GardenStoreHolder(this, viewInflate12);
        }
        if (viewType == HomeModuleType.TYPE_ASSOCIATED_STORE_LIST.getType()) {
            View viewInflate13 = layoutInflaterFrom.inflate(R$layout.holder_associate_store_list, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate13, "inflate(...)");
            return new AssociateStoreHolder(this, viewInflate13);
        }
        if (viewType == HomeModuleType.TYPE_NO_MORE_FOOTER.getType()) {
            View viewInflate14 = layoutInflaterFrom.inflate(R$layout.holder_no_more_footer, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate14, "inflate(...)");
            return new NoMoreFooterHolder(this, viewInflate14);
        }
        View viewInflate15 = LayoutInflater.from(parent.getContext()).inflate(R$layout.header_quick_link, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate15, "inflate(...)");
        return new QuickLinkHolder(this, viewInflate15);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof ProductBannerHolder) {
            ((ProductBannerHolder) viewHolder).bindProductBanner(this.data.get(position));
            return;
        }
        if (viewHolder instanceof NormalBannerHolder) {
            ((NormalBannerHolder) viewHolder).bindNormalBanner(this.data.get(position));
            return;
        }
        if (viewHolder instanceof MemberBenefitsHolder) {
            ((MemberBenefitsHolder) viewHolder).bindMemberBenefits(this.data.get(position));
            return;
        }
        if (viewHolder instanceof WaistBannerHolder) {
            ((WaistBannerHolder) viewHolder).bindWaistBanner(this.data.get(position));
            return;
        }
        if (viewHolder instanceof QuickLinkHolder) {
            ((QuickLinkHolder) viewHolder).bindQuickLinks(this.data.get(position));
            return;
        }
        if (viewHolder instanceof StoreOperateHolder) {
            ((StoreOperateHolder) viewHolder).bindStoreOperate(this.data.get(position));
            return;
        }
        if (viewHolder instanceof CommodityModuleHolder) {
            ((CommodityModuleHolder) viewHolder).bindCommodityModule();
            return;
        }
        if (viewHolder instanceof GirdleAdHolder) {
            ((GirdleAdHolder) viewHolder).bindGirdleAd(this.data.get(position), position);
            return;
        }
        if (viewHolder instanceof NewUserEqualityHolder) {
            ((NewUserEqualityHolder) viewHolder).bindNewUserGift(this.data.get(position));
            return;
        }
        if (viewHolder instanceof SeckillAndBenefitsHolder) {
            ((SeckillAndBenefitsHolder) viewHolder).bindSeckillBenefits(this.data.get(position));
            return;
        }
        if (viewHolder instanceof GrandPromotionHolder) {
            ((GrandPromotionHolder) viewHolder).bindActivityMainZone(this.data.get(position));
            return;
        }
        if (viewHolder instanceof NewUserEqualitySecondHolder) {
            ((NewUserEqualitySecondHolder) viewHolder).bindNewUserGift(this.data.get(position));
        } else if (viewHolder instanceof GardenStoreHolder) {
            ((GardenStoreHolder) viewHolder).bindGardenStore(this.data.get(position));
        } else if (viewHolder instanceof AssociateStoreHolder) {
            ((AssociateStoreHolder) viewHolder).bindAssociateStore(this.data.get(position));
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0011H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000f \f*\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$ProductBannerHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "isAutoLoop", "", "isProductBannerClick", "loopTime", "", "productBanner", "Lcom/tmall/campus/ui/widget/MainProductView;", "kotlin.jvm.PlatformType", "productBgBanner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Lcom/tmall/campus/ui/bean/BannerResourceCode$BannerInfo;", "bindProductBanner", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "resolveBannerConfig", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nHomeItemListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeItemListAdapter.kt\ncom/tmall/campus/home/main/adapter/HomeItemListAdapter$ProductBannerHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,733:1\n1#2:734\n*E\n"})
    public final class ProductBannerHolder extends RecyclerView.ViewHolder {
        public boolean isAutoLoop;
        public boolean isProductBannerClick;
        public int loopTime;
        public final MainProductView productBanner;
        public final Banner<BannerResourceCode.BannerInfo> productBgBanner;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductBannerHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.productBanner = (MainProductView) itemView.findViewById(R$id.view_product);
            Banner<BannerResourceCode.BannerInfo> banner = (Banner) itemView.findViewById(R$id.product_bg_banner);
            this.productBgBanner = banner;
            this.isAutoLoop = true;
            this.loopTime = 5000;
            resolveBannerConfig();
            homeItemListAdapter.getProductBannerAdapter().setOnItemClickListener(homeItemListAdapter.onBgImgClickListener);
            banner.addLifeCycleObserver(homeItemListAdapter.lifecycleOwner);
            banner.setOnBackgroundChangeListener(new OnBackgroundChangeCallback<BannerResourceCode.BannerInfo>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$ProductBannerHolder$2$1
                @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
                public void onPageScrolled(int realPosition, float positionOffset, int positionOffsetPixels) {
                }

                @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
                public void onPageSelected(int realPosition, @NotNull List<? extends BannerResourceCode.BannerInfo> pageResList) {
                    Intrinsics.checkNotNullParameter(pageResList, "pageResList");
                    if (this.this$0.isProductBannerClick) {
                        return;
                    }
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, "position", realPosition, false, false, 12, (Object) null);
                }

                @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
                public void onPageScrolledFinish() {
                    if (this.this$0.isProductBannerClick) {
                        this.this$0.isProductBannerClick = false;
                    }
                }
            });
        }

        public final void resolveBannerConfig() {
            try {
                JSONObject jSONObject = new JSONObject(ConfigUtils.readStringConfig("banner_brand", ""));
                this.isAutoLoop = jSONObject.getBoolean("carousel");
                String string = jSONObject.getString("carouselTime");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.loopTime = Integer.parseInt(string);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public final void bindProductBanner(@NotNull HomeListItem item) {
            List list;
            List<? extends BannerResourceCode.BannerInfo> listSubList;
            Intrinsics.checkNotNullParameter(item, "item");
            if ((item.getData() instanceof List) && (list = (List) item.getData()) != null && list.size() >= 4) {
                List list2 = (List) item.getData();
                if (list2 != null && (listSubList = list2.subList(0, 4)) != null) {
                    HomeItemListAdapter homeItemListAdapter = this.this$0;
                    Banner<BannerResourceCode.BannerInfo> banner = this.productBgBanner;
                    banner.setAdapter(homeItemListAdapter.getProductBannerAdapter());
                    banner.setData(listSubList);
                    banner.setAutoLoop(this.isAutoLoop);
                    banner.setLoopInterval(this.loopTime);
                    banner.removeIndicator();
                }
                MainProductView mainProductView = this.productBanner;
                List list3 = (List) item.getData();
                mainProductView.setProductList(list3 != null ? list3.subList(0, 4) : null);
                this.productBanner.setScrollToPositionObserver(this.this$0.lifecycleOwner);
                this.productBanner.setOnJumpClickListener(this.this$0.onProductJumpClick);
                this.productBanner.setOnProductImgClickListener(this.this$0.onProductImgClick);
                this.productBanner.setProductPositionChange(new Function1<Integer, Unit>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$ProductBannerHolder$bindProductBanner$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i) {
                        this.this$0.isProductBannerClick = true;
                        this.this$0.productBgBanner.setPosition(i);
                    }
                });
                this.productBanner.setOnItemClickListener();
            }
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$NormalBannerHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "lastReportedPosition", "", "normalBanner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Lcom/tmall/campus/ui/bean/NormalBannerResourceCode$NormalBannerInfo;", "bindNormalBanner", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class NormalBannerHolder extends RecyclerView.ViewHolder {
        public int lastReportedPosition;

        @NotNull
        public final Banner<NormalBannerResourceCode.NormalBannerInfo> normalBanner;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NormalBannerHolder(@NotNull final HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            View viewFindViewById = itemView.findViewById(R$id.normal_banner);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Banner<NormalBannerResourceCode.NormalBannerInfo> banner = (Banner) viewFindViewById;
            this.normalBanner = banner;
            this.lastReportedPosition = -1;
            homeItemListAdapter.getNormalAdapter().setOnItemClickListener(new Function1<NormalBannerResourceCode.NormalBannerInfo, Unit>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$NormalBannerHolder$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(NormalBannerResourceCode.NormalBannerInfo normalBannerInfo) {
                    invoke2(normalBannerInfo);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull NormalBannerResourceCode.NormalBannerInfo data) {
                    Function1 function1;
                    Intrinsics.checkNotNullParameter(data, "data");
                    String jSONString = JSON.toJSONString(data);
                    Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                    ViewExtensionsKt.reportMiaoZhenClick(3303, jSONString, data.getMiaozhenActivityId(), data.getMiaozhenSpid(), data.getMiaozhenStatistics());
                    String jumpUrl = data.getJumpUrl();
                    if (jumpUrl == null || (function1 = homeItemListAdapter.onResourceBannerItemClick) == null) {
                        return;
                    }
                    function1.invoke(jumpUrl);
                }
            });
            banner.addLifeCycleObserver(homeItemListAdapter.lifecycleOwner);
            banner.setOnPullRefreshColorChangeListener(new OnPullRefreshColorCallback<NormalBannerResourceCode.NormalBannerInfo>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$NormalBannerHolder$2$1
                @Override // com.tmall.campus.p1499ui.widget.banner.OnPullRefreshColorCallback
                public void onPageScrolled(int position, @NotNull List<? extends NormalBannerResourceCode.NormalBannerInfo> pageResList) {
                    Function1 function1;
                    Intrinsics.checkNotNullParameter(pageResList, "pageResList");
                    NormalBannerResourceCode.NormalBannerInfo normalBannerInfo = (NormalBannerResourceCode.NormalBannerInfo) CollectionsKt___CollectionsKt.getOrNull(pageResList, position);
                    if (normalBannerInfo == null) {
                        return;
                    }
                    String color = normalBannerInfo.getColor();
                    homeItemListAdapter.currentNormalBannerUrl = normalBannerInfo.getBackgroundUrl();
                    homeItemListAdapter.currentNormalBannerColorIsEmpty = color == null || StringsKt__StringsJVMKt.isBlank(color);
                    if (color == null || StringsKt__StringsJVMKt.isBlank(color)) {
                        String extractedColor = homeItemListAdapter.getNormalAdapter().getExtractedColor(normalBannerInfo.getBackgroundUrl());
                        if (extractedColor != null && (function1 = homeItemListAdapter.onPullRefreshColorChange) != null) {
                            function1.invoke(extractedColor);
                        }
                    } else {
                        Function1 function12 = homeItemListAdapter.onPullRefreshColorChange;
                        if (function12 != null) {
                            function12.invoke(color);
                        }
                    }
                    if (position != this.lastReportedPosition) {
                        this.lastReportedPosition = position;
                        NormalBannerResourceCode.NormalBannerInfo normalBannerInfo2 = pageResList.get(position);
                        String jSONString = JSON.toJSONString(normalBannerInfo2);
                        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                        ViewExtensionsKt.reportMiaoZhenExposure(3302, jSONString, normalBannerInfo2.getMiaozhenActivityId(), normalBannerInfo2.getMiaozhenSpid(), normalBannerInfo2.getMiaozhenStatistics());
                    }
                }
            });
        }

        public final void bindNormalBanner(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof List) {
                try {
                    List<? extends NormalBannerResourceCode.NormalBannerInfo> list = (List) item.getData();
                    if (list != null) {
                        this.normalBanner.setAdapter(this.this$0.getNormalAdapter());
                        this.normalBanner.setData(list);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$MemberBenefitsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "benefitsView", "Lcom/tmall/campus/home/seckill/ui/NewMemberBenefitsView;", "kotlin.jvm.PlatformType", "bindMemberBenefits", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nHomeItemListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeItemListAdapter.kt\ncom/tmall/campus/home/main/adapter/HomeItemListAdapter$MemberBenefitsHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,733:1\n1#2:734\n*E\n"})
    public final class MemberBenefitsHolder extends RecyclerView.ViewHolder {
        public final NewMemberBenefitsView benefitsView;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MemberBenefitsHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.benefitsView = (NewMemberBenefitsView) itemView.findViewById(R$id.view_benefits);
        }

        public final void bindMemberBenefits(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof MemberBenefitsResourceCode.MemberBenefitsList) {
                NewMemberBenefitsView newMemberBenefitsView = this.benefitsView;
                HomeItemListAdapter homeItemListAdapter = this.this$0;
                try {
                    newMemberBenefitsView.setOnRootViewClickListener(homeItemListAdapter.onMemberBenefitsRootClick);
                    newMemberBenefitsView.setOnItemClickListener(homeItemListAdapter.onMemberBenefitsItemClick);
                    Object data = item.getData();
                    if (data != null) {
                        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.tmall.campus.home.main.bean.MemberBenefitsResourceCode.MemberBenefitsList");
                        newMemberBenefitsView.setData((MemberBenefitsResourceCode.MemberBenefitsList) data, false);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\"\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007 \b*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$WaistBannerHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "banner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Lcom/tmall/campus/ui/bean/ImageBannerInfo;", "kotlin.jvm.PlatformType", "bindWaistBanner", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nHomeItemListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeItemListAdapter.kt\ncom/tmall/campus/home/main/adapter/HomeItemListAdapter$WaistBannerHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,733:1\n1#2:734\n*E\n"})
    public final class WaistBannerHolder extends RecyclerView.ViewHolder {
        public final Banner<ImageBannerInfo> banner;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WaistBannerHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            Banner<ImageBannerInfo> banner = (Banner) itemView.findViewById(R$id.waist_banner);
            this.banner = banner;
            homeItemListAdapter.getWaistBannerAdapter().setOnItemClickListener(homeItemListAdapter.onWaistBannerItemClick);
            banner.addLifeCycleObserver(homeItemListAdapter.lifecycleOwner);
        }

        public final void bindWaistBanner(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof List) {
                try {
                    Object data = item.getData();
                    List list = data instanceof List ? (List) data : null;
                    if (list != null) {
                        this.banner.setAdapter(this.this$0.getWaistBannerAdapter());
                        Boolean carousel = ((WaistCincherResourceCode.WaistCincherList) list.get(0)).getCarousel();
                        if (carousel != null) {
                            this.banner.setAutoLoop(carousel.booleanValue());
                        }
                        Integer carouselTime = ((WaistCincherResourceCode.WaistCincherList) list.get(0)).getCarouselTime();
                        if (carouselTime != null) {
                            this.banner.setLoopInterval(carouselTime.intValue());
                        }
                        List<ImageBannerInfo> data2 = ((WaistCincherResourceCode.WaistCincherList) list.get(0)).getData();
                        if (data2 != null) {
                            this.banner.setData(data2);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$QuickLinkHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "qlMain", "Lcom/tmall/campus/ui/widget/QuickLinkView;", "kotlin.jvm.PlatformType", "bindQuickLinks", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "setQuickLinkMarginTop", "view", "marginTop", "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class QuickLinkHolder extends RecyclerView.ViewHolder {
        public final QuickLinkView qlMain;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QuickLinkHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.qlMain = (QuickLinkView) itemView.findViewById(R$id.ql_header_main);
        }

        public final void bindQuickLinks(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof List) {
                try {
                    Object data = item.getData();
                    List<QuickLinkResourceCode.QuickLinkInfo> list = data instanceof List ? (List) data : null;
                    if (list != null) {
                        HomeItemListAdapter homeItemListAdapter = this.this$0;
                        QuickLinkView quickLinkView = this.qlMain;
                        QuickLinkSource quickLinkSource = QuickLinkSource.MAIN;
                        SchoolUtils schoolUtils = SchoolUtils.INSTANCE;
                        CampusInfo currentCampus = schoolUtils.getCurrentCampus();
                        String id = currentCampus != null ? currentCampus.getId() : null;
                        CampusInfo currentCampus2 = schoolUtils.getCurrentCampus();
                        quickLinkView.setQuickLinkList(list, quickLinkSource, id, currentCampus2 != null ? currentCampus2.getCampusName() : null);
                        this.qlMain.setOnItemClickListener(homeItemListAdapter.onQuickLinkItemClick);
                        this.qlMain.setOnSchoolToolsItemClickListener(homeItemListAdapter.onSchoolToolsItemClick);
                        this.qlMain.setOnAllQuickLinkClickListener(homeItemListAdapter.onAllQuickLinkClick);
                        if (new HomeListItemMapper().isBannerListNotExit(homeItemListAdapter.data)) {
                            QuickLinkView qlMain = this.qlMain;
                            Intrinsics.checkNotNullExpressionValue(qlMain, "qlMain");
                            setQuickLinkMarginTop(qlMain, homeItemListAdapter.diamondPositionMargin);
                        } else {
                            QuickLinkView qlMain2 = this.qlMain;
                            Intrinsics.checkNotNullExpressionValue(qlMain2, "qlMain");
                            setQuickLinkMarginTop(qlMain2, 0);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public final void setQuickLinkMarginTop(QuickLinkView view, int marginTop) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = marginTop;
            view.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$StoreOperateHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "viewStore", "Lcom/tmall/campus/home/store/retail/StoreOperationModule;", "kotlin.jvm.PlatformType", "bindStoreOperate", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class StoreOperateHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ HomeItemListAdapter this$0;
        public final StoreOperationModule viewStore;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreOperateHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.viewStore = (StoreOperationModule) itemView.findViewById(R$id.view_store);
        }

        public final void bindStoreOperate(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            try {
                Object data = item.getData();
                StoreOperateResourceCode.StorePromotion storePromotion = data instanceof StoreOperateResourceCode.StorePromotion ? (StoreOperateResourceCode.StorePromotion) data : null;
                if (storePromotion != null) {
                    this.viewStore.setData(storePromotion);
                }
                this.viewStore.addLifeCycleOwner(this.this$0.lifecycleOwner);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\f\u001a\u00020\tR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$CommodityModuleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "commodityModuleView", "Lcom/tmall/campus/home/commodity/ui/CommodityModuleView;", "kotlin.jvm.PlatformType", "bindCommodityModule", "", "getChildRecyclerView", "Lcom/tmall/campus/home/commodity/ui/CommodityRecyclerView;", "reLayoutCommodityView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class CommodityModuleHolder extends RecyclerView.ViewHolder {
        public final CommodityModuleView commodityModuleView;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CommodityModuleHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.commodityModuleView = (CommodityModuleView) itemView.findViewById(R$id.cmv_commodity);
        }

        public final void bindCommodityModule() {
            List<FeedsChannelResourceCode.FeedsChannel> listResolveFeedsChannel = CommodityUtils.INSTANCE.resolveFeedsChannel();
            FragmentManager fragmentManager = this.this$0.fragmentManager;
            Lifecycle lifecycle = this.this$0.lifecycleOwner.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
            CommodityFragmentAdapter commodityFragmentAdapter = new CommodityFragmentAdapter(fragmentManager, lifecycle);
            commodityFragmentAdapter.setTabList(listResolveFeedsChannel);
            this.commodityModuleView.setTabList(listResolveFeedsChannel);
            this.commodityModuleView.setSearchUrl((String) KVPreferences.INSTANCE.get("commodity_search_url", ""));
            this.commodityModuleView.setFragmentAdapter(commodityFragmentAdapter);
        }

        public final void reLayoutCommodityView() {
            this.commodityModuleView.reLayout();
        }

        @Nullable
        public final CommodityRecyclerView getChildRecyclerView() {
            return this.commodityModuleView.getChildRecyclerView();
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$GirdleAdHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "debounceDelay", "", "flAdContainer", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "lastAdTime", "bindGirdleAd", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "position", "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class GirdleAdHolder extends RecyclerView.ViewHolder {
        public final long debounceDelay;
        public final FrameLayout flAdContainer;
        public long lastAdTime;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GirdleAdHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.flAdContainer = (FrameLayout) itemView.findViewById(R$id.fl_ad_container);
            this.debounceDelay = C3774b.f5560a;
        }

        public final void bindGirdleAd(@NotNull HomeListItem item, final int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof String) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (jUptimeMillis - this.lastAdTime < this.debounceDelay) {
                    return;
                }
                try {
                    Object data = item.getData();
                    if ((data instanceof String ? (String) data : null) != null) {
                        final HomeItemListAdapter homeItemListAdapter = this.this$0;
                        Context context = homeItemListAdapter.context;
                        FrameLayout flAdContainer = this.flAdContainer;
                        Intrinsics.checkNotNullExpressionValue(flAdContainer, "flAdContainer");
                        CampusAd.showMixAd(context, flAdContainer, AdNode.GIRDLE.getNode(), AdConfigNode.INDEX_GIRDLE.getProgramNode(), new Function1<Boolean, Unit>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$GirdleAdHolder$bindGirdleAd$1$1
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
                                    ProgramConfigUtils.handleCloseStatus$default(AdConfigNode.INDEX_GIRDLE.getProgramNode(), null, 2, null);
                                }
                                homeItemListAdapter.removeItemAt(position, z);
                            }
                        });
                        this.lastAdTime = jUptimeMillis;
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.adapter.HomeItemListAdapter$removeItemAt$1 */
    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.adapter.HomeItemListAdapter$removeItemAt$1", m86453f = "HomeItemListAdapter.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isDelay;
        final /* synthetic */ int $position;
        int label;
        final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222741(boolean z, int i, HomeItemListAdapter homeItemListAdapter, Continuation<? super C222741> continuation) {
            super(2, continuation);
            this.$isDelay = z;
            this.$position = i;
            this.this$0 = homeItemListAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222741(this.$isDelay, this.$position, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$isDelay) {
                    this.label = 1;
                    if (DelayKt.delay(C3774b.f5560a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            int i2 = this.$position;
            if (i2 >= 0 && i2 < this.this$0.data.size()) {
                this.this$0.data.remove(this.$position);
                this.this$0.notifyItemRemoved(this.$position);
            }
            return Unit.INSTANCE;
        }
    }

    public final void removeItemAt(int position, boolean isDelay) {
        try {
            CoroutineExtensionsKt.launch$default(this.context, Dispatchers.getMain(), (CoroutineStart) null, new C222741(isDelay, position, this, null), 2, (Object) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\"\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007 \b*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$NewUserEqualityHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "newUserGiftBanner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Lcom/tmall/campus/ui/bean/ImageBannerInfo;", "kotlin.jvm.PlatformType", "bindNewUserGift", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nHomeItemListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeItemListAdapter.kt\ncom/tmall/campus/home/main/adapter/HomeItemListAdapter$NewUserEqualityHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,733:1\n1#2:734\n*E\n"})
    public final class NewUserEqualityHolder extends RecyclerView.ViewHolder {
        public final Banner<ImageBannerInfo> newUserGiftBanner;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewUserEqualityHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            Banner<ImageBannerInfo> banner = (Banner) itemView.findViewById(R$id.new_user_banner);
            this.newUserGiftBanner = banner;
            homeItemListAdapter.getNewUserGiftAdapter().setOnItemClickListener(homeItemListAdapter.onWaistBannerItemClick);
            banner.addLifeCycleObserver(homeItemListAdapter.lifecycleOwner);
        }

        public final void bindNewUserGift(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof NewUserEqualityEntranceCode.NewUserEqualityEntrance) {
                try {
                    Object data = item.getData();
                    NewUserEqualityEntranceCode.NewUserEqualityEntrance newUserEqualityEntrance = data instanceof NewUserEqualityEntranceCode.NewUserEqualityEntrance ? (NewUserEqualityEntranceCode.NewUserEqualityEntrance) data : null;
                    if (newUserEqualityEntrance != null) {
                        this.newUserGiftBanner.setAdapter(this.this$0.getNewUserGiftAdapter());
                        String carousel = newUserEqualityEntrance.getCarousel();
                        if (carousel != null) {
                            Banner<ImageBannerInfo> banner = this.newUserGiftBanner;
                            Boolean booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(carousel);
                            banner.setAutoLoop(booleanStrictOrNull != null ? booleanStrictOrNull.booleanValue() : false);
                        }
                        String carouselTime = newUserEqualityEntrance.getCarouselTime();
                        if (carouselTime != null) {
                            Banner<ImageBannerInfo> banner2 = this.newUserGiftBanner;
                            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(carouselTime);
                            banner2.setLoopInterval(intOrNull != null ? intOrNull.intValue() : 0);
                        }
                        List<ImageBannerInfo> data2 = newUserEqualityEntrance.getData();
                        if (data2 != null) {
                            this.newUserGiftBanner.setData(data2);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$NewUserEqualitySecondHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "ivNew", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "bindNewUserGift", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class NewUserEqualitySecondHolder extends RecyclerView.ViewHolder {
        public final ImageView ivNew;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewUserEqualitySecondHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.ivNew = (ImageView) itemView.findViewById(R$id.iv_new);
        }

        public final void bindNewUserGift(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof NewUserEqualityEntranceCodeSecond.Data) {
                try {
                    Object data = item.getData();
                    final NewUserEqualityEntranceCodeSecond.Data data2 = data instanceof NewUserEqualityEntranceCodeSecond.Data ? (NewUserEqualityEntranceCodeSecond.Data) data : null;
                    if (data2 != null) {
                        final HomeItemListAdapter homeItemListAdapter = this.this$0;
                        String imgUrl = data2.getImgUrl();
                        if (imgUrl != null && !StringsKt__StringsJVMKt.isBlank(imgUrl)) {
                            ImageView ivNew = this.ivNew;
                            Intrinsics.checkNotNullExpressionValue(ivNew, "ivNew");
                            ImageViewExtensionsKt.load(ivNew, imgUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                        }
                        ImageView ivNew2 = this.ivNew;
                        Intrinsics.checkNotNullExpressionValue(ivNew2, "ivNew");
                        com.tmall.campus.p1499ui.ViewExtensionsKt.setOnThrottleClickListener(ivNew2, new Function0<Unit>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$NewUserEqualitySecondHolder$bindNewUserGift$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                String jumpUrl;
                                Logger.viewClick$default(Logger.INSTANCE, "page_gift", BlockEnum.NEWMAN_GIFT.getBlock(), null, 4, null);
                                Function1 function1 = homeItemListAdapter.onResourceBannerItemClick;
                                if (function1 == null || (jumpUrl = data2.getJumpUrl()) == null) {
                                    return;
                                }
                                function1.invoke(jumpUrl);
                            }
                        });
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$SeckillAndBenefitsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "seckillAndBenefitsView", "Lcom/tmall/campus/home/seckill/ui/SeckillAndBenefitsView;", "kotlin.jvm.PlatformType", "bindSeckillBenefits", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class SeckillAndBenefitsHolder extends RecyclerView.ViewHolder {
        public final SeckillAndBenefitsView seckillAndBenefitsView;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SeckillAndBenefitsHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.seckillAndBenefitsView = (SeckillAndBenefitsView) itemView.findViewById(R$id.view_seckill_benefits);
        }

        public final void bindSeckillBenefits(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof SeckillAndBenefits) {
                try {
                    Object data = item.getData();
                    SeckillAndBenefits seckillAndBenefits = data instanceof SeckillAndBenefits ? (SeckillAndBenefits) data : null;
                    if (seckillAndBenefits != null) {
                        HomeItemListAdapter homeItemListAdapter = this.this$0;
                        SeckillAndBenefitsView seckillAndBenefitsView = this.seckillAndBenefitsView;
                        seckillAndBenefitsView.addLifeCycleObserver(homeItemListAdapter.lifecycleOwner);
                        seckillAndBenefitsView.setOnNewMbClickListener(homeItemListAdapter.onMemberBenefitsRootClick);
                        seckillAndBenefitsView.setOnNewMbItemClickListener(homeItemListAdapter.onMemberBenefitsItemClick);
                        seckillAndBenefitsView.setData(seckillAndBenefits);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$GrandPromotionHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "ivMain", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "ivSub", "bindActivityMainZone", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "handleAreaClick", "url", "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class GrandPromotionHolder extends RecyclerView.ViewHolder {
        public final ImageView ivMain;
        public final ImageView ivSub;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GrandPromotionHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.ivMain = (ImageView) itemView.findViewById(R$id.iv_main);
            this.ivSub = (ImageView) itemView.findViewById(R$id.iv_sub);
        }

        public final void handleAreaClick(String url) {
            Function1 function1 = this.this$0.onResourceBannerItemClick;
            if (function1 != null) {
                function1.invoke(url);
            }
        }

        @SuppressLint({"ClickableViewAccessibility"})
        public final void bindActivityMainZone(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof GrandPromotionInfo.GrandPromotion) {
                try {
                    Object data = item.getData();
                    final GrandPromotionInfo.GrandPromotion grandPromotion = data instanceof GrandPromotionInfo.GrandPromotion ? (GrandPromotionInfo.GrandPromotion) data : null;
                    if (grandPromotion != null) {
                        GrandPromotionInfo.MainArea mainArea = grandPromotion.getMainArea();
                        String picUrl = mainArea != null ? mainArea.getPicUrl() : null;
                        if (picUrl != null && !StringsKt__StringsJVMKt.isBlank(picUrl)) {
                            ImageView ivMain = this.ivMain;
                            Intrinsics.checkNotNullExpressionValue(ivMain, "ivMain");
                            ImageViewExtensionsKt.load(ivMain, picUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                        }
                        this.ivMain.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$GrandPromotionHolder$$ExternalSyntheticLambda0
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                return HomeItemListAdapter.GrandPromotionHolder.bindActivityMainZone$lambda$1$lambda$0(this.f$0, grandPromotion, view, motionEvent);
                            }
                        });
                        GrandPromotionInfo.SubArea subArea = grandPromotion.getSubArea();
                        String picUrl2 = subArea != null ? subArea.getPicUrl() : null;
                        if (picUrl2 != null && !StringsKt__StringsJVMKt.isBlank(picUrl2)) {
                            ImageView ivSub = this.ivSub;
                            Intrinsics.checkNotNullExpressionValue(ivSub, "ivSub");
                            ImageViewExtensionsKt.load(ivSub, picUrl2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                            ImageView ivSub2 = this.ivSub;
                            Intrinsics.checkNotNullExpressionValue(ivSub2, "ivSub");
                            com.tmall.campus.p1499ui.ViewExtensionsKt.visible(ivSub2);
                        } else {
                            ImageView ivSub3 = this.ivSub;
                            Intrinsics.checkNotNullExpressionValue(ivSub3, "ivSub");
                            com.tmall.campus.p1499ui.ViewExtensionsKt.gone(ivSub3);
                        }
                        ImageView ivSub4 = this.ivSub;
                        Intrinsics.checkNotNullExpressionValue(ivSub4, "ivSub");
                        com.tmall.campus.p1499ui.ViewExtensionsKt.setOnThrottleClickListener(ivSub4, new Function0<Unit>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter$GrandPromotionHolder$bindActivityMainZone$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                String linkUrl;
                                Logger logger = Logger.INSTANCE;
                                BlockEnum blockEnum = BlockEnum.PAGE_MARKETING_ACTIVITIES;
                                logger.viewClick(blockEnum.getBlock(), blockEnum.getBlock(), TuplesKt.m86450to("tmindex", "3"));
                                HomeItemListAdapter.GrandPromotionHolder grandPromotionHolder = this.this$0;
                                GrandPromotionInfo.SubArea subArea2 = grandPromotion.getSubArea();
                                if (subArea2 == null || (linkUrl = subArea2.getLinkUrl()) == null) {
                                    return;
                                }
                                grandPromotionHolder.handleAreaClick(linkUrl);
                            }
                        });
                    }
                } catch (Exception unused) {
                }
            }
        }

        public static final boolean bindActivityMainZone$lambda$1$lambda$0(GrandPromotionHolder this$0, GrandPromotionInfo.GrandPromotion it, View view, MotionEvent motionEvent) {
            String rightLinkUrl;
            String midLinkUrl;
            String leftLinkUrl;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(it, "$it");
            if (motionEvent.getAction() == 1) {
                int width = view.getWidth();
                float x = motionEvent.getX();
                float f = width;
                float f2 = (75.0f * f) / 350.0f;
                float f3 = (f * 275.0f) / 350.0f;
                if (x < f2) {
                    GrandPromotionInfo.MainArea mainArea = it.getMainArea();
                    if (mainArea == null || (leftLinkUrl = mainArea.getLeftLinkUrl()) == null) {
                        return false;
                    }
                    this$0.handleAreaClick(leftLinkUrl);
                    Logger logger = Logger.INSTANCE;
                    BlockEnum blockEnum = BlockEnum.PAGE_MARKETING_ACTIVITIES;
                    logger.viewClick(blockEnum.getBlock(), blockEnum.getBlock(), TuplesKt.m86450to("tmindex", "0"));
                } else if (x < f3) {
                    GrandPromotionInfo.MainArea mainArea2 = it.getMainArea();
                    if (mainArea2 == null || (midLinkUrl = mainArea2.getMidLinkUrl()) == null) {
                        return false;
                    }
                    this$0.handleAreaClick(midLinkUrl);
                    Logger logger2 = Logger.INSTANCE;
                    BlockEnum blockEnum2 = BlockEnum.PAGE_MARKETING_ACTIVITIES;
                    logger2.viewClick(blockEnum2.getBlock(), blockEnum2.getBlock(), TuplesKt.m86450to("tmindex", "1"));
                } else {
                    GrandPromotionInfo.MainArea mainArea3 = it.getMainArea();
                    if (mainArea3 == null || (rightLinkUrl = mainArea3.getRightLinkUrl()) == null) {
                        return false;
                    }
                    this$0.handleAreaClick(rightLinkUrl);
                    Logger logger3 = Logger.INSTANCE;
                    BlockEnum blockEnum3 = BlockEnum.PAGE_MARKETING_ACTIVITIES;
                    logger3.viewClick(blockEnum3.getBlock(), blockEnum3.getBlock(), TuplesKt.m86450to("tmindex", "2"));
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$GardenStoreHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "gardenStoreModule", "Lcom/tmall/campus/home/store/garden/GardenStoreModule;", "kotlin.jvm.PlatformType", "bindGardenStore", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class GardenStoreHolder extends RecyclerView.ViewHolder {
        public final GardenStoreModule gardenStoreModule;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GardenStoreHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.gardenStoreModule = (GardenStoreModule) itemView.findViewById(R$id.gardenStoreModule);
        }

        public final void bindGardenStore(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof GardenStoreList.GardenStore) {
                try {
                    Object data = item.getData();
                    GardenStoreList.GardenStore gardenStore = data instanceof GardenStoreList.GardenStore ? (GardenStoreList.GardenStore) data : null;
                    if (gardenStore != null) {
                        this.gardenStoreModule.setData(gardenStore);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$AssociateStoreHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "associateStoreModule", "Lcom/tmall/campus/home/store/associated/AssociateStoreModule;", "kotlin.jvm.PlatformType", "bindAssociateStore", "", "item", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class AssociateStoreHolder extends RecyclerView.ViewHolder {
        public final AssociateStoreModule associateStoreModule;
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssociateStoreHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
            this.associateStoreModule = (AssociateStoreModule) itemView.findViewById(R$id.associateStoreModule);
        }

        public final void bindAssociateStore(@NotNull HomeListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof AssociatedStoreList.AssociatedStore) {
                try {
                    Object data = item.getData();
                    AssociatedStoreList.AssociatedStore associatedStore = data instanceof AssociatedStoreList.AssociatedStore ? (AssociatedStoreList.AssociatedStore) data : null;
                    if (associatedStore != null) {
                        this.associateStoreModule.setData(associatedStore);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: HomeItemListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter$NoMoreFooterHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;Landroid/view/View;)V", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class NoMoreFooterHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ HomeItemListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoMoreFooterHolder(@NotNull HomeItemListAdapter homeItemListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = homeItemListAdapter;
        }
    }

    @Nullable
    public final CommodityRecyclerView getChildRecyclerView() {
        CommodityModuleHolder commodityModuleHolder = this.commodityModuleHolder;
        if (commodityModuleHolder != null) {
            return commodityModuleHolder.getChildRecyclerView();
        }
        return null;
    }

    public final int getCommodityHolderPosition() {
        int i = -1;
        int i2 = 0;
        for (Object obj : this.data) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((HomeListItem) obj).getType() == HomeModuleType.TYPE_COMMODITY_MODULE.getType()) {
                i = i2;
            }
            i2 = i3;
        }
        return i;
    }

    public final void registerStoreOperationChange() {
        StandardEventDispatcher.INSTANCE.registerEventListener(this.STORE_OPERATION_CHANGE_EVENT, new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.adapter.HomeItemListAdapter.registerStoreOperationChange.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                try {
                    StoreOperateResourceCode.StorePromotion storePromotion = (StoreOperateResourceCode.StorePromotion) JSON.parseObject(str, StoreOperateResourceCode.StorePromotion.class);
                    Iterator it = HomeItemListAdapter.this.data.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        } else if (((HomeListItem) it.next()).getType() == HomeModuleType.TYPE_STORE_OPERATE.getType()) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i == -1) {
                        return;
                    }
                    HomeItemListAdapter.this.data.set(i, new HomeListItem(HomeModuleType.TYPE_STORE_OPERATE.getType(), storePromotion));
                    HomeItemListAdapter.this.notifyItemChanged(i);
                } catch (Exception e) {
                    Log.d("HomeItemListAdapter", "registerStoreOperationChange: " + e.getMessage());
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}
