package com.tmall.campus.members;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.fastjson.JSON;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.google.zxing.BarcodeFormat;
import com.mxchip.nordicscanner.ScanResult;
import com.p1574uc.webview.export.media.MessageID;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.CampusChangeEvent;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.members.StoreMemberInfo;
import com.tmall.campus.members.UseTipDialogFragment;
import com.tmall.campus.members.code.MemberInfo;
import com.tmall.campus.members.orderstatus.OrderProcessor;
import com.tmall.campus.members.paymethod.OnPayMethodChangeListener;
import com.tmall.campus.members.paymethod.PayMethodDialog;
import com.tmall.campus.members.paymethod.PayMethodInfo;
import com.tmall.campus.members.paymethod.PayMethodListInfo;
import com.tmall.campus.members.quickpay.PayAbilityInfo;
import com.tmall.campus.members.quickpay.SuggestedActivateItem;
import com.tmall.campus.members.unionpay.SignStatusChangeEvent;
import com.tmall.campus.members.unionpay.UnionPayProcessor;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.FullScreenLoadingDialogFragment;
import com.tmall.campus.p1499ui.widget.dialog.ProtocolConfirmDialog;
import com.tmall.campus.route.IConfigProvider;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.TaobaoInfo;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DeepLinkUtils;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.InstallAppUtil;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.FragmentExtensionsKt;
import com.tmall.campus.utils.p1502kv.ConfigKVPreferences;
import com.tmall.campus.webview.event.StandardEventDispatcher;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000.BrightnessUtils;

