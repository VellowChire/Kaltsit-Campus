package com.tmall.common.community;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.luck.picture.lib.entity.LocalMedia;
import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.orange.util.MD5Util;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.DownloadInfo;
import com.tmall.campus.p1499ui.bean.FlowerRankInfo;
import com.tmall.campus.p1499ui.bean.FlowerRankInfoEvent;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.PaidContent;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.bean.PurchasePostInfo;
import com.tmall.campus.p1499ui.bean.RankInfo;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.manager.DownloadManager;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.CommunityFirstLikeUtil;
import com.tmall.campus.p1499ui.util.PostImageUrlUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.SocialAuthMarkUtil;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.p1499ui.widget.CircleProgressView;
import com.tmall.campus.p1499ui.widget.FlowerCountView;
import com.tmall.campus.p1499ui.widget.PostVoteView;
import com.tmall.campus.p1499ui.widget.TripleAvatarView;
import com.tmall.campus.p1499ui.widget.community.AICategoryInfo;
import com.tmall.campus.p1499ui.widget.community.CommunityResManager;
import com.tmall.campus.p1499ui.widget.community.CommunityUIExtensionsKt;
import com.tmall.campus.p1499ui.widget.community.CommunityUIUtils;
import com.tmall.campus.p1499ui.widget.community.FindPartnerSource;
import com.tmall.campus.p1499ui.widget.community.ICommunityProvider;
import com.tmall.campus.p1499ui.widget.community.PostDetailRefreshEvent;
import com.tmall.campus.p1499ui.widget.community.PostPhotoAdapter;
import com.tmall.campus.p1499ui.widget.community.PostShareHelper;
import com.tmall.campus.p1499ui.widget.community.TopPostRetractManager;
import com.tmall.campus.p1499ui.widget.dialog.AiPostBottomDialog;
import com.tmall.campus.p1499ui.widget.dialog.PAGAnimationDialog;
import com.tmall.campus.p1499ui.widget.dialog.PublicAndDeletePostBottomDialog;
import com.tmall.campus.p1499ui.widget.dialog.ResourceListDialog;
import com.tmall.campus.p1499ui.widget.dialog.SendFlowerDialog;
import com.tmall.campus.p1499ui.widget.dialog.ShareAndReportBottomDialog;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.FileSizeUtils;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.NetworkUtils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: FindPartnerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0090\u00022\u00020\u0001:\u0002\u0090\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001e\u0010»\u0001\u001a\u00020K2\u0013\u0010¼\u0001\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010¾\u0001\u0018\u00010½\u0001H\u0002J'\u0010¿\u0001\u001a\u00020K2\b\u0010À\u0001\u001a\u00030¤\u00012\b\u0010Á\u0001\u001a\u00030Â\u00012\b\u0010Ã\u0001\u001a\u00030Ä\u0001H\u0002J\u0011\u0010Å\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J0\u0010Æ\u0001\u001a\u0016\u0012\u0005\u0012\u00030È\u00010Ç\u0001j\n\u0012\u0005\u0012\u00030È\u0001`É\u00012\u0011\u0010¼\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¾\u00010½\u0001H\u0002J\t\u0010Ê\u0001\u001a\u00020JH\u0002J\n\u0010Ë\u0001\u001a\u0005\u0018\u00010Ì\u0001J\b\u0010Í\u0001\u001a\u00030Î\u0001J\u0011\u0010Ï\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u0010Ð\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001d2\u000b\b\u0002\u0010Ñ\u0001\u001a\u0004\u0018\u00010JH\u0002J\u001d\u0010Ò\u0001\u001a\u00020J2\t\u0010Ó\u0001\u001a\u0004\u0018\u00010J2\u0007\u0010Ô\u0001\u001a\u00020,H\u0002J\u0011\u0010Õ\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003J\u0011\u0010Ö\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\t\u0010×\u0001\u001a\u00020KH\u0002J\u0011\u0010Ø\u0001\u001a\u00020K2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\t\u0010Ù\u0001\u001a\u00020,H\u0002J\u0011\u0010Ú\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0011\u0010Û\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\t\u0010Ü\u0001\u001a\u00020KH\u0002J\u0012\u0010Ý\u0001\u001a\u00020K2\u0007\u0010Þ\u0001\u001a\u00020\u001dH\u0002J\u0011\u0010ß\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0007\u0010à\u0001\u001a\u00020KJ\u0011\u0010á\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0007\u0010â\u0001\u001a\u00020KJ\u0011\u0010ã\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0007\u0010ä\u0001\u001a\u00020KJ\u0011\u0010å\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0011\u0010æ\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0011\u0010ç\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\t\u0010è\u0001\u001a\u00020KH\u0002J\t\u0010é\u0001\u001a\u00020KH\u0002J\t\u0010ê\u0001\u001a\u00020KH\u0002J\u0007\u0010ë\u0001\u001a\u00020KJ\u001b\u0010ì\u0001\u001a\u00020K2\u0007\u0010í\u0001\u001a\u00020J2\u0007\u0010î\u0001\u001a\u00020JH\u0002J\u0010\u0010ï\u0001\u001a\u00020K2\u0007\u0010\u0085\u0001\u001a\u00020JJ\u0011\u0010ð\u0001\u001a\u00020K2\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001J\u001b\u0010ñ\u0001\u001a\u00020K2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0097\u0001\u001a\u00030\u0098\u0001J\u0011\u0010ò\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0011\u0010ó\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0011\u0010ô\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\"\u0010õ\u0001\u001a\u00020K2\u0007\u0010ö\u0001\u001a\u00020J2\u0007\u0010÷\u0001\u001a\u00020JH\u0082@¢\u0006\u0003\u0010ø\u0001J\u0011\u0010ù\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010ú\u0001\u001a\u00020K2\u0007\u0010û\u0001\u001a\u00020JJ\u0011\u0010ü\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u000f\u0010ý\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0011\u0010þ\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0019\u0010ÿ\u0001\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0080\u0002\u001a\u00030\u0081\u0002J\u0012\u0010\u0082\u0002\u001a\u00020K2\u0007\u0010\u0083\u0002\u001a\u00020,H\u0002J\u001e\u0010\u0084\u0002\u001a\u00020K2\n\u0010\u0085\u0002\u001a\u0005\u0018\u00010\u0086\u00022\u0007\u0010\u0087\u0002\u001a\u00020,H\u0002J\u0011\u0010\u0088\u0002\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0011\u0010\u0089\u0002\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010\u008a\u0002\u001a\u00020K2\u0007\u0010\u008b\u0002\u001a\u00020\tH\u0002J\t\u0010\u008c\u0002\u001a\u00020KH\u0002J\u0011\u0010\u008d\u0002\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001c\u0010\u008e\u0002\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\u001d2\u000b\b\u0002\u0010\u008f\u0002\u001a\u0004\u0018\u00010JR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010-\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0004\n\u0002\u0010.R\u000e\u0010/\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020<X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010H\u001a\u0016\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020K\u0018\u00010IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR.\u0010P\u001a\u0016\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020K\u0018\u00010IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010OR(\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020K\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR(\u0010Y\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020K\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010V\"\u0004\b[\u0010XR*\u0010\\\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0004\u0012\u00020K\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010V\"\u0004\b^\u0010XR\"\u0010_\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010`X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR.\u0010e\u001a\u0016\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020K\u0018\u00010IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010M\"\u0004\bg\u0010OR(\u0010h\u001a\u0010\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020K\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010V\"\u0004\bj\u0010XR\"\u0010k\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010`X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010b\"\u0004\bm\u0010dR*\u0010n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0004\u0012\u00020K\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010V\"\u0004\bp\u0010XR2\u0010q\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0004\u0012\u00020K\u0018\u00010IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010M\"\u0004\bs\u0010OR.\u0010t\u001a\u0016\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020K\u0018\u00010IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010M\"\u0004\bv\u0010OR(\u0010w\u001a\u0010\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020K\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010V\"\u0004\by\u0010XR(\u0010z\u001a\u0010\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020K\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010V\"\u0004\b|\u0010XR=\u0010}\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0004\u0012\u00020K\u0018\u00010~X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0010\u0010\u0083\u0001\u001a\u00030\u0084\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0085\u0001\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0086\u0001\u001a\u00030\u0087\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0088\u0001\u001a\u00030\u0089\u0001X\u0082.¢\u0006\u0002\n\u0000R#\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0010\u0010\u0090\u0001\u001a\u00030\u0091\u0001X\u0082.¢\u0006\u0002\n\u0000R\u001f\u0010\u0092\u0001\u001a\u00020,X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0012\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u0099\u0001\u001a\u00020\tX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0012\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010¡\u0001\u001a\u00030¢\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010£\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010¥\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010¦\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010§\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010¨\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010©\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010ª\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010«\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010¬\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u00ad\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010®\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010¯\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010°\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010±\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010²\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010³\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010´\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010µ\u0001\u001a\u00030¤\u0001X\u0082.¢\u0006\u0002\n\u0000R#\u0010¶\u0001\u001a\u0005\u0018\u00010·\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bº\u0001\u0010\u008f\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001¨\u0006\u0091\u0002"}, m86443d2 = {"Lcom/tmall/common/community/FindPartnerView;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/tmall/campus/ui/widget/community/PostPhotoAdapter;", "audioPlayView", "Lcom/tmall/common/community/PostAudioView;", "clAttention", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clChat", "clComment", "clDownloadMaterial", "clLike", "clMore", "clPhoto", "clPost", "clRetract", "clSameSchoolTag", "clTopping", "clVerCompatibility", "data", "Lcom/tmall/campus/ui/bean/PostInfo;", "flAiRealTag", "Landroid/widget/FrameLayout;", "flAiTag", "flBenefitLink", "flContent", "flLinkTag", "flRightContent", "flowerCountView", "Lcom/tmall/campus/ui/widget/FlowerCountView;", "groupChat", "Landroidx/constraintlayout/widget/Group;", "groupCouponCardView", "Lcom/tmall/common/community/GroupCouponCardView;", "isPaidGoodsPost", "", "isSystemPost", "Ljava/lang/Boolean;", "ivAvatar", "Landroid/widget/ImageView;", "ivDownload", "ivGender", "ivLike", "ivMore", "ivOfficialAuth", "ivPostStatus", "ivSpecialLink", "ivUnlockArrow", "llCommonLink", "llDownload", "llFlowerGuide", "Landroid/view/View;", "llFlowerList", "llPrice", "llTail", "llUnlockNow", "margin12", "margin2", "margin28", "margin4", "margin58", "margin6", "margin84", "onAttentionListener", "Lkotlin/Function2;", "", "", "getOnAttentionListener", "()Lkotlin/jvm/functions/Function2;", "setOnAttentionListener", "(Lkotlin/jvm/functions/Function2;)V", "onAvatarClickListener", "getOnAvatarClickListener", "setOnAvatarClickListener", "onChatListener", "Lkotlin/Function1;", "getOnChatListener", "()Lkotlin/jvm/functions/Function1;", "setOnChatListener", "(Lkotlin/jvm/functions/Function1;)V", "onCommentOnListener", "getOnCommentOnListener", "setOnCommentOnListener", "onDeletePostListener", "getOnDeletePostListener", "setOnDeletePostListener", "onGuideUpgradeListener", "Lkotlin/Function0;", "getOnGuideUpgradeListener", "()Lkotlin/jvm/functions/Function0;", "setOnGuideUpgradeListener", "(Lkotlin/jvm/functions/Function0;)V", "onLikePostListener", "getOnLikePostListener", "setOnLikePostListener", "onLinkTagClickListener", "getOnLinkTagClickListener", "setOnLinkTagClickListener", "onMoreLoginVerifyListener", "getOnMoreLoginVerifyListener", "setOnMoreLoginVerifyListener", "onPublicPostListener", "getOnPublicPostListener", "setOnPublicPostListener", "onReportListener", "getOnReportListener", "setOnReportListener", "onSendFlowerListener", "getOnSendFlowerListener", "setOnSendFlowerListener", "onSpecialLinkClickListener", "getOnSpecialLinkClickListener", "setOnSpecialLinkClickListener", "onTopRetractListener", "getOnTopRetractListener", "setOnTopRetractListener", "onVoteOptionClickListener", "Lkotlin/Function3;", "getOnVoteOptionClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnVoteOptionClickListener", "(Lkotlin/jvm/functions/Function3;)V", "pagLike", "Lorg/libpag/PAGView;", "pageName", "postVote", "Lcom/tmall/campus/ui/widget/PostVoteView;", "progressView", "Lcom/tmall/campus/ui/widget/CircleProgressView;", "provider", "Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "getProvider", "()Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "provider$delegate", "Lkotlin/Lazy;", "rvPhoto", "Landroidx/recyclerview/widget/RecyclerView;", "showFlowerList", "getShowFlowerList", "()Z", "setShowFlowerList", "(Z)V", "source", "Lcom/tmall/campus/ui/widget/community/FindPartnerSource;", "spanCount", "getSpanCount", "()I", "setSpanCount", "(I)V", "supportFragmentManager", "Landroidx/fragment/app/FragmentManager;", "thisViewSendFlower", "tripleAvatarView", "Lcom/tmall/campus/ui/widget/TripleAvatarView;", "tvAiContent", "Landroid/widget/TextView;", "tvAiRealContent", "tvAttention", "tvBenefitTitle", "tvComment", "tvCommonTitle", "tvDownload", "tvFileSize", "tvFlowerNickname", "tvFlowerSend", "tvLike", "tvNickName", "tvPostContent", "tvPrice", "tvPurchased", "tvSchool", "tvTitle", "tvUnlockNow", "userCenter", "Lcom/tmall/campus/route/IUserCenter;", "getUserCenter", "()Lcom/tmall/campus/route/IUserCenter;", "userCenter$delegate", "addPostPhotoView", "mediaList", "", "Lcom/tmall/campus/ui/bean/PostInfo$MediaInfo;", "applyGradient", "textView", "colors", "", "positions", "", "doChat", "getLocalMediaList", "Ljava/util/ArrayList;", "Lcom/luck/picture/lib/entity/LocalMedia;", "Lkotlin/collections/ArrayList;", "getOwnerKey", "getVideoComponentRect", "Landroid/graphics/Rect;", "getVideoVisibilityRatio", "", "goPostDetail", "handleListener", "userId", "handlePraiseCount", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "plus", "handleRvBlankEvent", "initListener", "initRecyclerView", "initView", "isSingleVideo", "likePost", "loginVerify", "observeLifecycle", "onShare", "postInfo", "ownMaterial", "pauseVideo", "playLikePag", "playVideo", "preloadImageResource", "processFlowerGuide", "purchasedDownload", "purchasedDownloading", "purchasedNotDownload", "registerFlowerUpdateEvent", "registerPostDetailRefreshEvent", "registerUserInfoUpdateEvent", "releaseVideo", "sendFlower", "bizId", "id", "setAppPage", "setFragmentManager", "setPostInfo", "showFullScreenPraise", "showPublicAndDeleteDialog", "showShareAndReportDialog", "startDownloadFile", "url", "postId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unpurchased", "updateAttentionView", "status", "updateAudioPlayView", "updateCommentStatus", "updateCouponCardView", "updateDownloadStatus", "downloadInfo", "Lcom/tmall/campus/ui/bean/DownloadInfo;", "updateFlAiRealTag", "isFlowerListVisible", "updateFlowerList", "flowerRankInfo", "Lcom/tmall/campus/ui/bean/FlowerRankInfo;", "anim", "updateLikeStatus", "updatePaidGoods", "updateRecyclerView", "itemCount", "updateTextViewGradient", "updateViewData", "updateVoteView", "voteOptionId", "Companion", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFindPartnerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindPartnerView.kt\ncom/tmall/common/community/FindPartnerView\n+ 2 LiveEventBus.kt\ncom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveBus\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1539:1\n270#2,12:1540\n1#3:1552\n766#4:1553\n857#4,2:1554\n1855#4,2:1556\n1864#4,3:1558\n*S KotlinDebug\n*F\n+ 1 FindPartnerView.kt\ncom/tmall/common/community/FindPartnerView\n*L\n469#1:1540,12\n677#1:1553\n677#1:1554,2\n1085#1:1556,2\n1246#1:1558,3\n*E\n"})
public final class FindPartnerView extends LinearLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static boolean isDisplay = true;

    @Nullable
    public static PostInfo ivMoreData;
    public static boolean loginVerify;

    @Nullable
    public PostPhotoAdapter adapter;
    public PostAudioView audioPlayView;
    public ConstraintLayout clAttention;
    public ConstraintLayout clChat;
    public ConstraintLayout clComment;
    public ConstraintLayout clDownloadMaterial;
    public ConstraintLayout clLike;
    public ConstraintLayout clMore;
    public ConstraintLayout clPhoto;
    public ConstraintLayout clPost;
    public ConstraintLayout clRetract;
    public ConstraintLayout clSameSchoolTag;
    public ConstraintLayout clTopping;
    public ConstraintLayout clVerCompatibility;

    @Nullable
    public PostInfo data;
    public FrameLayout flAiRealTag;
    public FrameLayout flAiTag;
    public FrameLayout flBenefitLink;
    public FrameLayout flContent;
    public FrameLayout flLinkTag;
    public FrameLayout flRightContent;
    public FlowerCountView flowerCountView;
    public Group groupChat;
    public GroupCouponCardView groupCouponCardView;
    public boolean isPaidGoodsPost;

    @Nullable
    public Boolean isSystemPost;
    public ImageView ivAvatar;
    public ImageView ivDownload;
    public ImageView ivGender;
    public ImageView ivLike;
    public ImageView ivMore;
    public ImageView ivOfficialAuth;
    public ImageView ivPostStatus;
    public ImageView ivSpecialLink;
    public ImageView ivUnlockArrow;
    public LinearLayout llCommonLink;
    public LinearLayout llDownload;
    public View llFlowerGuide;
    public View llFlowerList;
    public LinearLayout llPrice;
    public LinearLayout llTail;
    public LinearLayout llUnlockNow;
    public final int margin12;
    public final int margin2;
    public final int margin28;
    public final int margin4;
    public final int margin58;
    public final int margin6;
    public final int margin84;

    @Nullable
    public Function2<? super String, ? super String, Unit> onAttentionListener;

    @Nullable
    public Function2<? super Boolean, ? super String, Unit> onAvatarClickListener;

    @Nullable
    public Function1<? super PostInfo, Unit> onChatListener;

    @Nullable
    public Function1<? super PostInfo, Unit> onCommentOnListener;

    @Nullable
    public Function1<? super String, Unit> onDeletePostListener;

    @Nullable
    public Function0<Unit> onGuideUpgradeListener;

    @Nullable
    public Function2<? super String, ? super Boolean, Unit> onLikePostListener;

    @Nullable
    public Function1<? super String, Unit> onLinkTagClickListener;

    @Nullable
    public Function0<Unit> onMoreLoginVerifyListener;

    @Nullable
    public Function1<? super String, Unit> onPublicPostListener;

    @Nullable
    public Function2<? super String, ? super String, Unit> onReportListener;

    @Nullable
    public Function2<? super String, ? super String, Unit> onSendFlowerListener;

    @Nullable
    public Function1<? super String, Unit> onSpecialLinkClickListener;

    @Nullable
    public Function1<? super String, Unit> onTopRetractListener;

    @Nullable
    public Function3<? super String, ? super String, ? super String, Unit> onVoteOptionClickListener;
    public PAGView pagLike;

    @Nullable
    public String pageName;
    public PostVoteView postVote;
    public CircleProgressView progressView;

    /* JADX INFO: renamed from: provider$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy provider;
    public RecyclerView rvPhoto;
    public boolean showFlowerList;

    @Nullable
    public FindPartnerSource source;
    public int spanCount;

    @Nullable
    public FragmentManager supportFragmentManager;
    public boolean thisViewSendFlower;
    public TripleAvatarView tripleAvatarView;
    public TextView tvAiContent;
    public TextView tvAiRealContent;
    public TextView tvAttention;
    public TextView tvBenefitTitle;
    public TextView tvComment;
    public TextView tvCommonTitle;
    public TextView tvDownload;
    public TextView tvFileSize;
    public TextView tvFlowerNickname;
    public TextView tvFlowerSend;
    public TextView tvLike;
    public TextView tvNickName;
    public TextView tvPostContent;
    public TextView tvPrice;
    public TextView tvPurchased;
    public TextView tvSchool;
    public TextView tvTitle;
    public TextView tvUnlockNow;

    /* JADX INFO: renamed from: userCenter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy userCenter;

    @Nullable
    public final Function1<String, Unit> getOnPublicPostListener() {
        return this.onPublicPostListener;
    }

    public final void setOnPublicPostListener(@Nullable Function1<? super String, Unit> function1) {
        this.onPublicPostListener = function1;
    }

    @Nullable
    public final Function1<String, Unit> getOnDeletePostListener() {
        return this.onDeletePostListener;
    }

    public final void setOnDeletePostListener(@Nullable Function1<? super String, Unit> function1) {
        this.onDeletePostListener = function1;
    }

    @Nullable
    public final Function2<String, String, Unit> getOnReportListener() {
        return this.onReportListener;
    }

    public final void setOnReportListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onReportListener = function2;
    }

    @Nullable
    public final Function2<String, String, Unit> getOnSendFlowerListener() {
        return this.onSendFlowerListener;
    }

    public final void setOnSendFlowerListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onSendFlowerListener = function2;
    }

    @Nullable
    public final Function1<String, Unit> getOnTopRetractListener() {
        return this.onTopRetractListener;
    }

    public final void setOnTopRetractListener(@Nullable Function1<? super String, Unit> function1) {
        this.onTopRetractListener = function1;
    }

    @Nullable
    public final Function1<PostInfo, Unit> getOnChatListener() {
        return this.onChatListener;
    }

    public final void setOnChatListener(@Nullable Function1<? super PostInfo, Unit> function1) {
        this.onChatListener = function1;
    }

    @Nullable
    public final Function2<String, Boolean, Unit> getOnLikePostListener() {
        return this.onLikePostListener;
    }

    public final void setOnLikePostListener(@Nullable Function2<? super String, ? super Boolean, Unit> function2) {
        this.onLikePostListener = function2;
    }

    @Nullable
    public final Function2<Boolean, String, Unit> getOnAvatarClickListener() {
        return this.onAvatarClickListener;
    }

    public final void setOnAvatarClickListener(@Nullable Function2<? super Boolean, ? super String, Unit> function2) {
        this.onAvatarClickListener = function2;
    }

    @Nullable
    public final Function0<Unit> getOnMoreLoginVerifyListener() {
        return this.onMoreLoginVerifyListener;
    }

    public final void setOnMoreLoginVerifyListener(@Nullable Function0<Unit> function0) {
        this.onMoreLoginVerifyListener = function0;
    }

    @Nullable
    public final Function1<PostInfo, Unit> getOnCommentOnListener() {
        return this.onCommentOnListener;
    }

    public final void setOnCommentOnListener(@Nullable Function1<? super PostInfo, Unit> function1) {
        this.onCommentOnListener = function1;
    }

    @Nullable
    public final Function2<String, String, Unit> getOnAttentionListener() {
        return this.onAttentionListener;
    }

    public final void setOnAttentionListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onAttentionListener = function2;
    }

    @Nullable
    public final Function0<Unit> getOnGuideUpgradeListener() {
        return this.onGuideUpgradeListener;
    }

    public final void setOnGuideUpgradeListener(@Nullable Function0<Unit> function0) {
        this.onGuideUpgradeListener = function0;
    }

    @Nullable
    public final Function3<String, String, String, Unit> getOnVoteOptionClickListener() {
        return this.onVoteOptionClickListener;
    }

    public final void setOnVoteOptionClickListener(@Nullable Function3<? super String, ? super String, ? super String, Unit> function3) {
        this.onVoteOptionClickListener = function3;
    }

    @Nullable
    public final Function1<String, Unit> getOnLinkTagClickListener() {
        return this.onLinkTagClickListener;
    }

    public final void setOnLinkTagClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onLinkTagClickListener = function1;
    }

    @Nullable
    public final Function1<String, Unit> getOnSpecialLinkClickListener() {
        return this.onSpecialLinkClickListener;
    }

    public final void setOnSpecialLinkClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onSpecialLinkClickListener = function1;
    }

    public final boolean getShowFlowerList() {
        return this.showFlowerList;
    }

    public final void setShowFlowerList(boolean z) {
        this.showFlowerList = z;
    }

    public final int getSpanCount() {
        return this.spanCount;
    }

    public final void setSpanCount(int i) {
        this.spanCount = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IUserCenter getUserCenter() {
        return (IUserCenter) this.userCenter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ICommunityProvider getProvider() {
        return (ICommunityProvider) this.provider.getValue();
    }

    /* JADX INFO: compiled from: FindPartnerView.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/common/community/FindPartnerView$Companion;", "", "()V", "AI_POST_TYPE", "", "SMALL_POST_LIKE_PAG", "TAB_FIND_SENSE", "TAG", "USERINFO_UPDATE_EVENT", "isDisplay", "", "ivMoreData", "Lcom/tmall/campus/ui/bean/PostInfo;", "loginVerify", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FindPartnerView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FindPartnerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindPartnerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showFlowerList = true;
        this.spanCount = 3;
        this.userCenter = LazyKt__LazyJVMKt.lazy(new Function0<IUserCenter>() { // from class: com.tmall.common.community.FindPartnerView$userCenter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final IUserCenter invoke() {
                return (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
            }
        });
        this.provider = LazyKt__LazyJVMKt.lazy(new Function0<ICommunityProvider>() { // from class: com.tmall.common.community.FindPartnerView$provider$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ICommunityProvider invoke() {
                return (ICommunityProvider) DRouter.build(ICommunityProvider.class).getService(new Object[0]);
            }
        });
        this.margin2 = (int) Resource.getDimens(R$dimen.dp_2);
        this.margin4 = (int) Resource.getDimens(R$dimen.dp_4);
        this.margin6 = (int) Resource.getDimens(R$dimen.dp_6);
        this.margin58 = (int) Resource.getDimens(R$dimen.dp_58);
        this.margin12 = (int) Resource.getDimens(R$dimen.dp_12);
        this.margin28 = (int) Resource.getDimens(R$dimen.dp_28);
        this.margin84 = (int) Resource.getDimens(R$dimen.dp_84);
        initView(context);
    }

    public final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_find_partner, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivAvatar = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.iv_gender);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivGender = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_nick_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvNickName = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.iv_official_auth);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivOfficialAuth = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.tv_school);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvSchool = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.iv_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivMore = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.cl_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.clMore = (ConstraintLayout) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.tv_post_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.tvPostContent = (TextView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.cl_photo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.clPhoto = (ConstraintLayout) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.rv_photo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.rvPhoto = (RecyclerView) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.cl_chat);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.clChat = (ConstraintLayout) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.cl_like);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.clLike = (ConstraintLayout) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R$id.ll_tail);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.llTail = (LinearLayout) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R$id.tv_comment);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.tvComment = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R$id.iv_post_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.ivPostStatus = (ImageView) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R$id.cl_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.clPost = (ConstraintLayout) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R$id.pag_like);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.pagLike = (PAGView) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R$id.cl_topping);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.clTopping = (ConstraintLayout) viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(R$id.iv_like);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.ivLike = (ImageView) viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R$id.tv_like);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.tvLike = (TextView) viewFindViewById20;
        View viewFindViewById21 = viewInflate.findViewById(R$id.fl_ai_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.flAiTag = (FrameLayout) viewFindViewById21;
        View viewFindViewById22 = viewInflate.findViewById(R$id.fl_ai_real_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.flAiRealTag = (FrameLayout) viewFindViewById22;
        View viewFindViewById23 = viewInflate.findViewById(R$id.cl_comment);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.clComment = (ConstraintLayout) viewFindViewById23;
        View viewFindViewById24 = viewInflate.findViewById(R$id.tv_ai_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.tvAiContent = (TextView) viewFindViewById24;
        View viewFindViewById25 = viewInflate.findViewById(R$id.tv_ai_real_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.tvAiRealContent = (TextView) viewFindViewById25;
        View viewFindViewById26 = viewInflate.findViewById(R$id.group_chat);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.groupChat = (Group) viewFindViewById26;
        View viewFindViewById27 = viewInflate.findViewById(R$id.cl_retract);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.clRetract = (ConstraintLayout) viewFindViewById27;
        View viewFindViewById28 = viewInflate.findViewById(R$id.cl_attention);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.clAttention = (ConstraintLayout) viewFindViewById28;
        View viewFindViewById29 = viewInflate.findViewById(R$id.tv_attention);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
        this.tvAttention = (TextView) viewFindViewById29;
        View viewFindViewById30 = viewInflate.findViewById(R$id.cl_ver_compatibility);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
        this.clVerCompatibility = (ConstraintLayout) viewFindViewById30;
        View viewFindViewById31 = viewInflate.findViewById(R$id.cl_same_school_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
        this.clSameSchoolTag = (ConstraintLayout) viewFindViewById31;
        View viewFindViewById32 = viewInflate.findViewById(R$id.post_vote);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById32, "findViewById(...)");
        this.postVote = (PostVoteView) viewFindViewById32;
        View viewFindViewById33 = viewInflate.findViewById(R$id.ll_flower_guide);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById33, "findViewById(...)");
        this.llFlowerGuide = viewFindViewById33;
        View viewFindViewById34 = viewInflate.findViewById(R$id.ll_flower_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById34, "findViewById(...)");
        this.llFlowerList = viewFindViewById34;
        View viewFindViewById35 = viewInflate.findViewById(R$id.triple_avatar_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById35, "findViewById(...)");
        this.tripleAvatarView = (TripleAvatarView) viewFindViewById35;
        View viewFindViewById36 = viewInflate.findViewById(R$id.tv_flower_nickname);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById36, "findViewById(...)");
        this.tvFlowerNickname = (TextView) viewFindViewById36;
        View viewFindViewById37 = viewInflate.findViewById(R$id.tv_flower_send);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById37, "findViewById(...)");
        this.tvFlowerSend = (TextView) viewFindViewById37;
        View viewFindViewById38 = viewInflate.findViewById(R$id.flower_count_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById38, "findViewById(...)");
        this.flowerCountView = (FlowerCountView) viewFindViewById38;
        View viewFindViewById39 = viewInflate.findViewById(R$id.fl_link_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById39, "findViewById(...)");
        this.flLinkTag = (FrameLayout) viewFindViewById39;
        View viewFindViewById40 = viewInflate.findViewById(R$id.fl_benefit_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById40, "findViewById(...)");
        this.flBenefitLink = (FrameLayout) viewFindViewById40;
        View viewFindViewById41 = viewInflate.findViewById(R$id.ll_common_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById41, "findViewById(...)");
        this.llCommonLink = (LinearLayout) viewFindViewById41;
        View viewFindViewById42 = viewInflate.findViewById(R$id.tv_benefit_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById42, "findViewById(...)");
        this.tvBenefitTitle = (TextView) viewFindViewById42;
        View viewFindViewById43 = viewInflate.findViewById(R$id.tv_common_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById43, "findViewById(...)");
        this.tvCommonTitle = (TextView) viewFindViewById43;
        View viewFindViewById44 = viewInflate.findViewById(R$id.cl_download_material);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById44, "findViewById(...)");
        this.clDownloadMaterial = (ConstraintLayout) viewFindViewById44;
        View viewFindViewById45 = viewInflate.findViewById(R$id.ll_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById45, "findViewById(...)");
        this.llPrice = (LinearLayout) viewFindViewById45;
        View viewFindViewById46 = viewInflate.findViewById(R$id.tv_file_size);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById46, "findViewById(...)");
        this.tvFileSize = (TextView) viewFindViewById46;
        View viewFindViewById47 = viewInflate.findViewById(R$id.tv_goods_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById47, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById47;
        View viewFindViewById48 = viewInflate.findViewById(R$id.tv_goods_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById48, "findViewById(...)");
        this.tvPrice = (TextView) viewFindViewById48;
        View viewFindViewById49 = viewInflate.findViewById(R$id.tv_purchased);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById49, "findViewById(...)");
        this.tvPurchased = (TextView) viewFindViewById49;
        View viewFindViewById50 = viewInflate.findViewById(R$id.fl_right_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById50, "findViewById(...)");
        this.flRightContent = (FrameLayout) viewFindViewById50;
        View viewFindViewById51 = viewInflate.findViewById(R$id.ll_unlock_now);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById51, "findViewById(...)");
        this.llUnlockNow = (LinearLayout) viewFindViewById51;
        View viewFindViewById52 = viewInflate.findViewById(R$id.tv_unlock_now);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById52, "findViewById(...)");
        this.tvUnlockNow = (TextView) viewFindViewById52;
        View viewFindViewById53 = viewInflate.findViewById(R$id.iv_unlock_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById53, "findViewById(...)");
        this.ivUnlockArrow = (ImageView) viewFindViewById53;
        View viewFindViewById54 = viewInflate.findViewById(R$id.ll_download);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById54, "findViewById(...)");
        this.llDownload = (LinearLayout) viewFindViewById54;
        View viewFindViewById55 = viewInflate.findViewById(R$id.tv_download);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById55, "findViewById(...)");
        this.tvDownload = (TextView) viewFindViewById55;
        View viewFindViewById56 = viewInflate.findViewById(R$id.iv_download);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById56, "findViewById(...)");
        this.ivDownload = (ImageView) viewFindViewById56;
        View viewFindViewById57 = viewInflate.findViewById(R$id.progressView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById57, "findViewById(...)");
        this.progressView = (CircleProgressView) viewFindViewById57;
        View viewFindViewById58 = viewInflate.findViewById(R$id.fl_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById58, "findViewById(...)");
        this.flContent = (FrameLayout) viewFindViewById58;
        View viewFindViewById59 = viewInflate.findViewById(R$id.iv_special_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById59, "findViewById(...)");
        this.ivSpecialLink = (ImageView) viewFindViewById59;
        View viewFindViewById60 = viewInflate.findViewById(R$id.audio_play_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById60, "findViewById(...)");
        this.audioPlayView = (PostAudioView) viewFindViewById60;
        View viewFindViewById61 = viewInflate.findViewById(R$id.group_coupon_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById61, "findViewById(...)");
        this.groupCouponCardView = (GroupCouponCardView) viewFindViewById61;
        initRecyclerView();
        registerUserInfoUpdateEvent();
        observeLifecycle();
        TextView textView = this.tvAiContent;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAiContent");
            textView = null;
        }
        textView.post(new Runnable() { // from class: com.tmall.common.community.FindPartnerView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                FindPartnerView.initView$lambda$2$lambda$0(this.f$0);
            }
        });
        TextView textView3 = this.tvAiRealContent;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAiRealContent");
        } else {
            textView2 = textView3;
        }
        textView2.post(new Runnable() { // from class: com.tmall.common.community.FindPartnerView$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                FindPartnerView.initView$lambda$2$lambda$1(this.f$0);
            }
        });
    }

    public static final void initView$lambda$2$lambda$0(FindPartnerView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateTextViewGradient();
    }

    public static final void initView$lambda$2$lambda$1(FindPartnerView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateTextViewGradient();
    }

    /* JADX INFO: renamed from: com.tmall.common.community.FindPartnerView$preloadImageResource$1 */
    /* JADX INFO: compiled from: FindPartnerView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$preloadImageResource$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {311}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nFindPartnerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindPartnerView.kt\ncom/tmall/common/community/FindPartnerView$preloadImageResource$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1539:1\n1#2:1540\n*E\n"})
    public static final class C230811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PostInfo $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230811(PostInfo postInfo, Continuation<? super C230811> continuation) {
            super(2, continuation);
            this.$data = postInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230811(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            PostInfo.ResourceInfo bigSpLikeImg;
            String url;
            PostInfo.ResourceInfo spLikeImg;
            String url2;
            PostInfo.ResourceInfo detailLinkImg;
            String url3;
            PostInfo.ResourceInfo feedLinkImg;
            String url4;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                PostInfo.ThemeInfo themeInfo = this.$data.getThemeInfo();
                if (themeInfo != null && (feedLinkImg = themeInfo.getFeedLinkImg()) != null && (url4 = feedLinkImg.getUrl()) != null) {
                    Boxing.boxBoolean(arrayList.add(url4));
                }
                PostInfo.ThemeInfo themeInfo2 = this.$data.getThemeInfo();
                if (themeInfo2 != null && (detailLinkImg = themeInfo2.getDetailLinkImg()) != null && (url3 = detailLinkImg.getUrl()) != null) {
                    Boxing.boxBoolean(arrayList.add(url3));
                }
                PostInfo.ThemeInfo themeInfo3 = this.$data.getThemeInfo();
                if (themeInfo3 != null && (spLikeImg = themeInfo3.getSpLikeImg()) != null && (url2 = spLikeImg.getUrl()) != null) {
                    Boxing.boxBoolean(arrayList.add(url2));
                }
                PostInfo.ThemeInfo themeInfo4 = this.$data.getThemeInfo();
                if (themeInfo4 != null && (bigSpLikeImg = themeInfo4.getBigSpLikeImg()) != null && (url = bigSpLikeImg.getUrl()) != null) {
                    Boxing.boxBoolean(arrayList.add(url));
                }
                CommunityResManager communityResManager = CommunityResManager.INSTANCE;
                this.label = 1;
                if (communityResManager.downloadImage(arrayList, this) == coroutine_suspended) {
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

    public final void preloadImageResource(PostInfo data) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C230811(data, null), 3, null);
    }

    public final void initListener(final PostInfo data) {
        ConstraintLayout constraintLayout = this.clMore;
        ImageView imageView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMore");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.1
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
                Companion companion = FindPartnerView.INSTANCE;
                FindPartnerView.ivMoreData = data;
                this.loginVerify(data);
            }
        });
        ConstraintLayout constraintLayout2 = this.clRetract;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRetract");
            constraintLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.2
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
                String id = data.getId();
                if (id != null) {
                    FindPartnerView findPartnerView = this;
                    String str = findPartnerView.pageName;
                    if (str != null) {
                        Logger.viewClick$default(Logger.INSTANCE, str, BlockEnum.COMMUNITY_ITEM_CLOSE_TOP.getBlock(), null, 4, null);
                    }
                    Function1<String, Unit> onTopRetractListener = findPartnerView.getOnTopRetractListener();
                    if (onTopRetractListener != null) {
                        onTopRetractListener.invoke(id);
                    }
                    TopPostRetractManager.INSTANCE.addRetractPost(id);
                }
            }
        });
        ConstraintLayout constraintLayout3 = this.clLike;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clLike");
            constraintLayout3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout3, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: com.tmall.common.community.FindPartnerView$initListener$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: FindPartnerView.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$initListener$3$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {333, com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CACHE_SEI}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nFindPartnerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindPartnerView.kt\ncom/tmall/common/community/FindPartnerView$initListener$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1539:1\n1#2:1540\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PostInfo $data;
                int label;
                final /* synthetic */ FindPartnerView this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(FindPartnerView findPartnerView, PostInfo postInfo, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = findPartnerView;
                    this.$data = postInfo;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$data, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) {
                    IUserCenter userCenter;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        String str = this.this$0.pageName;
                        if (str != null) {
                            Logger.viewClick$default(Logger.INSTANCE, str, BlockEnum.COMMUNITY_ITEM_PRAISE.getBlock(), null, 4, null);
                        }
                        IUserCenter userCenter2 = this.this$0.getUserCenter();
                        if (userCenter2 != null) {
                            this.label = 1;
                            obj = userCenter2.isLogin(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        userCenter = this.this$0.getUserCenter();
                        if (userCenter != null) {
                            this.label = 2;
                            if (userCenter.startLogin(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        this.this$0.likePost(this.$data);
                    } else {
                        userCenter = this.this$0.getUserCenter();
                        if (userCenter != null) {
                        }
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
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(FindPartnerView.this, data, null), 3, null);
            }
        });
        ConstraintLayout constraintLayout4 = this.clComment;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clComment");
            constraintLayout4 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout4, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.4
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
                Function1<PostInfo, Unit> onCommentOnListener = FindPartnerView.this.getOnCommentOnListener();
                if (onCommentOnListener != null) {
                    onCommentOnListener.invoke(data);
                }
            }
        });
        ConstraintLayout constraintLayout5 = this.clChat;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clChat");
            constraintLayout5 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout5, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.5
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
                FindPartnerView.this.doChat(data);
            }
        });
        ImageView imageView2 = this.ivAvatar;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            imageView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.6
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
                String id;
                Boolean booleanStrictOrNull;
                PostUserInfo user = data.getUser();
                if (user == null || (id = user.getId()) == null) {
                    return;
                }
                FindPartnerView findPartnerView = this;
                PostInfo postInfo = data;
                Function2<Boolean, String, Unit> onAvatarClickListener = findPartnerView.getOnAvatarClickListener();
                if (onAvatarClickListener != null) {
                    String strIsOneself = postInfo.isOneself();
                    onAvatarClickListener.mo86887invoke(Boolean.valueOf((strIsOneself == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself)) == null) ? true : booleanStrictOrNull.booleanValue()), id);
                }
            }
        });
        View rootView = getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        ViewExtensionsKt.setOnThrottleClickListener(rootView, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.7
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
                FindPartnerView.this.goPostDetail(data);
            }
        });
        FrameLayout frameLayout = this.flAiTag;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAiTag");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.8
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
                Activity hostActivity = ViewExtensionsKt.getHostActivity(FindPartnerView.this);
                FragmentActivity fragmentActivity = hostActivity instanceof FragmentActivity ? (FragmentActivity) hostActivity : null;
                if (fragmentActivity != null) {
                    final FindPartnerView findPartnerView = FindPartnerView.this;
                    final PostInfo postInfo = data;
                    ICommunityProvider provider = findPartnerView.getProvider();
                    if (provider != null) {
                        provider.checkAuthentication(fragmentActivity, null, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView$initListener$8$1$1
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
                                Long longOrNull;
                                String aiCategory = postInfo.getAiCategory();
                                String aIPostCategory = null;
                                if (aiCategory != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aiCategory)) != null) {
                                    FindPartnerView findPartnerView2 = findPartnerView;
                                    long jLongValue = longOrNull.longValue();
                                    ICommunityProvider provider2 = findPartnerView2.getProvider();
                                    if (provider2 != null) {
                                        aIPostCategory = provider2.getAIPostCategory(jLongValue);
                                    }
                                }
                                AICategoryInfo aICategoryInfo = (AICategoryInfo) JSON.parseObject(aIPostCategory, AICategoryInfo.class);
                                if (aICategoryInfo != null) {
                                    final FindPartnerView findPartnerView3 = findPartnerView;
                                    final PostInfo postInfo2 = postInfo;
                                    AiPostBottomDialog aiPostBottomDialogNewInstance$default = AiPostBottomDialog.Companion.newInstance$default(AiPostBottomDialog.INSTANCE, aICategoryInfo.getIcon(), aICategoryInfo.getName(), aICategoryInfo.getFloatingText(), null, 8, null);
                                    aiPostBottomDialogNewInstance$default.setOnTryAiClickListener(new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView$initListener$8$1$1$1$1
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
                                            Request request = (Request) ((Request) DRouter.build("/publish/post").putExtra("postType", "AI")).putExtra("loginRequired", true);
                                            String aiCategory2 = postInfo2.getAiCategory();
                                            if ((aiCategory2 != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(aiCategory2) : null) != null) {
                                                String aiCategory3 = postInfo2.getAiCategory();
                                                request.putExtra("aiCategoryId", aiCategory3 != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(aiCategory3) : null);
                                            }
                                            request.start(findPartnerView3.getContext());
                                        }
                                    });
                                    FragmentManager fragmentManager = findPartnerView3.supportFragmentManager;
                                    if (fragmentManager != null) {
                                        aiPostBottomDialogNewInstance$default.show(fragmentManager, "AiPostBottomDialog");
                                    }
                                }
                            }
                        });
                    }
                }
            }
        });
        FrameLayout frameLayout2 = this.flAiRealTag;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAiRealTag");
            frameLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout2, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.9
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
                Activity hostActivity = ViewExtensionsKt.getHostActivity(FindPartnerView.this);
                if ((hostActivity instanceof FragmentActivity ? (FragmentActivity) hostActivity : null) != null) {
                    PostInfo postInfo = data;
                    final FindPartnerView findPartnerView = FindPartnerView.this;
                    PostInfo.AIPhotoStyle aiPhotoStyle = postInfo.getAiPhotoStyle();
                    if (aiPhotoStyle != null) {
                        String backgroundGif = aiPhotoStyle.getBackgroundGif();
                        AiPostBottomDialog aiPostBottomDialogNewInstance = AiPostBottomDialog.INSTANCE.newInstance((backgroundGif == null || StringsKt__StringsJVMKt.isBlank(backgroundGif)) ? aiPhotoStyle.getBackgroundImage() : aiPhotoStyle.getBackgroundGif(), aiPhotoStyle.getTitle(), aiPhotoStyle.getSubTitle(), "AI_REAL");
                        aiPostBottomDialogNewInstance.setOnTryAiClickListener(new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView$initListener$9$1$1$1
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
                                ((Request) DRouter.build("/publish/post").putExtra("publishTabIndex", "1")).start(findPartnerView.getContext());
                            }
                        });
                        FragmentManager fragmentManager = findPartnerView.supportFragmentManager;
                        if (fragmentManager != null) {
                            aiPostBottomDialogNewInstance.show(fragmentManager, "AiRealBottomDialog");
                        }
                    }
                }
            }
        });
        TextView textView = this.tvPostContent;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPostContent");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.10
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
                FindPartnerView.this.goPostDetail(data);
            }
        });
        ConstraintLayout constraintLayout6 = this.clAttention;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAttention");
            constraintLayout6 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout6, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.11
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
                String followedStatus;
                String id;
                Function2<String, String, Unit> onAttentionListener;
                PostUserInfo user = data.getUser();
                if (user == null || (followedStatus = user.getFollowedStatus()) == null) {
                    return;
                }
                PostInfo postInfo = data;
                FindPartnerView findPartnerView = this;
                PostUserInfo user2 = postInfo.getUser();
                if (user2 == null || (id = user2.getId()) == null || (onAttentionListener = findPartnerView.getOnAttentionListener()) == null) {
                    return;
                }
                onAttentionListener.mo86887invoke(id, followedStatus);
            }
        });
        ConstraintLayout constraintLayout7 = this.clVerCompatibility;
        if (constraintLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clVerCompatibility");
            constraintLayout7 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout7, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.12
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
                Function0<Unit> onGuideUpgradeListener = FindPartnerView.this.getOnGuideUpgradeListener();
                if (onGuideUpgradeListener != null) {
                    onGuideUpgradeListener.invoke();
                }
            }
        });
        View view = this.llFlowerGuide;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llFlowerGuide");
            view = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.13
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
                String id;
                String id2 = data.getId();
                if (id2 != null) {
                    PostInfo postInfo = data;
                    FindPartnerView findPartnerView = this;
                    PostUserInfo user = postInfo.getUser();
                    if (user == null || (id = user.getId()) == null) {
                        return;
                    }
                    findPartnerView.sendFlower(id2, id);
                }
            }
        });
        FrameLayout frameLayout3 = this.flLinkTag;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flLinkTag");
            frameLayout3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout3, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.14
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
                PostInfo.LinkTag linkTag;
                String link;
                Function1<String, Unit> onLinkTagClickListener;
                List<PostInfo.LinkTag> linkTags = data.getLinkTags();
                if (linkTags == null || (linkTag = (PostInfo.LinkTag) CollectionsKt___CollectionsKt.firstOrNull((List) linkTags)) == null || (link = linkTag.getLink()) == null || (onLinkTagClickListener = this.getOnLinkTagClickListener()) == null) {
                    return;
                }
                onLinkTagClickListener.invoke(link);
            }
        });
        ImageView imageView3 = this.ivSpecialLink;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSpecialLink");
        } else {
            imageView = imageView3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.initListener.15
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
                Function1<String, Unit> onSpecialLinkClickListener;
                PostInfo.ThemeInfo themeInfo = data.getThemeInfo();
                String linkUrl = themeInfo != null ? themeInfo.getLinkUrl() : null;
                if (linkUrl != null && StringsKt__StringsKt.contains$default((CharSequence) linkUrl, (CharSequence) "/votetopic/detail", false, 2, (Object) null)) {
                    Uri uri = Uri.parse(linkUrl);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                    linkUrl = uri.buildUpon().appendQueryParameter("firstPostId", data.getId()).toString();
                }
                if (linkUrl == null || (onSpecialLinkClickListener = this.getOnSpecialLinkClickListener()) == null) {
                    return;
                }
                onSpecialLinkClickListener.invoke(linkUrl);
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.common.community.FindPartnerView$sendFlower$1 */
    /* JADX INFO: compiled from: FindPartnerView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$sendFlower$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {435}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bizId;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230871(String str, String str2, Continuation<? super C230871> continuation) {
            super(2, continuation);
            this.$bizId = str;
            this.$id = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FindPartnerView.this.new C230871(this.$bizId, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Activity hostActivity = ViewExtensionsKt.getHostActivity(FindPartnerView.this);
                final FragmentActivity fragmentActivity = hostActivity instanceof FragmentActivity ? (FragmentActivity) hostActivity : null;
                if (fragmentActivity == null) {
                    return Unit.INSTANCE;
                }
                ICommunityProvider provider = FindPartnerView.this.getProvider();
                if (provider != null) {
                    String type = FlowerBizType.DZ_POST.getType();
                    final String str = this.$bizId;
                    final String str2 = this.$id;
                    final FindPartnerView findPartnerView = FindPartnerView.this;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.sendFlower.1.1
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
                            SendFlowerDialog.Companion companion = SendFlowerDialog.INSTANCE;
                            String type2 = FlowerBizType.DZ_POST.getType();
                            String str3 = str;
                            String str4 = str2;
                            final FindPartnerView findPartnerView2 = findPartnerView;
                            SendFlowerDialog sendFlowerDialogNewInstance = companion.newInstance(type2, str3, str4, new Function2<Boolean, Integer, Unit>() { // from class: com.tmall.common.community.FindPartnerView.sendFlower.1.1.1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: invoke */
                                public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, Integer num) {
                                    invoke(bool.booleanValue(), num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(boolean z, int i2) {
                                    if (z) {
                                        findPartnerView2.thisViewSendFlower = true;
                                    }
                                }
                            });
                            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            sendFlowerDialogNewInstance.show(supportFragmentManager, (String) null);
                        }
                    };
                    this.label = 1;
                    if (provider.checkSendFlower(fragmentActivity, type, function0, this) == coroutine_suspended) {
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

    public final void sendFlower(String bizId, String id) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C230871(bizId, id, null), 2, (Object) null);
    }

    public final void goPostDetail(PostInfo data) {
        FindPartnerSource findPartnerSource = this.source;
        if (findPartnerSource == FindPartnerSource.POST_DETAIL || findPartnerSource == FindPartnerSource.MEDIA_PREVIEW_DETAIL) {
            return;
        }
        ((Request) ((Request) ((Request) DRouter.build("/post/detail").putExtra("postId", data.getId())).putExtra(AppManifest.OfflineResource.PRELOAD_STRATEGY, data.getPreload())).putExtra("postInfo", data)).start(getContext());
    }

    /* JADX INFO: renamed from: com.tmall.common.community.FindPartnerView$loginVerify$1 */
    /* JADX INFO: compiled from: FindPartnerView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$loginVerify$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_DNS_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PostInfo $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230771(PostInfo postInfo, Continuation<? super C230771> continuation) {
            super(2, continuation);
            this.$data = postInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FindPartnerView.this.new C230771(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            IUserCenter userCenter;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IUserCenter userCenter2 = FindPartnerView.this.getUserCenter();
                if (userCenter2 != null) {
                    this.label = 1;
                    obj = userCenter2.isLogin(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                userCenter = FindPartnerView.this.getUserCenter();
                if (userCenter != null) {
                    this.label = 2;
                    if (userCenter.startLogin(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                FindPartnerView.loginVerify = true;
                return Unit.INSTANCE;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                FindPartnerView.loginVerify = true;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                FindPartnerView.handleListener$default(FindPartnerView.this, this.$data, null, 2, null);
                return Unit.INSTANCE;
            }
            userCenter = FindPartnerView.this.getUserCenter();
            if (userCenter != null) {
            }
            FindPartnerView.loginVerify = true;
            return Unit.INSTANCE;
        }
    }

    public final void loginVerify(PostInfo data) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C230771(data, null), 3, null);
    }

    public final void registerUserInfoUpdateEvent() {
        final LiveEventBus.PrimitiveBus primitiveBusM78654on = LiveEventBus.INSTANCE.m78654on("userInfoUpdateEvent");
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        String eventKey = primitiveBusM78654on.getEventKey();
        final Function1<LiveEventBus.PrimitiveBooleanEvent, Unit> function1 = new Function1<LiveEventBus.PrimitiveBooleanEvent, Unit>() { // from class: com.tmall.common.community.FindPartnerView$registerUserInfoUpdateEvent$$inlined$observeBoolean$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LiveEventBus.PrimitiveBooleanEvent primitiveBooleanEvent) {
                invoke2(primitiveBooleanEvent);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LiveEventBus.PrimitiveBooleanEvent primitiveBooleanEvent) {
                if (Intrinsics.areEqual(primitiveBooleanEvent.getEventKey(), primitiveBusM78654on.getEventKey())) {
                    primitiveBooleanEvent.getBooleanValue();
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new FindPartnerView$registerUserInfoUpdateEvent$1$1(this, null), 3, null);
                }
            }
        };
        primitiveBusM78654on.observeBoolean(lifecycleOwner, null, eventKey, false, new Observer(function1) { // from class: com.tmall.common.community.FindPartnerView$inlined$sam$i$androidx_lifecycle_Observer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.function = function1;
            }

            @Override // androidx.lifecycle.Observer
            public final /* synthetic */ void onChanged(Object obj) {
                this.function.invoke(obj);
            }
        });
    }

    public final void registerPostDetailRefreshEvent() {
        LiveEventBus.Bus busM78653on = LiveEventBus.INSTANCE.m78653on(PostDetailRefreshEvent.class);
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        LiveEventBus.Bus.observe$default(busM78653on, (LifecycleOwner) context, getOwnerKey(), false, new Observer() { // from class: com.tmall.common.community.FindPartnerView$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FindPartnerView.registerPostDetailRefreshEvent$lambda$4(this.f$0, (PostDetailRefreshEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerPostDetailRefreshEvent$lambda$4(FindPartnerView this$0, PostDetailRefreshEvent postDetailRefreshEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String id = postDetailRefreshEvent.getPostInfo().getId();
        PostInfo postInfo = this$0.data;
        if (Intrinsics.areEqual(id, postInfo != null ? postInfo.getId() : null)) {
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new FindPartnerView$registerPostDetailRefreshEvent$1$1(postDetailRefreshEvent, this$0, null), 2, (Object) null);
        }
    }

    public final void registerFlowerUpdateEvent() {
        LiveEventBus.Bus busM78653on = LiveEventBus.INSTANCE.m78653on(FlowerRankInfoEvent.class);
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        LiveEventBus.Bus.observe$default(busM78653on, (LifecycleOwner) context, getOwnerKey(), false, new Observer() { // from class: com.tmall.common.community.FindPartnerView$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FindPartnerView.registerFlowerUpdateEvent$lambda$5(this.f$0, (FlowerRankInfoEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerFlowerUpdateEvent$lambda$5(FindPartnerView this$0, FlowerRankInfoEvent flowerRankInfoEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String postId = flowerRankInfoEvent.getPostId();
        PostInfo postInfo = this$0.data;
        if (Intrinsics.areEqual(postId, postInfo != null ? postInfo.getId() : null)) {
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new FindPartnerView$registerFlowerUpdateEvent$1$1(this$0, flowerRankInfoEvent, null), 2, (Object) null);
        }
    }

    private final String getOwnerKey() {
        String string = toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void observeLifecycle() {
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        ((LifecycleOwner) context).getLifecycle().addObserver(new LifecycleObserver() { // from class: com.tmall.common.community.FindPartnerView.observeLifecycle.1
            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                FindPartnerView.isDisplay = false;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                FindPartnerView.isDisplay = true;
            }
        });
    }

    public static /* synthetic */ void handleListener$default(FindPartnerView findPartnerView, PostInfo postInfo, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        findPartnerView.handleListener(postInfo, str);
    }

    public final void handleListener(PostInfo data, String userId) {
        String strIsOneself;
        PostUserInfo user;
        if (userId != null && !StringsKt__StringsJVMKt.isBlank(userId)) {
            if (isDisplay) {
                PostInfo postInfo = ivMoreData;
                if (Intrinsics.areEqual((postInfo == null || (user = postInfo.getUser()) == null) ? null : user.getId(), DecryptUtil.INSTANCE.encryptUserId(userId))) {
                    showPublicAndDeleteDialog(data);
                } else {
                    showShareAndReportDialog(data);
                }
                Function0<Unit> function0 = this.onMoreLoginVerifyListener;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            return;
        }
        String strIsOneself2 = data.isOneself();
        if (strIsOneself2 != null && !StringsKt__StringsJVMKt.isBlank(strIsOneself2) && (strIsOneself = data.isOneself()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE)) {
            showPublicAndDeleteDialog(data);
        } else {
            showShareAndReportDialog(data);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void showPublicAndDeleteDialog(final PostInfo data) {
        String status;
        PublicAndDeletePostBottomDialog publicAndDeletePostBottomDialogNewInstance = PublicAndDeletePostBottomDialog.INSTANCE.newInstance(data.isPublic());
        publicAndDeletePostBottomDialogNewInstance.setOnPublicListener(new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView$showPublicAndDeleteDialog$publicAndDeletePostBottomDialog$1$1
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
                String id;
                String str = this.this$0.pageName;
                if (str != null) {
                    Logger.INSTANCE.viewClick(str, BlockEnum.PERSON_HOMEPAGE_TEAMUP.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, data));
                }
                Function1<String, Unit> onPublicPostListener = this.this$0.getOnPublicPostListener();
                if (onPublicPostListener != null) {
                    PostInfo postInfo = FindPartnerView.ivMoreData;
                    if (postInfo == null || (id = postInfo.getId()) == null) {
                        id = data.getId();
                    }
                    onPublicPostListener.invoke(id);
                }
            }
        });
        publicAndDeletePostBottomDialogNewInstance.setOnDeleteListener(new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView$showPublicAndDeleteDialog$publicAndDeletePostBottomDialog$1$2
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
                String id;
                String str = this.this$0.pageName;
                if (str != null) {
                    Logger.INSTANCE.viewClick(str, BlockEnum.PERSON_HOMEPAGE_TEAMUP_DELETE.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, data));
                }
                Function1<String, Unit> onDeletePostListener = this.this$0.getOnDeletePostListener();
                if (onDeletePostListener != null) {
                    PostInfo postInfo = FindPartnerView.ivMoreData;
                    if (postInfo == null || (id = postInfo.getId()) == null) {
                        id = data.getId();
                    }
                    onDeletePostListener.invoke(id);
                }
            }
        });
        publicAndDeletePostBottomDialogNewInstance.setOnSharePostListener(new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView$showPublicAndDeleteDialog$publicAndDeletePostBottomDialog$1$3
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
                FindPartnerView findPartnerView = this.this$0;
                PostInfo postInfo = FindPartnerView.ivMoreData;
                if (postInfo == null) {
                    postInfo = data;
                }
                findPartnerView.onShare(postInfo);
            }
        });
        IntRange intRange = new IntRange(0, 1);
        PostInfo postInfo = ivMoreData;
        Integer intOrNull = (postInfo == null || (status = postInfo.getStatus()) == null) ? null : StringsKt__StringNumberConversionsKt.toIntOrNull(status);
        if (intOrNull == null || !intRange.contains(intOrNull.intValue())) {
            PostInfo postInfo2 = ivMoreData;
            if (Intrinsics.areEqual(postInfo2 != null ? postInfo2.getTeamStatus() : null, "1")) {
                publicAndDeletePostBottomDialogNewInstance.setFirstItemVisibility(8);
            }
        }
        FragmentManager fragmentManager = this.supportFragmentManager;
        if (fragmentManager != null) {
            publicAndDeletePostBottomDialogNewInstance.show(fragmentManager, "PublicAndDeletePostBottomDialog");
        }
    }

    public final void onShare(PostInfo postInfo) {
        Activity hostActivity = ViewExtensionsKt.getHostActivity(this);
        FragmentActivity fragmentActivity = hostActivity instanceof FragmentActivity ? (FragmentActivity) hostActivity : null;
        if (fragmentActivity == null) {
            return;
        }
        new PostShareHelper(fragmentActivity, postInfo).onSharePost();
    }

    public final void showShareAndReportDialog(final PostInfo data) {
        ShareAndReportBottomDialog shareAndReportBottomDialogNewInstance$default = ShareAndReportBottomDialog.Companion.newInstance$default(ShareAndReportBottomDialog.INSTANCE, data.isPublic(), !this.isPaidGoodsPost, false, 4, null);
        shareAndReportBottomDialogNewInstance$default.setOnReportListener(new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView$showShareAndReportDialog$shareAndReportBottomDialog$1$1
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
                String id;
                PostUserInfo user;
                String id2;
                String str = this.this$0.pageName;
                String id3 = null;
                if (str != null) {
                    Logger.INSTANCE.viewClick(str, BlockEnum.COMMUNITY_ITEM_REPORT.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, data));
                }
                Function2<String, String, Unit> onReportListener = this.this$0.getOnReportListener();
                if (onReportListener != null) {
                    PostInfo postInfo = FindPartnerView.ivMoreData;
                    if (postInfo == null || (user = postInfo.getUser()) == null || (id2 = user.getId()) == null) {
                        PostUserInfo user2 = data.getUser();
                        if (user2 != null) {
                            id3 = user2.getId();
                        }
                    } else {
                        id3 = id2;
                    }
                    PostInfo postInfo2 = FindPartnerView.ivMoreData;
                    if (postInfo2 == null || (id = postInfo2.getId()) == null) {
                        id = data.getId();
                    }
                    onReportListener.mo86887invoke(id3, id);
                }
            }
        });
        shareAndReportBottomDialogNewInstance$default.setOnShareListener(new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView$showShareAndReportDialog$shareAndReportBottomDialog$1$2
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
                FindPartnerView findPartnerView = this.this$0;
                PostInfo postInfo = FindPartnerView.ivMoreData;
                if (postInfo == null) {
                    postInfo = data;
                }
                findPartnerView.onShare(postInfo);
            }
        });
        shareAndReportBottomDialogNewInstance$default.setOnSendFlowerListener(new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView$showShareAndReportDialog$shareAndReportBottomDialog$1$3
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
                String id;
                Function2<String, String, Unit> onSendFlowerListener;
                String str = this.this$0.pageName;
                if (str != null) {
                    Logger.viewClick$default(Logger.INSTANCE, str, BlockEnum.PAGEDETAIL_SEND_FLOWER.getBlock(), null, 4, null);
                }
                String id2 = data.getId();
                if (id2 != null) {
                    PostInfo postInfo = data;
                    FindPartnerView findPartnerView = this.this$0;
                    PostUserInfo user = postInfo.getUser();
                    if (user == null || (id = user.getId()) == null || (onSendFlowerListener = findPartnerView.getOnSendFlowerListener()) == null) {
                        return;
                    }
                    onSendFlowerListener.mo86887invoke(id2, id);
                }
            }
        });
        FragmentManager fragmentManager = this.supportFragmentManager;
        if (fragmentManager != null) {
            shareAndReportBottomDialogNewInstance$default.show(fragmentManager, "ShareAndReportBottomDialog");
        }
    }

    public final void setAppPage(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.pageName = pageName;
    }

    public final void setPostInfo(@Nullable PostInfo data, @NotNull FindPartnerSource source) {
        String strIsSystemPost;
        Intrinsics.checkNotNullParameter(source, "source");
        this.data = data;
        this.source = source;
        this.isSystemPost = (data == null || (strIsSystemPost = data.isSystemPost()) == null) ? null : StringsKt__StringsKt.toBooleanStrictOrNull(strIsSystemPost);
        this.isPaidGoodsPost = (data != null ? data.getPaidContent() : null) != null;
        if (data != null) {
            updateViewData(data);
            initListener(data);
            Map<String, String> mapBeanListToMap = BeanUtils.INSTANCE.beanListToMap(data);
            Map<String, String> mutableMap = mapBeanListToMap != null ? MapsKt__MapsKt.toMutableMap(mapBeanListToMap) : null;
            if (mutableMap != null) {
                mutableMap.put("pageName", String.valueOf(this.pageName));
            }
            Logger.INSTANCE.bindExposureTag(this, BlockEnum.COMMUNITY_POST_EXPOSURE.getBlock(), "0", mutableMap);
            registerFlowerUpdateEvent();
            registerPostDetailRefreshEvent();
            handleRvBlankEvent(data);
            preloadImageResource(data);
        }
    }

    public final void setFragmentManager(@NotNull FragmentManager supportFragmentManager) {
        Intrinsics.checkNotNullParameter(supportFragmentManager, "supportFragmentManager");
        this.supportFragmentManager = supportFragmentManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:409:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0653  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateViewData(PostInfo data) {
        TextView textView;
        ArrayList arrayList;
        Unit unit;
        PostInfo.LinkTag linkTag;
        PostInfo.ResourceInfo detailLinkImg;
        String url;
        Unit unit2;
        ImageView imageView;
        PostInfo.ResourceInfo feedLinkImg;
        String title;
        String defaultAvatar;
        ImageView imageView2;
        Unit unit3;
        String socialAuthType;
        ImageView imageView3;
        ConstraintLayout constraintLayout = this.clPost;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPost");
            constraintLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        FindPartnerSource findPartnerSource = this.source;
        if (findPartnerSource == FindPartnerSource.POST_DETAIL || findPartnerSource == FindPartnerSource.MEDIA_PREVIEW_DETAIL) {
            layoutParams2.setMarginStart(this.margin12);
            layoutParams2.setMarginEnd(this.margin12);
        } else {
            layoutParams2.setMarginStart(this.margin58);
            layoutParams2.setMarginEnd(this.margin12 * 2);
        }
        ConstraintLayout constraintLayout2 = this.clPost;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPost");
            constraintLayout2 = null;
        }
        constraintLayout2.setLayoutParams(layoutParams2);
        PostUserInfo user = data.getUser();
        String str = "";
        if (user != null) {
            String avatarUrl = user.getAvatarUrl();
            if (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) {
                IUserCenter userCenter = getUserCenter();
                if (userCenter == null || (defaultAvatar = userCenter.getDefaultAvatar()) == null) {
                    defaultAvatar = "";
                }
            } else {
                defaultAvatar = user.getAvatarUrl();
            }
            ImageView imageView4 = this.ivAvatar;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                imageView2 = null;
            } else {
                imageView2 = imageView4;
            }
            ImageViewExtensionsKt.load(imageView2, defaultAvatar == null ? "" : defaultAvatar, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : true, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            String campusNickName = user.getCampusNickName();
            if (campusNickName != null) {
                TextView textView2 = this.tvNickName;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNickName");
                    textView2 = null;
                }
                textView2.setText(campusNickName);
                Unit unit4 = Unit.INSTANCE;
            }
            TextView textView3 = this.tvNickName;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNickName");
                textView3 = null;
            }
            TextViewExtensionsKt.applyVipNicknameStyle(textView3, user.getVipType());
            if (Intrinsics.areEqual(user.getSocialAuthStatus(), AuthStatus.AUTHENTICATED.getValue()) && (socialAuthType = user.getSocialAuthType()) != null && !StringsKt__StringsJVMKt.isBlank(socialAuthType)) {
                ImageView imageView5 = this.ivOfficialAuth;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                    imageView5 = null;
                }
                ViewExtensionsKt.visible(imageView5);
                SocialAuthMarkUtil socialAuthMarkUtil = SocialAuthMarkUtil.INSTANCE;
                ImageView imageView6 = this.ivOfficialAuth;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                    imageView3 = null;
                } else {
                    imageView3 = imageView6;
                }
                SocialAuthMarkUtil.setImageConfig$default(socialAuthMarkUtil, imageView3, user.getSocialAuthType(), false, 4, null);
            } else {
                ImageView imageView7 = this.ivOfficialAuth;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                    imageView7 = null;
                }
                ViewExtensionsKt.gone(imageView7);
            }
            String campusName = user.getCampusName();
            if (campusName == null || StringsKt__StringsJVMKt.isBlank(campusName)) {
                TextView textView4 = this.tvSchool;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                    textView4 = null;
                }
                ViewExtensionsKt.gone(textView4);
            } else {
                TextView textView5 = this.tvSchool;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                    textView5 = null;
                }
                ViewExtensionsKt.visible(textView5);
                TextView textView6 = this.tvSchool;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                    textView6 = null;
                }
                textView6.setText(user.getCampusName());
            }
            String sex = user.getSex();
            if (Intrinsics.areEqual(sex, "0")) {
                ImageView imageView8 = this.ivGender;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGender");
                    imageView8 = null;
                }
                ViewExtensionsKt.visible(imageView8);
                ImageView imageView9 = this.ivGender;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGender");
                    imageView9 = null;
                }
                imageView9.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_gender_woman);
            } else if (Intrinsics.areEqual(sex, "1")) {
                ImageView imageView10 = this.ivGender;
                if (imageView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGender");
                    imageView10 = null;
                }
                ViewExtensionsKt.visible(imageView10);
                ImageView imageView11 = this.ivGender;
                if (imageView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGender");
                    imageView11 = null;
                }
                imageView11.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_gender_man);
            } else {
                ImageView imageView12 = this.ivGender;
                if (imageView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGender");
                    imageView12 = null;
                }
                ViewExtensionsKt.gone(imageView12);
            }
            Unit unit5 = Unit.INSTANCE;
            String strIsOneself = data.isOneself();
            if (strIsOneself != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.FALSE)) {
                ConstraintLayout constraintLayout3 = this.clAttention;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                    constraintLayout3 = null;
                }
                ViewExtensionsKt.visible(constraintLayout3);
                String followedStatus = user.getFollowedStatus();
                if (followedStatus != null) {
                    updateAttentionView(followedStatus);
                    unit3 = Unit.INSTANCE;
                } else {
                    unit3 = null;
                }
                if (unit3 == null) {
                    ConstraintLayout constraintLayout4 = this.clAttention;
                    if (constraintLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                        constraintLayout4 = null;
                    }
                    ViewExtensionsKt.gone(constraintLayout4);
                }
            } else {
                ConstraintLayout constraintLayout5 = this.clAttention;
                if (constraintLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                    constraintLayout5 = null;
                }
                ViewExtensionsKt.gone(constraintLayout5);
            }
        }
        TextView textView7 = this.tvPostContent;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPostContent");
            textView = null;
        } else {
            textView = textView7;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommunityUIExtensionsKt.setPostContent$default(textView, context, data, this.source, this.pageName, 0, null, 48, null);
        List<PostInfo.MediaInfo> mediaList = data.getMediaList();
        if (mediaList != null) {
            arrayList = new ArrayList();
            for (Object obj : mediaList) {
                PostInfo.MediaInfo mediaInfo = (PostInfo.MediaInfo) obj;
                if (CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{WXExceptionConfig.KEY_IMAGE, "VID"}), mediaInfo != null ? mediaInfo.getType() : null)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        addPostPhotoView(arrayList);
        ImageView imageView13 = this.ivPostStatus;
        if (imageView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPostStatus");
            imageView13 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = imageView13.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        String strIsOneself2 = data.isOneself();
        if (strIsOneself2 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself2), Boolean.TRUE)) {
            ConstraintLayout constraintLayout6 = this.clChat;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clChat");
                constraintLayout6 = null;
            }
            ViewExtensionsKt.invisible(constraintLayout6);
            layoutParams4.setMarginEnd(this.margin28);
        } else {
            ConstraintLayout constraintLayout7 = this.clChat;
            if (constraintLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clChat");
                constraintLayout7 = null;
            }
            ViewExtensionsKt.visible(constraintLayout7);
            layoutParams4.setMarginEnd(this.margin84);
        }
        ImageView imageView14 = this.ivPostStatus;
        if (imageView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPostStatus");
            imageView14 = null;
        }
        imageView14.setLayoutParams(layoutParams4);
        if (Intrinsics.areEqual(data.getTeamStatus(), "1")) {
            ImageView imageView15 = this.ivPostStatus;
            if (imageView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPostStatus");
                imageView15 = null;
            }
            imageView15.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_teamed);
            ImageView imageView16 = this.ivPostStatus;
            if (imageView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPostStatus");
                imageView16 = null;
            }
            ViewExtensionsKt.visible(imageView16);
        } else {
            ImageView imageView17 = this.ivPostStatus;
            if (imageView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPostStatus");
                imageView17 = null;
            }
            ViewExtensionsKt.gone(imageView17);
        }
        FindPartnerSource findPartnerSource2 = this.source;
        FindPartnerSource findPartnerSource3 = FindPartnerSource.POST_DETAIL;
        if (findPartnerSource2 == findPartnerSource3) {
            ImageView imageView18 = this.ivMore;
            if (imageView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMore");
                imageView18 = null;
            }
            ViewExtensionsKt.gone(imageView18);
            ConstraintLayout constraintLayout8 = this.clRetract;
            if (constraintLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clRetract");
                constraintLayout8 = null;
            }
            ViewExtensionsKt.gone(constraintLayout8);
            LinearLayout linearLayout = this.llTail;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTail");
                linearLayout = null;
            }
            ViewExtensionsKt.gone(linearLayout);
            String strIsRealTop = data.isRealTop();
            if (strIsRealTop != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsRealTop), Boolean.TRUE)) {
                ConstraintLayout constraintLayout9 = this.clTopping;
                if (constraintLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopping");
                    constraintLayout9 = null;
                }
                ViewExtensionsKt.visible(constraintLayout9);
            } else {
                ConstraintLayout constraintLayout10 = this.clTopping;
                if (constraintLayout10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopping");
                    constraintLayout10 = null;
                }
                ViewExtensionsKt.gone(constraintLayout10);
            }
        } else if (findPartnerSource2 == FindPartnerSource.TOPIC_DETAIL) {
            LinearLayout linearLayout2 = this.llTail;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTail");
                linearLayout2 = null;
            }
            ViewExtensionsKt.visible(linearLayout2);
            ImageView imageView19 = this.ivMore;
            if (imageView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMore");
                imageView19 = null;
            }
            ViewExtensionsKt.visible(imageView19);
            String strIsRealTop2 = data.isRealTop();
            if (strIsRealTop2 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsRealTop2), Boolean.TRUE)) {
                ConstraintLayout constraintLayout11 = this.clTopping;
                if (constraintLayout11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopping");
                    constraintLayout11 = null;
                }
                ViewExtensionsKt.visible(constraintLayout11);
                ConstraintLayout constraintLayout12 = this.clRetract;
                if (constraintLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clRetract");
                    constraintLayout12 = null;
                }
                ViewExtensionsKt.visible(constraintLayout12);
            } else {
                ConstraintLayout constraintLayout13 = this.clTopping;
                if (constraintLayout13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopping");
                    constraintLayout13 = null;
                }
                ViewExtensionsKt.gone(constraintLayout13);
                ConstraintLayout constraintLayout14 = this.clRetract;
                if (constraintLayout14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clRetract");
                    constraintLayout14 = null;
                }
                ViewExtensionsKt.gone(constraintLayout14);
            }
        } else if (findPartnerSource2 == FindPartnerSource.MEDIA_PREVIEW_DETAIL) {
            ConstraintLayout constraintLayout15 = this.clPhoto;
            if (constraintLayout15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clPhoto");
                constraintLayout15 = null;
            }
            ViewExtensionsKt.gone(constraintLayout15);
            LinearLayout linearLayout3 = this.llTail;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTail");
                linearLayout3 = null;
            }
            ViewExtensionsKt.gone(linearLayout3);
            ConstraintLayout constraintLayout16 = this.clTopping;
            if (constraintLayout16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clTopping");
                constraintLayout16 = null;
            }
            ViewExtensionsKt.gone(constraintLayout16);
            ConstraintLayout constraintLayout17 = this.clRetract;
            if (constraintLayout17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clRetract");
                constraintLayout17 = null;
            }
            ViewExtensionsKt.gone(constraintLayout17);
            ImageView imageView20 = this.ivMore;
            if (imageView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMore");
                imageView20 = null;
            }
            ViewExtensionsKt.gone(imageView20);
        } else {
            LinearLayout linearLayout4 = this.llTail;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTail");
                linearLayout4 = null;
            }
            ViewExtensionsKt.visible(linearLayout4);
            String strIsRealTop3 = data.isRealTop();
            if (strIsRealTop3 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsRealTop3), Boolean.TRUE)) {
                ImageView imageView21 = this.ivMore;
                if (imageView21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivMore");
                    imageView21 = null;
                }
                ViewExtensionsKt.gone(imageView21);
                ConstraintLayout constraintLayout18 = this.clTopping;
                if (constraintLayout18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopping");
                    constraintLayout18 = null;
                }
                ViewExtensionsKt.visible(constraintLayout18);
                ConstraintLayout constraintLayout19 = this.clRetract;
                if (constraintLayout19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clRetract");
                    constraintLayout19 = null;
                }
                ViewExtensionsKt.visible(constraintLayout19);
            } else {
                ImageView imageView22 = this.ivMore;
                if (imageView22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivMore");
                    imageView22 = null;
                }
                ViewExtensionsKt.visible(imageView22);
                ConstraintLayout constraintLayout20 = this.clTopping;
                if (constraintLayout20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopping");
                    constraintLayout20 = null;
                }
                ViewExtensionsKt.gone(constraintLayout20);
                ConstraintLayout constraintLayout21 = this.clRetract;
                if (constraintLayout21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clRetract");
                    constraintLayout21 = null;
                }
                ViewExtensionsKt.gone(constraintLayout21);
            }
        }
        String strIsAI = data.isAI();
        if (strIsAI != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsAI), Boolean.TRUE)) {
            if (CommunityUIUtils.INSTANCE.enableAISwitchOpen()) {
                FrameLayout frameLayout = this.flAiTag;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flAiTag");
                    frameLayout = null;
                }
                ViewExtensionsKt.visible(frameLayout);
            } else {
                FrameLayout frameLayout2 = this.flAiTag;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flAiTag");
                    frameLayout2 = null;
                }
                ViewExtensionsKt.gone(frameLayout2);
            }
            String aiCategoryName = data.getAiCategoryName();
            if (aiCategoryName != null) {
                TextView textView8 = this.tvAiContent;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvAiContent");
                    textView8 = null;
                }
                textView8.setText(aiCategoryName);
                Unit unit6 = Unit.INSTANCE;
            }
        } else {
            FrameLayout frameLayout3 = this.flAiTag;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flAiTag");
                frameLayout3 = null;
            }
            ViewExtensionsKt.gone(frameLayout3);
        }
        if (data.getAiPhotoStyle() != null) {
            if (CommunityUIUtils.INSTANCE.enableAISwitchOpen()) {
                FrameLayout frameLayout4 = this.flAiRealTag;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flAiRealTag");
                    frameLayout4 = null;
                }
                ViewExtensionsKt.visible(frameLayout4);
                FrameLayout frameLayout5 = this.flAiTag;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flAiTag");
                    frameLayout5 = null;
                }
                ViewExtensionsKt.gone(frameLayout5);
            } else {
                FrameLayout frameLayout6 = this.flAiRealTag;
                if (frameLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flAiRealTag");
                    frameLayout6 = null;
                }
                ViewExtensionsKt.gone(frameLayout6);
            }
            PostInfo.AIPhotoStyle aiPhotoStyle = data.getAiPhotoStyle();
            if (aiPhotoStyle != null && (title = aiPhotoStyle.getTitle()) != null) {
                TextView textView9 = this.tvAiRealContent;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvAiRealContent");
                    textView9 = null;
                }
                textView9.setText(title);
                Unit unit7 = Unit.INSTANCE;
            }
        } else {
            FrameLayout frameLayout7 = this.flAiRealTag;
            if (frameLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flAiRealTag");
                frameLayout7 = null;
            }
            ViewExtensionsKt.gone(frameLayout7);
        }
        String sameCampusVisible = data.getSameCampusVisible();
        if (sameCampusVisible != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(sameCampusVisible), Boolean.TRUE)) {
            ConstraintLayout constraintLayout22 = this.clSameSchoolTag;
            if (constraintLayout22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clSameSchoolTag");
                constraintLayout22 = null;
            }
            ViewExtensionsKt.visible(constraintLayout22);
        } else {
            ConstraintLayout constraintLayout23 = this.clSameSchoolTag;
            if (constraintLayout23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clSameSchoolTag");
                constraintLayout23 = null;
            }
            ViewExtensionsKt.gone(constraintLayout23);
        }
        String strIsCompatible = data.isCompatible();
        if (strIsCompatible != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsCompatible), Boolean.TRUE)) {
            ConstraintLayout constraintLayout24 = this.clVerCompatibility;
            if (constraintLayout24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clVerCompatibility");
                constraintLayout24 = null;
            }
            ViewExtensionsKt.visible(constraintLayout24);
        } else {
            ConstraintLayout constraintLayout25 = this.clVerCompatibility;
            if (constraintLayout25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clVerCompatibility");
                constraintLayout25 = null;
            }
            ViewExtensionsKt.gone(constraintLayout25);
        }
        if (data.isGroupBuyPost()) {
            ConstraintLayout constraintLayout26 = this.clPhoto;
            if (constraintLayout26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clPhoto");
                constraintLayout26 = null;
            }
            ViewExtensionsKt.gone(constraintLayout26);
            FrameLayout frameLayout8 = this.flLinkTag;
            if (frameLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flLinkTag");
                frameLayout8 = null;
            }
            ViewExtensionsKt.gone(frameLayout8);
        } else {
            List<PostInfo.LinkTag> linkTags = data.getLinkTags();
            if (linkTags == null || (linkTag = (PostInfo.LinkTag) CollectionsKt___CollectionsKt.firstOrNull((List) linkTags)) == null) {
                unit = null;
            } else {
                FrameLayout frameLayout9 = this.flLinkTag;
                if (frameLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flLinkTag");
                    frameLayout9 = null;
                }
                ViewExtensionsKt.visible(frameLayout9);
                if (Intrinsics.areEqual(linkTag.getLinkType(), "WELFARE_ACTIVITY")) {
                    FrameLayout frameLayout10 = this.flBenefitLink;
                    if (frameLayout10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flBenefitLink");
                        frameLayout10 = null;
                    }
                    ViewExtensionsKt.visible(frameLayout10);
                    LinearLayout linearLayout5 = this.llCommonLink;
                    if (linearLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llCommonLink");
                        linearLayout5 = null;
                    }
                    ViewExtensionsKt.gone(linearLayout5);
                    TextView textView10 = this.tvBenefitTitle;
                    if (textView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvBenefitTitle");
                        textView10 = null;
                    }
                    String linkTitle = linkTag.getLinkTitle();
                    if (linkTitle != null) {
                        if (!(!StringsKt__StringsJVMKt.isBlank(linkTitle))) {
                            linkTitle = null;
                        }
                        if (linkTitle != null) {
                            str = linkTitle;
                        }
                    }
                    textView10.setText(str);
                } else {
                    FrameLayout frameLayout11 = this.flBenefitLink;
                    if (frameLayout11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flBenefitLink");
                        frameLayout11 = null;
                    }
                    ViewExtensionsKt.gone(frameLayout11);
                    LinearLayout linearLayout6 = this.llCommonLink;
                    if (linearLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llCommonLink");
                        linearLayout6 = null;
                    }
                    ViewExtensionsKt.visible(linearLayout6);
                    TextView textView11 = this.tvCommonTitle;
                    if (textView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCommonTitle");
                        textView11 = null;
                    }
                    String linkTitle2 = linkTag.getLinkTitle();
                    if (linkTitle2 != null) {
                        if (!(!StringsKt__StringsJVMKt.isBlank(linkTitle2))) {
                            linkTitle2 = null;
                        }
                        if (linkTitle2 != null) {
                            str = linkTitle2;
                        }
                    }
                    textView11.setText(str);
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                FrameLayout frameLayout12 = this.flLinkTag;
                if (frameLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flLinkTag");
                    frameLayout12 = null;
                }
                ViewExtensionsKt.gone(frameLayout12);
            }
        }
        FindPartnerSource findPartnerSource4 = this.source;
        if (findPartnerSource4 == findPartnerSource3 || findPartnerSource4 == FindPartnerSource.MEDIA_PREVIEW_DETAIL) {
            PostInfo.ThemeInfo themeInfo = data.getThemeInfo();
            url = (themeInfo == null || (detailLinkImg = themeInfo.getDetailLinkImg()) == null) ? null : detailLinkImg.getUrl();
        } else {
            PostInfo.ThemeInfo themeInfo2 = data.getThemeInfo();
            if (themeInfo2 != null && (feedLinkImg = themeInfo2.getFeedLinkImg()) != null) {
                url = feedLinkImg.getUrl();
            }
        }
        if (url == null) {
            unit2 = null;
        } else {
            ImageView imageView23 = this.ivSpecialLink;
            if (imageView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSpecialLink");
                imageView23 = null;
            }
            ViewExtensionsKt.visible(imageView23);
            FileUtils fileUtils = FileUtils.INSTANCE;
            String community_resource_path = CommunityResManager.INSTANCE.getCOMMUNITY_RESOURCE_PATH();
            String strMd5 = MD5Util.md5(url);
            Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
            File fileFindFile = fileUtils.findFile(community_resource_path, strMd5);
            if (fileFindFile != null) {
                ImageView imageView24 = this.ivSpecialLink;
                if (imageView24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivSpecialLink");
                    imageView = null;
                } else {
                    imageView = imageView24;
                }
                ImageViewExtensionsKt.load(imageView, fileFindFile, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                unit2 = Unit.INSTANCE;
            }
        }
        if (unit2 == null) {
            ImageView imageView25 = this.ivSpecialLink;
            if (imageView25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSpecialLink");
                imageView25 = null;
            }
            ViewExtensionsKt.gone(imageView25);
        }
        updateLikeStatus(data);
        updateCommentStatus(data);
        updateVoteView$default(this, data, null, 2, null);
        updateFlowerList(data.getPointLeaderboard(), false);
        processFlowerGuide();
        updatePaidGoods(data);
        updateAudioPlayView(data);
        updateCouponCardView(data);
    }

    public final void updateCouponCardView(PostInfo data) {
        GroupCouponCardView groupCouponCardView = null;
        if (!data.isGroupBuyPost() || data.getGroupBuyInfo() == null) {
            GroupCouponCardView groupCouponCardView2 = this.groupCouponCardView;
            if (groupCouponCardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupCouponCardView");
            } else {
                groupCouponCardView = groupCouponCardView2;
            }
            ViewExtensionsKt.gone(groupCouponCardView);
            return;
        }
        GroupCouponCardView groupCouponCardView3 = this.groupCouponCardView;
        if (groupCouponCardView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupCouponCardView");
            groupCouponCardView3 = null;
        }
        ViewExtensionsKt.visible(groupCouponCardView3);
        GroupCouponCardView groupCouponCardView4 = this.groupCouponCardView;
        if (groupCouponCardView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupCouponCardView");
        } else {
            groupCouponCardView = groupCouponCardView4;
        }
        groupCouponCardView.bindData(data);
    }

    public final void updateAudioPlayView(final PostInfo data) {
        String audioUrl;
        String duration;
        Double doubleOrNull;
        PostInfo.AudioMediaInfo audioMediaInfo = data.getAudioMediaInfo();
        PostAudioView postAudioView = null;
        if (audioMediaInfo != null && (audioUrl = audioMediaInfo.getAudioUrl()) != null && !StringsKt__StringsJVMKt.isBlank(audioUrl)) {
            PostAudioView postAudioView2 = this.audioPlayView;
            if (postAudioView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioPlayView");
                postAudioView2 = null;
            }
            ViewExtensionsKt.visible(postAudioView2);
            PostInfo.AudioInfo audioInfo = audioMediaInfo.getAudioInfo();
            int iRoundToInt = (audioInfo == null || (duration = audioInfo.getDuration()) == null || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(duration)) == null) ? 0 : MathKt__MathJVMKt.roundToInt(doubleOrNull.doubleValue());
            PostAudioView postAudioView3 = this.audioPlayView;
            if (postAudioView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioPlayView");
                postAudioView3 = null;
            }
            postAudioView3.setTimeText(iRoundToInt);
            PostAudioView postAudioView4 = this.audioPlayView;
            if (postAudioView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioPlayView");
                postAudioView4 = null;
            }
            postAudioView4.setAudioMediaInfo(audioMediaInfo);
            PostAudioView postAudioView5 = this.audioPlayView;
            if (postAudioView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioPlayView");
            } else {
                postAudioView = postAudioView5;
            }
            postAudioView.setOnPlayClickListener(new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.updateAudioPlayView.1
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
                    String str = FindPartnerView.this.pageName;
                    if (str != null) {
                        Logger.INSTANCE.viewClick(str, BlockEnum.POST_VOICE_PLAY.getBlock(), new Pair("postModel", JSON.toJSONString(data)));
                    }
                }
            });
            return;
        }
        PostAudioView postAudioView6 = this.audioPlayView;
        if (postAudioView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioPlayView");
        } else {
            postAudioView = postAudioView6;
        }
        ViewExtensionsKt.gone(postAudioView);
    }

    public final void updateDownloadStatus(@NotNull PostInfo data, @NotNull DownloadInfo downloadInfo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        String status = downloadInfo.getStatus();
        int iHashCode = status.hashCode();
        if (iHashCode == -1149187101) {
            if (status.equals("SUCCESS")) {
                purchasedDownload(data);
                return;
            }
            return;
        }
        if (iHashCode != -218451411) {
            if (iHashCode == 66247144 && status.equals("ERROR")) {
                purchasedNotDownload(data);
                return;
            }
            return;
        }
        if (status.equals("PROGRESS")) {
            ImageView imageView = this.ivDownload;
            CircleProgressView circleProgressView = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDownload");
                imageView = null;
            }
            ViewExtensionsKt.gone(imageView);
            CircleProgressView circleProgressView2 = this.progressView;
            if (circleProgressView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressView");
                circleProgressView2 = null;
            }
            ViewExtensionsKt.visible(circleProgressView2);
            Integer progress = downloadInfo.getProgress();
            if (progress != null) {
                int iIntValue = progress.intValue();
                CircleProgressView circleProgressView3 = this.progressView;
                if (circleProgressView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressView");
                } else {
                    circleProgressView = circleProgressView3;
                }
                circleProgressView.setProgress(iIntValue);
            }
        }
    }

    public final void updatePaidGoods(PostInfo data) {
        String strIsPaid;
        ConstraintLayout constraintLayout = null;
        if (data.getPaidContent() == null) {
            ConstraintLayout constraintLayout2 = this.clDownloadMaterial;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
            } else {
                constraintLayout = constraintLayout2;
            }
            ViewExtensionsKt.gone(constraintLayout);
            return;
        }
        ConstraintLayout constraintLayout3 = this.clDownloadMaterial;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
            constraintLayout3 = null;
        }
        ViewExtensionsKt.visible(constraintLayout3);
        PaidContent paidContent = data.getPaidContent();
        Boolean booleanStrictOrNull = (paidContent == null || (strIsPaid = paidContent.isPaid()) == null) ? null : StringsKt__StringsKt.toBooleanStrictOrNull(strIsPaid);
        String strIsOneself = data.isOneself();
        boolean zAreEqual = strIsOneself != null ? Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE) : false;
        DownloadManager downloadManager = DownloadManager.INSTANCE;
        String id = data.getId();
        if (id == null) {
            id = "";
        }
        boolean zIsFileDownloaded = downloadManager.isFileDownloaded(id);
        if (!zAreEqual && Intrinsics.areEqual(booleanStrictOrNull, Boolean.FALSE) && !zIsFileDownloaded) {
            unpurchased(data);
            return;
        }
        if (!zAreEqual && Intrinsics.areEqual(booleanStrictOrNull, Boolean.TRUE) && !zIsFileDownloaded) {
            if (downloadManager.isDownloading() && data.getId() != null && Intrinsics.areEqual(data.getId(), downloadManager.getPostId())) {
                purchasedDownloading(data);
                return;
            } else {
                purchasedNotDownload(data);
                return;
            }
        }
        if (!zAreEqual && Intrinsics.areEqual(booleanStrictOrNull, Boolean.TRUE) && zIsFileDownloaded) {
            purchasedDownload(data);
            return;
        }
        if (zAreEqual) {
            ownMaterial(data);
            return;
        }
        ConstraintLayout constraintLayout4 = this.clDownloadMaterial;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
        } else {
            constraintLayout = constraintLayout4;
        }
        ViewExtensionsKt.gone(constraintLayout);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void unpurchased(final PostInfo data) {
        String itemName;
        String pointAmount;
        ImageView imageView;
        String paidCount;
        ConstraintLayout constraintLayout = this.clDownloadMaterial;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
            constraintLayout = null;
        }
        Resource resource = Resource.INSTANCE;
        constraintLayout.setBackground(resource.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_download_material));
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        PaidContent paidContent = data.getPaidContent();
        String str = "";
        if (paidContent == null || (itemName = paidContent.getItemName()) == null) {
            itemName = "";
        } else {
            if (!(!StringsKt__StringsJVMKt.isBlank(itemName))) {
                itemName = null;
            }
            if (itemName == null) {
            }
        }
        ExpressionManagerKt.setExpressionText(textView, itemName);
        TextView textView2 = this.tvPrice;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
            textView2 = null;
        }
        PaidContent paidContent2 = data.getPaidContent();
        if (paidContent2 == null || (pointAmount = paidContent2.getPointAmount()) == null) {
            pointAmount = "";
        } else {
            if (!(!StringsKt__StringsJVMKt.isBlank(pointAmount))) {
                pointAmount = null;
            }
            if (pointAmount == null) {
            }
        }
        textView2.setText(pointAmount);
        TextView textView3 = this.tvPurchased;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPurchased");
            textView3 = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = Resource.getString(com.tmall.campus.p1499ui.R$string.people_unlocked);
        Object[] objArr = new Object[1];
        PaidContent paidContent3 = data.getPaidContent();
        if (paidContent3 != null && (paidCount = paidContent3.getPaidCount()) != null) {
            if (!(!StringsKt__StringsJVMKt.isBlank(paidCount))) {
                paidCount = null;
            }
            if (paidCount != null) {
                str = paidCount;
            }
        }
        objArr[0] = str;
        String str2 = String.format(string, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView3.setText(str2);
        FrameLayout frameLayout = this.flRightContent;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flRightContent");
            frameLayout = null;
        }
        ViewExtensionsKt.visible(frameLayout);
        LinearLayout linearLayout = this.llUnlockNow;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llUnlockNow");
            linearLayout = null;
        }
        ViewExtensionsKt.visible(linearLayout);
        LinearLayout linearLayout2 = this.llDownload;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDownload");
            linearLayout2 = null;
        }
        ViewExtensionsKt.gone(linearLayout2);
        LinearLayout linearLayout3 = this.llPrice;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llPrice");
            linearLayout3 = null;
        }
        ViewExtensionsKt.visible(linearLayout3);
        TextView textView4 = this.tvFileSize;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFileSize");
            textView4 = null;
        }
        ViewExtensionsKt.gone(textView4);
        FrameLayout frameLayout2 = this.flContent;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flContent");
            frameLayout2 = null;
        }
        ViewExtensionsKt.visible(frameLayout2);
        TextView textView5 = this.tvUnlockNow;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUnlockNow");
            textView5 = null;
        }
        textView5.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.unlock_now));
        TextView textView6 = this.tvUnlockNow;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUnlockNow");
            textView6 = null;
        }
        textView6.setTextColor(resource.getColor(R$color.color_FF2842));
        ImageView imageView2 = this.ivUnlockArrow;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivUnlockArrow");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        ImageViewExtensionsKt.load(imageView, com.tmall.campus.p1499ui.R$drawable.ic_arrow_red, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        ConstraintLayout constraintLayout3 = this.clDownloadMaterial;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.unpurchased.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: com.tmall.common.community.FindPartnerView$unpurchased$4$1, reason: invalid class name */
            /* JADX INFO: compiled from: FindPartnerView.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$unpurchased$4$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SESSION_RECEIVED_WINDOW, 944}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PostInfo $data;
                int label;
                final /* synthetic */ FindPartnerView this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(FindPartnerView findPartnerView, PostInfo postInfo, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = findPartnerView;
                    this.$data = postInfo;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$data, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:70:0x00e0  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) {
                    IUserCenter userCenter;
                    String itemName;
                    String paidCount;
                    String pointAmount;
                    ICommunityProvider provider;
                    String id;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        IUserCenter userCenter2 = this.this$0.getUserCenter();
                        if (userCenter2 != null) {
                            this.label = 1;
                            obj = userCenter2.isLogin(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        userCenter = this.this$0.getUserCenter();
                        if (userCenter != null) {
                            this.label = 2;
                            if (userCenter.startLogin(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        userCenter = this.this$0.getUserCenter();
                        if (userCenter != null) {
                        }
                    } else {
                        if (this.$data.getId() == null) {
                            return Unit.INSTANCE;
                        }
                        PostUserInfo user = this.$data.getUser();
                        if (user != null && user.getId() != null) {
                            FragmentManager fragmentManager = this.this$0.supportFragmentManager;
                            if (fragmentManager != null) {
                                final PostInfo postInfo = this.$data;
                                final FindPartnerView findPartnerView = this.this$0;
                                PaidContent paidContent = postInfo.getPaidContent();
                                if (paidContent != null && (itemName = paidContent.getItemName()) != null && !StringsKt__StringsJVMKt.isBlank(itemName) && (paidCount = paidContent.getPaidCount()) != null && !StringsKt__StringsJVMKt.isBlank(paidCount) && (pointAmount = paidContent.getPointAmount()) != null && !StringsKt__StringsJVMKt.isBlank(pointAmount) && (provider = findPartnerView.getProvider()) != null) {
                                    PostUserInfo user2 = postInfo.getUser();
                                    if (user2 == null || (id = user2.getId()) == null) {
                                        id = "";
                                    }
                                    String id2 = postInfo.getId();
                                    if (id2 == null) {
                                        id2 = "";
                                    }
                                    String itemName2 = paidContent.getItemName();
                                    if (itemName2 == null) {
                                        itemName2 = "";
                                    }
                                    String paidCount2 = paidContent.getPaidCount();
                                    if (paidCount2 == null) {
                                        paidCount2 = "";
                                    }
                                    String pointAmount2 = paidContent.getPointAmount();
                                    provider.confirmPurchaseDialog(fragmentManager, id, id2, itemName2, paidCount2, pointAmount2 == null ? "" : pointAmount2, new Function1<PurchasePostInfo, Unit>() { // from class: com.tmall.common.community.FindPartnerView$unpurchased$4$1$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(PurchasePostInfo purchasePostInfo) {
                                            invoke2(purchasePostInfo);
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull PurchasePostInfo it) {
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            postInfo.setPaidContent(it.getPaidContent());
                                            findPartnerView.purchasedNotDownload(postInfo);
                                        }
                                    });
                                }
                            }
                        } else {
                            return Unit.INSTANCE;
                        }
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
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(FindPartnerView.this, data, null), 3, null);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void purchasedNotDownload(final PostInfo data) {
        String itemName;
        List<PaidContent.FileDownloadInfo> content;
        PaidContent.FileDownloadInfo fileDownloadInfo;
        String size;
        ConstraintLayout constraintLayout = this.clDownloadMaterial;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
            constraintLayout = null;
        }
        constraintLayout.setBackground(Resource.INSTANCE.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_download_material_gray));
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        PaidContent paidContent = data.getPaidContent();
        if (paidContent == null || (itemName = paidContent.getItemName()) == null) {
            itemName = "";
        } else {
            if (!(!StringsKt__StringsJVMKt.isBlank(itemName))) {
                itemName = null;
            }
            if (itemName == null) {
            }
        }
        ExpressionManagerKt.setExpressionText(textView, itemName);
        TextView textView2 = this.tvFileSize;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFileSize");
            textView2 = null;
        }
        FileSizeUtils fileSizeUtils = FileSizeUtils.INSTANCE;
        PaidContent paidContent2 = data.getPaidContent();
        textView2.setText(FileSizeUtils.formatFileSize$default(fileSizeUtils, (paidContent2 == null || (content = paidContent2.getContent()) == null || (fileDownloadInfo = (PaidContent.FileDownloadInfo) CollectionsKt___CollectionsKt.firstOrNull((List) content)) == null || (size = fileDownloadInfo.getSize()) == null) ? 0L : Long.parseLong(size), 0, 2, null));
        FrameLayout frameLayout = this.flRightContent;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flRightContent");
            frameLayout = null;
        }
        ViewExtensionsKt.visible(frameLayout);
        LinearLayout linearLayout = this.llUnlockNow;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llUnlockNow");
            linearLayout = null;
        }
        ViewExtensionsKt.gone(linearLayout);
        LinearLayout linearLayout2 = this.llDownload;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDownload");
            linearLayout2 = null;
        }
        ViewExtensionsKt.visible(linearLayout2);
        LinearLayout linearLayout3 = this.llPrice;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llPrice");
            linearLayout3 = null;
        }
        ViewExtensionsKt.gone(linearLayout3);
        TextView textView3 = this.tvFileSize;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFileSize");
            textView3 = null;
        }
        ViewExtensionsKt.visible(textView3);
        CircleProgressView circleProgressView = this.progressView;
        if (circleProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            circleProgressView = null;
        }
        ViewExtensionsKt.gone(circleProgressView);
        ImageView imageView = this.ivDownload;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDownload");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        FrameLayout frameLayout2 = this.flContent;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flContent");
            frameLayout2 = null;
        }
        ViewExtensionsKt.visible(frameLayout2);
        TextView textView4 = this.tvDownload;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDownload");
            textView4 = null;
        }
        textView4.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.file_download));
        LinearLayout linearLayout4 = this.llDownload;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDownload");
            linearLayout4 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout4, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.purchasedNotDownload.2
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
                String id;
                List<PaidContent.FileDownloadInfo> content2;
                PaidContent.FileDownloadInfo fileDownloadInfo2;
                String url;
                if (DownloadManager.INSTANCE.isDownloading() || (id = data.getId()) == null) {
                    return;
                }
                PaidContent paidContent3 = data.getPaidContent();
                if (paidContent3 != null && (content2 = paidContent3.getContent()) != null && (fileDownloadInfo2 = (PaidContent.FileDownloadInfo) CollectionsKt___CollectionsKt.firstOrNull((List) content2)) != null && (url = fileDownloadInfo2.getUrl()) != null) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(this, url, id, null), 3, null);
                } else {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.download_url_is_empty), 0, 2, null);
                }
            }

            /* JADX INFO: renamed from: com.tmall.common.community.FindPartnerView$purchasedNotDownload$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: FindPartnerView.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$purchasedNotDownload$2$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {976, 976, 977}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $postId;
                final /* synthetic */ String $url;
                int label;
                final /* synthetic */ FindPartnerView this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(FindPartnerView findPartnerView, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = findPartnerView;
                    this.$url = str;
                    this.$postId = str2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$url, this.$postId, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) {
                    IUserCenter userCenter;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        IUserCenter userCenter2 = this.this$0.getUserCenter();
                        if (userCenter2 != null) {
                            this.label = 1;
                            obj = userCenter2.isLogin(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        userCenter = this.this$0.getUserCenter();
                        if (userCenter != null) {
                            this.label = 3;
                            if (userCenter.startLogin(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        FindPartnerView findPartnerView = this.this$0;
                        String str = this.$url;
                        String str2 = this.$postId;
                        this.label = 2;
                        if (findPartnerView.startDownloadFile(str, str2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        userCenter = this.this$0.getUserCenter();
                        if (userCenter != null) {
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
        });
        ConstraintLayout constraintLayout3 = this.clDownloadMaterial;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.purchasedNotDownload.3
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
                FindPartnerView.this.goPostDetail(data);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void purchasedDownloading(final PostInfo data) {
        String itemName;
        List<PaidContent.FileDownloadInfo> content;
        PaidContent.FileDownloadInfo fileDownloadInfo;
        String size;
        ConstraintLayout constraintLayout = this.clDownloadMaterial;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
            constraintLayout = null;
        }
        constraintLayout.setBackground(Resource.INSTANCE.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_download_material_gray));
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        PaidContent paidContent = data.getPaidContent();
        if (paidContent == null || (itemName = paidContent.getItemName()) == null) {
            itemName = "";
        } else {
            if (!(!StringsKt__StringsJVMKt.isBlank(itemName))) {
                itemName = null;
            }
            if (itemName == null) {
            }
        }
        ExpressionManagerKt.setExpressionText(textView, itemName);
        TextView textView2 = this.tvFileSize;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFileSize");
            textView2 = null;
        }
        FileSizeUtils fileSizeUtils = FileSizeUtils.INSTANCE;
        PaidContent paidContent2 = data.getPaidContent();
        textView2.setText(FileSizeUtils.formatFileSize$default(fileSizeUtils, (paidContent2 == null || (content = paidContent2.getContent()) == null || (fileDownloadInfo = (PaidContent.FileDownloadInfo) CollectionsKt___CollectionsKt.firstOrNull((List) content)) == null || (size = fileDownloadInfo.getSize()) == null) ? 0L : Long.parseLong(size), 0, 2, null));
        FrameLayout frameLayout = this.flRightContent;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flRightContent");
            frameLayout = null;
        }
        ViewExtensionsKt.visible(frameLayout);
        LinearLayout linearLayout = this.llUnlockNow;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llUnlockNow");
            linearLayout = null;
        }
        ViewExtensionsKt.gone(linearLayout);
        LinearLayout linearLayout2 = this.llDownload;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDownload");
            linearLayout2 = null;
        }
        ViewExtensionsKt.visible(linearLayout2);
        LinearLayout linearLayout3 = this.llPrice;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llPrice");
            linearLayout3 = null;
        }
        ViewExtensionsKt.gone(linearLayout3);
        TextView textView3 = this.tvFileSize;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFileSize");
            textView3 = null;
        }
        ViewExtensionsKt.visible(textView3);
        FrameLayout frameLayout2 = this.flContent;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flContent");
            frameLayout2 = null;
        }
        ViewExtensionsKt.visible(frameLayout2);
        ImageView imageView = this.ivDownload;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDownload");
            imageView = null;
        }
        ViewExtensionsKt.gone(imageView);
        CircleProgressView circleProgressView = this.progressView;
        if (circleProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            circleProgressView = null;
        }
        ViewExtensionsKt.visible(circleProgressView);
        TextView textView4 = this.tvDownload;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDownload");
            textView4 = null;
        }
        textView4.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.file_downloading));
        ConstraintLayout constraintLayout3 = this.clDownloadMaterial;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.purchasedDownloading.2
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
                FindPartnerView.this.goPostDetail(data);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void purchasedDownload(final PostInfo data) {
        final String itemName;
        ImageView imageView;
        PaidContent paidContent = data.getPaidContent();
        ConstraintLayout constraintLayout = null;
        if (paidContent == null || (itemName = paidContent.getItemName()) == null) {
            itemName = "";
        } else {
            if (!(!StringsKt__StringsJVMKt.isBlank(itemName))) {
                itemName = null;
            }
            if (itemName == null) {
            }
        }
        ConstraintLayout constraintLayout2 = this.clDownloadMaterial;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
            constraintLayout2 = null;
        }
        Resource resource = Resource.INSTANCE;
        constraintLayout2.setBackground(resource.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_download_material_gray));
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        ExpressionManagerKt.setExpressionText(textView, itemName);
        FrameLayout frameLayout = this.flRightContent;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flRightContent");
            frameLayout = null;
        }
        ViewExtensionsKt.visible(frameLayout);
        LinearLayout linearLayout = this.llUnlockNow;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llUnlockNow");
            linearLayout = null;
        }
        ViewExtensionsKt.visible(linearLayout);
        LinearLayout linearLayout2 = this.llDownload;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDownload");
            linearLayout2 = null;
        }
        ViewExtensionsKt.gone(linearLayout2);
        LinearLayout linearLayout3 = this.llPrice;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llPrice");
            linearLayout3 = null;
        }
        ViewExtensionsKt.gone(linearLayout3);
        TextView textView2 = this.tvFileSize;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFileSize");
            textView2 = null;
        }
        ViewExtensionsKt.gone(textView2);
        FrameLayout frameLayout2 = this.flContent;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flContent");
            frameLayout2 = null;
        }
        ViewExtensionsKt.gone(frameLayout2);
        TextView textView3 = this.tvUnlockNow;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUnlockNow");
            textView3 = null;
        }
        textView3.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.view_now));
        TextView textView4 = this.tvUnlockNow;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUnlockNow");
            textView4 = null;
        }
        textView4.setTextColor(resource.getColor(R$color.color_191919));
        ImageView imageView2 = this.ivUnlockArrow;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivUnlockArrow");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        ImageViewExtensionsKt.load(imageView, com.tmall.campus.p1499ui.R$drawable.ic_arrow_black, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        ConstraintLayout constraintLayout3 = this.clDownloadMaterial;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
        } else {
            constraintLayout = constraintLayout3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.purchasedDownload.1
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
                String id = data.getId();
                if (id != null) {
                    String str = itemName;
                    final FindPartnerView findPartnerView = this;
                    final PostInfo postInfo = data;
                    ResourceListDialog resourceListDialogNewInstance = ResourceListDialog.INSTANCE.newInstance(id, str, DownloadManager.INSTANCE.getExtractedFileList(id), new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView$purchasedDownload$1$1$dialog$1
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
                            findPartnerView.purchasedNotDownload(postInfo);
                        }
                    });
                    FragmentManager fragmentManager = findPartnerView.supportFragmentManager;
                    if (fragmentManager != null) {
                        resourceListDialogNewInstance.show(fragmentManager, (String) null);
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ownMaterial(final PostInfo data) {
        String itemName;
        String pointAmount;
        String paidCount;
        ConstraintLayout constraintLayout = this.clDownloadMaterial;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
            constraintLayout = null;
        }
        constraintLayout.setBackground(Resource.INSTANCE.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_download_material_gray));
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        PaidContent paidContent = data.getPaidContent();
        String str = "";
        if (paidContent == null || (itemName = paidContent.getItemName()) == null) {
            itemName = "";
        } else {
            if (!(!StringsKt__StringsJVMKt.isBlank(itemName))) {
                itemName = null;
            }
            if (itemName == null) {
            }
        }
        ExpressionManagerKt.setExpressionText(textView, itemName);
        TextView textView2 = this.tvPrice;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
            textView2 = null;
        }
        PaidContent paidContent2 = data.getPaidContent();
        if (paidContent2 == null || (pointAmount = paidContent2.getPointAmount()) == null) {
            pointAmount = "";
        } else {
            if (!(!StringsKt__StringsJVMKt.isBlank(pointAmount))) {
                pointAmount = null;
            }
            if (pointAmount == null) {
            }
        }
        textView2.setText(pointAmount);
        TextView textView3 = this.tvPurchased;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPurchased");
            textView3 = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = Resource.getString(com.tmall.campus.p1499ui.R$string.already_sold);
        Object[] objArr = new Object[1];
        PaidContent paidContent3 = data.getPaidContent();
        if (paidContent3 != null && (paidCount = paidContent3.getPaidCount()) != null) {
            if (!(!StringsKt__StringsJVMKt.isBlank(paidCount))) {
                paidCount = null;
            }
            if (paidCount != null) {
                str = paidCount;
            }
        }
        objArr[0] = str;
        String str2 = String.format(string, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView3.setText(str2);
        FrameLayout frameLayout = this.flRightContent;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flRightContent");
            frameLayout = null;
        }
        ViewExtensionsKt.gone(frameLayout);
        LinearLayout linearLayout = this.llPrice;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llPrice");
            linearLayout = null;
        }
        ViewExtensionsKt.visible(linearLayout);
        TextView textView4 = this.tvFileSize;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFileSize");
            textView4 = null;
        }
        ViewExtensionsKt.gone(textView4);
        FrameLayout frameLayout2 = this.flContent;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flContent");
            frameLayout2 = null;
        }
        ViewExtensionsKt.visible(frameLayout2);
        ConstraintLayout constraintLayout3 = this.clDownloadMaterial;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDownloadMaterial");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.common.community.FindPartnerView.ownMaterial.4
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
                FindPartnerView.this.goPostDetail(data);
            }
        });
    }

    public final Object startDownloadFile(String str, String str2, Continuation<? super Unit> continuation) throws Throwable {
        Object objStartDownload = DownloadManager.INSTANCE.startDownload(str, str2, new Function1<Boolean, Unit>() { // from class: com.tmall.common.community.FindPartnerView.startDownloadFile.2
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.common.community.FindPartnerView$startDownloadFile$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: FindPartnerView.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$startDownloadFile$2$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ boolean $it;
                int label;
                final /* synthetic */ FindPartnerView this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(boolean z, FindPartnerView findPartnerView, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$it = z;
                    this.this$0 = findPartnerView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$it, this.this$0, continuation);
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
                    if (this.$it) {
                        ImageView imageView = this.this$0.ivDownload;
                        TextView textView = null;
                        if (imageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivDownload");
                            imageView = null;
                        }
                        ViewExtensionsKt.gone(imageView);
                        CircleProgressView circleProgressView = this.this$0.progressView;
                        if (circleProgressView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressView");
                            circleProgressView = null;
                        }
                        circleProgressView.setProgress(0.0f);
                        CircleProgressView circleProgressView2 = this.this$0.progressView;
                        if (circleProgressView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressView");
                            circleProgressView2 = null;
                        }
                        ViewExtensionsKt.visible(circleProgressView2);
                        TextView textView2 = this.this$0.tvDownload;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvDownload");
                        } else {
                            textView = textView2;
                        }
                        textView.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.file_downloading));
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                Context context = FindPartnerView.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(z, FindPartnerView.this, null), 2, (Object) null);
            }
        }, continuation);
        return objStartDownload == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartDownload : Unit.INSTANCE;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void handleRvBlankEvent(final PostInfo data) {
        RecyclerView recyclerView = this.rvPhoto;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPhoto");
            recyclerView = null;
        }
        recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.common.community.FindPartnerView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return FindPartnerView.handleRvBlankEvent$lambda$37(this.f$0, data, view, motionEvent);
            }
        });
    }

    public static final boolean handleRvBlankEvent$lambda$37(FindPartnerView this$0, PostInfo data, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(data, "$data");
        if (motionEvent.getAction() != 1) {
            return true;
        }
        RecyclerView recyclerView = this$0.rvPhoto;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPhoto");
            recyclerView = null;
        }
        if (recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY()) != null) {
            return false;
        }
        this$0.goPostDetail(data);
        return false;
    }

    public final void updateFlowerList(FlowerRankInfo flowerRankInfo, boolean anim) {
        List<RankInfo> virtualRank;
        String string;
        Integer intOrNull;
        RankInfo rankInfo;
        int iIntValue = 0;
        View view = null;
        FlowerCountView flowerCountView = null;
        if (flowerRankInfo != null && (virtualRank = flowerRankInfo.getVirtualRank()) != null && virtualRank.size() > 0 && this.showFlowerList) {
            View view2 = this.llFlowerList;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llFlowerList");
                view2 = null;
            }
            ViewExtensionsKt.visible(view2);
            ArrayList arrayList = new ArrayList();
            List<RankInfo> virtualRank2 = flowerRankInfo.getVirtualRank();
            if (virtualRank2 != null) {
                for (RankInfo rankInfo2 : virtualRank2) {
                    if (rankInfo2 != null) {
                        arrayList.add(rankInfo2);
                    }
                }
            }
            List listSubList = arrayList.subList(0, Math.min(arrayList.size(), 3));
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            List<RankInfo> listReversed = CollectionsKt___CollectionsKt.reversed(listSubList);
            TripleAvatarView tripleAvatarView = this.tripleAvatarView;
            if (tripleAvatarView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tripleAvatarView");
                tripleAvatarView = null;
            }
            tripleAvatarView.setAvatar(listReversed);
            TextView textView = this.tvFlowerNickname;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFlowerNickname");
                textView = null;
            }
            List<RankInfo> virtualRank3 = flowerRankInfo.getVirtualRank();
            textView.setText((virtualRank3 == null || (rankInfo = virtualRank3.get(0)) == null) ? null : rankInfo.getCampusNickName());
            String totalGiverCount = flowerRankInfo.getTotalGiverCount();
            if (totalGiverCount != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(totalGiverCount)) != null) {
                iIntValue = intOrNull.intValue();
            }
            TextView textView2 = this.tvFlowerSend;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFlowerSend");
                textView2 = null;
            }
            if (iIntValue > 1) {
                string = getContext().getString(com.tmall.campus.p1499ui.R$string.people_gave, flowerRankInfo.getTotalGiverCount());
            } else {
                string = getContext().getString(com.tmall.campus.p1499ui.R$string.gave);
            }
            textView2.setText(string);
            FlowerCountView flowerCountView2 = this.flowerCountView;
            if (flowerCountView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowerCountView");
            } else {
                flowerCountView = flowerCountView2;
            }
            flowerCountView.updateText(flowerRankInfo.getTotalGivePoint(), anim);
            updateFlAiRealTag(true);
            return;
        }
        View view3 = this.llFlowerList;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llFlowerList");
        } else {
            view = view3;
        }
        ViewExtensionsKt.gone(view);
        updateFlAiRealTag(false);
    }

    public final void updateFlAiRealTag(boolean isFlowerListVisible) {
        FrameLayout frameLayout = this.flAiRealTag;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAiRealTag");
            frameLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = isFlowerListVisible ? this.margin12 : this.margin6;
        FrameLayout frameLayout3 = this.flAiRealTag;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAiRealTag");
        } else {
            frameLayout2 = frameLayout3;
        }
        frameLayout2.setLayoutParams(layoutParams2);
    }

    public static /* synthetic */ void updateVoteView$default(FindPartnerView findPartnerView, PostInfo postInfo, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        findPartnerView.updateVoteView(postInfo, str);
    }

    public final void updateVoteView(@NotNull PostInfo data, @Nullable String voteOptionId) {
        PostInfo.Vote vote;
        Intrinsics.checkNotNullParameter(data, "data");
        PostVoteView postVoteView = null;
        if (data.getVote() == null) {
            PostVoteView postVoteView2 = this.postVote;
            if (postVoteView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postVote");
            } else {
                postVoteView = postVoteView2;
            }
            ViewExtensionsKt.gone(postVoteView);
            return;
        }
        PostVoteView postVoteView3 = this.postVote;
        if (postVoteView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postVote");
            postVoteView3 = null;
        }
        ViewExtensionsKt.visible(postVoteView3);
        if (voteOptionId == null) {
            String id = data.getId();
            if (id != null && (vote = data.getVote()) != null) {
                PostVoteView postVoteView4 = this.postVote;
                if (postVoteView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("postVote");
                    postVoteView4 = null;
                }
                postVoteView4.setData(vote, id, this.pageName);
            }
            PostVoteView postVoteView5 = this.postVote;
            if (postVoteView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postVote");
            } else {
                postVoteView = postVoteView5;
            }
            postVoteView.setOnOptionClickListener(this.onVoteOptionClickListener);
            return;
        }
        PostVoteView postVoteView6 = this.postVote;
        if (postVoteView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postVote");
        } else {
            postVoteView = postVoteView6;
        }
        postVoteView.updateVoteOption(data);
    }

    /* JADX INFO: renamed from: com.tmall.common.community.FindPartnerView$updateAttentionView$1 */
    /* JADX INFO: compiled from: FindPartnerView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$updateAttentionView$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {1132}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C230961(Continuation<? super C230961> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FindPartnerView.this.new C230961(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            ConstraintLayout constraintLayout;
            ConstraintLayout constraintLayout2;
            TextView textView;
            TextView textView2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            TextView textView3 = null;
            ConstraintLayout constraintLayout3 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IUserCenter userCenter = FindPartnerView.this.getUserCenter();
                if (userCenter != null) {
                    this.label = 1;
                    obj = userCenter.isLogin(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                constraintLayout = FindPartnerView.this.clAttention;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                    constraintLayout = null;
                }
                ViewExtensionsKt.visible(constraintLayout);
                constraintLayout2 = FindPartnerView.this.clAttention;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                    constraintLayout2 = null;
                }
                Resource resource = Resource.INSTANCE;
                constraintLayout2.setBackground(resource.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attention));
                textView = FindPartnerView.this.tvAttention;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                    textView = null;
                }
                textView.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attention));
                textView2 = FindPartnerView.this.tvAttention;
                if (textView2 != null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                } else {
                    textView3 = textView2;
                }
                textView3.setTextColor(resource.getColor(R$color.ct_official_tag));
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                ConstraintLayout constraintLayout4 = FindPartnerView.this.clAttention;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                } else {
                    constraintLayout3 = constraintLayout4;
                }
                ViewExtensionsKt.gone(constraintLayout3);
                return Unit.INSTANCE;
            }
            constraintLayout = FindPartnerView.this.clAttention;
            if (constraintLayout == null) {
            }
            ViewExtensionsKt.visible(constraintLayout);
            constraintLayout2 = FindPartnerView.this.clAttention;
            if (constraintLayout2 == null) {
            }
            Resource resource2 = Resource.INSTANCE;
            constraintLayout2.setBackground(resource2.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attention));
            textView = FindPartnerView.this.tvAttention;
            if (textView == null) {
            }
            textView.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attention));
            textView2 = FindPartnerView.this.tvAttention;
            if (textView2 != null) {
            }
            textView3.setTextColor(resource2.getColor(R$color.ct_official_tag));
            return Unit.INSTANCE;
        }
    }

    public final void updateAttentionView(@NotNull String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        TextView textView = null;
        if (Intrinsics.areEqual(status, FollowStatus.UNKNOWN.getStatus())) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C230961(null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.FOLLOWED.getStatus())) {
            ConstraintLayout constraintLayout = this.clAttention;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                constraintLayout = null;
            }
            ViewExtensionsKt.visible(constraintLayout);
            ConstraintLayout constraintLayout2 = this.clAttention;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                constraintLayout2 = null;
            }
            Resource resource = Resource.INSTANCE;
            constraintLayout2.setBackground(resource.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attentioned));
            TextView textView2 = this.tvAttention;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                textView2 = null;
            }
            textView2.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attentioned));
            TextView textView3 = this.tvAttention;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
            } else {
                textView = textView3;
            }
            textView.setTextColor(resource.getColor(R$color.color_BFBFBF));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.UNFOLLOW.getStatus())) {
            ConstraintLayout constraintLayout3 = this.clAttention;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                constraintLayout3 = null;
            }
            ViewExtensionsKt.visible(constraintLayout3);
            ConstraintLayout constraintLayout4 = this.clAttention;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                constraintLayout4 = null;
            }
            Resource resource2 = Resource.INSTANCE;
            constraintLayout4.setBackground(resource2.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attention));
            TextView textView4 = this.tvAttention;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                textView4 = null;
            }
            textView4.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attention));
            TextView textView5 = this.tvAttention;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
            } else {
                textView = textView5;
            }
            textView.setTextColor(resource2.getColor(R$color.ct_official_tag));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.FANS_FOLLOWED.getStatus())) {
            ConstraintLayout constraintLayout5 = this.clAttention;
            if (constraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                constraintLayout5 = null;
            }
            ViewExtensionsKt.visible(constraintLayout5);
            ConstraintLayout constraintLayout6 = this.clAttention;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                constraintLayout6 = null;
            }
            Resource resource3 = Resource.INSTANCE;
            constraintLayout6.setBackground(resource3.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attention));
            TextView textView6 = this.tvAttention;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                textView6 = null;
            }
            textView6.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attention_back));
            TextView textView7 = this.tvAttention;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
            } else {
                textView = textView7;
            }
            textView.setTextColor(resource3.getColor(R$color.ct_official_tag));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.ALL_FOLLOWED.getStatus())) {
            ConstraintLayout constraintLayout7 = this.clAttention;
            if (constraintLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                constraintLayout7 = null;
            }
            ViewExtensionsKt.visible(constraintLayout7);
            ConstraintLayout constraintLayout8 = this.clAttention;
            if (constraintLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                constraintLayout8 = null;
            }
            Resource resource4 = Resource.INSTANCE;
            constraintLayout8.setBackground(resource4.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attentioned));
            TextView textView8 = this.tvAttention;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                textView8 = null;
            }
            textView8.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attention_each_other));
            TextView textView9 = this.tvAttention;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
            } else {
                textView = textView9;
            }
            textView.setTextColor(resource4.getColor(R$color.color_BFBFBF));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateLikeStatus(PostInfo data) {
        Integer intOrNull;
        ImageView imageView;
        Function2<? super String, ? super Boolean, Unit> function2;
        PostInfo.ResourceInfo likeTxtColor;
        PostInfo.ResourceInfo spLikeImg;
        PAGView pAGView = this.pagLike;
        TextView textView = null;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView = null;
        }
        PAGViewExtensionsKt.stopAndReset(pAGView);
        PAGView pAGView2 = this.pagLike;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView2 = null;
        }
        ViewExtensionsKt.gone(pAGView2);
        ImageView imageView2 = this.ivLike;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
            imageView2 = null;
        }
        ViewExtensionsKt.visible(imageView2);
        String strIsPraise = data.isPraise();
        if (strIsPraise != null) {
            Boolean booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(booleanStrictOrNull, bool)) {
                PostInfo.ThemeInfo themeInfo = data.getThemeInfo();
                String url = (themeInfo == null || (spLikeImg = themeInfo.getSpLikeImg()) == null) ? null : spLikeImg.getUrl();
                PostInfo.ThemeInfo themeInfo2 = data.getThemeInfo();
                String hex = (themeInfo2 == null || (likeTxtColor = themeInfo2.getLikeTxtColor()) == null) ? null : likeTxtColor.getHex();
                if (url != null && !StringsKt__StringsJVMKt.isBlank(url)) {
                    FileUtils fileUtils = FileUtils.INSTANCE;
                    String community_resource_path = CommunityResManager.INSTANCE.getCOMMUNITY_RESOURCE_PATH();
                    String strMd5 = MD5Util.md5(url);
                    Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
                    File fileFindFile = fileUtils.findFile(community_resource_path, strMd5);
                    if (fileFindFile != null) {
                        PAGView pAGView3 = this.pagLike;
                        if (pAGView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                            pAGView3 = null;
                        }
                        ViewExtensionsKt.gone(pAGView3);
                        ImageView imageView3 = this.ivLike;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                            imageView3 = null;
                        }
                        ViewExtensionsKt.visible(imageView3);
                        ImageView imageView4 = this.ivLike;
                        if (imageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                            imageView = null;
                        } else {
                            imageView = imageView4;
                        }
                        ImageViewExtensionsKt.load(imageView, fileFindFile, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                        String id = data.getId();
                        if (id != null && (function2 = this.onLikePostListener) != null) {
                            function2.mo86887invoke(id, bool);
                        }
                    } else {
                        ImageView imageView5 = this.ivLike;
                        if (imageView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                            imageView5 = null;
                        }
                        imageView5.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_liked);
                    }
                } else {
                    ImageView imageView6 = this.ivLike;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                        imageView6 = null;
                    }
                    imageView6.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_liked);
                }
                if (hex != null && !StringsKt__StringsJVMKt.isBlank(hex)) {
                    TextView textView2 = this.tvLike;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvLike");
                        textView2 = null;
                    }
                    textView2.setTextColor(Resource.safeParseColor$default(Resource.INSTANCE, hex, 0, 2, null));
                } else {
                    TextView textView3 = this.tvLike;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvLike");
                        textView3 = null;
                    }
                    textView3.setTextColor(Resource.INSTANCE.getColor(R$color.color_FF485E));
                }
            } else {
                ImageView imageView7 = this.ivLike;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                    imageView7 = null;
                }
                imageView7.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_like);
                TextView textView4 = this.tvLike;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLike");
                    textView4 = null;
                }
                textView4.setTextColor(Resource.INSTANCE.getColor(R$color.color_666666));
            }
        }
        String praiseCount = data.getPraiseCount();
        if (Math.max((praiseCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(praiseCount)) == null) ? 0 : intOrNull.intValue(), 0) == 0) {
            TextView textView5 = this.tvLike;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLike");
            } else {
                textView = textView5;
            }
            textView.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_like));
            return;
        }
        TextView textView6 = this.tvLike;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLike");
            textView6 = null;
        }
        ViewExtensionsKt.visible(textView6);
        TextView textView7 = this.tvLike;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLike");
        } else {
            textView = textView7;
        }
        textView.setText(data.getPraiseCount());
    }

    public final void updateCommentStatus(@NotNull PostInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String commentCount = data.getCommentCount();
        TextView textView = null;
        if (commentCount == null || StringsKt__StringsJVMKt.isBlank(commentCount) || Intrinsics.areEqual(data.getCommentCount(), "0")) {
            TextView textView2 = this.tvComment;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvComment");
            } else {
                textView = textView2;
            }
            textView.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_comment_first));
            return;
        }
        TextView textView3 = this.tvComment;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComment");
        } else {
            textView = textView3;
        }
        textView.setText(data.getCommentCount());
    }

    public final void addPostPhotoView(final List<PostInfo.MediaInfo> mediaList) {
        PostPhotoAdapter postPhotoAdapter;
        List<PostInfo.MediaInfo> list = mediaList;
        ConstraintLayout constraintLayout = null;
        if (list == null || list.isEmpty()) {
            ConstraintLayout constraintLayout2 = this.clPhoto;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clPhoto");
            } else {
                constraintLayout = constraintLayout2;
            }
            ViewExtensionsKt.gone(constraintLayout);
            return;
        }
        ConstraintLayout constraintLayout3 = this.clPhoto;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPhoto");
        } else {
            constraintLayout = constraintLayout3;
        }
        ViewExtensionsKt.visible(constraintLayout);
        if (!list.isEmpty()) {
            updateRecyclerView(mediaList.size());
            FindPartnerSource findPartnerSource = this.source;
            if (findPartnerSource != null && (postPhotoAdapter = this.adapter) != null) {
                postPhotoAdapter.setDataSource(findPartnerSource, this.isSystemPost);
            }
            PostPhotoAdapter postPhotoAdapter2 = this.adapter;
            if (postPhotoAdapter2 != null) {
                postPhotoAdapter2.setData(mediaList);
            }
            PostPhotoAdapter postPhotoAdapter3 = this.adapter;
            if (postPhotoAdapter3 != null) {
                postPhotoAdapter3.setOnItemPreviewPhotoClickListener(new Function1<Integer, Unit>() { // from class: com.tmall.common.community.FindPartnerView.addPostPhotoView.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i) {
                        ArrayList<LocalMedia> localMediaList = FindPartnerView.this.getLocalMediaList(mediaList);
                        PostInfo postInfo = FindPartnerView.this.data;
                        if (postInfo != null) {
                            FindPartnerView findPartnerView = FindPartnerView.this;
                            ICommunityProvider provider = findPartnerView.getProvider();
                            if (provider != null) {
                                Context context = findPartnerView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                provider.previewPic(context, i, localMediaList, postInfo);
                            }
                        }
                    }
                });
            }
        }
    }

    public final ArrayList<LocalMedia> getLocalMediaList(List<PostInfo.MediaInfo> mediaList) {
        String imgUrl;
        String strRemoveQueryParameters;
        String strRemoveQueryParameters2;
        String vidUrl;
        ArrayList<LocalMedia> arrayList = new ArrayList<>();
        int i = 0;
        for (Object obj : mediaList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PostInfo.MediaInfo mediaInfo = (PostInfo.MediaInfo) obj;
            if (mediaInfo != null && mediaInfo.getType() != null && (imgUrl = mediaInfo.getImgUrl()) != null && !StringsKt__StringsJVMKt.isBlank(imgUrl)) {
                String type = mediaInfo.getType();
                CommunitySourceType communitySourceType = CommunitySourceType.VID;
                if (!Intrinsics.areEqual(type, communitySourceType.getType()) || ((vidUrl = mediaInfo.getVidUrl()) != null && !StringsKt__StringsJVMKt.isBlank(vidUrl))) {
                    LocalMedia localMedia = new LocalMedia();
                    String str = "";
                    if (Intrinsics.areEqual(mediaInfo.getType(), communitySourceType.getType())) {
                        strRemoveQueryParameters = mediaInfo.getVidUrl();
                    } else {
                        PostImageUrlUtils.Companion companion = PostImageUrlUtils.INSTANCE;
                        String imgUrl2 = mediaInfo.getImgUrl();
                        if (imgUrl2 == null) {
                            imgUrl2 = "";
                        }
                        strRemoveQueryParameters = companion.removeQueryParameters(imgUrl2);
                    }
                    localMedia.setPath(strRemoveQueryParameters);
                    localMedia.position = i;
                    String resizeImgUrl = mediaInfo.getResizeImgUrl();
                    if (resizeImgUrl != null && (strRemoveQueryParameters2 = PostImageUrlUtils.INSTANCE.removeQueryParameters(resizeImgUrl)) != null) {
                        str = strRemoveQueryParameters2;
                    }
                    localMedia.setCustomData(str);
                    String type2 = mediaInfo.getType();
                    String str2 = "image/jpeg";
                    if (!Intrinsics.areEqual(type2, CommunitySourceType.IMG.getType()) && Intrinsics.areEqual(type2, communitySourceType.getType())) {
                        str2 = "video/mp4";
                    }
                    localMedia.setMimeType(str2);
                    arrayList.add(localMedia);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    public final void initRecyclerView() {
        this.adapter = new PostPhotoAdapter();
        RecyclerView recyclerView = this.rvPhoto;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPhoto");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.adapter);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.common.community.FindPartnerView$initRecyclerView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                outRect.left = this.this$0.margin2;
                outRect.right = this.this$0.margin2;
                outRect.bottom = this.this$0.margin4;
            }
        });
        recyclerView.setNestedScrollingEnabled(false);
    }

    public final void updateRecyclerView(int itemCount) {
        int i = 1;
        if (itemCount != 1) {
            i = 2;
            if (itemCount != 2 && (itemCount == 3 || itemCount != 4)) {
                i = 3;
            }
        }
        this.spanCount = i;
        RecyclerView recyclerView = this.rvPhoto;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPhoto");
            recyclerView = null;
        }
        final Context context = recyclerView.getContext();
        final int i2 = this.spanCount;
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2) { // from class: com.tmall.common.community.FindPartnerView$updateRecyclerView$1$gridLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
    }

    public final void likePost(PostInfo data) {
        ImageView imageView;
        Function2<? super String, ? super Boolean, Unit> function2;
        PostInfo.ResourceInfo likeTxtColor;
        PostInfo.ResourceInfo spLikeImg;
        Function2<? super String, ? super Boolean, Unit> function22;
        PAGView pAGView = this.pagLike;
        TextView textView = null;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView = null;
        }
        if (pAGView.isPlaying()) {
            return;
        }
        String strIsPraise = data.isPraise();
        if (strIsPraise != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise), Boolean.TRUE)) {
            PAGView pAGView2 = this.pagLike;
            if (pAGView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                pAGView2 = null;
            }
            ViewExtensionsKt.gone(pAGView2);
            ImageView imageView2 = this.ivLike;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                imageView2 = null;
            }
            ViewExtensionsKt.visible(imageView2);
            String strHandlePraiseCount = handlePraiseCount(data.getPraiseCount(), false);
            TextView textView2 = this.tvLike;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLike");
                textView2 = null;
            }
            if (Intrinsics.areEqual(strHandlePraiseCount, "0")) {
                strHandlePraiseCount = Resource.getString(com.tmall.campus.p1499ui.R$string.post_like);
            }
            textView2.setText(strHandlePraiseCount);
            ImageView imageView3 = this.ivLike;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                imageView3 = null;
            }
            imageView3.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_like);
            TextView textView3 = this.tvLike;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLike");
            } else {
                textView = textView3;
            }
            textView.setTextColor(Resource.INSTANCE.getColor(R$color.color_666666));
            String id = data.getId();
            if (id != null && (function22 = this.onLikePostListener) != null) {
                function22.mo86887invoke(id, Boolean.FALSE);
            }
            data.setShowFlowerGuideByLike(false);
            processFlowerGuide();
            return;
        }
        VibratorUtil.INSTANCE.thumbUpVibration();
        PostInfo.ThemeInfo themeInfo = data.getThemeInfo();
        String url = (themeInfo == null || (spLikeImg = themeInfo.getSpLikeImg()) == null) ? null : spLikeImg.getUrl();
        PostInfo.ThemeInfo themeInfo2 = data.getThemeInfo();
        String hex = (themeInfo2 == null || (likeTxtColor = themeInfo2.getLikeTxtColor()) == null) ? null : likeTxtColor.getHex();
        if (url != null && !StringsKt__StringsJVMKt.isBlank(url)) {
            FileUtils fileUtils = FileUtils.INSTANCE;
            String community_resource_path = CommunityResManager.INSTANCE.getCOMMUNITY_RESOURCE_PATH();
            String strMd5 = MD5Util.md5(url);
            Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
            File fileFindFile = fileUtils.findFile(community_resource_path, strMd5);
            if (fileFindFile != null) {
                PAGView pAGView3 = this.pagLike;
                if (pAGView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                    pAGView3 = null;
                }
                ViewExtensionsKt.gone(pAGView3);
                ImageView imageView4 = this.ivLike;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                    imageView4 = null;
                }
                ViewExtensionsKt.visible(imageView4);
                ImageView imageView5 = this.ivLike;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                    imageView = null;
                } else {
                    imageView = imageView5;
                }
                ImageViewExtensionsKt.load(imageView, fileFindFile, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                String id2 = data.getId();
                if (id2 != null && (function2 = this.onLikePostListener) != null) {
                    function2.mo86887invoke(id2, Boolean.TRUE);
                }
            } else {
                playLikePag(data);
            }
        } else {
            playLikePag(data);
        }
        if (hex != null && !StringsKt__StringsJVMKt.isBlank(hex)) {
            TextView textView4 = this.tvLike;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLike");
                textView4 = null;
            }
            textView4.setTextColor(Resource.safeParseColor$default(Resource.INSTANCE, hex, 0, 2, null));
        } else {
            TextView textView5 = this.tvLike;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLike");
                textView5 = null;
            }
            textView5.setTextColor(Resource.INSTANCE.getColor(R$color.color_FF485E));
        }
        String strHandlePraiseCount2 = handlePraiseCount(data.getPraiseCount(), true);
        TextView textView6 = this.tvLike;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLike");
        } else {
            textView = textView6;
        }
        if (Intrinsics.areEqual(strHandlePraiseCount2, "0")) {
            strHandlePraiseCount2 = Resource.getString(com.tmall.campus.p1499ui.R$string.post_like);
        }
        textView.setText(strHandlePraiseCount2);
        data.setShowFlowerGuideByLike(true);
        processFlowerGuide();
        showFullScreenPraise(data);
    }

    public final void playLikePag(final PostInfo data) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ImageView imageView = this.ivLike;
        PAGView pAGView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
            imageView = null;
        }
        ViewExtensionsKt.invisible(imageView);
        PAGView pAGView2 = this.pagLike;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView2 = null;
        }
        ViewExtensionsKt.visible(pAGView2);
        ImageView imageView2 = this.ivLike;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
            imageView2 = null;
        }
        imageView2.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_liked);
        PAGView pAGView3 = this.pagLike;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView3 = null;
        }
        pAGView3.addListener(new PAGView.PAGViewListener() { // from class: com.tmall.common.community.FindPartnerView.playLikePag.1
            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationCancel(@Nullable PAGView pagView) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationRepeat(@Nullable PAGView pagView) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationStart(@Nullable PAGView pagView) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationUpdate(@Nullable PAGView pagView) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationEnd(@Nullable PAGView pagView) {
                Function2<String, Boolean, Unit> onLikePostListener;
                if (booleanRef.element) {
                    return;
                }
                String id = data.getId();
                if (id != null && (onLikePostListener = this.getOnLikePostListener()) != null) {
                    onLikePostListener.mo86887invoke(id, Boolean.TRUE);
                }
                PAGView pAGView4 = this.pagLike;
                if (pAGView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                    pAGView4 = null;
                }
                pAGView4.removeListener(this);
                booleanRef.element = true;
            }
        });
        PAGView pAGView4 = this.pagLike;
        if (pAGView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView4 = null;
        }
        pAGView4.setPath("assets://pag/small_post_like.pag");
        PAGView pAGView5 = this.pagLike;
        if (pAGView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView5 = null;
        }
        pAGView5.setRepeatCount(1);
        PAGView pAGView6 = this.pagLike;
        if (pAGView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
        } else {
            pAGView = pAGView6;
        }
        PAGViewExtensionsKt.safePlay(pAGView);
    }

    public final String handlePraiseCount(String count, boolean plus) {
        Long longOrNull;
        long jLongValue = 0;
        if (count != null && !StringsKt__StringsJVMKt.isBlank(count) && !Intrinsics.areEqual(count, "0") && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(count)) != null) {
            jLongValue = longOrNull.longValue();
        }
        if (plus) {
            return String.valueOf(jLongValue + 1);
        }
        if (jLongValue <= 1) {
            return Resource.getString(com.tmall.campus.p1499ui.R$string.post_like);
        }
        return String.valueOf(jLongValue - 1);
    }

    public final void doChat(PostInfo data) {
        String str = this.pageName;
        if (str != null) {
            Logger.INSTANCE.viewClick(str, BlockEnum.COMMUNITY_ITEM_CHAT.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, data));
        }
        Function1<? super PostInfo, Unit> function1 = this.onChatListener;
        if (function1 != null) {
            function1.invoke(data);
        }
    }

    public final void processFlowerGuide() {
        PostInfo postInfo;
        PostInfo postInfo2;
        String strIsOneself;
        if (this.isPaidGoodsPost) {
            return;
        }
        PostInfo postInfo3 = this.data;
        View view = null;
        if (((postInfo3 != null && postInfo3.getShowFlowerGuideByHuhu()) || ((postInfo = this.data) != null && postInfo.getShowFlowerGuideByLike())) && (postInfo2 = this.data) != null && (strIsOneself = postInfo2.isOneself()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.FALSE)) {
            View view2 = this.llFlowerGuide;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llFlowerGuide");
            } else {
                view = view2;
            }
            ViewExtensionsKt.visible(view);
            return;
        }
        View view3 = this.llFlowerGuide;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llFlowerGuide");
        } else {
            view = view3;
        }
        ViewExtensionsKt.gone(view);
    }

    public final void updateTextViewGradient() {
        TextView textView = this.tvAiContent;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAiContent");
            textView = null;
        }
        Resource resource = Resource.INSTANCE;
        applyGradient(textView, new int[]{resource.getColor(R$color.ct_post_ai_start), resource.getColor(R$color.ct_post_ai_center), resource.getColor(R$color.ct_post_ai_end)}, new float[]{0.0f, 0.5f, 1.0f});
        TextView textView3 = this.tvAiRealContent;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAiRealContent");
        } else {
            textView2 = textView3;
        }
        applyGradient(textView2, new int[]{resource.getColor(R$color.ct_ai_real_start), resource.getColor(R$color.ct_ai_real_end)}, new float[]{0.0f, 1.0f});
    }

    public final void applyGradient(TextView textView, int[] colors, float[] positions) {
        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getPaint().measureText(textView.getText().toString()), textView.getTextSize(), colors, positions, Shader.TileMode.CLAMP));
        textView.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void showFullScreenPraise(PostInfo data) {
        String matchedTopicId;
        boolean z;
        String path;
        PostInfo.ResourceInfo bigSpLikeImg;
        String url;
        PostInfo.ThemeInfo themeInfo = data.getThemeInfo();
        if (themeInfo == null || (matchedTopicId = themeInfo.getMatchedTopicId()) == null) {
            return;
        }
        CommunityFirstLikeUtil communityFirstLikeUtil = CommunityFirstLikeUtil.INSTANCE;
        if (communityFirstLikeUtil.canShowSpecialLike(matchedTopicId)) {
            PostInfo.ThemeInfo themeInfo2 = data.getThemeInfo();
            if (themeInfo2 != null && (bigSpLikeImg = themeInfo2.getBigSpLikeImg()) != null && (url = bigSpLikeImg.getUrl()) != null) {
                FileUtils fileUtils = FileUtils.INSTANCE;
                String community_resource_path = CommunityResManager.INSTANCE.getCOMMUNITY_RESOURCE_PATH();
                String strMd5 = MD5Util.md5(url);
                Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
                File fileFindFile = fileUtils.findFile(community_resource_path, strMd5);
                path = fileFindFile != null ? fileFindFile.getPath() : null;
                if (path != null) {
                    z = true;
                }
            } else {
                z = false;
                path = "assets://pag/big_post_like.pag";
            }
            FragmentManager fragmentManager = this.supportFragmentManager;
            if (fragmentManager != null) {
                PAGAnimationDialog.INSTANCE.newInstance(path, z).show(fragmentManager);
                communityFirstLikeUtil.recordLike(matchedTopicId);
            }
        }
    }

    public final boolean isSingleVideo() {
        PostInfo postInfo;
        List<PostInfo.MediaInfo> mediaList;
        PostInfo postInfo2;
        List<PostInfo.MediaInfo> mediaList2;
        PostInfo.MediaInfo mediaInfo;
        IUserCenter userCenter = getUserCenter();
        if (((userCenter == null || !userCenter.getLastMobileNetSwitch()) && NetworkUtils.INSTANCE.isMobileConnected()) || (postInfo = this.data) == null || (mediaList = postInfo.getMediaList()) == null || mediaList.size() != 1 || (postInfo2 = this.data) == null || (mediaList2 = postInfo2.getMediaList()) == null || (mediaInfo = (PostInfo.MediaInfo) CollectionsKt___CollectionsKt.firstOrNull((List) mediaList2)) == null) {
            return false;
        }
        return Intrinsics.areEqual(mediaInfo.getType(), CommunitySourceType.VID.getType());
    }

    public final float getVideoVisibilityRatio() {
        PostPhotoAdapter postPhotoAdapter;
        if (!isSingleVideo() || (postPhotoAdapter = this.adapter) == null) {
            return 0.0f;
        }
        RecyclerView recyclerView = this.rvPhoto;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPhoto");
            recyclerView = null;
        }
        return postPhotoAdapter.getVideoPlayerVisibleRatioAtPosition(0, recyclerView);
    }

    @Nullable
    public final Rect getVideoComponentRect() {
        PostPhotoAdapter postPhotoAdapter;
        RecyclerView recyclerView = null;
        if (!isSingleVideo() || (postPhotoAdapter = this.adapter) == null) {
            return null;
        }
        RecyclerView recyclerView2 = this.rvPhoto;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPhoto");
        } else {
            recyclerView = recyclerView2;
        }
        return postPhotoAdapter.getVideoPlayerRectAtPosition(0, recyclerView);
    }

    public final void playVideo() {
        PostPhotoAdapter postPhotoAdapter;
        if (isSingleVideo() && (postPhotoAdapter = this.adapter) != null) {
            RecyclerView recyclerView = this.rvPhoto;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvPhoto");
                recyclerView = null;
            }
            postPhotoAdapter.playVideoAtPosition(0, recyclerView);
        }
    }

    public final void pauseVideo() {
        PostPhotoAdapter postPhotoAdapter;
        if (isSingleVideo() && (postPhotoAdapter = this.adapter) != null) {
            RecyclerView recyclerView = this.rvPhoto;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvPhoto");
                recyclerView = null;
            }
            postPhotoAdapter.pauseVideoAtPosition(0, recyclerView);
        }
    }

    public final void releaseVideo() {
        PostPhotoAdapter postPhotoAdapter;
        if (isSingleVideo() && (postPhotoAdapter = this.adapter) != null) {
            RecyclerView recyclerView = this.rvPhoto;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvPhoto");
                recyclerView = null;
            }
            postPhotoAdapter.releaseVideoAtPosition(0, recyclerView);
        }
    }
}
