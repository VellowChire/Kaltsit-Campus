package com.tmall.campus.community.post.p1489ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.portrait.AIPhotoManager;
import com.tmall.campus.community.portrait.AIPhotoUtils;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.community.portrait.bean.MyAITaskList;
import com.tmall.campus.community.portrait.p1488ui.AIPhotoCornerView;
import com.tmall.campus.community.portrait.p1488ui.AIPhotoListActivity;
import com.tmall.campus.community.portrait.p1488ui.PortraitViewModel;
import com.tmall.campus.community.post.LocalStudentAuthInterceptor;
import com.tmall.campus.community.post.PublishTitleTab;
import com.tmall.campus.community.post.adapter.PostFragmentAdapter;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.community.post.p1489ui.PostActivity;
import com.tmall.campus.community.post.widget.PublishTitleTabLayout;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.user.intercepter.LocalLoginInterceptor;
import com.tmall.campus.user.intercepter.LocalTBBindInterceptor;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.ViewPager2ExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(interceptor = {LocalLoginInterceptor.class, LocalTBBindInterceptor.class, LocalStudentAuthInterceptor.class}, path = "/publish/post")
@Metadata(m86442d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u0082\u00012\u00020\u0001:\u0004\u0082\u0001\u0083\u0001B\b¢\u0006\u0005\b\u0081\u0001\u0010\bJ\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\r\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001f\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\bJ\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\bJ\u0019\u0010+\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b+\u0010\u001bJ\u000f\u0010,\u001a\u00020\u0004H\u0014¢\u0006\u0004\b,\u0010\bJ\u000f\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010\bJ\u000f\u0010.\u001a\u00020\u0004H\u0014¢\u0006\u0004\b.\u0010\bJ\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0015H\u0016¢\u0006\u0004\b2\u0010\u0017R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u00105R\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR$\u0010I\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u00101\"\u0004\bL\u0010MR$\u0010O\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010J\u001a\u0004\bV\u00101\"\u0004\bW\u0010MR$\u0010X\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010J\u001a\u0004\bY\u00101\"\u0004\bZ\u0010MR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020m8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u001b\u0010z\u001a\u00020v8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010o\u001a\u0004\bx\u0010yR$\u0010\u0080\u0001\u001a\n |*\u0004\u0018\u00010{0{8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010o\u001a\u0004\b~\u0010\u007f¨\u0006\u0084\u0001"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PostActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "", "handleIntent", "(Landroid/content/Intent;)V", "registerListeners", "()V", "switchFindSenseTab", "initViewPager2", "observeDataChange", "subscribeRefreshTask", "showPortraitGuide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/post/ui/PostUpdatesFragment;", "getPostUpdatesFragment", "()Lcom/tmall/campus/community/post/ui/PostUpdatesFragment;", "Lcom/tmall/campus/community/post/ui/FindInspirationFragment;", "getFindInspirationFragment", "()Lcom/tmall/campus/community/post/ui/FindInspirationFragment;", "", "isTwoFragments", "()Z", "Landroid/view/MotionEvent;", "ev", "isFragmentConsumeEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/view/View;", "v", "event", "isShouldHideKeyboard", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Landroid/os/IBinder;", "token", "hideKeyboard", "(Landroid/os/IBinder;)V", "clearTimer", "", "getLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "initView", "dispatchTouchEvent", "onResume", "onBackPressed", MessageID.onDestroy, "", "getTrackPageName", "()Ljava/lang/String;", "isUTPageTrackEnabled", "Landroid/widget/LinearLayout;", "llBack", "Landroid/widget/LinearLayout;", "Lcom/tmall/campus/community/post/widget/PublishTitleTabLayout;", "tabTitle", "Lcom/tmall/campus/community/post/widget/PublishTitleTabLayout;", "Lcom/tmall/campus/community/post/adapter/PostFragmentAdapter;", "fragmentAdapter", "Lcom/tmall/campus/community/post/adapter/PostFragmentAdapter;", "Landroid/widget/FrameLayout;", "flContainer", "Landroid/widget/FrameLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clTabTitle", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "rootView", "Lcom/tmall/campus/community/portrait/ui/AIPhotoCornerView;", "portraitCorner", "Lcom/tmall/campus/community/portrait/ui/AIPhotoCornerView;", "postType", "Ljava/lang/String;", "getPostType", "setPostType", "(Ljava/lang/String;)V", "", "aiCategoryId", "Ljava/lang/Long;", "getAiCategoryId", "()Ljava/lang/Long;", "setAiCategoryId", "(Ljava/lang/Long;)V", "photoPath", "getPhotoPath", "setPhotoPath", "styleId", "getStyleId", "setStyleId", "Landroidx/viewpager2/widget/ViewPager2;", "vpPost", "Landroidx/viewpager2/widget/ViewPager2;", "Ljava/lang/Runnable;", "playRunnable", "Ljava/lang/Runnable;", "Ljava/util/Timer;", "queryTimer", "Ljava/util/Timer;", "Ljava/util/TimerTask;", "queryTask", "Ljava/util/TimerTask;", "Lcom/tmall/campus/community/portrait/bean/MyAITaskList;", "lastTaskList", "Lcom/tmall/campus/community/portrait/bean/MyAITaskList;", "Landroid/widget/PopupWindow;", "guidePortraitWindow", "Landroid/widget/PopupWindow;", "Landroid/os/Handler;", "playHandler$delegate", "Lkotlin/Lazy;", "getPlayHandler", "()Landroid/os/Handler;", "playHandler", "Lcom/tmall/campus/community/post/config/PublishConfig;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "Lcom/tmall/campus/community/portrait/ui/PortraitViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/tmall/campus/community/portrait/ui/PortraitViewModel;", "viewModel", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "inflater$delegate", "getInflater", "()Landroid/view/LayoutInflater;", "inflater", "<init>", "Companion", "QueryStatusTask", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostActivity.kt\ncom/tmall/campus/community/post/ui/PostActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,383:1\n1#2:384\n1855#3,2:385\n1855#3,2:387\n*S KotlinDebug\n*F\n+ 1 PostActivity.kt\ncom/tmall/campus/community/post/ui/PostActivity\n*L\n258#1:385,2\n268#1:387,2\n*E\n"})
public final class PostActivity extends BaseActivity {

