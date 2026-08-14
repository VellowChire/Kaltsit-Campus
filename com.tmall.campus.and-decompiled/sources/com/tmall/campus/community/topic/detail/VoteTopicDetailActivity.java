package com.tmall.campus.community.topic.detail;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.google.android.material.appbar.AppBarLayout;
import com.p1574uc.crashsdk.export.LogType;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.LoadingExtensionsKt;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.community.bean.VoteResult;
import com.tmall.campus.community.community.widget.SpTopicTabLayout;
import com.tmall.campus.community.post.bean.PublishProcess;
import com.tmall.campus.community.post.bean.PublishResultEvent;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.community.post.config.ConfigInfo;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.community.topic.adapter.VoteTopicDetailFragmentAdapter;
import com.tmall.campus.community.topic.bean.HotTopic;
import com.tmall.campus.community.topic.bean.PurchaseTicketResult;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.community.topic.bean.VoteResultEvent;
import com.tmall.campus.community.topic.detail.VotePostDialog;
import com.tmall.campus.community.topic.detail.VoteTopicDetailActivity;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.widget.BottomOperatingView;
import com.tmall.campus.p1499ui.widget.PostRefreshHeader;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteTopicDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/votetopic/detail")
@Metadata(m86442d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ©\u00012\u00020\u0001:\u0002©\u0001B\b¢\u0006\u0005\b¨\u0001\u0010\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0007J\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u0007J\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0007J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0007J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0007J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0007J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0007J\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\rJ\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00052\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u0010\u001eJ\u0019\u00101\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0002H\u0002¢\u0006\u0004\b4\u0010\u001eJ\u0017\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00052\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b9\u00108J\u0017\u0010:\u001a\u00020\u00052\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b:\u00108J\u0017\u0010;\u001a\u00020\u00052\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b;\u00108J+\u0010>\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%2\b\u0010<\u001a\u0004\u0018\u00010\u000b2\b\u0010=\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010C\u001a\u00020\u00052\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\u000bH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010\u0007J\u000f\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bF\u0010\u0007J\u000f\u0010G\u001a\u00020\u0005H\u0002¢\u0006\u0004\bG\u0010\u0007R\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010MR\u0016\u0010_\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010ZR\u0016\u0010a\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010l\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010ZR\u0016\u0010m\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010ZR\u0016\u0010n\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010bR\u0016\u0010o\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010bR\u0016\u0010p\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010bR\u0016\u0010q\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010MR\u0016\u0010r\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010MR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010uR\u0016\u0010w\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010bR\u0016\u0010x\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010bR\u0016\u0010y\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010MR\u0016\u0010z\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010]R\u0016\u0010{\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010]R\u0016\u0010|\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010bR\u0016\u0010}\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010bR\u0016\u0010~\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010MR\u0016\u0010\u007f\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u007f\u0010]R\u0018\u0010\u0080\u0001\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010bR\u0018\u0010\u0081\u0001\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010bR\u0018\u0010\u0082\u0001\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010MR\u0018\u0010\u0083\u0001\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010]R\u0018\u0010\u0084\u0001\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010bR\u0018\u0010\u0085\u0001\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010bR\u0018\u0010\u0086\u0001\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010MR\u0018\u0010\u0087\u0001\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010]R\u001a\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R!\u0010\u0090\u0001\u001a\u00030\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R!\u0010\u0095\u0001\u001a\u00030\u0091\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u008d\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R#\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0096\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u008d\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001b\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009c\u0001R\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009c\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u009c\u0001R\u001c\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¤\u0001R\u0017\u00103\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010¦\u0001R\u0019\u0010§\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¦\u0001¨\u0006ª\u0001"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VoteTopicDetailActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "", "getLayoutId", "()I", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "initView", "startWork", "finishRefresh", "", "getTrackPageName", "()Ljava/lang/String;", "", "force", "refresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initRefreshLayout", "isDark", "setStatusBar", "(Z)V", "initViewPager", "resetAppBarLayoutScrollState", "initListener", "stageIndex", "canSwitchToStage", "(I)Z", TypedValues.CycleType.S_WAVE_OFFSET, "updateTitleBarAlpha", "(I)V", "registerPageDataChange", "getOwnerKey", "Lcom/tmall/campus/ui/bean/PostInfo;", "postInfo", "showVotePostDialog", "(Lcom/tmall/campus/ui/bean/PostInfo;)V", "Lcom/tmall/campus/community/post/bean/TopicResourceCode;", "data", "updateUI", "(Lcom/tmall/campus/community/post/bean/TopicResourceCode;)V", "", "Lcom/tmall/campus/community/post/bean/TopicResourceCode$ActStage;", "stageList", "initStageHeader", "(Ljava/util/List;)V", "index", "changeSelectHeader", TLogEventConst.PARAM_UPLOAD_STAGE, "updateStageContent", "(Lcom/tmall/campus/community/post/bean/TopicResourceCode$ActStage;)V", "bgColor", "setBgColor", "Lcom/tmall/campus/community/topic/bean/HotTopic;", "topicInfo", "setImageResource", "(Lcom/tmall/campus/community/topic/bean/HotTopic;)V", "setTopicTitleColor", "setTopicDesColor", "setTopicGatherColor", "backgroundPic", "backgroundPicJumpUrl", "setBackground", "(Lcom/tmall/campus/community/post/bean/TopicResourceCode;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, ContentProviderManager.PROVIDER_URI, "navigate", "(Landroid/content/Context;Ljava/lang/String;)V", "registerPublishResultListener", "initBottomOperatingView", "registerUserLoginEvent", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "Landroid/widget/ImageView;", "ivBg", "Landroid/widget/ImageView;", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "getAppBarLayout", "()Lcom/google/android/material/appbar/AppBarLayout;", "setAppBarLayout", "(Lcom/google/android/material/appbar/AppBarLayout;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clTopic", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/LinearLayout;", "llHeader", "Landroid/widget/LinearLayout;", "ivTopicBack", "clMask", "Landroid/widget/TextView;", "tvTopicTitle", "Landroid/widget/TextView;", "Lcom/tmall/campus/community/community/widget/SpTopicTabLayout;", "tabLayout", "Lcom/tmall/campus/community/community/widget/SpTopicTabLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "coordinatorLayout", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Lcom/tmall/campus/ui/widget/BottomOperatingView;", "bottomOperatingView", "Lcom/tmall/campus/ui/widget/BottomOperatingView;", "clTopicTitle", "clTopicGather", "tvTitle", "tvTopicGather", "tvTopicContent", "ivWellLabel", "ivEye", "Landroid/view/View;", "tvRules", "Landroid/view/View;", "ivSearch", "tvJoin", "tvJoinText", "ivTopicPic", "llTimeline", "llStage1", "tvStage1Name", "tvStage1Time", "ivStage1Arrow", "llStage2", "tvStage2Name", "tvStage2Time", "ivStage2Arrow", "llStage3", "tvStage3Name", "tvStage3Time", "ivStage3Arrow", "llJoinContest", "Lcom/tmall/campus/community/topic/adapter/VoteTopicDetailFragmentAdapter;", "fragmentAdapter", "Lcom/tmall/campus/community/topic/adapter/VoteTopicDetailFragmentAdapter;", "Lcom/tmall/campus/community/topic/detail/VotePostViewModel;", "shareViewModel$delegate", "Lkotlin/Lazy;", "getShareViewModel", "()Lcom/tmall/campus/community/topic/detail/VotePostViewModel;", "shareViewModel", "Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "viewModel", "Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator", "topicId", "Ljava/lang/String;", "postId", "firstPostId", "hotTopic", "Lcom/tmall/campus/community/topic/bean/HotTopic;", "lastBgUrl", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "searchArg", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "rankArg", "I", "upOffset", "<init>", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nVoteTopicDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoteTopicDetailActivity.kt\ncom/tmall/campus/community/topic/detail/VoteTopicDetailActivity\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,794:1\n441#2:795\n441#2:811\n350#3,7:796\n1855#3,2:803\n1864#3,2:805\n1866#3:808\n1864#3,2:809\n1866#3:812\n1#4:807\n29#5:813\n*S KotlinDebug\n*F\n+ 1 VoteTopicDetailActivity.kt\ncom/tmall/campus/community/topic/detail/VoteTopicDetailActivity\n*L\n437#1:795\n548#1:811\n473#1:796,7\n508#1:803,2\n513#1:805,2\n513#1:808\n539#1:809,2\n539#1:812\n739#1:813\n*E\n"})
public final class VoteTopicDetailActivity extends BaseActivity {
    public AppBarLayout appBarLayout;
    public BottomOperatingView bottomOperatingView;
    public ConstraintLayout clMask;
    public ConstraintLayout clTopic;
    public ConstraintLayout clTopicGather;
    public ConstraintLayout clTopicTitle;
    public CoordinatorLayout coordinatorLayout;

