package com.tmall.campus.profile.p1496ui.profilepost;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.google.android.material.appbar.AppBarLayout;
import com.p1574uc.webview.export.media.MessageID;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.GroupFilterDialog;
import com.tmall.campus.ainote.R$drawable;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.Messager;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.SocialAuthMarkUtil;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.AttentionEvent;
import com.tmall.campus.p1499ui.widget.community.ICommunityProvider;
import com.tmall.campus.p1499ui.widget.community.LikePostEvent;
import com.tmall.campus.p1499ui.widget.dialog.GuideAuthenticationBottomDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.RealEducationBottomDialog;
import com.tmall.campus.p1499ui.widget.dialog.ReportAndBlockBottomDialog;
import com.tmall.campus.photoselector.PhotoPreviewUtil;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.bean.LoginVerifyType;
import com.tmall.campus.profile.bean.PageInfo;
import com.tmall.campus.profile.bean.ProfilePostInfo;
import com.tmall.campus.profile.enums.ProfileTabType;
import com.tmall.campus.profile.p1496ui.BlackUserViewModel;
import com.tmall.campus.profile.p1496ui.adapter.ProfilePostFragmentAdapter;
import com.tmall.campus.profile.p1496ui.profilepost.ProfilePostFragment;
import com.tmall.campus.profile.p1496ui.widget.ProfileTabLayout;
import com.tmall.campus.profile.p1496ui.widget.UserHeaderView;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000.BrightnessUtils;