/* JADX INFO: compiled from: MembersFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ©\u00012\u00020\u00012\u00020\u0002:\u0004©\u0001ª\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010K\u001a\u00020LH\u0002J\b\u0010M\u001a\u00020LH\u0002J\u0018\u0010N\u001a\u00020L2\u000e\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"H\u0002J\b\u0010P\u001a\u00020QH\u0002J\b\u0010R\u001a\u00020LH\u0002J\b\u0010S\u001a\u00020LH\u0002J\"\u0010T\u001a\u0004\u0018\u00010U2\u0006\u0010V\u001a\u00020\r2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020XH\u0002J\u001a\u0010Z\u001a\u0004\u0018\u00010U2\u0006\u0010V\u001a\u00020\r2\u0006\u0010[\u001a\u00020XH\u0002J\b\u0010\\\u001a\u00020LH\u0002J\b\u0010]\u001a\u00020LH\u0002J\b\u0010^\u001a\u00020LH\u0002J\b\u0010_\u001a\u00020XH\u0016J\b\u0010`\u001a\u00020\rH\u0016J\n\u0010a\u001a\u0004\u0018\u00010\u0005H\u0014J\u0017\u0010b\u001a\u00020L2\b\u0010c\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010dJ\b\u0010e\u001a\u00020LH\u0016J\b\u0010f\u001a\u00020LH\u0002J\u0010\u0010g\u001a\u00020L2\u0006\u0010h\u001a\u00020\u000bH\u0016J\b\u0010i\u001a\u00020QH\u0002J\b\u0010j\u001a\u00020LH\u0002J\u0012\u0010k\u001a\u00020L2\b\u0010l\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010m\u001a\u00020LH\u0016J\b\u0010n\u001a\u00020LH\u0016J\u0012\u0010o\u001a\u00020L2\b\u0010p\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010q\u001a\u00020LH\u0016J\b\u0010r\u001a\u00020LH\u0002J\b\u0010s\u001a\u00020LH\u0002J\b\u0010t\u001a\u00020LH\u0002J\b\u0010u\u001a\u00020LH\u0002J\u0012\u0010v\u001a\u00020Q2\b\u0010w\u001a\u0004\u0018\u00010xH\u0002J\u0012\u0010y\u001a\u00020L2\b\u0010z\u001a\u0004\u0018\u00010{H\u0002J\b\u0010|\u001a\u00020LH\u0002J\b\u0010}\u001a\u00020LH\u0002J\b\u0010~\u001a\u00020LH\u0002J\b\u0010\u007f\u001a\u00020LH\u0002J\t\u0010\u0080\u0001\u001a\u00020LH\u0002J\f\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0002J#\u0010\u0083\u0001\u001a\u00020L2\b\u0010W\u001a\u0004\u0018\u00010X2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0002¢\u0006\u0003\u0010\u0084\u0001J\t\u0010\u0085\u0001\u001a\u00020LH\u0002J\t\u0010\u0086\u0001\u001a\u00020LH\u0002J\t\u0010\u0087\u0001\u001a\u00020LH\u0002J\t\u0010\u0088\u0001\u001a\u00020LH\u0002J\u0013\u0010\u0089\u0001\u001a\u00020Q2\b\u0010w\u001a\u0004\u0018\u00010xH\u0002J\u0019\u0010\u008a\u0001\u001a\u00020L2\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020L0\u008c\u0001H\u0002J\t\u0010\u008d\u0001\u001a\u00020LH\u0002J\u0011\u0010\u008e\u0001\u001a\u00020L2\u0006\u0010z\u001a\u00020{H\u0002J\t\u0010\u008f\u0001\u001a\u00020LH\u0002J\u001e\u0010\u0090\u0001\u001a\u00020L2\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u001aH\u0002J\t\u0010\u0094\u0001\u001a\u00020LH\u0002J\t\u0010\u0095\u0001\u001a\u00020LH\u0016J\t\u0010\u0096\u0001\u001a\u00020LH\u0002J\u001d\u0010\u0097\u0001\u001a\u00020L2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010#2\u0007\u0010\u0099\u0001\u001a\u00020XH\u0002J\u0019\u0010\u009a\u0001\u001a\u00020L2\u0007\u0010\u009b\u0001\u001a\u00020UH\u0082@¢\u0006\u0003\u0010\u009c\u0001J\u0015\u0010\u009d\u0001\u001a\u00020L2\n\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u0001H\u0003J\u0013\u0010 \u0001\u001a\u00020L2\b\u0010w\u001a\u0004\u0018\u00010xH\u0002J\u0019\u0010¡\u0001\u001a\u00020L2\u0007\u0010\u009b\u0001\u001a\u00020UH\u0082@¢\u0006\u0003\u0010\u009c\u0001J\t\u0010¢\u0001\u001a\u00020LH\u0002J\u0012\u0010£\u0001\u001a\u00020L2\u0007\u0010z\u001a\u00030¤\u0001H\u0002J\u0015\u0010¥\u0001\u001a\u00020L2\n\u0010¦\u0001\u001a\u0005\u0018\u00010§\u0001H\u0002J\t\u0010¨\u0001\u001a\u00020LH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0018\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010D\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bF\u0010GR\u000e\u0010J\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006«\u0001"}, m86443d2 = {"Lcom/tmall/campus/members/MembersFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Landroid/view/View$OnClickListener;", "()V", "adContainer", "Landroid/view/ViewGroup;", "badgeTv", "Landroid/widget/TextView;", "barCodeIv", "Landroid/widget/ImageView;", "bindTBTv", "Landroid/view/View;", "channel", "", "clOpenGuide", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clRoot", "clStoreInfo", "clTitle", "codeContainer", "errorContainer", "flOpenHotArea", "Landroid/widget/FrameLayout;", "fullScreenLoadingDialog", "Lcom/tmall/campus/ui/widget/dialog/FullScreenLoadingDialogFragment;", "isChannelReported", "", "isMemberCodeShowing", "ivBack", "ivBg", "ivDiscountTip", "ivVipBadge", "ivVipTitleBg", "lastPayChannel", "", "Lcom/tmall/campus/members/code/MemberInfo$PayChannelInfo;", "llPayGuide", "Landroidx/appcompat/widget/LinearLayoutCompat;", "llUseTips", "Landroid/widget/LinearLayout;", "memberCodeTitleTv", "openPaidMemberUrl", "payChannelList", "payMethodListDialog", "Lcom/tmall/campus/members/paymethod/PayMethodDialog;", "paySettingBtn", "qrCodeIv", "quickPayActionBtn", "quickPayContainer", "quickPayIv", "quickPayLineView", "quickPaySubtitleTv", "quickPayTipsTv", "quickPayTitleTv", "refreshBtn", "refreshTask", "Ljava/util/TimerTask;", "refreshTimer", "Ljava/util/Timer;", "statusBar", "tbBindGuideView", "tvStoreName", "tvTitle", "tvVipTitle", "unionPayActionBtn", "unionPayContainer", "unionPayIv", "unionPayTitleTv", "viewModel", "Lcom/tmall/campus/members/MemberViewModel;", "getViewModel", "()Lcom/tmall/campus/members/MemberViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "vipTitleContainer", "activeQuickPayFlow", "", "activeUnionPayFlow", "addPayChannelView", "list", "autoRefresh", "Lkotlinx/coroutines/Job;", "bindTB", "clearTimer", "createBarCode", "Landroid/graphics/Bitmap;", "content", "width", "", "height", "createQRCode", "size", "disableQuickPayModule", "dismissFullScreenLoading", "forbiddenScreenshot", "getFragmentLayoutId", "getPageName", "getStateViewContainer", "handleBackBtn", "showBackArrow", "(Ljava/lang/Boolean;)V", WeexContainerFragment.KEY_INIT_DATA, "initPayChannelData", "initView", "contentView", "loadMemberCodeInfo", "observeTaoBaoBindStatus", AtomString.ATOM_EXT_onClick, "v", MessageID.onDestroy, MessageID.onPause, "onPayStatusChanged", "params", "onResume", "openActiveQuickPay", "openPaidMember", "openPaySettings", "openQuickPaySettings", "processMemberInfo", "memberInfo", "Lcom/tmall/campus/members/code/MemberInfo;", "processPayAbility", ApiConstants.ApiField.INFO, "Lcom/tmall/campus/members/quickpay/PayAbilityInfo;", "queryPaidMemberInfo", "registerCampusChangeEvent", "registerLiveDataObservables", "registerWebEvent", "reportChannel", "safeGetChildFragmentManager", "Landroidx/fragment/app/FragmentManager;", "setPicLayoutParams", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "showAd", "showBindUnionPayGuideDialog", "showBindView", "showFullScreenLoading", "showMemberCode", "showMemberCodeError", "refreshCallback", "Lkotlin/Function0;", "showPayMethodListDialog", "showQuickPayActivated", "showQuickPayNotActivated", "showRefreshUI", "pic", "Lcom/tmall/campus/members/code/MemberInfo$ActivityPic;", "success", "showUseTipDialog", "startWork", "subscribeRefreshTask", "toPay", "payChannelInfo", "index", "updateBarCode", IWebViewExtension.SNAPSHOT_BUNDLE_KEY_BITMAP, "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMemberStatus", "storeMemberInfo", "Lcom/tmall/campus/members/StoreMemberInfo;", "updatePayChannelView", "updateQRCode", "updateScreenBrightness", "updateSelectPaymentMethod", "Lcom/tmall/campus/members/paymethod/PayMethodInfo;", "updateUserBind", Constants.KEY_USER_ID, "Lcom/tmall/campus/user/biz/UserInfo;", "updateVipStatus", "Companion", "RefreshTask", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMembersFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembersFragment.kt\ncom/tmall/campus/members/MembersFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,985:1\n1#2:986\n1864#3,3:987\n441#4:990\n441#4:991\n*S KotlinDebug\n*F\n+ 1 MembersFragment.kt\ncom/tmall/campus/members/MembersFragment\n*L\n414#1:987,3\n959#1:990\n968#1:991\n*E\n"})
public final class MembersFragment extends BaseFragment implements View.OnClickListener {
    public static final int margin8 = (int) Resource.getDimens(R$dimen.dp_8);
    public ViewGroup adContainer;
    public TextView badgeTv;
    public ImageView barCodeIv;
    public View bindTBTv;

    @Nullable
    public String channel;
    public ConstraintLayout clOpenGuide;
    public ConstraintLayout clRoot;
    public ConstraintLayout clStoreInfo;
    public ConstraintLayout clTitle;
    public View codeContainer;
    public View errorContainer;
    public FrameLayout flOpenHotArea;

    @Nullable
    public FullScreenLoadingDialogFragment fullScreenLoadingDialog;
    public boolean isChannelReported;
    public volatile boolean isMemberCodeShowing;
    public ImageView ivBack;
    public ImageView ivBg;
    public ImageView ivDiscountTip;
    public ImageView ivVipBadge;
    public ImageView ivVipTitleBg;

    @Nullable
    public List<MemberInfo.PayChannelInfo> lastPayChannel;
    public LinearLayoutCompat llPayGuide;
    public LinearLayout llUseTips;
    public TextView memberCodeTitleTv;

    @Nullable
    public String openPaidMemberUrl;

    @Nullable
    public List<MemberInfo.PayChannelInfo> payChannelList;

    @Nullable
    public PayMethodDialog payMethodListDialog;
    public TextView paySettingBtn;
    public ImageView qrCodeIv;
    public TextView quickPayActionBtn;
    public View quickPayContainer;
    public ImageView quickPayIv;
    public View quickPayLineView;
    public TextView quickPaySubtitleTv;
    public TextView quickPayTipsTv;
    public TextView quickPayTitleTv;
    public TextView refreshBtn;

    @Nullable
    public TimerTask refreshTask;

    @Nullable
    public Timer refreshTimer;
    public View statusBar;
    public View tbBindGuideView;
    public TextView tvStoreName;
    public TextView tvTitle;
    public TextView tvVipTitle;
    public TextView unionPayActionBtn;
    public View unionPayContainer;
    public ImageView unionPayIv;
    public TextView unionPayTitleTv;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<MemberViewModel>() { // from class: com.tmall.campus.members.MembersFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MemberViewModel invoke() {
            return (MemberViewModel) new ViewModelProvider(this.this$0).get(MemberViewModel.class);
        }
    });
    public View vipTitleContainer;

    public final MemberViewModel getViewModel() {
        return (MemberViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_members;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Bundle arguments = getArguments();
        ImageView imageView2 = null;
        Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("show_back_arrow")) : null;
        Bundle arguments2 = getArguments();
        this.channel = arguments2 != null ? arguments2.getString("channel") : null;
        View viewFindViewById = contentView.findViewById(R$id.member_code_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.codeContainer = viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.bind_tb_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.bindTBTv = viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.tb_bind_guide_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tbBindGuideView = viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.qr_code_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.qrCodeIv = (ImageView) viewFindViewById4;
        View viewFindViewById5 = contentView.findViewById(R$id.bar_code_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.barCodeIv = (ImageView) viewFindViewById5;
        View viewFindViewById6 = contentView.findViewById(R$id.refresh_fail_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.errorContainer = viewFindViewById6;
        View viewFindViewById7 = contentView.findViewById(R$id.refresh_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.refreshBtn = (TextView) viewFindViewById7;
        View viewFindViewById8 = contentView.findViewById(R$id.ll_use_tips);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.llUseTips = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = contentView.findViewById(R$id.iv_discount_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.ivDiscountTip = (ImageView) viewFindViewById9;
        View viewFindViewById10 = contentView.findViewById(R$id.ll_pay_guide);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.llPayGuide = (LinearLayoutCompat) viewFindViewById10;
        View viewFindViewById11 = contentView.findViewById(R$id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.ivBg = (ImageView) viewFindViewById11;
        View viewFindViewById12 = contentView.findViewById(R$id.pay_line_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.quickPayLineView = viewFindViewById12;
        View viewFindViewById13 = contentView.findViewById(R$id.quick_pay_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.quickPayContainer = viewFindViewById13;
        View viewFindViewById14 = contentView.findViewById(R$id.member_code_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.memberCodeTitleTv = (TextView) viewFindViewById14;
        View viewFindViewById15 = contentView.findViewById(R$id.quick_pay_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.quickPayIv = (ImageView) viewFindViewById15;
        View viewFindViewById16 = contentView.findViewById(R$id.quick_pay_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.quickPayTitleTv = (TextView) viewFindViewById16;
        View viewFindViewById17 = contentView.findViewById(R$id.quick_pay_subtitle_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.quickPaySubtitleTv = (TextView) viewFindViewById17;
        View viewFindViewById18 = contentView.findViewById(R$id.quick_pay_action_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.quickPayActionBtn = (TextView) viewFindViewById18;
        View viewFindViewById19 = contentView.findViewById(R$id.quick_pay_tip_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.quickPayTipsTv = (TextView) viewFindViewById19;
        View viewFindViewById20 = contentView.findViewById(R$id.badge_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.badgeTv = (TextView) viewFindViewById20;
        View viewFindViewById21 = contentView.findViewById(R$id.union_pay_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.unionPayContainer = viewFindViewById21;
        View viewFindViewById22 = contentView.findViewById(R$id.union_pay_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.unionPayIv = (ImageView) viewFindViewById22;
        View viewFindViewById23 = contentView.findViewById(R$id.union_pay_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.unionPayTitleTv = (TextView) viewFindViewById23;
        View viewFindViewById24 = contentView.findViewById(R$id.union_pay_action_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.unionPayActionBtn = (TextView) viewFindViewById24;
        View viewFindViewById25 = contentView.findViewById(R$id.pay_settings_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.paySettingBtn = (TextView) viewFindViewById25;
        View viewFindViewById26 = contentView.findViewById(R$id.vip_title_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.vipTitleContainer = viewFindViewById26;
        View viewFindViewById27 = contentView.findViewById(R$id.iv_vip_title_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.ivVipTitleBg = (ImageView) viewFindViewById27;
        View viewFindViewById28 = contentView.findViewById(R$id.iv_vip_badge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.ivVipBadge = (ImageView) viewFindViewById28;
        View viewFindViewById29 = contentView.findViewById(R$id.tv_vip_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
        this.tvVipTitle = (TextView) viewFindViewById29;
        View viewFindViewById30 = contentView.findViewById(R$id.ad_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
        this.adContainer = (ViewGroup) viewFindViewById30;
        View viewFindViewById31 = contentView.findViewById(R$id.status_bar_placeholder);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
        this.statusBar = viewFindViewById31;
        View viewFindViewById32 = contentView.findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById32, "findViewById(...)");
        this.ivBack = (ImageView) viewFindViewById32;
        View viewFindViewById33 = contentView.findViewById(R$id.cl_open_guide);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById33, "findViewById(...)");
        this.clOpenGuide = (ConstraintLayout) viewFindViewById33;
        View viewFindViewById34 = contentView.findViewById(R$id.fl_open_hot_area);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById34, "findViewById(...)");
        this.flOpenHotArea = (FrameLayout) viewFindViewById34;
        View viewFindViewById35 = contentView.findViewById(R$id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById35, "findViewById(...)");
        this.clTitle = (ConstraintLayout) viewFindViewById35;
        View viewFindViewById36 = contentView.findViewById(R$id.title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById36, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById36;
        View viewFindViewById37 = contentView.findViewById(R$id.cl_store_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById37, "findViewById(...)");
        this.clStoreInfo = (ConstraintLayout) viewFindViewById37;
        View viewFindViewById38 = contentView.findViewById(R$id.cl_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById38, "findViewById(...)");
        this.clRoot = (ConstraintLayout) viewFindViewById38;
        View viewFindViewById39 = contentView.findViewById(R$id.tv_store_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById39, "findViewById(...)");
        this.tvStoreName = (TextView) viewFindViewById39;
        ConstraintLayout constraintLayout = this.clStoreInfo;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clStoreInfo");
            constraintLayout = null;
        }
        constraintLayout.setMaxWidth(DeviceUtils.INSTANCE.getScreenWidth() - ((int) Resource.getDimens(R$dimen.dp_70)));
        String string = ConfigKVPreferences.INSTANCE.getString("memberCodePicUrl", "");
        if (string == null || StringsKt__StringsJVMKt.isBlank(string)) {
            UserCenter userCenter = UserCenter.INSTANCE;
            if (userCenter.isSVip()) {
                ImageView imageView3 = this.ivBg;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView3 = null;
                }
                ViewExtensionsKt.visible(imageView3);
                ImageView imageView4 = this.ivBg;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView4 = null;
                }
                imageView4.setImageResource(R$drawable.bg_member_svip);
                View view = this.statusBar;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusBar");
                    view = null;
                }
                view.setBackground(null);
                ConstraintLayout constraintLayout2 = this.clTitle;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTitle");
                    constraintLayout2 = null;
                }
                constraintLayout2.setBackground(null);
                ImageView imageView5 = this.ivBack;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBack");
                    imageView5 = null;
                }
                imageView5.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_back_white);
                TextView textView = this.tvTitle;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                    textView = null;
                }
                textView.setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.white));
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
                    Intrinsics.checkNotNull(activity);
                    statusBarUtil.setStatusBarDarkTheme(activity, false);
                }
            } else if (userCenter.isVip()) {
                ImageView imageView6 = this.ivBg;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView6 = null;
                }
                ViewExtensionsKt.visible(imageView6);
                ImageView imageView7 = this.ivBg;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView7 = null;
                }
                imageView7.setImageResource(R$drawable.bg_member_vip);
                View view2 = this.statusBar;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusBar");
                    view2 = null;
                }
                view2.setBackground(null);
                ConstraintLayout constraintLayout3 = this.clTitle;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTitle");
                    constraintLayout3 = null;
                }
                constraintLayout3.setBackground(null);
                ImageView imageView8 = this.ivBack;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBack");
                    imageView8 = null;
                }
                imageView8.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_back_white);
                TextView textView2 = this.tvTitle;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                    textView2 = null;
                }
                textView2.setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.white));
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    StatusBarUtil statusBarUtil2 = StatusBarUtil.INSTANCE;
                    Intrinsics.checkNotNull(activity2);
                    statusBarUtil2.setStatusBarDarkTheme(activity2, false);
                }
            } else {
                ImageView imageView9 = this.ivBg;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView9 = null;
                }
                ViewExtensionsKt.gone(imageView9);
            }
        } else {
            ImageView imageView10 = this.ivBg;
            if (imageView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                imageView10 = null;
            }
            ViewExtensionsKt.visible(imageView10);
            ImageView imageView11 = this.ivBg;
            if (imageView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                imageView = null;
            } else {
                imageView = imageView11;
            }
            ImageViewExtensionsKt.load(imageView, string, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            View view3 = this.statusBar;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusBar");
                view3 = null;
            }
            view3.setBackground(null);
            ConstraintLayout constraintLayout4 = this.clTitle;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clTitle");
                constraintLayout4 = null;
            }
            constraintLayout4.setBackground(null);
        }
        FrameLayout frameLayout = this.flOpenHotArea;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flOpenHotArea");
            frameLayout = null;
        }
        frameLayout.setOnClickListener(this);
        View view4 = this.bindTBTv;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindTBTv");
            view4 = null;
        }
        view4.setOnClickListener(this);
        LinearLayout linearLayout = this.llUseTips;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llUseTips");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(this);
        TextView textView3 = this.unionPayActionBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unionPayActionBtn");
            textView3 = null;
        }
        textView3.setOnClickListener(this);
        ImageView imageView12 = this.ivBack;
        if (imageView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
        } else {
            imageView2 = imageView12;
        }
        imageView2.setOnClickListener(this);
        handleBackBtn(boolValueOf);
        initPayChannelData();
        List<MemberInfo.PayChannelInfo> list = this.payChannelList;
        this.lastPayChannel = list;
        if (list != null) {
            addPayChannelView(list);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        super.initData();
        IConfigProvider iConfigProvider = (IConfigProvider) DRouter.build(IConfigProvider.class).getService(new Object[0]);
        if (iConfigProvider != null) {
            iConfigProvider.getGrandPromotionConfig();
        }
    }

    public final void initPayChannelData() {
        this.payChannelList = CollectionsKt__CollectionsKt.mutableListOf(new MemberInfo.PayChannelInfo(String.valueOf(R$drawable.ic_wx_pay), Resource.getString(R$string.member_code_wx_pay), Resource.getString(R$string.member_code_pay_tip), Resource.getString(R$string.member_code_wxpay_error), ConfigUtils.readStringConfig("wxpay_deep_link", ""), null), new MemberInfo.PayChannelInfo(String.valueOf(R$drawable.ic_ali_pay), Resource.getString(R$string.member_code_ali_pay), Resource.getString(R$string.member_code_pay_tip), Resource.getString(R$string.member_code_alipay_error), ConfigUtils.readStringConfig("alipay_deep_link", ""), null));
    }

    public final void handleBackBtn(Boolean showBackArrow) {
        if (showBackArrow == null) {
            return;
        }
        ImageView imageView = this.ivBack;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        super.startWork();
        observeTaoBaoBindStatus();
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(LoadingStartEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MembersFragment.startWork$lambda$4(this.f$0, (LoadingStartEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(LoadingEndEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MembersFragment.startWork$lambda$5(this.f$0, (LoadingEndEvent) obj);
            }
        }, 6, null);
    }

    public static final void startWork$lambda$4(MembersFragment this$0, LoadingStartEvent loadingStartEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BaseFragment.showLoading$default(this$0, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
    }

    public static final void startWork$lambda$5(MembersFragment this$0, LoadingEndEvent loadingEndEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hideLoading();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        updateScreenBrightness();
        forbiddenScreenshot();
        if (this.isMemberCodeShowing) {
            queryPaidMemberInfo();
            OrderProcessor.INSTANCE.startPoll(LifecycleOwnerKt.getLifecycleScope(this));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        BrightnessUtils brightnessUtils = BrightnessUtils.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        brightnessUtils.restoreLastBrightness(fragmentActivityRequireActivity);
        DeviceUtils.INSTANCE.resumeScreenshot(getActivity());
        OrderProcessor.INSTANCE.pausePoll();
    }

    public final void forbiddenScreenshot() {
        if (this.isMemberCodeShowing && isResumed()) {
            DeviceUtils.INSTANCE.forbiddenScreenshot(getActivity());
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return "Page_MemberCode";
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$queryPaidMemberInfo$1 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$queryPaidMemberInfo$1", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223951(Continuation<? super C223951> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MembersFragment.this.new C223951(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223951) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MemberViewModel viewModel = MembersFragment.this.getViewModel();
                this.label = 1;
                if (viewModel.queryPaidMemberInfo(this) == coroutine_suspended) {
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

    public final void queryPaidMemberInfo() {
        CoroutineExtensionsKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new C223951(null), 3, (Object) null);
    }

    public final void updateScreenBrightness() {
        if (this.isMemberCodeShowing && isResumed()) {
            BrightnessUtils.INSTANCE.updateScreenBrightness(requireActivity(), 0.8f);
        }
    }

    public static final void observeTaoBaoBindStatus$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void observeTaoBaoBindStatus() {
        LiveData<UserInfo> userLiveData = UserCenter.INSTANCE.getUserLiveData();
        final Function1<UserInfo, Unit> function1 = new Function1<UserInfo, Unit>() { // from class: com.tmall.campus.members.MembersFragment.observeTaoBaoBindStatus.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserInfo userInfo) {
                invoke2(userInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable UserInfo userInfo) {
                MembersFragment.this.updateUserBind(userInfo);
            }
        };
        userLiveData.observe(this, new Observer() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MembersFragment.observeTaoBaoBindStatus$lambda$6(function1, obj);
            }
        });
    }

    public final void updateUserBind(UserInfo userInfo) {
        TaobaoInfo taobaoInfo;
        if (userInfo != null && (taobaoInfo = userInfo.getTaobaoInfo()) != null && taobaoInfo.getTaoBaoNickName() != null) {
            View view = this.tbBindGuideView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tbBindGuideView");
                view = null;
            }
            ViewExtensionsKt.gone(view);
            if (loadMemberCodeInfo() != null) {
                return;
            }
        }
        showBindView();
        Unit unit = Unit.INSTANCE;
    }

    public final void showBindView() {
        View view = this.tbBindGuideView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tbBindGuideView");
            view = null;
        }
        ViewExtensionsKt.visible(view);
        View view2 = this.errorContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorContainer");
            view2 = null;
        }
        ViewExtensionsKt.gone(view2);
        View view3 = this.codeContainer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
            view3 = null;
        }
        ViewExtensionsKt.invisible(view3);
        clearTimer();
        showRefreshUI(null, false);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$loadMemberCodeInfo$1 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$loadMemberCodeInfo$1", m86453f = "MembersFragment.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS, 375}, m86456m = "invokeSuspend", m86457n = {"abilityAwait"}, m86458s = {"L$0"})
    public static final class C223901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C223901(Continuation<? super C223901> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C223901 c223901 = MembersFragment.this.new C223901(continuation);
            c223901.L$0 = obj;
            return c223901;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223901) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Deferred deferredAsync$default;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (!MembersFragment.this.isMemberCodeShowing) {
                    BaseFragment.showLoading$default(MembersFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                }
                Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new MembersFragment$loadMemberCodeInfo$1$codeResultAwait$1(MembersFragment.this, null), 2, null);
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new MembersFragment$loadMemberCodeInfo$1$abilityAwait$1(MembersFragment.this, null), 2, null);
                this.L$0 = deferredAsync$default;
                this.label = 1;
                if (deferredAsync$default2.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    MembersFragment.this.hideLoading();
                    MembersFragment.this.registerLiveDataObservables();
                    return Unit.INSTANCE;
                }
                deferredAsync$default = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            this.L$0 = null;
            this.label = 2;
            if (deferredAsync$default.await(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            MembersFragment.this.hideLoading();
            MembersFragment.this.registerLiveDataObservables();
            return Unit.INSTANCE;
        }
    }

    public final Job loadMemberCodeInfo() {
        return CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C223901(null), 2, (Object) null);
    }

    public static final void registerLiveDataObservables$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerLiveDataObservables() {
        MutableLiveData<MemberInfo> memberInfo = getViewModel().getMemberInfo();
        final Function1<MemberInfo, Unit> function1 = new Function1<MemberInfo, Unit>() { // from class: com.tmall.campus.members.MembersFragment.registerLiveDataObservables.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MemberInfo memberInfo2) {
                invoke2(memberInfo2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable MemberInfo memberInfo2) {
                MembersFragment.this.processMemberInfo(memberInfo2);
                MembersFragment.this.updatePayChannelView(memberInfo2);
            }
        };
        memberInfo.observe(this, new Observer() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MembersFragment.registerLiveDataObservables$lambda$8(function1, obj);
            }
        });
        MutableLiveData<PayAbilityInfo> payAbilityInfo = getViewModel().getPayAbilityInfo();
        final Function1<PayAbilityInfo, Unit> function12 = new Function1<PayAbilityInfo, Unit>() { // from class: com.tmall.campus.members.MembersFragment.registerLiveDataObservables.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PayAbilityInfo payAbilityInfo2) {
                invoke2(payAbilityInfo2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable PayAbilityInfo payAbilityInfo2) {
                MembersFragment.this.processPayAbility(payAbilityInfo2);
            }
        };
        payAbilityInfo.observe(this, new Observer() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MembersFragment.registerLiveDataObservables$lambda$9(function12, obj);
            }
        });
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(SignStatusChangeEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MembersFragment.registerLiveDataObservables$lambda$10(this.f$0, (SignStatusChangeEvent) obj);
            }
        }, 6, null);
        registerWebEvent();
        registerCampusChangeEvent();
        showAd();
        MutableLiveData<StoreMemberInfo> storeMemberInfo = getViewModel().getStoreMemberInfo();
        final Function1<StoreMemberInfo, Unit> function13 = new Function1<StoreMemberInfo, Unit>() { // from class: com.tmall.campus.members.MembersFragment.registerLiveDataObservables.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StoreMemberInfo storeMemberInfo2) {
                invoke2(storeMemberInfo2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(StoreMemberInfo storeMemberInfo2) {
                MembersFragment.this.updateMemberStatus(storeMemberInfo2);
                MembersFragment.this.reportChannel();
            }
        };
        storeMemberInfo.observe(this, new Observer() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MembersFragment.registerLiveDataObservables$lambda$11(function13, obj);
            }
        });
    }

    public static final void registerLiveDataObservables$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerLiveDataObservables$lambda$10(MembersFragment this$0, SignStatusChangeEvent signStatusChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default(this$0, (CoroutineContext) null, (CoroutineStart) null, new MembersFragment$registerLiveDataObservables$3$1(this$0, null), 3, (Object) null);
    }

    public static final void registerLiveDataObservables$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void updatePayChannelView(MemberInfo memberInfo) {
        List<MemberInfo.PayChannelInfo> list;
        initPayChannelData();
        if (memberInfo != null) {
            List<MemberInfo.PayChannelInfo> payChannelActivityList = memberInfo.getPayChannelActivityList();
            if (payChannelActivityList != null && (list = this.payChannelList) != null) {
                list.addAll(payChannelActivityList);
            }
            if (Intrinsics.areEqual(this.lastPayChannel, this.payChannelList)) {
                return;
            }
            LinearLayoutCompat linearLayoutCompat = this.llPayGuide;
            if (linearLayoutCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llPayGuide");
                linearLayoutCompat = null;
            }
            linearLayoutCompat.removeAllViews();
            List<MemberInfo.PayChannelInfo> list2 = this.payChannelList;
            if (list2 != null) {
                addPayChannelView(list2);
            }
            this.lastPayChannel = this.payChannelList;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void addPayChannelView(List<MemberInfo.PayChannelInfo> list) {
        TextView textView;
        String icon;
        int size;
        LinearLayoutCompat linearLayoutCompat;
        LinearLayoutCompat linearLayoutCompat2;
        String desc;
        String name;
        final int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final MemberInfo.PayChannelInfo payChannelInfo = (MemberInfo.PayChannelInfo) obj;
            Context context = getContext();
            View viewInflate = context != null ? View.inflate(context, R$layout.item_member_pay_method, null) : null;
            if (viewInflate != null) {
                ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_pay);
                TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_pay);
                TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_use_tip);
                View viewFindViewById = viewInflate.findViewById(R$id.view_gap);
                if (i == PaymentMode.WXPAY.getIndex()) {
                    imageView.setImageDrawable(Resource.INSTANCE.getDrawable(R$drawable.ic_wx_pay));
                } else if (i == PaymentMode.ALIPAY.getIndex()) {
                    imageView.setImageDrawable(Resource.INSTANCE.getDrawable(R$drawable.ic_ali_pay));
                } else {
                    if (payChannelInfo == null || (icon = payChannelInfo.getIcon()) == null) {
                        textView = textView3;
                    } else {
                        Intrinsics.checkNotNull(imageView);
                        textView = textView3;
                        ImageViewExtensionsKt.load(imageView, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    }
                    textView.setTextColor(Resource.INSTANCE.getColor(R$color.union_pay_highlight_keyword));
                    if (payChannelInfo != null && (name = payChannelInfo.getName()) != null) {
                        textView2.setText(name);
                    }
                    if (payChannelInfo != null && (desc = payChannelInfo.getDesc()) != null) {
                        textView.setText(desc);
                    }
                    viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MembersFragment.addPayChannelView$lambda$21$lambda$20$lambda$19(this.f$0, payChannelInfo, i, view);
                        }
                    });
                    size = list.size() - 1;
                    Intrinsics.checkNotNull(viewFindViewById);
                    if (i != size) {
                        ViewExtensionsKt.gone(viewFindViewById);
                    } else {
                        ViewExtensionsKt.visible(viewFindViewById);
                    }
                    linearLayoutCompat = this.llPayGuide;
                    if (linearLayoutCompat != null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llPayGuide");
                        linearLayoutCompat2 = null;
                    } else {
                        linearLayoutCompat2 = linearLayoutCompat;
                    }
                    linearLayoutCompat2.addView(viewInflate);
                }
                textView = textView3;
                if (payChannelInfo != null) {
                    textView2.setText(name);
                }
                if (payChannelInfo != null) {
                    textView.setText(desc);
                }
                viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MembersFragment.addPayChannelView$lambda$21$lambda$20$lambda$19(this.f$0, payChannelInfo, i, view);
                    }
                });
                size = list.size() - 1;
                Intrinsics.checkNotNull(viewFindViewById);
                if (i != size) {
                }
                linearLayoutCompat = this.llPayGuide;
                if (linearLayoutCompat != null) {
                }
                linearLayoutCompat2.addView(viewInflate);
            }
            i = i2;
        }
    }

    public static final void addPayChannelView$lambda$21$lambda$20$lambda$19(MembersFragment this$0, MemberInfo.PayChannelInfo payChannelInfo, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toPay(payChannelInfo, i);
    }

    public final void registerWebEvent() {
        StandardEventDispatcher.INSTANCE.registerEventListener("PaymentMethodStatusDidChange", new Function1<String, Unit>() { // from class: com.tmall.campus.members.MembersFragment.registerWebEvent.1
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
                MembersFragment.this.onPayStatusChanged(str);
            }
        });
    }

    private final void registerCampusChangeEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(CampusChangeEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda13
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MembersFragment.registerCampusChangeEvent$lambda$22(this.f$0, (CampusChangeEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerCampusChangeEvent$lambda$22(MembersFragment this$0, CampusChangeEvent campusChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default(this$0, (CoroutineContext) null, (CoroutineStart) null, new MembersFragment$registerCampusChangeEvent$1$1(this$0, null), 3, (Object) null);
    }

    public final void showBindUnionPayGuideDialog() {
        ConfirmDialog onDismissListener = ConfirmDialog.INSTANCE.create(getString(R$string.union_pay_guide_title), getString(R$string.union_pay_guide_content), getString(R$string.union_pay_guide_activate_btn), getString(R$string.btn_cancel)).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.members.MembersFragment.showBindUnionPayGuideDialog.1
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
                    MembersFragment.this.activeUnionPayFlow();
                }
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        onDismissListener.show(childFragmentManager, "UnionPayGuideDialog");
    }

    public final void onPayStatusChanged(String params) {
        if (AppInfo.INSTANCE.isDebug()) {
            ToastUtils.showToast$default("收到前端发送的支付状态变更事件: " + params, 0, 2, null);
        }
        if (Intrinsics.areEqual(JSON.parseObject(params).get("quickPayment"), "opened")) {
            showBindUnionPayGuideDialog();
        }
        CoroutineExtensionsKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new C223921(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$onPayStatusChanged$1 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$onPayStatusChanged$1", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {465}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223921(Continuation<? super C223921> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MembersFragment.this.new C223921(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MemberViewModel viewModel = MembersFragment.this.getViewModel();
                this.label = 1;
                if (viewModel.getPayAbility(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFullScreenLoading() {
        FullScreenLoadingDialogFragment fullScreenLoadingDialogFragment;
        this.fullScreenLoadingDialog = FullScreenLoadingDialogFragment.INSTANCE.newInstance();
        FragmentManager fragmentManagerSafeGetChildFragmentManager = safeGetChildFragmentManager();
        if (fragmentManagerSafeGetChildFragmentManager == null || (fullScreenLoadingDialogFragment = this.fullScreenLoadingDialog) == null) {
            return;
        }
        fullScreenLoadingDialogFragment.show(fragmentManagerSafeGetChildFragmentManager, "MembersFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissFullScreenLoading() {
        FullScreenLoadingDialogFragment fullScreenLoadingDialogFragment = this.fullScreenLoadingDialog;
        if (fullScreenLoadingDialogFragment != null) {
            fullScreenLoadingDialogFragment.dismiss();
        }
    }

    public final void activeUnionPayFlow() {
        if (!InstallAppUtil.INSTANCE.isAppInstalled(Resource.getString(com.tmall.campus.p1499ui.R$string.union_pay_package_name))) {
            UnionPayProcessor.INSTANCE.showUnionPayGuideDialog(getContext(), safeGetChildFragmentManager());
            return;
        }
        Context context = getContext();
        if (context != null) {
            showFullScreenLoading();
            CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new MembersFragment$activeUnionPayFlow$1$1(context, this, null), 2, (Object) null);
            dismissFullScreenLoading();
        }
    }

    public final FragmentManager safeGetChildFragmentManager() {
        if (!FragmentExtensionsKt.isAlive(this) || isStateSaved()) {
            return null;
        }
        return getChildFragmentManager();
    }

    public final void processPayAbility(PayAbilityInfo info) {
        if (info == null) {
            return;
        }
        Boolean showQuickPay = info.getShowQuickPay();
        if (showQuickPay == null || !showQuickPay.booleanValue()) {
            disableQuickPayModule();
            return;
        }
        View view = this.quickPayLineView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayLineView");
            view = null;
        }
        ViewExtensionsKt.visible(view);
        View view3 = this.quickPayContainer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayContainer");
            view3 = null;
        }
        ViewExtensionsKt.visible(view3);
        Boolean quickPayActivated = info.getQuickPayActivated();
        boolean zBooleanValue = quickPayActivated != null ? quickPayActivated.booleanValue() : false;
        SuggestedActivateItem suggestedActivateItem = info.getSuggestedActivateItem();
        if (!zBooleanValue) {
            showQuickPayNotActivated();
            return;
        }
        if (suggestedActivateItem == null) {
            View view4 = this.unionPayContainer;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unionPayContainer");
            } else {
                view2 = view4;
            }
            ViewExtensionsKt.gone(view2);
        } else {
            View view5 = this.unionPayContainer;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unionPayContainer");
                view5 = null;
            }
            ViewExtensionsKt.visible(view5);
            String icon = suggestedActivateItem.getIcon();
            String actionText = suggestedActivateItem.getActionText();
            String text = suggestedActivateItem.getText();
            if (icon == null || icon.length() == 0) {
                ImageView imageView = this.unionPayIv;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unionPayIv");
                    imageView = null;
                }
                ViewExtensionsKt.gone(imageView);
            } else {
                ImageView imageView2 = this.unionPayIv;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unionPayIv");
                    imageView2 = null;
                }
                ViewExtensionsKt.visible(imageView2);
                ImageView imageView3 = this.unionPayIv;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unionPayIv");
                    imageView3 = null;
                }
                ImageViewExtensionsKt.load(imageView3, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            TextView textView = this.unionPayTitleTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unionPayTitleTv");
                textView = null;
            }
            textView.setText(text);
            TextView textView2 = this.unionPayActionBtn;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unionPayActionBtn");
                textView2 = null;
            }
            textView2.setText(actionText);
            TextView textView3 = this.unionPayActionBtn;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unionPayActionBtn");
            } else {
                view2 = textView3;
            }
            ViewExtensionsKt.setOnThrottleClickListener(view2, new Function0<Unit>() { // from class: com.tmall.campus.members.MembersFragment.processPayAbility.1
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
                    MembersFragment.this.activeUnionPayFlow();
                }
            });
        }
        showQuickPayActivated(info);
    }

    public final void disableQuickPayModule() {
        View view = this.quickPayContainer;
        TextView textView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayContainer");
            view = null;
        }
        ViewExtensionsKt.gone(view);
        TextView textView2 = this.quickPayTipsTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayTipsTv");
            textView2 = null;
        }
        ViewExtensionsKt.gone(textView2);
        View view2 = this.unionPayContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unionPayContainer");
            view2 = null;
        }
        ViewExtensionsKt.gone(view2);
        View view3 = this.quickPayLineView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayLineView");
            view3 = null;
        }
        ViewExtensionsKt.gone(view3);
        TextView textView3 = this.paySettingBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paySettingBtn");
            textView3 = null;
        }
        ViewExtensionsKt.gone(textView3);
        TextView textView4 = this.memberCodeTitleTv;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memberCodeTitleTv");
        } else {
            textView = textView4;
        }
        ViewExtensionsKt.gone(textView);
    }

    public final void showQuickPayNotActivated() {
        TextView textView = this.paySettingBtn;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paySettingBtn");
            textView = null;
        }
        ViewExtensionsKt.gone(textView);
        TextView textView2 = this.memberCodeTitleTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memberCodeTitleTv");
            textView2 = null;
        }
        ViewExtensionsKt.gone(textView2);
        View view2 = this.unionPayContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unionPayContainer");
            view2 = null;
        }
        ViewExtensionsKt.gone(view2);
        ImageView imageView = this.quickPayIv;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayIv");
            imageView = null;
        }
        imageView.setImageResource(R$drawable.ic_quick_payment);
        TextView textView3 = this.quickPayTitleTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayTitleTv");
            textView3 = null;
        }
        textView3.setText(getString(R$string.open_campus_quick_payment));
        TextView textView4 = this.quickPaySubtitleTv;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPaySubtitleTv");
            textView4 = null;
        }
        textView4.setText(getString(R$string.open_quick_payment_tooltip));
        TextView textView5 = this.quickPayTipsTv;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayTipsTv");
            textView5 = null;
        }
        ViewExtensionsKt.visible(textView5);
        TextView textView6 = this.quickPayActionBtn;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayActionBtn");
            textView6 = null;
        }
        ViewExtensionsKt.visible(textView6);
        TextView textView7 = this.badgeTv;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("badgeTv");
            textView7 = null;
        }
        ViewExtensionsKt.gone(textView7);
        View view3 = this.quickPayContainer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayContainer");
        } else {
            view = view3;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                MembersFragment.showQuickPayNotActivated$lambda$25(this.f$0, view4);
            }
        });
    }

    public static final void showQuickPayNotActivated$lambda$25(MembersFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.activeQuickPayFlow();
    }

    public final void activeQuickPayFlow() {
        String string = getString(R$string.active_quick_pay_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.active_quick_pay_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R$string.btn_activated);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R$string.btn_cancel);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to(getString(R$string.protocol_keyword_quick_pay), ConfigUtils.readStringConfig("quick_pay_service_url", "")));
        String string5 = getString(R$string.active_quick_pay_protocol);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = getString(R$string.protocol_keyword_color);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        ProtocolConfirmDialog protocolConfirmDialogNewInstance = ProtocolConfirmDialog.INSTANCE.newInstance(string, string2, string3, string4, new ProtocolConfirmDialog.ProtocolInfo(string5, mapMapOf, string6));
        protocolConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.members.MembersFragment.activeQuickPayFlow.1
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
                    MembersFragment.this.openActiveQuickPay();
                }
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        protocolConfirmDialogNewInstance.show(childFragmentManager, "MembersFragment");
    }

    public final void openPaySettings() {
        RouterExtensionsKt.openWebViewUrl(this, ConfigUtils.readStringConfig(AppInfo.INSTANCE.getEnv() == 0 ? "pay_settings_url" : "pay_settings_url_pre", ""));
    }

    public final void openQuickPaySettings() {
        RouterExtensionsKt.openWebViewUrl(this, ConfigUtils.readStringConfig(AppInfo.INSTANCE.getEnv() == 0 ? "quick_pay_settings_url" : "quick_pay_settings_url_pre", ""));
    }

    public final void openActiveQuickPay() {
        RouterExtensionsKt.openWebViewUrl(this, ConfigUtils.readStringConfig(AppInfo.INSTANCE.getEnv() == 0 ? "quick_pay_active_url" : "quick_pay_active_url_pre", ""));
    }

    public final void showQuickPayActivated(final PayAbilityInfo info) {
        String str;
        View view;
        TextView textView = this.paySettingBtn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paySettingBtn");
            textView = null;
        }
        ViewExtensionsKt.visible(textView);
        TextView textView2 = this.memberCodeTitleTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memberCodeTitleTv");
            textView2 = null;
        }
        ViewExtensionsKt.visible(textView2);
        TextView textView3 = this.quickPayTipsTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayTipsTv");
            textView3 = null;
        }
        ViewExtensionsKt.gone(textView3);
        TextView textView4 = this.quickPayActionBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayActionBtn");
            textView4 = null;
        }
        ViewExtensionsKt.gone(textView4);
        TextView textView5 = this.memberCodeTitleTv;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memberCodeTitleTv");
            textView5 = null;
        }
        textView5.setText(getString(R$string.quick_pay_activated_title));
        TextView textView6 = this.paySettingBtn;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paySettingBtn");
            textView6 = null;
        }
        textView6.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MembersFragment.showQuickPayActivated$lambda$26(this.f$0, view2);
            }
        });
        PayMethodInfo selectedPayMethod = info.getSelectedPayMethod();
        if (selectedPayMethod == null) {
            ImageView imageView = this.quickPayIv;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickPayIv");
                imageView = null;
            }
            imageView.setImageResource(R$drawable.ic_quick_payment);
            TextView textView7 = this.quickPayTitleTv;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickPayTitleTv");
                textView7 = null;
            }
            textView7.setText(getString(R$string.quick_pay_activated));
            TextView textView8 = this.quickPaySubtitleTv;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickPaySubtitleTv");
                textView8 = null;
            }
            textView8.setText(getString(R$string.bind_payment_method_tooltip));
            TextView textView9 = this.badgeTv;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("badgeTv");
                textView9 = null;
            }
            ViewExtensionsKt.gone(textView9);
            View view2 = this.quickPayContainer;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickPayContainer");
                view = null;
            } else {
                view = view2;
            }
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    MembersFragment.showQuickPayActivated$lambda$27(info, this, view3);
                }
            });
            return;
        }
        String selectedIcon = selectedPayMethod.getSelectedIcon();
        String title = selectedPayMethod.getTitle();
        if (selectedIcon == null || selectedIcon.length() == 0) {
            str = title;
            ImageView imageView2 = this.quickPayIv;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickPayIv");
                imageView2 = null;
            }
            ViewExtensionsKt.gone(imageView2);
        } else {
            ImageView imageView3 = this.quickPayIv;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickPayIv");
                imageView3 = null;
            }
            str = title;
            ImageViewExtensionsKt.load(imageView3, selectedIcon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        TextView textView10 = this.quickPayTitleTv;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayTitleTv");
            textView10 = null;
        }
        textView10.setText(str);
        TextView textView11 = this.quickPaySubtitleTv;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPaySubtitleTv");
            textView11 = null;
        }
        textView11.setText(getString(R$string.pay_method_subtitle));
        View view3 = this.quickPayContainer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayContainer");
            view3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view3, new Function0<Unit>() { // from class: com.tmall.campus.members.MembersFragment.showQuickPayActivated.3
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
                MembersFragment.this.showPayMethodListDialog();
            }
        });
        MutableLiveData<String> promotionStr = getViewModel().getPromotionStr();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.tmall.campus.members.MembersFragment.showQuickPayActivated.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str2) {
                TextView textView12 = null;
                if (str2 == null || str2.length() == 0) {
                    TextView textView13 = MembersFragment.this.badgeTv;
                    if (textView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("badgeTv");
                    } else {
                        textView12 = textView13;
                    }
                    ViewExtensionsKt.gone(textView12);
                    return;
                }
                TextView textView14 = MembersFragment.this.badgeTv;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("badgeTv");
                    textView14 = null;
                }
                textView14.setText(str2);
                TextView textView15 = MembersFragment.this.badgeTv;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("badgeTv");
                } else {
                    textView12 = textView15;
                }
                ViewExtensionsKt.visible(textView12);
            }
        };
        promotionStr.observe(this, new Observer() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MembersFragment.showQuickPayActivated$lambda$28(function1, obj);
            }
        });
        CoroutineExtensionsKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new C224065(selectedPayMethod, null), 3, (Object) null);
    }

    public static final void showQuickPayActivated$lambda$26(MembersFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.openPaySettings();
    }

    public static final void showQuickPayActivated$lambda$27(PayAbilityInfo info, MembersFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(info, "$info");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(info.getHasPayMethod(), Boolean.TRUE)) {
            this$0.showPayMethodListDialog();
        } else {
            this$0.openQuickPaySettings();
        }
    }

    public static final void showQuickPayActivated$lambda$28(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$showQuickPayActivated$5 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$showQuickPayActivated$5", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224065 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PayMethodInfo $selectedPayMethod;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224065(PayMethodInfo payMethodInfo, Continuation<? super C224065> continuation) {
            super(2, continuation);
            this.$selectedPayMethod = payMethodInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MembersFragment.this.new C224065(this.$selectedPayMethod, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224065) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MemberViewModel viewModel = MembersFragment.this.getViewModel();
                String id = this.$selectedPayMethod.getId();
                String type = this.$selectedPayMethod.getType();
                this.label = 1;
                if (viewModel.loadPromotion(id, type, this) == coroutine_suspended) {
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

    public final void showPayMethodListDialog() {
        Dialog dialog;
        PayMethodDialog payMethodDialog = this.payMethodListDialog;
        if (payMethodDialog == null || (dialog = payMethodDialog.getDialog()) == null || !dialog.isShowing()) {
            CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C224031(null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$showPayMethodListDialog$1 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$showPayMethodListDialog$1", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {662}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C224031(Continuation<? super C224031> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MembersFragment.this.new C224031(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            PayMethodDialog payMethodDialog;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MembersFragment.this.showFullScreenLoading();
                MemberViewModel viewModel = MembersFragment.this.getViewModel();
                this.label = 1;
                obj = viewModel.getPayMethodList(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PayMethodListInfo payMethodListInfo = (PayMethodListInfo) obj;
            MembersFragment.this.dismissFullScreenLoading();
            if (payMethodListInfo != null) {
                PayMethodDialog payMethodDialog2 = MembersFragment.this.payMethodListDialog;
                if (payMethodDialog2 != null) {
                    payMethodDialog2.dismiss();
                }
                MembersFragment.this.payMethodListDialog = PayMethodDialog.INSTANCE.create(payMethodListInfo);
                PayMethodDialog payMethodDialog3 = MembersFragment.this.payMethodListDialog;
                if (payMethodDialog3 != null) {
                    final MembersFragment membersFragment = MembersFragment.this;
                    payMethodDialog3.setEmptyGuideClickListener(new Function1<PayMethodInfo, Unit>() { // from class: com.tmall.campus.members.MembersFragment.showPayMethodListDialog.1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(PayMethodInfo payMethodInfo) {
                            invoke2(payMethodInfo);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull PayMethodInfo it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (Intrinsics.areEqual(it.getType(), "UNION_PAY")) {
                                if (!InstallAppUtil.INSTANCE.isAppInstalled(Resource.getString(com.tmall.campus.p1499ui.R$string.union_pay_package_name))) {
                                    UnionPayProcessor.INSTANCE.showUnionPayGuideDialog(membersFragment.getContext(), membersFragment.safeGetChildFragmentManager());
                                } else {
                                    DeepLinkUtils.INSTANCE.openDeepLink("upwallet://", membersFragment.getActivity());
                                }
                            }
                            PayMethodDialog payMethodDialog4 = membersFragment.payMethodListDialog;
                            if (payMethodDialog4 != null) {
                                payMethodDialog4.dismiss();
                            }
                        }
                    });
                }
                PayMethodDialog payMethodDialog4 = MembersFragment.this.payMethodListDialog;
                if (payMethodDialog4 != null) {
                    final MembersFragment membersFragment2 = MembersFragment.this;
                    payMethodDialog4.setOnPayMethodChangeListener(new OnPayMethodChangeListener() { // from class: com.tmall.campus.members.MembersFragment.showPayMethodListDialog.1.2
                        @Override // com.tmall.campus.members.paymethod.OnPayMethodChangeListener
                        public void onPayMethodChange(@NotNull PayMethodInfo info) {
                            Intrinsics.checkNotNullParameter(info, "info");
                            membersFragment2.updateSelectPaymentMethod(info);
                            PayMethodDialog payMethodDialog5 = membersFragment2.payMethodListDialog;
                            if (payMethodDialog5 != null) {
                                payMethodDialog5.dismiss();
                            }
                        }
                    });
                }
                FragmentManager fragmentManagerSafeGetChildFragmentManager = MembersFragment.this.safeGetChildFragmentManager();
                if (fragmentManagerSafeGetChildFragmentManager != null && (payMethodDialog = MembersFragment.this.payMethodListDialog) != null) {
                    payMethodDialog.show(fragmentManagerSafeGetChildFragmentManager, "PayMethodListDialog");
                }
                return Unit.INSTANCE;
            }
            String string = MembersFragment.this.getString(R$string.pay_method_get_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
            return Unit.INSTANCE;
        }
    }

    public final void updateSelectPaymentMethod(PayMethodInfo info) {
        String title = info.getTitle();
        TextView textView = this.quickPayTitleTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayTitleTv");
            textView = null;
        }
        textView.setText(title);
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C224091(info, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$updateSelectPaymentMethod$1 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$updateSelectPaymentMethod$1", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {SecExceptionCode.SEC_ERROR_SIGNATURE_NONSUPPORTED_SIGN_TYPE, 699}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PayMethodInfo $info;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224091(PayMethodInfo payMethodInfo, Continuation<? super C224091> continuation) {
            super(2, continuation);
            this.$info = payMethodInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MembersFragment.this.new C224091(this.$info, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MemberViewModel viewModel = MembersFragment.this.getViewModel();
                String id = this.$info.getId();
                String type = this.$info.getType();
                this.label = 1;
                if (viewModel.selectPayMethod(id, type, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            MemberViewModel viewModel2 = MembersFragment.this.getViewModel();
            String id2 = this.$info.getId();
            String type2 = this.$info.getType();
            this.label = 2;
            if (viewModel2.loadPromotion(id2, type2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    private final void showAd() {
        AdNode adNode = AdNode.MEMBER;
        String node = adNode.getNode();
        AdConfigNode adConfigNode = AdConfigNode.MEMBER;
        String adid$default = CampusAd.getAdid$default(node, adConfigNode.getProgramNode(), null, null, 12, null);
        ViewGroup viewGroup = null;
        if (adid$default == null || adid$default.length() == 0) {
            ViewGroup viewGroup2 = this.adContainer;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adContainer");
            } else {
                viewGroup = viewGroup2;
            }
            ViewExtensionsKt.gone(viewGroup);
            return;
        }
        ViewGroup viewGroup3 = this.adContainer;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adContainer");
            viewGroup3 = null;
        }
        ViewExtensionsKt.visible(viewGroup3);
        ViewGroup viewGroup4 = this.adContainer;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adContainer");
            viewGroup4 = null;
        }
        Context context = viewGroup4.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ViewGroup viewGroup5 = this.adContainer;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adContainer");
        } else {
            viewGroup = viewGroup5;
        }
        CampusAd.showMixAd(context, viewGroup, adNode.getNode(), adConfigNode.getProgramNode(), new Function1<Boolean, Unit>() { // from class: com.tmall.campus.members.MembersFragment.showAd.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                ViewGroup viewGroup6 = null;
                if (z) {
                    ProgramConfigUtils.handleCloseStatus$default(AdConfigNode.MEMBER.getProgramNode(), null, 2, null);
                }
                ViewGroup viewGroup7 = MembersFragment.this.adContainer;
                if (viewGroup7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adContainer");
                } else {
                    viewGroup6 = viewGroup7;
                }
                ViewExtensionsKt.gone(viewGroup6);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        View view = this.bindTBTv;
        FrameLayout frameLayout = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindTBTv");
            view = null;
        }
        if (Intrinsics.areEqual(v, view)) {
            bindTB();
            return;
        }
        LinearLayout linearLayout = this.llUseTips;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llUseTips");
            linearLayout = null;
        }
        if (Intrinsics.areEqual(v, linearLayout)) {
            showUseTipDialog();
            return;
        }
        TextView textView = this.unionPayActionBtn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unionPayActionBtn");
            textView = null;
        }
        if (Intrinsics.areEqual(v, textView)) {
            showPayMethodListDialog();
            return;
        }
        ImageView imageView = this.ivBack;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView = null;
        }
        if (Intrinsics.areEqual(v, imageView)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.flOpenHotArea;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flOpenHotArea");
        } else {
            frameLayout = frameLayout2;
        }
        if (Intrinsics.areEqual(v, frameLayout)) {
            openPaidMember();
        }
    }

    public final void bindTB() {
        UserCenter userCenter = UserCenter.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        userCenter.bindTaoBao(fragmentActivityRequireActivity, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.members.MembersFragment.bindTB.1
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
                if (i != 0) {
                    return;
                }
                MembersFragment.this.autoRefresh();
            }
        });
    }

    public final void showUseTipDialog() {
        Logger.viewClick$default(Logger.INSTANCE, "Page_MemberCode", BlockEnum.MEMBERCODE_PAGE_COUPON_GUIDE.getBlock(), null, 4, null);
        UseTipDialogFragment useTipDialogFragmentNewInstance$default = UseTipDialogFragment.Companion.newInstance$default(UseTipDialogFragment.INSTANCE, null, 1, null);
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        useTipDialogFragmentNewInstance$default.show(parentFragmentManager, (String) null);
    }

    public final void toPay(MemberInfo.PayChannelInfo payChannelInfo, int index) {
        String block;
        String jumpFailTip;
        if (index == PaymentMode.WXPAY.getIndex()) {
            block = BlockEnum.MEMBERCODE_PAGE_WECHAT_PAY.getBlock();
        } else {
            block = index == PaymentMode.ALIPAY.getIndex() ? BlockEnum.MEMBERCODE_PAGE_ALIPAY.getBlock() : BlockEnum.MEMBERCODE_PAGE_PAY_CHANNEL.getBlock();
        }
        HashMap map = new HashMap();
        if (payChannelInfo != null) {
            String name = payChannelInfo.getName();
            if (name != null) {
                map.put("name", name);
            }
            Logger.INSTANCE.viewClick("Page_MemberCode", block, map);
            PayChannelTracker payChannelTracker = PayChannelTracker.INSTANCE;
            String[] strArr = new String[2];
            String name2 = payChannelInfo.getName();
            if (name2 == null) {
                name2 = "";
            }
            strArr[0] = name2;
            String jumpUrl = payChannelInfo.getJumpUrl();
            strArr[1] = jumpUrl != null ? jumpUrl : "";
            payChannelTracker.report(strArr);
            String jumpUrl2 = payChannelInfo.getJumpUrl();
            if (jumpUrl2 == null || DeepLinkUtils.INSTANCE.openDeepLink(jumpUrl2, getActivity()) == null || (jumpFailTip = payChannelInfo.getJumpFailTip()) == null) {
                return;
            }
            ToastUtils.showToast$default(jumpFailTip, 0, 2, null);
        }
    }

    public final void openPaidMember() {
        String str = this.openPaidMemberUrl;
        if (str != null) {
            Logger.INSTANCE.viewClick("Page_MemberCode", BlockEnum.STOREMODULE_PAID_MEMBER_ENTRANCE.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, str));
            RouterExtensionsKt.openPage(this, str);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$autoRefresh$1 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$autoRefresh$1", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {766}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223881(Continuation<? super C223881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MembersFragment.this.new C223881(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(MembersFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                MemberViewModel viewModel = MembersFragment.this.getViewModel();
                this.label = 1;
                if (viewModel.refresh(false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Logger.d$default(Logger.INSTANCE, "MembersFragment", "start refresh", null, 4, null);
            return Unit.INSTANCE;
        }
    }

    public final Job autoRefresh() {
        return CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C223881(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$processMemberInfo$1 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$processMemberInfo$1", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MemberInfo $memberInfo;
        int label;
        final /* synthetic */ MembersFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223931(MemberInfo memberInfo, MembersFragment membersFragment, Continuation<? super C223931> continuation) {
            super(2, continuation);
            this.$memberInfo = memberInfo;
            this.this$0 = membersFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223931(this.$memberInfo, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MemberInfo memberInfo = this.$memberInfo;
            if (memberInfo != null) {
                this.this$0.showMemberCode(memberInfo);
                return Unit.INSTANCE;
            }
            final MembersFragment membersFragment = this.this$0;
            membersFragment.showMemberCodeError(new Function0<Unit>() { // from class: com.tmall.campus.members.MembersFragment.processMemberInfo.1.1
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
                    membersFragment.autoRefresh();
                }
            });
            this.this$0.hideLoading();
            return Unit.INSTANCE;
        }
    }

    public final Job processMemberInfo(MemberInfo memberInfo) {
        return CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C223931(memberInfo, this, null), 2, (Object) null);
    }

    public final void showMemberCodeError(final Function0<Unit> refreshCallback) {
        View view = this.errorContainer;
        TextView textView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorContainer");
            view = null;
        }
        ViewExtensionsKt.visible(view);
        View view2 = this.codeContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
            view2 = null;
        }
        ViewExtensionsKt.invisible(view2);
        View view3 = this.tbBindGuideView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tbBindGuideView");
            view3 = null;
        }
        ViewExtensionsKt.gone(view3);
        showRefreshUI(null, false);
        TextView textView2 = this.refreshBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshBtn");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.members.MembersFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                MembersFragment.showMemberCodeError$lambda$34(refreshCallback, view4);
            }
        });
        this.isMemberCodeShowing = false;
        hideLoading();
        updateScreenBrightness();
    }

    public static final void showMemberCodeError$lambda$34(Function0 refreshCallback, View view) {
        Intrinsics.checkNotNullParameter(refreshCallback, "$refreshCallback");
        refreshCallback.invoke();
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$showMemberCode$1 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$showMemberCode$1", m86453f = "MembersFragment.kt", m86454i = {1, 1, 2, 3}, m86455l = {797, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, 810}, m86456m = "invokeSuspend", m86457n = {"$this$launch", "code", "$this$launch", "$this$launch"}, m86458s = {"L$0", "L$1", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nMembersFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembersFragment.kt\ncom/tmall/campus/members/MembersFragment$showMemberCode$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,985:1\n1#2:986\n*E\n"})
    public static final class C224021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MemberInfo $memberInfo;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ MembersFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224021(MemberInfo memberInfo, MembersFragment membersFragment, Continuation<? super C224021> continuation) {
            super(2, continuation);
            this.$memberInfo = memberInfo;
            this.this$0 = membersFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C224021 c224021 = new C224021(this.$memberInfo, this.this$0, continuation);
            c224021.L$0 = obj;
            return c224021;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224021) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x00e0 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00e1  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00ef  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineScope coroutineScope;
            String memberCode;
            CoroutineScope coroutineScope2;
            CoroutineScope coroutineScope3;
            MainCoroutineDispatcher main;
            AnonymousClass4 anonymousClass4;
            CoroutineScope coroutineScope4;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                MemberInfo memberInfo = this.$memberInfo;
                memberCode = memberInfo != null ? memberInfo.getMemberCode() : null;
                if (memberCode != null && memberCode.length() != 0) {
                    this.this$0.isMemberCodeShowing = true;
                    this.this$0.queryPaidMemberInfo();
                    MembersFragment membersFragment = this.this$0;
                    ImageView imageView = membersFragment.qrCodeIv;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCodeIv");
                        imageView = null;
                    }
                    Bitmap bitmapCreateQRCode = membersFragment.createQRCode(memberCode, imageView.getWidth());
                    if (bitmapCreateQRCode != null) {
                        MembersFragment membersFragment2 = this.this$0;
                        this.L$0 = coroutineScope;
                        this.L$1 = memberCode;
                        this.label = 2;
                        if (membersFragment2.updateQRCode(bitmapCreateQRCode, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        coroutineScope2 = coroutineScope;
                        coroutineScope = coroutineScope2;
                    }
                } else {
                    MainCoroutineDispatcher main2 = Dispatchers.getMain();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main2, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        coroutineScope4 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        this.this$0.subscribeRefreshTask();
                        if (this.this$0.isResumed()) {
                            OrderProcessor.INSTANCE.startPoll(coroutineScope4);
                        }
                        return Unit.INSTANCE;
                    }
                    coroutineScope3 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = coroutineScope3;
                    main = Dispatchers.getMain();
                    anonymousClass4 = new AnonymousClass4(this.this$0, this.$memberInfo, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = null;
                    this.label = 4;
                    if (BuildersKt.withContext(main, anonymousClass4, this) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope4 = coroutineScope;
                    this.this$0.subscribeRefreshTask();
                    if (this.this$0.isResumed()) {
                    }
                    return Unit.INSTANCE;
                }
                memberCode = (String) this.L$1;
                coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope2;
            }
            MembersFragment membersFragment3 = this.this$0;
            ImageView imageView2 = membersFragment3.barCodeIv;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("barCodeIv");
                imageView2 = null;
            }
            int width = imageView2.getWidth();
            ImageView imageView3 = this.this$0.barCodeIv;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("barCodeIv");
                imageView3 = null;
            }
            Bitmap bitmapCreateBarCode = membersFragment3.createBarCode(memberCode, width, imageView3.getHeight());
            if (bitmapCreateBarCode != null) {
                MembersFragment membersFragment4 = this.this$0;
                this.L$0 = coroutineScope;
                this.L$1 = null;
                this.label = 3;
                if (membersFragment4.updateBarCode(bitmapCreateBarCode, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope3 = coroutineScope;
                coroutineScope = coroutineScope3;
            }
            main = Dispatchers.getMain();
            anonymousClass4 = new AnonymousClass4(this.this$0, this.$memberInfo, null);
            this.L$0 = coroutineScope;
            this.L$1 = null;
            this.label = 4;
            if (BuildersKt.withContext(main, anonymousClass4, this) != coroutine_suspended) {
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$showMemberCode$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MembersFragment.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$showMemberCode$1$1", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MembersFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MembersFragment membersFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = membersFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                final MembersFragment membersFragment = this.this$0;
                membersFragment.showMemberCodeError(new Function0<Unit>() { // from class: com.tmall.campus.members.MembersFragment.showMemberCode.1.1.1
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
                        membersFragment.autoRefresh();
                    }
                });
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$showMemberCode$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: MembersFragment.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$showMemberCode$1$4", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MemberInfo $memberInfo;
            int label;
            final /* synthetic */ MembersFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(MembersFragment membersFragment, MemberInfo memberInfo, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = membersFragment;
                this.$memberInfo = memberInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, this.$memberInfo, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    View view = this.this$0.errorContainer;
                    View view2 = null;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("errorContainer");
                        view = null;
                    }
                    ViewExtensionsKt.gone(view);
                    View view3 = this.this$0.codeContainer;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
                        view3 = null;
                    }
                    ViewExtensionsKt.visible(view3);
                    View view4 = this.this$0.tbBindGuideView;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tbBindGuideView");
                    } else {
                        view2 = view4;
                    }
                    ViewExtensionsKt.gone(view2);
                    this.this$0.showRefreshUI(this.$memberInfo.getActivityPic(), true);
                    this.this$0.hideLoading();
                    this.this$0.updateScreenBrightness();
                    this.this$0.forbiddenScreenshot();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Job showMemberCode(MemberInfo memberInfo) {
        return CoroutineExtensionsKt.launch$default(this, Dispatchers.getIO(), (CoroutineStart) null, new C224021(memberInfo, this, null), 2, (Object) null);
    }

    public final void showRefreshUI(MemberInfo.ActivityPic pic, boolean success) {
        String url;
        ImageView imageView;
        LinearLayoutCompat linearLayoutCompat = null;
        if (success && pic != null && (url = pic.getUrl()) != null && url.length() > 0) {
            setPicLayoutParams(pic.getWidth(), pic.getHeight());
            ImageView imageView2 = this.ivDiscountTip;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDiscountTip");
                imageView2 = null;
            }
            ViewExtensionsKt.visible(imageView2);
            ImageView imageView3 = this.ivDiscountTip;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDiscountTip");
                imageView = null;
            } else {
                imageView = imageView3;
            }
            ImageViewExtensionsKt.load(imageView, pic.getUrl(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else {
            ImageView imageView4 = this.ivDiscountTip;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDiscountTip");
                imageView4 = null;
            }
            ViewExtensionsKt.gone(imageView4);
        }
        LinearLayoutCompat linearLayoutCompat2 = this.llPayGuide;
        if (success) {
            if (linearLayoutCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llPayGuide");
            } else {
                linearLayoutCompat = linearLayoutCompat2;
            }
            ViewExtensionsKt.visible(linearLayoutCompat);
            return;
        }
        if (linearLayoutCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llPayGuide");
        } else {
            linearLayoutCompat = linearLayoutCompat2;
        }
        ViewExtensionsKt.gone(linearLayoutCompat);
    }

    public final void setPicLayoutParams(Integer width, Integer height) {
        if (width == null || height == null) {
            return;
        }
        float screenWidth = DeviceUtils.INSTANCE.getScreenWidth() - Resource.getDimens(R$dimen.dp_24);
        float fIntValue = (height.intValue() / width.intValue()) * screenWidth;
        ImageView imageView = this.ivDiscountTip;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDiscountTip");
            imageView = null;
        }
        imageView.getLayoutParams().width = (int) screenWidth;
        ImageView imageView3 = this.ivDiscountTip;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDiscountTip");
        } else {
            imageView2 = imageView3;
        }
        imageView2.getLayoutParams().height = (int) fIntValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void subscribeRefreshTask() {
        clearTimer();
        this.refreshTimer = new Timer();
        this.refreshTask = new RefreshTask();
        long lastRefreshTime = getViewModel().getLastRefreshTime();
        MemberInfo value = getViewModel().getMemberInfo().getValue();
        long freshTime = value != null ? value.getFreshTime() : 180000L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = lastRefreshTime + freshTime;
        if (jCurrentTimeMillis <= j) {
            freshTime = j - jCurrentTimeMillis;
        }
        Timer timer = this.refreshTimer;
        if (timer != null) {
            timer.schedule(this.refreshTask, freshTime);
        }
        Logger.d$default(Logger.INSTANCE, "MembersFragment", "subscribeRefreshTask -> lastRefreshTime: " + lastRefreshTime + ", nextRefreshTime: " + freshTime, null, 4, null);
    }

    private final void clearTimer() {
        TimerTask timerTask = this.refreshTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        Timer timer = this.refreshTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = this.refreshTimer;
        if (timer2 != null) {
            timer2.purge();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        clearTimer();
        getViewModel().getMemberInfo().removeObservers(this);
    }

    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/members/MembersFragment$RefreshTask;", "Ljava/util/TimerTask;", "(Lcom/tmall/campus/members/MembersFragment;)V", "run", "", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class RefreshTask extends TimerTask {
        public RefreshTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MembersFragment.this.autoRefresh();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$updateBarCode$2 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$updateBarCode$2", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224072(Bitmap bitmap, Continuation<? super C224072> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MembersFragment.this.new C224072(this.$bitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224072) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ImageView imageView = MembersFragment.this.barCodeIv;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("barCodeIv");
                    imageView = null;
                }
                imageView.setImageBitmap(this.$bitmap);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object updateBarCode(Bitmap bitmap, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C224072(bitmap, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MembersFragment$updateQRCode$2 */
    /* JADX INFO: compiled from: MembersFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$updateQRCode$2", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224082(Bitmap bitmap, Continuation<? super C224082> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MembersFragment.this.new C224082(this.$bitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ImageView imageView = MembersFragment.this.qrCodeIv;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrCodeIv");
                    imageView = null;
                }
                imageView.setImageBitmap(this.$bitmap);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object updateQRCode(Bitmap bitmap, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C224082(bitmap, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Bitmap createQRCode(String content, int size) {
        try {
            return QRCodeUtil.genBitmap(content, BarcodeFormat.QR_CODE, size, size);
        } catch (Exception unused) {
            return null;
        }
    }

    public final Bitmap createBarCode(String content, int width, int height) {
        try {
            return QRCodeUtil.genBitmap(content, BarcodeFormat.CODE_128, width, height);
        } catch (Exception unused) {
            return null;
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void updateMemberStatus(StoreMemberInfo storeMemberInfo) {
        StoreMemberInfo.StoreInfo storeInfo;
        String storeName;
        StoreMemberInfo.StoreInfo storeInfo2;
        MemberStatusManager memberStatusManager = MemberStatusManager.INSTANCE;
        memberStatusManager.setData(storeMemberInfo);
        TextView textView = null;
        ImageView imageView = null;
        TextView textView2 = null;
        this.openPaidMemberUrl = (storeMemberInfo == null || (storeInfo2 = storeMemberInfo.getStoreInfo()) == null) ? null : storeInfo2.getJumpUrl();
        UserCenter userCenter = UserCenter.INSTANCE;
        if (userCenter.isSVip() || userCenter.isVip()) {
            ConstraintLayout constraintLayout = this.clOpenGuide;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clOpenGuide");
                constraintLayout = null;
            }
            ViewExtensionsKt.gone(constraintLayout);
            ConstraintLayout constraintLayout2 = this.clStoreInfo;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clStoreInfo");
                constraintLayout2 = null;
            }
            ViewExtensionsKt.gone(constraintLayout2);
            View view = this.codeContainer;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
                view = null;
            }
            Resource resource = Resource.INSTANCE;
            view.setBackground(resource.getDrawable(R$drawable.pay_card));
            View view2 = this.codeContainer;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
                view2 = null;
            }
            int i = margin8;
            view2.setPadding(i, 0, i, i);
            TextView textView3 = this.paySettingBtn;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paySettingBtn");
                textView3 = null;
            }
            textView3.setTextColor(resource.getColor(com.tmall.campus.p1499ui.R$color.white));
            View view3 = this.unionPayContainer;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unionPayContainer");
                view3 = null;
            }
            view3.setBackground(resource.getDrawable(R$drawable.union_pay_container_bg_4));
            TextView textView4 = this.quickPayTipsTv;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickPayTipsTv");
            } else {
                textView = textView4;
            }
            textView.setBackground(resource.getDrawable(R$drawable.union_pay_container_bg_4));
            updateVipStatus();
            return;
        }
        if (memberStatusManager.isShowPaidMember()) {
            ConstraintLayout constraintLayout3 = this.clOpenGuide;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clOpenGuide");
                constraintLayout3 = null;
            }
            ViewExtensionsKt.gone(constraintLayout3);
            ConstraintLayout constraintLayout4 = this.clStoreInfo;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clStoreInfo");
                constraintLayout4 = null;
            }
            ViewExtensionsKt.visible(constraintLayout4);
            View view4 = this.vipTitleContainer;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vipTitleContainer");
                view4 = null;
            }
            ViewExtensionsKt.gone(view4);
            View view5 = this.codeContainer;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
                view5 = null;
            }
            Resource resource2 = Resource.INSTANCE;
            view5.setBackground(resource2.getDrawable(R$drawable.bg_paid_member_code));
            View view6 = this.codeContainer;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
                view6 = null;
            }
            int i2 = margin8;
            view6.setPadding(i2, i2, i2, i2);
            TextView textView5 = this.paySettingBtn;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paySettingBtn");
                textView5 = null;
            }
            textView5.setTextColor(resource2.getColor(com.tmall.campus.p1499ui.R$color.white));
            View view7 = this.unionPayContainer;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unionPayContainer");
                view7 = null;
            }
            view7.setBackground(resource2.getDrawable(R$drawable.union_pay_container_bg_4));
            TextView textView6 = this.quickPayTipsTv;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickPayTipsTv");
                textView6 = null;
            }
            textView6.setBackground(resource2.getDrawable(R$drawable.union_pay_container_bg_4));
            if (storeMemberInfo != null && (storeInfo = storeMemberInfo.getStoreInfo()) != null && (storeName = storeInfo.getStoreName()) != null) {
                TextView textView7 = this.tvStoreName;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvStoreName");
                    textView7 = null;
                }
                textView7.setText(storeName + Resource.getString(R$string.paid_member));
            }
            ImageView imageView2 = this.ivBack;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            } else {
                imageView = imageView2;
            }
            imageView.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_back_white);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity, false);
                return;
            }
            return;
        }
        if (memberStatusManager.isShowOpenGuide()) {
            ConstraintLayout constraintLayout5 = this.clOpenGuide;
            if (constraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clOpenGuide");
                constraintLayout5 = null;
            }
            ViewExtensionsKt.visible(constraintLayout5);
        } else {
            ConstraintLayout constraintLayout6 = this.clOpenGuide;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clOpenGuide");
                constraintLayout6 = null;
            }
            ViewExtensionsKt.gone(constraintLayout6);
        }
        ConstraintLayout constraintLayout7 = this.clStoreInfo;
        if (constraintLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clStoreInfo");
            constraintLayout7 = null;
        }
        ViewExtensionsKt.gone(constraintLayout7);
        View view8 = this.vipTitleContainer;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vipTitleContainer");
            view8 = null;
        }
        ViewExtensionsKt.gone(view8);
        View view9 = this.codeContainer;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
            view9 = null;
        }
        Resource resource3 = Resource.INSTANCE;
        view9.setBackground(resource3.getDrawable(R$drawable.pay_card));
        View view10 = this.codeContainer;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
            view10 = null;
        }
        view10.setPadding(0, 0, 0, 0);
        TextView textView8 = this.paySettingBtn;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paySettingBtn");
            textView8 = null;
        }
        textView8.setTextColor(resource3.getColor(com.tmall.campus.p1499ui.R$color.color_666666));
        View view11 = this.unionPayContainer;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unionPayContainer");
            view11 = null;
        }
        view11.setBackground(resource3.getDrawable(R$drawable.union_pay_container_bg_8));
        TextView textView9 = this.quickPayTipsTv;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickPayTipsTv");
        } else {
            textView2 = textView9;
        }
        textView2.setBackground(resource3.getDrawable(R$drawable.union_pay_container_bg_8));
    }

    public final void updateVipStatus() {
        UserCenter userCenter = UserCenter.INSTANCE;
        View view = null;
        TextView textView = null;
        TextView textView2 = null;
        if (userCenter.isSVip()) {
            View view2 = this.vipTitleContainer;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vipTitleContainer");
                view2 = null;
            }
            ViewExtensionsKt.visible(view2);
            View view3 = this.codeContainer;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
                view3 = null;
            }
            view3.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_member_code_svip));
            ImageView imageView = this.ivVipTitleBg;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivVipTitleBg");
                imageView = null;
            }
            imageView.setImageResource(R$drawable.ic_svip_title_bg);
            ImageView imageView2 = this.ivVipBadge;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivVipBadge");
                imageView2 = null;
            }
            imageView2.setImageResource(R$drawable.ic_svip_badge);
            ImageView imageView3 = this.ivVipBadge;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivVipBadge");
                imageView3 = null;
            }
            imageView3.getLayoutParams().width = (int) Resource.getDimens(R$dimen.dp_27);
            TextView textView3 = this.tvVipTitle;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVipTitle");
                textView3 = null;
            }
            textView3.setText(getString(R$string.vip_title_svip));
            TextView textView4 = this.tvVipTitle;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVipTitle");
            } else {
                textView = textView4;
            }
            textView.setTextColor(Color.parseColor("#262962"));
            return;
        }
        if (userCenter.isVip()) {
            View view4 = this.vipTitleContainer;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vipTitleContainer");
                view4 = null;
            }
            ViewExtensionsKt.visible(view4);
            View view5 = this.codeContainer;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("codeContainer");
                view5 = null;
            }
            view5.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_member_code_vip));
            ImageView imageView4 = this.ivVipTitleBg;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivVipTitleBg");
                imageView4 = null;
            }
            imageView4.setImageResource(R$drawable.ic_vip_title_bg);
            ImageView imageView5 = this.ivVipBadge;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivVipBadge");
                imageView5 = null;
            }
            imageView5.setImageResource(R$drawable.ic_vip_badge);
            ImageView imageView6 = this.ivVipBadge;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivVipBadge");
                imageView6 = null;
            }
            imageView6.getLayoutParams().width = (int) Resource.getDimens(R$dimen.dp_21);
            TextView textView5 = this.tvVipTitle;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVipTitle");
                textView5 = null;
            }
            textView5.setText(getString(R$string.vip_title_vip));
            TextView textView6 = this.tvVipTitle;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVipTitle");
            } else {
                textView2 = textView6;
            }
            textView2.setTextColor(Color.parseColor("#2C1704"));
            return;
        }
        View view6 = this.vipTitleContainer;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vipTitleContainer");
        } else {
            view = view6;
        }
        ViewExtensionsKt.gone(view);
    }

    public final void reportChannel() {
        String storeId = MemberStatusManager.INSTANCE.getStoreId();
        if (!Intrinsics.areEqual(this.channel, "nfc") || this.isChannelReported || storeId == null || StringsKt__StringsJVMKt.isBlank(storeId)) {
            return;
        }
        Logger.INSTANCE.viewClick("Page_MemberCode", BlockEnum.MEMBERCODE_VIEW_STORE_ID.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, storeId));
        this.isChannelReported = true;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    public ViewGroup getStateViewContainer() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return (ViewGroup) activity.findViewById(R$id.loading_container);
        }
        return null;
    }
}
