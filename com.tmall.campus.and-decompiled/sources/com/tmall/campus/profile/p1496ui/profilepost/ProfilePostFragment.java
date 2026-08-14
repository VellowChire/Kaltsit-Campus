package com.tmall.campus.profile.p1496ui.profilepost;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.Messager;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.bean.DownloadInfo;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.bean.VideoReleaseEvent;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.CenterLineType;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.enums.PostOperate;
import com.tmall.campus.p1499ui.event.DownloadEvent;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.AttentionEvent;
import com.tmall.campus.p1499ui.widget.community.CommentPostEvent;
import com.tmall.campus.p1499ui.widget.community.DeletePostEvent;
import com.tmall.campus.p1499ui.widget.community.ICommunityProvider;
import com.tmall.campus.p1499ui.widget.community.LikePostEvent;
import com.tmall.campus.p1499ui.widget.community.VoteEvent;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.SendFlowerDialog;
import com.tmall.campus.profile.R$drawable;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.bean.ProfilePostInfo;
import com.tmall.campus.profile.enums.ProfileTabType;
import com.tmall.campus.profile.p1496ui.widget.EmptyProfilePostView;
import com.tmall.campus.profile.p1496ui.widget.ProfileFragmentStateView;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.common.community.InputCommentDialog;
import com.tmall.common.community.VideoAutoPlayManager;
import com.tmall.common.community.mention.MentionManager;
import com.tmall.common.community.mention.MentionUserInfo;
import com.tmall.common.community.mention.p1503ui.MentionUserDialog;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfilePostFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u008e\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0006\u008e\u0001\u008f\u0001\u0090\u0001B\b¢\u0006\u0005\b\u008d\u0001\u0010\u0006J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b!\u0010\u001fJ!\u0010$\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b'\u0010\u000fJ\u0017\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\b\b\u0002\u0010,\u001a\u00020\"H\u0002¢\u0006\u0004\b-\u0010.J7\u00102\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00182\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0004H\u0002¢\u0006\u0004\b4\u0010\u0006J\u001f\u00106\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u0018H\u0002¢\u0006\u0004\b6\u0010\u001fJ'\u00109\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u0018H\u0002¢\u0006\u0004\b9\u0010:J)\u0010>\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00182\u0006\u0010;\u001a\u00020\u00182\b\u0010=\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\b>\u0010?J!\u0010C\u001a\u00020\u00042\u0006\u0010A\u001a\u00020@2\b\u0010B\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\bC\u0010DJ!\u0010E\u001a\u00020\u00042\u0006\u0010A\u001a\u00020@2\b\u0010B\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\bE\u0010DJ\u000f\u0010F\u001a\u00020\u0018H\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020<H\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bJ\u0010\u0006J\u0017\u0010M\u001a\u00020\u00042\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00042\b\u0010P\u001a\u0004\u0018\u00010O¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u00042\b\u0010P\u001a\u0004\u0018\u00010S¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0004H\u0016¢\u0006\u0004\bV\u0010\u0006J\u0018\u0010X\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\"H\u0096@¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0004H\u0016¢\u0006\u0004\bZ\u0010\u0006J\u000f\u0010[\u001a\u00020\u0004H\u0016¢\u0006\u0004\b[\u0010\u0006J\u0011\u0010\\\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\\\u0010GJ\u001f\u0010]\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u0018H\u0016¢\u0006\u0004\b]\u0010\u001fJ\r\u0010^\u001a\u00020\u0004¢\u0006\u0004\b^\u0010\u0006J\u000f\u0010_\u001a\u00020\u0004H\u0016¢\u0006\u0004\b_\u0010\u0006J\u000f\u0010`\u001a\u00020\u0004H\u0016¢\u0006\u0004\b`\u0010\u0006R\u0018\u0010a\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010c\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010f\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010o\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u001b\u0010v\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR#\u0010|\u001a\n x*\u0004\u0018\u00010w0w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010s\u001a\u0004\bz\u0010{R\u001f\u0010\u0081\u0001\u001a\u0004\u0018\u00010}8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b~\u0010s\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001f\u0010\u0082\u0001\u001a\n x*\u0004\u0018\u00010\u00180\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010\u0084\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0083\u0001R \u0010\u008b\u0001\u001a\u00030\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0088\u0001\u0010s\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0017\u0010\u008c\u0001\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0085\u0001¨\u0006\u0091\u0001"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "", "checkAndPlayVisibleVideo", "()V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "initRecyclerView", "(Landroid/content/Context;)V", "initAdapter", "Lcom/tmall/campus/ui/bean/PostInfo;", "postInfo", "doChat", "(Lcom/tmall/campus/ui/bean/PostInfo;)V", "Lcom/tmall/campus/ui/enums/PostOperate;", "operate", "", "postId", "showPublicOrDeleteDialog", "(Lcom/tmall/campus/ui/enums/PostOperate;Ljava/lang/Long;)V", "doPublicOrDelete", "(Lcom/tmall/campus/ui/enums/PostOperate;J)V", "", ContentProviderManager.PROVIDER_URI, "navigate", "(Landroid/content/Context;Ljava/lang/String;)V", "id", "havanaId", "sendFlower", "(Ljava/lang/String;Ljava/lang/String;)V", "userId", "reportUserPost", "", "isPraise", "praisePost", "(Ljava/lang/Long;Z)V", "data", "commentPost", "Lcom/tmall/common/community/InputCommentDialog;", MUSConstants.ARIA_ROLE_DIALOG, "setupMention", "(Lcom/tmall/common/community/InputCommentDialog;)V", "fromAtInput", "showMentionDialog", "(Lcom/tmall/common/community/InputCommentDialog;Z)V", "content", "voiceFilePath", "mentionList", "commentOnPost", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "registerDataChange", "followStatus", "makeAttention", "voteId", "voteOptionId", "makeVote", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "status", "", "progress", "makeDownLoadView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Lcom/tmall/campus/profile/bean/ProfilePostInfo;", "profilePostInfo", "message", "updateView", "(Lcom/tmall/campus/profile/bean/ProfilePostInfo;Ljava/lang/String;)V", "updateAdapterData", "getOwnerKey", "()Ljava/lang/String;", "getFragmentLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "Landroid/view/View;", "contentView", "initView", "(Landroid/view/View;)V", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnPostCountChangeListener;", "listener", "setOnPostCountChangeListener", "(Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnPostCountChangeListener;)V", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnDataUpdateListener;", "setOnDataUpdateListener", "(Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnDataUpdateListener;)V", "startWork", "force", "refresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onLoad", "onFailRetry", "getPageName", "updateFollowView", "resetAndRefresh", MessageID.onDestroy, MessageID.onPause, "onPostCountChangeListener", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnPostCountChangeListener;", "onDataUpdateListener", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnDataUpdateListener;", "Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", "locationInfo", "Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", "Landroidx/recyclerview/widget/RecyclerView;", "rvProfile", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostAdapter;", "profilePostAdapter", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostAdapter;", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostViewModel;", "profilePostViewModel$delegate", "Lkotlin/Lazy;", "getProfilePostViewModel", "()Lcom/tmall/campus/profile/ui/profilepost/ProfilePostViewModel;", "profilePostViewModel", "Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "kotlin.jvm.PlatformType", "postProvider$delegate", "getPostProvider", "()Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "postProvider", "Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator", "source", "Ljava/lang/String;", "postCount", "I", "homepageHavanaId", "Lcom/tmall/common/community/VideoAutoPlayManager;", "videoAutoPlayManager$delegate", "getVideoAutoPlayManager", "()Lcom/tmall/common/community/VideoAutoPlayManager;", "videoAutoPlayManager", "margin44", "<init>", "Companion", "OnDataUpdateListener", "OnPostCountChangeListener", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nProfilePostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostFragment.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostFragment\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,683:1\n29#2:684\n1559#3:685\n1590#3,3:686\n1593#3:690\n1559#3:691\n1590#3,3:692\n1855#3,2:695\n1593#3:697\n1#4:689\n*S KotlinDebug\n*F\n+ 1 ProfilePostFragment.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostFragment\n*L\n299#1:684\n509#1:685\n509#1:686,3\n509#1:690\n520#1:691\n520#1:692,3\n524#1:695,2\n520#1:697\n*E\n"})
public class ProfilePostFragment extends BaseFragment implements TrailingLoadStateAdapter.OnTrailingListener, AttentionCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;

    @Nullable
    public String homepageHavanaId;

    @Nullable
    public ProfilePostInfo.ProfileLocationInfo locationInfo;

    @Nullable
    public OnDataUpdateListener onDataUpdateListener;

    @Nullable
    public OnPostCountChangeListener onPostCountChangeListener;
    public int postCount;
    public ProfilePostAdapter profilePostAdapter;
    public RecyclerView rvProfile;

    /* JADX INFO: renamed from: profilePostViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy profilePostViewModel = LazyKt__LazyJVMKt.lazy(new Function0<ProfilePostViewModel>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$profilePostViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ProfilePostViewModel invoke() {
            return (ProfilePostViewModel) new ViewModelProvider(this.this$0).get(ProfilePostViewModel.class);
        }
    });

    /* JADX INFO: renamed from: postProvider$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy postProvider = LazyKt__LazyJVMKt.lazy(new Function0<ICommunityProvider>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$postProvider$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ICommunityProvider invoke() {
            return (ICommunityProvider) DRouter.build(ICommunityProvider.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });
    public final String source = getClass().getSimpleName();

    /* JADX INFO: renamed from: videoAutoPlayManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy videoAutoPlayManager = LazyKt__LazyJVMKt.lazy(new Function0<VideoAutoPlayManager>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$videoAutoPlayManager$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VideoAutoPlayManager invoke() {
            return new VideoAutoPlayManager();
        }
    });
    public final int margin44 = (int) Resource.getDimens(R$dimen.dp_44);

    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnDataUpdateListener;", "", "onDataUpdated", "", "profilePostInfo", "Lcom/tmall/campus/profile/bean/ProfilePostInfo;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnDataUpdateListener {
        void onDataUpdated(@NotNull ProfilePostInfo profilePostInfo);
    }

    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnPostCountChangeListener;", "", "onPostCountChanged", "", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnPostCountChangeListener {
        void onPostCountChanged(int count);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        return refresh$suspendImpl(this, z, continuation);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.AttentionCallback
    public void updateFollowView(@NotNull String havanaId, @NotNull String followStatus) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProfilePostViewModel getProfilePostViewModel() {
        return (ProfilePostViewModel) this.profilePostViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ICommunityProvider getPostProvider() {
        return (ICommunityProvider) this.postProvider.getValue();
    }

    private final INavigator getNavigator() {
        return (INavigator) this.navigator.getValue();
    }

    private final VideoAutoPlayManager getVideoAutoPlayManager() {
        return (VideoAutoPlayManager) this.videoAutoPlayManager.getValue();
    }

    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$Companion;", "", "()V", "KEY_LOCATION", "", "KEY_POST_ID", "PAGE_SIZE", "", "VALUE_TRUE", "newInstance", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment;", "locationInfo", "Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", "havanaId", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ProfilePostFragment newInstance(@NotNull ProfilePostInfo.ProfileLocationInfo locationInfo, @Nullable String havanaId) {
            Intrinsics.checkNotNullParameter(locationInfo, "locationInfo");
            ProfilePostFragment profilePostFragment = new ProfilePostFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("community_location_info", locationInfo);
            bundle.putString("uid", havanaId);
            profilePostFragment.setArguments(bundle);
            return profilePostFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_profile_post;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("community_location_info") : null;
        this.locationInfo = serializable instanceof ProfilePostInfo.ProfileLocationInfo ? (ProfilePostInfo.ProfileLocationInfo) serializable : null;
        Bundle arguments2 = getArguments();
        this.homepageHavanaId = arguments2 != null ? arguments2.getString("uid") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_profile);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvProfile = (RecyclerView) viewFindViewById;
        setLoadingBgColor(R.color.transparent);
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        initRecyclerView(context);
        registerDataChange();
        RecyclerView recyclerView = this.rvProfile;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
            recyclerView = null;
        }
        recyclerView.post(new Runnable() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ProfilePostFragment.initView$lambda$1$lambda$0(this.f$0);
            }
        });
    }

    public static final void initView$lambda$1$lambda$0(ProfilePostFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAutoPlayManager videoAutoPlayManager = this$0.getVideoAutoPlayManager();
        RecyclerView recyclerView = this$0.rvProfile;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
            recyclerView = null;
        }
        videoAutoPlayManager.pauseAllVideos(recyclerView);
        this$0.checkAndPlayVisibleVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndPlayVisibleVideo() {
        VideoAutoPlayManager videoAutoPlayManager = getVideoAutoPlayManager();
        RecyclerView recyclerView = this.rvProfile;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
            recyclerView = null;
        }
        videoAutoPlayManager.manageAllVideoPlayback(recyclerView, CenterLineType.SCREEN);
    }

    public final void setOnPostCountChangeListener(@Nullable OnPostCountChangeListener listener) {
        this.onPostCountChangeListener = listener;
    }

    public final void setOnDataUpdateListener(@Nullable OnDataUpdateListener listener) {
        this.onDataUpdateListener = listener;
    }

    private final void initRecyclerView(Context context) {
        initAdapter(context);
        RecyclerView recyclerView = this.rvProfile;
        QuickAdapterHelper quickAdapterHelper = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
            recyclerView = null;
        }
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        recyclerView.setAdapter(quickAdapterHelper.getMAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initRecyclerView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (this.this$0.postCount == 0 || childAdapterPosition != state.getItemCount() - 1) {
                    return;
                }
                outRect.bottom = this.this$0.margin44;
            }
        });
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initRecyclerView$1$2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, newState);
                if (newState == 0) {
                    this.this$0.checkAndPlayVisibleVideo();
                }
            }
        });
    }

    private final void initAdapter(Context context) {
        ProfilePostAdapter profilePostAdapter = new ProfilePostAdapter();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        profilePostAdapter.setFragmentManager(childFragmentManager);
        profilePostAdapter.setOnPublicPostListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$1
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
                this.this$0.showPublicOrDeleteDialog(PostOperate.MAKE_PUBLIC, str != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(str) : null);
            }
        });
        profilePostAdapter.setOnDeletePostListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$2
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
                this.this$0.showPublicOrDeleteDialog(PostOperate.DELETE, str != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(str) : null);
            }
        });
        profilePostAdapter.setOnShareListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }
        });
        profilePostAdapter.setOnReportListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$4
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
            public final void invoke2(@Nullable String str, @Nullable String str2) {
                this.this$0.reportUserPost(str, str2);
            }
        });
        profilePostAdapter.setOnSendFlowerListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$5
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
            public final void invoke2(@NotNull String postId, @NotNull String havanaId) {
                Intrinsics.checkNotNullParameter(postId, "postId");
                Intrinsics.checkNotNullParameter(havanaId, "havanaId");
                this.this$0.sendFlower(postId, havanaId);
            }
        });
        profilePostAdapter.setOnLoginVerifyRefreshListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$6$1 */
            /* JADX INFO: compiled from: ProfilePostFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$6$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {193}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class C227581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ProfilePostFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C227581(ProfilePostFragment profilePostFragment, Continuation<? super C227581> continuation) {
                    super(2, continuation);
                    this.this$0 = profilePostFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C227581(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C227581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getProfilePostViewModel().reset();
                        ProfilePostFragment profilePostFragment = this.this$0;
                        this.label = 1;
                        if (profilePostFragment.refresh(true, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CoroutineExtensionsKt.launch$default(this.this$0, Dispatchers.getMain(), (CoroutineStart) null, new C227581(this.this$0, null), 2, (Object) null);
            }
        });
        profilePostAdapter.setOnLikePostListener(new Function2<String, Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$7
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, Boolean bool) {
                invoke(str, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable String str, boolean z) {
                this.this$0.praisePost(str != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(str) : null, z);
            }
        });
        profilePostAdapter.setOnCommentOnListener(new Function1<PostInfo, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$8
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostInfo postInfo) {
                invoke2(postInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PostInfo it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.commentPost(it);
            }
        });
        profilePostAdapter.setOnGuideUpgradeListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$9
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
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    this.this$0.getPostProvider().postShowUpgrade(activity);
                }
            }
        });
        profilePostAdapter.setOnVoteOptionClickListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$10
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) {
                invoke2(str, str2, str3);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                FragmentActivity activity;
                ICommunityProvider postProvider;
                if (str == null || StringsKt__StringsJVMKt.isBlank(str) || str2 == null || StringsKt__StringsJVMKt.isBlank(str2) || str3 == null || StringsKt__StringsJVMKt.isBlank(str3) || (activity = this.this$0.getActivity()) == null || (postProvider = this.this$0.getPostProvider()) == null) {
                    return;
                }
                postProvider.postVoteManager(activity, str, str2, str3);
            }
        });
        profilePostAdapter.setOnLinkTagClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$11
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    this.this$0.navigate(activity, url);
                }
            }
        });
        profilePostAdapter.setOnAvatarClickListener(new Function2<Boolean, String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$12
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, String str) {
                invoke(bool.booleanValue(), str);
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, @NotNull String id) {
                FragmentActivity activity;
                Intrinsics.checkNotNullParameter(id, "id");
                if (z || (activity = this.this$0.getActivity()) == null) {
                    return;
                }
                ((Request) DRouter.build("/user/profile").putExtra("uid", id)).start(activity);
            }
        });
        profilePostAdapter.setOnAttentionListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$13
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
            public final void invoke2(@NotNull String havanaId, @NotNull String followStatus) {
                Intrinsics.checkNotNullParameter(havanaId, "havanaId");
                Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    ProfilePostFragment profilePostFragment = this.this$0;
                    profilePostFragment.getPostProvider().postAttentionManager(activity, profilePostFragment, havanaId, followStatus, FollowChannal.POST_PROFILE);
                }
            }
        });
        profilePostAdapter.setOnSpecialLinkClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$14
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    this.this$0.navigate(activity, url);
                }
            }
        });
        profilePostAdapter.setOnChatListener(new Function1<PostInfo, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$initAdapter$1$15
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostInfo postInfo) throws UnsupportedEncodingException {
                invoke2(postInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PostInfo postInfo) throws UnsupportedEncodingException {
                Intrinsics.checkNotNullParameter(postInfo, "postInfo");
                this.this$0.doChat(postInfo);
            }
        });
        this.profilePostAdapter = profilePostAdapter;
        ProfilePostAdapter profilePostAdapter2 = null;
        this.adapterHelper = new QuickAdapterHelper.Builder(profilePostAdapter).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false, 1, null)).setTrailingLoadStateAdapter(this).build();
        ProfilePostAdapter profilePostAdapter3 = this.profilePostAdapter;
        if (profilePostAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
        } else {
            profilePostAdapter2 = profilePostAdapter3;
        }
        profilePostAdapter2.setStateViewLayout(new EmptyProfilePostView(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doChat(PostInfo postInfo) throws UnsupportedEncodingException {
        DecryptUtil decryptUtil = DecryptUtil.INSTANCE;
        PostUserInfo user = postInfo.getUser();
        String strDecryptUserId = decryptUtil.decryptUserId(user != null ? user.getId() : null);
        if (strDecryptUserId == null || StringsKt__StringsJVMKt.isBlank(strDecryptUserId)) {
            ToastUtils.showToast$default(Resource.getString(R$string.common_server_error_toast), 0, 2, null);
        } else {
            CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227561(strDecryptUserId, postInfo, null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$doChat$1 */
    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$doChat$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_SIZE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $decryptedUserId;
        final /* synthetic */ PostInfo $postInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227561(String str, PostInfo postInfo, Continuation<? super C227561> continuation) {
            super(2, continuation);
            this.$decryptedUserId = str;
            this.$postInfo = postInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostFragment.this.new C227561(this.$decryptedUserId, this.$postInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Messager messager = Messager.INSTANCE;
                FragmentActivity activity = ProfilePostFragment.this.getActivity();
                String str = this.$decryptedUserId;
                PostInfo postInfo = this.$postInfo;
                this.label = 1;
                if (messager.createSession(activity, str, postInfo, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void showPublicOrDeleteDialog(final PostOperate operate, final Long postId) {
        if (postId == null) {
            return;
        }
        boolean z = operate == PostOperate.DELETE;
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(z ? R$string.delete_dialog_title : R$string.public_dialog_title), Resource.getString(z ? R$string.delete_dialog_content : R$string.public_dialog_content), Resource.getString(R$string.btn_positive_text), Resource.getString(R$string.btn_negative_text));
        normalConfirmDialogNewInstance.setContentGravity(17);
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$showPublicOrDeleteDialog$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z2) {
                if (z2) {
                    this.this$0.doPublicOrDelete(operate, postId.longValue());
                }
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        normalConfirmDialogNewInstance.show(childFragmentManager, (String) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$doPublicOrDelete$1 */
    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$doPublicOrDelete$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isDelete;
        final /* synthetic */ long $postId;
        int label;
        final /* synthetic */ ProfilePostFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227571(boolean z, ProfilePostFragment profilePostFragment, long j, Continuation<? super C227571> continuation) {
            super(2, continuation);
            this.$isDelete = z;
            this.this$0 = profilePostFragment;
            this.$postId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C227571(this.$isDelete, this.this$0, this.$postId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$isDelete) {
                    ProfilePostViewModel profilePostViewModel = this.this$0.getProfilePostViewModel();
                    long j = this.$postId;
                    this.label = 1;
                    if (profilePostViewModel.deleteProfilePost(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Logger.INSTANCE.viewClick("Page_zdz_mine", BlockEnum.PERSON_HOMEPAGE_TEAMUP_CONFIRM.getBlock(), MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("postId", String.valueOf(this.$postId))));
                    ProfilePostViewModel profilePostViewModel2 = this.this$0.getProfilePostViewModel();
                    long j2 = this.$postId;
                    this.label = 2;
                    if (profilePostViewModel2.postPublic(j2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void doPublicOrDelete(PostOperate operate, long postId) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227571(operate == PostOperate.DELETE, this, postId, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigate(Context context, String uri) {
        try {
            INavigator navigator = getNavigator();
            if (navigator != null) {
                Uri uri2 = Uri.parse(uri);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                navigator.openPage(context, uri2);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$sendFlower$1 */
    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$sendFlower$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $havanaId;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227661(String str, String str2, Continuation<? super C227661> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$havanaId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostFragment.this.new C227661(this.$id, this.$havanaId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FragmentActivity activity = ProfilePostFragment.this.getActivity();
                if (activity != null) {
                    final ProfilePostFragment profilePostFragment = ProfilePostFragment.this;
                    final String str = this.$id;
                    final String str2 = this.$havanaId;
                    ICommunityProvider postProvider = profilePostFragment.getPostProvider();
                    Intrinsics.checkNotNullExpressionValue(postProvider, "access$getPostProvider(...)");
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$sendFlower$1$1$1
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
                            SendFlowerDialog sendFlowerDialogNewInstance$default = SendFlowerDialog.Companion.newInstance$default(SendFlowerDialog.INSTANCE, FlowerBizType.DZ_POST.getType(), str, str2, null, 8, null);
                            FragmentManager childFragmentManager = profilePostFragment.getChildFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                            sendFlowerDialogNewInstance$default.show(childFragmentManager, (String) null);
                        }
                    };
                    this.label = 1;
                    if (ICommunityProvider.DefaultImpls.checkSendFlower$default(postProvider, activity, null, function0, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendFlower(String id, String havanaId) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227661(id, havanaId, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportUserPost(String userId, String postId) {
        String report_user_url;
        if (userId == null || StringsKt__StringsJVMKt.isBlank(userId) || postId == null || StringsKt__StringsJVMKt.isBlank(postId)) {
            return;
        }
        try {
            Uri uri = Uri.parse(LocalUrlConfig.INSTANCE.getREPORT_USER_URL());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            String string = uri.buildUpon().appendQueryParameter("postId", postId).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            report_user_url = string + Typography.amp + ("reportUserId=" + userId);
        } catch (Exception unused) {
            report_user_url = LocalUrlConfig.INSTANCE.getREPORT_USER_URL();
        }
        RouterExtensionsKt.openWebViewUrl(this, report_user_url);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$praisePost$1 */
    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$praisePost$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_MAXDURATION}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nProfilePostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostFragment.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$praisePost$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,683:1\n1#2:684\n*E\n"})
    public static final class C227611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isPraise;
        final /* synthetic */ Long $postId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227611(Long l, boolean z, Continuation<? super C227611> continuation) {
            super(2, continuation);
            this.$postId = l;
            this.$isPraise = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostFragment.this.new C227611(this.$postId, this.$isPraise, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String strValueOf;
            Long longOrNull;
            Long longOrNull2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProfilePostAdapter profilePostAdapter = ProfilePostFragment.this.profilePostAdapter;
                    LikePostEvent likePostEvent = null;
                    if (profilePostAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                        profilePostAdapter = null;
                    }
                    Long l = this.$postId;
                    boolean z = this.$isPraise;
                    ProfilePostFragment profilePostFragment = ProfilePostFragment.this;
                    PostInfo postInfoById = profilePostAdapter.getPostInfoById(l.toString());
                    if (postInfoById != null) {
                        int iItemIndexOfFirst = profilePostAdapter.itemIndexOfFirst(postInfoById);
                        profilePostAdapter.getItems().get(iItemIndexOfFirst).setPraise(String.valueOf(z));
                        PostInfo postInfo = profilePostAdapter.getItems().get(iItemIndexOfFirst);
                        String praiseCount = postInfoById.getPraiseCount();
                        if ((praiseCount != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount) : null) != null) {
                            long jLongValue = 0;
                            if (z) {
                                String praiseCount2 = postInfoById.getPraiseCount();
                                if (praiseCount2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount2)) != null) {
                                    jLongValue = longOrNull2.longValue();
                                }
                                strValueOf = String.valueOf(jLongValue + 1);
                            } else {
                                String praiseCount3 = postInfoById.getPraiseCount();
                                if (praiseCount3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount3)) != null) {
                                    jLongValue = longOrNull.longValue();
                                }
                                strValueOf = String.valueOf(jLongValue - 1);
                            }
                        } else {
                            strValueOf = z ? "1" : null;
                        }
                        postInfo.setPraiseCount(strValueOf);
                        String id = postInfoById.getId();
                        if (id != null) {
                            String praiseCount4 = postInfoById.getPraiseCount();
                            if (praiseCount4 != null) {
                                String str = profilePostFragment.source;
                                Intrinsics.checkNotNullExpressionValue(str, "access$getSource$p(...)");
                                likePostEvent = new LikePostEvent(id, z, praiseCount4, str);
                            }
                            LikePostEvent likePostEvent2 = likePostEvent;
                            if (likePostEvent2 != null) {
                                LiveEventBus.send$default(LiveEventBus.INSTANCE, likePostEvent2, false, false, 4, null);
                            }
                        }
                    }
                    ProfilePostViewModel profilePostViewModel = ProfilePostFragment.this.getProfilePostViewModel();
                    long jLongValue2 = this.$postId.longValue();
                    boolean z2 = this.$isPraise;
                    this.label = 1;
                    if (profilePostViewModel.praisePost(jLongValue2, z2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void praisePost(Long postId, boolean isPraise) {
        if (postId == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227611(postId, isPraise, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$commentPost$1 */
    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$commentPost$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PostInfo $data;
        int label;
        final /* synthetic */ ProfilePostFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227551(PostInfo postInfo, ProfilePostFragment profilePostFragment, Continuation<? super C227551> continuation) {
            super(2, continuation);
            this.$data = postInfo;
            this.this$0 = profilePostFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C227551(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            final ProfilePostFragment profilePostFragment;
            FragmentActivity activity;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final PostInfo postInfo = this.$data;
                if (postInfo != null && (activity = (profilePostFragment = this.this$0).getActivity()) != null) {
                    String commentCount = postInfo.getCommentCount();
                    if (commentCount == null || StringsKt__StringsJVMKt.isBlank(commentCount) || Intrinsics.areEqual(postInfo.getCommentCount(), "0")) {
                        ProfilePostUtils profilePostUtils = ProfilePostUtils.INSTANCE;
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$commentPost$1$1$1$1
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
                                InputCommentDialog inputCommentDialogNewInstance$default = InputCommentDialog.Companion.newInstance$default(InputCommentDialog.INSTANCE, postInfo.getId(), null, 2, null);
                                final ProfilePostFragment profilePostFragment2 = profilePostFragment;
                                final PostInfo postInfo2 = postInfo;
                                profilePostFragment2.setupMention(inputCommentDialogNewInstance$default);
                                inputCommentDialogNewInstance$default.setOnDismissListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$commentPost$1$1$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) {
                                        invoke2(str, str2, str3);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull String content, @Nullable String str, @Nullable String str2) {
                                        Intrinsics.checkNotNullParameter(content, "content");
                                        String id = postInfo2.getId();
                                        if (id != null) {
                                            profilePostFragment2.commentOnPost(id, content, str, str2);
                                        }
                                    }
                                });
                                FragmentManager childFragmentManager = profilePostFragment.getChildFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                                inputCommentDialogNewInstance$default.show(childFragmentManager, (String) null);
                            }
                        };
                        this.label = 1;
                        if (profilePostUtils.verifyAllProcess(activity, true, function0, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        ProfilePostUtils.INSTANCE.goPostDetail(activity, postInfo.getId(), postInfo.getPreload(), postInfo);
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void commentPost(PostInfo data) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227551(data, this, null), 2, (Object) null);
    }

    public final void setupMention(final InputCommentDialog dialog) {
        dialog.setOnMentionClick(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment.setupMention.1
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
                ProfilePostFragment.showMentionDialog$default(ProfilePostFragment.this, dialog, false, 2, null);
            }
        });
        dialog.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment.setupMention.2
            @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
            public void onStart(@NotNull LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                MentionManager mentionManager = dialog.getMentionManager();
                if (mentionManager == null) {
                    return;
                }
                final ProfilePostFragment profilePostFragment = this;
                final InputCommentDialog inputCommentDialog = dialog;
                mentionManager.setOnAtInputListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$setupMention$2$onStart$1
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
                        profilePostFragment.showMentionDialog(inputCommentDialog, true);
                    }
                });
            }
        });
    }

    public static /* synthetic */ void showMentionDialog$default(ProfilePostFragment profilePostFragment, InputCommentDialog inputCommentDialog, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMentionDialog");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        profilePostFragment.showMentionDialog(inputCommentDialog, z);
    }

    public final void showMentionDialog(final InputCommentDialog dialog, boolean fromAtInput) {
        final MentionManager mentionManager = dialog.getMentionManager();
        if (mentionManager == null) {
            return;
        }
        MentionUserDialog mentionUserDialogNewInstance = MentionUserDialog.INSTANCE.newInstance(mentionManager.getMentionUsers());
        mentionUserDialogNewInstance.setOnConfirmListener(new Function1<List<? extends MentionUserInfo>, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$showMentionDialog$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends MentionUserInfo> list) {
                invoke2((List<MentionUserInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<MentionUserInfo> selectedUsers) {
                Intrinsics.checkNotNullParameter(selectedUsers, "selectedUsers");
                mentionManager.syncMentionUsers(selectedUsers);
                dialog.setMentionEnabled(!mentionManager.isFull());
            }
        });
        if (fromAtInput) {
            mentionUserDialogNewInstance.setOnCancelListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$showMentionDialog$1$2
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
                    mentionManager.onMentionCancelled();
                }
            });
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        mentionUserDialogNewInstance.show(childFragmentManager, "mention_user_dialog");
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$commentOnPost$1 */
    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$commentOnPost$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $content;
        final /* synthetic */ String $mentionList;
        final /* synthetic */ String $postId;
        final /* synthetic */ String $voiceFilePath;
        int label;
        final /* synthetic */ ProfilePostFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227541(String str, String str2, String str3, String str4, ProfilePostFragment profilePostFragment, Continuation<? super C227541> continuation) {
            super(2, continuation);
            this.$postId = str;
            this.$content = str2;
            this.$voiceFilePath = str3;
            this.$mentionList = str4;
            this.this$0 = profilePostFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C227541(this.$postId, this.$content, this.$voiceFilePath, this.$mentionList, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfilePostUtils profilePostUtils = ProfilePostUtils.INSTANCE;
                final String str = this.$postId;
                String str2 = this.$content;
                String str3 = this.$voiceFilePath;
                String str4 = this.$mentionList;
                final ProfilePostFragment profilePostFragment = this.this$0;
                Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment.commentOnPost.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str5) {
                        invoke2(str5);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String it) {
                        Long longOrNull;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ProfilePostAdapter profilePostAdapter = profilePostFragment.profilePostAdapter;
                        if (profilePostAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                            profilePostAdapter = null;
                        }
                        PostInfo postInfoById = profilePostAdapter.getPostInfoById(str);
                        if (postInfoById == null) {
                            return;
                        }
                        int iItemIndexOfFirst = profilePostAdapter.itemIndexOfFirst(postInfoById);
                        PostInfo postInfo = (PostInfo) profilePostAdapter.getItems().get(iItemIndexOfFirst);
                        String commentCount = postInfoById.getCommentCount();
                        postInfo.setCommentCount(String.valueOf(((commentCount == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(commentCount)) == null) ? 0L : longOrNull.longValue()) + 1));
                        Bundle bundle = new Bundle();
                        bundle.putString("key_comment", ((PostInfo) profilePostAdapter.getItems().get(iItemIndexOfFirst)).getCommentCount());
                        Unit unit = Unit.INSTANCE;
                        profilePostAdapter.notifyItemChanged(iItemIndexOfFirst, bundle);
                    }
                };
                this.label = 1;
                if (profilePostUtils.commentOnPostToServer(str, str2, str3, str4, function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void commentOnPost(String postId, String content, String voiceFilePath, String mentionList) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227541(postId, content, voiceFilePath, mentionList, this, null), 2, (Object) null);
    }

    private final void registerDataChange() {
        MutableLiveData<BaseResponse<ProfilePostInfo>> profilePostInfo = getProfilePostViewModel().getProfilePostInfo();
        final Function1<BaseResponse<ProfilePostInfo>, Unit> function1 = new Function1<BaseResponse<ProfilePostInfo>, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: ProfilePostFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$registerDataChange$1$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nProfilePostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostFragment.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$registerDataChange$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,683:1\n1855#2,2:684\n1#3:686\n*S KotlinDebug\n*F\n+ 1 ProfilePostFragment.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$registerDataChange$1$1\n*L\n408#1:684,2\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<ProfilePostInfo> $response;
                int label;
                final /* synthetic */ ProfilePostFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseResponse<ProfilePostInfo> baseResponse, ProfilePostFragment profilePostFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$response = baseResponse;
                    this.this$0 = profilePostFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$response, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    String pageCursor;
                    List<PostInfo> posts;
                    PostInfo.Vote vote;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    BaseResponse<ProfilePostInfo> baseResponse = this.$response;
                    QuickAdapterHelper quickAdapterHelper = null;
                    ProfilePostAdapter profilePostAdapter = null;
                    if (baseResponse == null) {
                        ProfilePostAdapter profilePostAdapter2 = this.this$0.profilePostAdapter;
                        if (profilePostAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                        } else {
                            profilePostAdapter = profilePostAdapter2;
                        }
                        profilePostAdapter.setStateViewEnable(true);
                        return Unit.INSTANCE;
                    }
                    if (!baseResponse.getIsSuccessful()) {
                        ProfilePostAdapter profilePostAdapter3 = this.this$0.profilePostAdapter;
                        if (profilePostAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                            profilePostAdapter3 = null;
                        }
                        profilePostAdapter3.setStateViewEnable(true);
                        String message = this.$response.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                        QuickAdapterHelper quickAdapterHelper2 = this.this$0.adapterHelper;
                        if (quickAdapterHelper2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                        } else {
                            quickAdapterHelper = quickAdapterHelper2;
                        }
                        quickAdapterHelper.setTrailingLoadState(new LoadState.Error(new RuntimeException()));
                    } else {
                        ProfilePostInfo data = this.$response.getData();
                        if (data != null && (posts = data.getPosts()) != null) {
                            this.this$0.getPostProvider().sendPostDetailMessage(posts);
                            for (PostInfo postInfo : posts) {
                                if (postInfo != null && (vote = postInfo.getVote()) != null) {
                                    vote.prepareVoteOptions();
                                }
                            }
                        }
                        ProfilePostInfo data2 = this.$response.getData();
                        if (data2 != null && (pageCursor = data2.getPageCursor()) != null) {
                            this.this$0.getProfilePostViewModel().setCurPageCursor(pageCursor);
                        }
                        ProfilePostInfo data3 = this.$response.getData();
                        if (data3 != null) {
                            this.this$0.updateView(data3, this.$response.getMessage());
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<ProfilePostInfo> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<ProfilePostInfo> baseResponse) {
                CoroutineExtensionsKt.launch$default(ProfilePostFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(baseResponse, ProfilePostFragment.this, null), 2, (Object) null);
            }
        };
        profilePostInfo.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostFragment.registerDataChange$lambda$6(function1, obj);
            }
        });
        MutableLiveData<String> postDeleteLiveData = getProfilePostViewModel().getPostDeleteLiveData();
        final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment.registerDataChange.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ProfilePostAdapter profilePostAdapter = null;
                ToastUtils.showToast$default(Resource.getString(R$string.delete_success), 0, 2, null);
                if (ProfilePostFragment.this.postCount != 0) {
                    ProfilePostFragment profilePostFragment = ProfilePostFragment.this;
                    profilePostFragment.postCount--;
                }
                ProfilePostAdapter profilePostAdapter2 = ProfilePostFragment.this.profilePostAdapter;
                if (profilePostAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                    profilePostAdapter2 = null;
                }
                Intrinsics.checkNotNull(str);
                PostInfo postInfoById = profilePostAdapter2.getPostInfoById(str);
                if (postInfoById != null) {
                    profilePostAdapter2.remove(postInfoById);
                }
                OnPostCountChangeListener onPostCountChangeListener = ProfilePostFragment.this.onPostCountChangeListener;
                if (onPostCountChangeListener != null) {
                    onPostCountChangeListener.onPostCountChanged(ProfilePostFragment.this.postCount);
                }
                if (ProfilePostFragment.this.postCount == 0) {
                    QuickAdapterHelper quickAdapterHelper = ProfilePostFragment.this.adapterHelper;
                    if (quickAdapterHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                        quickAdapterHelper = null;
                    }
                    quickAdapterHelper.setTrailingLoadState(LoadState.None.INSTANCE);
                    FragmentActivity activity = ProfilePostFragment.this.getActivity();
                    if (activity != null) {
                        ProfilePostAdapter profilePostAdapter3 = ProfilePostFragment.this.profilePostAdapter;
                        if (profilePostAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                        } else {
                            profilePostAdapter = profilePostAdapter3;
                        }
                        profilePostAdapter.setStateViewLayout(new ProfileFragmentStateView(activity, R$drawable.ic_data_empty, Resource.getString(com.tmall.campus.profile.R$string.oneself_no_post), null, 8, null));
                    }
                }
            }
        };
        postDeleteLiveData.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostFragment.registerDataChange$lambda$7(function12, obj);
            }
        });
        MutableLiveData<String> postPublicLiveData = getProfilePostViewModel().getPostPublicLiveData();
        final Function1<String, Unit> function13 = new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment.registerDataChange.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ProfilePostAdapter profilePostAdapter = ProfilePostFragment.this.profilePostAdapter;
                if (profilePostAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                    profilePostAdapter = null;
                }
                Intrinsics.checkNotNull(str);
                PostInfo postInfoById = profilePostAdapter.getPostInfoById(str);
                if (postInfoById == null) {
                    return;
                }
                int iItemIndexOfFirst = profilePostAdapter.itemIndexOfFirst(postInfoById);
                postInfoById.setTeamStatus("1");
                profilePostAdapter.set(iItemIndexOfFirst, postInfoById);
            }
        };
        postPublicLiveData.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostFragment.registerDataChange$lambda$8(function13, obj);
            }
        });
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(LikePostEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostFragment.registerDataChange$lambda$11(this.f$0, (LikePostEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentPostEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostFragment.registerDataChange$lambda$14(this.f$0, (CommentPostEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(DeletePostEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostFragment.registerDataChange$lambda$16(this.f$0, (DeletePostEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(VoteEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostFragment.registerDataChange$lambda$17(this.f$0, (VoteEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(DownloadEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostFragment.registerDataChange$lambda$18(this.f$0, (DownloadEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(AttentionEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostFragment.registerDataChange$lambda$19(this.f$0, (AttentionEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(VideoReleaseEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostFragment.registerDataChange$lambda$20(this.f$0, (VideoReleaseEvent) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDataChange$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDataChange$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDataChange$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataChange$lambda$11(ProfilePostFragment this$0, LikePostEvent likePostEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ProfilePostAdapter profilePostAdapter = this$0.profilePostAdapter;
        if (profilePostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
            profilePostAdapter = null;
        }
        PostInfo postInfoById = profilePostAdapter.getPostInfoById(likePostEvent.getId());
        if (postInfoById == null) {
            return;
        }
        int iItemIndexOfFirst = profilePostAdapter.itemIndexOfFirst(postInfoById);
        profilePostAdapter.getItems().get(iItemIndexOfFirst).setPraise(String.valueOf(likePostEvent.isPraise()));
        profilePostAdapter.getItems().get(iItemIndexOfFirst).setPraiseCount(likePostEvent.getPraiseCount());
    }

    public static final void registerDataChange$lambda$14(ProfilePostFragment this$0, CommentPostEvent commentPostEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ProfilePostAdapter profilePostAdapter = this$0.profilePostAdapter;
        if (profilePostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
            profilePostAdapter = null;
        }
        PostInfo postInfoById = profilePostAdapter.getPostInfoById(commentPostEvent.getId());
        if (postInfoById == null) {
            return;
        }
        int iItemIndexOfFirst = profilePostAdapter.itemIndexOfFirst(postInfoById);
        postInfoById.setCommentCount(commentPostEvent.getCommentCount());
        profilePostAdapter.set(iItemIndexOfFirst, postInfoById);
    }

    public static final void registerDataChange$lambda$16(ProfilePostFragment this$0, DeletePostEvent deletePostEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ProfilePostAdapter profilePostAdapter = this$0.profilePostAdapter;
        if (profilePostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
            profilePostAdapter = null;
        }
        PostInfo postInfoById = profilePostAdapter.getPostInfoById(deletePostEvent.getId());
        if (postInfoById == null) {
            return;
        }
        profilePostAdapter.remove(postInfoById);
    }

    public static final void registerDataChange$lambda$17(ProfilePostFragment this$0, VoteEvent voteEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeVote(voteEvent.getPostId(), voteEvent.getVoteId(), voteEvent.getVoteOptionId());
    }

    public static final void registerDataChange$lambda$18(ProfilePostFragment this$0, DownloadEvent downloadEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeDownLoadView(downloadEvent.getFileId(), downloadEvent.getStatus(), downloadEvent.getProgress());
    }

    public static final void registerDataChange$lambda$19(ProfilePostFragment this$0, AttentionEvent attentionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeAttention(attentionEvent.getHavanaId(), attentionEvent.getFollowStatus());
    }

    public static final void registerDataChange$lambda$20(ProfilePostFragment this$0, VideoReleaseEvent videoReleaseEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isResumed()) {
            VideoAutoPlayManager videoAutoPlayManager = this$0.getVideoAutoPlayManager();
            RecyclerView recyclerView = this$0.rvProfile;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
                recyclerView = null;
            }
            videoAutoPlayManager.releaseAllVideos(recyclerView);
            this$0.checkAndPlayVisibleVideo();
        }
    }

    private final void makeAttention(String havanaId, String followStatus) {
        ProfilePostAdapter profilePostAdapter = this.profilePostAdapter;
        if (profilePostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
            profilePostAdapter = null;
        }
        List<PostInfo> items = profilePostAdapter.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PostInfo postInfo = (PostInfo) obj;
            PostUserInfo user = postInfo.getUser();
            if (Intrinsics.areEqual(user != null ? user.getId() : null, havanaId)) {
                PostUserInfo user2 = postInfo.getUser();
                if (user2 != null) {
                    user2.setFollowedStatus(followStatus);
                }
                ProfilePostAdapter profilePostAdapter2 = this.profilePostAdapter;
                if (profilePostAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                    profilePostAdapter2 = null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("key_attention", followStatus);
                Unit unit = Unit.INSTANCE;
                profilePostAdapter2.notifyItemChanged(i, bundle);
            }
            arrayList.add(Unit.INSTANCE);
            i = i2;
        }
    }

    private final void makeVote(String postId, String voteId, String voteOptionId) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        ICommunityProvider postProvider;
        ProfilePostAdapter profilePostAdapter = this.profilePostAdapter;
        if (profilePostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
            profilePostAdapter = null;
        }
        List<PostInfo> items = profilePostAdapter.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PostInfo postInfo = (PostInfo) obj;
            if (Intrinsics.areEqual(postInfo.getId(), postId)) {
                PostInfo.Vote vote = postInfo.getVote();
                if (vote != null) {
                    List<PostInfo.VoteOptions> voteOptions = vote.getVoteOptions();
                    if (voteOptions != null && (postProvider = getPostProvider()) != null && Intrinsics.areEqual(postProvider.isAllowVote(voteOptions), Boolean.FALSE)) {
                        return;
                    }
                    List<PostInfo.VoteOptions> voteOptions2 = vote.getVoteOptions();
                    if (voteOptions2 != null) {
                        for (PostInfo.VoteOptions voteOptions3 : voteOptions2) {
                            if (Intrinsics.areEqual(vote.getVoteId(), voteId)) {
                                if (Intrinsics.areEqual(voteOptions3 != null ? voteOptions3.getVoteOptionId() : null, voteOptionId)) {
                                    voteOptions3.setUserVoted("true");
                                    String votedCount = voteOptions3.getVotedCount();
                                    voteOptions3.setVotedCount(String.valueOf(((votedCount == null || (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(votedCount)) == null) ? 0 : intOrNull3.intValue()) + 1));
                                    String votedUserCount = vote.getVotedUserCount();
                                    vote.setVotedUserCount(String.valueOf(((votedUserCount == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(votedUserCount)) == null) ? 0 : intOrNull2.intValue()) + 1));
                                    String votedCount2 = vote.getVotedCount();
                                    vote.setVotedCount(String.valueOf(((votedCount2 == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(votedCount2)) == null) ? 0 : intOrNull.intValue()) + 1));
                                    vote.setDisplayResult("true");
                                    ProfilePostAdapter profilePostAdapter2 = this.profilePostAdapter;
                                    if (profilePostAdapter2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                                        profilePostAdapter2 = null;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putString("key_vote", voteOptionId);
                                    Unit unit = Unit.INSTANCE;
                                    profilePostAdapter2.notifyItemChanged(i, bundle);
                                }
                            }
                        }
                    }
                }
                ProfilePostAdapter profilePostAdapter3 = this.profilePostAdapter;
                if (profilePostAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                    profilePostAdapter3 = null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("key_vote", voteOptionId);
                Unit unit2 = Unit.INSTANCE;
                profilePostAdapter3.notifyItemChanged(i, bundle2);
            }
            arrayList.add(Unit.INSTANCE);
            i = i2;
        }
    }

    private final void makeDownLoadView(String postId, String status, Integer progress) {
        int iItemIndexOfFirst;
        ProfilePostAdapter profilePostAdapter = this.profilePostAdapter;
        RecyclerView.Adapter adapter = null;
        if (profilePostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
            profilePostAdapter = null;
        }
        PostInfo postInfoById = profilePostAdapter.getPostInfoById(postId);
        if (postInfoById == null || (iItemIndexOfFirst = profilePostAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        ProfilePostAdapter profilePostAdapter2 = this.profilePostAdapter;
        if (profilePostAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
        } else {
            adapter = profilePostAdapter2;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_download_file", new DownloadInfo(postId, status, progress));
        Unit unit = Unit.INSTANCE;
        adapter.notifyItemChanged(iItemIndexOfFirst, bundle);
    }

    public final void updateView(ProfilePostInfo profilePostInfo, String message) {
        Integer intOrNull;
        ProfilePostAdapter profilePostAdapter = this.profilePostAdapter;
        RecyclerView recyclerView = null;
        ProfilePostAdapter profilePostAdapter2 = null;
        ProfilePostAdapter profilePostAdapter3 = null;
        if (profilePostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
            profilePostAdapter = null;
        }
        profilePostAdapter.setStateViewEnable(true);
        String strIsOneself = profilePostInfo.isOneself();
        String postCount = profilePostInfo.getPostCount();
        this.postCount = (postCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(postCount)) == null) ? 0 : intOrNull.intValue();
        OnDataUpdateListener onDataUpdateListener = this.onDataUpdateListener;
        if (onDataUpdateListener != null) {
            onDataUpdateListener.onDataUpdated(profilePostInfo);
        }
        ProfilePostInfo.ProfileLocationInfo profileLocationInfo = this.locationInfo;
        if (Intrinsics.areEqual(profileLocationInfo != null ? profileLocationInfo.getTabType() : null, ProfileTabType.PROFILE_POST.getType()) && this.postCount == 0) {
            if (strIsOneself == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.FALSE)) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    ProfilePostAdapter profilePostAdapter4 = this.profilePostAdapter;
                    if (profilePostAdapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                    } else {
                        profilePostAdapter3 = profilePostAdapter4;
                    }
                    profilePostAdapter3.setStateViewLayout(new ProfileFragmentStateView(activity, R$drawable.ic_data_empty, Resource.getString(com.tmall.campus.profile.R$string.oneself_no_post), null, 8, null));
                    return;
                }
                return;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                ProfilePostAdapter profilePostAdapter5 = this.profilePostAdapter;
                if (profilePostAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                } else {
                    profilePostAdapter2 = profilePostAdapter5;
                }
                profilePostAdapter2.setStateViewLayout(new ProfileFragmentStateView(activity2, R$drawable.ic_data_empty, Resource.getString(com.tmall.campus.profile.R$string.other_no_post), null, 8, null));
                return;
            }
            return;
        }
        updateAdapterData(profilePostInfo, message);
        RecyclerView recyclerView2 = this.rvProfile;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
        } else {
            recyclerView = recyclerView2;
        }
        recyclerView.post(new Runnable() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ProfilePostFragment.updateView$lambda$36(this.f$0);
            }
        });
    }

    public static final void updateView$lambda$36(ProfilePostFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAutoPlayManager videoAutoPlayManager = this$0.getVideoAutoPlayManager();
        RecyclerView recyclerView = this$0.rvProfile;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
            recyclerView = null;
        }
        videoAutoPlayManager.pauseAllVideos(recyclerView);
        this$0.checkAndPlayVisibleVideo();
    }

    public final void updateAdapterData(ProfilePostInfo profilePostInfo, String message) {
        Integer intOrNull;
        String postCount = profilePostInfo.getPostCount();
        this.postCount = (postCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(postCount)) == null) ? 0 : intOrNull.intValue();
        QuickAdapterHelper quickAdapterHelper = null;
        if (profilePostInfo.getPosts() != null) {
            if (!profilePostInfo.getPosts().isEmpty()) {
                if (getProfilePostViewModel().isFirstPage()) {
                    ProfilePostAdapter profilePostAdapter = this.profilePostAdapter;
                    if (profilePostAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                        profilePostAdapter = null;
                    }
                    List<PostInfo> posts = profilePostInfo.getPosts();
                    if (!(posts instanceof List)) {
                        posts = null;
                    }
                    profilePostAdapter.submitList(posts);
                } else {
                    List<PostInfo> posts2 = profilePostInfo.getPosts();
                    if (!(posts2 instanceof List)) {
                        posts2 = null;
                    }
                    if (posts2 != null) {
                        ProfilePostAdapter profilePostAdapter2 = this.profilePostAdapter;
                        if (profilePostAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                            profilePostAdapter2 = null;
                        }
                        profilePostAdapter2.addAll(posts2);
                    }
                }
            }
            int size = profilePostInfo.getPosts().size();
            if (getProfilePostViewModel().getPage() == 1 && size == 0) {
                return;
            }
            if (size < 10) {
                QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
                if (quickAdapterHelper2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                } else {
                    quickAdapterHelper = quickAdapterHelper2;
                }
                quickAdapterHelper.setTrailingLoadState(new LoadState.NotLoading(true));
            } else {
                QuickAdapterHelper quickAdapterHelper3 = this.adapterHelper;
                if (quickAdapterHelper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                } else {
                    quickAdapterHelper = quickAdapterHelper3;
                }
                quickAdapterHelper.setTrailingLoadState(new LoadState.NotLoading(false));
            }
            if (Intrinsics.areEqual(message, AdvertCacheDBModel.COLUMN_CACHE_DATA)) {
                return;
            }
            getProfilePostViewModel().nextPage();
            return;
        }
        if (getProfilePostViewModel().isFirstPage()) {
            ProfilePostAdapter profilePostAdapter3 = this.profilePostAdapter;
            if (profilePostAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profilePostAdapter");
                profilePostAdapter3 = null;
            }
            profilePostAdapter3.submitList(CollectionsKt__CollectionsKt.emptyList());
            QuickAdapterHelper quickAdapterHelper4 = this.adapterHelper;
            if (quickAdapterHelper4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            } else {
                quickAdapterHelper = quickAdapterHelper4;
            }
            quickAdapterHelper.setTrailingLoadState(LoadState.None.INSTANCE);
        }
    }

    private final String getOwnerKey() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        sb.append(this);
        ProfilePostInfo.ProfileLocationInfo profileLocationInfo = this.locationInfo;
        sb.append(profileLocationInfo != null ? profileLocationInfo.getLocationName() : null);
        return sb.toString();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() throws UnsupportedEncodingException {
        String type = ProfileTabType.PROFILE_POST.getType();
        ProfilePostInfo.ProfileLocationInfo profileLocationInfo = this.locationInfo;
        if (Intrinsics.areEqual(type, profileLocationInfo != null ? profileLocationInfo.getTabType() : null)) {
            getProfilePostViewModel().loadFirstPageCache(this.homepageHavanaId);
        }
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227691(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$startWork$1 */
    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$startWork$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AVFORMAT_OPEN_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227691(Continuation<? super C227691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostFragment.this.new C227691(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfilePostFragment profilePostFragment = ProfilePostFragment.this;
                this.label = 1;
                if (profilePostFragment.refresh(true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Object refresh$suspendImpl(ProfilePostFragment profilePostFragment, boolean z, Continuation<? super Unit> continuation) throws UnsupportedEncodingException {
        ProfilePostViewModel profilePostViewModel = profilePostFragment.getProfilePostViewModel();
        int page = profilePostFragment.getProfilePostViewModel().getPage();
        String str = profilePostFragment.homepageHavanaId;
        String curPageCursor = profilePostFragment.getProfilePostViewModel().getCurPageCursor();
        ProfilePostInfo.ProfileLocationInfo profileLocationInfo = profilePostFragment.locationInfo;
        Object objRefreshPost = profilePostViewModel.refreshPost(page, 10, (32 & 4) != 0 ? null : str, (32 & 8) != 0 ? null : curPageCursor, (32 & 16) != 0 ? null : profileLocationInfo != null ? profileLocationInfo.getTabType() : null, (32 & 32) != 0 ? null : null, continuation);
        return objRefreshPost == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRefreshPost : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$onLoad$1 */
    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$onLoad$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_DROPPING_DTS_MAX_DIFF}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227601(Continuation<? super C227601> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostFragment.this.new C227601(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227601) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfilePostFragment profilePostFragment = ProfilePostFragment.this;
                this.label = 1;
                if (profilePostFragment.refresh(false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227601(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$onFailRetry$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PREVENT_DTS_BACK}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227591(Continuation<? super C227591> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostFragment.this.new C227591(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfilePostFragment profilePostFragment = ProfilePostFragment.this;
                this.label = 1;
                if (profilePostFragment.refresh(false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227591(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$resetAndRefresh$1 */
    /* JADX INFO: compiled from: ProfilePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostFragment$resetAndRefresh$1", m86453f = "ProfilePostFragment.kt", m86454i = {}, m86455l = {668}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227651(Continuation<? super C227651> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostFragment.this.new C227651(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfilePostFragment.this.getProfilePostViewModel().reset();
                ProfilePostFragment profilePostFragment = ProfilePostFragment.this;
                this.label = 1;
                if (profilePostFragment.refresh(true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void resetAndRefresh() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227651(null), 2, (Object) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        VideoAutoPlayManager videoAutoPlayManager = getVideoAutoPlayManager();
        RecyclerView recyclerView = this.rvProfile;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
            recyclerView = null;
        }
        videoAutoPlayManager.releaseAllVideos(recyclerView);
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new VideoReleaseEvent(), false, false, 4, null);
        super.onDestroy();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        VideoAutoPlayManager videoAutoPlayManager = getVideoAutoPlayManager();
        RecyclerView recyclerView = this.rvProfile;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProfile");
            recyclerView = null;
        }
        videoAutoPlayManager.pauseAllVideos(recyclerView);
    }
}