/* JADX INFO: compiled from: ProfilePostActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/user/profile")
@Metadata(m86442d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b:\b\u0007\u0018\u0000 °\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002°\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010c\u001a\u00020\u00132\u0006\u0010d\u001a\u00020eH\u0002J\b\u0010f\u001a\u00020gH\u0002J\b\u0010h\u001a\u00020gH\u0002J\b\u0010i\u001a\u00020gH\u0002J\u0012\u0010j\u001a\u00020\u00132\b\u0010k\u001a\u0004\u0018\u00010lH\u0016J\u0010\u0010m\u001a\u00020g2\u0006\u0010n\u001a\u00020\u000bH\u0002J\b\u0010o\u001a\u000204H\u0016J\u0016\u0010p\u001a\b\u0012\u0004\u0012\u00020r0q2\u0006\u0010s\u001a\u00020eH\u0002J\n\u0010t\u001a\u0004\u0018\u00010uH\u0002J\n\u0010v\u001a\u0004\u0018\u00010wH\u0014J\b\u0010x\u001a\u00020\u000bH\u0016J\u0010\u0010y\u001a\u00020g2\u0006\u0010[\u001a\u00020\\H\u0002J\b\u0010z\u001a\u00020gH\u0002J\b\u0010{\u001a\u00020gH\u0002J\b\u0010|\u001a\u00020gH\u0002J\u0010\u0010}\u001a\u00020g2\u0006\u0010d\u001a\u00020eH\u0002J\b\u0010~\u001a\u00020gH\u0002J\b\u0010\u007f\u001a\u00020gH\u0016J\t\u0010\u0080\u0001\u001a\u00020gH\u0002J\u0011\u0010\u0081\u0001\u001a\u00020g2\u0006\u0010[\u001a\u00020\\H\u0002J\u0011\u0010\u0082\u0001\u001a\u00020g2\u0006\u0010d\u001a\u00020eH\u0016J\t\u0010\u0083\u0001\u001a\u00020gH\u0014J\u0012\u0010\u0084\u0001\u001a\u00020g2\u0007\u0010\u0085\u0001\u001a\u000204H\u0016J\t\u0010\u0086\u0001\u001a\u00020gH\u0014J\t\u0010\u0087\u0001\u001a\u00020gH\u0002J\u0010\u0010\u0088\u0001\u001a\u00020gH\u0082@¢\u0006\u0003\u0010\u0089\u0001J\u0019\u0010\u0088\u0001\u001a\u00020g2\u0007\u0010\u008a\u0001\u001a\u00020\u0013H\u0096@¢\u0006\u0003\u0010\u008b\u0001J\t\u0010\u008c\u0001\u001a\u00020gH\u0002J\t\u0010\u008d\u0001\u001a\u00020gH\u0002J\t\u0010\u008e\u0001\u001a\u00020gH\u0002J \u0010\u008f\u0001\u001a\u00020g2\b\u0010n\u001a\u0004\u0018\u00010\u000b2\u000b\b\u0002\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u000bH\u0002J\t\u0010\u0091\u0001\u001a\u00020gH\u0002J\u001b\u0010\u0092\u0001\u001a\u00020g2\u0007\u0010\u0093\u0001\u001a\u0002012\u0007\u0010\u0094\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u0095\u0001\u001a\u00020gH\u0002J\t\u0010\u0096\u0001\u001a\u00020gH\u0002J\t\u0010\u0097\u0001\u001a\u00020gH\u0002J\u0012\u0010\u0098\u0001\u001a\u00020g2\u0007\u0010\u0099\u0001\u001a\u00020\u000bH\u0002J\t\u0010\u009a\u0001\u001a\u00020gH\u0016J\t\u0010\u009b\u0001\u001a\u00020gH\u0002J\t\u0010\u009c\u0001\u001a\u00020gH\u0002J\t\u0010\u009d\u0001\u001a\u00020gH\u0002J\u0011\u0010\u009e\u0001\u001a\u00020g2\u0006\u0010d\u001a\u00020eH\u0002J\u0011\u0010\u009f\u0001\u001a\u00020g2\u0006\u0010d\u001a\u00020eH\u0002J\u0012\u0010 \u0001\u001a\u00020g2\u0007\u0010¡\u0001\u001a\u00020\u000bH\u0002J\u0012\u0010¢\u0001\u001a\u00020g2\u0007\u0010£\u0001\u001a\u000204H\u0002J\u0012\u0010¤\u0001\u001a\u00020g2\u0007\u0010¥\u0001\u001a\u000204H\u0002J\u001b\u0010¦\u0001\u001a\u00020g2\u0007\u0010§\u0001\u001a\u00020\u000b2\u0007\u0010¨\u0001\u001a\u00020\u000bH\u0016J\u0011\u0010©\u0001\u001a\u00020g2\u0006\u0010d\u001a\u00020eH\u0002J\u0011\u0010ª\u0001\u001a\u00020g2\u0006\u0010d\u001a\u00020eH\u0002J-\u0010«\u0001\u001a\u00020g2\u0007\u0010¬\u0001\u001a\u0002012\u0007\u0010\u00ad\u0001\u001a\u0002042\u0007\u0010®\u0001\u001a\u0002042\u0007\u0010¯\u0001\u001a\u00020\u0013H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010B\u001a\u0004\u0018\u00010C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\u0011\u001a\u0004\bD\u0010ER\u0010\u0010G\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010H\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u0011\u001a\u0004\bJ\u0010KR\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020UX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020UX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020UX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020UX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020UX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020^X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020bX\u0082.¢\u0006\u0002\n\u0000¨\u0006±\u0001"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfilePostActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnPostCountChangeListener;", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnDataUpdateListener;", "()V", "adjustOffsetX", "", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "backgroundImage", "", "blackUserViewModel", "Lcom/tmall/campus/profile/ui/BlackUserViewModel;", "getBlackUserViewModel", "()Lcom/tmall/campus/profile/ui/BlackUserViewModel;", "blackUserViewModel$delegate", "Lkotlin/Lazy;", "blockStatus", "", "clAbnormal", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clCare", "clCareAndChat", "clCareChat", "clCared", "clCaredAndChat", "clCaredChat", "clMask", "dX", "dY", "fixedDis", "flAbnormal", "Landroid/widget/FrameLayout;", "flCourseFilter", "Landroid/widget/LinearLayout;", "flState", "fragmentAdapter", "Lcom/tmall/campus/profile/ui/adapter/ProfilePostFragmentAdapter;", "fromPostInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "headerOffset", "homepageHavanaId", "initialTabType", "isAttentionLogin", "isGotoEditProfile", "isHeaderExpand", "isSelfPage", "ivAvatar", "Landroid/widget/ImageView;", "ivBg", "ivBgHeight", "", "ivBgWidth", "ivCare", "ivCared", "ivFilterCourse", "ivHeader", "ivOfficialAuth", "ivPostBack", "ivPostMore", "lastFollowStatus", "llUserHeader", "nickname", "pageInfo", "Lcom/tmall/campus/profile/bean/PageInfo;", "postProvider", "Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "getPostProvider", "()Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "postProvider$delegate", "postScene", "profilePostViewModel", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostViewModel;", "getProfilePostViewModel", "()Lcom/tmall/campus/profile/ui/profilepost/ProfilePostViewModel;", "profilePostViewModel$delegate", "refreshHeader", "Lcom/tmall/campus/profile/ui/profilepost/ProfileRefreshHeader;", "selectedCourse", "smartRefresh", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "tabLocation", "Lcom/tmall/campus/profile/ui/widget/ProfileTabLayout;", "tvCampusName", "Landroid/widget/TextView;", "tvCare", "tvCared", "tvFilterCourse", "tvName", "tvNickname", "type", "Lcom/tmall/campus/profile/bean/LoginVerifyType;", "userHeaderView", "Lcom/tmall/campus/profile/ui/widget/UserHeaderView;", "userUpdateHandler", "Lcom/tmall/campus/user/UserCallback;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "abNormalState", "profilePostInfo", "Lcom/tmall/campus/profile/bean/ProfilePostInfo;", "addHeadView", "", "autoRefresh", "bizClickChat", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "doChat", "userId", "getLayoutId", "getLocationList", "", "Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", "postInfo", "getNoteFragment", "Lcom/tmall/campus/profile/ui/profilepost/ProfileNoteFragment;", "getStateViewContainer", "Landroid/view/ViewGroup;", "getTrackPageName", "handleBiz", "initCourseFilter", "initListener", "initRefreshLayout", "initTab", "initUserHeaderView", "initView", "initViewPager", "loginVerify", "onDataUpdated", MessageID.onDestroy, "onPostCountChanged", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "onResume", "previewBackground", "refresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshCurrentFragment", "registerDataListener", "registerHeaderPullEvent", "reportUserPost", "postId", "requestAttention", "scaleImageFromTopCenter", "imageView", "scaleFactor", "showBlockDialog", "showCourseFilterDialog", "showNoEducationDialog", "showRealEducationDialog", "campusName", "startWork", "stopRefresh", "toCommunityConvention", "toEditUserInfo", "updateAbNormalView", "updateAdapterData", "updateAttentionView", "status", "updateBgProfilePost", TypedValues.CycleType.S_WAVE_OFFSET, "updateCourseFilterVisibility", "position", "updateFollowView", "havanaId", "followStatus", "updateProfileView", "updateView", "updateViewSize", "view", "size", AtomString.ATOM_EXT_margin, "isStart", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nProfilePostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostActivity.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,1035:1\n350#2,7:1036\n1855#2,2:1044\n350#2,7:1046\n1855#2,2:1053\n1#3:1043\n29#4:1055\n*S KotlinDebug\n*F\n+ 1 ProfilePostActivity.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostActivity\n*L\n303#1:1036,7\n639#1:1044,2\n658#1:1046,7\n670#1:1053,2\n718#1:1055\n*E\n"})
public final class ProfilePostActivity extends BaseScreenshotActivity implements AttentionCallback, ProfilePostFragment.OnPostCountChangeListener, ProfilePostFragment.OnDataUpdateListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public AppBarLayout appBarLayout;

    @Nullable
    public String backgroundImage;
    public boolean blockStatus;
    public ConstraintLayout clAbnormal;
    public ConstraintLayout clCare;
    public ConstraintLayout clCareAndChat;
    public ConstraintLayout clCareChat;
    public ConstraintLayout clCared;
    public ConstraintLayout clCaredAndChat;
    public ConstraintLayout clCaredChat;
    public ConstraintLayout clMask;
    public float dX;
    public float dY;
    public FrameLayout flAbnormal;
    public LinearLayout flCourseFilter;
    public FrameLayout flState;
    public ProfilePostFragmentAdapter fragmentAdapter;

    @Nullable
    public PostInfo fromPostInfo;

    @Nullable
    public String homepageHavanaId;

    @Nullable
    public String initialTabType;
    public boolean isAttentionLogin;
    public boolean isGotoEditProfile;
    public boolean isSelfPage;
    public ImageView ivAvatar;
    public ImageView ivBg;
    public int ivBgHeight;
    public int ivBgWidth;
    public ImageView ivCare;
    public ImageView ivCared;
    public ImageView ivFilterCourse;
    public ImageView ivHeader;
    public ImageView ivOfficialAuth;
    public ImageView ivPostBack;
    public ImageView ivPostMore;

    @Nullable
    public String lastFollowStatus;
    public LinearLayout llUserHeader;

    @Nullable
    public String nickname;

    @Nullable
    public String postScene;

    @Nullable
    public ProfileRefreshHeader refreshHeader;

    @Nullable
    public String selectedCourse;
    public SmartRefreshLayout smartRefresh;
    public ProfileTabLayout tabLocation;
    public TextView tvCampusName;
    public TextView tvCare;
    public TextView tvCared;
    public TextView tvFilterCourse;
    public TextView tvName;
    public TextView tvNickname;

    @Nullable
    public LoginVerifyType type;
    public UserHeaderView userHeaderView;

    @Nullable
    public UserCallback userUpdateHandler;
    public ViewPager2 viewPager;

    /* JADX INFO: renamed from: profilePostViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy profilePostViewModel = LazyKt__LazyJVMKt.lazy(new Function0<ProfilePostViewModel>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$profilePostViewModel$2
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

    /* JADX INFO: renamed from: blackUserViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy blackUserViewModel = LazyKt__LazyJVMKt.lazy(new Function0<BlackUserViewModel>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$blackUserViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final BlackUserViewModel invoke() {
            return (BlackUserViewModel) new ViewModelProvider(this.this$0).get(BlackUserViewModel.class);
        }
    });

    @NotNull
    public final PageInfo pageInfo = new PageInfo();
    public final float fixedDis = Resource.getDimens(R$dimen.dp_60);
    public final float headerOffset = Resource.getDimens(R$dimen.dp_67);
    public final float adjustOffsetX = Resource.getDimens(R$dimen.dp_240);

    /* JADX INFO: renamed from: postProvider$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy postProvider = LazyKt__LazyJVMKt.lazy(new Function0<ICommunityProvider>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$postProvider$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ICommunityProvider invoke() {
            return (ICommunityProvider) DRouter.build(ICommunityProvider.class).getService(new Object[0]);
        }
    });
    public boolean isHeaderExpand = true;

    /* JADX INFO: compiled from: ProfilePostActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoginVerifyType.values().length];
            try {
                iArr[LoginVerifyType.BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginVerifyType.CHAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginVerifyType.USER_REPORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final ProfilePostViewModel getProfilePostViewModel() {
        return (ProfilePostViewModel) this.profilePostViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BlackUserViewModel getBlackUserViewModel() {
        return (BlackUserViewModel) this.blackUserViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ICommunityProvider getPostProvider() {
        return (ICommunityProvider) this.postProvider.getValue();
    }

    /* JADX INFO: compiled from: ProfilePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfilePostActivity$Companion;", "", "()V", "DEFAULT_BACKGROUND_URL", "", "KEY_COMMUNITY_RULE_URL", "KEY_POST_SCENE", "KEY_TAB_TYPE", "PAGE_SIZE", "", "TAG", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "havanaId", "postScene", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ void start$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            companion.start(context, str, str2);
        }

        public final void start(@NotNull Context context, @Nullable String havanaId, @Nullable String postScene) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ProfilePostActivity.class);
            if (havanaId != null && !StringsKt__StringsJVMKt.isBlank(havanaId)) {
                intent.putExtra("uid", havanaId);
            }
            if (postScene != null && !StringsKt__StringsJVMKt.isBlank(postScene)) {
                intent.putExtra("postScene", postScene);
            }
            context.startActivity(intent);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_post_profile;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        String stringExtra = getIntent().getStringExtra("uid");
        this.homepageHavanaId = stringExtra;
        this.isSelfPage = stringExtra == null || stringExtra.length() == 0 || Intrinsics.areEqual(UserCenter.INSTANCE.getUIDSync(), this.homepageHavanaId);
        this.postScene = getIntent().getStringExtra("postScene");
        this.initialTabType = getIntent().getStringExtra("tabType");
        Serializable serializableExtra = getIntent().getSerializableExtra("postInfo");
        this.fromPostInfo = serializableExtra instanceof PostInfo ? (PostInfo) serializableExtra : null;
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        setLoadingBgColor(R.color.transparent);
        View viewFindViewById = findViewById(R$id.smart_refresh);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.smartRefresh = (SmartRefreshLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.cl_mask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clMask = (ConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.iv_post_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivPostBack = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.iv_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivHeader = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_nickname);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvNickname = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_campusname);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvCampusName = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.iv_post_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivPostMore = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivBg = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.fl_state);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.flState = (FrameLayout) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.cl_abnormal);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.clAbnormal = (ConstraintLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.fl_abnormal);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.flAbnormal = (FrameLayout) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.ivAvatar = (ImageView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.tvName = (TextView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.iv_official_auth);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.ivOfficialAuth = (ImageView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R$id.cl_care_and_chat);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.clCareAndChat = (ConstraintLayout) viewFindViewById15;
        View viewFindViewById16 = findViewById(R$id.cl_cared_and_chat);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.clCaredAndChat = (ConstraintLayout) viewFindViewById16;
        View viewFindViewById17 = findViewById(R$id.tv_care);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.tvCare = (TextView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R$id.tv_cared);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.tvCared = (TextView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R$id.iv_care);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.ivCare = (ImageView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R$id.iv_cared);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.ivCared = (ImageView) viewFindViewById20;
        View viewFindViewById21 = findViewById(R$id.cl_care_chat);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.clCareChat = (ConstraintLayout) viewFindViewById21;
        View viewFindViewById22 = findViewById(R$id.cl_cared_chat);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.clCaredChat = (ConstraintLayout) viewFindViewById22;
        View viewFindViewById23 = findViewById(R$id.cl_care);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.clCare = (ConstraintLayout) viewFindViewById23;
        View viewFindViewById24 = findViewById(R$id.cl_cared);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.clCared = (ConstraintLayout) viewFindViewById24;
        View viewFindViewById25 = findViewById(R$id.appbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.appBarLayout = (AppBarLayout) viewFindViewById25;
        View viewFindViewById26 = findViewById(R$id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.viewPager = (ViewPager2) viewFindViewById26;
        View viewFindViewById27 = findViewById(R$id.tab_location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.tabLocation = (ProfileTabLayout) viewFindViewById27;
        View viewFindViewById28 = findViewById(R$id.fl_course_filter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.flCourseFilter = (LinearLayout) viewFindViewById28;
        View viewFindViewById29 = findViewById(R$id.iv_filter_course);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
        this.ivFilterCourse = (ImageView) viewFindViewById29;
        View viewFindViewById30 = findViewById(R$id.tv_filter_course);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
        this.tvFilterCourse = (TextView) viewFindViewById30;
        View viewFindViewById31 = findViewById(R$id.ll_user_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
        this.llUserHeader = (LinearLayout) viewFindViewById31;
        initUserHeaderView();
        initViewPager();
        initListener();
        initRefreshLayout();
        addHeadView();
        registerHeaderPullEvent();
        registerDataListener();
    }

    public final void initUserHeaderView() {
        UserHeaderView userHeaderView = new UserHeaderView(this);
        this.userHeaderView = userHeaderView;
        userHeaderView.setLayoutParams(new AppBarLayout.LayoutParams(-1, -2));
        UserHeaderView userHeaderView2 = this.userHeaderView;
        UserHeaderView userHeaderView3 = null;
        if (userHeaderView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userHeaderView");
            userHeaderView2 = null;
        }
        ViewExtensionsKt.visible(userHeaderView2);
        LinearLayout linearLayout = this.llUserHeader;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llUserHeader");
            linearLayout = null;
        }
        UserHeaderView userHeaderView4 = this.userHeaderView;
        if (userHeaderView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userHeaderView");
            userHeaderView4 = null;
        }
        linearLayout.addView(userHeaderView4);
        UserHeaderView userHeaderView5 = this.userHeaderView;
        if (userHeaderView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userHeaderView");
        } else {
            userHeaderView3 = userHeaderView5;
        }
        userHeaderView3.initView();
    }

    private final void initViewPager() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        this.fragmentAdapter = new ProfilePostFragmentAdapter(supportFragmentManager, lifecycle, this.homepageHavanaId);
        ViewPager2 viewPager2 = this.viewPager;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        ProfilePostFragmentAdapter profilePostFragmentAdapter = this.fragmentAdapter;
        if (profilePostFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            profilePostFragmentAdapter = null;
        }
        viewPager2.setAdapter(profilePostFragmentAdapter);
        ViewPager2 viewPager23 = this.viewPager;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager23 = null;
        }
        viewPager23.setUserInputEnabled(true);
        ViewPager2 viewPager24 = this.viewPager;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager24 = null;
        }
        viewPager24.setCurrentItem(0, false);
        ProfilePostFragmentAdapter profilePostFragmentAdapter2 = this.fragmentAdapter;
        if (profilePostFragmentAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            profilePostFragmentAdapter2 = null;
        }
        profilePostFragmentAdapter2.setOnPostCountChangeListener(this);
        ProfilePostFragmentAdapter profilePostFragmentAdapter3 = this.fragmentAdapter;
        if (profilePostFragmentAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            profilePostFragmentAdapter3 = null;
        }
        profilePostFragmentAdapter3.setOnDataUpdateListener(this);
        ViewPager2 viewPager25 = this.viewPager;
        if (viewPager25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager22 = viewPager25;
        }
        viewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.initViewPager.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                ViewPager2 viewPager26 = ProfilePostActivity.this.viewPager;
                if (viewPager26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager26 = null;
                }
                viewPager26.setUserInputEnabled(false);
                ProfilePostActivity.this.updateCourseFilterVisibility(position);
            }
        });
        initCourseFilter();
    }

    public final void initCourseFilter() {
        LinearLayout linearLayout = this.flCourseFilter;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flCourseFilter");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.initCourseFilter.1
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
                ProfilePostActivity.this.showCourseFilterDialog();
            }
        });
    }

    public final void updateCourseFilterVisibility(int position) {
        ProfileTabLayout profileTabLayout = this.tabLocation;
        LinearLayout linearLayout = null;
        if (profileTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
            profileTabLayout = null;
        }
        ProfilePostInfo.ProfileLocationInfo profileLocationInfo = (ProfilePostInfo.ProfileLocationInfo) CollectionsKt___CollectionsKt.getOrNull(profileTabLayout.getProfileTabList(), position);
        if (Intrinsics.areEqual(profileLocationInfo != null ? profileLocationInfo.getTabType() : null, ProfileTabType.PROFILE_NOTE.getType())) {
            LinearLayout linearLayout2 = this.flCourseFilter;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flCourseFilter");
            } else {
                linearLayout = linearLayout2;
            }
            ViewExtensionsKt.visible(linearLayout);
            return;
        }
        LinearLayout linearLayout3 = this.flCourseFilter;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flCourseFilter");
        } else {
            linearLayout = linearLayout3;
        }
        ViewExtensionsKt.gone(linearLayout);
    }

    public final void showCourseFilterDialog() {
        GroupFilterDialog groupFilterDialogNewInstance = GroupFilterDialog.INSTANCE.newInstance(AtomString.ATOM_EXT_filter, this.homepageHavanaId);
        String string = this.selectedCourse;
        if (string == null) {
            string = getString(R$string.all_group);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        GroupFilterDialog onConfirmListener = groupFilterDialogNewInstance.setInitialSelected(string).setOnConfirmListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$showCourseFilterDialog$dialog$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String courseName) {
                int i;
                Intrinsics.checkNotNullParameter(courseName, "courseName");
                String string2 = this.this$0.getString(R$string.all_group);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                boolean z = Intrinsics.areEqual(courseName, string2) || courseName.length() == 0;
                ImageView imageView = null;
                this.this$0.selectedCourse = z ? null : courseName;
                TextView textView = this.this$0.tvFilterCourse;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvFilterCourse");
                    textView = null;
                }
                if (z) {
                    courseName = string2;
                }
                textView.setText(courseName);
                TextView textView2 = this.this$0.tvFilterCourse;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvFilterCourse");
                    textView2 = null;
                }
                textView2.setTextColor(Resource.INSTANCE.getColor(z ? R$color.color_191919 : R$color.color_8474FF));
                ImageView imageView2 = this.this$0.ivFilterCourse;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivFilterCourse");
                } else {
                    imageView = imageView2;
                }
                if (z) {
                    i = R$drawable.ic_default_filter;
                } else {
                    i = R$drawable.ic_selected_filter;
                }
                imageView.setImageResource(i);
                ProfileNoteFragment noteFragment = this.this$0.getNoteFragment();
                if (noteFragment != null) {
                    noteFragment.filterByCourse(this.this$0.selectedCourse);
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onConfirmListener.show(supportFragmentManager, "course_filter");
    }

    public final ProfileNoteFragment getNoteFragment() {
        ProfileTabLayout profileTabLayout = this.tabLocation;
        if (profileTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
            profileTabLayout = null;
        }
        Iterator<ProfilePostInfo.ProfileLocationInfo> it = profileTabLayout.getProfileTabList().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getTabType(), ProfileTabType.PROFILE_NOTE.getType())) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        StringBuilder sb = new StringBuilder();
        sb.append('f');
        sb.append(i);
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(sb.toString());
        if (fragmentFindFragmentByTag instanceof ProfileNoteFragment) {
            return (ProfileNoteFragment) fragmentFindFragmentByTag;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toEditUserInfo() {
        this.isGotoEditProfile = true;
        RouterExtensionsKt.openWebViewUrl((Activity) this, LocalUrlConfig.INSTANCE.getSTUDENT_EDIT_INFO_URL());
    }

    public final void toCommunityConvention() {
        RouterExtensionsKt.openWebViewUrl((Activity) this, ConfigUtils.readStringConfig("community_rule_url", ""));
    }

    public final void addHeadView() {
        UserHeaderView userHeaderView = this.userHeaderView;
        if (userHeaderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userHeaderView");
            userHeaderView = null;
        }
        userHeaderView.setOnAuthenticationListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$addHeadView$1$1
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
                Unit unit;
                if (str != null) {
                    this.this$0.showRealEducationDialog(str);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.this$0.showNoEducationDialog();
                }
            }
        });
        userHeaderView.setOnEditUserInfoListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$addHeadView$1$2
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
                this.this$0.toEditUserInfo();
            }
        });
        userHeaderView.setOnBackgroundClickListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$addHeadView$1$3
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
                this.this$0.previewBackground();
            }
        });
        userHeaderView.setOnAttentionClickListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$addHeadView$1$4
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
                if (this.this$0.isSelfPage) {
                    ((Request) DRouter.build("/community/followFans").putExtra("type", "FOLLOW")).start(this.this$0);
                }
            }
        });
        userHeaderView.setOnFansClickListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$addHeadView$1$5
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
                if (this.this$0.isSelfPage) {
                    ((Request) DRouter.build("/community/followFans").putExtra("type", "FANS")).start(this.this$0);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void previewBackground() {
        String str = this.backgroundImage;
        if (str == null) {
            str = "https://gw.alicdn.com/imgextra/i4/O1CN01lkGIoM1ey74AAZJEY_!!6000000003939-0-tps-750-480.jpg";
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
            }
        }
        UserBGPreviewFragment.INSTANCE.preview(this, str, CollectionsKt__CollectionsJVMKt.listOf(str), this.isSelfPage);
    }

    public final void showRealEducationDialog(String campusName) {
        RealEducationBottomDialog realEducationBottomDialogNewInstance = RealEducationBottomDialog.INSTANCE.newInstance(campusName, "Page_zdz_mine");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        realEducationBottomDialogNewInstance.show(supportFragmentManager, "RealEducationBottomDialog");
    }

    public final void showNoEducationDialog() {
        GuideAuthenticationBottomDialog guideAuthenticationBottomDialogNewInstance = GuideAuthenticationBottomDialog.INSTANCE.newInstance(Resource.getString(R$string.guided_no_authentication_title));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        guideAuthenticationBottomDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    private final void initListener() {
        ImageView imageView = this.ivBg;
        ConstraintLayout constraintLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView = null;
        }
        imageView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.initListener.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ImageView imageView2 = ProfilePostActivity.this.ivBg;
                ImageView imageView3 = null;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView2 = null;
                }
                imageView2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ProfilePostActivity profilePostActivity = ProfilePostActivity.this;
                ImageView imageView4 = profilePostActivity.ivBg;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView4 = null;
                }
                profilePostActivity.ivBgHeight = imageView4.getHeight();
                ProfilePostActivity profilePostActivity2 = ProfilePostActivity.this;
                ImageView imageView5 = profilePostActivity2.ivBg;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                } else {
                    imageView3 = imageView5;
                }
                profilePostActivity2.ivBgWidth = imageView3.getWidth();
            }
        });
        ImageView imageView2 = this.ivPostMore;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
            imageView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.initListener.2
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
                ReportAndBlockBottomDialog reportAndBlockBottomDialogNewInstance = ReportAndBlockBottomDialog.INSTANCE.newInstance();
                final ProfilePostActivity profilePostActivity = ProfilePostActivity.this;
                if (!profilePostActivity.blockStatus) {
                    reportAndBlockBottomDialogNewInstance.setSecondTextContent(Resource.getString(R$string.dialog_block_title));
                    reportAndBlockBottomDialogNewInstance.setOnBlockListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$initListener$2$reportAndBlockBottomDialog$1$1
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
                            Logger.INSTANCE.viewClick("Page_zdz_mine", BlockEnum.COMMUNITY_ITEM_BLOCK.getBlock(), MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("uid", profilePostActivity.homepageHavanaId)));
                            profilePostActivity.loginVerify(LoginVerifyType.BLOCK);
                        }
                    });
                }
                if (profilePostActivity.blockStatus) {
                    reportAndBlockBottomDialogNewInstance.setSecondTextContent(Resource.getString(R$string.dialog_remove_block_title));
                    reportAndBlockBottomDialogNewInstance.setOnBlockListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$initListener$2$reportAndBlockBottomDialog$1$2
                        {
                            super(0);
                        }

                        /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$initListener$2$reportAndBlockBottomDialog$1$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: ProfilePostActivity.kt */
                        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                        @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$initListener$2$reportAndBlockBottomDialog$1$2$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                        @SourceDebugExtension({"SMAP\nProfilePostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostActivity.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostActivity$initListener$2$reportAndBlockBottomDialog$1$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1035:1\n1#2:1036\n*E\n"})
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            int label;
                            final /* synthetic */ ProfilePostActivity this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(ProfilePostActivity profilePostActivity, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.this$0 = profilePostActivity;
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
                                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    Logger.INSTANCE.viewClick("Page_zdz_mine", BlockEnum.COMMUNITY_ITEM_UNBLOCK.getBlock(), MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("uid", this.this$0.homepageHavanaId)));
                                    String str = this.this$0.homepageHavanaId;
                                    if (str != null) {
                                        BlackUserViewModel blackUserViewModel = this.this$0.getBlackUserViewModel();
                                        this.label = 1;
                                        if (blackUserViewModel.removeBlackUser(str, "UNBLOCK", this) == coroutine_suspended) {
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

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            CoroutineExtensionsKt.launch$default((AppCompatActivity) profilePostActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(profilePostActivity, null), 2, (Object) null);
                        }
                    });
                }
                reportAndBlockBottomDialogNewInstance.setOnReportListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$initListener$2$reportAndBlockBottomDialog$1$3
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
                        Logger.INSTANCE.viewClick("Page_zdz_mine", BlockEnum.COMMUNITY_ITEM_REPORT.getBlock(), MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("uid", profilePostActivity.homepageHavanaId)));
                        profilePostActivity.loginVerify(LoginVerifyType.USER_REPORT);
                    }
                });
                FragmentManager supportFragmentManager = ProfilePostActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                reportAndBlockBottomDialogNewInstance.show(supportFragmentManager, "ReportAndBlockBottomDialog");
            }
        });
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$$ExternalSyntheticLambda1
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                ProfilePostActivity.initListener$lambda$3(this.f$0, appBarLayout2, i);
            }
        });
        ConstraintLayout constraintLayout2 = this.clMask;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMask");
            constraintLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.initListener.4
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        });
        ImageView imageView3 = this.ivPostBack;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPostBack");
            imageView3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView3, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.initListener.5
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
                ProfilePostActivity.this.finish();
            }
        });
        ConstraintLayout constraintLayout3 = this.clCareChat;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCareChat");
            constraintLayout3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout3, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.initListener.6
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
                ProfilePostActivity.this.bizClickChat();
            }
        });
        ConstraintLayout constraintLayout4 = this.clCaredChat;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCaredChat");
            constraintLayout4 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout4, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.initListener.7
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
                ProfilePostActivity.this.bizClickChat();
            }
        });
        ConstraintLayout constraintLayout5 = this.clCare;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCare");
            constraintLayout5 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout5, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.initListener.8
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
                ProfilePostActivity.this.isAttentionLogin = true;
                ProfilePostActivity.this.requestAttention();
            }
        });
        ConstraintLayout constraintLayout6 = this.clCared;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCared");
        } else {
            constraintLayout = constraintLayout6;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.initListener.9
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
                ProfilePostActivity.this.requestAttention();
            }
        });
    }

    public static final void initListener$lambda$3(ProfilePostActivity this$0, AppBarLayout appBarLayout, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ProfileRefreshHeader profileRefreshHeader = this$0.refreshHeader;
        if (profileRefreshHeader != null) {
            profileRefreshHeader.setEnabled((-i) >= 0);
        }
        int i2 = -i;
        this$0.updateBgProfilePost(i2);
        float f = (i2 - this$0.headerOffset) / this$0.fixedDis;
        boolean z = ((double) f) < 0.95d;
        ConstraintLayout constraintLayout = this$0.clMask;
        ImageView imageView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMask");
            constraintLayout = null;
        }
        constraintLayout.setAlpha(f);
        if (z && !this$0.isHeaderExpand) {
            this$0.isHeaderExpand = true;
            ImageView imageView2 = this$0.ivPostBack;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPostBack");
                imageView2 = null;
            }
            imageView2.setImageResource(com.tmall.campus.profile.R$drawable.ic_back_circle);
            ImageView imageView3 = this$0.ivPostMore;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                imageView3 = null;
            }
            imageView3.setImageResource(com.tmall.campus.profile.R$drawable.ic_more_circle);
            int dimens = (int) Resource.getDimens(R$dimen.dp_32);
            int dimens2 = (int) Resource.getDimens(R$dimen.dp_12);
            ImageView imageView4 = this$0.ivPostBack;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPostBack");
                imageView4 = null;
            }
            this$0.updateViewSize(imageView4, dimens, dimens2, true);
            ImageView imageView5 = this$0.ivPostMore;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
            } else {
                imageView = imageView5;
            }
            this$0.updateViewSize(imageView, dimens, dimens2, false);
            return;
        }
        if (z || !this$0.isHeaderExpand) {
            return;
        }
        this$0.isHeaderExpand = false;
        ImageView imageView6 = this$0.ivPostBack;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPostBack");
            imageView6 = null;
        }
        imageView6.setImageResource(com.tmall.campus.profile.R$drawable.ic_my_post_back);
        ImageView imageView7 = this$0.ivPostMore;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
            imageView7 = null;
        }
        imageView7.setImageResource(com.tmall.campus.profile.R$drawable.ic_my_post_more);
        int dimens3 = (int) Resource.getDimens(R$dimen.dp_24);
        int dimens4 = (int) Resource.getDimens(R$dimen.dp_16);
        ImageView imageView8 = this$0.ivPostBack;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPostBack");
            imageView8 = null;
        }
        this$0.updateViewSize(imageView8, dimens3, dimens4, true);
        ImageView imageView9 = this$0.ivPostMore;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
        } else {
            imageView = imageView9;
        }
        this$0.updateViewSize(imageView, dimens3, dimens4, false);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$requestAttention$1 */
    /* JADX INFO: compiled from: ProfilePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$requestAttention$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227501(Continuation<? super C227501> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostActivity.this.new C227501(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ICommunityProvider postProvider;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = ProfilePostActivity.this.homepageHavanaId;
                if (str != null) {
                    ProfilePostActivity profilePostActivity = ProfilePostActivity.this;
                    String str2 = profilePostActivity.lastFollowStatus;
                    if (str2 != null && (postProvider = profilePostActivity.getPostProvider()) != null) {
                        postProvider.postAttentionManager(profilePostActivity, profilePostActivity, str, str2, FollowChannal.POST_PROFILE);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void requestAttention() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C227501(null), 2, (Object) null);
    }

    public final void bizClickChat() {
        if (Intrinsics.areEqual(this.postScene, "CHAT")) {
            finish();
        } else {
            loginVerify(LoginVerifyType.CHAT);
        }
        Logger.viewClick$default(Logger.INSTANCE, "Page_zdz_mine", BlockEnum.PERSON_HOMEPAGE_CHAT.getBlock(), null, 4, null);
    }

    public final void updateViewSize(ImageView view, int size, int margin, boolean isStart) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = size;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = size;
        if (isStart) {
            layoutParams2.setMarginStart(margin);
        } else {
            layoutParams2.setMarginEnd(margin);
        }
        view.setLayoutParams(layoutParams2);
        view.requestLayout();
    }

    private final void initRefreshLayout() {
        ProfileRefreshHeader profileRefreshHeader = new ProfileRefreshHeader(this);
        this.refreshHeader = profileRefreshHeader;
        SmartRefreshLayout smartRefreshLayout = this.smartRefresh;
        SmartRefreshLayout smartRefreshLayout2 = null;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
            smartRefreshLayout = null;
        }
        smartRefreshLayout.setRefreshHeader(profileRefreshHeader);
        SmartRefreshLayout smartRefreshLayout3 = this.smartRefresh;
        if (smartRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
        } else {
            smartRefreshLayout2 = smartRefreshLayout3;
        }
        smartRefreshLayout2.setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$$ExternalSyntheticLambda0
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                ProfilePostActivity.initRefreshLayout$lambda$5(this.f$0, refreshLayout);
            }
        });
    }

    public static final void initRefreshLayout$lambda$5(ProfilePostActivity this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new ProfilePostActivity$initRefreshLayout$2$1(this$0, null), 2, (Object) null);
    }

    public final void refreshCurrentFragment() {
        ViewPager2 viewPager2 = this.viewPager;
        ProfilePostFragmentAdapter profilePostFragmentAdapter = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        int currentItem = viewPager2.getCurrentItem();
        ProfilePostFragmentAdapter profilePostFragmentAdapter2 = this.fragmentAdapter;
        if (profilePostFragmentAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
        } else {
            profilePostFragmentAdapter = profilePostFragmentAdapter2;
        }
        profilePostFragmentAdapter.refreshFragmentAtPosition(currentItem);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$autoRefresh$1 */
    /* JADX INFO: compiled from: ProfilePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$autoRefresh$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {493}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227281(Continuation<? super C227281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostActivity.this.new C227281(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SmartRefreshLayout smartRefreshLayout = ProfilePostActivity.this.smartRefresh;
                if (smartRefreshLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
                    smartRefreshLayout = null;
                }
                smartRefreshLayout.autoRefresh();
                ProfilePostActivity.this.pageInfo.reset();
                ProfilePostActivity profilePostActivity = ProfilePostActivity.this;
                this.label = 1;
                if (profilePostActivity.refresh(true, this) == coroutine_suspended) {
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
    public final void autoRefresh() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C227281(null), 2, (Object) null);
    }

    private final void registerDataListener() {
        MutableLiveData<BaseResponse<ProfilePostInfo>> profilePostInfo = getProfilePostViewModel().getProfilePostInfo();
        final Function1<BaseResponse<ProfilePostInfo>, Unit> function1 = new Function1<BaseResponse<ProfilePostInfo>, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.registerDataListener.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$registerDataListener$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: ProfilePostActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$registerDataListener$1$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nProfilePostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostActivity.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostActivity$registerDataListener$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1035:1\n1#2:1036\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<ProfilePostInfo> $response;
                int label;
                final /* synthetic */ ProfilePostActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseResponse<ProfilePostInfo> baseResponse, ProfilePostActivity profilePostActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$response = baseResponse;
                    this.this$0 = profilePostActivity;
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
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Log.d("ProfilePostActivity", "registerDataListener: response: " + this.$response);
                    this.this$0.stopRefresh();
                    BaseResponse<ProfilePostInfo> baseResponse = this.$response;
                    if (baseResponse == null) {
                        return Unit.INSTANCE;
                    }
                    if (baseResponse.getIsSuccessful()) {
                        if (this.this$0.getProfilePostViewModel().isFirstPage()) {
                            this.this$0.getProfilePostViewModel().nextPage();
                        }
                        ProfilePostInfo data = this.$response.getData();
                        if (data != null) {
                            this.this$0.updateProfileView(data);
                        }
                    } else {
                        String message = this.$response.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                        if (this.this$0.getProfilePostViewModel().hasCache(this.this$0.homepageHavanaId)) {
                            return Unit.INSTANCE;
                        }
                        ErrorCode code = this.$response.getCode();
                        if (code != null) {
                            this.this$0.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                            return Unit.INSTANCE;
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
                CoroutineExtensionsKt.launch$default((AppCompatActivity) ProfilePostActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(baseResponse, ProfilePostActivity.this, null), 2, (Object) null);
            }
        };
        profilePostInfo.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostActivity.registerDataListener$lambda$6(function1, obj);
            }
        });
        MutableLiveData<String> blackUserStatus = getBlackUserViewModel().getBlackUserStatus();
        final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.registerDataListener.2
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
                if (Intrinsics.areEqual(str, "UNBLOCK")) {
                    SmartRefreshLayout smartRefreshLayout = ProfilePostActivity.this.smartRefresh;
                    if (smartRefreshLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
                        smartRefreshLayout = null;
                    }
                    smartRefreshLayout.setEnableRefresh(true);
                    SmartRefreshLayout smartRefreshLayout2 = ProfilePostActivity.this.smartRefresh;
                    if (smartRefreshLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
                        smartRefreshLayout2 = null;
                    }
                    ViewExtensionsKt.visible(smartRefreshLayout2);
                    ConstraintLayout constraintLayout = ProfilePostActivity.this.clAbnormal;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clAbnormal");
                        constraintLayout = null;
                    }
                    ViewExtensionsKt.gone(constraintLayout);
                }
                CoroutineExtensionsKt.launch$default((AppCompatActivity) ProfilePostActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(ProfilePostActivity.this, null), 2, (Object) null);
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$registerDataListener$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: ProfilePostActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$registerDataListener$2$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_METHOD}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ProfilePostActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ProfilePostActivity profilePostActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = profilePostActivity;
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
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ProfilePostActivity profilePostActivity = this.this$0;
                        this.label = 1;
                        if (profilePostActivity.refresh(this) == coroutine_suspended) {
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
        };
        blackUserStatus.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostActivity.registerDataListener$lambda$7(function12, obj);
            }
        });
        UserCallback userCallback = new UserCallback() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.registerDataListener.3
            @Override // com.tmall.campus.user.UserCallback
            public void callback(boolean result) {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) ProfilePostActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new ProfilePostActivity$registerDataListener$3$callback$1(result, ProfilePostActivity.this, null), 2, (Object) null);
            }
        };
        this.userUpdateHandler = userCallback;
        UserCenter userCenter = UserCenter.INSTANCE;
        Intrinsics.checkNotNull(userCallback, "null cannot be cast to non-null type com.tmall.campus.user.UserCallback");
        userCenter.registerUserUpdateHandler(userCallback);
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(LikePostEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostActivity.registerDataListener$lambda$8(this.f$0, (LikePostEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(AttentionEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostActivity.registerDataListener$lambda$9(this.f$0, (AttentionEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(UserBackgroundUpdateEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfilePostActivity.registerDataListener$lambda$10(this.f$0, (UserBackgroundUpdateEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerDataListener$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataListener$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataListener$lambda$8(ProfilePostActivity this$0, LikePostEvent likePostEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UserHeaderView userHeaderView = this$0.userHeaderView;
        if (userHeaderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userHeaderView");
            userHeaderView = null;
        }
        userHeaderView.updateLikeView(likePostEvent.isPraise());
    }

    public static final void registerDataListener$lambda$9(ProfilePostActivity this$0, AttentionEvent attentionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String followStatus = attentionEvent.getFollowStatus();
        UserHeaderView userHeaderView = null;
        if (Intrinsics.areEqual(followStatus, FollowStatus.UNFOLLOW.getStatus()) || Intrinsics.areEqual(followStatus, FollowStatus.FANS_FOLLOWED.getStatus())) {
            if (this$0.isSelfPage) {
                UserHeaderView userHeaderView2 = this$0.userHeaderView;
                if (userHeaderView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userHeaderView");
                } else {
                    userHeaderView = userHeaderView2;
                }
                userHeaderView.updateAttentionView(false);
                return;
            }
            UserHeaderView userHeaderView3 = this$0.userHeaderView;
            if (userHeaderView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userHeaderView");
            } else {
                userHeaderView = userHeaderView3;
            }
            userHeaderView.updateFansView(false);
            return;
        }
        if (Intrinsics.areEqual(followStatus, FollowStatus.FOLLOWED.getStatus()) || Intrinsics.areEqual(followStatus, FollowStatus.ALL_FOLLOWED.getStatus())) {
            if (this$0.isSelfPage) {
                UserHeaderView userHeaderView4 = this$0.userHeaderView;
                if (userHeaderView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userHeaderView");
                } else {
                    userHeaderView = userHeaderView4;
                }
                userHeaderView.updateAttentionView(true);
                return;
            }
            UserHeaderView userHeaderView5 = this$0.userHeaderView;
            if (userHeaderView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userHeaderView");
            } else {
                userHeaderView = userHeaderView5;
            }
            userHeaderView.updateFansView(true);
        }
    }

    public static final void registerDataListener$lambda$10(ProfilePostActivity this$0, UserBackgroundUpdateEvent userBackgroundUpdateEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.backgroundImage = userBackgroundUpdateEvent.getBackgroundUrl();
        ImageView imageView = this$0.ivBg;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView = null;
        }
        ImageViewExtensionsKt.load(imageView, userBackgroundUpdateEvent.getBackgroundUrl(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$loginVerify$1 */
    /* JADX INFO: compiled from: ProfilePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$loginVerify$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {605, 606}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LoginVerifyType $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227431(LoginVerifyType loginVerifyType, Continuation<? super C227431> continuation) {
            super(2, continuation);
            this.$type = loginVerifyType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostActivity.this.new C227431(this.$type, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws UnsupportedEncodingException {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.isLogin(this);
                if (obj == coroutine_suspended) {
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
            if (((Boolean) obj).booleanValue()) {
                ProfilePostActivity.this.handleBiz(this.$type);
            } else {
                UserCenter userCenter2 = UserCenter.INSTANCE;
                this.label = 2;
                if (userCenter2.startLogin(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void loginVerify(LoginVerifyType type) {
        this.type = type;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C227431(type, null), 3, null);
    }

    public final void handleBiz(LoginVerifyType type) throws UnsupportedEncodingException {
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            showBlockDialog();
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            reportUserPost$default(this, this.homepageHavanaId, null, 2, null);
        } else {
            String str = this.homepageHavanaId;
            if (str != null) {
                doChat(str);
            }
        }
    }

    public final void updateProfileView(ProfilePostInfo profilePostInfo) {
        if (abNormalState(profilePostInfo)) {
            updateAbNormalView(profilePostInfo);
            return;
        }
        initTab(profilePostInfo);
        updateAdapterData(profilePostInfo);
        updateView(profilePostInfo);
    }

    public final void initTab(ProfilePostInfo profilePostInfo) {
        List<ProfilePostInfo.ProfileLocationInfo> listListOf;
        if (profilePostInfo.getLocation() != null) {
            listListOf = getLocationList(profilePostInfo);
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new ProfilePostInfo.ProfileLocationInfo("帖子", ProfileTabType.PROFILE_POST.getType(), profilePostInfo.getPostCount()));
        }
        for (ProfilePostInfo.ProfileLocationInfo profileLocationInfo : listListOf) {
            String tabType = profileLocationInfo.getTabType();
            if (Intrinsics.areEqual(tabType, ProfileTabType.PROFILE_POST.getType())) {
                profileLocationInfo.setPostCount(profilePostInfo.getPostCount());
            } else if (Intrinsics.areEqual(tabType, ProfileTabType.PROFILE_UNLOCKED.getType())) {
                profileLocationInfo.setPostCount(profilePostInfo.getPaidPostCount());
            } else if (Intrinsics.areEqual(tabType, ProfileTabType.PROFILE_NOTE.getType())) {
                profileLocationInfo.setPostCount(profilePostInfo.getNoteCount());
            }
        }
        ProfileTabLayout profileTabLayout = this.tabLocation;
        ViewPager2 viewPager2 = null;
        if (profileTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
            profileTabLayout = null;
        }
        profileTabLayout.setTabContentList(listListOf);
        ProfilePostFragmentAdapter profilePostFragmentAdapter = this.fragmentAdapter;
        if (profilePostFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            profilePostFragmentAdapter = null;
        }
        profilePostFragmentAdapter.setData(listListOf);
        ProfileTabLayout profileTabLayout2 = this.tabLocation;
        if (profileTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
            profileTabLayout2 = null;
        }
        ViewPager2 viewPager22 = this.viewPager;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager22 = null;
        }
        profileTabLayout2.setUpWithViewPager2(viewPager22);
        String str = this.initialTabType;
        if (str != null) {
            Iterator<ProfilePostInfo.ProfileLocationInfo> it = listListOf.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(it.next().getTabType(), str)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                ViewPager2 viewPager23 = this.viewPager;
                if (viewPager23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager23 = null;
                }
                viewPager23.setCurrentItem(i, false);
            }
            this.initialTabType = null;
        }
        ViewPager2 viewPager24 = this.viewPager;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager2 = viewPager24;
        }
        updateCourseFilterVisibility(viewPager2.getCurrentItem());
    }

    public final List<ProfilePostInfo.ProfileLocationInfo> getLocationList(ProfilePostInfo postInfo) {
        ArrayList arrayList = new ArrayList();
        List<ProfilePostInfo.ProfileLocationInfo> location = postInfo.getLocation();
        if (location != null) {
            for (ProfilePostInfo.ProfileLocationInfo profileLocationInfo : location) {
                if (profileLocationInfo != null) {
                    arrayList.add(profileLocationInfo);
                }
            }
        }
        return arrayList;
    }

    public final void updateAdapterData(ProfilePostInfo profilePostInfo) {
        ImageView imageView;
        PostUserInfo user = profilePostInfo.getUser();
        if (user != null) {
            user.setOneself(profilePostInfo.isOneself());
            user.setFansCount(profilePostInfo.getFansCount());
            user.setFollowCount(profilePostInfo.getFollowCount());
            user.setPostPraiseCount(profilePostInfo.getPostPraiseCount());
        }
        PostUserInfo user2 = profilePostInfo.getUser();
        UserHeaderView userHeaderView = null;
        String backgroundImage = user2 != null ? user2.getBackgroundImage() : null;
        this.backgroundImage = backgroundImage;
        if (backgroundImage == null) {
            backgroundImage = "https://gw.alicdn.com/imgextra/i4/O1CN01lkGIoM1ey74AAZJEY_!!6000000003939-0-tps-750-480.jpg";
        }
        String str = backgroundImage;
        ImageView imageView2 = this.ivBg;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        ImageViewExtensionsKt.load(imageView, str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        ImageView imageView3 = this.ivBg;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView3 = null;
        }
        ViewExtensionsKt.visible(imageView3);
        PostUserInfo user3 = profilePostInfo.getUser();
        if (user3 != null) {
            UserHeaderView userHeaderView2 = this.userHeaderView;
            if (userHeaderView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userHeaderView");
            } else {
                userHeaderView = userHeaderView2;
            }
            userHeaderView.setData(user3);
        }
    }

    public final void showBlockDialog() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = Resource.getString(R$string.block_dialog_title);
        Object[] objArr = new Object[1];
        String str = this.nickname;
        objArr[0] = (str == null || str.length() == 0) ? "" : this.nickname;
        String str2 = String.format(string, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(str2, Resource.getString(R$string.block_dialog_content), Resource.getString(R$string.btn_positive_text), Resource.getString(R$string.btn_negative_text));
        normalConfirmDialogNewInstance.setContentGravity(17);
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$showBlockDialog$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$showBlockDialog$1$1$1 */
            /* JADX INFO: compiled from: ProfilePostActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$showBlockDialog$1$1$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {706}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nProfilePostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostActivity.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostActivity$showBlockDialog$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1035:1\n1#2:1036\n*E\n"})
            public static final class C227511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ProfilePostActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C227511(ProfilePostActivity profilePostActivity, Continuation<? super C227511> continuation) {
                    super(2, continuation);
                    this.this$0 = profilePostActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C227511(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C227511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        String str = this.this$0.homepageHavanaId;
                        if (str != null) {
                            BlackUserViewModel blackUserViewModel = this.this$0.getBlackUserViewModel();
                            this.label = 1;
                            if (blackUserViewModel.removeBlackUser(str, "BLOCK", this) == coroutine_suspended) {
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

            public final void invoke(boolean z) {
                if (z) {
                    CoroutineExtensionsKt.launch$default((AppCompatActivity) this.this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C227511(this.this$0, null), 2, (Object) null);
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public static /* synthetic */ void reportUserPost$default(ProfilePostActivity profilePostActivity, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        profilePostActivity.reportUserPost(str, str2);
    }

    public final void reportUserPost(String userId, String postId) {
        String report_user_url;
        Log.d("ProfilePostActivity", "reportUserPost: " + userId + ' ' + postId);
        if (userId == null || StringsKt__StringsJVMKt.isBlank(userId)) {
            return;
        }
        try {
            Uri uri = Uri.parse(LocalUrlConfig.INSTANCE.getREPORT_USER_URL());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (postId == null || postId.length() == 0) {
                postId = "";
            }
            String string = builderBuildUpon.appendQueryParameter("postId", postId).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            report_user_url = string + Typography.amp + ("reportUserId=" + userId);
        } catch (Exception e) {
            Log.d("ProfilePostActivity", "reportUserPost: " + e.getMessage());
            report_user_url = LocalUrlConfig.INSTANCE.getREPORT_USER_URL();
        }
        Log.d("ProfilePostActivity", "reportUserPost: " + report_user_url);
        RouterExtensionsKt.openWebViewUrl((Activity) this, report_user_url);
    }

    public final void updateBgProfilePost(int offset) {
        ImageView imageView = this.ivBg;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = -offset;
        ImageView imageView3 = this.ivBg;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setLayoutParams(layoutParams2);
    }

    private final void registerHeaderPullEvent() {
        ProfileRefreshHeader profileRefreshHeader = this.refreshHeader;
        if (profileRefreshHeader == null) {
            return;
        }
        profileRefreshHeader.setOnScrollDistanceListener(new Function2<Integer, Integer, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity.registerHeaderPullEvent.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, Integer num2) {
                invoke(num.intValue(), num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i, int i2) {
                float f = 1 + (i / ProfilePostActivity.this.adjustOffsetX);
                ProfilePostActivity profilePostActivity = ProfilePostActivity.this;
                ImageView imageView = profilePostActivity.ivBg;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView = null;
                }
                profilePostActivity.scaleImageFromTopCenter(imageView, f);
            }
        });
    }

    public final void updateView(ProfilePostInfo profilePostInfo) {
        String socialAuthType;
        ImageView imageView;
        PostUserInfo user = profilePostInfo.getUser();
        String strIsOneself = profilePostInfo.isOneself();
        this.lastFollowStatus = profilePostInfo.getFollowedStatus();
        if (user != null) {
            String avatarUrl = user.getAvatarUrl();
            final String defaultAvatar = (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) ? UserCenter.INSTANCE.getDefaultAvatar() : user.getAvatarUrl();
            ImageView imageView2 = null;
            if (defaultAvatar != null) {
                ImageView imageView3 = this.ivHeader;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivHeader");
                    imageView3 = null;
                }
                ImageViewExtensionsKt.load(imageView3, defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                ImageView imageView4 = this.ivHeader;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivHeader");
                    imageView4 = null;
                }
                ViewExtensionsKt.setOnThrottleClickListener(imageView4, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$updateView$1$1$1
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
                        PhotoPreviewUtil.previewPicture$default(PhotoPreviewUtil.INSTANCE, this.this$0, 0, CollectionsKt__CollectionsJVMKt.listOf(defaultAvatar), false, null, 16, null);
                    }
                });
            }
            String campusNickName = user.getCampusNickName();
            if (campusNickName != null) {
                TextView textView = this.tvNickname;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
                    textView = null;
                }
                textView.setText(campusNickName);
            }
            TextView textView2 = this.tvNickname;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
                textView2 = null;
            }
            TextViewExtensionsKt.applyVipNicknameStyle(textView2, user.getVipType());
            if (Intrinsics.areEqual(user.getAuthStatus(), AuthStatus.AUTHENTICATE_FAILED.getValue())) {
                TextView textView3 = this.tvCampusName;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
                    textView3 = null;
                }
                ViewExtensionsKt.gone(textView3);
            }
            String campusName = user.getCampusName();
            if (campusName != null) {
                TextView textView4 = this.tvCampusName;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCampusName");
                    textView4 = null;
                }
                textView4.setText(campusName);
            }
            if (strIsOneself == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.FALSE)) {
                ImageView imageView5 = this.ivPostMore;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                    imageView5 = null;
                }
                ViewExtensionsKt.gone(imageView5);
            } else {
                ImageView imageView6 = this.ivPostMore;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                    imageView6 = null;
                }
                ViewExtensionsKt.visible(imageView6);
            }
            if (Intrinsics.areEqual(user.getSocialAuthStatus(), AuthStatus.AUTHENTICATED.getValue()) && (socialAuthType = user.getSocialAuthType()) != null && !StringsKt__StringsJVMKt.isBlank(socialAuthType)) {
                ImageView imageView7 = this.ivOfficialAuth;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                    imageView7 = null;
                }
                ViewExtensionsKt.visible(imageView7);
                SocialAuthMarkUtil socialAuthMarkUtil = SocialAuthMarkUtil.INSTANCE;
                ImageView imageView8 = this.ivOfficialAuth;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                    imageView = null;
                } else {
                    imageView = imageView8;
                }
                SocialAuthMarkUtil.setImageConfig$default(socialAuthMarkUtil, imageView, user.getSocialAuthType(), false, 4, null);
            } else {
                ImageView imageView9 = this.ivOfficialAuth;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                } else {
                    imageView2 = imageView9;
                }
                ViewExtensionsKt.gone(imageView2);
            }
        }
        String followedStatus = profilePostInfo.getFollowedStatus();
        if (followedStatus != null) {
            updateAttentionView(followedStatus);
        }
    }

    private final void updateAttentionView(String status) {
        TextView textView = null;
        TextView textView2 = null;
        ConstraintLayout constraintLayout = null;
        TextView textView3 = null;
        TextView textView4 = null;
        TextView textView5 = null;
        if (Intrinsics.areEqual(status, FollowStatus.UNKNOWN.getStatus())) {
            if (!UserCenter.INSTANCE.isLoginSync()) {
                ConstraintLayout constraintLayout2 = this.clCareAndChat;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clCareAndChat");
                    constraintLayout2 = null;
                }
                ViewExtensionsKt.visible(constraintLayout2);
                ConstraintLayout constraintLayout3 = this.clCaredAndChat;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clCaredAndChat");
                    constraintLayout3 = null;
                }
                ViewExtensionsKt.gone(constraintLayout3);
                ImageView imageView = this.ivCare;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivCare");
                    imageView = null;
                }
                imageView.setImageResource(com.tmall.campus.profile.R$drawable.ic_like_add);
                TextView textView6 = this.tvCare;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCare");
                } else {
                    textView2 = textView6;
                }
                textView2.setText(Resource.getString(com.tmall.campus.profile.R$string.profile_post_care));
                return;
            }
            ConstraintLayout constraintLayout4 = this.clCareAndChat;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCareAndChat");
                constraintLayout4 = null;
            }
            ViewExtensionsKt.gone(constraintLayout4);
            ConstraintLayout constraintLayout5 = this.clCaredAndChat;
            if (constraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCaredAndChat");
            } else {
                constraintLayout = constraintLayout5;
            }
            ViewExtensionsKt.gone(constraintLayout);
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.FOLLOWED.getStatus())) {
            ConstraintLayout constraintLayout6 = this.clCareAndChat;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCareAndChat");
                constraintLayout6 = null;
            }
            ViewExtensionsKt.gone(constraintLayout6);
            ConstraintLayout constraintLayout7 = this.clCaredAndChat;
            if (constraintLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCaredAndChat");
                constraintLayout7 = null;
            }
            ViewExtensionsKt.visible(constraintLayout7);
            ImageView imageView2 = this.ivCared;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCared");
                imageView2 = null;
            }
            imageView2.setImageResource(com.tmall.campus.profile.R$drawable.ic_like_hook);
            TextView textView7 = this.tvCared;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCared");
            } else {
                textView3 = textView7;
            }
            textView3.setText(Resource.getString(com.tmall.campus.profile.R$string.profile_post_cared));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.UNFOLLOW.getStatus())) {
            ConstraintLayout constraintLayout8 = this.clCareAndChat;
            if (constraintLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCareAndChat");
                constraintLayout8 = null;
            }
            ViewExtensionsKt.visible(constraintLayout8);
            ConstraintLayout constraintLayout9 = this.clCaredAndChat;
            if (constraintLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCaredAndChat");
                constraintLayout9 = null;
            }
            ViewExtensionsKt.gone(constraintLayout9);
            ImageView imageView3 = this.ivCare;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCare");
                imageView3 = null;
            }
            imageView3.setImageResource(com.tmall.campus.profile.R$drawable.ic_like_add);
            TextView textView8 = this.tvCare;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCare");
            } else {
                textView4 = textView8;
            }
            textView4.setText(Resource.getString(com.tmall.campus.profile.R$string.profile_post_care));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.FANS_FOLLOWED.getStatus())) {
            ConstraintLayout constraintLayout10 = this.clCareAndChat;
            if (constraintLayout10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCareAndChat");
                constraintLayout10 = null;
            }
            ViewExtensionsKt.visible(constraintLayout10);
            ConstraintLayout constraintLayout11 = this.clCaredAndChat;
            if (constraintLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCaredAndChat");
                constraintLayout11 = null;
            }
            ViewExtensionsKt.gone(constraintLayout11);
            ImageView imageView4 = this.ivCare;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCare");
                imageView4 = null;
            }
            imageView4.setImageResource(com.tmall.campus.profile.R$drawable.ic_like_add);
            TextView textView9 = this.tvCare;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCare");
            } else {
                textView5 = textView9;
            }
            textView5.setText(Resource.getString(com.tmall.campus.profile.R$string.profile_post_care_back));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.ALL_FOLLOWED.getStatus())) {
            ConstraintLayout constraintLayout12 = this.clCareAndChat;
            if (constraintLayout12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCareAndChat");
                constraintLayout12 = null;
            }
            ViewExtensionsKt.gone(constraintLayout12);
            ConstraintLayout constraintLayout13 = this.clCaredAndChat;
            if (constraintLayout13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCaredAndChat");
                constraintLayout13 = null;
            }
            ViewExtensionsKt.visible(constraintLayout13);
            ImageView imageView5 = this.ivCared;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCared");
                imageView5 = null;
            }
            imageView5.setImageResource(com.tmall.campus.profile.R$drawable.ic_care_switch);
            TextView textView10 = this.tvCared;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCared");
            } else {
                textView = textView10;
            }
            textView.setText(Resource.getString(com.tmall.campus.profile.R$string.profile_post_care_each_other));
        }
    }

    public final void updateAbNormalView(ProfilePostInfo profilePostInfo) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        Integer intOrNull;
        ImageView imageView4;
        PostUserInfo user = profilePostInfo.getUser();
        String strIsOneself = profilePostInfo.isOneself();
        if (user != null) {
            String status = user.getStatus();
            FrameLayout frameLayout = null;
            if (status != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(status)) != null && intOrNull.intValue() == 2) {
                SmartRefreshLayout smartRefreshLayout = this.smartRefresh;
                if (smartRefreshLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
                    smartRefreshLayout = null;
                }
                ViewExtensionsKt.gone(smartRefreshLayout);
                ConstraintLayout constraintLayout = this.clAbnormal;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAbnormal");
                    constraintLayout = null;
                }
                ViewExtensionsKt.visible(constraintLayout);
                ImageView imageView5 = this.ivPostMore;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                    imageView5 = null;
                }
                ViewExtensionsKt.gone(imageView5);
                ImageView imageView6 = this.ivAvatar;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                    imageView4 = null;
                } else {
                    imageView4 = imageView6;
                }
                ImageViewExtensionsKt.load(imageView4, UserCenter.INSTANCE.getDefaultAvatar(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                TextView textView = this.tvName;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvName");
                    textView = null;
                }
                textView.setText(Resource.getString(com.tmall.campus.profile.R$string.user_log_off));
                FrameLayout frameLayout2 = this.flAbnormal;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flAbnormal");
                } else {
                    frameLayout = frameLayout2;
                }
                frameLayout.addView(new PostStateView(this, com.tmall.campus.profile.R$drawable.ic_data_empty, Resource.getString(com.tmall.campus.profile.R$string.no_content), Integer.valueOf(com.tmall.campus.profile.R$drawable.bg_post_abnormal)));
                return;
            }
            String strIsForbidden = user.isForbidden();
            if (strIsForbidden != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsForbidden), Boolean.TRUE)) {
                SmartRefreshLayout smartRefreshLayout2 = this.smartRefresh;
                if (smartRefreshLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
                    smartRefreshLayout2 = null;
                }
                ViewExtensionsKt.gone(smartRefreshLayout2);
                ConstraintLayout constraintLayout2 = this.clAbnormal;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAbnormal");
                    constraintLayout2 = null;
                }
                ViewExtensionsKt.visible(constraintLayout2);
                ImageView imageView7 = this.ivPostMore;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                    imageView7 = null;
                }
                ViewExtensionsKt.gone(imageView7);
                ImageView imageView8 = this.ivAvatar;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                    imageView3 = null;
                } else {
                    imageView3 = imageView8;
                }
                ImageViewExtensionsKt.load(imageView3, UserCenter.INSTANCE.getDefaultAvatar(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                TextView textView2 = this.tvName;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvName");
                    textView2 = null;
                }
                textView2.setText(Resource.getString(com.tmall.campus.profile.R$string.user_banned));
                PostStateView postStateView = new PostStateView(this, com.tmall.campus.profile.R$drawable.ic_block_status, null, Integer.valueOf(com.tmall.campus.profile.R$drawable.bg_post_abnormal));
                postStateView.setOnRichTextClickListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$updateAbNormalView$1$postStateView$1$1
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
                        this.this$0.toCommunityConvention();
                    }
                });
                postStateView.setRichText(Resource.getString(com.tmall.campus.profile.R$string.account_has_been_banned), 5, 11);
                FrameLayout frameLayout3 = this.flAbnormal;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flAbnormal");
                } else {
                    frameLayout = frameLayout3;
                }
                frameLayout.addView(postStateView);
                return;
            }
            String passiveBlocked = user.getPassiveBlocked();
            if (passiveBlocked != null) {
                Boolean booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(passiveBlocked);
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(booleanStrictOrNull, bool)) {
                    SmartRefreshLayout smartRefreshLayout3 = this.smartRefresh;
                    if (smartRefreshLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
                        smartRefreshLayout3 = null;
                    }
                    ViewExtensionsKt.gone(smartRefreshLayout3);
                    ConstraintLayout constraintLayout3 = this.clAbnormal;
                    if (constraintLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clAbnormal");
                        constraintLayout3 = null;
                    }
                    ViewExtensionsKt.visible(constraintLayout3);
                    ImageView imageView9 = this.ivPostMore;
                    if (imageView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                        imageView9 = null;
                    }
                    ViewExtensionsKt.visible(imageView9);
                    ConstraintLayout constraintLayout4 = this.clCareAndChat;
                    if (constraintLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clCareAndChat");
                        constraintLayout4 = null;
                    }
                    ViewExtensionsKt.gone(constraintLayout4);
                    ConstraintLayout constraintLayout5 = this.clCaredAndChat;
                    if (constraintLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clCaredAndChat");
                        constraintLayout5 = null;
                    }
                    ViewExtensionsKt.gone(constraintLayout5);
                    if (strIsOneself == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), bool)) {
                        ImageView imageView10 = this.ivPostMore;
                        if (imageView10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                            imageView10 = null;
                        }
                        ViewExtensionsKt.visible(imageView10);
                    } else {
                        ImageView imageView11 = this.ivPostMore;
                        if (imageView11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                            imageView11 = null;
                        }
                        ViewExtensionsKt.gone(imageView11);
                    }
                    String avatarUrl = user.getAvatarUrl();
                    String defaultAvatar = (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) ? UserCenter.INSTANCE.getDefaultAvatar() : user.getAvatarUrl();
                    if (defaultAvatar != null) {
                        ImageView imageView12 = this.ivAvatar;
                        if (imageView12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                            imageView2 = null;
                        } else {
                            imageView2 = imageView12;
                        }
                        ImageViewExtensionsKt.load(imageView2, defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    }
                    String campusNickName = user.getCampusNickName();
                    if (campusNickName != null) {
                        TextView textView3 = this.tvName;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvName");
                            textView3 = null;
                        }
                        textView3.setText(campusNickName);
                    }
                    FrameLayout frameLayout4 = this.flAbnormal;
                    if (frameLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flAbnormal");
                    } else {
                        frameLayout = frameLayout4;
                    }
                    frameLayout.addView(new PostStateView(this, com.tmall.campus.profile.R$drawable.ic_block_status, Resource.getString(com.tmall.campus.profile.R$string.be_pulled_black), Integer.valueOf(com.tmall.campus.profile.R$drawable.bg_post_abnormal)));
                    return;
                }
            }
            String activeBlocked = user.getActiveBlocked();
            if (activeBlocked != null) {
                Boolean booleanStrictOrNull2 = StringsKt__StringsKt.toBooleanStrictOrNull(activeBlocked);
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(booleanStrictOrNull2, bool2)) {
                    SmartRefreshLayout smartRefreshLayout4 = this.smartRefresh;
                    if (smartRefreshLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
                        smartRefreshLayout4 = null;
                    }
                    ViewExtensionsKt.gone(smartRefreshLayout4);
                    ConstraintLayout constraintLayout6 = this.clAbnormal;
                    if (constraintLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clAbnormal");
                        constraintLayout6 = null;
                    }
                    ViewExtensionsKt.visible(constraintLayout6);
                    ImageView imageView13 = this.ivPostMore;
                    if (imageView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                        imageView13 = null;
                    }
                    ViewExtensionsKt.visible(imageView13);
                    ConstraintLayout constraintLayout7 = this.clCareAndChat;
                    if (constraintLayout7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clCareAndChat");
                        constraintLayout7 = null;
                    }
                    ViewExtensionsKt.gone(constraintLayout7);
                    ConstraintLayout constraintLayout8 = this.clCaredAndChat;
                    if (constraintLayout8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clCaredAndChat");
                        constraintLayout8 = null;
                    }
                    ViewExtensionsKt.gone(constraintLayout8);
                    if (strIsOneself == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), bool2)) {
                        ImageView imageView14 = this.ivPostMore;
                        if (imageView14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                            imageView14 = null;
                        }
                        ViewExtensionsKt.visible(imageView14);
                    } else {
                        ImageView imageView15 = this.ivPostMore;
                        if (imageView15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivPostMore");
                            imageView15 = null;
                        }
                        ViewExtensionsKt.gone(imageView15);
                    }
                    String avatarUrl2 = user.getAvatarUrl();
                    String defaultAvatar2 = (avatarUrl2 == null || StringsKt__StringsJVMKt.isBlank(avatarUrl2)) ? UserCenter.INSTANCE.getDefaultAvatar() : user.getAvatarUrl();
                    if (defaultAvatar2 != null) {
                        ImageView imageView16 = this.ivAvatar;
                        if (imageView16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                            imageView = null;
                        } else {
                            imageView = imageView16;
                        }
                        ImageViewExtensionsKt.load(imageView, defaultAvatar2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    }
                    String campusNickName2 = user.getCampusNickName();
                    if (campusNickName2 != null) {
                        TextView textView4 = this.tvName;
                        if (textView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvName");
                            textView4 = null;
                        }
                        textView4.setText(campusNickName2);
                    }
                    FrameLayout frameLayout5 = this.flAbnormal;
                    if (frameLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flAbnormal");
                    } else {
                        frameLayout = frameLayout5;
                    }
                    frameLayout.addView(new PostStateView(this, com.tmall.campus.profile.R$drawable.ic_block_status, Resource.getString(com.tmall.campus.profile.R$string.pulled_black_other), Integer.valueOf(com.tmall.campus.profile.R$drawable.bg_profile_post_header)));
                }
            }
        }
    }

    public final boolean abNormalState(ProfilePostInfo profilePostInfo) {
        Integer intOrNull;
        Boolean booleanStrictOrNull;
        PostUserInfo user = profilePostInfo.getUser();
        if (user != null) {
            String activeBlocked = user.getActiveBlocked();
            this.blockStatus = (activeBlocked == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(activeBlocked)) == null) ? false : booleanStrictOrNull.booleanValue();
            this.nickname = user.getCampusNickName();
            String status = user.getStatus();
            if (status != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(status)) != null && intOrNull.intValue() == 2) {
                return true;
            }
            String strIsForbidden = user.isForbidden();
            if (strIsForbidden != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsForbidden), Boolean.TRUE)) {
                return true;
            }
            String passiveBlocked = user.getPassiveBlocked();
            if (passiveBlocked != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(passiveBlocked), Boolean.TRUE)) {
                return true;
            }
            String activeBlocked2 = user.getActiveBlocked();
            if (activeBlocked2 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(activeBlocked2), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    private final void doChat(String userId) throws UnsupportedEncodingException {
        String strDecryptUserId = DecryptUtil.INSTANCE.decryptUserId(userId);
        if (strDecryptUserId == null || StringsKt__StringsJVMKt.isBlank(strDecryptUserId)) {
            ToastUtils.showToast$default(Resource.getString(R$string.common_server_error_toast), 0, 2, null);
        } else {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C227291(strDecryptUserId, null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$doChat$1 */
    /* JADX INFO: compiled from: ProfilePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$doChat$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_MODE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $decryptedUserId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227291(String str, Continuation<? super C227291> continuation) {
            super(2, continuation);
            this.$decryptedUserId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostActivity.this.new C227291(this.$decryptedUserId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Messager messager = Messager.INSTANCE;
                ProfilePostActivity profilePostActivity = ProfilePostActivity.this;
                String str = this.$decryptedUserId;
                PostInfo postInfo = profilePostActivity.fromPostInfo;
                this.label = 1;
                if (messager.createSession(profilePostActivity, str, postInfo, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        BrightnessUtils.INSTANCE.restoreLastBrightness(this);
        if (this.isGotoEditProfile) {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C227451(null), 2, (Object) null);
            this.isGotoEditProfile = false;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$onResume$1 */
    /* JADX INFO: compiled from: ProfilePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$onResume$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {933}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227451(Continuation<? super C227451> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostActivity.this.new C227451(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfilePostActivity.this.pageInfo.reset();
                ProfilePostActivity profilePostActivity = ProfilePostActivity.this;
                this.label = 1;
                if (profilePostActivity.refresh(this) == coroutine_suspended) {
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
    public final void stopRefresh() {
        hideLoading();
        SmartRefreshLayout smartRefreshLayout = this.smartRefresh;
        SmartRefreshLayout smartRefreshLayout2 = null;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
            smartRefreshLayout = null;
        }
        if (smartRefreshLayout.isRefreshing()) {
            SmartRefreshLayout smartRefreshLayout3 = this.smartRefresh;
            if (smartRefreshLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("smartRefresh");
            } else {
                smartRefreshLayout2 = smartRefreshLayout3;
            }
            smartRefreshLayout2.finishRefresh();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    @Nullable
    public ViewGroup getStateViewContainer() {
        return (ViewGroup) findViewById(com.tmall.campus.p1499ui.R$id.fl_loading);
    }

    public final Object refresh(Continuation<? super Unit> continuation) throws UnsupportedEncodingException {
        Object objRefreshPost = getProfilePostViewModel().refreshPost(this.pageInfo.getPage(), 10, (32 & 4) != 0 ? null : this.homepageHavanaId, (32 & 8) != 0 ? null : this.pageInfo.getCurPageCursor(), (32 & 16) != 0 ? null : ProfileTabType.PROFILE_POST.getType(), (32 & 32) != 0 ? null : null, continuation);
        return objRefreshPost == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRefreshPost : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) throws UnsupportedEncodingException {
        showLoading();
        Object objRefreshPost = getProfilePostViewModel().refreshPost(this.pageInfo.getPage(), 10, (32 & 4) != 0 ? null : this.homepageHavanaId, (32 & 8) != 0 ? null : this.pageInfo.getCurPageCursor(), (32 & 16) != 0 ? null : ProfileTabType.PROFILE_POST.getType(), (32 & 32) != 0 ? null : null, continuation);
        return objRefreshPost == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRefreshPost : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_zdz_mine";
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$startWork$1 */
    /* JADX INFO: compiled from: ProfilePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$startWork$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {960}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227521(Continuation<? super C227521> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostActivity.this.new C227521(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfilePostActivity profilePostActivity = ProfilePostActivity.this;
                this.label = 1;
                if (profilePostActivity.refresh(true, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() throws UnsupportedEncodingException {
        getProfilePostViewModel().loadFirstPageCache(this.homepageHavanaId);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new C227521(null), 2, null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        UserCallback userCallback = this.userUpdateHandler;
        if (userCallback != null) {
            UserCenter.INSTANCE.unregisterUserUpdateHandler(userCallback);
        }
    }

    public final void scaleImageFromTopCenter(ImageView imageView, float scaleFactor) {
        Drawable drawable = imageView.getDrawable();
        if (drawable == null || imageView.getWidth() == 0 || imageView.getHeight() == 0) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        Matrix matrix = new Matrix();
        matrix.setScale(scaleFactor, scaleFactor, intrinsicWidth / 2, 0.0f);
        imageView.setImageMatrix(matrix);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.AttentionCallback
    public void updateFollowView(@NotNull String havanaId, @NotNull String followStatus) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        updateAttentionView(followStatus);
        this.lastFollowStatus = followStatus;
    }

    @Override // com.tmall.campus.profile.ui.profilepost.ProfilePostFragment.OnPostCountChangeListener
    public void onPostCountChanged(int count) {
        ViewPager2 viewPager2 = this.viewPager;
        ProfileTabLayout profileTabLayout = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        int currentItem = viewPager2.getCurrentItem();
        ProfileTabLayout profileTabLayout2 = this.tabLocation;
        if (profileTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
            profileTabLayout2 = null;
        }
        List<ProfilePostInfo.ProfileLocationInfo> profileTabList = profileTabLayout2.getProfileTabList();
        if (currentItem < profileTabList.size()) {
            profileTabList.get(currentItem).setPostCount(String.valueOf(count));
            ProfileTabLayout profileTabLayout3 = this.tabLocation;
            if (profileTabLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
            } else {
                profileTabLayout = profileTabLayout3;
            }
            profileTabLayout.updateTabCount(currentItem, count);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$onDataUpdated$1 */
    /* JADX INFO: compiled from: ProfilePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$onDataUpdated$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProfilePostInfo $profilePostInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227441(ProfilePostInfo profilePostInfo, Continuation<? super C227441> continuation) {
            super(2, continuation);
            this.$profilePostInfo = profilePostInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfilePostActivity.this.new C227441(this.$profilePostInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ProfilePostActivity.this.updateProfileView(this.$profilePostInfo);
                ProfilePostActivity.this.stopRefresh();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.tmall.campus.profile.ui.profilepost.ProfilePostFragment.OnDataUpdateListener
    public void onDataUpdated(@NotNull ProfilePostInfo profilePostInfo) {
        Intrinsics.checkNotNullParameter(profilePostInfo, "profilePostInfo");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C227441(profilePostInfo, null), 2, (Object) null);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        if (ev != null && ev.getAction() == 0) {
            this.dX = ev.getX();
            this.dY = ev.getY();
        } else if (ev != null && ev.getAction() == 1) {
            this.dX = 0.0f;
            this.dY = 0.0f;
        } else if (ev != null && ev.getAction() == 2) {
            if (Math.abs(ev.getX() - this.dX) > Math.abs(ev.getY() - this.dY)) {
                ViewPager2 viewPager2 = this.viewPager;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager2 = null;
                }
                viewPager2.setUserInputEnabled(true);
            }
        }
        return super.dispatchTouchEvent(ev);
    }
}