    @Nullable
    public Long aiCategoryId;
    public ConstraintLayout clTabTitle;
    public FrameLayout flContainer;
    public PostFragmentAdapter fragmentAdapter;

    @Nullable
    public PopupWindow guidePortraitWindow;

    @Nullable
    public MyAITaskList lastTaskList;
    public LinearLayout llBack;

    @Nullable
    public String photoPath;

    @Nullable
    public Runnable playRunnable;
    public AIPhotoCornerView portraitCorner;

    @Nullable
    public String postType;

    @Nullable
    public TimerTask queryTask;

    @Nullable
    public Timer queryTimer;
    public LinearLayout rootView;

    @Nullable
    public String styleId;
    public PublishTitleTabLayout tabTitle;
    public CampusTitleBar titleBar;

    @Nullable
    public ViewPager2 vpPost;

    /* JADX INFO: renamed from: playHandler$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy playHandler = LazyKt__LazyJVMKt.lazy(new Function0<Handler>() { // from class: com.tmall.campus.community.post.ui.PostActivity$playHandler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });

    @NotNull
    public PublishConfig publishConfig = new PublishConfig.Builder().build();

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PortraitViewModel>() { // from class: com.tmall.campus.community.post.ui.PostActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PortraitViewModel invoke() {
            return (PortraitViewModel) new ViewModelProvider(this.this$0).get(PortraitViewModel.class);
        }
    });

    /* JADX INFO: renamed from: inflater$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy inflater = LazyKt__LazyJVMKt.lazy(new Function0<LayoutInflater>() { // from class: com.tmall.campus.community.post.ui.PostActivity$inflater$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LayoutInflater invoke() {
            return LayoutInflater.from(this.this$0);
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostActivity$showPortraitGuide$1 */
    /* JADX INFO: compiled from: PostActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostActivity", m86453f = "PostActivity.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF}, m86456m = "showPortraitGuide", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C218241 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C218241(Continuation<? super C218241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostActivity.this.showPortraitGuide(this);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public boolean isUTPageTrackEnabled() {
        return false;
    }

    @Nullable
    public final String getPostType() {
        return this.postType;
    }

    @Nullable
    public final Long getAiCategoryId() {
        return this.aiCategoryId;
    }

    @Nullable
    public final String getPhotoPath() {
        return this.photoPath;
    }

    @Nullable
    public final String getStyleId() {
        return this.styleId;
    }

    public final Handler getPlayHandler() {
        return (Handler) this.playHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PortraitViewModel getViewModel() {
        return (PortraitViewModel) this.viewModel.getValue();
    }

    public final LayoutInflater getInflater() {
        return (LayoutInflater) this.inflater.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_post;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        if (getIntent() == null) {
            return;
        }
        PublishConfig publishConfig = (PublishConfig) getIntent().getParcelableExtra("publish_config");
        if (publishConfig != null) {
            this.publishConfig = publishConfig;
        }
        PostUtils.INSTANCE.setCurrentActivityRef(this);
        ActivityStack.INSTANCE.finishCircularActivities(this);
    }

    public final void handleIntent(Intent intent) {
        RecyclerView.Adapter adapter;
        String string;
        Integer intOrNull;
        RecyclerView.Adapter adapter2;
        if (intent == null) {
            return;
        }
        if (intent.hasExtra("postType")) {
            this.postType = intent.getStringExtra("postType");
            ViewPager2 viewPager2 = this.vpPost;
            if (viewPager2 != null && (adapter2 = viewPager2.getAdapter()) != null && adapter2.getItemCount() == 2) {
                if (Intrinsics.areEqual(this.postType, "AI")) {
                    ViewPager2 viewPager22 = this.vpPost;
                    if (viewPager22 != null) {
                        viewPager22.setCurrentItem(1);
                    }
                } else {
                    ViewPager2 viewPager23 = this.vpPost;
                    if (viewPager23 != null) {
                        viewPager23.setCurrentItem(0);
                    }
                }
            }
        }
        if (intent.hasExtra("publishTabIndex")) {
            Bundle extras = intent.getExtras();
            int iIntValue = (extras == null || (string = extras.getString("publishTabIndex")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) == null) ? 0 : intOrNull.intValue();
            ViewPager2 viewPager24 = this.vpPost;
            if (viewPager24 != null && (adapter = viewPager24.getAdapter()) != null && adapter.getItemCount() == 2) {
                if (iIntValue == PublishTitleTab.FIND_SENSE.ordinal()) {
                    ViewPager2 viewPager25 = this.vpPost;
                    if (viewPager25 != null) {
                        viewPager25.setCurrentItem(1);
                    }
                } else {
                    ViewPager2 viewPager26 = this.vpPost;
                    if (viewPager26 != null) {
                        viewPager26.setCurrentItem(0);
                    }
                }
            }
        }
        if (intent.hasExtra("aiCategoryId")) {
            this.aiCategoryId = Long.valueOf(intent.getLongExtra("aiCategoryId", -1L));
        }
        if (intent.hasExtra("photoPath")) {
            this.photoPath = intent.getStringExtra("photoPath");
        }
        if (intent.hasExtra("aiPhotoStyleId")) {
            this.styleId = intent.getStringExtra("aiPhotoStyleId");
        }
        PostUpdatesFragment postUpdatesFragment = getPostUpdatesFragment();
        if (postUpdatesFragment != null) {
            postUpdatesFragment.updateAIPhotoData();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        View viewFindViewById = findViewById(R$id.rootView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rootView = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.cl_tab_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clTabTitle = (ConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.titleBar = (CampusTitleBar) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tab_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tabTitle = (PublishTitleTabLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.ll_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.llBack = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.fl_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.flContainer = (FrameLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.portrait_corner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.portraitCorner = (AIPhotoCornerView) viewFindViewById7;
        switchFindSenseTab();
        observeDataChange();
        registerListeners();
        handleIntent(getIntent());
    }

    private final void registerListeners() {
        LinearLayout linearLayout = this.llBack;
        AIPhotoCornerView aIPhotoCornerView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llBack");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostActivity.registerListeners.1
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
                PostActivity.this.onBackPressed();
            }
        });
        AIPhotoCornerView aIPhotoCornerView2 = this.portraitCorner;
        if (aIPhotoCornerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitCorner");
        } else {
            aIPhotoCornerView = aIPhotoCornerView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(aIPhotoCornerView, new C218232());
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostActivity$registerListeners$2 */
    /* JADX INFO: compiled from: PostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nPostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostActivity.kt\ncom/tmall/campus/community/post/ui/PostActivity$registerListeners$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
    public static final class C218232 extends Lambda implements Function0<Unit> {
        public C218232() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MyAITaskList myAITaskList = PostActivity.this.lastTaskList;
            if (myAITaskList != null) {
                KVPreferences.INSTANCE.put("last_my_task_list", JSON.toJSONString(myAITaskList));
            }
            PostActivity.this.startActivity(new Intent(PostActivity.this, (Class<?>) AIPhotoListActivity.class));
            AIPhotoCornerView aIPhotoCornerView = PostActivity.this.portraitCorner;
            if (aIPhotoCornerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitCorner");
                aIPhotoCornerView = null;
            }
            final PostActivity postActivity = PostActivity.this;
            aIPhotoCornerView.postDelayed(new Runnable() { // from class: com.tmall.campus.community.post.ui.PostActivity$registerListeners$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PostActivity.C218232.invoke$lambda$2(postActivity);
                }
            }, 200L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(PostActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            MyAITaskList lastMyTaskList = AIPhotoUtils.INSTANCE.getLastMyTaskList();
            if (lastMyTaskList != null) {
                AIPhotoCornerView aIPhotoCornerView = this$0.portraitCorner;
                if (aIPhotoCornerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("portraitCorner");
                    aIPhotoCornerView = null;
                }
                aIPhotoCornerView.updateMyAITaskList(lastMyTaskList);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void switchFindSenseTab() {
        CampusTitleBar campusTitleBar = null;
        AIPhotoCornerView aIPhotoCornerView = null;
        if (CommunityUtils.INSTANCE.enableAISwitchOpen() && this.publishConfig.getSupportAI()) {
            CampusTitleBar campusTitleBar2 = this.titleBar;
            if (campusTitleBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                campusTitleBar2 = null;
            }
            ViewExtensionsKt.gone(campusTitleBar2);
            ConstraintLayout constraintLayout = this.clTabTitle;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clTabTitle");
                constraintLayout = null;
            }
            ViewExtensionsKt.visible(constraintLayout);
            AIPhotoCornerView aIPhotoCornerView2 = this.portraitCorner;
            if (aIPhotoCornerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitCorner");
                aIPhotoCornerView2 = null;
            }
            ViewExtensionsKt.visible(aIPhotoCornerView2);
            initViewPager2();
            FrameLayout frameLayout = this.flContainer;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flContainer");
                frameLayout = null;
            }
            frameLayout.addView(this.vpPost);
            AIPhotoManager aIPhotoManager = AIPhotoManager.INSTANCE;
            AIPhotoCornerView aIPhotoCornerView3 = this.portraitCorner;
            if (aIPhotoCornerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitCorner");
            } else {
                aIPhotoCornerView = aIPhotoCornerView3;
            }
            aIPhotoManager.addTaskListener(aIPhotoCornerView);
            return;
        }
        ConstraintLayout constraintLayout2 = this.clTabTitle;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clTabTitle");
            constraintLayout2 = null;
        }
        ViewExtensionsKt.gone(constraintLayout2);
        CampusTitleBar campusTitleBar3 = this.titleBar;
        if (campusTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            campusTitleBar3 = null;
        }
        ViewExtensionsKt.visible(campusTitleBar3);
        AIPhotoCornerView aIPhotoCornerView4 = this.portraitCorner;
        if (aIPhotoCornerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitCorner");
            aIPhotoCornerView4 = null;
        }
        ViewExtensionsKt.gone(aIPhotoCornerView4);
        CampusTitleBar campusTitleBar4 = this.titleBar;
        if (campusTitleBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        } else {
            campusTitleBar = campusTitleBar4;
        }
        String publisherTitle = this.publishConfig.getPublisherTitle();
        if (StringsKt__StringsJVMKt.isBlank(publisherTitle)) {
            publisherTitle = Resource.getString(R$string.title_post_updates);
        }
        campusTitleBar.setTitle(publisherTitle);
        PostUpdatesFragment postUpdatesFragmentNewInstance = PostUpdatesFragment.INSTANCE.newInstance(this.publishConfig);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(R$id.fl_container, postUpdatesFragmentNewInstance);
        fragmentTransactionBeginTransaction.commit();
    }

    public final void initViewPager2() {
        ViewPager2 viewPager2 = new ViewPager2(this);
        this.vpPost = viewPager2;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        PostFragmentAdapter postFragmentAdapter = new PostFragmentAdapter(supportFragmentManager, lifecycle, PublishTitleTab.values(), this.publishConfig);
        viewPager2.setAdapter(postFragmentAdapter);
        this.fragmentAdapter = postFragmentAdapter;
        viewPager2.setUserInputEnabled(false);
        PublishTitleTabLayout publishTitleTabLayout = this.tabTitle;
        PublishTitleTabLayout publishTitleTabLayout2 = null;
        if (publishTitleTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabTitle");
            publishTitleTabLayout = null;
        }
        publishTitleTabLayout.setUpWithViewPager2(viewPager2);
        PublishTitleTabLayout publishTitleTabLayout3 = this.tabTitle;
        if (publishTitleTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabTitle");
        } else {
            publishTitleTabLayout2 = publishTitleTabLayout3;
        }
        publishTitleTabLayout2.setOnTabSelected(new Function1<Integer, Unit>() { // from class: com.tmall.campus.community.post.ui.PostActivity.initViewPager2.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                LinearLayout linearLayout = null;
                if (i == PublishTitleTab.FIND_SENSE.ordinal()) {
                    LinearLayout linearLayout2 = PostActivity.this.rootView;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        linearLayout2 = null;
                    }
                    linearLayout2.setBackgroundResource(R$drawable.ic_bg_ai_container);
                    CoroutineExtensionsKt.launch$default((AppCompatActivity) PostActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(PostActivity.this, null), 2, (Object) null);
                    return;
                }
                LinearLayout linearLayout3 = PostActivity.this.rootView;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    linearLayout = linearLayout3;
                }
                linearLayout.setBackgroundColor(Resource.INSTANCE.getColor(R$color.white));
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostActivity$initViewPager2$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: PostActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostActivity$initViewPager2$2$1", m86453f = "PostActivity.kt", m86454i = {}, m86455l = {198}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ PostActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PostActivity postActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = postActivity;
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
                        PostActivity postActivity = this.this$0;
                        this.label = 1;
                        if (postActivity.showPortraitGuide(this) == coroutine_suspended) {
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
        });
    }

    private final void observeDataChange() {
        MutableLiveData<MyAITaskList> myTaskList = getViewModel().getMyTaskList();
        final Function1<MyAITaskList, Unit> function1 = new Function1<MyAITaskList, Unit>() { // from class: com.tmall.campus.community.post.ui.PostActivity.observeDataChange.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MyAITaskList myAITaskList) {
                invoke2(myAITaskList);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable MyAITaskList myAITaskList) {
                if (myAITaskList != null) {
                    PostActivity postActivity = PostActivity.this;
                    AIPhotoCornerView aIPhotoCornerView = postActivity.portraitCorner;
                    if (aIPhotoCornerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("portraitCorner");
                        aIPhotoCornerView = null;
                    }
                    aIPhotoCornerView.updateMyAITaskList(myAITaskList);
                    postActivity.lastTaskList = myAITaskList;
                }
            }
        };
        myTaskList.observe(this, new Observer() { // from class: com.tmall.campus.community.post.ui.PostActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostActivity.observeDataChange$lambda$4(function1, obj);
            }
        });
        MutableLiveData<AIPhotoDetailResource.AIPhotoDetailInfo> curAITaskInfo = getViewModel().getCurAITaskInfo();
        final Function1<AIPhotoDetailResource.AIPhotoDetailInfo, Unit> function12 = new Function1<AIPhotoDetailResource.AIPhotoDetailInfo, Unit>() { // from class: com.tmall.campus.community.post.ui.PostActivity.observeDataChange.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo) {
                invoke2(aIPhotoDetailInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo) {
                String id;
                if (aIPhotoDetailInfo == null || (id = aIPhotoDetailInfo.getId()) == null || StringsKt__StringsJVMKt.isBlank(id)) {
                    return;
                }
                if (Intrinsics.areEqual(aIPhotoDetailInfo.getStatus(), "FAILED") || Intrinsics.areEqual(aIPhotoDetailInfo.getStatus(), "SUCCESS")) {
                    AIPhotoManager.INSTANCE.setCurrentAITaskId(null);
                    PostActivity.this.clearTimer();
                    PostActivity postActivity = PostActivity.this;
                    CoroutineExtensionsKt.launch$default((AppCompatActivity) postActivity, (CoroutineContext) null, (CoroutineStart) null, (Function2) new AnonymousClass1(postActivity, null), 3, (Object) null);
                    return;
                }
                AIPhotoManager.INSTANCE.updateTaskState(aIPhotoDetailInfo);
                PostActivity.this.subscribeRefreshTask();
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostActivity$observeDataChange$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: PostActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostActivity$observeDataChange$2$1", m86453f = "PostActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ PostActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PostActivity postActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = postActivity;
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
                        PortraitViewModel viewModel = this.this$0.getViewModel();
                        this.label = 1;
                        if (viewModel.getMyTaskListCount(this) == coroutine_suspended) {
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
        curAITaskInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.post.ui.PostActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostActivity.observeDataChange$lambda$5(function12, obj);
            }
        });
    }

    public static final void observeDataChange$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeDataChange$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void subscribeRefreshTask() {
        clearTimer();
        this.queryTimer = new Timer();
        this.queryTask = new QueryStatusTask();
        long lastQueryTime = getViewModel().getLastQueryTime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = lastQueryTime + 10000;
        long j2 = jCurrentTimeMillis <= j ? j - jCurrentTimeMillis : 10000L;
        Timer timer = this.queryTimer;
        if (timer != null) {
            timer.schedule(this.queryTask, j2);
        }
        Logger.d$default(Logger.INSTANCE, "PostActivity", "subscribeRefreshTask -> lastRefreshTime: " + lastQueryTime + ", nextRefreshTime: " + j2, null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object showPortraitGuide(Continuation<? super Unit> continuation) {
        C218241 c218241;
        PostActivity postActivity;
        if (continuation instanceof C218241) {
            c218241 = (C218241) continuation;
            int i = c218241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c218241.label = i - Integer.MIN_VALUE;
            } else {
                c218241 = new C218241(continuation);
            }
        }
        Object obj = c218241.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c218241.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AIPhotoUtils aIPhotoUtils = AIPhotoUtils.INSTANCE;
            if (!aIPhotoUtils.hasGeneratedAIPhoto() || aIPhotoUtils.hasAlreadyShowPortraitGuide()) {
                return Unit.INSTANCE;
            }
            LayoutInflater inflater = getInflater();
            int i3 = R$layout.popup_portrait_guide;
            LinearLayout linearLayout = this.rootView;
            AIPhotoCornerView aIPhotoCornerView = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                linearLayout = null;
            }
            View viewInflate = inflater.inflate(i3, (ViewGroup) linearLayout, false);
            PopupWindow popupWindow = new PopupWindow(this);
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
            popupWindow.setContentView(viewInflate);
            this.guidePortraitWindow = popupWindow;
            AIPhotoCornerView aIPhotoCornerView2 = this.portraitCorner;
            if (aIPhotoCornerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitCorner");
            } else {
                aIPhotoCornerView = aIPhotoCornerView2;
            }
            popupWindow.showAsDropDown(aIPhotoCornerView, -DimensionExtensionsKt.getMargin130(), DimensionExtensionsKt.getMargin4());
            KVPreferences.INSTANCE.put("already_show_portrait_guide", Boxing.boxBoolean(true));
            c218241.L$0 = this;
            c218241.label = 1;
            if (DelayKt.delay(10000L, c218241) == coroutine_suspended) {
                return coroutine_suspended;
            }
            postActivity = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            postActivity = (PostActivity) c218241.L$0;
            ResultKt.throwOnFailure(obj);
        }
        PopupWindow popupWindow2 = postActivity.guidePortraitWindow;
        if (popupWindow2 != null) {
            popupWindow2.dismiss();
        }
        return Unit.INSTANCE;
    }

    public final PostUpdatesFragment getPostUpdatesFragment() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof PostUpdatesFragment) {
                return (PostUpdatesFragment) fragment;
            }
        }
        return null;
    }

    public final FindInspirationFragment getFindInspirationFragment() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof FindInspirationFragment) {
                return (FindInspirationFragment) fragment;
            }
        }
        return null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        if (ev != null && ev.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (isShouldHideKeyboard(currentFocus, ev) && !isFragmentConsumeEvent(ev)) {
                if (currentFocus != null) {
                    currentFocus.clearFocus();
                }
                hideKeyboard(currentFocus != null ? currentFocus.getWindowToken() : null);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    public final boolean isTwoFragments() {
        ViewPager2 viewPager2;
        RecyclerView.Adapter adapter;
        return CommunityUtils.INSTANCE.enableAISwitchOpen() && this.publishConfig.getSupportAI() && (viewPager2 = this.vpPost) != null && (adapter = viewPager2.getAdapter()) != null && adapter.getItemCount() == PublishTitleTab.values().length;
    }

    public final boolean isFragmentConsumeEvent(MotionEvent ev) {
        Fragment currentFragment;
        BaseFragment baseFragment = null;
        if (isTwoFragments()) {
            ViewPager2 viewPager2 = this.vpPost;
            if (viewPager2 != null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                currentFragment = ViewPager2ExtensionsKt.getCurrentFragment(viewPager2, supportFragmentManager);
            } else {
                currentFragment = null;
            }
            if (currentFragment instanceof BaseFragment) {
                baseFragment = (BaseFragment) currentFragment;
            }
        } else {
            Intrinsics.checkNotNullExpressionValue(getSupportFragmentManager().getFragments(), "getFragments(...)");
            if (!r0.isEmpty()) {
                Fragment fragment = getSupportFragmentManager().getFragments().get(0);
                if (fragment instanceof BaseFragment) {
                    baseFragment = (BaseFragment) fragment;
                }
            }
        }
        if (baseFragment != null) {
            return baseFragment.isConsumeEvent(ev);
        }
        return false;
    }

    public final boolean isShouldHideKeyboard(View v, MotionEvent event) {
        if (v == null || !(v instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        EditText editText = (EditText) v;
        editText.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int height = editText.getHeight() + i2;
        int width = editText.getWidth() + i;
        if (event != null) {
            return event.getRawX() <= ((float) i) || event.getRawX() >= ((float) width) || event.getRawY() <= ((float) i2) || event.getRawY() >= ((float) height);
        }
        return false;
    }

    public final void hideKeyboard(IBinder token) {
        if (token != null) {
            Object systemService = getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(token, 2);
        }
    }

    /* JADX INFO: compiled from: PostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PostActivity$QueryStatusTask;", "Ljava/util/TimerTask;", "(Lcom/tmall/campus/community/post/ui/PostActivity;)V", "run", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class QueryStatusTask extends TimerTask {
        public QueryStatusTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            PostActivity postActivity = PostActivity.this;
            CoroutineExtensionsKt.launch$default((AppCompatActivity) postActivity, (CoroutineContext) null, (CoroutineStart) null, (Function2) new PostActivity$QueryStatusTask$run$1(postActivity, null), 3, (Object) null);
        }
    }

    public final void clearTimer() {
        TimerTask timerTask = this.queryTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        Timer timer = this.queryTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = this.queryTimer;
        if (timer2 != null) {
            timer2.purge();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostActivity$onResume$1 */
    /* JADX INFO: compiled from: PostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostActivity$onResume$1", m86453f = "PostActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AV_NO_SYNC_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, MediaPlayer.MEDIA_PLAYER_OPTION_IS_TOO_LARGE_AV_DIFF}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C218211(Continuation<? super C218211> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostActivity.this.new C218211(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0072 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            ViewPager2 viewPager2;
            PostActivity postActivity;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String currentAITaskId = AIPhotoManager.INSTANCE.getCurrentAITaskId();
                if (currentAITaskId == null || StringsKt__StringsJVMKt.isBlank(currentAITaskId)) {
                    PortraitViewModel viewModel = PostActivity.this.getViewModel();
                    this.label = 1;
                    if (viewModel.getMyTaskListCount(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    viewPager2 = PostActivity.this.vpPost;
                    if (viewPager2 != null && viewPager2.getCurrentItem() == PublishTitleTab.FIND_SENSE.ordinal()) {
                        postActivity = PostActivity.this;
                        this.label = 3;
                        if (postActivity.showPortraitGuide(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            PortraitViewModel viewModel2 = PostActivity.this.getViewModel();
            this.label = 2;
            if (viewModel2.queryCurTaskStatus(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            viewPager2 = PostActivity.this.vpPost;
            if (viewPager2 != null) {
                postActivity = PostActivity.this;
                this.label = 3;
                if (postActivity.showPortraitGuide(this) == coroutine_suspended) {
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C218211(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostActivity$onBackPressed$1 */
    /* JADX INFO: compiled from: PostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostActivity$onBackPressed$1", m86453f = "PostActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C218201(Continuation<? super C218201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostActivity.this.new C218201(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            RecyclerView.Adapter adapter;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (PostActivity.this.vpPost == null) {
                    PostActivity.super.onBackPressed();
                    return Unit.INSTANCE;
                }
                ViewPager2 viewPager2 = PostActivity.this.vpPost;
                if (((viewPager2 == null || (adapter = viewPager2.getAdapter()) == null) ? 0 : adapter.getItemCount()) == PublishTitleTab.values().length) {
                    ViewPager2 viewPager22 = PostActivity.this.vpPost;
                    Intrinsics.checkNotNull(viewPager22);
                    if (viewPager22.getCurrentItem() == PublishTitleTab.POST_UPDATES.ordinal()) {
                        PostUpdatesFragment postUpdatesFragment = PostActivity.this.getPostUpdatesFragment();
                        if (postUpdatesFragment == null || postUpdatesFragment.isBackPressedConfirmed()) {
                            PostActivity.super.onBackPressed();
                        }
                    } else {
                        FindInspirationFragment findInspirationFragment = PostActivity.this.getFindInspirationFragment();
                        if (findInspirationFragment != null) {
                            this.label = 1;
                            obj = findInspirationFragment.isBackPressedConfirmed(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        PostActivity.super.onBackPressed();
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                PostActivity.super.onBackPressed();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C218201(null), 2, (Object) null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Runnable runnable = this.playRunnable;
        if (runnable != null) {
            getPlayHandler().removeCallbacks(runnable);
        }
        clearTimer();
        WeakReference<Activity> activityRef = PostUtils.INSTANCE.getActivityRef();
        if (Intrinsics.areEqual(activityRef != null ? activityRef.get() : null, this)) {
            AIPhotoManager.INSTANCE.removeTaskListener();
        }
        super.onDestroy();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_post";
    }
}
