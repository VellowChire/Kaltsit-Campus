package com.tmall.campus.and.share;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.and.share.user.ShareUserAvatarAdapter;
import com.tmall.campus.and.share.user.ShareUserListActivity;
import com.tmall.campus.and.share.user.api.ShareRepository;
import com.tmall.campus.and.share.user.api.ShareUser;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.FollowedUser;
import com.tmall.campus.p1499ui.bean.FollowedUserResponse;
import com.tmall.campus.p1499ui.bean.ShareResourceCode;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.ShareChannalEnum;
import com.tmall.campus.p1499ui.exposure.ExposureLayout;
import com.tmall.campus.p1499ui.exposure.IExposureCallback;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.ShareUtil;
import com.tmall.campus.p1499ui.widget.ShareCopiedView;
import com.tmall.campus.p1499ui.widget.ShareViewAdapter;
import com.tmall.campus.p1499ui.widget.dialog.IMessageProvider;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.route.share.ShareData;
import com.tmall.campus.route.share.ShareInfo;
import com.tmall.campus.route.share.ShareType;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.InstallAppUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 k2\u00020\u0001:\u0001kB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\be\u0010\fB\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010g\u001a\u0004\u0018\u00010f¢\u0006\u0004\be\u0010hB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010g\u001a\u0004\u0018\u00010f\u0012\u0006\u0010i\u001a\u00020\u0012¢\u0006\u0004\be\u0010jJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0018\u0010\u0017J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0002H\u0002¢\u0006\u0004\b#\u0010\u0004J\u001f\u0010'\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010(J\u0019\u0010,\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J \u00101\u001a\u00020\u00022\u0006\u0010.\u001a\u00020*2\u0006\u00100\u001a\u00020/H\u0082@¢\u0006\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00105R\u0016\u00107\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020 0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010TR\u0016\u0010V\u001a\u0004\u0018\u00010U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Y\u001a\u0004\u0018\u00010X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\"\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010GR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006l"}, m86443d2 = {"Lcom/tmall/campus/and/share/ShareView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "Lcom/tmall/campus/route/share/ShareInfo;", "shareInfo", "setShareInfo", "(Lcom/tmall/campus/route/share/ShareInfo;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "initView", "(Landroid/content/Context;)V", "setPopupWindow", "initRecyclerView", "saveCipher", "initAnimation", "loadRecentUsers", "", "maxCount", "", "Lcom/tmall/campus/and/share/user/api/ShareUser;", "getFollowUsers", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFansUsers", "Lcom/tmall/campus/ui/bean/FollowedUser;", "followedUsers", "convertFollowedUsersToShareUsers", "(Ljava/util/List;)Ljava/util/List;", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "extUserInfos", "convertExtUserInfosToShareUsers", "Lcom/tmall/campus/ui/bean/ShareResourceCode;", "generateQRCodeShareItem", "()Lcom/tmall/campus/ui/bean/ShareResourceCode;", "showQRCodeDialog", "Landroid/view/View;", "view", "bgView", "showShareViewAnim", "(Landroid/view/View;Landroid/view/View;)V", "dismissShareViewAnim", "", "text", "copyToClipboard", "(Ljava/lang/String;)V", "targetUserId", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "performShare", "(Ljava/lang/String;Landroidx/fragment/app/FragmentManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/recyclerview/widget/RecyclerView;", "rvShare", "Landroidx/recyclerview/widget/RecyclerView;", "rvUsers", "clCopyTip", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/FrameLayout;", "flShare", "Landroid/widget/FrameLayout;", "clShareBottom", "Landroid/widget/ImageView;", "ivShareOff", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "tvOk", "Landroid/widget/TextView;", "Lcom/tmall/campus/ui/exposure/ExposureLayout;", "exposureLayout", "Lcom/tmall/campus/ui/exposure/ExposureLayout;", "line", "Landroid/view/View;", "Ljava/lang/String;", "Lcom/tmall/campus/ui/widget/ShareViewAdapter;", "adapter", "Lcom/tmall/campus/ui/widget/ShareViewAdapter;", "Lcom/tmall/campus/and/share/user/ShareUserAvatarAdapter;", "usersAdapter", "Lcom/tmall/campus/and/share/user/ShareUserAvatarAdapter;", "", "data", "Ljava/util/List;", "channalType", "Ljava/lang/Integer;", "Lcom/tmall/campus/route/share/ShareInfo;", "Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "messageProvider", "Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "Lcom/tmall/campus/route/IUserCenter;", "userCenterService", "Lcom/tmall/campus/route/IUserCenter;", "", "utMap", "Ljava/util/Map;", "Landroid/widget/PopupWindow;", "popupWindow", "Landroid/widget/PopupWindow;", "popupView", "Landroid/animation/AnimatorSet;", "animatorSet", "Landroid/animation/AnimatorSet;", "<init>", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShareView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareView.kt\ncom/tmall/campus/and/share/ShareView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 CharSequence.kt\nandroidx/core/text/CharSequenceKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,531:1\n1549#2:532\n1620#2,3:533\n1549#2:536\n1620#2,3:537\n29#3:540\n28#4:541\n1#5:542\n*S KotlinDebug\n*F\n+ 1 ShareView.kt\ncom/tmall/campus/and/share/ShareView\n*L\n379#1:532\n379#1:533,3\n396#1:536\n396#1:537,3\n497#1:540\n506#1:541\n*E\n"})
public final class ShareView extends ConstraintLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public ShareViewAdapter adapter;

    @Nullable
    public AnimatorSet animatorSet;

    @Nullable
    public Integer channalType;
    public ConstraintLayout clCopyTip;
    public ConstraintLayout clShareBottom;

    @NotNull
    public final List<ShareResourceCode> data;
    public ExposureLayout exposureLayout;
    public FrameLayout flShare;
    public ImageView ivShareOff;
    public View line;

    @Nullable
    public final IMessageProvider messageProvider;
    public View popupView;

    @Nullable
    public PopupWindow popupWindow;
    public RecyclerView rvShare;
    public RecyclerView rvUsers;

    @Nullable
    public ShareInfo shareInfo;

    @Nullable
    public String text;
    public TextView tvOk;

    @Nullable
    public final IUserCenter userCenterService;

    @Nullable
    public ShareUserAvatarAdapter usersAdapter;

    @NotNull
    public Map<String, String> utMap;

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareView$getFansUsers$1 */
    /* JADX INFO: compiled from: ShareView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareView", m86453f = "ShareView.kt", m86454i = {0, 1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, 360}, m86456m = "getFansUsers", m86457n = {"this", "this"}, m86458s = {"L$0", "L$0"})
    public static final class C213011 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C213011(Continuation<? super C213011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShareView.this.getFansUsers(0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareView$getFollowUsers$1 */
    /* JADX INFO: compiled from: ShareView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareView", m86453f = "ShareView.kt", m86454i = {0, 1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS}, m86456m = "getFollowUsers", m86457n = {"this", "this"}, m86458s = {"L$0", "L$0"})
    public static final class C213021 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C213021(Continuation<? super C213021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShareView.this.getFollowUsers(0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareView$performShare$1 */
    /* JADX INFO: compiled from: ShareView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareView", m86453f = "ShareView.kt", m86454i = {}, m86455l = {524}, m86456m = "performShare", m86457n = {}, m86458s = {})
    public static final class C213101 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C213101(Continuation<? super C213101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShareView.this.performShare(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ShareView.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/and/share/ShareView$Companion;", "", "()V", "LAST_SHARE_CIPHER", "", "SHARE_DATA", "TAG", "USER_COUNT", "", "getLastShareCipher", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final String getLastShareCipher() {
            return (String) KVPreferences.INSTANCE.get("last_share_cipher", "");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.data = new ArrayList();
        this.messageProvider = (IMessageProvider) DRouter.build(IMessageProvider.class).getService(new Object[0]);
        this.userCenterService = (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
        this.utMap = new LinkedHashMap();
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(com.tmall.campus.p1499ui.R$layout.view_share, (ViewGroup) this, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.popupView = viewInflate;
        View view = this.popupView;
        ExposureLayout exposureLayout = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view = null;
        }
        PopupWindow popupWindow = new PopupWindow(view, -1, -1);
        this.popupWindow = popupWindow;
        popupWindow.setClippingEnabled(false);
        View view2 = this.popupView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view2 = null;
        }
        View viewFindViewById = view2.findViewById(com.tmall.campus.p1499ui.R$id.cl_copy_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.clCopyTip = (ConstraintLayout) viewFindViewById;
        View view3 = this.popupView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view3 = null;
        }
        View viewFindViewById2 = view3.findViewById(com.tmall.campus.p1499ui.R$id.rv_share);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.rvShare = (RecyclerView) viewFindViewById2;
        View view4 = this.popupView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view4 = null;
        }
        View viewFindViewById3 = view4.findViewById(com.tmall.campus.p1499ui.R$id.rv_users);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.rvUsers = (RecyclerView) viewFindViewById3;
        View view5 = this.popupView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view5 = null;
        }
        View viewFindViewById4 = view5.findViewById(com.tmall.campus.p1499ui.R$id.fl_share_background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.flShare = (FrameLayout) viewFindViewById4;
        View view6 = this.popupView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view6 = null;
        }
        View viewFindViewById5 = view6.findViewById(com.tmall.campus.p1499ui.R$id.cl_share_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clShareBottom = (ConstraintLayout) viewFindViewById5;
        View view7 = this.popupView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view7 = null;
        }
        View viewFindViewById6 = view7.findViewById(com.tmall.campus.p1499ui.R$id.iv_share_off);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivShareOff = (ImageView) viewFindViewById6;
        View view8 = this.popupView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view8 = null;
        }
        View viewFindViewById7 = view8.findViewById(com.tmall.campus.p1499ui.R$id.tv_ok);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvOk = (TextView) viewFindViewById7;
        View view9 = this.popupView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view9 = null;
        }
        View viewFindViewById8 = view9.findViewById(com.tmall.campus.p1499ui.R$id.exposure);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.exposureLayout = (ExposureLayout) viewFindViewById8;
        View view10 = this.popupView;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view10 = null;
        }
        View viewFindViewById9 = view10.findViewById(com.tmall.campus.p1499ui.R$id.line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.line = viewFindViewById9;
        ExposureLayout exposureLayout2 = this.exposureLayout;
        if (exposureLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exposureLayout");
        } else {
            exposureLayout = exposureLayout2;
        }
        exposureLayout.setShowRatio(0.5f);
        exposureLayout.setTimeLimit(500);
        exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.tmall.campus.and.share.ShareView$initView$1$1
            @Override // com.tmall.campus.p1499ui.exposure.IExposureCallback
            public void show(long duration) {
                if (this.this$0.shareInfo != null) {
                    ShareView shareView = this.this$0;
                    shareView.utMap.put("duration", String.valueOf(duration));
                    Logger.INSTANCE.customExposure("Page_Share", BlockEnum.SHARE.getBlock(), "", shareView.utMap);
                }
            }
        });
        initRecyclerView();
        setPopupWindow();
        initAnimation();
        initData();
    }

    public final void setPopupWindow() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.setFocusable(true);
        }
        PopupWindow popupWindow2 = this.popupWindow;
        if (popupWindow2 != null) {
            popupWindow2.setBackgroundDrawable(new ColorDrawable());
        }
        PopupWindow popupWindow3 = this.popupWindow;
        if (popupWindow3 != null) {
            View view = this.popupView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupView");
                view = null;
            }
            popupWindow3.showAtLocation(view, 80, 0, 0);
        }
        PopupWindow popupWindow4 = this.popupWindow;
        if (popupWindow4 != null) {
            popupWindow4.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.tmall.campus.and.share.ShareView$$ExternalSyntheticLambda0
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    ShareView.setPopupWindow$lambda$4(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPopupWindow$lambda$4(ShareView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Integer num = this$0.channalType;
        ShareChannalEnum shareChannalEnum = ShareChannalEnum.WECHAT;
        int code = shareChannalEnum.getCode();
        if (num != null && num.intValue() == code) {
            String str = this$0.text;
            if (str != null) {
                Context context = this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                new ShareCopiedView(context, str, shareChannalEnum.getCode());
                return;
            }
            return;
        }
        ShareChannalEnum shareChannalEnum2 = ShareChannalEnum.f71532QQ;
        int code2 = shareChannalEnum2.getCode();
        if (num != null && num.intValue() == code2) {
            String str2 = this$0.text;
            if (str2 != null) {
                Context context2 = this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                new ShareCopiedView(context2, str2, shareChannalEnum2.getCode());
                return;
            }
            return;
        }
        ShareChannalEnum shareChannalEnum3 = ShareChannalEnum.WEIBO;
        int code3 = shareChannalEnum3.getCode();
        if (num != null && num.intValue() == code3) {
            String str3 = this$0.text;
            if (str3 != null) {
                Context context3 = this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                new ShareCopiedView(context3, str3, shareChannalEnum3.getCode());
                return;
            }
            return;
        }
        int code4 = ShareChannalEnum.QRCODE.getCode();
        if (num != null && num.intValue() == code4) {
            this$0.showQRCodeDialog();
        }
    }

    private final void initRecyclerView() {
        this.adapter = new ShareViewAdapter();
        RecyclerView recyclerView = this.rvShare;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvShare");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(this.adapter);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.and.share.ShareView$initRecyclerView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.left = (int) Resource.getDimens(R$dimen.dp_8);
                }
                outRect.right = (int) Resource.getDimens(R$dimen.dp_18);
            }
        });
        ShareViewAdapter shareViewAdapter = this.adapter;
        if (shareViewAdapter != null) {
            shareViewAdapter.setOnShareItemClickListener(new Function1<ShareChannalEnum, Unit>() { // from class: com.tmall.campus.and.share.ShareView.initRecyclerView.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ShareChannalEnum shareChannalEnum) {
                    invoke2(shareChannalEnum);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Removed duplicated region for block: B:58:0x00e0  */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void invoke2(@Nullable ShareChannalEnum shareChannalEnum) {
                    View view = null;
                    ShareView.this.channalType = shareChannalEnum != null ? Integer.valueOf(shareChannalEnum.getCode()) : null;
                    ShareTracker shareTracker = ShareTracker.INSTANCE;
                    String[] strArr = new String[2];
                    strArr[0] = shareChannalEnum != null ? shareChannalEnum.getChannal() : null;
                    strArr[1] = ShareView.this.text;
                    shareTracker.info("channel", strArr);
                    ShareView shareView = ShareView.this;
                    shareView.copyToClipboard(shareView.text);
                    Integer num = ShareView.this.channalType;
                    int code = ShareChannalEnum.LINKCOPY.getCode();
                    if (num != null && num.intValue() == code) {
                        ConstraintLayout constraintLayout = ShareView.this.clCopyTip;
                        if (constraintLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("clCopyTip");
                        } else {
                            view = constraintLayout;
                        }
                        ViewExtensionsKt.visible(view);
                    } else {
                        int code2 = ShareChannalEnum.SYSTEM.getCode();
                        if (num != null && num.intValue() == code2) {
                            String str = ShareView.this.text;
                            if (str != null) {
                                ShareView shareView2 = ShareView.this;
                                ShareUtil.INSTANCE.shareText(shareView2.getContext(), str);
                                ConstraintLayout constraintLayout2 = shareView2.clShareBottom;
                                if (constraintLayout2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                                    constraintLayout2 = null;
                                }
                                FrameLayout frameLayout = shareView2.flShare;
                                if (frameLayout == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("flShare");
                                } else {
                                    view = frameLayout;
                                }
                                shareView2.dismissShareViewAnim(constraintLayout2, view);
                            }
                        } else {
                            int code3 = ShareChannalEnum.QRCODE.getCode();
                            if (num != null && num.intValue() == code3) {
                                ShareView shareView3 = ShareView.this;
                                ConstraintLayout constraintLayout3 = shareView3.clShareBottom;
                                if (constraintLayout3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                                    constraintLayout3 = null;
                                }
                                FrameLayout frameLayout2 = ShareView.this.flShare;
                                if (frameLayout2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("flShare");
                                } else {
                                    view = frameLayout2;
                                }
                                shareView3.dismissShareViewAnim(constraintLayout3, view);
                            } else {
                                int code4 = ShareChannalEnum.WECHAT.getCode();
                                if (num == null || num.intValue() != code4) {
                                    int code5 = ShareChannalEnum.WEIBO.getCode();
                                    if (num == null || num.intValue() != code5) {
                                        int code6 = ShareChannalEnum.f71532QQ.getCode();
                                        if (num != null && num.intValue() == code6) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ShareView.this.saveCipher();
                }
            });
        }
        this.usersAdapter = new ShareUserAvatarAdapter();
        RecyclerView recyclerView2 = this.rvUsers;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvUsers");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
        recyclerView2.setAdapter(this.usersAdapter);
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.and.share.ShareView$initRecyclerView$3$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.left = (int) Resource.getDimens(R$dimen.dp_8);
                }
                outRect.right = (int) Resource.getDimens(R$dimen.dp_18);
            }
        });
        ShareUserAvatarAdapter shareUserAvatarAdapter = this.usersAdapter;
        if (shareUserAvatarAdapter != null) {
            shareUserAvatarAdapter.setOnSelectionChangedListener(new Function1<ShareUser, Unit>() { // from class: com.tmall.campus.and.share.ShareView.initRecyclerView.4
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ShareUser shareUser) {
                    invoke2(shareUser);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable ShareUser shareUser) {
                    TextView textView2 = ShareView.this.tvOk;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvOk");
                        textView2 = null;
                    }
                    textView2.setVisibility(shareUser != null ? 0 : 8);
                }
            });
        }
        TextView textView2 = this.tvOk;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOk");
        } else {
            textView = textView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.and.share.ShareView.initRecyclerView.5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareView$initRecyclerView$5$1, reason: invalid class name */
            /* JADX INFO: compiled from: ShareView.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareView$initRecyclerView$5$1", m86453f = "ShareView.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_LOOPER_TIMEOUT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ShareView this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ShareView shareView, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = shareView;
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
                    ShareUser selectedUser;
                    String uid;
                    FragmentManager supportFragmentManager;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ShareUserAvatarAdapter shareUserAvatarAdapter = this.this$0.usersAdapter;
                        if (shareUserAvatarAdapter == null || (selectedUser = shareUserAvatarAdapter.getSelectedUser()) == null || (uid = selectedUser.getUid()) == null) {
                            return Unit.INSTANCE;
                        }
                        Context context = this.this$0.getContext();
                        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                        if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
                            return Unit.INSTANCE;
                        }
                        ShareView shareView = this.this$0;
                        this.label = 1;
                        if (shareView.performShare(uid, supportFragmentManager, this) == coroutine_suspended) {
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
                Logger.INSTANCE.viewClick("Page_Share", BlockEnum.SHARE_CONFIRM.getBlock(), ShareView.this.utMap);
                Context context = ShareView.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FrameLayout frameLayout = null;
                CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(ShareView.this, null), 3, (Object) null);
                ShareView shareView = ShareView.this;
                ConstraintLayout constraintLayout = shareView.clShareBottom;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                    constraintLayout = null;
                }
                FrameLayout frameLayout2 = ShareView.this.flShare;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flShare");
                } else {
                    frameLayout = frameLayout2;
                }
                shareView.dismissShareViewAnim(constraintLayout, frameLayout);
            }
        });
        ShareUserAvatarAdapter shareUserAvatarAdapter2 = this.usersAdapter;
        if (shareUserAvatarAdapter2 != null) {
            shareUserAvatarAdapter2.setOnMoreClickListener(new Function0<Unit>() { // from class: com.tmall.campus.and.share.ShareView.initRecyclerView.6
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
                    ShareData data;
                    Logger.INSTANCE.viewClick("Page_Share", BlockEnum.SHARE_MORE.getBlock(), ShareView.this.utMap);
                    Intent intent = new Intent(ShareView.this.getContext(), (Class<?>) ShareUserListActivity.class);
                    ShareInfo shareInfo = ShareView.this.shareInfo;
                    if (shareInfo == null || (data = shareInfo.getData()) == null) {
                        return;
                    }
                    intent.putExtra("share_data", data);
                    ShareView.this.getContext().startActivity(intent);
                    ShareView shareView = ShareView.this;
                    ConstraintLayout constraintLayout = shareView.clShareBottom;
                    FrameLayout frameLayout = null;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                        constraintLayout = null;
                    }
                    FrameLayout frameLayout2 = ShareView.this.flShare;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flShare");
                    } else {
                        frameLayout = frameLayout2;
                    }
                    shareView.dismissShareViewAnim(constraintLayout, frameLayout);
                }
            });
        }
    }

    public final void saveCipher() {
        KVPreferences.INSTANCE.put("last_share_cipher", this.text);
    }

    public final void initAnimation() {
        ConstraintLayout constraintLayout = this.clShareBottom;
        ImageView imageView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
            constraintLayout = null;
        }
        FrameLayout frameLayout = this.flShare;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flShare");
            frameLayout = null;
        }
        showShareViewAnim(constraintLayout, frameLayout);
        FrameLayout frameLayout2 = this.flShare;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flShare");
            frameLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout2, new Function0<Unit>() { // from class: com.tmall.campus.and.share.ShareView.initAnimation.1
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
                ShareView shareView = ShareView.this;
                ConstraintLayout constraintLayout2 = shareView.clShareBottom;
                FrameLayout frameLayout3 = null;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                    constraintLayout2 = null;
                }
                FrameLayout frameLayout4 = ShareView.this.flShare;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flShare");
                } else {
                    frameLayout3 = frameLayout4;
                }
                shareView.dismissShareViewAnim(constraintLayout2, frameLayout3);
            }
        });
        ImageView imageView2 = this.ivShareOff;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivShareOff");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.and.share.ShareView.initAnimation.2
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
                ShareView shareView = ShareView.this;
                ConstraintLayout constraintLayout2 = shareView.clShareBottom;
                FrameLayout frameLayout3 = null;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                    constraintLayout2 = null;
                }
                FrameLayout frameLayout4 = ShareView.this.flShare;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flShare");
                } else {
                    frameLayout3 = frameLayout4;
                }
                shareView.dismissShareViewAnim(constraintLayout2, frameLayout3);
            }
        });
    }

    public final void initData() {
        InstallAppUtil installAppUtil = InstallAppUtil.INSTANCE;
        if (installAppUtil.isAppInstalled(Resource.getString(com.tmall.campus.p1499ui.R$string.wechat_package_name))) {
            this.data.add(new ShareResourceCode(Integer.valueOf(com.tmall.campus.p1499ui.R$drawable.ic_share_wx), getResources().getString(com.tmall.campus.p1499ui.R$string.share_title_wx), ShareChannalEnum.WECHAT));
        }
        if (installAppUtil.isAppInstalled(Resource.getString(com.tmall.campus.p1499ui.R$string.qq_package_name)) || installAppUtil.isAppInstalled(Resource.getString(com.tmall.campus.p1499ui.R$string.qqlite_package_name))) {
            this.data.add(new ShareResourceCode(Integer.valueOf(com.tmall.campus.p1499ui.R$drawable.ic_share_qq), getResources().getString(com.tmall.campus.p1499ui.R$string.share_title_qq), ShareChannalEnum.f71532QQ));
        }
        this.data.add(new ShareResourceCode(Integer.valueOf(com.tmall.campus.p1499ui.R$drawable.ic_share_link), getResources().getString(com.tmall.campus.p1499ui.R$string.share_title_link), ShareChannalEnum.LINKCOPY));
        this.data.add(new ShareResourceCode(Integer.valueOf(com.tmall.campus.p1499ui.R$drawable.ic_share_system), getResources().getString(com.tmall.campus.p1499ui.R$string.share_title_system), ShareChannalEnum.SYSTEM));
        if (installAppUtil.isAppInstalled(Resource.getString(com.tmall.campus.p1499ui.R$string.sina_package_name))) {
            this.data.add(new ShareResourceCode(Integer.valueOf(com.tmall.campus.p1499ui.R$drawable.ic_share_wb), getResources().getString(com.tmall.campus.p1499ui.R$string.share_title_wb), ShareChannalEnum.WEIBO));
        }
        ShareViewAdapter shareViewAdapter = this.adapter;
        if (shareViewAdapter != null) {
            shareViewAdapter.setData(this.data);
        }
        loadRecentUsers();
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareView$loadRecentUsers$1 */
    /* JADX INFO: compiled from: ShareView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareView$loadRecentUsers$1", m86453f = "ShareView.kt", m86454i = {1, 2}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL, 303, 313}, m86456m = "invokeSuspend", m86457n = {"finalUsers", "finalUsers"}, m86458s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nShareView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareView.kt\ncom/tmall/campus/and/share/ShareView$loadRecentUsers$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,531:1\n1855#2:532\n2624#2,3:533\n1856#2:536\n1855#2:537\n2624#2,3:538\n1856#2:541\n*S KotlinDebug\n*F\n+ 1 ShareView.kt\ncom/tmall/campus/and/share/ShareView$loadRecentUsers$1\n*L\n304#1:532\n305#1:533,3\n304#1:536\n314#1:537\n315#1:538,3\n314#1:541\n*E\n"})
    public static final class C213091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C213091(Continuation<? super C213091> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ShareView.this.new C213091(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0178  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            List listEmptyList;
            List<ShareUser> arrayList;
            List<ShareUser> list;
            ShareUserAvatarAdapter shareUserAvatarAdapter;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IMessageProvider iMessageProvider = ShareView.this.messageProvider;
                if (iMessageProvider != null) {
                    this.label = 1;
                    obj = iMessageProvider.getRecentUsers(10, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                arrayList = new ArrayList<>();
                arrayList.addAll(ShareView.this.convertExtUserInfosToShareUsers(listEmptyList));
                if (arrayList.size() < 10) {
                    ShareView shareView = ShareView.this;
                    int size = 10 - arrayList.size();
                    this.L$0 = arrayList;
                    this.label = 2;
                    obj = shareView.getFollowUsers(size, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    while (r10.hasNext()) {
                    }
                }
                if (arrayList.size() < 10) {
                }
                if (arrayList.isEmpty()) {
                }
                shareUserAvatarAdapter = ShareView.this.usersAdapter;
                if (shareUserAvatarAdapter != null) {
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                if (i == 2) {
                    arrayList = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    for (ShareUser shareUser : (List) obj) {
                        List<ShareUser> list2 = arrayList;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((ShareUser) it.next()).getUid(), shareUser.getUid())) {
                                    break;
                                }
                            }
                        }
                        if (arrayList.size() < 10) {
                            arrayList.add(shareUser);
                        }
                    }
                    if (arrayList.size() < 10) {
                        ShareView shareView2 = ShareView.this;
                        int size2 = 10 - arrayList.size();
                        this.L$0 = arrayList;
                        this.label = 3;
                        obj = shareView2.getFansUsers(size2, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list = arrayList;
                        while (r10.hasNext()) {
                        }
                        arrayList = list;
                    }
                    if (arrayList.isEmpty()) {
                    }
                    shareUserAvatarAdapter = ShareView.this.usersAdapter;
                    if (shareUserAvatarAdapter != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                for (ShareUser shareUser2 : (List) obj) {
                    List<ShareUser> list3 = list;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator<T> it2 = list3.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(((ShareUser) it2.next()).getUid(), shareUser2.getUid())) {
                                break;
                            }
                        }
                    }
                    if (list.size() < 10) {
                        list.add(shareUser2);
                    }
                }
                arrayList = list;
                if (arrayList.isEmpty()) {
                    String stringConfig = ConfigUtils.readStringConfig("ben_mao", "");
                    if (!StringsKt__StringsJVMKt.isBlank(stringConfig)) {
                        try {
                            ShareUser shareUser3 = (ShareUser) JSON.parseObject(stringConfig, ShareUser.class);
                            Intrinsics.checkNotNull(shareUser3);
                            arrayList.add(shareUser3);
                        } catch (Exception e) {
                            Logger.e$default(Logger.INSTANCE, "ShareView", "parse ben mao error " + e.getMessage(), null, 4, null);
                        }
                    }
                }
                shareUserAvatarAdapter = ShareView.this.usersAdapter;
                if (shareUserAvatarAdapter != null) {
                    shareUserAvatarAdapter.setData(arrayList);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            listEmptyList = (List) obj;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList = new ArrayList<>();
            arrayList.addAll(ShareView.this.convertExtUserInfosToShareUsers(listEmptyList));
            if (arrayList.size() < 10) {
            }
            if (arrayList.size() < 10) {
            }
            if (arrayList.isEmpty()) {
            }
            shareUserAvatarAdapter = ShareView.this.usersAdapter;
            if (shareUserAvatarAdapter != null) {
            }
            return Unit.INSTANCE;
        }
    }

    public final void loadRecentUsers() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C213091(null), 2, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getFollowUsers(int i, Continuation<? super List<ShareUser>> continuation) {
        C213021 c213021;
        ShareRepository shareRepository;
        String str;
        ShareRepository shareRepository2;
        int i2;
        int i3;
        ShareView shareView;
        ShareView shareView2;
        int i4;
        BaseResponse baseResponse;
        List<FollowedUser> listEmptyList;
        List<FollowedUser> list;
        if (continuation instanceof C213021) {
            c213021 = (C213021) continuation;
            int i5 = c213021.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c213021.label = i5 - Integer.MIN_VALUE;
            } else {
                c213021 = new C213021(continuation);
            }
        }
        C213021 c2130212 = c213021;
        Object uid = c2130212.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c2130212.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(uid);
            shareRepository = ShareRepository.INSTANCE;
            IUserCenter iUserCenter = this.userCenterService;
            if (iUserCenter == null) {
                str = null;
                shareRepository2 = shareRepository;
                i2 = 1;
                i3 = i;
                shareView = this;
                c2130212.L$0 = shareView;
                c2130212.L$1 = null;
                c2130212.label = 2;
                uid = shareRepository2.getFollowOrFans(i2, i3, str, "FOLLOW", null, c2130212);
                if (uid == coroutine_suspended) {
                    return coroutine_suspended;
                }
                baseResponse = (BaseResponse) uid;
                if (baseResponse == null) {
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            c2130212.L$0 = this;
            c2130212.L$1 = shareRepository;
            c2130212.I$0 = 1;
            c2130212.I$1 = i;
            c2130212.label = 1;
            uid = iUserCenter.getUID(c2130212);
            if (uid == coroutine_suspended) {
                return coroutine_suspended;
            }
            shareView2 = this;
            i4 = 1;
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                shareView = (ShareView) c2130212.L$0;
                ResultKt.throwOnFailure(uid);
                baseResponse = (BaseResponse) uid;
                if (baseResponse == null && baseResponse.getIsSuccessful()) {
                    FollowedUserResponse followedUserResponse = (FollowedUserResponse) baseResponse.getData();
                    if (followedUserResponse == null || (list = followedUserResponse.getList()) == null || (listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    return shareView.convertFollowedUsersToShareUsers(listEmptyList);
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            i = c2130212.I$1;
            i4 = c2130212.I$0;
            shareRepository = (ShareRepository) c2130212.L$1;
            shareView2 = (ShareView) c2130212.L$0;
            ResultKt.throwOnFailure(uid);
        }
        ShareRepository shareRepository3 = shareRepository;
        i3 = i;
        shareView = shareView2;
        str = (String) uid;
        i2 = i4;
        shareRepository2 = shareRepository3;
        c2130212.L$0 = shareView;
        c2130212.L$1 = null;
        c2130212.label = 2;
        uid = shareRepository2.getFollowOrFans(i2, i3, str, "FOLLOW", null, c2130212);
        if (uid == coroutine_suspended) {
        }
        baseResponse = (BaseResponse) uid;
        if (baseResponse == null) {
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getFansUsers(int i, Continuation<? super List<ShareUser>> continuation) {
        C213011 c213011;
        ShareRepository shareRepository;
        String str;
        ShareRepository shareRepository2;
        int i2;
        int i3;
        ShareView shareView;
        ShareView shareView2;
        int i4;
        BaseResponse baseResponse;
        List<FollowedUser> listEmptyList;
        List<FollowedUser> list;
        if (continuation instanceof C213011) {
            c213011 = (C213011) continuation;
            int i5 = c213011.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c213011.label = i5 - Integer.MIN_VALUE;
            } else {
                c213011 = new C213011(continuation);
            }
        }
        C213011 c2130112 = c213011;
        Object uid = c2130112.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c2130112.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(uid);
            shareRepository = ShareRepository.INSTANCE;
            IUserCenter iUserCenter = this.userCenterService;
            if (iUserCenter == null) {
                str = null;
                shareRepository2 = shareRepository;
                i2 = 1;
                i3 = i;
                shareView = this;
                c2130112.L$0 = shareView;
                c2130112.L$1 = null;
                c2130112.label = 2;
                uid = shareRepository2.getFollowOrFans(i2, i3, str, "FANS", null, c2130112);
                if (uid == coroutine_suspended) {
                    return coroutine_suspended;
                }
                baseResponse = (BaseResponse) uid;
                if (baseResponse == null) {
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            c2130112.L$0 = this;
            c2130112.L$1 = shareRepository;
            c2130112.I$0 = 1;
            c2130112.I$1 = i;
            c2130112.label = 1;
            uid = iUserCenter.getUID(c2130112);
            if (uid == coroutine_suspended) {
                return coroutine_suspended;
            }
            shareView2 = this;
            i4 = 1;
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                shareView = (ShareView) c2130112.L$0;
                ResultKt.throwOnFailure(uid);
                baseResponse = (BaseResponse) uid;
                if (baseResponse == null && baseResponse.getIsSuccessful()) {
                    FollowedUserResponse followedUserResponse = (FollowedUserResponse) baseResponse.getData();
                    if (followedUserResponse == null || (list = followedUserResponse.getList()) == null || (listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    return shareView.convertFollowedUsersToShareUsers(listEmptyList);
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            i = c2130112.I$1;
            i4 = c2130112.I$0;
            shareRepository = (ShareRepository) c2130112.L$1;
            shareView2 = (ShareView) c2130112.L$0;
            ResultKt.throwOnFailure(uid);
        }
        ShareRepository shareRepository3 = shareRepository;
        i3 = i;
        shareView = shareView2;
        str = (String) uid;
        i2 = i4;
        shareRepository2 = shareRepository3;
        c2130112.L$0 = shareView;
        c2130112.L$1 = null;
        c2130112.label = 2;
        uid = shareRepository2.getFollowOrFans(i2, i3, str, "FANS", null, c2130112);
        if (uid == coroutine_suspended) {
        }
        baseResponse = (BaseResponse) uid;
        if (baseResponse == null) {
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final List<ShareUser> convertFollowedUsersToShareUsers(List<FollowedUser> followedUsers) {
        String strDecryptUserId;
        List<FollowedUser> list = followedUsers;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (FollowedUser followedUser : list) {
            try {
                strDecryptUserId = DecryptUtil.INSTANCE.decryptUserId(followedUser.getId());
            } catch (Exception unused) {
                strDecryptUserId = null;
            }
            arrayList.add(new ShareUser(strDecryptUserId, followedUser.getCampusNickName(), followedUser.getAvatarUrl()));
        }
        return arrayList;
    }

    public final List<ShareUser> convertExtUserInfosToShareUsers(List<ExtUserInfo> extUserInfos) {
        List<ExtUserInfo> list = extUserInfos;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (ExtUserInfo extUserInfo : list) {
            arrayList.add(new ShareUser(extUserInfo.getUid(), extUserInfo.getNickname(), extUserInfo.getAvatar()));
        }
        return arrayList;
    }

    public final void setShareInfo(@NotNull ShareInfo shareInfo) {
        ShareViewAdapter shareViewAdapter;
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        this.shareInfo = shareInfo;
        this.utMap = MapsKt__MapsKt.toMutableMap(BeanUtils.INSTANCE.beanToMap(shareInfo));
        ShareData data = shareInfo.getData();
        View view = null;
        String token = data != null ? data.getToken() : null;
        if (token != null && !StringsKt__StringsJVMKt.isBlank(token)) {
            this.text = token;
        }
        ShareData data2 = shareInfo.getData();
        if (Intrinsics.areEqual(data2 != null ? data2.getType() : null, ShareType.AINOTE.getType())) {
            final Set of = SetsKt__SetsKt.setOf((Object[]) new ShareChannalEnum[]{ShareChannalEnum.WECHAT, ShareChannalEnum.LINKCOPY, ShareChannalEnum.SYSTEM});
            CollectionsKt__MutableCollectionsKt.removeAll((List) this.data, (Function1) new Function1<ShareResourceCode, Boolean>() { // from class: com.tmall.campus.and.share.ShareView.setShareInfo.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull ShareResourceCode it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(of.contains(it.getType()));
                }
            });
            ShareViewAdapter shareViewAdapter2 = this.adapter;
            if (shareViewAdapter2 != null) {
                shareViewAdapter2.setData(this.data);
            }
            RecyclerView recyclerView = this.rvShare;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvShare");
                recyclerView = null;
            }
            ViewExtensionsKt.gone(recyclerView);
            View view2 = this.line;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("line");
            } else {
                view = view2;
            }
            ViewExtensionsKt.gone(view);
        }
        if (!shareInfo.getNeedQrCode() || (shareViewAdapter = this.adapter) == null) {
            return;
        }
        shareViewAdapter.addData(generateQRCodeShareItem(), 0);
    }

    public final ShareResourceCode generateQRCodeShareItem() {
        return new ShareResourceCode(Integer.valueOf(com.tmall.campus.p1499ui.R$drawable.ic_share_qrcode), getResources().getString(com.tmall.campus.p1499ui.R$string.share_title_qrcode), ShareChannalEnum.QRCODE);
    }

    public final void showQRCodeDialog() {
        ShareInfo shareInfo;
        ShareData data;
        String jumpUrl;
        Context context = getContext();
        if ((context instanceof AppCompatActivity ? (AppCompatActivity) context : null) == null || (shareInfo = this.shareInfo) == null || (data = shareInfo.getData()) == null || (jumpUrl = data.getJumpUrl()) == null) {
            return;
        }
        ShareQrCodeDialog shareQrCodeDialogNewInstance = ShareQrCodeDialog.INSTANCE.newInstance(jumpUrl);
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context2).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        shareQrCodeDialogNewInstance.show(supportFragmentManager, "ShareQrCodeDialog");
    }

    public final void showShareViewAnim(View view, View bgView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bgView, Resource.getString(com.tmall.campus.p1499ui.R$string.alpha), 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, Resource.getString(com.tmall.campus.p1499ui.R$string.translation_y), view.getHeight(), 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public final void dismissShareViewAnim(View view, View bgView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bgView, Resource.getString(com.tmall.campus.p1499ui.R$string.alpha), 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, Resource.getString(com.tmall.campus.p1499ui.R$string.translation_y), 0.0f, view.getHeight());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.and.share.ShareView$dismissShareViewAnim$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AnimatorSet animatorSet2 = this.this$0.animatorSet;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                PopupWindow popupWindow = this.this$0.popupWindow;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                }
            }
        });
        this.animatorSet = animatorSet;
    }

    public final void copyToClipboard(String text) {
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("text", text));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object performShare(String str, FragmentManager fragmentManager, Continuation<? super Unit> continuation) {
        C213101 c213101;
        ShareData data;
        if (continuation instanceof C213101) {
            c213101 = (C213101) continuation;
            int i = c213101.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c213101.label = i - Integer.MIN_VALUE;
            } else {
                c213101 = new C213101(continuation);
            }
        }
        C213101 c2131012 = c213101;
        Object objPerformShare = c2131012.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2131012.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPerformShare);
            ShareInfo shareInfo = this.shareInfo;
            if (shareInfo == null || (data = shareInfo.getData()) == null) {
                return Unit.INSTANCE;
            }
            String strDecryptUserId = TextUtils.isDigitsOnly(str) ? str : DecryptUtil.INSTANCE.decryptUserId(str);
            if (strDecryptUserId == null || StringsKt__StringsJVMKt.isBlank(strDecryptUserId)) {
                ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                return Unit.INSTANCE;
            }
            String jumpUrl = data.getJumpUrl();
            if (jumpUrl == null) {
                jumpUrl = data.getWebpageUrl();
            }
            ShareData shareDataCopy = data.copy((503 & 1) != 0 ? data.title : null, (503 & 2) != 0 ? data.description : null, (503 & 4) != 0 ? data.thumbImageUrl : null, (503 & 8) != 0 ? data.webpageUrl : jumpUrl, (503 & 16) != 0 ? data.token : null, (503 & 32) != 0 ? data.type : null, (503 & 64) != 0 ? data.extraInfo : null, (503 & 128) != 0 ? data.thumbImage : null, (503 & 256) != 0 ? data.jumpUrl : null);
            shareDataCopy.setCoverType(data.getCoverType());
            shareDataCopy.setUid(data.getUid());
            shareDataCopy.setNickname(data.getNickname());
            shareDataCopy.setAvatar(data.getAvatar());
            shareDataCopy.setPostId(data.getPostId());
            shareDataCopy.setPostVote(data.getPostVote());
            ShareMessageSender shareMessageSender = ShareMessageSender.INSTANCE;
            IMessageProvider iMessageProvider = this.messageProvider;
            if (iMessageProvider == null) {
                return Unit.INSTANCE;
            }
            c2131012.label = 1;
            objPerformShare = shareMessageSender.performShare(iMessageProvider, str, fragmentManager, shareDataCopy, c2131012);
            if (objPerformShare == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPerformShare);
        }
        if (((Boolean) objPerformShare).booleanValue()) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.share_suc), 0, 2, null);
        } else {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.share_fail), 0, 2, null);
        }
        return Unit.INSTANCE;
    }
}