    @Nullable
    public String firstPostId;
    public VoteTopicDetailFragmentAdapter fragmentAdapter;

    @Nullable
    public HotTopic hotTopic;
    public ImageView ivBg;
    public ImageView ivEye;
    public View ivSearch;
    public ImageView ivStage1Arrow;
    public ImageView ivStage2Arrow;
    public ImageView ivStage3Arrow;
    public ImageView ivTopicBack;
    public ImageView ivTopicPic;
    public ImageView ivWellLabel;

    @Nullable
    public String lastBgUrl;
    public LinearLayout llHeader;
    public LinearLayout llJoinContest;
    public LinearLayout llStage1;
    public LinearLayout llStage2;
    public LinearLayout llStage3;
    public LinearLayout llTimeline;

    @Nullable
    public String postId;

    @Nullable
    public VotePostArgument rankArg;
    public SmartRefreshLayout refreshLayout;

    @Nullable
    public VotePostArgument searchArg;
    public SpTopicTabLayout tabLayout;

    @Nullable
    public String topicId;
    public TextView tvJoin;
    public TextView tvJoinText;
    public View tvRules;
    public TextView tvStage1Name;
    public TextView tvStage1Time;
    public TextView tvStage2Name;
    public TextView tvStage2Time;
    public TextView tvStage3Name;
    public TextView tvStage3Time;
    public TextView tvTitle;
    public TextView tvTopicContent;
    public TextView tvTopicGather;
    public TextView tvTopicTitle;
    public ViewPager2 viewPager;

