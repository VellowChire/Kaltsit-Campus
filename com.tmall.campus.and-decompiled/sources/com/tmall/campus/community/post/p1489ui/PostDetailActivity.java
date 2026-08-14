package com.tmall.campus.community.post.p1489ui;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ali.user.mobile.login.action.LoginResActions;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.p1574uc.webview.export.media.MessageID;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.orange.util.MD5Util;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.PostDetailCacheHelper;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.community.post.adapter.CommentAdapter;
import com.tmall.campus.community.post.adapter.CommentNumAdapter;
import com.tmall.campus.community.post.adapter.PostModuleAdapter;
import com.tmall.campus.community.post.bean.PostUserInfoMapper;
import com.tmall.campus.community.post.manager.AttentionManager;
import com.tmall.campus.community.post.manager.VoteManager;
import com.tmall.campus.community.post.p1489ui.PostDetailActivity;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.bean.DownloadInfo;
import com.tmall.campus.p1499ui.bean.FlowerRankInfo;
import com.tmall.campus.p1499ui.bean.FlowerRankInfoEvent;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.MentionUser;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.bean.VideoReleaseEvent;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.enums.PostOperate;
import com.tmall.campus.p1499ui.event.DownloadEvent;
import com.tmall.campus.p1499ui.util.CommunityFirstLikeUtil;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.SocialAuthMarkUtil;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.p1499ui.widget.PostRefreshHeader;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.AttentionEvent;
import com.tmall.campus.p1499ui.widget.community.CommentPostEvent;
import com.tmall.campus.p1499ui.widget.community.CommunityResManager;
import com.tmall.campus.p1499ui.widget.community.CommunityUIUtils;
import com.tmall.campus.p1499ui.widget.community.DeletePostEvent;
import com.tmall.campus.p1499ui.widget.community.LikePostEvent;
import com.tmall.campus.p1499ui.widget.community.PostDetailRefreshEvent;
import com.tmall.campus.p1499ui.widget.community.PostShareHelper;
import com.tmall.campus.p1499ui.widget.community.VoteEvent;
import com.tmall.campus.p1499ui.widget.dialog.PAGAnimationDialog;
import com.tmall.campus.p1499ui.widget.dialog.PublicAndDeletePostBottomDialog;
import com.tmall.campus.p1499ui.widget.dialog.SendFlowerDialog;
import com.tmall.campus.p1499ui.widget.dialog.ShareAndReportBottomDialog;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import com.tmall.campus.utils.p1502kv.CommentKVPreferences;
import com.tmall.common.community.VideoAutoPlayManager;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: PostDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/post/detail")
@Metadata(m86442d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b!\b\u0007\u0018\u0000 Ì\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002Ì\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010|\u001a\u00020}H\u0002J\b\u0010~\u001a\u00020}H\u0002J\u0013\u0010\u007f\u001a\u00030\u0080\u00012\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0002J\u0015\u0010\u0083\u0001\u001a\u0004\u0018\u00010+2\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0002J\u0013\u0010\u0084\u0001\u001a\u00020+2\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0002J\n\u0010\u0085\u0001\u001a\u00030\u0080\u0001H\u0016J\t\u0010\u0086\u0001\u001a\u00020+H\u0016J\t\u0010\u0087\u0001\u001a\u00020}H\u0002J\t\u0010\u0088\u0001\u001a\u00020}H\u0002J\t\u0010\u0089\u0001\u001a\u00020}H\u0016J\t\u0010\u008a\u0001\u001a\u00020}H\u0016J`\u0010\u008b\u0001\u001a\u00020}2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010+2\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010+2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0007\u0010\u0090\u0001\u001a\u00020+2\u0007\u0010\u0091\u0001\u001a\u00020+2\f\b\u0002\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\u0013\b\u0002\u0010\u0094\u0001\u001a\f\u0012\u0005\u0012\u00030\u0096\u0001\u0018\u00010\u0095\u0001H\u0002J\u0015\u0010\u0097\u0001\u001a\u00020}2\n\b\u0002\u0010\u0098\u0001\u001a\u00030\u0099\u0001H\u0002J\u001a\u0010\u009a\u0001\u001a\u00020}2\u0006\u0010*\u001a\u00020+2\u0007\u0010\u009b\u0001\u001a\u00020+H\u0002J,\u0010\u009c\u0001\u001a\u00020}2\u0006\u0010K\u001a\u00020+2\u0007\u0010\u009d\u0001\u001a\u00020+2\n\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0002¢\u0006\u0003\u0010\u009f\u0001J\u001f\u0010 \u0001\u001a\u00020}2\b\u0010K\u001a\u0004\u0018\u00010+2\n\u0010¡\u0001\u001a\u0005\u0018\u00010¢\u0001H\u0002J#\u0010£\u0001\u001a\u00020}2\u0006\u0010K\u001a\u00020+2\u0007\u0010¤\u0001\u001a\u00020+2\u0007\u0010¥\u0001\u001a\u00020+H\u0002J\t\u0010¦\u0001\u001a\u00020}H\u0014J\t\u0010§\u0001\u001a\u00020}H\u0016J\t\u0010¨\u0001\u001a\u00020}H\u0016J\t\u0010©\u0001\u001a\u00020}H\u0002J\u0015\u0010ª\u0001\u001a\u00020}2\n\u0010«\u0001\u001a\u0005\u0018\u00010¬\u0001H\u0014J\t\u0010\u00ad\u0001\u001a\u00020}H\u0014J\t\u0010®\u0001\u001a\u00020}H\u0002J\u0011\u0010¯\u0001\u001a\u00020}2\u0006\u0010L\u001a\u00020EH\u0002J\u001a\u0010°\u0001\u001a\u00020}2\b\u0010±\u0001\u001a\u00030\u0099\u0001H\u0096@¢\u0006\u0003\u0010²\u0001J\t\u0010³\u0001\u001a\u00020}H\u0002J\t\u0010´\u0001\u001a\u00020}H\u0002J\u001a\u0010µ\u0001\u001a\u00020}2\u0007\u0010¶\u0001\u001a\u00020+2\u0006\u0010*\u001a\u00020+H\u0002J\t\u0010·\u0001\u001a\u00020}H\u0002J\t\u0010¸\u0001\u001a\u00020}H\u0002J\u001a\u0010¹\u0001\u001a\u00020}2\u0007\u0010¶\u0001\u001a\u00020+2\u0006\u0010*\u001a\u00020+H\u0002J\t\u0010º\u0001\u001a\u00020}H\u0002J\t\u0010»\u0001\u001a\u00020}H\u0002J\t\u0010¼\u0001\u001a\u00020}H\u0002J\t\u0010½\u0001\u001a\u00020}H\u0016J\t\u0010¾\u0001\u001a\u00020}H\u0002J\u0012\u0010¿\u0001\u001a\u00020}2\u0007\u0010\u009d\u0001\u001a\u00020+H\u0002J\t\u0010À\u0001\u001a\u00020}H\u0002J\u001d\u0010Á\u0001\u001a\u00020}2\b\u0010Â\u0001\u001a\u00030\u0099\u00012\b\u0010Ã\u0001\u001a\u00030\u0080\u0001H\u0002J\u0014\u0010Ä\u0001\u001a\u00020}2\t\u0010Å\u0001\u001a\u0004\u0018\u00010EH\u0002J\u001a\u0010Æ\u0001\u001a\u00020}2\u0006\u0010*\u001a\u00020+2\u0007\u0010\u009b\u0001\u001a\u00020+H\u0016J\u0013\u0010Ç\u0001\u001a\u00020}2\b\u0010È\u0001\u001a\u00030\u0099\u0001H\u0002J\u0013\u0010É\u0001\u001a\u00020}2\b\u0010Ê\u0001\u001a\u00030\u0099\u0001H\u0002J\u0012\u0010Ë\u0001\u001a\u00020}2\u0007\u0010Å\u0001\u001a\u00020EH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0015\u0010\u0012R\u001b\u0010\u0017\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0018\u0010\u0012R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000e\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u000e\u001a\u0004\b%\u0010&R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u000e\u001a\u0004\b.\u0010/R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u000e\u001a\u0004\b2\u0010/R\u001b\u00104\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u000e\u001a\u0004\b5\u0010/R\u001b\u00107\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u000e\u001a\u0004\b8\u0010/R\u001b\u0010:\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u000e\u001a\u0004\b;\u0010/R\u0010\u0010=\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010?\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u000e\u001a\u0004\bA\u0010BR\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010F\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010\u000e\u001a\u0004\bH\u0010IR\u0010\u0010K\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020NX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010P\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010\u000e\u001a\u0004\bR\u0010SR\u001b\u0010U\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010\u000e\u001a\u0004\bW\u0010XR\u0016\u0010Z\u001a\n [*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\\\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010\u000e\u001a\u0004\b^\u0010_R\u001b\u0010a\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010\u000e\u001a\u0004\bb\u0010_R\u001b\u0010d\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010\u000e\u001a\u0004\be\u0010_R\u001b\u0010g\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010\u000e\u001a\u0004\bh\u0010_R\u001b\u0010j\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010\u000e\u001a\u0004\bk\u0010_R\u001b\u0010m\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010\u000e\u001a\u0004\bo\u0010pR\u001b\u0010r\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010\u000e\u001a\u0004\bt\u0010uR\u001b\u0010w\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010\u000e\u001a\u0004\by\u0010z¨\u0006Í\u0001"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PostDetailActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "()V", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "alphaOffset", "", "attentionManager", "Lcom/tmall/campus/community/post/manager/AttentionManager;", "getAttentionManager", "()Lcom/tmall/campus/community/post/manager/AttentionManager;", "attentionManager$delegate", "Lkotlin/Lazy;", "clAttention", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getClAttention", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "clAttention$delegate", "clChat", "getClChat", "clChat$delegate", "clPostDetail", "getClPostDetail", "clPostDetail$delegate", "commentAdapter", "Lcom/tmall/campus/community/post/adapter/CommentAdapter;", "commentNumAdapter", "Lcom/tmall/campus/community/post/adapter/CommentNumAdapter;", "etComment", "Landroid/widget/EditText;", "getEtComment", "()Landroid/widget/EditText;", "etComment$delegate", "groupContent", "Landroidx/constraintlayout/widget/Group;", "getGroupContent", "()Landroidx/constraintlayout/widget/Group;", "groupContent$delegate", "handler", "Landroid/os/Handler;", "havanaId", "", "ivBack", "Landroid/widget/ImageView;", "getIvBack", "()Landroid/widget/ImageView;", "ivBack$delegate", "ivGender", "getIvGender", "ivGender$delegate", "ivHeader", "getIvHeader", "ivHeader$delegate", "ivLike", "getIvLike", "ivLike$delegate", "ivMore", "getIvMore", "ivMore$delegate", "lastFollowStatus", "loginUserId", "mapper", "Lcom/tmall/campus/community/post/bean/PostUserInfoMapper;", "getMapper", "()Lcom/tmall/campus/community/post/bean/PostUserInfoMapper;", "mapper$delegate", "outerPostInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "pagLike", "Lorg/libpag/PAGView;", "getPagLike", "()Lorg/libpag/PAGView;", "pagLike$delegate", "postId", "postInfo", "postModuleAdapter", "Lcom/tmall/campus/community/post/adapter/PostModuleAdapter;", AppManifest.OfflineResource.PRELOAD_STRATEGY, "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "getRefreshLayout", "()Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "refreshLayout$delegate", "rvPostDetail", "Landroidx/recyclerview/widget/RecyclerView;", "getRvPostDetail", "()Landroidx/recyclerview/widget/RecyclerView;", "rvPostDetail$delegate", "source", "kotlin.jvm.PlatformType", "tvAttention", "Landroid/widget/TextView;", "getTvAttention", "()Landroid/widget/TextView;", "tvAttention$delegate", "tvCampus", "getTvCampus", "tvCampus$delegate", "tvLikeNum", "getTvLikeNum", "tvLikeNum$delegate", "tvNickName", "getTvNickName", "tvNickName$delegate", "tvPostDetailTitle", "getTvPostDetailTitle", "tvPostDetailTitle$delegate", "videoAutoPlayManager", "Lcom/tmall/common/community/VideoAutoPlayManager;", "getVideoAutoPlayManager", "()Lcom/tmall/common/community/VideoAutoPlayManager;", "videoAutoPlayManager$delegate", "viewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "voteManager", "Lcom/tmall/campus/community/post/manager/VoteManager;", "getVoteManager", "()Lcom/tmall/campus/community/post/manager/VoteManager;", "voteManager$delegate", "checkAndPlayVideo", "", "checkAndPlayVisibleVideo", "getErrorIcon", "", "code", "Lcom/tmall/campus/apicenter/bean/ErrorCode;", "getErrorMsg", "getErrorTip", "getLayoutId", "getTrackPageName", "initAdapter", "initComments", WeexContainerFragment.KEY_INIT_DATA, "initView", "insertNewComment", "parentId", "refId", "refUser", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "commentId", "content", "audioMediaInfo", "Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "mentionList", "", "Lcom/tmall/campus/ui/bean/MentionUser;", "likePost", "isDoubleClick", "", "makeAttention", "followStatus", "makeDownLoadView", "status", "progress", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "makeFlowerRankInfo", "flowerRankInfo", "Lcom/tmall/campus/ui/bean/FlowerRankInfo;", "makeVote", "voteId", "voteOptionId", MessageID.onDestroy, "onFailRetry", "onLoad", "onMoreClicked", "onNewIntent", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", MessageID.onPause, "onSharePost", "playLikePag", "refresh", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDataChange", "registerListeners", "sendFlower", "id", "sendFlowerFromDialog", "setStatusBar", "showFlowerBoard", "showPostNotFound", "showPublicAndDeleteDialog", "showShareAndReportDialog", "startWork", "stopRefresh", "updateAttentionView", "updateChatEntrance", "updateCommentNum", "plus", "childCount", "updateData", "data", "updateFollowView", "updateLikeNum", "like", "updateLikeStatus", "isClick", "updateTitleBar", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailActivity.kt\ncom/tmall/campus/community/post/ui/PostDetailActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,908:1\n1#2:909\n1855#3,2:910\n*S KotlinDebug\n*F\n+ 1 PostDetailActivity.kt\ncom/tmall/campus/community/post/ui/PostDetailActivity\n*L\n295#1:910,2\n*E\n"})
public final class PostDetailActivity extends BaseActivity implements TrailingLoadStateAdapter.OnTrailingListener, AttentionCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static boolean isPlusCommentNum;
    public QuickAdapterHelper adapterHelper;
    public CommentAdapter commentAdapter;
    public CommentNumAdapter commentNumAdapter;

    @Nullable
    public Handler handler;

    @Nullable
    public String havanaId;

    @Nullable
    public String lastFollowStatus;

    @Nullable
    public String loginUserId;

    @Nullable
    public PostInfo outerPostInfo;

    @Nullable
    public String postId;

    @Nullable
    public PostInfo postInfo;
    public PostModuleAdapter postModuleAdapter;

    @Nullable
    public String preload;
    public final String source = PostDetailActivity.class.getSimpleName();

    /* JADX INFO: renamed from: refreshLayout$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy refreshLayout = LazyKt__LazyJVMKt.lazy(new Function0<SmartRefreshLayout>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$refreshLayout$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SmartRefreshLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.refresh_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SmartRefreshLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivBack$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivBack = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$ivBack$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_back);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivMore$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivMore = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$ivMore$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_more);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvPostDetailTitle$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvPostDetailTitle = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$tvPostDetailTitle$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_post_detail_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clPostDetail$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clPostDetail = LazyKt__LazyJVMKt.lazy(new Function0<ConstraintLayout>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$clPostDetail$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ConstraintLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_post_detail);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ConstraintLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivHeader$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivHeader = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$ivHeader$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvNickName$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvNickName = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$tvNickName$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_nikename);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivGender$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivGender = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$ivGender$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_gender);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvCampus$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvCampus = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$tvCampus$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_campus);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clAttention$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clAttention = LazyKt__LazyJVMKt.lazy(new Function0<ConstraintLayout>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$clAttention$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ConstraintLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_attention);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ConstraintLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvAttention$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvAttention = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$tvAttention$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_attention);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: rvPostDetail$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rvPostDetail = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$rvPostDetail$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.rv_post_detail);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: etComment$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy etComment = LazyKt__LazyJVMKt.lazy(new Function0<EditText>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$etComment$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final EditText invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.et_comment);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (EditText) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivLike$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivLike = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$ivLike$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_like);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clChat$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clChat = LazyKt__LazyJVMKt.lazy(new Function0<ConstraintLayout>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$clChat$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ConstraintLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_input_chat);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ConstraintLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: groupContent$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy groupContent = LazyKt__LazyJVMKt.lazy(new Function0<Group>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$groupContent$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Group invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.group_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (Group) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: pagLike$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy pagLike = LazyKt__LazyJVMKt.lazy(new Function0<PAGView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$pagLike$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PAGView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.pag_like);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (PAGView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvLikeNum$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvLikeNum = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$tvLikeNum$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_like_num);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: mapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mapper = LazyKt__LazyJVMKt.lazy(new Function0<PostUserInfoMapper>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$mapper$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PostUserInfoMapper invoke() {
            return new PostUserInfoMapper();
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PostViewModel invoke() {
            return (PostViewModel) new ViewModelProvider(this.this$0).get(PostViewModel.class);
        }
    });

    /* JADX INFO: renamed from: attentionManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy attentionManager = LazyKt__LazyJVMKt.lazy(new Function0<AttentionManager>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$attentionManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AttentionManager invoke() {
            PostDetailActivity postDetailActivity = this.this$0;
            return new AttentionManager(postDetailActivity, postDetailActivity);
        }
    });

    /* JADX INFO: renamed from: voteManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy voteManager = LazyKt__LazyJVMKt.lazy(new Function0<VoteManager>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$voteManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VoteManager invoke() {
            return new VoteManager(this.this$0);
        }
    });

    /* JADX INFO: renamed from: videoAutoPlayManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy videoAutoPlayManager = LazyKt__LazyJVMKt.lazy(new Function0<VideoAutoPlayManager>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$videoAutoPlayManager$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VideoAutoPlayManager invoke() {
            return new VideoAutoPlayManager();
        }
    });
    public final float alphaOffset = Resource.getDimens(R$dimen.dp_60);

    public static final /* synthetic */ void access$checkAndPlayVideo(PostDetailActivity postDetailActivity) {
        postDetailActivity.checkAndPlayVideo();
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SmartRefreshLayout getRefreshLayout() {
        return (SmartRefreshLayout) this.refreshLayout.getValue();
    }

    private final ImageView getIvBack() {
        return (ImageView) this.ivBack.getValue();
    }

    public final ImageView getIvMore() {
        return (ImageView) this.ivMore.getValue();
    }

    public final TextView getTvPostDetailTitle() {
        return (TextView) this.tvPostDetailTitle.getValue();
    }

    public final ConstraintLayout getClPostDetail() {
        return (ConstraintLayout) this.clPostDetail.getValue();
    }

    public final ImageView getIvHeader() {
        return (ImageView) this.ivHeader.getValue();
    }

    private final TextView getTvNickName() {
        return (TextView) this.tvNickName.getValue();
    }

    public final ImageView getIvGender() {
        return (ImageView) this.ivGender.getValue();
    }

    public final TextView getTvCampus() {
        return (TextView) this.tvCampus.getValue();
    }

    public final ConstraintLayout getClAttention() {
        return (ConstraintLayout) this.clAttention.getValue();
    }

    private final TextView getTvAttention() {
        return (TextView) this.tvAttention.getValue();
    }

    public final RecyclerView getRvPostDetail() {
        return (RecyclerView) this.rvPostDetail.getValue();
    }

    public final EditText getEtComment() {
        return (EditText) this.etComment.getValue();
    }

    public final ImageView getIvLike() {
        return (ImageView) this.ivLike.getValue();
    }

    public final ConstraintLayout getClChat() {
        return (ConstraintLayout) this.clChat.getValue();
    }

    public final Group getGroupContent() {
        return (Group) this.groupContent.getValue();
    }

    public final PAGView getPagLike() {
        return (PAGView) this.pagLike.getValue();
    }

    public final TextView getTvLikeNum() {
        return (TextView) this.tvLikeNum.getValue();
    }

    public final PostUserInfoMapper getMapper() {
        return (PostUserInfoMapper) this.mapper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    public final AttentionManager getAttentionManager() {
        return (AttentionManager) this.attentionManager.getValue();
    }

    public final VoteManager getVoteManager() {
        return (VoteManager) this.voteManager.getValue();
    }

    public final VideoAutoPlayManager getVideoAutoPlayManager() {
        return (VideoAutoPlayManager) this.videoAutoPlayManager.getValue();
    }

    /* JADX INFO: compiled from: PostDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PostDetailActivity$Companion;", "", "()V", "LIKE_POST_PAG", "", "VALUE_TRUE", "isPlusCommentNum", "", "()Z", "setPlusCommentNum", "(Z)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final boolean isPlusCommentNum() {
            return PostDetailActivity.isPlusCommentNum;
        }

        public final void setPlusCommentNum(boolean z) {
            PostDetailActivity.isPlusCommentNum = z;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_post_detail;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        this.postId = getIntent().getStringExtra("postId");
        this.preload = getIntent().getStringExtra(AppManifest.OfflineResource.PRELOAD_STRATEGY);
        Serializable serializableExtra = getIntent().getSerializableExtra("postInfo");
        this.outerPostInfo = serializableExtra instanceof PostInfo ? (PostInfo) serializableExtra : null;
        this.loginUserId = DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync());
        String str = this.postId;
        if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
            BaseActivity.showErrorView$default(this, R$drawable.ic_post_not_found, null, Resource.getString(R$string.post_not_found), false, 10, null);
        } else {
            hideErrorView();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        setStatusBar();
        initComments();
        registerDataChange();
        String str = this.postId;
        if (str != null) {
            CommentHelper.handleInputClick$default(new CommentHelper(this, null, 2, 0 == true ? 1 : 0), getEtComment(), str, null, 4, null);
        }
        registerListeners();
    }

    private final void setStatusBar() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailActivity$onMoreClicked$1 */
    /* JADX INFO: compiled from: PostDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailActivity$onMoreClicked$1", m86453f = "PostDetailActivity.kt", m86454i = {}, m86455l = {185}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C218291(Continuation<? super C218291> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailActivity.this.new C218291(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                final PostDetailActivity postDetailActivity = PostDetailActivity.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.onMoreClicked.1.1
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
                        PostUserInfo user;
                        PostInfo postInfo = postDetailActivity.postInfo;
                        if (Intrinsics.areEqual((postInfo == null || (user = postInfo.getUser()) == null) ? null : user.getId(), DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync()))) {
                            postDetailActivity.showPublicAndDeleteDialog();
                        } else {
                            postDetailActivity.showShareAndReportDialog();
                        }
                    }
                };
                this.label = 1;
                if (postDetailUtils.verifyLogin(true, function0, this) == coroutine_suspended) {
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

    public final void onMoreClicked() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C218291(null), 2, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void showPublicAndDeleteDialog() {
        String status;
        PostInfo postInfo = this.postInfo;
        PublicAndDeletePostBottomDialog publicAndDeletePostBottomDialogNewInstance = PublicAndDeletePostBottomDialog.INSTANCE.newInstance(postInfo != null ? postInfo.isPublic() : false);
        publicAndDeletePostBottomDialogNewInstance.setOnPublicListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$showPublicAndDeleteDialog$1$1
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
                PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                PostDetailActivity postDetailActivity = this.this$0;
                PostOperate postOperate = PostOperate.MAKE_PUBLIC;
                String str = postDetailActivity.postId;
                Long longOrNull = str != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(str) : null;
                final PostDetailActivity postDetailActivity2 = this.this$0;
                postDetailUtils.showPublicOrDeleteDialog(postDetailActivity, postOperate, longOrNull, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$showPublicAndDeleteDialog$1$1.1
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
                        PostInfo postInfo2 = postDetailActivity2.postInfo;
                        if (postInfo2 != null) {
                            postInfo2.setTeamStatus("1");
                        }
                        PostModuleAdapter postModuleAdapter = postDetailActivity2.postModuleAdapter;
                        if (postModuleAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
                            postModuleAdapter = null;
                        }
                        postModuleAdapter.setItem(postDetailActivity2.postInfo);
                    }
                });
            }
        });
        publicAndDeletePostBottomDialogNewInstance.setOnDeleteListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$showPublicAndDeleteDialog$1$2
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
                PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                PostDetailActivity postDetailActivity = this.this$0;
                PostOperate postOperate = PostOperate.DELETE;
                String str = postDetailActivity.postId;
                Long longOrNull = str != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(str) : null;
                final PostDetailActivity postDetailActivity2 = this.this$0;
                postDetailUtils.showPublicOrDeleteDialog(postDetailActivity, postOperate, longOrNull, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$showPublicAndDeleteDialog$1$2.1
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
                        String str2 = postDetailActivity2.postId;
                        if (str2 != null) {
                            LiveEventBus.send$default(LiveEventBus.INSTANCE, new DeletePostEvent(str2), false, false, 4, null);
                        }
                        ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.delete_success), 0, 2, null);
                        postDetailActivity2.finish();
                    }
                });
            }
        });
        publicAndDeletePostBottomDialogNewInstance.setOnSharePostListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$showPublicAndDeleteDialog$1$3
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
                this.this$0.onSharePost();
            }
        });
        IntRange intRange = new IntRange(0, 1);
        PostInfo postInfo2 = this.postInfo;
        Integer intOrNull = (postInfo2 == null || (status = postInfo2.getStatus()) == null) ? null : StringsKt__StringNumberConversionsKt.toIntOrNull(status);
        if (intOrNull == null || !intRange.contains(intOrNull.intValue())) {
            PostInfo postInfo3 = this.postInfo;
            if (Intrinsics.areEqual(postInfo3 != null ? postInfo3.getTeamStatus() : null, "1")) {
                publicAndDeletePostBottomDialogNewInstance.setFirstItemVisibility(8);
            }
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        publicAndDeletePostBottomDialogNewInstance.show(supportFragmentManager, "PublicAndDeletePostBottomDialog");
    }

    public final void showShareAndReportDialog() {
        PostInfo postInfo = this.postInfo;
        boolean zIsPublic = postInfo != null ? postInfo.isPublic() : false;
        PostInfo postInfo2 = this.postInfo;
        ShareAndReportBottomDialog shareAndReportBottomDialogNewInstance$default = ShareAndReportBottomDialog.Companion.newInstance$default(ShareAndReportBottomDialog.INSTANCE, zIsPublic, !((postInfo2 != null ? postInfo2.getPaidContent() : null) != null), false, 4, null);
        shareAndReportBottomDialogNewInstance$default.setOnShareListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$showShareAndReportDialog$1$1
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
                this.this$0.onSharePost();
            }
        });
        shareAndReportBottomDialogNewInstance$default.setOnReportListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$showShareAndReportDialog$1$2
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
                PostUserInfo user;
                PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                PostDetailActivity postDetailActivity = this.this$0;
                PostInfo postInfo3 = postDetailActivity.postInfo;
                postDetailUtils.reportUserPost(postDetailActivity, (postInfo3 == null || (user = postInfo3.getUser()) == null) ? null : user.getId(), this.this$0.postId);
            }
        });
        shareAndReportBottomDialogNewInstance$default.setOnSendFlowerListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$showShareAndReportDialog$1$3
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
                this.this$0.sendFlowerFromDialog();
                Logger.viewClick$default(Logger.INSTANCE, "page_zdz_pagedetail", BlockEnum.PAGEDETAIL_SEND_FLOWER.getBlock(), null, 4, null);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        shareAndReportBottomDialogNewInstance$default.show(supportFragmentManager, "ShareAndReportBottomDialog");
    }

    public final void sendFlowerFromDialog() {
        String str;
        String str2 = this.postId;
        if (str2 == null || (str = this.havanaId) == null) {
            return;
        }
        sendFlower(str2, str);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailActivity$showFlowerBoard$1 */
    /* JADX INFO: compiled from: PostDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C218401 extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $havanaId;
        final /* synthetic */ String $id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218401(String str, String str2) {
            super(0);
            this.$id = str;
            this.$havanaId = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PostDetailActivity postDetailActivity = PostDetailActivity.this;
            Handler handler = new Handler(Looper.getMainLooper());
            final PostDetailActivity postDetailActivity2 = PostDetailActivity.this;
            final String str = this.$id;
            final String str2 = this.$havanaId;
            handler.postDelayed(new Runnable() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$showFlowerBoard$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PostDetailActivity.C218401.invoke$lambda$1$lambda$0(postDetailActivity2, str, str2);
                }
            }, 100L);
            postDetailActivity.handler = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$1$lambda$0(PostDetailActivity this$0, String id, String havanaId) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(id, "$id");
            Intrinsics.checkNotNullParameter(havanaId, "$havanaId");
            this$0.sendFlower(id, havanaId);
        }
    }

    public final void showFlowerBoard(String id, String havanaId) {
        FlowerRankDialog flowerRankDialogNewInstance = FlowerRankDialog.INSTANCE.newInstance(FlowerBizType.DZ_POST.getType(), id, new C218401(id, havanaId));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        flowerRankDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final void sendFlower(String id, String havanaId) {
        String strIsOneself;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null && (strIsOneself = postInfo.isOneself()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE)) {
            ToastUtils.showToast$default(Resource.getString(R$string.not_send_flower_to_oneself), 0, 2, null);
        } else {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C218391(id, havanaId, null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailActivity$sendFlower$1 */
    /* JADX INFO: compiled from: PostDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailActivity$sendFlower$1", m86453f = "PostDetailActivity.kt", m86454i = {}, m86455l = {257}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $havanaId;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218391(String str, String str2, Continuation<? super C218391> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$havanaId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailActivity.this.new C218391(this.$id, this.$havanaId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostUtils postUtils = PostUtils.INSTANCE;
                final PostDetailActivity postDetailActivity = PostDetailActivity.this;
                final String str = this.$id;
                final String str2 = this.$havanaId;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.sendFlower.1.1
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
                        FragmentManager supportFragmentManager = postDetailActivity.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        sendFlowerDialogNewInstance$default.show(supportFragmentManager, (String) null);
                    }
                };
                this.label = 1;
                if (PostUtils.checkSendFlower$default(postUtils, postDetailActivity, null, function0, this, 2, null) == coroutine_suspended) {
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

    public final void makeAttention(String havanaId, String followStatus) {
        PostUserInfo user;
        if (this.postModuleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        }
        PostInfo postInfo = this.postInfo;
        PostModuleAdapter postModuleAdapter = null;
        if (Intrinsics.areEqual((postInfo == null || (user = postInfo.getUser()) == null) ? null : user.getId(), havanaId)) {
            PostInfo postInfo2 = this.postInfo;
            PostUserInfo user2 = postInfo2 != null ? postInfo2.getUser() : null;
            if (user2 != null) {
                user2.setFollowedStatus(followStatus);
            }
            PostModuleAdapter postModuleAdapter2 = this.postModuleAdapter;
            if (postModuleAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
            } else {
                postModuleAdapter = postModuleAdapter2;
            }
            postModuleAdapter.setItem(this.postInfo);
        }
    }

    public final void makeFlowerRankInfo(String postId, FlowerRankInfo flowerRankInfo) {
        if (this.postModuleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        }
        PostInfo postInfo = this.postInfo;
        PostModuleAdapter postModuleAdapter = null;
        if (!Intrinsics.areEqual(postInfo != null ? postInfo.getId() : null, postId) || flowerRankInfo == null) {
            return;
        }
        PostInfo postInfo2 = this.postInfo;
        if (postInfo2 != null) {
            postInfo2.setPointLeaderboard(flowerRankInfo);
        }
        PostModuleAdapter postModuleAdapter2 = this.postModuleAdapter;
        if (postModuleAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        } else {
            postModuleAdapter = postModuleAdapter2;
        }
        postModuleAdapter.setItem(this.postInfo);
    }

    public final void makeDownLoadView(String postId, String status, Integer progress) {
        if (this.postModuleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        }
        PostInfo postInfo = this.postInfo;
        RecyclerView.Adapter adapter = null;
        if (Intrinsics.areEqual(postInfo != null ? postInfo.getId() : null, postId)) {
            PostModuleAdapter postModuleAdapter = this.postModuleAdapter;
            if (postModuleAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
            } else {
                adapter = postModuleAdapter;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_download_file", new DownloadInfo(postId, status, progress));
            Unit unit = Unit.INSTANCE;
            adapter.notifyItemChanged(0, bundle);
        }
    }

    public final void makeVote(String postId, String voteId, String voteOptionId) {
        PostInfo postInfo;
        PostInfo.Vote vote;
        List<PostInfo.VoteOptions> voteOptions;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        if (this.postModuleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        }
        PostInfo postInfo2 = this.postInfo;
        if (!Intrinsics.areEqual(postInfo2 != null ? postInfo2.getId() : null, postId) || (postInfo = this.postInfo) == null || (vote = postInfo.getVote()) == null) {
            return;
        }
        List<PostInfo.VoteOptions> voteOptions2 = vote.getVoteOptions();
        if ((voteOptions2 == null || getVoteManager().isAllowVote(voteOptions2)) && (voteOptions = vote.getVoteOptions()) != null) {
            for (PostInfo.VoteOptions voteOptions3 : voteOptions) {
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
                        PostModuleAdapter postModuleAdapter = this.postModuleAdapter;
                        if (postModuleAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
                            postModuleAdapter = null;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("key_vote", voteOptionId);
                        Unit unit = Unit.INSTANCE;
                        postModuleAdapter.notifyItemChanged(0, bundle);
                    }
                }
            }
        }
    }

    public final void onSharePost() {
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            new PostShareHelper(this, postInfo).onSharePost();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopRefresh() {
        getRefreshLayout().finishRefresh();
    }

    public final void initComments() {
        getRefreshLayout().setRefreshHeader(new PostRefreshHeader(this));
        initAdapter();
        PostViewModel viewModel = getViewModel();
        CommentAdapter commentAdapter = this.commentAdapter;
        if (commentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter = null;
        }
        viewModel.setCommentAdapter(commentAdapter);
        MutableLiveData<LoadState> loadState = viewModel.getLoadState();
        final Function1<LoadState, Unit> function1 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initComments$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoadState loadState2) {
                invoke2(loadState2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LoadState loadState2) {
                this.this$0.hideLoading();
                this.this$0.stopRefresh();
                QuickAdapterHelper quickAdapterHelper = this.this$0.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                Intrinsics.checkNotNull(loadState2);
                quickAdapterHelper.setTrailingLoadState(loadState2);
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.initComments$lambda$14$lambda$13(function1, obj);
            }
        });
        viewModel.setOnLoadingAnimStart(new PostDetailActivity$initComments$1$2(this));
        getRvPostDetail().setLayoutManager(new LinearLayoutManager(this));
    }

    public static final void initComments$lambda$14$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initAdapter() {
        CommentAdapter commentAdapter = new CommentAdapter();
        this.commentAdapter = commentAdapter;
        commentAdapter.setStateViewLayout(this, R$layout.layout_empty_comment);
        final PostModuleAdapter postModuleAdapter = new PostModuleAdapter();
        postModuleAdapter.setOnAvatarClickListener(new Function2<Boolean, String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initAdapter$1$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, String str) {
                invoke(bool.booleanValue(), str);
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, @NotNull String userId) {
                Intrinsics.checkNotNullParameter(userId, "userId");
                PostDetailUtils.goProfilePostPage$default(PostDetailUtils.INSTANCE, this.this$0, z, userId, null, 8, null);
            }
        });
        postModuleAdapter.setOnDoubleClick(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initAdapter$1$2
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
                this.this$0.likePost(true);
            }
        });
        postModuleAdapter.setOnFollowListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initAdapter$1$3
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
            public final void invoke2(@NotNull String str, @NotNull String followStatus) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                String str2 = this.this$0.havanaId;
                if (str2 != null) {
                    this.this$0.getAttentionManager().postAttention(str2, followStatus, FollowChannal.POST_DETAIL);
                }
            }
        });
        postModuleAdapter.setOnGuideUpgradeListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initAdapter$1$4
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
                PostDetailUtils.INSTANCE.showUpgrade(this.this$0);
            }
        });
        postModuleAdapter.setOnVoteOptionClickListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initAdapter$1$5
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
                if (str == null || StringsKt__StringsJVMKt.isBlank(str) || str2 == null || StringsKt__StringsJVMKt.isBlank(str2) || str3 == null || StringsKt__StringsJVMKt.isBlank(str3)) {
                    return;
                }
                this.this$0.getVoteManager().postVote(str, str2, str3);
            }
        });
        postModuleAdapter.setOnJumpToProfileListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initAdapter$1$6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                ((Request) DRouter.build("/user/profile").putExtra("uid", id)).start(postModuleAdapter.getContext());
            }
        });
        postModuleAdapter.setOnSendFlowerListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initAdapter$1$7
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
            public final void invoke2(@NotNull String id, @NotNull String havanaId) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(havanaId, "havanaId");
                this.this$0.sendFlower(id, havanaId);
                Logger.viewClick$default(Logger.INSTANCE, "page_zdz_pagedetail", BlockEnum.PAGEDETAIL_RESEND_FLOWER.getBlock(), null, 4, null);
            }
        });
        postModuleAdapter.setOnShowFlowerBoardListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initAdapter$1$8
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
            public final void invoke2(@NotNull String id, @NotNull String havanaId) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(havanaId, "havanaId");
                this.this$0.showFlowerBoard(id, havanaId);
            }
        });
        postModuleAdapter.setOnLinkTagClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initAdapter$1$9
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
                CommunityUtils.INSTANCE.navigate(this.this$0, url);
            }
        });
        postModuleAdapter.setOnSpecialLinkClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initAdapter$1$10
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
                CommunityUtils.INSTANCE.navigate(this.this$0, url);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        postModuleAdapter.setFragmentManager(supportFragmentManager);
        this.postModuleAdapter = postModuleAdapter;
        this.commentNumAdapter = new CommentNumAdapter();
        CommentAdapter commentAdapter2 = this.commentAdapter;
        CommentAdapter commentAdapter3 = null;
        if (commentAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter2 = null;
        }
        QuickAdapterHelper quickAdapterHelperBuild = new QuickAdapterHelper.Builder(commentAdapter2).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false, 1, null)).setTrailingLoadStateAdapter(this).build();
        this.adapterHelper = quickAdapterHelperBuild;
        if (quickAdapterHelperBuild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelperBuild = null;
        }
        PostModuleAdapter postModuleAdapter2 = this.postModuleAdapter;
        if (postModuleAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
            postModuleAdapter2 = null;
        }
        quickAdapterHelperBuild.addBeforeAdapter(0, postModuleAdapter2);
        QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
        if (quickAdapterHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelper = null;
        }
        CommentNumAdapter commentNumAdapter = this.commentNumAdapter;
        if (commentNumAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentNumAdapter");
            commentNumAdapter = null;
        }
        quickAdapterHelper.addBeforeAdapter(1, commentNumAdapter);
        RecyclerView rvPostDetail = getRvPostDetail();
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelper2 = null;
        }
        rvPostDetail.setAdapter(quickAdapterHelper2.getMAdapter());
        CommentAdapter commentAdapter4 = this.commentAdapter;
        if (commentAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter4 = null;
        }
        commentAdapter4.setOnReplyShowClickListener(new Function1<PostInfo.Comment, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.initAdapter.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostInfo.Comment comment) {
                invoke2(comment);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PostInfo.Comment it) {
                PostUserInfo user;
                Intrinsics.checkNotNullParameter(it, "it");
                CommentDetailsDialog commentDetailsDialog = new CommentDetailsDialog();
                Bundle bundle = new Bundle();
                bundle.putSerializable("mainComment", it);
                bundle.putSerializable("postId", PostDetailActivity.this.postId);
                bundle.putSerializable("postInfo", PostDetailActivity.this.postInfo);
                PostInfo postInfo = PostDetailActivity.this.postInfo;
                bundle.putSerializable("postUserId", (postInfo == null || (user = postInfo.getUser()) == null) ? null : user.getId());
                commentDetailsDialog.setArguments(bundle);
                FragmentManager supportFragmentManager2 = PostDetailActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                commentDetailsDialog.show(supportFragmentManager2, "ShowReplyDetails");
            }
        });
        CommentAdapter commentAdapter5 = this.commentAdapter;
        if (commentAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
        } else {
            commentAdapter3 = commentAdapter5;
        }
        commentAdapter3.updatePostId(this.postId);
    }

    private final void registerListeners() {
        ViewExtensionsKt.setOnThrottleClickListener(getIvBack(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.registerListeners.1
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
                PostDetailActivity.this.finish();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getIvMore(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.registerListeners.2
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
                PostDetailActivity.this.onMoreClicked();
            }
        });
        getRefreshLayout().setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda1
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                PostDetailActivity.registerListeners$lambda$16(this.f$0, refreshLayout);
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getClChat(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.registerListeners.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailActivity$registerListeners$4$1, reason: invalid class name */
            /* JADX INFO: compiled from: PostDetailActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailActivity$registerListeners$4$1", m86453f = "PostDetailActivity.kt", m86454i = {}, m86455l = {416}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nPostDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailActivity.kt\ncom/tmall/campus/community/post/ui/PostDetailActivity$registerListeners$4$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,908:1\n1#2:909\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ PostDetailActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PostDetailActivity postDetailActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = postDetailActivity;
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
                    PostUserInfo user;
                    String id;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        PostInfo postInfo = this.this$0.postInfo;
                        if (postInfo != null && (user = postInfo.getUser()) != null && (id = user.getId()) != null) {
                            PostDetailActivity postDetailActivity = this.this$0;
                            PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                            PostInfo postInfo2 = postDetailActivity.postInfo;
                            this.label = 1;
                            if (postDetailUtils.doChat(postDetailActivity, id, postInfo2, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Logger.viewClick$default(Logger.INSTANCE, "page_zdz_pagedetail", BlockEnum.COMMUNITY_ITEM_CHAT.getBlock(), null, 4, null);
                CoroutineExtensionsKt.launch$default((AppCompatActivity) PostDetailActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(PostDetailActivity.this, null), 2, (Object) null);
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getIvLike(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.registerListeners.5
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
                Logger.viewClick$default(Logger.INSTANCE, "page_zdz_pagedetail", BlockEnum.COMMUNITY_ITEM_PRAISE.getBlock(), null, 4, null);
                PostDetailActivity.likePost$default(PostDetailActivity.this, false, 1, null);
            }
        });
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(LoginAction.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.registerListeners$lambda$17(this.f$0, (LoginAction) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentDeleteEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.registerListeners$lambda$18(this.f$0, (CommentDeleteEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentAddEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.registerListeners$lambda$19(this.f$0, (CommentAddEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentPraiseEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.registerListeners$lambda$20(this.f$0, (CommentPraiseEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(AttentionEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.registerListeners$lambda$21(this.f$0, (AttentionEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(VoteEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.registerListeners$lambda$22(this.f$0, (VoteEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(LikePostEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.registerListeners$lambda$24(this.f$0, (LikePostEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(DownloadEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.registerListeners$lambda$25(this.f$0, (DownloadEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(FlowerRankInfoEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.registerListeners$lambda$26(this.f$0, (FlowerRankInfoEvent) obj);
            }
        }, 6, null);
        ViewExtensionsKt.setOnThrottleClickListener(getClAttention(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.registerListeners.15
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
                String str = PostDetailActivity.this.havanaId;
                if (str != null) {
                    PostDetailActivity postDetailActivity = PostDetailActivity.this;
                    postDetailActivity.getAttentionManager().postAttention(str, postDetailActivity.lastFollowStatus, FollowChannal.POST_DETAIL);
                }
            }
        });
        getRvPostDetail().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.registerListeners.16
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                float fComputeVerticalScrollOffset = PostDetailActivity.this.getRvPostDetail().computeVerticalScrollOffset();
                PostDetailActivity.this.getTvPostDetailTitle().setAlpha(1 - (fComputeVerticalScrollOffset / (PostDetailActivity.this.alphaOffset / 2)));
                PostDetailActivity.this.getClPostDetail().setAlpha(fComputeVerticalScrollOffset / PostDetailActivity.this.alphaOffset);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == 0) {
                    PostDetailActivity.this.checkAndPlayVisibleVideo();
                }
            }
        });
    }

    public static final void registerListeners$lambda$16(PostDetailActivity this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new PostDetailActivity$registerListeners$3$1(this$0, null), 2, (Object) null);
    }

    public static final void registerListeners$lambda$17(PostDetailActivity this$0, LoginAction loginAction) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new PostDetailActivity$registerListeners$6$1(loginAction, this$0, null), 2, (Object) null);
    }

    public static final void registerListeners$lambda$18(PostDetailActivity this$0, CommentDeleteEvent commentDeleteEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Integer childCount = commentDeleteEvent.getChildCount();
        this$0.updateCommentNum(false, childCount != null ? childCount.intValue() : 0);
        CommentAdapter commentAdapter = this$0.commentAdapter;
        if (commentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter = null;
        }
        commentAdapter.deleteCommentById(String.valueOf(commentDeleteEvent.getCommentId()));
    }

    public static final void registerListeners$lambda$19(PostDetailActivity this$0, CommentAddEvent commentAddEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.insertNewComment(commentAddEvent.getParentCommentId(), commentAddEvent.getRefCommentId(), commentAddEvent.getRefUser(), commentAddEvent.getCommentId(), commentAddEvent.getContent(), commentAddEvent.getAudioMediaInfo(), commentAddEvent.getMentionList());
    }

    public static final void registerListeners$lambda$20(PostDetailActivity this$0, CommentPraiseEvent commentPraiseEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CommentAdapter commentAdapter = this$0.commentAdapter;
        if (commentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter = null;
        }
        commentAdapter.updateCommentPraiseStatus(commentPraiseEvent.getCommentId(), commentPraiseEvent.getIsPraise());
    }

    public static final void registerListeners$lambda$21(PostDetailActivity this$0, AttentionEvent attentionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeAttention(attentionEvent.getHavanaId(), attentionEvent.getFollowStatus());
    }

    public static final void registerListeners$lambda$22(PostDetailActivity this$0, VoteEvent voteEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeVote(voteEvent.getPostId(), voteEvent.getVoteId(), voteEvent.getVoteOptionId());
    }

    public static final void registerListeners$lambda$24(PostDetailActivity this$0, LikePostEvent likePostEvent) {
        PostInfo postInfo;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(this$0.source, likePostEvent.getSource()) || (postInfo = this$0.postInfo) == null || !Intrinsics.areEqual(postInfo.getId(), likePostEvent.getId())) {
            return;
        }
        postInfo.setPraise(String.valueOf(likePostEvent.isPraise()));
        postInfo.setPraiseCount(likePostEvent.getPraiseCount());
        this$0.updateLikeStatus(false);
    }

    public static final void registerListeners$lambda$25(PostDetailActivity this$0, DownloadEvent downloadEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeDownLoadView(downloadEvent.getFileId(), downloadEvent.getStatus(), downloadEvent.getProgress());
    }

    public static final void registerListeners$lambda$26(PostDetailActivity this$0, FlowerRankInfoEvent flowerRankInfoEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeFlowerRankInfo(flowerRankInfoEvent.getPostId(), flowerRankInfoEvent.getFlowerRankInfo());
    }

    public final void checkAndPlayVisibleVideo() {
        VideoAutoPlayManager.manageAllVideoPlayback$default(getVideoAutoPlayManager(), getRvPostDetail(), null, 2, null);
    }

    private final void registerDataChange() {
        MutableLiveData<BaseResponse<PostInfo>> postDetailInfo = getViewModel().getPostDetailInfo();
        final Function1<BaseResponse<PostInfo>, Unit> function1 = new Function1<BaseResponse<PostInfo>, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailActivity$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: PostDetailActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailActivity$registerDataChange$1$1", m86453f = "PostDetailActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nPostDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailActivity.kt\ncom/tmall/campus/community/post/ui/PostDetailActivity$registerDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,908:1\n1#2:909\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<PostInfo> $response;
                int label;
                final /* synthetic */ PostDetailActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PostDetailActivity postDetailActivity, BaseResponse<PostInfo> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = postDetailActivity;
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
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.stopRefresh();
                        this.this$0.hideLoading();
                        BaseResponse<PostInfo> baseResponse = this.$response;
                        if (baseResponse == null) {
                            return Unit.INSTANCE;
                        }
                        if (baseResponse.getIsSuccessful()) {
                            ViewExtensionsKt.visible(this.this$0.getGroupContent());
                            this.this$0.hideErrorView();
                            this.this$0.updateData(this.$response.getData());
                            if (Intrinsics.areEqual("networkData", this.$response.getMessage())) {
                                RecyclerView rvPostDetail = this.this$0.getRvPostDetail();
                                final PostDetailActivity postDetailActivity = this.this$0;
                                rvPostDetail.post(new Runnable() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$registerDataChange$1$1$$ExternalSyntheticLambda0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        PostDetailActivity.access$checkAndPlayVideo(postDetailActivity);
                                    }
                                });
                            }
                            return Unit.INSTANCE;
                        }
                        ErrorCode code = this.$response.getCode();
                        String value = code != null ? code.getValue() : null;
                        if (!Intrinsics.areEqual(value, Resource.getString(R$string.error_code_post_not_found)) && (this.this$0.getViewModel().hasCache(this.this$0.postId) || this.this$0.outerPostInfo != null)) {
                            return Unit.INSTANCE;
                        }
                        ViewExtensionsKt.gone(this.this$0.getGroupContent());
                        if (Intrinsics.areEqual(value, Resource.getString(R$string.error_code_post_not_found))) {
                            this.this$0.showPostNotFound();
                        } else {
                            String message = this.$response.getMessage();
                            if (message != null) {
                                ToastUtils.showToast$default(message, 0, 2, null);
                            }
                            ErrorCode code2 = this.$response.getCode();
                            if (code2 != null) {
                                PostDetailActivity postDetailActivity2 = this.this$0;
                                postDetailActivity2.showErrorView(postDetailActivity2.getErrorIcon(code2), postDetailActivity2.getErrorMsg(code2), postDetailActivity2.getErrorTip(code2), true);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<PostInfo> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<PostInfo> baseResponse) {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) PostDetailActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(PostDetailActivity.this, baseResponse, null), 2, (Object) null);
            }
        };
        postDetailInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailActivity.registerDataChange$lambda$27(function1, obj);
            }
        });
    }

    public static final void registerDataChange$lambda$27(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void updateData(PostInfo data) {
        if (data == null) {
            return;
        }
        this.postInfo = data;
        PostUserInfo user = data.getUser();
        CommentNumAdapter commentNumAdapter = null;
        this.havanaId = user != null ? user.getId() : null;
        PostUserInfo user2 = data.getUser();
        this.lastFollowStatus = user2 != null ? user2.getFollowedStatus() : null;
        updateTitleBar(data);
        CommentAdapter commentAdapter = this.commentAdapter;
        if (commentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter = null;
        }
        PostUserInfo user3 = data.getUser();
        commentAdapter.updatePostUserId(user3 != null ? user3.getId() : null);
        ViewExtensionsKt.gone(getPagLike());
        updateLikeStatus(false);
        updateChatEntrance();
        PostModuleAdapter postModuleAdapter = this.postModuleAdapter;
        if (postModuleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
            postModuleAdapter = null;
        }
        postModuleAdapter.setItem(data);
        CommentNumAdapter commentNumAdapter2 = this.commentNumAdapter;
        if (commentNumAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentNumAdapter");
        } else {
            commentNumAdapter = commentNumAdapter2;
        }
        commentNumAdapter.setItem(data);
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new PostDetailRefreshEvent(data), false, false, 4, null);
    }

    public final void updateTitleBar(PostInfo data) {
        String socialAuthType;
        PostUserInfo user = data.getUser();
        if (user != null) {
            String avatarUrl = user.getAvatarUrl();
            String defaultAvatar = (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) ? UserCenter.INSTANCE.getDefaultAvatar() : user.getAvatarUrl();
            if (defaultAvatar != null) {
                ImageViewExtensionsKt.load(getIvHeader(), defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : true, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            String campusNickName = user.getCampusNickName();
            if (campusNickName != null) {
                getTvNickName().setText(campusNickName);
            }
            TextViewExtensionsKt.applyVipNicknameStyle(getTvNickName(), user.getVipType());
            String campusName = user.getCampusName();
            if (campusName == null || StringsKt__StringsJVMKt.isBlank(campusName)) {
                ViewExtensionsKt.gone(getTvCampus());
            } else {
                ViewExtensionsKt.visible(getTvCampus());
                getTvCampus().setText(user.getCampusName());
            }
            String sex = user.getSex();
            if (sex != null) {
                if (Intrinsics.areEqual(sex, "0")) {
                    ViewExtensionsKt.visible(getIvGender());
                    getIvGender().setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_gender_woman);
                } else if (Intrinsics.areEqual(sex, "1")) {
                    ViewExtensionsKt.visible(getIvGender());
                    getIvGender().setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_gender_man);
                } else {
                    ViewExtensionsKt.gone(getIvGender());
                }
            }
            if (Intrinsics.areEqual(user.getSocialAuthStatus(), AuthStatus.AUTHENTICATED.getValue()) && (socialAuthType = user.getSocialAuthType()) != null && !StringsKt__StringsJVMKt.isBlank(socialAuthType)) {
                ViewExtensionsKt.visible(getIvGender());
                SocialAuthMarkUtil.setImageConfig$default(SocialAuthMarkUtil.INSTANCE, getIvGender(), user.getSocialAuthType(), false, 4, null);
            }
            String followedStatus = user.getFollowedStatus();
            if (followedStatus != null) {
                updateAttentionView(followedStatus);
            }
        }
    }

    public final void updateAttentionView(String status) {
        if (Intrinsics.areEqual(status, FollowStatus.UNKNOWN.getStatus())) {
            if (!UserCenter.INSTANCE.isLoginSync()) {
                ViewExtensionsKt.visible(getClAttention());
                ConstraintLayout clAttention = getClAttention();
                Resource resource = Resource.INSTANCE;
                clAttention.setBackground(resource.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attention));
                getTvAttention().setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attention));
                getTvAttention().setTextColor(resource.getColor(R$color.ct_official_tag));
                return;
            }
            ViewExtensionsKt.gone(getClAttention());
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.FOLLOWED.getStatus())) {
            ViewExtensionsKt.visible(getClAttention());
            ConstraintLayout clAttention2 = getClAttention();
            Resource resource2 = Resource.INSTANCE;
            clAttention2.setBackground(resource2.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attentioned));
            getTvAttention().setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attentioned));
            getTvAttention().setTextColor(resource2.getColor(R$color.color_BFBFBF));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.UNFOLLOW.getStatus())) {
            ViewExtensionsKt.visible(getClAttention());
            ConstraintLayout clAttention3 = getClAttention();
            Resource resource3 = Resource.INSTANCE;
            clAttention3.setBackground(resource3.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attention));
            getTvAttention().setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attention));
            getTvAttention().setTextColor(resource3.getColor(R$color.ct_official_tag));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.FANS_FOLLOWED.getStatus())) {
            ViewExtensionsKt.visible(getClAttention());
            ConstraintLayout clAttention4 = getClAttention();
            Resource resource4 = Resource.INSTANCE;
            clAttention4.setBackground(resource4.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attention));
            getTvAttention().setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attention_back));
            getTvAttention().setTextColor(resource4.getColor(R$color.ct_official_tag));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.ALL_FOLLOWED.getStatus())) {
            ViewExtensionsKt.visible(getClAttention());
            ConstraintLayout clAttention5 = getClAttention();
            Resource resource5 = Resource.INSTANCE;
            clAttention5.setBackground(resource5.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_post_attentioned));
            getTvAttention().setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_attention_each_other));
            getTvAttention().setTextColor(resource5.getColor(R$color.color_BFBFBF));
        }
    }

    public final void insertNewComment(String parentId, String refId, PostUserInfo refUser, String commentId, String content, PostInfo.AudioMediaInfo audioMediaInfo, List<MentionUser> mentionList) {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
        PostInfo.Comment comment = new PostInfo.Comment(commentId, content, strValueOf, "true", value != null ? getMapper().transform(value, -1) : null, null, "false", "0", parentId, refId, refUser, 0, null, null, audioMediaInfo != null ? CommunitySourceType.AUD.getType() : null, null, audioMediaInfo, null, 131072, null);
        comment.setMentionList(mentionList);
        CommentAdapter commentAdapter = this.commentAdapter;
        if (commentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter = null;
        }
        commentAdapter.insertComment(comment);
        updateCommentNum(true, 0);
    }

    public final void showPostNotFound() {
        String str = this.postId;
        if (str != null) {
            PostDetailCacheHelper.INSTANCE.remove(str);
        }
        showErrorView(R$drawable.ic_post_not_found, null, Resource.getString(R$string.post_not_found), false);
    }

    public final int getErrorIcon(ErrorCode code) {
        if (code == ErrorCode.UNKNOWN) {
            return R$drawable.ic_post_detail_error;
        }
        return ErrorCodeExtensionsKt.getErrorIcon(code);
    }

    public final String getErrorMsg(ErrorCode code) {
        if (code == ErrorCode.UNKNOWN) {
            return null;
        }
        return ErrorCodeExtensionsKt.getErrorMsg(code);
    }

    public final String getErrorTip(ErrorCode code) {
        if (code == ErrorCode.UNKNOWN) {
            return Resource.getString(R$string.comment_common_error);
        }
        return ErrorCodeExtensionsKt.getErrorTip(code);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailActivity$startWork$1 */
    /* JADX INFO: compiled from: PostDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailActivity$startWork$1", m86453f = "PostDetailActivity.kt", m86454i = {0}, m86455l = {700, 701}, m86456m = "invokeSuspend", m86457n = {AdvanceSetting.NETWORK_TYPE}, m86458s = {"J$0"})
    public static final class C218431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        Object L$0;
        int label;

        public C218431(Continuation<? super C218431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailActivity.this.new C218431(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x006e A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Long longOrNull;
            PostDetailActivity postDetailActivity;
            long j;
            PostViewModel viewModel;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = PostDetailActivity.this.postId;
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    postDetailActivity = PostDetailActivity.this;
                    long jLongValue = longOrNull.longValue();
                    PostViewModel viewModel2 = postDetailActivity.getViewModel();
                    String str2 = postDetailActivity.preload;
                    PostInfo postInfo = postDetailActivity.outerPostInfo;
                    this.L$0 = postDetailActivity;
                    this.J$0 = jLongValue;
                    this.label = 1;
                    if (viewModel2.loadFirstPageCache(jLongValue, str2, postInfo, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = jLongValue;
                    viewModel = postDetailActivity.getViewModel();
                    if (postDetailActivity.outerPostInfo == null) {
                    }
                    this.L$0 = null;
                    this.label = 2;
                    if (viewModel.loadFirstPageComment(j, z, this) == coroutine_suspended) {
                    }
                }
            } else if (i == 1) {
                j = this.J$0;
                postDetailActivity = (PostDetailActivity) this.L$0;
                ResultKt.throwOnFailure(obj);
                viewModel = postDetailActivity.getViewModel();
                z = postDetailActivity.outerPostInfo == null;
                this.L$0 = null;
                this.label = 2;
                if (viewModel.loadFirstPageComment(j, z, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C218431(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailActivity$likePost$1 */
    /* JADX INFO: compiled from: PostDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailActivity$likePost$1", m86453f = "PostDetailActivity.kt", m86454i = {}, m86455l = {711, 712, LoginResActions.LoginFailCode.LOGIN_CONTEXT_NULL_EXCEPTION, LoginResActions.LoginFailCode.UMID_TOKEN_NULL}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailActivity.kt\ncom/tmall/campus/community/post/ui/PostDetailActivity$likePost$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,908:1\n1#2:909\n*E\n"})
    public static final class C218261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isDoubleClick;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218261(boolean z, Continuation<? super C218261> continuation) {
            super(2, continuation);
            this.$isDoubleClick = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailActivity.this.new C218261(this.$isDoubleClick, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Long longOrNull;
            Long longOrNull2;
            String strIsPraise;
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
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                if (PostDetailActivity.this.getPagLike().isPlaying()) {
                    return Unit.INSTANCE;
                }
                PostInfo postInfo = PostDetailActivity.this.postInfo;
                if (postInfo != null) {
                    boolean z = this.$isDoubleClick;
                    PostDetailActivity postDetailActivity = PostDetailActivity.this;
                    if (z && (strIsPraise = postInfo.isPraise()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise), Boxing.boxBoolean(true))) {
                        return Unit.INSTANCE;
                    }
                    String strIsPraise2 = postInfo.isPraise();
                    if (strIsPraise2 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise2), Boxing.boxBoolean(true))) {
                        ViewExtensionsKt.gone(postDetailActivity.getPagLike());
                        postDetailActivity.updateLikeNum(false);
                        postDetailActivity.updateLikeStatus(true);
                        String str = postDetailActivity.postId;
                        if (str != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                            long jLongValue = longOrNull2.longValue();
                            PostViewModel viewModel = postDetailActivity.getViewModel();
                            this.label = 3;
                            obj = viewModel.praisePost(jLongValue, false, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        VibratorUtil.INSTANCE.thumbUpVibration();
                        postDetailActivity.updateLikeNum(true);
                        postDetailActivity.updateLikeStatus(true);
                        String str2 = postDetailActivity.postId;
                        if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                            long jLongValue2 = longOrNull.longValue();
                            PostViewModel viewModel2 = postDetailActivity.getViewModel();
                            this.label = 4;
                            obj = viewModel2.praisePost(jLongValue2, true, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            UserCenter userCenter2 = UserCenter.INSTANCE;
            this.label = 2;
            if (userCenter2.startLogin(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void likePost$default(PostDetailActivity postDetailActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        postDetailActivity.likePost(z);
    }

    public final void likePost(boolean isDoubleClick) {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C218261(isDoubleClick, null), 2, (Object) null);
    }

    public final void updateLikeStatus(boolean isClick) {
        Integer intOrNull;
        PostInfo.ResourceInfo likeTxtColor;
        PostInfo.ResourceInfo spLikeImg;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String strIsPraise = postInfo.isPraise();
            if (strIsPraise != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise), Boolean.TRUE)) {
                PostInfo.ThemeInfo themeInfo = postInfo.getThemeInfo();
                String url = (themeInfo == null || (spLikeImg = themeInfo.getSpLikeImg()) == null) ? null : spLikeImg.getUrl();
                PostInfo.ThemeInfo themeInfo2 = postInfo.getThemeInfo();
                String hex = (themeInfo2 == null || (likeTxtColor = themeInfo2.getLikeTxtColor()) == null) ? null : likeTxtColor.getHex();
                if (url != null && !StringsKt__StringsJVMKt.isBlank(url)) {
                    FileUtils fileUtils = FileUtils.INSTANCE;
                    String community_resource_path = CommunityResManager.INSTANCE.getCOMMUNITY_RESOURCE_PATH();
                    String strMd5 = MD5Util.md5(url);
                    Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
                    File fileFindFile = fileUtils.findFile(community_resource_path, strMd5);
                    if (fileFindFile != null) {
                        ViewExtensionsKt.gone(getPagLike());
                        ViewExtensionsKt.visible(getIvLike());
                        ImageViewExtensionsKt.load(getIvLike(), fileFindFile, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    } else {
                        getIvLike().setImageResource(R$drawable.ic_input_liked);
                    }
                } else {
                    getIvLike().setImageResource(R$drawable.ic_input_liked);
                }
                if (hex != null && !StringsKt__StringsJVMKt.isBlank(hex)) {
                    getTvLikeNum().setTextColor(Resource.safeParseColor$default(Resource.INSTANCE, hex, 0, 2, null));
                } else {
                    getTvLikeNum().setTextColor(Resource.INSTANCE.getColor(R$color.color_FF485E));
                }
                if (isClick) {
                    playLikePag(postInfo);
                }
            } else {
                getIvLike().setImageResource(R$drawable.ic_input_like);
                getTvLikeNum().setTextColor(Resource.INSTANCE.getColor(R$color.color_999999));
            }
            String praiseCount = postInfo.getPraiseCount();
            if (Math.max((praiseCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(praiseCount)) == null) ? 0 : intOrNull.intValue(), 0) == 0) {
                ViewExtensionsKt.gone(getTvLikeNum());
            } else {
                ViewExtensionsKt.visible(getTvLikeNum());
                getTvLikeNum().setText(postInfo.getPraiseCount());
            }
        }
    }

    public final void playLikePag(PostInfo postInfo) {
        PostInfo.ResourceInfo bigSpLikeImg;
        String url;
        PostInfo.ThemeInfo themeInfo = postInfo.getThemeInfo();
        String path = null;
        String matchedTopicId = themeInfo != null ? themeInfo.getMatchedTopicId() : null;
        if (matchedTopicId != null && !StringsKt__StringsJVMKt.isBlank(matchedTopicId)) {
            CommunityFirstLikeUtil communityFirstLikeUtil = CommunityFirstLikeUtil.INSTANCE;
            if (communityFirstLikeUtil.canShowSpecialLike(matchedTopicId)) {
                PostInfo.ThemeInfo themeInfo2 = postInfo.getThemeInfo();
                if (themeInfo2 != null && (bigSpLikeImg = themeInfo2.getBigSpLikeImg()) != null && (url = bigSpLikeImg.getUrl()) != null) {
                    FileUtils fileUtils = FileUtils.INSTANCE;
                    String community_resource_path = CommunityResManager.INSTANCE.getCOMMUNITY_RESOURCE_PATH();
                    String strMd5 = MD5Util.md5(url);
                    Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
                    File fileFindFile = fileUtils.findFile(community_resource_path, strMd5);
                    if (fileFindFile != null) {
                        path = fileFindFile.getPath();
                    }
                }
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                PAGAnimationDialog pAGAnimationDialogNewInstance = PAGAnimationDialog.INSTANCE.newInstance(path, true);
                Intrinsics.checkNotNull(supportFragmentManager);
                pAGAnimationDialogNewInstance.show(supportFragmentManager);
                communityFirstLikeUtil.recordLike(matchedTopicId);
                return;
            }
        }
        ViewExtensionsKt.visible(getPagLike());
        getPagLike().setPath("assets://pag/big_post_like.pag");
        getPagLike().setRepeatCount(1);
        PAGViewExtensionsKt.safePlay(getPagLike());
        getPagLike().addListener(new PAGView.PAGViewListener() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity.playLikePag.2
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
                ViewExtensionsKt.gone(PostDetailActivity.this.getPagLike());
            }
        });
    }

    public final void updateChatEntrance() {
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String str = this.loginUserId;
            PostUserInfo user = postInfo.getUser();
            if (Intrinsics.areEqual(str, user != null ? user.getId() : null)) {
                ViewExtensionsKt.gone(getClChat());
            } else {
                ViewExtensionsKt.visible(getClChat());
            }
        }
    }

    public final void updateLikeNum(boolean like) {
        String strValueOf;
        Long longOrNull;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String praiseCount = postInfo.getPraiseCount();
            long jMax = Math.max(0L, (praiseCount == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount)) == null) ? 0L : longOrNull.longValue());
            postInfo.setPraise(String.valueOf(like));
            if (like) {
                String id = postInfo.getId();
                if (id != null) {
                    String strValueOf2 = String.valueOf(jMax + 1);
                    String source = this.source;
                    Intrinsics.checkNotNullExpressionValue(source, "source");
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new LikePostEvent(id, true, strValueOf2, source), false, false, 4, null);
                }
                strValueOf = String.valueOf(jMax + 1);
            } else {
                if (jMax <= 0) {
                    return;
                }
                String id2 = postInfo.getId();
                if (id2 != null) {
                    String strValueOf3 = String.valueOf(jMax - 1);
                    String source2 = this.source;
                    Intrinsics.checkNotNullExpressionValue(source2, "source");
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new LikePostEvent(id2, false, strValueOf3, source2), false, false, 4, null);
                }
                strValueOf = String.valueOf(jMax - 1);
            }
            postInfo.setPraiseCount(strValueOf);
        }
    }

    public final void updateCommentNum(boolean plus, int childCount) {
        Integer intOrNull;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String commentCount = postInfo.getCommentCount();
            int iMax = Math.max(0, (commentCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(commentCount)) == null) ? 0 : intOrNull.intValue());
            if (plus) {
                isPlusCommentNum = true;
                int i = iMax + 1;
                String strValueOf = String.valueOf(i);
                String id = postInfo.getId();
                if (id != null) {
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new CommentPostEvent(id, String.valueOf(i)), false, false, 4, null);
                }
                postInfo.setCommentCount(strValueOf);
            } else {
                if (iMax <= 0) {
                    return;
                }
                int i2 = (iMax - 1) - childCount;
                String id2 = postInfo.getId();
                if (id2 != null) {
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new CommentPostEvent(id2, String.valueOf(i2)), false, false, 4, null);
                }
                PostInfo postInfo2 = this.postInfo;
                if (postInfo2 != null) {
                    postInfo2.setCommentCount(String.valueOf(i2));
                }
            }
            CommentNumAdapter commentNumAdapter = this.commentNumAdapter;
            if (commentNumAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentNumAdapter");
                commentNumAdapter = null;
            }
            commentNumAdapter.setItem(this.postInfo);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        this.postId = intent != null ? intent.getStringExtra("postId") : null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailActivity$onLoad$1 */
    /* JADX INFO: compiled from: PostDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailActivity$onLoad$1", m86453f = "PostDetailActivity.kt", m86454i = {}, m86455l = {861}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailActivity.kt\ncom/tmall/campus/community/post/ui/PostDetailActivity$onLoad$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,908:1\n1#2:909\n*E\n"})
    public static final class C218281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C218281(Continuation<? super C218281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailActivity.this.new C218281(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Long longOrNull;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = PostDetailActivity.this.postId;
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    PostDetailActivity postDetailActivity = PostDetailActivity.this;
                    long jLongValue = longOrNull.longValue();
                    PostViewModel viewModel = postDetailActivity.getViewModel();
                    this.label = 1;
                    if (viewModel.loadMoreComment(jLongValue, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C218281(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailActivity$onFailRetry$1 */
    /* JADX INFO: compiled from: PostDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailActivity$onFailRetry$1", m86453f = "PostDetailActivity.kt", m86454i = {}, m86455l = {867}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailActivity.kt\ncom/tmall/campus/community/post/ui/PostDetailActivity$onFailRetry$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,908:1\n1#2:909\n*E\n"})
    public static final class C218271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C218271(Continuation<? super C218271> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailActivity.this.new C218271(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Long longOrNull;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = PostDetailActivity.this.postId;
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    PostDetailActivity postDetailActivity = PostDetailActivity.this;
                    long jLongValue = longOrNull.longValue();
                    PostViewModel viewModel = postDetailActivity.getViewModel();
                    this.label = 1;
                    if (viewModel.loadMoreComment(jLongValue, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C218271(null), 3, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Long longOrNull;
        String str = this.postId;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            long jLongValue = longOrNull.longValue();
            PostViewModel viewModel = getViewModel();
            Intrinsics.checkNotNullExpressionValue(viewModel, "<get-viewModel>(...)");
            Object objLoadFirstPageComment$default = PostViewModel.loadFirstPageComment$default(viewModel, jLongValue, false, continuation, 2, null);
            if (objLoadFirstPageComment$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLoadFirstPageComment$default;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_zdz_pagedetail";
    }

    public final void checkAndPlayVideo() {
        getVideoAutoPlayManager().releaseAllVideos(getRvPostDetail());
        checkAndPlayVisibleVideo();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        String postIDKey = CommunityUIUtils.INSTANCE.getPostIDKey(this.postId);
        if (postIDKey != null) {
            CommentKVPreferences commentKVPreferences = CommentKVPreferences.INSTANCE;
            if (commentKVPreferences.containsKey(postIDKey)) {
                commentKVPreferences.remove(postIDKey);
            }
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        getVideoAutoPlayManager().releaseAllVideos(getRvPostDetail());
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new VideoReleaseEvent(), false, false, 4, null);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        getVideoAutoPlayManager().pauseAllVideos(getRvPostDetail());
    }

    @Override // com.tmall.campus.p1499ui.widget.community.AttentionCallback
    public void updateFollowView(@NotNull String havanaId, @NotNull String followStatus) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        updateAttentionView(followStatus);
        makeAttention(havanaId, followStatus);
    }
}
