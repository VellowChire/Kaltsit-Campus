package com.tmall.campus.ainote.detail;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.fastjson.JSON;
import com.alibaba.wireless.security.SecExceptionCode;
import com.didi.drouter.annotation.Router;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.ainote.R$string;
import com.tmall.campus.ainote.api.AINoteRepository;
import com.tmall.campus.ainote.audio.AudioTransRepository;
import com.tmall.campus.ainote.audio.TranscriptSegmentKt;
import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.ainote.bean.Author;
import com.tmall.campus.ainote.bean.ChapterItem;
import com.tmall.campus.ainote.bean.NoteCollectEvent;
import com.tmall.campus.ainote.bean.NoteDeleteEvent;
import com.tmall.campus.ainote.bean.NoteEditEvent;
import com.tmall.campus.ainote.bean.NoteUncollectEvent;
import com.tmall.campus.and.share.ShareUtils;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.route.share.ShareData;
import com.tmall.campus.route.share.ShareInfo;
import com.tmall.campus.route.share.ShareType;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.common.community.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoteDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/ainote/detail")
@Metadata(m86442d1 = {"\u0000·\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u001f*\u0001>\b\u0007\u0018\u0000 \u0092\u00012\u00020\u0001:\u0002\u0092\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020\u0006H\u0002J\b\u0010b\u001a\u00020`H\u0002J\b\u0010c\u001a\u00020`H\u0002J\b\u0010d\u001a\u00020\u0013H\u0016J\b\u0010e\u001a\u00020\u0006H\u0016J\b\u0010f\u001a\u00020`H\u0002J\b\u0010g\u001a\u00020`H\u0002J\b\u0010h\u001a\u00020`H\u0016J\b\u0010i\u001a\u00020`H\u0016J\b\u0010j\u001a\u00020\rH\u0016J\u0010\u0010k\u001a\u00020`2\u0006\u0010a\u001a\u00020\u0006H\u0002J\u0010\u0010l\u001a\u00020`2\u0006\u0010a\u001a\u00020\u0006H\u0002J\u0010\u0010m\u001a\u00020`2\u0006\u0010a\u001a\u00020\u0006H\u0002J\b\u0010n\u001a\u00020`H\u0002J\b\u0010o\u001a\u00020`H\u0014J\b\u0010p\u001a\u00020`H\u0002J\b\u0010q\u001a\u00020`H\u0002J\u0010\u0010r\u001a\u00020`2\u0006\u0010s\u001a\u00020tH\u0002J\u0012\u0010u\u001a\u00020`2\b\u0010v\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010w\u001a\u00020`2\u0006\u0010x\u001a\u00020\u0013H\u0002J\u0010\u0010y\u001a\u00020`2\u0006\u0010z\u001a\u00020\rH\u0002J\b\u0010{\u001a\u00020`H\u0002J\b\u0010|\u001a\u00020`H\u0002J\b\u0010}\u001a\u00020`H\u0002J\b\u0010~\u001a\u00020`H\u0002J\b\u0010\u007f\u001a\u00020`H\u0002J\t\u0010\u0080\u0001\u001a\u00020`H\u0002J\u0012\u0010\u0081\u0001\u001a\u00020`2\u0007\u0010\u0082\u0001\u001a\u00020\u0006H\u0002J\t\u0010\u0083\u0001\u001a\u00020`H\u0002J\u0012\u0010\u0084\u0001\u001a\u00020`2\u0007\u0010\u0085\u0001\u001a\u00020\rH\u0002J\u0011\u0010\u0086\u0001\u001a\u00020`2\u0006\u0010s\u001a\u00020tH\u0002J\t\u0010\u0087\u0001\u001a\u00020`H\u0002J\t\u0010\u0088\u0001\u001a\u00020`H\u0002J\u0012\u0010\u0089\u0001\u001a\u00020`2\u0007\u0010\u008a\u0001\u001a\u00020\rH\u0002J\t\u0010\u008b\u0001\u001a\u00020`H\u0002J\t\u0010\u008c\u0001\u001a\u00020`H\u0002J\u0012\u0010\u008d\u0001\u001a\u00020`2\u0007\u0010\u008e\u0001\u001a\u00020\u0004H\u0002J\u001b\u0010\u008f\u0001\u001a\u00020`2\u0007\u0010\u0090\u0001\u001a\u00020\u00132\u0007\u0010\u0091\u0001\u001a\u00020\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u001d\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b/\u00100R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00109\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\b:\u0010;R\u0010\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082.¢\u0006\u0002\n\u0000R!\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00060M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u00102\u001a\u0004\bN\u0010OR\u000e\u0010Q\u001a\u00020RX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020RX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020RX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020RX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020RX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020RX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010X\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u00102\u001a\u0004\bZ\u0010[R\u000e\u0010]\u001a\u00020^X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0093\u0001"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/NoteDetailActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "audioDurationMs", "", "audioUrl", "", "author", "Lcom/tmall/campus/ainote/bean/Author;", "clAudioPlayer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clNavBar", "collected", "", "Ljava/lang/Boolean;", "collectedNoteId", "Ljava/lang/Long;", "color", "createType", "", "Ljava/lang/Integer;", "currentSpeedIndex", "flPlay", "Landroid/widget/FrameLayout;", "flSingleFragment", "groupEditTitle", "Landroidx/constraintlayout/widget/Group;", "isAudioReady", "isAuthor", "isFirstRender", "isOfficial", "isPlaybackCompleted", "isUserSeeking", "ivBack", "Landroid/widget/ImageView;", "ivEdit", "ivForward", "ivMore", "ivPlay", "ivPlayLoading", "ivRewind", "ivShare", "llCourseInfo", "Landroid/widget/LinearLayout;", "llTopContainer", "mediaPlayer", "Lcom/tmall/common/community/MediaPlayer;", "getMediaPlayer", "()Lcom/tmall/common/community/MediaPlayer;", "mediaPlayer$delegate", "Lkotlin/Lazy;", "mediator", "Lcom/google/android/material/tabs/TabLayoutMediator;", "noteId", "noteSummary", "pendingPlay", "pendingSeekMs", "playIconOffset", "getPlayIconOffset", "()I", "playIconOffset$delegate", "playbackListener", "com/tmall/campus/ainote/detail/NoteDetailActivity$playbackListener$1", "Lcom/tmall/campus/ainote/detail/NoteDetailActivity$playbackListener$1;", "pollingJob", "Lkotlinx/coroutines/Job;", "progressJob", "seekBar", "Landroid/widget/SeekBar;", "sourceAvatar", "sourceHavanaId", "sourceNickname", "speedOptions", "", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "tabTitles", "", "getTabTitles", "()Ljava/util/List;", "tabTitles$delegate", "tvCourseName", "Landroid/widget/TextView;", "tvCreateTime", "tvCurrentTime", "tvSpeed", "tvTitle", "tvTotalTime", "viewModel", "Lcom/tmall/campus/ainote/detail/NoteDetailViewModel;", "getViewModel", "()Lcom/tmall/campus/ainote/detail/NoteDetailViewModel;", "viewModel$delegate", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "applyNoteTheme", "", "theme", "deleteNote", "fetchNoteDetail", "getLayoutId", "getTrackPageName", "handlePlayPause", "hideAudioPlayer", WeexContainerFragment.KEY_INIT_DATA, "initView", "isUTPageTrackEnabled", "modifyBackground", "modifyPadding", "modifyTabStyle", "observeNoteDetail", MessageID.onDestroy, "performDeleteNote", "registerListeners", "renderNoteDetail", "note", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "resolveAudioDuration", "url", "seekRelative", "offsetMs", "setPlayIcon", "playing", "setupOfficialMode", "setupTabs", "setupTitle", "shareNote", "showBackgroundDialog", "showEditNameDialog", "showEmptyPage", "tip", "showMoreDialog", "showPlayLoading", DXRecyclerLayout.LOAD_MORE_LOADING_STRING, "startPollingIfNeeded", "startProgressUpdate", "stopProgressUpdate", "switchSeekBarStyle", "active", "switchSpeed", "toggleFavorite", "updateSeekBarPosition", "positionMs", "updateTabPadding", "horizontal", "vertical", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNoteDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoteDetailActivity.kt\ncom/tmall/campus/ainote/detail/NoteDetailActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"})
public final class NoteDetailActivity extends BaseActivity {

    @Nullable
    public static String editedNoteCourseName;

    @Nullable
    public static String editedNoteTitle;
    public static boolean needRefreshList;
    public long audioDurationMs;

    @Nullable
    public String audioUrl;

    @Nullable
    public Author author;
    public ConstraintLayout clAudioPlayer;
    public ConstraintLayout clNavBar;

    @Nullable
    public Boolean collected;

    @Nullable
    public Long collectedNoteId;

    @Nullable
    public String color;

    @Nullable
    public Integer createType;
    public FrameLayout flPlay;
    public FrameLayout flSingleFragment;
    public Group groupEditTitle;
    public boolean isAudioReady;

    @Nullable
    public Boolean isAuthor;
    public boolean isOfficial;
    public boolean isPlaybackCompleted;
    public boolean isUserSeeking;
    public ImageView ivBack;
    public ImageView ivEdit;
    public ImageView ivForward;
    public ImageView ivMore;
    public ImageView ivPlay;
    public ImageView ivPlayLoading;
    public ImageView ivRewind;
    public ImageView ivShare;
    public LinearLayout llCourseInfo;
    public LinearLayout llTopContainer;

    @Nullable
    public TabLayoutMediator mediator;

    @Nullable
    public String noteSummary;
    public boolean pendingPlay;

    @Nullable
    public Job pollingJob;

    @Nullable
    public Job progressJob;
    public SeekBar seekBar;

    @Nullable
    public String sourceAvatar;

    @Nullable
    public String sourceHavanaId;

    @Nullable
    public String sourceNickname;
    public TabLayout tabLayout;
    public TextView tvCourseName;
    public TextView tvCreateTime;
    public TextView tvCurrentTime;
    public TextView tvSpeed;
    public TextView tvTitle;
    public TextView tvTotalTime;
    public ViewPager2 viewPager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<Integer> dp32$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$Companion$dp32$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_32));
        }
    });

    @NotNull
    public static final Lazy<Integer> dp16$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$Companion$dp16$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_16));
        }
    });

    @NotNull
    public static final Lazy<Integer> dp12$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$Companion$dp12$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_12));
        }
    });

    @NotNull
    public static final Lazy<Integer> dp8$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$Companion$dp8$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_8));
        }
    });

    @NotNull
    public static final Lazy<Integer> dp6_5$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$Companion$dp6_5$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_6_5));
        }
    });

    @NotNull
    public static final Lazy<Integer> dp2$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$Companion$dp2$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_2));
        }
    });
    public static long editedNoteId = -1;
    public long noteId = -1;

    /* JADX INFO: renamed from: mediaPlayer$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mediaPlayer = LazyKt__LazyJVMKt.lazy(new Function0<MediaPlayer>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$mediaPlayer$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MediaPlayer invoke() {
            return MediaPlayer.INSTANCE.getInstance();
        }
    });
    public long pendingSeekMs = -1;
    public boolean isFirstRender = true;

    @NotNull
    public final float[] speedOptions = {0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    public int currentSpeedIndex = 1;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<NoteDetailViewModel>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final NoteDetailViewModel invoke() {
            return (NoteDetailViewModel) new ViewModelProvider(this.this$0).get(NoteDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: tabTitles$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tabTitles = LazyKt__LazyJVMKt.lazy(new Function0<List<? extends String>>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$tabTitles$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final List<? extends String> invoke() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{Resource.getString(R$string.note_detail_tab_transcript), Resource.getString(R$string.note_detail_tab_smart_note), Resource.getString(R$string.note_detail_tab_chapter)});
        }
    });

    /* JADX INFO: renamed from: playIconOffset$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy playIconOffset = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$playIconOffset$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_1));
        }
    });

    @NotNull
    public final NoteDetailActivity$playbackListener$1 playbackListener = new MediaPlayer.PlaybackListener() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$playbackListener$1
        @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
        public void onPlaybackStart() {
            this.this$0.showPlayLoading(false);
            this.this$0.setPlayIcon(true);
            this.this$0.getMediaPlayer().setSpeed(this.this$0.speedOptions[this.this$0.currentSpeedIndex]);
            int duration = this.this$0.getMediaPlayer().getDuration();
            if (duration > 0) {
                this.this$0.audioDurationMs = duration;
                TextView textView = this.this$0.tvTotalTime;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTotalTime");
                    textView = null;
                }
                textView.setText(TranscriptSegmentKt.formatTranscriptDuration(this.this$0.audioDurationMs));
            }
            if (this.this$0.pendingSeekMs > 0) {
                this.this$0.getMediaPlayer().seekTo((int) this.this$0.pendingSeekMs);
                NoteDetailActivity noteDetailActivity = this.this$0;
                noteDetailActivity.updateSeekBarPosition(noteDetailActivity.pendingSeekMs);
                this.this$0.pendingSeekMs = -1L;
            }
            this.this$0.startProgressUpdate();
        }

        @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
        public void onPlaybackComplete() {
            this.this$0.setPlayIcon(false);
            this.this$0.stopProgressUpdate();
            SeekBar seekBar = this.this$0.seekBar;
            TextView textView = null;
            if (seekBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                seekBar = null;
            }
            SeekBar seekBar2 = this.this$0.seekBar;
            if (seekBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                seekBar2 = null;
            }
            seekBar.setProgress(seekBar2.getMax());
            TextView textView2 = this.this$0.tvCurrentTime;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCurrentTime");
            } else {
                textView = textView2;
            }
            textView.setText(TranscriptSegmentKt.formatTranscriptDuration(this.this$0.audioDurationMs));
            this.this$0.getViewModel().getPlaybackPositionMs().setValue(-1L);
            this.this$0.isPlaybackCompleted = true;
        }

        @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
        public void onPlaybackError(@NotNull String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.this$0.showPlayLoading(false);
            this.this$0.setPlayIcon(false);
            this.this$0.stopProgressUpdate();
            this.this$0.getViewModel().getPlaybackPositionMs().setValue(-1L);
        }

        @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
        public void onPlaybackPause() {
            this.this$0.setPlayIcon(false);
            this.this$0.stopProgressUpdate();
        }

        @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
        public void onPlaybackResume() {
            this.this$0.setPlayIcon(true);
            this.this$0.startProgressUpdate();
        }
    };

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public boolean isUTPageTrackEnabled() {
        return false;
    }

    public final MediaPlayer getMediaPlayer() {
        return (MediaPlayer) this.mediaPlayer.getValue();
    }

    public final NoteDetailViewModel getViewModel() {
        return (NoteDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: NoteDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0015\u0010\u000eR\u001b\u0010\u0017\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0018\u0010\u000eR\u001b\u0010\u001a\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001b\u0010\u000eR\u001b\u0010\u001d\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010 \u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R\u001a\u0010-\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00063"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/NoteDetailActivity$Companion;", "", "()V", "KEY_NOTE_ID", "", "KEY_TITLE", "MAX_POLL_ATTEMPTS", "", "POLL_INTERVAL_MS", "", "PROGRESS_UPDATE_INTERVAL_MS", "SEEK_OFFSET_MS", "dp12", "getDp12", "()I", "dp12$delegate", "Lkotlin/Lazy;", "dp16", "getDp16", "dp16$delegate", "dp2", "getDp2", "dp2$delegate", "dp32", "getDp32", "dp32$delegate", "dp6_5", "getDp6_5", "dp6_5$delegate", "dp8", "getDp8", "dp8$delegate", "editedNoteCourseName", "getEditedNoteCourseName", "()Ljava/lang/String;", "setEditedNoteCourseName", "(Ljava/lang/String;)V", "editedNoteId", "getEditedNoteId", "()J", "setEditedNoteId", "(J)V", "editedNoteTitle", "getEditedNoteTitle", "setEditedNoteTitle", "needRefreshList", "", "getNeedRefreshList", "()Z", "setNeedRefreshList", "(Z)V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final int getDp32() {
            return ((Number) NoteDetailActivity.dp32$delegate.getValue()).intValue();
        }

        public final int getDp16() {
            return ((Number) NoteDetailActivity.dp16$delegate.getValue()).intValue();
        }

        public final int getDp12() {
            return ((Number) NoteDetailActivity.dp12$delegate.getValue()).intValue();
        }

        public final int getDp8() {
            return ((Number) NoteDetailActivity.dp8$delegate.getValue()).intValue();
        }

        public final int getDp6_5() {
            return ((Number) NoteDetailActivity.dp6_5$delegate.getValue()).intValue();
        }

        public final int getDp2() {
            return ((Number) NoteDetailActivity.dp2$delegate.getValue()).intValue();
        }

        public final long getEditedNoteId() {
            return NoteDetailActivity.editedNoteId;
        }

        public final void setEditedNoteId(long j) {
            NoteDetailActivity.editedNoteId = j;
        }

        @Nullable
        public final String getEditedNoteTitle() {
            return NoteDetailActivity.editedNoteTitle;
        }

        public final void setEditedNoteTitle(@Nullable String str) {
            NoteDetailActivity.editedNoteTitle = str;
        }

        @Nullable
        public final String getEditedNoteCourseName() {
            return NoteDetailActivity.editedNoteCourseName;
        }

        public final void setEditedNoteCourseName(@Nullable String str) {
            NoteDetailActivity.editedNoteCourseName = str;
        }

        public final boolean getNeedRefreshList() {
            return NoteDetailActivity.needRefreshList;
        }

        public final void setNeedRefreshList(boolean z) {
            NoteDetailActivity.needRefreshList = z;
        }
    }

    public final List<String> getTabTitles() {
        return (List) this.tabTitles.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        Long longOrNull;
        String stringExtra = getIntent().getStringExtra("noteId");
        this.noteId = (stringExtra == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(stringExtra)) == null) ? -1L : longOrNull.longValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        View viewFindViewById = findViewById(R$id.cl_nav_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.clNavBar = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.ll_course_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.llCourseInfo = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.cl_audio_player);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.clAudioPlayer = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivBack = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.iv_edit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivEdit = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.iv_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivMore = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.iv_share);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivShare = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.tv_course_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvCourseName = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.tv_create_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.tvCreateTime = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.seek_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.seekBar = (SeekBar) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.tv_current_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.tvCurrentTime = (TextView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.tv_total_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.tvTotalTime = (TextView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.tv_speed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.tvSpeed = (TextView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R$id.iv_rewind);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.ivRewind = (ImageView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R$id.fl_play);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.flPlay = (FrameLayout) viewFindViewById16;
        View viewFindViewById17 = findViewById(R$id.iv_play);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.ivPlay = (ImageView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R$id.iv_forward);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.ivForward = (ImageView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R$id.iv_play_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.ivPlayLoading = (ImageView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R$id.tab_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.tabLayout = (TabLayout) viewFindViewById20;
        View viewFindViewById21 = findViewById(R$id.viewPager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.viewPager = (ViewPager2) viewFindViewById21;
        View viewFindViewById22 = findViewById(R$id.fl_single_fragment);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.flSingleFragment = (FrameLayout) viewFindViewById22;
        View viewFindViewById23 = findViewById(R$id.group_edit_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.groupEditTitle = (Group) viewFindViewById23;
        View viewFindViewById24 = findViewById(R$id.ll_top_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.llTopContainer = (LinearLayout) viewFindViewById24;
        setupTitle();
        setPlayIcon(false);
        ConstraintLayout constraintLayout = this.clAudioPlayer;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAudioPlayer");
            constraintLayout = null;
        }
        ViewExtensionsKt.gone(constraintLayout);
        registerListeners();
        NoteBackgroundManager noteBackgroundManager = NoteBackgroundManager.INSTANCE;
        applyNoteTheme(noteBackgroundManager.getNoteTheme());
        getViewModel().getNoteBgTheme().setValue(noteBackgroundManager.getNoteTheme());
        observeNoteDetail();
        fetchNoteDetail();
    }

    public final void setupTitle() {
        String stringExtra = getIntent().getStringExtra("title");
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        if (stringExtra == null) {
            stringExtra = "";
        }
        textView.setText(stringExtra);
    }

    public final void setupTabs() {
        if (this.mediator != null) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        NoteDetailPagerAdapter noteDetailPagerAdapter = new NoteDetailPagerAdapter(supportFragmentManager, lifecycle);
        ViewPager2 viewPager2 = this.viewPager;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setAdapter(noteDetailPagerAdapter);
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        ViewPager2 viewPager23 = this.viewPager;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager23 = null;
        }
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(tabLayout, viewPager23, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$$ExternalSyntheticLambda7
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                NoteDetailActivity.setupTabs$lambda$0(this.f$0, tab, i);
            }
        });
        this.mediator = tabLayoutMediator;
        tabLayoutMediator.attach();
        ViewPager2 viewPager24 = this.viewPager;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager22 = viewPager24;
        }
        viewPager22.setCurrentItem(1, false);
        modifyTabStyle(NoteBackgroundManager.INSTANCE.getNoteTheme());
    }

    public static final void setupTabs$lambda$0(NoteDetailActivity this$0, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tab, "tab");
        tab.setText((CharSequence) CollectionsKt___CollectionsKt.getOrNull(this$0.getTabTitles(), i));
    }

    public final void setupOfficialMode() {
        ConstraintLayout constraintLayout = this.clAudioPlayer;
        FrameLayout frameLayout = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAudioPlayer");
            constraintLayout = null;
        }
        ViewExtensionsKt.gone(constraintLayout);
        LinearLayout linearLayout = this.llTopContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llTopContainer");
            linearLayout = null;
        }
        ViewExtensionsKt.gone(linearLayout);
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        ViewExtensionsKt.gone(tabLayout);
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        ViewExtensionsKt.gone(viewPager2);
        FrameLayout frameLayout2 = this.flSingleFragment;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flSingleFragment");
        } else {
            frameLayout = frameLayout2;
        }
        ViewExtensionsKt.visible(frameLayout);
        getSupportFragmentManager().beginTransaction().replace(R$id.fl_single_fragment, new SmartNoteFragment()).commitAllowingStateLoss();
    }

    private final void registerListeners() {
        ImageView imageView = this.ivBack;
        SeekBar seekBar = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.registerListeners.1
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
                NoteDetailActivity.this.finish();
            }
        });
        ImageView imageView2 = this.ivEdit;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEdit");
            imageView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.registerListeners.2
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
                Logger.viewClick$default(Logger.INSTANCE, "page_note_detail", BlockEnum.NOTE_DETAIL_EDIT_TITLE.getBlock(), null, 4, null);
                NoteDetailActivity.this.showEditNameDialog();
            }
        });
        ImageView imageView3 = this.ivMore;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMore");
            imageView3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView3, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.registerListeners.3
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
                Logger.viewClick$default(Logger.INSTANCE, "page_note_detail", BlockEnum.NOTE_DETAIL_MORE_MENU.getBlock(), null, 4, null);
                NoteDetailActivity.this.showMoreDialog();
            }
        });
        ImageView imageView4 = this.ivShare;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivShare");
            imageView4 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView4, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.registerListeners.4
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
                Logger.viewClick$default(Logger.INSTANCE, "page_note_detail", BlockEnum.NOTE_DETAIL_SHARE.getBlock(), null, 4, null);
                NoteDetailActivity.this.shareNote();
            }
        });
        FrameLayout frameLayout = this.flPlay;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flPlay");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.registerListeners.5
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
                NoteDetailActivity.this.handlePlayPause();
            }
        });
        ImageView imageView5 = this.ivRewind;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRewind");
            imageView5 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView5, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.registerListeners.6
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
                NoteDetailActivity.this.seekRelative(-15000);
            }
        });
        ImageView imageView6 = this.ivForward;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivForward");
            imageView6 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView6, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.registerListeners.7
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
                NoteDetailActivity.this.seekRelative(15000);
            }
        });
        TextView textView = this.tvSpeed;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSpeed");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.registerListeners.8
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
                NoteDetailActivity.this.switchSpeed();
            }
        });
        SeekBar seekBar2 = this.seekBar;
        if (seekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
        } else {
            seekBar = seekBar2;
        }
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.registerListeners.9
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(@Nullable SeekBar bar, int progress, boolean fromUser) {
                if (fromUser) {
                    long j = ((long) progress) * NoteDetailActivity.this.audioDurationMs;
                    SeekBar seekBar3 = NoteDetailActivity.this.seekBar;
                    TextView textView2 = null;
                    if (seekBar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                        seekBar3 = null;
                    }
                    long max = j / ((long) seekBar3.getMax());
                    TextView textView3 = NoteDetailActivity.this.tvCurrentTime;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCurrentTime");
                    } else {
                        textView2 = textView3;
                    }
                    textView2.setText(TranscriptSegmentKt.formatTranscriptDuration(max));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(@Nullable SeekBar bar) {
                NoteDetailActivity.this.isUserSeeking = true;
                NoteDetailActivity.this.switchSeekBarStyle(true);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(@Nullable SeekBar bar) {
                NoteDetailActivity.this.isUserSeeking = false;
                NoteDetailActivity.this.switchSeekBarStyle(false);
                long progress = ((long) (bar != null ? bar.getProgress() : 0)) * NoteDetailActivity.this.audioDurationMs;
                SeekBar seekBar3 = NoteDetailActivity.this.seekBar;
                if (seekBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    seekBar3 = null;
                }
                NoteDetailActivity.this.getMediaPlayer().seekTo((int) (progress / ((long) seekBar3.getMax())));
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailActivity$fetchNoteDetail$1 */
    /* JADX INFO: compiled from: NoteDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailActivity$fetchNoteDetail$1", m86453f = "NoteDetailActivity.kt", m86454i = {}, m86455l = {com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_GET_CUR_UI_FPS}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C212051(Continuation<? super C212051> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NoteDetailActivity.this.new C212051(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            NoteDetailViewModel viewModel;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BaseActivity.showLoading$default(NoteDetailActivity.this, null, null, null, Boxing.boxInt(R.color.transparent), null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null);
                    NoteDetailViewModel viewModel2 = NoteDetailActivity.this.getViewModel();
                    long j = NoteDetailActivity.this.noteId;
                    this.label = 1;
                    if (viewModel2.getAINoteDetail(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (!viewModel.getIsInitialStatusDone()) {
                    NoteDetailActivity.this.hideLoading();
                }
                return Unit.INSTANCE;
            } finally {
                if (!NoteDetailActivity.this.getViewModel().getIsInitialStatusDone()) {
                    NoteDetailActivity.this.hideLoading();
                }
            }
        }
    }

    public final void fetchNoteDetail() {
        if (this.noteId < 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C212051(null), 3, null);
    }

    public static final void observeNoteDetail$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void observeNoteDetail() {
        MutableLiveData<BaseResponse<AINoteItem>> noteDetailInfo = getViewModel().getNoteDetailInfo();
        final Function1<BaseResponse<AINoteItem>, Unit> function1 = new Function1<BaseResponse<AINoteItem>, Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.observeNoteDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<AINoteItem> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<AINoteItem> baseResponse) {
                ErrorCode code;
                if (baseResponse != null && baseResponse.getIsSuccessful()) {
                    AINoteItem data = baseResponse.getData();
                    if (data != null) {
                        NoteDetailActivity.this.renderNoteDetail(data);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual((baseResponse == null || (code = baseResponse.getCode()) == null) ? null : code.getValue(), "FAIL_SERV_BIZ_NOTE_NOT_EXIST")) {
                    ImageView imageView = NoteDetailActivity.this.ivShare;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivShare");
                        imageView = null;
                    }
                    ViewExtensionsKt.gone(imageView);
                    ImageView imageView2 = NoteDetailActivity.this.ivMore;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivMore");
                        imageView2 = null;
                    }
                    ViewExtensionsKt.gone(imageView2);
                    String message = baseResponse.getMessage();
                    if (message == null) {
                        message = Resource.getString(R$string.note_detail_not_exist);
                    }
                    ToastUtils.showToast$default(message, 0, 2, null);
                    NoteDetailActivity noteDetailActivity = NoteDetailActivity.this;
                    String message2 = baseResponse.getMessage();
                    if (message2 == null) {
                        message2 = NoteDetailActivity.this.getString(com.tmall.campus.apicenter.R$string.common_error_tip);
                        Intrinsics.checkNotNullExpressionValue(message2, "getString(...)");
                    }
                    noteDetailActivity.showEmptyPage(message2);
                    return;
                }
                ImageView imageView3 = NoteDetailActivity.this.ivShare;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivShare");
                    imageView3 = null;
                }
                ViewExtensionsKt.gone(imageView3);
                String string = NoteDetailActivity.this.getString(com.tmall.campus.apicenter.R$string.common_server_error_toast);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ToastUtils.showToast$default(string, 0, 2, null);
                NoteDetailActivity noteDetailActivity2 = NoteDetailActivity.this;
                String string2 = noteDetailActivity2.getString(com.tmall.campus.apicenter.R$string.common_error_tip);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                noteDetailActivity2.showEmptyPage(string2);
            }
        };
        noteDetailInfo.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NoteDetailActivity.observeNoteDetail$lambda$1(function1, obj);
            }
        });
        MutableLiveData<String> smartNoteContent = getViewModel().getSmartNoteContent();
        final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.observeNoteDetail.2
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
                if (NoteDetailActivity.this.getViewModel().getIsInitialStatusDone()) {
                    NoteDetailActivity.this.hideLoading();
                }
            }
        };
        smartNoteContent.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NoteDetailActivity.observeNoteDetail$lambda$2(function12, obj);
            }
        });
        MutableLiveData<List<TranscriptItem>> transcriptItems = getViewModel().getTranscriptItems();
        final Function1<List<? extends TranscriptItem>, Unit> function13 = new Function1<List<? extends TranscriptItem>, Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.observeNoteDetail.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends TranscriptItem> list) {
                invoke2((List<TranscriptItem>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TranscriptItem> list) {
                if (NoteDetailActivity.this.getViewModel().getIsInitialStatusDone()) {
                    NoteDetailActivity.this.hideLoading();
                }
            }
        };
        transcriptItems.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NoteDetailActivity.observeNoteDetail$lambda$3(function13, obj);
            }
        });
        MutableLiveData<List<ChapterItem>> chapterItems = getViewModel().getChapterItems();
        final Function1<List<? extends ChapterItem>, Unit> function14 = new Function1<List<? extends ChapterItem>, Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.observeNoteDetail.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ChapterItem> list) {
                invoke2((List<ChapterItem>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ChapterItem> list) {
                if (NoteDetailActivity.this.getViewModel().getIsInitialStatusDone()) {
                    NoteDetailActivity.this.hideLoading();
                }
            }
        };
        chapterItems.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NoteDetailActivity.observeNoteDetail$lambda$4(function14, obj);
            }
        });
    }

    public static final void observeNoteDetail$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeNoteDetail$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeNoteDetail$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void showEmptyPage(String tip) {
        LinearLayout linearLayout = this.llCourseInfo;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llCourseInfo");
            linearLayout = null;
        }
        ViewExtensionsKt.gone(linearLayout);
        ConstraintLayout constraintLayout = this.clAudioPlayer;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAudioPlayer");
            constraintLayout = null;
        }
        ViewExtensionsKt.gone(constraintLayout);
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        ViewExtensionsKt.gone(tabLayout);
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        ViewExtensionsKt.gone(viewPager2);
        FrameLayout frameLayout = this.flSingleFragment;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flSingleFragment");
            frameLayout = null;
        }
        ViewExtensionsKt.gone(frameLayout);
        Group group = this.groupEditTitle;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupEditTitle");
            group = null;
        }
        ViewExtensionsKt.gone(group);
        ConstraintLayout constraintLayout2 = this.clNavBar;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clNavBar");
            constraintLayout2 = null;
        }
        Resource resource = Resource.INSTANCE;
        constraintLayout2.setBackgroundColor(resource.getColor(R$color.white));
        ConstraintLayout constraintLayout3 = this.clNavBar;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clNavBar");
            constraintLayout3 = null;
        }
        Object parent = constraintLayout3.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.setBackgroundColor(resource.getColor(R$color.white));
        }
        BaseActivity.showErrorView$default(this, R$drawable.ic_empty, null, tip, false, 2, null);
    }

    public final void renderNoteDetail(AINoteItem note) {
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        String title = note.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        TextView textView2 = this.tvCourseName;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCourseName");
            textView2 = null;
        }
        String groupName = note.getGroupName();
        if (groupName == null) {
            groupName = "";
        }
        textView2.setText(groupName);
        TextView textView3 = this.tvCreateTime;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCreateTime");
            textView3 = null;
        }
        String gmtCreate = note.getGmtCreate();
        textView3.setText(gmtCreate != null ? gmtCreate : "");
        this.noteSummary = note.getSummary();
        this.sourceNickname = note.getSourceNickname();
        this.sourceAvatar = note.getSourceAvatar();
        this.sourceHavanaId = note.getSourceHavanaIdEncrypted();
        this.collected = note.getCollected();
        this.collectedNoteId = note.getId();
        this.color = note.getColor();
        this.createType = note.getCreateType();
        this.isAuthor = note.isAuthor();
        this.author = note.getAuthor();
        this.isOfficial = Intrinsics.areEqual(note.getNoteAttr(), "OFFICIAL");
        if (Intrinsics.areEqual(this.isAuthor, Boolean.TRUE)) {
            ImageView imageView = this.ivEdit;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEdit");
                imageView = null;
            }
            ViewExtensionsKt.visible(imageView);
            TextView textView4 = this.tvTitle;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView4 = null;
            }
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NoteDetailActivity.renderNoteDetail$lambda$6(this.f$0, view);
                }
            });
        } else {
            ImageView imageView2 = this.ivEdit;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEdit");
                imageView2 = null;
            }
            ViewExtensionsKt.gone(imageView2);
            TextView textView5 = this.tvTitle;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView5 = null;
            }
            textView5.setOnClickListener(null);
        }
        String outputMp3Path = note.getOutputMp3Path();
        if (outputMp3Path == null || outputMp3Path.length() == 0) {
            hideAudioPlayer();
        } else if (!Intrinsics.areEqual(this.audioUrl, outputMp3Path)) {
            this.audioUrl = outputMp3Path;
            ConstraintLayout constraintLayout = this.clAudioPlayer;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAudioPlayer");
                constraintLayout = null;
            }
            ViewExtensionsKt.visible(constraintLayout);
            resolveAudioDuration(this.audioUrl);
        }
        if (this.isFirstRender) {
            this.isFirstRender = false;
            getViewModel().setInitialStatusDone(Intrinsics.areEqual(note.getStatus(), "DONE"));
            TextView textView6 = this.tvCurrentTime;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCurrentTime");
                textView6 = null;
            }
            textView6.setText(TranscriptSegmentKt.formatTranscriptDuration(0L));
            if (Intrinsics.areEqual(note.getStatus(), "STREAMING") && !AudioTransRepository.INSTANCE.isSessionActive()) {
                String string = getString(R$string.audio_trans_abnormal_exit);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ToastUtils.showToast$default(string, 0, 2, null);
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C212202(note, null), 3, null);
            }
            if (this.isOfficial) {
                setupOfficialMode();
            } else {
                setupTabs();
            }
            applyNoteTheme(NoteBackgroundManager.INSTANCE.getNoteTheme());
        }
        startPollingIfNeeded(note);
    }

    public static final void renderNoteDetail$lambda$6(NoteDetailActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.INSTANCE.viewClick("page_note_detail", BlockEnum.NOTE_DETAIL_EDIT_TITLE.getBlock(), (Map<String, String>) null);
        this$0.showEditNameDialog();
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailActivity$renderNoteDetail$2 */
    /* JADX INFO: compiled from: NoteDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailActivity$renderNoteDetail$2", m86453f = "NoteDetailActivity.kt", m86454i = {}, m86455l = {com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212202 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AINoteItem $note;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212202(AINoteItem aINoteItem, Continuation<? super C212202> continuation) {
            super(2, continuation);
            this.$note = aINoteItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NoteDetailActivity.this.new C212202(this.$note, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212202) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
                long j = NoteDetailActivity.this.noteId;
                String groupName = this.$note.getGroupName();
                this.label = 1;
                if (aINoteRepository.endAudioTransTask(j, 0L, groupName, this) == coroutine_suspended) {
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

    public final void startPollingIfNeeded(AINoteItem note) {
        String status = note.getStatus();
        if (Intrinsics.areEqual(status, "DONE") || Intrinsics.areEqual(status, "FAILED")) {
            Job job = this.pollingJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, null, 1, null);
            }
            this.pollingJob = null;
            return;
        }
        Job job2 = this.pollingJob;
        if (job2 == null || !job2.isActive()) {
            this.pollingJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C212271(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailActivity$startPollingIfNeeded$1 */
    /* JADX INFO: compiled from: NoteDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailActivity$startPollingIfNeeded$1", m86453f = "NoteDetailActivity.kt", m86454i = {}, m86455l = {400, 401}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        int label;

        public C212271(Continuation<? super C212271> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NoteDetailActivity.this.new C212271(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0064 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0062 -> B:7:0x0019). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            NoteDetailActivity noteDetailActivity;
            int i;
            int i2;
            NoteDetailActivity noteDetailActivity2;
            int i3;
            int i4;
            NoteDetailViewModel viewModel;
            long j;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i5 = this.label;
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                noteDetailActivity = NoteDetailActivity.this;
                i = 120;
                i2 = 0;
                if (i2 >= i) {
                }
            } else if (i5 == 1) {
                i4 = this.I$1;
                i3 = this.I$0;
                noteDetailActivity2 = (NoteDetailActivity) this.L$0;
                ResultKt.throwOnFailure(obj);
                viewModel = noteDetailActivity2.getViewModel();
                j = noteDetailActivity2.noteId;
                this.L$0 = noteDetailActivity2;
                this.I$0 = i3;
                this.I$1 = i4;
                this.label = 2;
                if (viewModel.getAINoteDetail(j, this) == coroutine_suspended) {
                }
                noteDetailActivity = noteDetailActivity2;
                int i6 = i3;
                i2 = i4 + 1;
                i = i6;
                if (i2 >= i) {
                }
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = this.I$1;
                i3 = this.I$0;
                noteDetailActivity2 = (NoteDetailActivity) this.L$0;
                ResultKt.throwOnFailure(obj);
                noteDetailActivity = noteDetailActivity2;
                int i62 = i3;
                i2 = i4 + 1;
                i = i62;
                if (i2 >= i) {
                    this.L$0 = noteDetailActivity;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.label = 1;
                    if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    noteDetailActivity2 = noteDetailActivity;
                    int i7 = i2;
                    i3 = i;
                    i4 = i7;
                    viewModel = noteDetailActivity2.getViewModel();
                    j = noteDetailActivity2.noteId;
                    this.L$0 = noteDetailActivity2;
                    this.I$0 = i3;
                    this.I$1 = i4;
                    this.label = 2;
                    if (viewModel.getAINoteDetail(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    noteDetailActivity = noteDetailActivity2;
                    int i622 = i3;
                    i2 = i4 + 1;
                    i = i622;
                    if (i2 >= i) {
                        return Unit.INSTANCE;
                    }
                }
            }
        }
    }

    public final void showEditNameDialog() {
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        final String string = textView.getText().toString();
        TextView textView2 = this.tvCourseName;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCourseName");
            textView2 = null;
        }
        final String string2 = textView2.getText().toString();
        EditNoteNameDialog onConfirmListener = new EditNoteNameDialog().setNoteName(string).setCourseName(string2).setOnConfirmListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.showEditNameDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, String str2) {
                invoke2(str, str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailActivity$showEditNameDialog$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: NoteDetailActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailActivity$showEditNameDialog$1$1", m86453f = "NoteDetailActivity.kt", m86454i = {}, m86455l = {417}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $groupName;
                final /* synthetic */ String $noteName;
                int label;
                final /* synthetic */ NoteDetailActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(NoteDetailActivity noteDetailActivity, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = noteDetailActivity;
                    this.$noteName = str;
                    this.$groupName = str2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$noteName, this.$groupName, continuation);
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
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            BaseActivity.showLoading$default(this.this$0, null, null, null, Boxing.boxInt(R.color.transparent), null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null);
                            NoteDetailViewModel viewModel = this.this$0.getViewModel();
                            long j = this.this$0.noteId;
                            String str = this.$noteName;
                            String str2 = this.$groupName;
                            this.label = 1;
                            obj = viewModel.editNoteTitleInfo(j, str, str2, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        TextView textView = null;
                        if (((Boolean) obj).booleanValue()) {
                            String string = this.this$0.getString(R$string.note_edit_name_success);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            ToastUtils.showToast$default(string, 0, 2, null);
                            TextView textView2 = this.this$0.tvTitle;
                            if (textView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                                textView2 = null;
                            }
                            textView2.setText(this.$noteName);
                            TextView textView3 = this.this$0.tvCourseName;
                            if (textView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvCourseName");
                            } else {
                                textView = textView3;
                            }
                            textView.setText(this.$groupName);
                            Companion companion = NoteDetailActivity.INSTANCE;
                            companion.setEditedNoteId(this.this$0.noteId);
                            companion.setEditedNoteTitle(this.$noteName);
                            companion.setEditedNoteCourseName(this.$groupName);
                            LiveEventBus.send$default(LiveEventBus.INSTANCE, new NoteEditEvent(), false, false, 4, null);
                        } else {
                            String string2 = this.this$0.getString(R$string.note_edit_name_failed);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            ToastUtils.showToast$default(string2, 0, 2, null);
                        }
                        this.this$0.hideLoading();
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        this.this$0.hideLoading();
                        throw th;
                    }
                }
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String noteName, @NotNull String groupName) {
                Intrinsics.checkNotNullParameter(noteName, "noteName");
                Intrinsics.checkNotNullParameter(groupName, "groupName");
                if (Intrinsics.areEqual(noteName, string) && Intrinsics.areEqual(groupName, string2)) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(this, noteName, groupName, null), 3, null);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onConfirmListener.show(supportFragmentManager, (String) null);
    }

    public final void showMoreDialog() {
        NoteDetailMoreDialog onBackgroundClickListener = new NoteDetailMoreDialog().setIsAuthor(this.isAuthor).setCollected(this.collected).setOnDeleteClickListener(new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.showMoreDialog.1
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
                NoteDetailActivity.this.deleteNote();
            }
        }).setOnFavoriteClickListener(new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.showMoreDialog.2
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
                NoteDetailActivity.this.toggleFavorite();
            }
        }).setOnBackgroundClickListener(new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.showMoreDialog.3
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
                NoteDetailActivity.this.showBackgroundDialog();
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onBackgroundClickListener.show(supportFragmentManager, (String) null);
    }

    public final void deleteNote() {
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.note_detail_delete_confirm_title), Resource.getString(R$string.note_detail_delete_confirm_content), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_positive_text), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_negative_text));
        normalConfirmDialogNewInstance.setContentGravity(GravityCompat.START);
        ConfirmDialog onDismissListener = normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.deleteNote.2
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
                    NoteDetailActivity.this.performDeleteNote();
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onDismissListener.show(supportFragmentManager, (String) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailActivity$performDeleteNote$1 */
    /* JADX INFO: compiled from: NoteDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailActivity$performDeleteNote$1", m86453f = "NoteDetailActivity.kt", m86454i = {}, m86455l = {464}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C212101(Continuation<? super C212101> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NoteDetailActivity.this.new C212101(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BaseActivity.showLoading$default(NoteDetailActivity.this, null, null, null, Boxing.boxInt(R.color.transparent), null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null);
                    NoteDetailViewModel viewModel = NoteDetailActivity.this.getViewModel();
                    long j = NoteDetailActivity.this.noteId;
                    this.label = 1;
                    obj = viewModel.deleteNote(j, this);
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
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new NoteDeleteEvent(NoteDetailActivity.this.noteId, NoteDetailActivity.this.audioDurationMs), false, false, 4, null);
                    String string = NoteDetailActivity.this.getString(com.tmall.campus.p1499ui.R$string.delete_success);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    ToastUtils.showToast$default(string, 0, 2, null);
                    NoteDetailActivity.this.finish();
                } else {
                    String string2 = NoteDetailActivity.this.getString(com.tmall.campus.p1499ui.R$string.delete_failed);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    ToastUtils.showToast$default(string2, 0, 2, null);
                }
                NoteDetailActivity.this.hideLoading();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                NoteDetailActivity.this.hideLoading();
                throw th;
            }
        }
    }

    public final void performDeleteNote() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C212101(null), 3, null);
    }

    public final void showBackgroundDialog() {
        NoteBackgroundDialog onConfirmListener = new NoteBackgroundDialog().setSelectedType(NoteBackgroundManager.INSTANCE.getNoteTheme()).setOnConfirmListener(new Function1<String, Unit>() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity.showBackgroundDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String theme) {
                Intrinsics.checkNotNullParameter(theme, "theme");
                NoteBackgroundManager.INSTANCE.saveNoteTheme(theme);
                NoteDetailActivity.this.applyNoteTheme(theme);
                NoteDetailActivity.this.getViewModel().getNoteBgTheme().setValue(theme);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onConfirmListener.show(supportFragmentManager, (String) null);
    }

    public final void applyNoteTheme(String theme) {
        modifyBackground(theme);
        modifyPadding(theme);
        modifyTabStyle(theme);
    }

    public final void modifyBackground(String theme) {
        View viewFindViewById = findViewById(R.id.content);
        if (viewFindViewById != null) {
            FrameLayout frameLayout = null;
            ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
            View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
            if (childAt == null) {
                return;
            }
            if (Intrinsics.areEqual(theme, "PLAIN")) {
                childAt.setBackgroundResource(com.tmall.campus.ainote.R$drawable.bg_note_detail_page_plain);
                ConstraintLayout constraintLayout = this.clAudioPlayer;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAudioPlayer");
                    constraintLayout = null;
                }
                Resource resource = Resource.INSTANCE;
                constraintLayout.setBackground(resource.getDrawable(R$drawable.bg_f8f8f8_8));
                LinearLayout linearLayout = this.llTopContainer;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llTopContainer");
                    linearLayout = null;
                }
                linearLayout.setBackground(resource.getDrawable(R$drawable.bg_white_top_16));
                ViewPager2 viewPager2 = this.viewPager;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager2 = null;
                }
                viewPager2.setBackgroundColor(resource.getColor(R$color.white));
                if (this.isOfficial) {
                    FrameLayout frameLayout2 = this.flSingleFragment;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flSingleFragment");
                    } else {
                        frameLayout = frameLayout2;
                    }
                    frameLayout.setBackground(resource.getDrawable(R$drawable.bg_white_top_16));
                    return;
                }
                FrameLayout frameLayout3 = this.flSingleFragment;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flSingleFragment");
                    frameLayout3 = null;
                }
                frameLayout3.setBackground(null);
                return;
            }
            if (Intrinsics.areEqual(theme, "LINED")) {
                childAt.setBackgroundResource(com.tmall.campus.ainote.R$drawable.bg_note_detail_page);
                ConstraintLayout constraintLayout2 = this.clAudioPlayer;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAudioPlayer");
                    constraintLayout2 = null;
                }
                Resource resource2 = Resource.INSTANCE;
                constraintLayout2.setBackground(resource2.getDrawable(com.tmall.campus.ainote.R$drawable.bg_note_detail_player));
                LinearLayout linearLayout2 = this.llTopContainer;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llTopContainer");
                    linearLayout2 = null;
                }
                linearLayout2.setBackground(null);
                ViewPager2 viewPager22 = this.viewPager;
                if (viewPager22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager22 = null;
                }
                viewPager22.setBackgroundColor(resource2.getColor(R.color.transparent));
                FrameLayout frameLayout4 = this.flSingleFragment;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flSingleFragment");
                } else {
                    frameLayout = frameLayout4;
                }
                frameLayout.setBackgroundColor(resource2.getColor(R.color.transparent));
            }
        }
    }

    public final void modifyPadding(String theme) {
        LinearLayout linearLayout = this.llTopContainer;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llTopContainer");
            linearLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (Intrinsics.areEqual(theme, "PLAIN")) {
            LinearLayout linearLayout3 = this.llTopContainer;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTopContainer");
                linearLayout3 = null;
            }
            Companion companion = INSTANCE;
            linearLayout3.setPadding(companion.getDp12(), companion.getDp12(), companion.getDp12(), companion.getDp12());
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = companion.getDp8();
            LinearLayout linearLayout4 = this.llTopContainer;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTopContainer");
            } else {
                linearLayout2 = linearLayout4;
            }
            linearLayout2.setLayoutParams(layoutParams2);
            return;
        }
        if (Intrinsics.areEqual(theme, "LINED")) {
            LinearLayout linearLayout5 = this.llTopContainer;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTopContainer");
                linearLayout5 = null;
            }
            Companion companion2 = INSTANCE;
            linearLayout5.setPadding(companion2.getDp32(), 0, companion2.getDp12(), companion2.getDp12());
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = companion2.getDp12();
            LinearLayout linearLayout6 = this.llTopContainer;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTopContainer");
            } else {
                linearLayout2 = linearLayout6;
            }
            linearLayout2.setLayoutParams(layoutParams2);
        }
    }

    public final void modifyTabStyle(String theme) {
        TabLayout tabLayout = null;
        if (Intrinsics.areEqual(theme, "PLAIN")) {
            TabLayout tabLayout2 = this.tabLayout;
            if (tabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout2 = null;
            }
            tabLayout2.setBackgroundResource(R$drawable.bg_edit_profile);
            TabLayout tabLayout3 = this.tabLayout;
            if (tabLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout3 = null;
            }
            tabLayout3.setSelectedTabIndicator(com.tmall.campus.ainote.R$drawable.bg_tab_note_indicator);
            TabLayout tabLayout4 = this.tabLayout;
            if (tabLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout4 = null;
            }
            tabLayout4.setSelectedTabIndicatorColor(0);
            TabLayout tabLayout5 = this.tabLayout;
            if (tabLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout5 = null;
            }
            tabLayout5.setTabGravity(0);
            TabLayout tabLayout6 = this.tabLayout;
            if (tabLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout6 = null;
            }
            tabLayout6.setTabIndicatorFullWidth(true);
            TabLayout tabLayout7 = this.tabLayout;
            if (tabLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout7 = null;
            }
            tabLayout7.setSelectedTabIndicatorGravity(3);
            TabLayout tabLayout8 = this.tabLayout;
            if (tabLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout8 = null;
            }
            tabLayout8.setSelectedTabIndicatorHeight(-1);
            TabLayout tabLayout9 = this.tabLayout;
            if (tabLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout9 = null;
            }
            tabLayout9.post(new Runnable() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NoteDetailActivity.modifyTabStyle$lambda$9(this.f$0);
                }
            });
            TabLayout tabLayout10 = this.tabLayout;
            if (tabLayout10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout10 = null;
            }
            Resource resource = Resource.INSTANCE;
            tabLayout10.setTabTextColors(resource.getColor(R$color.color_666666), resource.getColor(R$color.color_191919));
            TabLayout tabLayout11 = this.tabLayout;
            if (tabLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout11 = null;
            }
            ViewGroup.LayoutParams layoutParams = tabLayout11.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = 0;
            TabLayout tabLayout12 = this.tabLayout;
            if (tabLayout12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            } else {
                tabLayout = tabLayout12;
            }
            tabLayout.setLayoutParams(layoutParams2);
            return;
        }
        if (Intrinsics.areEqual(theme, "LINED")) {
            TabLayout tabLayout13 = this.tabLayout;
            if (tabLayout13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout13 = null;
            }
            tabLayout13.setBackgroundColor(0);
            TabLayout tabLayout14 = this.tabLayout;
            if (tabLayout14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout14 = null;
            }
            tabLayout14.setSelectedTabIndicator(com.tmall.campus.ainote.R$drawable.bg_note_detail_tab_indicator);
            TabLayout tabLayout15 = this.tabLayout;
            if (tabLayout15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout15 = null;
            }
            Resource resource2 = Resource.INSTANCE;
            tabLayout15.setSelectedTabIndicatorColor(resource2.getColor(R$color.color_36353D));
            TabLayout tabLayout16 = this.tabLayout;
            if (tabLayout16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout16 = null;
            }
            tabLayout16.setTabGravity(2);
            TabLayout tabLayout17 = this.tabLayout;
            if (tabLayout17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout17 = null;
            }
            tabLayout17.setTabIndicatorFullWidth(false);
            TabLayout tabLayout18 = this.tabLayout;
            if (tabLayout18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout18 = null;
            }
            tabLayout18.setSelectedTabIndicatorGravity(0);
            TabLayout tabLayout19 = this.tabLayout;
            if (tabLayout19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout19 = null;
            }
            tabLayout19.setSelectedTabIndicatorHeight((int) Resource.getDimens(R$dimen.dp_3_5));
            TabLayout tabLayout20 = this.tabLayout;
            if (tabLayout20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout20 = null;
            }
            tabLayout20.post(new Runnable() { // from class: com.tmall.campus.ainote.detail.NoteDetailActivity$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    NoteDetailActivity.modifyTabStyle$lambda$10(this.f$0);
                }
            });
            TabLayout tabLayout21 = this.tabLayout;
            if (tabLayout21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout21 = null;
            }
            tabLayout21.setTabTextColors(resource2.getColor(R$color.color_999999), resource2.getColor(R$color.color_36353D));
            TabLayout tabLayout22 = this.tabLayout;
            if (tabLayout22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout22 = null;
            }
            ViewGroup.LayoutParams layoutParams3 = tabLayout22.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            layoutParams4.leftMargin = (int) Resource.getDimens(R$dimen.dp_m_3_5);
            TabLayout tabLayout23 = this.tabLayout;
            if (tabLayout23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            } else {
                tabLayout = tabLayout23;
            }
            tabLayout.setLayoutParams(layoutParams4);
        }
    }

    public static final void modifyTabStyle$lambda$9(NoteDetailActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Companion companion = INSTANCE;
        this$0.updateTabPadding(companion.getDp12(), companion.getDp2());
    }

    public static final void modifyTabStyle$lambda$10(NoteDetailActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateTabPadding(INSTANCE.getDp6_5(), 0);
    }

    public final void updateTabPadding(int horizontal, int vertical) {
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        View childAt = tabLayout.getChildAt(0);
        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt2 = viewGroup.getChildAt(i);
            if (childAt2 != null) {
                childAt2.setPaddingRelative(horizontal, vertical, horizontal, vertical);
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailActivity$toggleFavorite$1 */
    /* JADX INFO: compiled from: NoteDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailActivity$toggleFavorite$1", m86453f = "NoteDetailActivity.kt", m86454i = {1}, m86455l = {576, 585}, m86456m = "invokeSuspend", m86457n = {DXMsgConstant.DX_MSG_TARGET_ID}, m86458s = {"J$0"})
    public static final class C212291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isCollect;
        long J$0;
        int label;
        final /* synthetic */ NoteDetailActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212291(boolean z, NoteDetailActivity noteDetailActivity, Continuation<? super C212291> continuation) {
            super(2, continuation);
            this.$isCollect = z;
            this.this$0 = noteDetailActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212291(this.$isCollect, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00b2  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            long j;
            Long l;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$isCollect) {
                    Logger.INSTANCE.viewClick("page_note_detail", BlockEnum.NOTE_DETAIL_COLLECT.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, Boxing.boxLong(this.this$0.noteId)));
                    NoteDetailViewModel viewModel = this.this$0.getViewModel();
                    long j2 = this.this$0.noteId;
                    this.label = 1;
                    obj = viewModel.collectNote(j2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    l = (Long) obj;
                    if (l != null) {
                    }
                } else {
                    Long l2 = this.this$0.collectedNoteId;
                    if (l2 != null) {
                        long jLongValue = l2.longValue();
                        NoteDetailViewModel viewModel2 = this.this$0.getViewModel();
                        this.J$0 = jLongValue;
                        this.label = 2;
                        obj = viewModel2.unCollectNote(jLongValue, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j = jLongValue;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        return Unit.INSTANCE;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                l = (Long) obj;
                if (l != null) {
                    ToastUtils.showToast$default(Resource.getString(R$string.note_detail_collect_success), 0, 2, null);
                    this.this$0.collected = Boxing.boxBoolean(true);
                    this.this$0.collectedNoteId = l;
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new NoteCollectEvent(this.this$0.noteId), false, false, 6, null);
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new NoteUncollectEvent(j), false, false, 6, null);
                    ToastUtils.showToast$default(Resource.getString(R$string.note_uncollect_success), 0, 2, null);
                    this.this$0.collected = Boxing.boxBoolean(false);
                    this.this$0.collectedNoteId = null;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void toggleFavorite() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new C212291(!Intrinsics.areEqual(this.collected, Boolean.TRUE), this, null), 2, null);
    }

    public final void shareNote() {
        String nickName;
        String avatar;
        TextView textView = this.tvTitle;
        String avatarUrl = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        String string = textView.getText().toString();
        String str = "tmallcampus://ainote/detail?noteId=" + this.noteId;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.m86450to("noteId", Long.valueOf(this.noteId));
        TextView textView2 = this.tvCourseName;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCourseName");
            textView2 = null;
        }
        pairArr[1] = TuplesKt.m86450to("groupName", textView2.getText().toString());
        pairArr[2] = TuplesKt.m86450to("audioDurationMs", Long.valueOf(this.audioDurationMs));
        Author author = this.author;
        if (author == null || (nickName = author.getNickname()) == null) {
            nickName = this.collected == null ? UserCenter.INSTANCE.getNickName() : null;
        }
        pairArr[3] = TuplesKt.m86450to("sourceNickname", nickName);
        Author author2 = this.author;
        if (author2 != null && (avatar = author2.getAvatar()) != null) {
            avatarUrl = avatar;
        } else if (this.collected == null) {
            avatarUrl = UserCenter.INSTANCE.getAvatarUrl();
        }
        pairArr[4] = TuplesKt.m86450to("sourceAvatar", avatarUrl);
        pairArr[5] = TuplesKt.m86450to("color", this.color);
        ShareUtils.INSTANCE.shareTextPanel(this, new ShareInfo("panel", new ShareData(string, this.noteSummary, null, null, null, ShareType.AINOTE.getType(), JSON.toJSONString(MapsKt__MapsKt.mapOf(pairArr)), null, str, 128, null), null, false, 8, null));
    }

    public final int getPlayIconOffset() {
        return ((Number) this.playIconOffset.getValue()).intValue();
    }

    public final void setPlayIcon(boolean playing) {
        ImageView imageView = this.ivPlay;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
            imageView = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (playing) {
            ImageView imageView3 = this.ivPlay;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
                imageView3 = null;
            }
            imageView3.setImageResource(com.tmall.campus.ainote.R$drawable.ic_purple_pause);
            layoutParams2.leftMargin = 0;
        } else {
            ImageView imageView4 = this.ivPlay;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
                imageView4 = null;
            }
            imageView4.setImageResource(com.tmall.campus.ainote.R$drawable.ic_purple_play);
            layoutParams2.leftMargin = getPlayIconOffset();
        }
        ImageView imageView5 = this.ivPlay;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
        } else {
            imageView2 = imageView5;
        }
        imageView2.setLayoutParams(layoutParams2);
    }

    public final void handlePlayPause() {
        if (getMediaPlayer().getIsPlaying()) {
            getMediaPlayer().pause();
            return;
        }
        String str = this.audioUrl;
        if (str == null || str.length() == 0) {
            return;
        }
        if (!this.isAudioReady) {
            this.pendingPlay = true;
            showPlayLoading(true);
            return;
        }
        Logger.viewClick$default(Logger.INSTANCE, "page_note_detail", BlockEnum.NOTE_DETAIL_AUDIO_PLAY.getBlock(), null, 4, null);
        getMediaPlayer().setPlaybackListener(this.playbackListener);
        if (this.isPlaybackCompleted) {
            this.isPlaybackCompleted = false;
            SeekBar seekBar = this.seekBar;
            if (seekBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                seekBar = null;
            }
            seekBar.setProgress(0);
            TextView textView = this.tvCurrentTime;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCurrentTime");
                textView = null;
            }
            textView.setText(TranscriptSegmentKt.formatTranscriptDuration(0L));
            showPlayLoading(true);
            MediaPlayer mediaPlayer = getMediaPlayer();
            String str2 = this.audioUrl;
            Intrinsics.checkNotNull(str2);
            MediaPlayer.playAudio$default(mediaPlayer, str2, false, 2, null);
            return;
        }
        if (getMediaPlayer().getCurrentPosition() > 0) {
            getMediaPlayer().resume();
            return;
        }
        SeekBar seekBar2 = this.seekBar;
        if (seekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            seekBar2 = null;
        }
        if (seekBar2.getProgress() > 0 && this.audioDurationMs > 0) {
            SeekBar seekBar3 = this.seekBar;
            if (seekBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                seekBar3 = null;
            }
            long progress = ((long) seekBar3.getProgress()) * this.audioDurationMs;
            SeekBar seekBar4 = this.seekBar;
            if (seekBar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                seekBar4 = null;
            }
            this.pendingSeekMs = progress / ((long) seekBar4.getMax());
        }
        showPlayLoading(true);
        MediaPlayer mediaPlayer2 = getMediaPlayer();
        String str3 = this.audioUrl;
        Intrinsics.checkNotNull(str3);
        MediaPlayer.playAudio$default(mediaPlayer2, str3, false, 2, null);
    }

    public final void seekRelative(int offsetMs) {
        if (this.isPlaybackCompleted && offsetMs < 0) {
            this.isPlaybackCompleted = false;
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((int) this.audioDurationMs) + offsetMs, 0);
            this.pendingSeekMs = jCoerceAtLeast;
            updateSeekBarPosition(jCoerceAtLeast);
            getViewModel().getPlaybackPositionMs().setValue(Long.valueOf(jCoerceAtLeast));
            getMediaPlayer().setPlaybackListener(this.playbackListener);
            MediaPlayer mediaPlayer = getMediaPlayer();
            String str = this.audioUrl;
            Intrinsics.checkNotNull(str);
            MediaPlayer.playAudio$default(mediaPlayer, str, false, 2, null);
            return;
        }
        if (getMediaPlayer().getIsPlaying() || getMediaPlayer().getCurrentPosition() != 0) {
            int currentPosition = getMediaPlayer().getCurrentPosition();
            long j = this.audioDurationMs;
            int iCoerceIn = RangesKt___RangesKt.coerceIn(currentPosition + offsetMs, 0, j > 0 ? (int) j : getMediaPlayer().getDuration());
            getMediaPlayer().seekTo(iCoerceIn);
            long j2 = iCoerceIn;
            updateSeekBarPosition(j2);
            getViewModel().getPlaybackPositionMs().setValue(Long.valueOf(j2));
        }
    }

    public final void switchSpeed() {
        String string;
        int i = this.currentSpeedIndex + 1;
        float[] fArr = this.speedOptions;
        int length = i % fArr.length;
        this.currentSpeedIndex = length;
        float f = fArr[length];
        TextView textView = this.tvSpeed;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSpeed");
            textView = null;
        }
        int i2 = (int) f;
        if (f == i2) {
            StringBuilder sb = new StringBuilder();
            sb.append(i2);
            sb.append('x');
            string = sb.toString();
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f);
            sb2.append('x');
            string = sb2.toString();
        }
        textView.setText(string);
        TextView textView2 = this.tvSpeed;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSpeed");
            textView2 = null;
        }
        textView2.setTextColor(Resource.safeParseColor$default(Resource.INSTANCE, f == 1.0f ? "#191919" : "#8474FF", 0, 2, null));
        getMediaPlayer().setSpeed(f);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailActivity$startProgressUpdate$1 */
    /* JADX INFO: compiled from: NoteDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailActivity$startProgressUpdate$1", m86453f = "NoteDetailActivity.kt", m86454i = {0}, m86455l = {756}, m86456m = "invokeSuspend", m86457n = {"$this$launch"}, m86458s = {"L$0"})
    public static final class C212281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C212281(Continuation<? super C212281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C212281 c212281 = NoteDetailActivity.this.new C212281(continuation);
            c212281.L$0 = obj;
            return c212281;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (CoroutineScopeKt.isActive(coroutineScope)) {
                if (!NoteDetailActivity.this.isUserSeeking) {
                    long currentPosition = NoteDetailActivity.this.getMediaPlayer().getCurrentPosition();
                    NoteDetailActivity.this.updateSeekBarPosition(currentPosition);
                    NoteDetailActivity.this.getViewModel().getPlaybackPositionMs().setValue(Boxing.boxLong(currentPosition));
                }
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void startProgressUpdate() {
        stopProgressUpdate();
        this.progressJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C212281(null), 3, null);
    }

    public final void stopProgressUpdate() {
        Job job = this.progressJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.progressJob = null;
    }

    public final void switchSeekBarStyle(boolean active) {
        SeekBar seekBar = this.seekBar;
        SeekBar seekBar2 = null;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            seekBar = null;
        }
        int progress = seekBar.getProgress();
        int i = active ? com.tmall.campus.ainote.R$drawable.bg_note_detail_progress_track_active : com.tmall.campus.ainote.R$drawable.bg_note_detail_progress_track;
        int i2 = active ? com.tmall.campus.ainote.R$drawable.bg_note_detail_seek_thumb_pressed : com.tmall.campus.ainote.R$drawable.bg_note_detail_seek_thumb_normal;
        SeekBar seekBar3 = this.seekBar;
        if (seekBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            seekBar3 = null;
        }
        seekBar3.setThumb(ContextCompat.getDrawable(this, i2));
        SeekBar seekBar4 = this.seekBar;
        if (seekBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            seekBar4 = null;
        }
        seekBar4.setProgressDrawable(Resource.INSTANCE.getDrawable(i));
        SeekBar seekBar5 = this.seekBar;
        if (seekBar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
        } else {
            seekBar2 = seekBar5;
        }
        seekBar2.setProgress(progress);
    }

    public final void resolveAudioDuration(String url) {
        if (url == null || url.length() == 0) {
            return;
        }
        this.isAudioReady = false;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C212211(url, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailActivity$resolveAudioDuration$1 */
    /* JADX INFO: compiled from: NoteDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailActivity$resolveAudioDuration$1", m86453f = "NoteDetailActivity.kt", m86454i = {}, m86455l = {779}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212211(String str, Continuation<? super C212211> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NoteDetailActivity.this.new C212211(this.$url, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            TextView textView = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                NoteDetailActivity$resolveAudioDuration$1$durationMs$1 noteDetailActivity$resolveAudioDuration$1$durationMs$1 = new NoteDetailActivity$resolveAudioDuration$1$durationMs$1(this.$url, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, noteDetailActivity$resolveAudioDuration$1$durationMs$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            long jLongValue = ((Number) obj).longValue();
            if (jLongValue > 0) {
                NoteDetailActivity.this.audioDurationMs = jLongValue;
                TextView textView2 = NoteDetailActivity.this.tvTotalTime;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTotalTime");
                } else {
                    textView = textView2;
                }
                textView.setText(TranscriptSegmentKt.formatTranscriptDuration(NoteDetailActivity.this.audioDurationMs));
                NoteDetailActivity.this.isAudioReady = true;
                if (NoteDetailActivity.this.pendingPlay) {
                    NoteDetailActivity.this.pendingPlay = false;
                    NoteDetailActivity.this.showPlayLoading(false);
                }
            } else {
                NoteDetailActivity.this.pendingPlay = false;
                NoteDetailActivity.this.showPlayLoading(false);
                NoteDetailActivity.this.hideAudioPlayer();
            }
            return Unit.INSTANCE;
        }
    }

    public final void showPlayLoading(boolean loading) {
        FrameLayout frameLayout = null;
        if (loading) {
            ImageView imageView = this.ivPlay;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
                imageView = null;
            }
            ViewExtensionsKt.gone(imageView);
            ImageView imageView2 = this.ivPlayLoading;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPlayLoading");
                imageView2 = null;
            }
            ViewExtensionsKt.visible(imageView2);
            ImageView imageView3 = this.ivPlayLoading;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPlayLoading");
                imageView3 = null;
            }
            if (imageView3.getAnimation() == null) {
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setRepeatCount(-1);
                rotateAnimation.setInterpolator(new LinearInterpolator());
                ImageView imageView4 = this.ivPlayLoading;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivPlayLoading");
                    imageView4 = null;
                }
                imageView4.startAnimation(rotateAnimation);
            }
            FrameLayout frameLayout2 = this.flPlay;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flPlay");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.setClickable(false);
            return;
        }
        ImageView imageView5 = this.ivPlayLoading;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlayLoading");
            imageView5 = null;
        }
        imageView5.clearAnimation();
        ImageView imageView6 = this.ivPlayLoading;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlayLoading");
            imageView6 = null;
        }
        ViewExtensionsKt.gone(imageView6);
        ImageView imageView7 = this.ivPlay;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
            imageView7 = null;
        }
        ViewExtensionsKt.visible(imageView7);
        FrameLayout frameLayout3 = this.flPlay;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flPlay");
        } else {
            frameLayout = frameLayout3;
        }
        frameLayout.setClickable(true);
    }

    public final void hideAudioPlayer() {
        ConstraintLayout constraintLayout = this.clAudioPlayer;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAudioPlayer");
            constraintLayout = null;
        }
        ViewExtensionsKt.gone(constraintLayout);
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = tabLayout.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.topMargin = 0;
    }

    public final void updateSeekBarPosition(long positionMs) {
        TextView textView = this.tvCurrentTime;
        SeekBar seekBar = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCurrentTime");
            textView = null;
        }
        textView.setText(TranscriptSegmentKt.formatTranscriptDuration(positionMs));
        if (this.audioDurationMs > 0) {
            SeekBar seekBar2 = this.seekBar;
            if (seekBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                seekBar2 = null;
            }
            SeekBar seekBar3 = this.seekBar;
            if (seekBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            } else {
                seekBar = seekBar3;
            }
            seekBar2.setProgress((int) ((positionMs * ((long) seekBar.getMax())) / this.audioDurationMs));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Job job = this.pollingJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        stopProgressUpdate();
        getMediaPlayer().setPlaybackListener(null);
        getMediaPlayer().stop();
        TabLayoutMediator tabLayoutMediator = this.mediator;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
        this.mediator = null;
        super.onDestroy();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_note_detail;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_note_detail";
    }
}