    /* JADX INFO: renamed from: shareViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy shareViewModel = LazyKt__LazyJVMKt.lazy(new Function0<VotePostViewModel>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$shareViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VotePostViewModel invoke() {
            return (VotePostViewModel) new ViewModelProvider(this.this$0).get(VotePostViewModel.class);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<TopicDetailViewModel>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TopicDetailViewModel invoke() {
            return (TopicDetailViewModel) new ViewModelProvider(this.this$0).get(TopicDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });
    public int bgColor = VotePostUtils.INSTANCE.getDefaultColor();
    public int upOffset = (int) Resource.getDimens(R$dimen.dp_93);

    /* JADX INFO: compiled from: VoteTopicDetailActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PublishProcess.values().length];
            try {
                iArr[PublishProcess.PUBLISH_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final AppBarLayout getAppBarLayout() {
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout != null) {
            return appBarLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
        return null;
    }

    public final void setAppBarLayout(@NotNull AppBarLayout appBarLayout) {
        Intrinsics.checkNotNullParameter(appBarLayout, "<set-?>");
        this.appBarLayout = appBarLayout;
    }

    public final VotePostViewModel getShareViewModel() {
        return (VotePostViewModel) this.shareViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TopicDetailViewModel getViewModel() {
        return (TopicDetailViewModel) this.viewModel.getValue();
    }

    private final INavigator getNavigator() {
        return (INavigator) this.navigator.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_vote_topic_detail;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        this.topicId = getIntent().getStringExtra("topicId");
        this.postId = getIntent().getStringExtra("postId");
        this.firstPostId = getIntent().getStringExtra("firstPostId");
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        View viewFindViewById = findViewById(R$id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.refreshLayout = (SmartRefreshLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivBg = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.viewPager = (ViewPager2) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.appbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        setAppBarLayout((AppBarLayout) viewFindViewById4);
        View viewFindViewById5 = findViewById(R$id.cl_topic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clTopic = (ConstraintLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.ll_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.llHeader = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.iv_topic_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivTopicBack = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.cl_mask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.clMask = (ConstraintLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.tv_topic_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvTopicTitle = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.tab_location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.tabLayout = (SpTopicTabLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.coordinator_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.coordinatorLayout = (CoordinatorLayout) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.operating_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.bottomOperatingView = (BottomOperatingView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.cl_topic_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.clTopicTitle = (ConstraintLayout) viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.cl_topic_gather);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.clTopicGather = (ConstraintLayout) viewFindViewById14;
        View viewFindViewById15 = findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R$id.tv_topic_gather);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.tvTopicGather = (TextView) viewFindViewById16;
        View viewFindViewById17 = findViewById(R$id.tv_topic_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.tvTopicContent = (TextView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R$id.iv_well_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.ivWellLabel = (ImageView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R$id.iv_eye);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.ivEye = (ImageView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R$id.tv_rules);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.tvRules = viewFindViewById20;
        View viewFindViewById21 = findViewById(R$id.iv_search);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.ivSearch = viewFindViewById21;
        View viewFindViewById22 = findViewById(R$id.tv_join);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.tvJoin = (TextView) viewFindViewById22;
        View viewFindViewById23 = findViewById(R$id.tv_join_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.tvJoinText = (TextView) viewFindViewById23;
        View viewFindViewById24 = findViewById(R$id.iv_topic_pic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.ivTopicPic = (ImageView) viewFindViewById24;
        View viewFindViewById25 = findViewById(R$id.ll_timeline);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.llTimeline = (LinearLayout) viewFindViewById25;
        View viewFindViewById26 = findViewById(R$id.ll_stage1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.llStage1 = (LinearLayout) viewFindViewById26;
        View viewFindViewById27 = findViewById(R$id.tv_stage1_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.tvStage1Name = (TextView) viewFindViewById27;
        View viewFindViewById28 = findViewById(R$id.tv_stage1_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.tvStage1Time = (TextView) viewFindViewById28;
        View viewFindViewById29 = findViewById(R$id.iv_stage1_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
        this.ivStage1Arrow = (ImageView) viewFindViewById29;
        View viewFindViewById30 = findViewById(R$id.ll_stage2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
        this.llStage2 = (LinearLayout) viewFindViewById30;
        View viewFindViewById31 = findViewById(R$id.tv_stage2_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
        this.tvStage2Name = (TextView) viewFindViewById31;
        View viewFindViewById32 = findViewById(R$id.tv_stage2_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById32, "findViewById(...)");
        this.tvStage2Time = (TextView) viewFindViewById32;
        View viewFindViewById33 = findViewById(R$id.iv_stage2_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById33, "findViewById(...)");
        this.ivStage2Arrow = (ImageView) viewFindViewById33;
        View viewFindViewById34 = findViewById(R$id.ll_stage3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById34, "findViewById(...)");
        this.llStage3 = (LinearLayout) viewFindViewById34;
        View viewFindViewById35 = findViewById(R$id.tv_stage3_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById35, "findViewById(...)");
        this.tvStage3Name = (TextView) viewFindViewById35;
        View viewFindViewById36 = findViewById(R$id.tv_stage3_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById36, "findViewById(...)");
        this.tvStage3Time = (TextView) viewFindViewById36;
        View viewFindViewById37 = findViewById(R$id.iv_stage3_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById37, "findViewById(...)");
        this.ivStage3Arrow = (ImageView) viewFindViewById37;
        View viewFindViewById38 = findViewById(R$id.ll_join_contest);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById38, "findViewById(...)");
        this.llJoinContest = (LinearLayout) viewFindViewById38;
        setStatusBar(true);
        initRefreshLayout();
        initListener();
        initBottomOperatingView();
        registerPublishResultListener();
        registerPageDataChange();
        registerUserLoginEvent();
    }

    private final void initRefreshLayout() {
        PostRefreshHeader postRefreshHeader = new PostRefreshHeader(this);
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        SmartRefreshLayout smartRefreshLayout2 = null;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout = null;
        }
        smartRefreshLayout.setRefreshHeader(postRefreshHeader);
        SmartRefreshLayout smartRefreshLayout3 = this.refreshLayout;
        if (smartRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout3 = null;
        }
        smartRefreshLayout3.setEnableLoadMore(false);
        SmartRefreshLayout smartRefreshLayout4 = this.refreshLayout;
        if (smartRefreshLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        } else {
            smartRefreshLayout2 = smartRefreshLayout4;
        }
        smartRefreshLayout2.setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$$ExternalSyntheticLambda6
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                VoteTopicDetailActivity.initRefreshLayout$lambda$0(this.f$0, refreshLayout);
            }
        });
    }

    public static final void initRefreshLayout$lambda$0(VoteTopicDetailActivity this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new VoteTopicDetailActivity$initRefreshLayout$1$1(this$0, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$startWork$1 */
    /* JADX INFO: compiled from: VoteTopicDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$startWork$1", m86453f = "VoteTopicDetailActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219871(Continuation<? super C219871> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VoteTopicDetailActivity.this.new C219871(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoadingExtensionsKt.showCommunityLoading$default(VoteTopicDetailActivity.this, null, 1, null);
                VoteTopicDetailActivity voteTopicDetailActivity = VoteTopicDetailActivity.this;
                this.label = 1;
                if (voteTopicDetailActivity.refresh(false, this) == coroutine_suspended) {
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
    public void startWork() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C219871(null), 2, (Object) null);
    }

    private final void setStatusBar(boolean isDark) {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, isDark);
    }

    private final void initViewPager() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        this.fragmentAdapter = new VoteTopicDetailFragmentAdapter(supportFragmentManager, lifecycle, this.topicId);
        ViewPager2 viewPager2 = this.viewPager;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        VoteTopicDetailFragmentAdapter voteTopicDetailFragmentAdapter = this.fragmentAdapter;
        if (voteTopicDetailFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            voteTopicDetailFragmentAdapter = null;
        }
        viewPager2.setAdapter(voteTopicDetailFragmentAdapter);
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
        ViewPager2 viewPager25 = this.viewPager;
        if (viewPager25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager22 = viewPager25;
        }
        viewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.initViewPager.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                VoteTopicDetailActivity.this.resetAppBarLayoutScrollState();
            }
        });
    }

    public final void resetAppBarLayoutScrollState() {
        getAppBarLayout().stopNestedScroll();
        ViewGroup.LayoutParams layoutParams = getAppBarLayout().getLayoutParams();
        CoordinatorLayout coordinatorLayout = null;
        CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
        CoordinatorLayout.Behavior behavior = layoutParams2 != null ? layoutParams2.getBehavior() : null;
        if (behavior instanceof AppBarLayout.Behavior) {
            AppBarLayout.Behavior behavior2 = (AppBarLayout.Behavior) behavior;
            CoordinatorLayout coordinatorLayout2 = this.coordinatorLayout;
            if (coordinatorLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
            } else {
                coordinatorLayout = coordinatorLayout2;
            }
            behavior2.onStopNestedScroll(coordinatorLayout, getAppBarLayout(), (View) getAppBarLayout(), 0);
        }
    }

    private final void initListener() {
        getAppBarLayout().addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$$ExternalSyntheticLambda7
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                VoteTopicDetailActivity.initListener$lambda$1(this.f$0, appBarLayout, i);
            }
        });
        ImageView imageView = this.ivTopicBack;
        LinearLayout linearLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTopicBack");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.initListener.2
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
                VoteTopicDetailActivity.this.finish();
            }
        });
        ConstraintLayout constraintLayout = this.clMask;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMask");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.initListener.3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        });
        View view = this.tvRules;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRules");
            view = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.initListener.4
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
                TopicResourceCode data;
                HotTopic topic;
                String actRulePageLink;
                VoteTopicDetailActivity voteTopicDetailActivity = VoteTopicDetailActivity.this;
                BaseResponse<TopicResourceCode> value = voteTopicDetailActivity.getViewModel().getTopicDetailInfo().getValue();
                if (value == null || (data = value.getData()) == null || (topic = data.getTopic()) == null || (actRulePageLink = topic.getActRulePageLink()) == null) {
                    return;
                }
                RouterExtensionsKt.openWebViewUrl((Activity) voteTopicDetailActivity, actRulePageLink);
            }
        });
        View view2 = this.ivSearch;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSearch");
            view2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view2, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.initListener.5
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
                VotePostArgument votePostArgument = VoteTopicDetailActivity.this.searchArg;
                if (votePostArgument != null) {
                    ((Request) DRouter.build("/post/search").putExtra("arg_post_params", votePostArgument)).start(VoteTopicDetailActivity.this);
                }
            }
        });
        TextView textView = this.tvJoin;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.initListener.6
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
                HotTopic hotTopic = VoteTopicDetailActivity.this.hotTopic;
                PostUtils.INSTANCE.openPostPage(VoteTopicDetailActivity.this, new PublishConfig.Builder().setTopicList(hotTopic != null ? CollectionsKt__CollectionsJVMKt.listOf(new ConfigInfo.TopicInfo(hotTopic.getTopicId(), hotTopic.getTopicName(), Boolean.TRUE)) : null).setBackToMainPage(false).build());
            }
        });
        LinearLayout linearLayout2 = this.llStage1;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStage1");
            linearLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout2, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.initListener.7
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
                Integer value = VoteTopicDetailActivity.this.getViewModel().getCurStageIndex().getValue();
                if ((value != null && value.intValue() == 0) || !VoteTopicDetailActivity.this.canSwitchToStage(0)) {
                    return;
                }
                VoteTopicDetailActivity.this.getViewModel().getCurStageIndex().setValue(0);
            }
        });
        LinearLayout linearLayout3 = this.llStage2;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStage2");
            linearLayout3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout3, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.initListener.8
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
                Integer value = VoteTopicDetailActivity.this.getViewModel().getCurStageIndex().getValue();
                if ((value != null && value.intValue() == 1) || !VoteTopicDetailActivity.this.canSwitchToStage(1)) {
                    return;
                }
                VoteTopicDetailActivity.this.getViewModel().getCurStageIndex().setValue(1);
            }
        });
        LinearLayout linearLayout4 = this.llStage3;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStage3");
        } else {
            linearLayout = linearLayout4;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.initListener.9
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
                Integer value = VoteTopicDetailActivity.this.getViewModel().getCurStageIndex().getValue();
                if ((value != null && value.intValue() == 2) || !VoteTopicDetailActivity.this.canSwitchToStage(2)) {
                    return;
                }
                VoteTopicDetailActivity.this.getViewModel().getCurStageIndex().setValue(2);
            }
        });
    }

    public static final void initListener$lambda$1(VoteTopicDetailActivity this$0, AppBarLayout appBarLayout, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateTitleBarAlpha(i);
    }

    public final boolean canSwitchToStage(int stageIndex) {
        TopicResourceCode data;
        BaseResponse<TopicResourceCode> value = getViewModel().getTopicDetailInfo().getValue();
        List<TopicResourceCode.ActStage> actStageList = (value == null || (data = value.getData()) == null) ? null : data.getActStageList();
        List<TopicResourceCode.ActStage> list = actStageList;
        if (list == null || list.isEmpty() || stageIndex >= actStageList.size()) {
            return false;
        }
        TopicResourceCode.ActStage actStage = actStageList.get(stageIndex);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long signUpBeginTime = actStage.getSignUpBeginTime();
        if (jCurrentTimeMillis >= (signUpBeginTime != null ? signUpBeginTime.longValue() : 0L)) {
            return true;
        }
        String string = getString(R$string.not_started);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ToastUtils.showToast$default(string, 0, 2, null);
        return false;
    }

    private final void updateTitleBarAlpha(int offset) {
        try {
            ConstraintLayout constraintLayout = null;
            if (Math.abs(offset) >= this.upOffset) {
                ConstraintLayout constraintLayout2 = this.clMask;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clMask");
                    constraintLayout2 = null;
                }
                ViewExtensionsKt.visible(constraintLayout2);
                int iAbs = Math.abs(offset);
                float f = (iAbs - r0) / this.upOffset;
                ConstraintLayout constraintLayout3 = this.clMask;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clMask");
                } else {
                    constraintLayout = constraintLayout3;
                }
                constraintLayout.setAlpha(f);
                return;
            }
            ConstraintLayout constraintLayout4 = this.clMask;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clMask");
            } else {
                constraintLayout = constraintLayout4;
            }
            ViewExtensionsKt.gone(constraintLayout);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void registerPageDataChange() {
        MutableLiveData<BaseResponse<TopicResourceCode>> topicDetailInfo = getViewModel().getTopicDetailInfo();
        final Function1<BaseResponse<TopicResourceCode>, Unit> function1 = new Function1<BaseResponse<TopicResourceCode>, Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.registerPageDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$registerPageDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: VoteTopicDetailActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$registerPageDataChange$1$1", m86453f = "VoteTopicDetailActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nVoteTopicDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoteTopicDetailActivity.kt\ncom/tmall/campus/community/topic/detail/VoteTopicDetailActivity$registerPageDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,794:1\n1#2:795\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<TopicResourceCode> $response;
                int label;
                final /* synthetic */ VoteTopicDetailActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(VoteTopicDetailActivity voteTopicDetailActivity, BaseResponse<TopicResourceCode> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = voteTopicDetailActivity;
                    this.$response = baseResponse;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$response, continuation);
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
                    String str;
                    Long longOrNull;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.hideLoading();
                        this.this$0.finishRefresh();
                        BaseResponse<TopicResourceCode> baseResponse = this.$response;
                        if (baseResponse == null) {
                            return Unit.INSTANCE;
                        }
                        if (baseResponse.getIsSuccessful()) {
                            if (this.$response.getData() == null) {
                                return Unit.INSTANCE;
                            }
                            TopicResourceCode data = this.$response.getData();
                            if (data != null) {
                                this.this$0.updateUI(data);
                            }
                            if (!Intrinsics.areEqual(this.$response.getMessage(), AdvertCacheDBModel.COLUMN_CACHE_DATA) && (str = this.this$0.postId) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                                VoteTopicDetailActivity voteTopicDetailActivity = this.this$0;
                                long jLongValue = longOrNull.longValue();
                                TopicDetailViewModel viewModel = voteTopicDetailActivity.getViewModel();
                                Long lBoxLong = Boxing.boxLong(jLongValue);
                                this.label = 1;
                                if (viewModel.loadPostInfo(lBoxLong, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            String message = this.$response.getMessage();
                            if (message != null) {
                                ToastUtils.showToast$default(message, 0, 2, null);
                            }
                            if (!this.this$0.getViewModel().isFirstPage() || this.this$0.getViewModel().getIsRefreshing() || this.this$0.getViewModel().hasCache(this.this$0.topicId)) {
                                return Unit.INSTANCE;
                            }
                            ErrorCode code = this.$response.getCode();
                            if (code != null) {
                                this.this$0.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), true);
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

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<TopicResourceCode> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<TopicResourceCode> baseResponse) {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) VoteTopicDetailActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(VoteTopicDetailActivity.this, baseResponse, null), 2, (Object) null);
            }
        };
        topicDetailInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicDetailActivity.registerPageDataChange$lambda$2(function1, obj);
            }
        });
        MutableLiveData<PostInfo> postInfo = getViewModel().getPostInfo();
        final Function1<PostInfo, Unit> function12 = new Function1<PostInfo, Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.registerPageDataChange.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostInfo postInfo2) {
                invoke2(postInfo2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PostInfo postInfo2) {
                if (postInfo2 != null) {
                    VoteTopicDetailActivity.this.showVotePostDialog(postInfo2);
                }
            }
        };
        postInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicDetailActivity.registerPageDataChange$lambda$3(function12, obj);
            }
        });
        MutableLiveData<Pair<String, VoteResult>> voteResult = getShareViewModel().getVoteResult();
        final Function1<Pair<? extends String, ? extends VoteResult>, Unit> function13 = new Function1<Pair<? extends String, ? extends VoteResult>, Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.registerPageDataChange.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends VoteResult> pair) {
                invoke2((Pair<String, VoteResult>) pair);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Pair<String, VoteResult> pair) {
                VoteTopicDetailFragmentAdapter voteTopicDetailFragmentAdapter = VoteTopicDetailActivity.this.fragmentAdapter;
                if (voteTopicDetailFragmentAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                    voteTopicDetailFragmentAdapter = null;
                }
                int itemCount = voteTopicDetailFragmentAdapter.getItemCount();
                for (int i = 0; i < itemCount; i++) {
                    FragmentManager supportFragmentManager = VoteTopicDetailActivity.this.getSupportFragmentManager();
                    StringBuilder sb = new StringBuilder();
                    sb.append('f');
                    sb.append(i);
                    Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(sb.toString());
                    if (fragmentFindFragmentByTag instanceof VotePostFragment) {
                        ((VotePostFragment) fragmentFindFragmentByTag).updateTicketStatusAfterVote(pair.getFirst(), pair.getSecond());
                    }
                }
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new VoteResultEvent(pair.getFirst(), pair.getSecond()), false, false, 4, null);
            }
        };
        voteResult.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicDetailActivity.registerPageDataChange$lambda$4(function13, obj);
            }
        });
        MutableLiveData<Integer> curStageIndex = getViewModel().getCurStageIndex();
        final Function1<Integer, Unit> function14 = new Function1<Integer, Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.registerPageDataChange.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                TopicResourceCode.ActStage actStage;
                TopicResourceCode data;
                List<TopicResourceCode.ActStage> actStageList;
                BaseResponse<TopicResourceCode> value = VoteTopicDetailActivity.this.getViewModel().getTopicDetailInfo().getValue();
                if (value == null || (data = value.getData()) == null || (actStageList = data.getActStageList()) == null) {
                    actStage = null;
                } else {
                    Intrinsics.checkNotNull(num);
                    actStage = (TopicResourceCode.ActStage) CollectionsKt___CollectionsKt.getOrNull(actStageList, num.intValue());
                }
                VoteTopicDetailActivity voteTopicDetailActivity = VoteTopicDetailActivity.this;
                Intrinsics.checkNotNull(num);
                voteTopicDetailActivity.changeSelectHeader(num.intValue());
                VoteTopicDetailActivity.this.updateStageContent(actStage);
            }
        };
        curStageIndex.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicDetailActivity.registerPageDataChange$lambda$5(function14, obj);
            }
        });
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(PurchaseTicketResult.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicDetailActivity.registerPageDataChange$lambda$6(this.f$0, (PurchaseTicketResult) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(VoteResultEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicDetailActivity.registerPageDataChange$lambda$7(this.f$0, (VoteResultEvent) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerPageDataChange$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerPageDataChange$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerPageDataChange$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerPageDataChange$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerPageDataChange$lambda$6(VoteTopicDetailActivity this$0, PurchaseTicketResult purchaseTicketResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VotePostArgument votePostArgument = this$0.searchArg;
        if (votePostArgument != null) {
            String totalTicketLeft = purchaseTicketResult.getTotalTicketLeft();
            votePostArgument.setTotalTicketLeft(totalTicketLeft != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft) : null);
        }
        VotePostArgument votePostArgument2 = this$0.searchArg;
        if (votePostArgument2 != null) {
            String cycleTicketLeft = purchaseTicketResult.getCycleTicketLeft();
            votePostArgument2.setCycleTicketLeft(cycleTicketLeft != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(cycleTicketLeft) : null);
        }
        VotePostArgument votePostArgument3 = this$0.rankArg;
        if (votePostArgument3 != null) {
            String totalTicketLeft2 = purchaseTicketResult.getTotalTicketLeft();
            votePostArgument3.setTotalTicketLeft(totalTicketLeft2 != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft2) : null);
        }
        VotePostArgument votePostArgument4 = this$0.rankArg;
        if (votePostArgument4 == null) {
            return;
        }
        String cycleTicketLeft2 = purchaseTicketResult.getCycleTicketLeft();
        votePostArgument4.setCycleTicketLeft(cycleTicketLeft2 != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(cycleTicketLeft2) : null);
    }

    public static final void registerPageDataChange$lambda$7(VoteTopicDetailActivity this$0, VoteResultEvent voteResultEvent) {
        String cycleTicketLeft;
        String totalTicketLeft;
        String cycleTicketLeft2;
        String totalTicketLeft2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VotePostArgument votePostArgument = this$0.searchArg;
        Integer intOrNull = null;
        if (votePostArgument != null) {
            VoteResult voteResult = voteResultEvent.getVoteResult();
            votePostArgument.setTotalTicketLeft((voteResult == null || (totalTicketLeft2 = voteResult.getTotalTicketLeft()) == null) ? null : StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft2));
        }
        VotePostArgument votePostArgument2 = this$0.searchArg;
        if (votePostArgument2 != null) {
            VoteResult voteResult2 = voteResultEvent.getVoteResult();
            votePostArgument2.setCycleTicketLeft((voteResult2 == null || (cycleTicketLeft2 = voteResult2.getCycleTicketLeft()) == null) ? null : StringsKt__StringNumberConversionsKt.toIntOrNull(cycleTicketLeft2));
        }
        VotePostArgument votePostArgument3 = this$0.rankArg;
        if (votePostArgument3 != null) {
            VoteResult voteResult3 = voteResultEvent.getVoteResult();
            votePostArgument3.setTotalTicketLeft((voteResult3 == null || (totalTicketLeft = voteResult3.getTotalTicketLeft()) == null) ? null : StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft));
        }
        VotePostArgument votePostArgument4 = this$0.rankArg;
        if (votePostArgument4 == null) {
            return;
        }
        VoteResult voteResult4 = voteResultEvent.getVoteResult();
        if (voteResult4 != null && (cycleTicketLeft = voteResult4.getCycleTicketLeft()) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(cycleTicketLeft);
        }
        votePostArgument4.setCycleTicketLeft(intOrNull);
    }

    public final void finishRefresh() {
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        SmartRefreshLayout smartRefreshLayout2 = null;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout = null;
        }
        if (smartRefreshLayout.isRefreshing()) {
            SmartRefreshLayout smartRefreshLayout3 = this.refreshLayout;
            if (smartRefreshLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            } else {
                smartRefreshLayout2 = smartRefreshLayout3;
            }
            smartRefreshLayout2.finishRefresh();
        }
    }

    private final String getOwnerKey() {
        String name = VoteTopicDetailActivity.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final void showVotePostDialog(PostInfo postInfo) {
        VotePostDialog.Companion companion = VotePostDialog.INSTANCE;
        VotePostArgument votePostArgument = this.rankArg;
        if (votePostArgument == null) {
            return;
        }
        VotePostDialog votePostDialogNewInstance = companion.newInstance(postInfo, votePostArgument);
        votePostDialogNewInstance.setOnVoteClickListener(new Function1<PostInfo, Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$showVotePostDialog$1$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$showVotePostDialog$1$1$1 */
            /* JADX INFO: compiled from: VoteTopicDetailActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$showVotePostDialog$1$1$1", m86453f = "VoteTopicDetailActivity.kt", m86454i = {}, m86455l = {TypedValues.CycleType.TYPE_WAVE_OFFSET}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class C219861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PostInfo $it;
                int label;
                final /* synthetic */ VoteTopicDetailActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C219861(VoteTopicDetailActivity voteTopicDetailActivity, PostInfo postInfo, Continuation<? super C219861> continuation) {
                    super(2, continuation);
                    this.this$0 = voteTopicDetailActivity;
                    this.$it = postInfo;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C219861(this.this$0, this.$it, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C219861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    PostInfo.PostVote postVote;
                    PostInfo.PostVote postVote2;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        VotePostViewModel shareViewModel = this.this$0.getShareViewModel();
                        PostInfo postInfo = this.$it;
                        String voteOptionId = null;
                        String id = postInfo != null ? postInfo.getId() : null;
                        PostInfo postInfo2 = this.$it;
                        String voteId = (postInfo2 == null || (postVote2 = postInfo2.getPostVote()) == null) ? null : postVote2.getVoteId();
                        PostInfo postInfo3 = this.$it;
                        if (postInfo3 != null && (postVote = postInfo3.getPostVote()) != null) {
                            voteOptionId = postVote.getVoteOptionId();
                        }
                        this.label = 1;
                        if (shareViewModel.voteForPost(id, voteId, voteOptionId, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostInfo postInfo2) {
                invoke2(postInfo2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable PostInfo postInfo2) {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) this.this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C219861(this.this$0, postInfo2, null), 2, (Object) null);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        votePostDialogNewInstance.show(supportFragmentManager, "VotePostDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateUI(TopicResourceCode data) {
        int defaultColor;
        int iValueOf;
        ImageView imageView;
        Integer actRuleImgHeight;
        Integer actRuleImgHeight2;
        this.hotTopic = data.getTopic();
        HotTopic topic = data.getTopic();
        if (topic != null) {
            setImageResource(topic);
            try {
                String pageBgColor = topic.getPageBgColor();
                if (pageBgColor == null) {
                    defaultColor = VotePostUtils.INSTANCE.getDefaultColor();
                } else {
                    defaultColor = Color.parseColor(pageBgColor);
                }
            } catch (Exception unused) {
                defaultColor = VotePostUtils.INSTANCE.getDefaultColor();
            }
            this.bgColor = defaultColor;
            setBgColor(defaultColor);
            String topicName = topic.getTopicName();
            ImageView imageView2 = null;
            if (topicName != null && !StringsKt__StringsJVMKt.isBlank(topicName)) {
                ConstraintLayout constraintLayout = this.clTopicTitle;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopicTitle");
                    constraintLayout = null;
                }
                ViewExtensionsKt.visible(constraintLayout);
                TextView textView = this.tvTitle;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                    textView = null;
                }
                textView.setText(topic.getTopicName());
                TextView textView2 = this.tvTopicTitle;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicTitle");
                    textView2 = null;
                }
                textView2.setText(topic.getTopicName());
                setTopicTitleColor(topic);
            } else {
                ConstraintLayout constraintLayout2 = this.clTopicTitle;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopicTitle");
                    constraintLayout2 = null;
                }
                ViewExtensionsKt.gone(constraintLayout2);
            }
            String description = topic.getDescription();
            if (description != null && !StringsKt__StringsJVMKt.isBlank(description)) {
                TextView textView3 = this.tvTopicContent;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
                    textView3 = null;
                }
                ViewExtensionsKt.visible(textView3);
                TextView textView4 = this.tvTopicContent;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
                    textView4 = null;
                }
                textView4.setText(topic.getDescription());
                setTopicDesColor(topic);
            } else {
                TextView textView5 = this.tvTopicContent;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
                    textView5 = null;
                }
                ViewExtensionsKt.gone(textView5);
            }
            String pv = topic.getPv();
            Integer intOrNull = pv != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(pv) : null;
            String pv2 = topic.getPv();
            if (pv2 != null && !StringsKt__StringsJVMKt.isBlank(pv2) && intOrNull != null) {
                ConstraintLayout constraintLayout3 = this.clTopicGather;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopicGather");
                    constraintLayout3 = null;
                }
                ViewExtensionsKt.visible(constraintLayout3);
                String viewCount = PostUtils.INSTANCE.formatViewCount(intOrNull.intValue());
                TextView textView6 = this.tvTopicGather;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicGather");
                    textView6 = null;
                }
                textView6.setText(viewCount);
                setTopicGatherColor(topic);
            } else {
                ConstraintLayout constraintLayout4 = this.clTopicGather;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopicGather");
                    constraintLayout4 = null;
                }
                ViewExtensionsKt.gone(constraintLayout4);
            }
            initStageHeader(data.getActStageList());
            MutableLiveData<Integer> curStageIndex = getViewModel().getCurStageIndex();
            List<TopicResourceCode.ActStage> actStageList = data.getActStageList();
            int iIntValue = 0;
            if (actStageList != null) {
                Iterator<TopicResourceCode.ActStage> it = actStageList.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (Intrinsics.areEqual(it.next().getCurrent(), Boolean.TRUE)) {
                        break;
                    } else {
                        i++;
                    }
                }
                iValueOf = Integer.valueOf(i);
            } else {
                iValueOf = 0;
            }
            curStageIndex.setValue(iValueOf);
            setBackground(data, topic.getBackgroundPic(), topic.getBackgroundPicJumpUrl());
            HotTopic topic2 = data.getTopic();
            if (topic2 != null && (actRuleImgHeight = topic2.getActRuleImgHeight()) != null && actRuleImgHeight.intValue() > 0) {
                ImageView imageView3 = this.ivTopicPic;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivTopicPic");
                    imageView3 = null;
                }
                ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
                HotTopic topic3 = data.getTopic();
                if (topic3 != null && (actRuleImgHeight2 = topic3.getActRuleImgHeight()) != null) {
                    iIntValue = actRuleImgHeight2.intValue();
                }
                layoutParams.height = iIntValue;
                ImageView imageView4 = this.ivTopicPic;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivTopicPic");
                    imageView4 = null;
                }
                imageView4.setLayoutParams(layoutParams);
            }
            String actRuleImg = topic.getActRuleImg();
            if (actRuleImg == null || StringsKt__StringsJVMKt.isBlank(actRuleImg)) {
                ImageView imageView5 = this.ivTopicPic;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivTopicPic");
                } else {
                    imageView2 = imageView5;
                }
                ViewExtensionsKt.gone(imageView2);
                return;
            }
            ImageView imageView6 = this.ivTopicPic;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivTopicPic");
                imageView6 = null;
            }
            ViewExtensionsKt.visible(imageView6);
            ImageView imageView7 = this.ivTopicPic;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivTopicPic");
                imageView = null;
            } else {
                imageView = imageView7;
            }
            ImageViewExtensionsKt.load(imageView, topic.getActRuleImg(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
    }

    public final void initStageHeader(List<TopicResourceCode.ActStage> stageList) {
        List<TopicResourceCode.ActStage> list = stageList;
        LinearLayout linearLayout = null;
        if (list == null || list.isEmpty()) {
            LinearLayout linearLayout2 = this.llTimeline;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTimeline");
            } else {
                linearLayout = linearLayout2;
            }
            ViewExtensionsKt.gone(linearLayout);
            return;
        }
        Triple[] tripleArr = new Triple[3];
        LinearLayout linearLayout3 = this.llStage1;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStage1");
            linearLayout3 = null;
        }
        TextView textView = this.tvStage1Name;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage1Name");
            textView = null;
        }
        TextView textView2 = this.tvStage1Time;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage1Time");
            textView2 = null;
        }
        Triple triple = new Triple(linearLayout3, textView, textView2);
        int i = 0;
        tripleArr[0] = triple;
        LinearLayout linearLayout4 = this.llStage2;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStage2");
            linearLayout4 = null;
        }
        TextView textView3 = this.tvStage2Name;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage2Name");
            textView3 = null;
        }
        TextView textView4 = this.tvStage2Time;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage2Time");
            textView4 = null;
        }
        tripleArr[1] = new Triple(linearLayout4, textView3, textView4);
        LinearLayout linearLayout5 = this.llStage3;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStage3");
            linearLayout5 = null;
        }
        TextView textView5 = this.tvStage3Name;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage3Name");
            textView5 = null;
        }
        TextView textView6 = this.tvStage3Time;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage3Time");
            textView6 = null;
        }
        tripleArr[2] = new Triple(linearLayout5, textView5, textView6);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) tripleArr);
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            ViewExtensionsKt.gone((LinearLayout) ((Triple) it.next()).component1());
        }
        for (Object obj : CollectionsKt___CollectionsKt.take(stageList, 3)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            TopicResourceCode.ActStage actStage = (TopicResourceCode.ActStage) obj;
            Triple triple2 = (Triple) listListOf.get(i);
            LinearLayout linearLayout6 = (LinearLayout) triple2.component1();
            TextView textView7 = (TextView) triple2.component2();
            TextView textView8 = (TextView) triple2.component3();
            ViewExtensionsKt.visible(linearLayout6);
            String stageName = actStage.getStageName();
            if (stageName != null) {
                textView7.setText(stageName);
            }
            String stageTime = actStage.getStageTime();
            if (stageTime != null) {
                textView8.setText(stageTime);
            }
            i = i2;
        }
        LinearLayout linearLayout7 = this.llTimeline;
        if (linearLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llTimeline");
        } else {
            linearLayout = linearLayout7;
        }
        ViewExtensionsKt.visible(linearLayout);
    }

    public final void changeSelectHeader(int index) {
        TopicResourceCode data;
        BaseResponse<TopicResourceCode> value = getViewModel().getTopicDetailInfo().getValue();
        List<TopicResourceCode.ActStage> actStageList = (value == null || (data = value.getData()) == null) ? null : data.getActStageList();
        List<TopicResourceCode.ActStage> list = actStageList;
        if (list == null || list.isEmpty()) {
            return;
        }
        Triple[] tripleArr = new Triple[3];
        LinearLayout linearLayout = this.llStage1;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStage1");
            linearLayout = null;
        }
        TextView textView = this.tvStage1Name;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage1Name");
            textView = null;
        }
        TextView textView2 = this.tvStage1Time;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage1Time");
            textView2 = null;
        }
        tripleArr[0] = new Triple(linearLayout, textView, textView2);
        LinearLayout linearLayout2 = this.llStage2;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStage2");
            linearLayout2 = null;
        }
        TextView textView3 = this.tvStage2Name;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage2Name");
            textView3 = null;
        }
        TextView textView4 = this.tvStage2Time;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage2Time");
            textView4 = null;
        }
        tripleArr[1] = new Triple(linearLayout2, textView3, textView4);
        LinearLayout linearLayout3 = this.llStage3;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStage3");
            linearLayout3 = null;
        }
        TextView textView5 = this.tvStage3Name;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage3Name");
            textView5 = null;
        }
        TextView textView6 = this.tvStage3Time;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStage3Time");
            textView6 = null;
        }
        tripleArr[2] = new Triple(linearLayout3, textView5, textView6);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) tripleArr);
        ImageView[] imageViewArr = new ImageView[3];
        ImageView imageView = this.ivStage1Arrow;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStage1Arrow");
            imageView = null;
        }
        imageViewArr[0] = imageView;
        ImageView imageView2 = this.ivStage2Arrow;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStage2Arrow");
            imageView2 = null;
        }
        imageViewArr[1] = imageView2;
        ImageView imageView3 = this.ivStage3Arrow;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStage3Arrow");
            imageView3 = null;
        }
        imageViewArr[2] = imageView3;
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) imageViewArr);
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.take(actStageList, 3)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            TextView textView7 = (TextView) ((Triple) listListOf.get(i)).component2();
            if (index == i) {
                textView7.setTypeface(null, 1);
                textView7.setTextColor(-1);
                ViewExtensionsKt.visible((View) listListOf2.get(i));
            } else {
                textView7.setTypeface(null, 0);
                textView7.setTextColor(Color.parseColor("#a6FFFFFF"));
                ViewExtensionsKt.invisible((View) listListOf2.get(i));
            }
            i = i2;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0280  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateStageContent(TopicResourceCode.ActStage stage) {
        boolean z;
        Integer stageIdx;
        Integer stageIdx2;
        Integer stageIdx3;
        Integer stageIdx4;
        HotTopic hotTopic = this.hotTopic;
        if (hotTopic == null) {
        }
        VotePostArgument.ActParam actParam = new VotePostArgument.ActParam((stage == null || (stageIdx4 = stage.getStageIdx()) == null) ? 1 : stageIdx4.intValue(), "VOTE", null, this.firstPostId);
        VotePostArgument.ActParam actParam2 = new VotePostArgument.ActParam((stage == null || (stageIdx3 = stage.getStageIdx()) == null) ? 1 : stageIdx3.intValue(), "RANK", null, null);
        new VotePostArgument.ActParam((stage == null || (stageIdx2 = stage.getStageIdx()) == null) ? 1 : stageIdx2.intValue(), "DISCUSS", null, null);
        String topicId = hotTopic.getTopicId();
        if (topicId == null) {
            return;
        }
        VotePostArgument votePostArgument = new VotePostArgument(topicId, stage != null ? stage.getVoteId() : null, "POST_VOTE", stage != null ? stage.getMergeVoteAndDiscuss() : null, stage != null ? stage.getTotalTicketLeft() : null, stage != null ? stage.getAfterVoteEnd() : null, stage != null ? stage.getPointPurchaseLimit() : null, stage != null ? stage.getPointTicketBoughtNum() : null, stage != null ? stage.getCycleType() : null, stage != null ? stage.getCycleTicketLeft() : null, stage != null ? stage.getGlobalTicketLeft() : null, hotTopic.getPageBgColor(), stage != null ? stage.getInVote() : null, actParam);
        this.rankArg = new VotePostArgument(hotTopic.getTopicId(), stage != null ? stage.getVoteId() : null, "POST_VOTE", stage != null ? stage.getMergeVoteAndDiscuss() : null, stage != null ? stage.getTotalTicketLeft() : null, stage != null ? stage.getAfterVoteEnd() : null, stage != null ? stage.getPointPurchaseLimit() : null, stage != null ? stage.getPointTicketBoughtNum() : null, stage != null ? stage.getCycleType() : null, stage != null ? stage.getCycleTicketLeft() : null, stage != null ? stage.getGlobalTicketLeft() : null, hotTopic.getPageBgColor(), stage != null ? stage.getInVote() : null, actParam2);
        this.searchArg = new VotePostArgument(hotTopic.getTopicId(), stage != null ? stage.getVoteId() : null, "POST_VOTE", stage != null ? stage.getMergeVoteAndDiscuss() : null, stage != null ? stage.getTotalTicketLeft() : null, stage != null ? stage.getAfterVoteEnd() : null, stage != null ? stage.getPointPurchaseLimit() : null, stage != null ? stage.getPointTicketBoughtNum() : null, stage != null ? stage.getCycleType() : null, stage != null ? stage.getCycleTicketLeft() : null, stage != null ? stage.getGlobalTicketLeft() : null, hotTopic.getPageBgColor(), stage != null ? stage.getInVote() : null, new VotePostArgument.ActParam((stage == null || (stageIdx = stage.getStageIdx()) == null) ? 1 : stageIdx.intValue(), "SEARCH", null, null));
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(getString(R$string.contestant));
        ArrayList arrayListArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(votePostArgument);
        if (stage == null || !Intrinsics.areEqual(stage.getShowRank(), Boolean.TRUE)) {
            z = true;
        } else {
            z = true;
            arrayListArrayListOf.add(1, getString(R$string.rank_now));
            VotePostArgument votePostArgument2 = this.rankArg;
            if (votePostArgument2 == null) {
                return;
            } else {
                arrayListArrayListOf2.add(1, votePostArgument2);
            }
        }
        SpTopicTabLayout spTopicTabLayout = this.tabLayout;
        if (spTopicTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            spTopicTabLayout = null;
        }
        spTopicTabLayout.setTabContentList(arrayListArrayListOf);
        initViewPager();
        VoteTopicDetailFragmentAdapter voteTopicDetailFragmentAdapter = this.fragmentAdapter;
        if (voteTopicDetailFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            voteTopicDetailFragmentAdapter = null;
        }
        voteTopicDetailFragmentAdapter.setData(arrayListArrayListOf2);
        SpTopicTabLayout spTopicTabLayout2 = this.tabLayout;
        if (spTopicTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            spTopicTabLayout2 = null;
        }
        spTopicTabLayout2.setAppPage("page_topic_detail");
        SpTopicTabLayout spTopicTabLayout3 = this.tabLayout;
        if (spTopicTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            spTopicTabLayout3 = null;
        }
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        spTopicTabLayout3.setUpWithViewPager2(viewPager2);
        String signUpText = stage != null ? stage.getSignUpText() : null;
        if (signUpText == null || StringsKt__StringsJVMKt.isBlank(signUpText)) {
            String signUpStatus = stage != null ? stage.getSignUpStatus() : null;
            if (signUpStatus == null || StringsKt__StringsJVMKt.isBlank(signUpStatus)) {
                LinearLayout linearLayout = this.llJoinContest;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llJoinContest");
                    linearLayout = null;
                }
                ViewExtensionsKt.gone(linearLayout);
            } else {
                LinearLayout linearLayout2 = this.llJoinContest;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llJoinContest");
                    linearLayout2 = null;
                }
                ViewExtensionsKt.visible(linearLayout2);
            }
        }
        TextView textView = this.tvJoinText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvJoinText");
            textView = null;
        }
        textView.setText(stage != null ? stage.getSignUpText() : null);
        TextView textView2 = this.tvJoin;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
            textView2 = null;
        }
        textView2.setText(stage != null ? stage.getSignUpStatus() : null);
        String signUpStatus2 = stage != null ? stage.getSignUpStatus() : null;
        if (signUpStatus2 != null) {
            switch (signUpStatus2.hashCode()) {
                case -1881371171:
                    if (signUpStatus2.equals("REJOIN")) {
                        TextView textView3 = this.tvJoin;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView3 = null;
                        }
                        textView3.setText(getString(R$string.vote_rejoin));
                        TextView textView4 = this.tvJoin;
                        if (textView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView4 = null;
                        }
                        textView4.setTextColor(this.bgColor);
                        TextView textView5 = this.tvJoin;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView5 = null;
                        }
                        textView5.setEnabled(z);
                        break;
                    }
                    break;
                case 2104194:
                    if (signUpStatus2.equals("DONE")) {
                        TextView textView6 = this.tvJoin;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView6 = null;
                        }
                        textView6.setText(getString(R$string.vote_done));
                        int iArgb = Color.argb(128, Color.red(this.bgColor), Color.green(this.bgColor), Color.blue(this.bgColor));
                        TextView textView7 = this.tvJoin;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView7 = null;
                        }
                        textView7.setTextColor(iArgb);
                        TextView textView8 = this.tvJoin;
                        if (textView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView8 = null;
                        }
                        textView8.setEnabled(false);
                        break;
                    }
                    break;
                case 2282794:
                    if (signUpStatus2.equals("JOIN")) {
                        TextView textView9 = this.tvJoin;
                        if (textView9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView9 = null;
                        }
                        textView9.setText(getString(R$string.vote_join));
                        TextView textView10 = this.tvJoin;
                        if (textView10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView10 = null;
                        }
                        textView10.setTextColor(this.bgColor);
                        TextView textView11 = this.tvJoin;
                        if (textView11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView11 = null;
                        }
                        textView11.setEnabled(z);
                        break;
                    }
                    break;
                case 35394935:
                    if (signUpStatus2.equals("PENDING")) {
                        TextView textView12 = this.tvJoin;
                        if (textView12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView12 = null;
                        }
                        textView12.setText(getString(R$string.vote_pending));
                        int iArgb2 = Color.argb(128, Color.red(this.bgColor), Color.green(this.bgColor), Color.blue(this.bgColor));
                        TextView textView13 = this.tvJoin;
                        if (textView13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView13 = null;
                        }
                        textView13.setTextColor(iArgb2);
                        TextView textView14 = this.tvJoin;
                        if (textView14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvJoin");
                            textView14 = null;
                        }
                        textView14.setEnabled(false);
                        break;
                    }
                    break;
            }
        }
    }

    public final void setBgColor(int bgColor) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(bgColor);
        float dimens = Resource.getDimens(R$dimen.dp_16);
        gradientDrawable.setCornerRadii(new float[]{dimens, dimens, dimens, dimens, 0.0f, 0.0f, 0.0f, 0.0f});
        ConstraintLayout constraintLayout = this.clTopic;
        SmartRefreshLayout smartRefreshLayout = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clTopic");
            constraintLayout = null;
        }
        constraintLayout.setBackground(gradientDrawable);
        CoordinatorLayout coordinatorLayout = this.coordinatorLayout;
        if (coordinatorLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
            coordinatorLayout = null;
        }
        coordinatorLayout.setBackgroundColor(bgColor);
        ConstraintLayout constraintLayout2 = this.clMask;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMask");
            constraintLayout2 = null;
        }
        constraintLayout2.setBackgroundColor(bgColor);
        SmartRefreshLayout smartRefreshLayout2 = this.refreshLayout;
        if (smartRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        } else {
            smartRefreshLayout = smartRefreshLayout2;
        }
        smartRefreshLayout.setBackgroundColor(Color.argb(128, Color.red(bgColor), Color.green(bgColor), Color.blue(bgColor)));
    }

    private final void setImageResource(HotTopic topicInfo) {
        String descriptionColorHex = topicInfo.getDescriptionColorHex();
        ImageView imageView = null;
        int iSafeParseColor$default = descriptionColorHex != null ? Resource.safeParseColor$default(Resource.INSTANCE, descriptionColorHex, 0, 2, null) : 0;
        if (iSafeParseColor$default != 0) {
            ImageView imageView2 = this.ivWellLabel;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivWellLabel");
                imageView2 = null;
            }
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView2.setColorFilter(new PorterDuffColorFilter(iSafeParseColor$default, mode));
            ImageView imageView3 = this.ivEye;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEye");
            } else {
                imageView = imageView3;
            }
            imageView.setColorFilter(new PorterDuffColorFilter(iSafeParseColor$default, mode));
            return;
        }
        ImageView imageView4 = this.ivWellLabel;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivWellLabel");
            imageView4 = null;
        }
        imageView4.setColorFilter((ColorFilter) null);
        ImageView imageView5 = this.ivEye;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEye");
            imageView5 = null;
        }
        imageView5.setColorFilter((ColorFilter) null);
    }

    private final void setTopicTitleColor(HotTopic topicInfo) {
        String descriptionColorHex = topicInfo.getDescriptionColorHex();
        TextView textView = null;
        int iSafeParseColor$default = descriptionColorHex != null ? Resource.safeParseColor$default(Resource.INSTANCE, descriptionColorHex, 0, 2, null) : 0;
        int color = Resource.INSTANCE.getColor(R$color.white);
        TextView textView2 = this.tvTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView2 = null;
        }
        textView2.setTextColor(iSafeParseColor$default == 0 ? color : iSafeParseColor$default);
        TextView textView3 = this.tvTopicTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTopicTitle");
        } else {
            textView = textView3;
        }
        if (iSafeParseColor$default == 0) {
            iSafeParseColor$default = color;
        }
        textView.setTextColor(iSafeParseColor$default);
    }

    private final void setTopicDesColor(HotTopic topicInfo) {
        String descriptionColorHex = topicInfo.getDescriptionColorHex();
        TextView textView = null;
        int iSafeParseColor$default = descriptionColorHex != null ? Resource.safeParseColor$default(Resource.INSTANCE, descriptionColorHex, 0, 2, null) : 0;
        int color = Resource.INSTANCE.getColor(R$color.white_80);
        TextView textView2 = this.tvTopicContent;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
        } else {
            textView = textView2;
        }
        if (iSafeParseColor$default == 0) {
            iSafeParseColor$default = color;
        }
        textView.setTextColor(iSafeParseColor$default);
    }

    private final void setTopicGatherColor(HotTopic topicInfo) {
        String descriptionColorHex = topicInfo.getDescriptionColorHex();
        TextView textView = null;
        int iSafeParseColor$default = descriptionColorHex != null ? Resource.safeParseColor$default(Resource.INSTANCE, descriptionColorHex, 0, 2, null) : 0;
        int color = Resource.INSTANCE.getColor(R$color.white);
        TextView textView2 = this.tvTopicGather;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTopicGather");
        } else {
            textView = textView2;
        }
        if (iSafeParseColor$default == 0) {
            iSafeParseColor$default = color;
        }
        textView.setTextColor(iSafeParseColor$default);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return "page_vote_topic_" + this.topicId;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object topicDetailData;
        String str = this.topicId;
        return (str == null || (topicDetailData = getViewModel().getTopicDetailData(null, str, null, null, Boxing.boxInt(1), Boxing.boxInt(10), toString(), true, "POST_VOTE", continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : topicDetailData;
    }

    private final void setBackground(final TopicResourceCode data, String backgroundPic, final String backgroundPicJumpUrl) {
        ImageView imageView = null;
        if (backgroundPic != null && !StringsKt__StringsJVMKt.isBlank(backgroundPic)) {
            if (!Intrinsics.areEqual(this.lastBgUrl, backgroundPic)) {
                ImageView imageView2 = this.ivBg;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView2 = null;
                }
                ImageViewExtensionsKt.load(imageView2, backgroundPic, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                this.lastBgUrl = backgroundPic;
            }
        } else {
            ImageView imageView3 = this.ivBg;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                imageView3 = null;
            }
            imageView3.setBackground(Resource.INSTANCE.getDrawable(R$drawable.ic_bg_default_topic_detail));
        }
        ImageView imageView4 = this.ivBg;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
        } else {
            imageView = imageView4;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity.setBackground.1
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
                Logger logger = Logger.INSTANCE;
                String block = BlockEnum.PAGE_WELFARECLUB_BANNER.getBlock();
                HotTopic topic = data.getTopic();
                logger.viewClick("page_topic_detail", block, topic != null ? UTDataUtil.INSTANCE.getArgsData(null, topic) : null);
                String str = backgroundPicJumpUrl;
                if (str != null) {
                    VoteTopicDetailActivity voteTopicDetailActivity = this;
                    voteTopicDetailActivity.navigate(voteTopicDetailActivity, str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigate(Context context, String uri) {
        try {
            INavigator navigator = getNavigator();
            if (navigator != null) {
                Uri uri2 = Uri.parse(uri);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
                navigator.openPage(context, uri2);
            }
        } catch (Exception unused) {
        }
    }

    private final void registerPublishResultListener() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(PublishResultEvent.class), this, null, true, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicDetailActivity.registerPublishResultListener$lambda$21((PublishResultEvent) obj);
            }
        }, 2, null);
    }

    public static final void registerPublishResultListener$lambda$21(PublishResultEvent publishResultEvent) {
        if (WhenMappings.$EnumSwitchMapping$0[publishResultEvent.getPublishProcess().ordinal()] == 1) {
            ToastUtils.showToast$default(Resource.getString(R$string.wait_for_examine), 0, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$initBottomOperatingView$1 */
    /* JADX INFO: compiled from: VoteTopicDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$initBottomOperatingView$1", m86453f = "VoteTopicDetailActivity.kt", m86454i = {}, m86455l = {LogType.UNEXP_OTHER}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219701(Continuation<? super C219701> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VoteTopicDetailActivity.this.new C219701(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            BottomOperatingView bottomOperatingView = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BottomOperatingView bottomOperatingView2 = VoteTopicDetailActivity.this.bottomOperatingView;
                if (bottomOperatingView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
                    bottomOperatingView2 = null;
                }
                final VoteTopicDetailActivity voteTopicDetailActivity = VoteTopicDetailActivity.this;
                String string = voteTopicDetailActivity.getString(com.tmall.campus.p1499ui.R$string.operating_default_content);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                bottomOperatingView2.setContent(string);
                String string2 = voteTopicDetailActivity.getString(com.tmall.campus.p1499ui.R$string.login_right_now);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                bottomOperatingView2.setButtonContent(string2);
                bottomOperatingView2.setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$initBottomOperatingView$1$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VoteTopicDetailActivity.C219701.invokeSuspend$lambda$1$lambda$0(voteTopicDetailActivity, view);
                    }
                });
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.isLogin(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                BottomOperatingView bottomOperatingView3 = VoteTopicDetailActivity.this.bottomOperatingView;
                if (bottomOperatingView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
                } else {
                    bottomOperatingView = bottomOperatingView3;
                }
                ViewExtensionsKt.gone(bottomOperatingView);
            } else {
                BottomOperatingView bottomOperatingView4 = VoteTopicDetailActivity.this.bottomOperatingView;
                if (bottomOperatingView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
                } else {
                    bottomOperatingView = bottomOperatingView4;
                }
                ViewExtensionsKt.visible(bottomOperatingView);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(VoteTopicDetailActivity voteTopicDetailActivity, View view) {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) voteTopicDetailActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new VoteTopicDetailActivity$initBottomOperatingView$1$1$1$1(null), 2, (Object) null);
        }
    }

    private final void initBottomOperatingView() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C219701(null), 2, (Object) null);
    }

    private final void registerUserLoginEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(LoginAction.class), this, null, true, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicDetailActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicDetailActivity.registerUserLoginEvent$lambda$22(this.f$0, (LoginAction) obj);
            }
        }, 2, null);
    }

    public static final void registerUserLoginEvent$lambda$22(VoteTopicDetailActivity this$0, LoginAction loginAction) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BottomOperatingView bottomOperatingView = null;
        if (loginAction == LoginAction.NOTIFY_LOGIN_SUCCESS) {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new VoteTopicDetailActivity$registerUserLoginEvent$1$1(this$0, null), 2, (Object) null);
            BottomOperatingView bottomOperatingView2 = this$0.bottomOperatingView;
            if (bottomOperatingView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
            } else {
                bottomOperatingView = bottomOperatingView2;
            }
            ViewExtensionsKt.gone(bottomOperatingView);
            return;
        }
        if (loginAction == LoginAction.NOTIFY_LOGOUT) {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new VoteTopicDetailActivity$registerUserLoginEvent$1$2(this$0, null), 2, (Object) null);
            BottomOperatingView bottomOperatingView3 = this$0.bottomOperatingView;
            if (bottomOperatingView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
            } else {
                bottomOperatingView = bottomOperatingView3;
            }
            ViewExtensionsKt.visible(bottomOperatingView);
        }
    }
}
