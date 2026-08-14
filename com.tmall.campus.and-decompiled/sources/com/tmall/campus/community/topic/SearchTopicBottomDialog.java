package com.tmall.campus.community.topic;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.huawei.hms.actions.SearchIntents;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.post.config.ConfigInfo;
import com.tmall.campus.community.topic.bean.HotTopic;
import com.tmall.campus.community.topic.bean.PostCreateTopic;
import com.tmall.campus.community.topic.bean.PostHotTopic;
import com.tmall.campus.community.topic.hot.HotTopicAdapter;
import com.tmall.campus.community.topic.hot.HotTopicViewModel;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.inputfilter.NoSpaceInputFilter;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SearchTopicBottomDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Q2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0012\u0004\u0012\u00020\u00040\u0005:\u0001QB\u0007¢\u0006\u0004\bP\u0010\bJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\fJ1\u0010\u001c\u001a\u00020\u00062\u0010\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u00030\u00192\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\bJ\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\bJ1\u0010%\u001a\u00020\u00062\u0010\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u00030\u00192\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010\u001dJ\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\bJ\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\bR*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R2\u00101\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u000100\u0012\u0004\u0012\u00020\u0006\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010\u001a\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001b\u0010O\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010H\u001a\u0004\bM\u0010N¨\u0006R"}, m86443d2 = {"Lcom/tmall/campus/community/topic/SearchTopicBottomDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemChildClickListener;", "", "initRv", "()V", "Landroid/view/View;", "view", "initEt", "(Landroid/view/View;)V", "startWork", "addObserver", "", SearchIntents.EXTRA_QUERY, "performSearch", "(Ljava/lang/String;)V", "closeKeyboard", "", "getDialogLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "initView", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "adapter", "position", AtomString.ATOM_EXT_onClick, "(Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;Landroid/view/View;I)V", "onLoad", "onFailRetry", "", "canCancelableInSide", "()Z", "onStart", "onDestroyView", "onItemClick", "dismiss", MessageID.onDestroy, "Lkotlin/Function0;", "onDismissListener", "Lkotlin/jvm/functions/Function0;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function0;", "setOnDismissListener", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "onItemSelected", "Lkotlin/jvm/functions/Function1;", "getOnItemSelected", "()Lkotlin/jvm/functions/Function1;", "setOnItemSelected", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/Job;", "searchJob", "Lkotlinx/coroutines/Job;", "Landroid/widget/EditText;", "et", "Landroid/widget/EditText;", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/TextView;", "tvCancel", "Landroid/widget/TextView;", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "Lcom/tmall/campus/community/topic/hot/HotTopicAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getAdapter", "()Lcom/tmall/campus/community/topic/hot/HotTopicAdapter;", "Lcom/tmall/campus/community/topic/hot/HotTopicViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/tmall/campus/community/topic/hot/HotTopicViewModel;", "viewModel", "<init>", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSearchTopicBottomDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchTopicBottomDialog.kt\ncom/tmall/campus/community/topic/SearchTopicBottomDialog\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n49#2:285\n65#2,16:286\n93#2,3:302\n1#3:305\n*S KotlinDebug\n*F\n+ 1 SearchTopicBottomDialog.kt\ncom/tmall/campus/community/topic/SearchTopicBottomDialog\n*L\n99#1:285\n99#1:286,16\n99#1:302,3\n*E\n"})
public final class SearchTopicBottomDialog extends BaseBottomDialog implements TrailingLoadStateAdapter.OnTrailingListener, BaseQuickAdapter.OnItemClickListener<PostHotTopic.LocalHotTopic>, BaseQuickAdapter.OnItemChildClickListener<PostHotTopic.LocalHotTopic> {
    public QuickAdapterHelper adapterHelper;
    public EditText et;

    @Nullable
    public Function0<Unit> onDismissListener;

    @Nullable
    public Function1<? super ConfigInfo.TopicInfo, Unit> onItemSelected;
    public RecyclerView rv;

    @Nullable
    public Job searchJob;
    public TextView tvCancel;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy adapter = LazyKt__LazyJVMKt.lazy(new Function0<HotTopicAdapter>() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog$adapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HotTopicAdapter invoke() {
            return new HotTopicAdapter(true);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<HotTopicViewModel>() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HotTopicViewModel invoke() {
            return (HotTopicViewModel) new ViewModelProvider(this.this$0).get(HotTopicViewModel.class);
        }
    });

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableInSide() {
        return false;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    public final void setOnDismissListener(@Nullable Function0<Unit> function0) {
        this.onDismissListener = function0;
    }

    @Nullable
    public final Function1<ConfigInfo.TopicInfo, Unit> getOnItemSelected() {
        return this.onItemSelected;
    }

    public final void setOnItemSelected(@Nullable Function1<? super ConfigInfo.TopicInfo, Unit> function1) {
        this.onItemSelected = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HotTopicAdapter getAdapter() {
        return (HotTopicAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HotTopicViewModel getViewModel() {
        return (HotTopicViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_search_topic_bottom;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.f71458et);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.et = (EditText) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.f71460rv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.rv = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvCancel = (TextView) viewFindViewById3;
        initEt(view);
        initRv();
        TextView textView = this.tvCancel;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog.initView.1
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
                SearchTopicBottomDialog.this.dismiss();
            }
        });
        startWork();
    }

    private final void initRv() {
        RecyclerView recyclerView = this.rv;
        QuickAdapterHelper quickAdapterHelper = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rv");
            recyclerView = null;
        }
        recyclerView.setAdapter(getAdapter());
        RecyclerView recyclerView2 = this.rv;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rv");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        getAdapter().setOnItemClickListener(this);
        getAdapter().addOnItemChildClickListener(R$id.tv_create, this);
        this.adapterHelper = new QuickAdapterHelper.Builder(getAdapter()).setTrailingLoadStateAdapter(this).build();
        RecyclerView recyclerView3 = this.rv;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rv");
            recyclerView3 = null;
        }
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        recyclerView3.setAdapter(quickAdapterHelper.getMAdapter());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void initEt(final View view) {
        EditText editText = this.et;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("et");
            editText = null;
        }
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog$$ExternalSyntheticLambda5
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return SearchTopicBottomDialog.initEt$lambda$0(this.f$0, textView, i, keyEvent);
            }
        });
        EditText editText3 = this.et;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("et");
            editText3 = null;
        }
        editText3.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog$initEt$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
                Window window;
                View decorView;
                Job job = this.this$0.searchJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, null, 1, null);
                }
                SearchTopicBottomDialog searchTopicBottomDialog = this.this$0;
                searchTopicBottomDialog.searchJob = CoroutineExtensionsKt.launch$default(searchTopicBottomDialog, (CoroutineContext) null, (CoroutineStart) null, new SearchTopicBottomDialog$initEt$2$1(searchTopicBottomDialog, text, null), 3, (Object) null);
                Dialog dialog = this.this$0.getDialog();
                if (dialog == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                    return;
                }
                final View view2 = view;
                final SearchTopicBottomDialog searchTopicBottomDialog2 = this.this$0;
                decorView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog$initEt$2$2
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view3, MotionEvent motionEvent) {
                        if (motionEvent.getAction() != 0) {
                            return false;
                        }
                        View view4 = view2;
                        Intrinsics.checkNotNull(motionEvent);
                        if (ViewExtensionsKt.isContainsTouchPoint(view4, motionEvent)) {
                            return false;
                        }
                        searchTopicBottomDialog2.closeKeyboard();
                        return true;
                    }
                });
            }
        });
        EditText editText4 = this.et;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("et");
        } else {
            editText2 = editText4;
        }
        editText2.setFilters(new InputFilter[]{new NoSpaceInputFilter(), new InputFilter.LengthFilter(21)});
    }

    public static final boolean initEt$lambda$0(SearchTopicBottomDialog this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != 3 && (keyEvent == null || keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
            return false;
        }
        this$0.closeKeyboard();
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.SearchTopicBottomDialog$startWork$1 */
    /* JADX INFO: compiled from: SearchTopicBottomDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.SearchTopicBottomDialog$startWork$1", m86453f = "SearchTopicBottomDialog.kt", m86454i = {}, m86455l = {120}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219051(Continuation<? super C219051> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SearchTopicBottomDialog.this.new C219051(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SearchTopicBottomDialog.this.getViewModel().setShowHotTopic(true);
                HotTopicViewModel viewModel = SearchTopicBottomDialog.this.getViewModel();
                this.label = 1;
                if (viewModel.loadFirstTopicPage(this) == coroutine_suspended) {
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

    private final void startWork() {
        addObserver();
        CoroutineExtensionsKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new C219051(null), 3, (Object) null);
    }

    private final void addObserver() {
        MutableLiveData<BaseResponse<List<PostHotTopic.LocalHotTopic>>> hotTopicList = getViewModel().getHotTopicList();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<BaseResponse<List<? extends PostHotTopic.LocalHotTopic>>, Unit> function1 = new Function1<BaseResponse<List<? extends PostHotTopic.LocalHotTopic>>, Unit>() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog.addObserver.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<List<? extends PostHotTopic.LocalHotTopic>> baseResponse) {
                invoke2((BaseResponse<List<PostHotTopic.LocalHotTopic>>) baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<List<PostHotTopic.LocalHotTopic>> baseResponse) {
                if (baseResponse.getIsSuccessful()) {
                    if (SearchTopicBottomDialog.this.getViewModel().getCurPage() == 1) {
                        HotTopicAdapter adapter = SearchTopicBottomDialog.this.getAdapter();
                        List<PostHotTopic.LocalHotTopic> data = baseResponse.getData();
                        if (data == null) {
                            return;
                        }
                        adapter.submitList(data);
                        return;
                    }
                    HotTopicAdapter adapter2 = SearchTopicBottomDialog.this.getAdapter();
                    List<PostHotTopic.LocalHotTopic> data2 = baseResponse.getData();
                    if (data2 == null) {
                        return;
                    }
                    adapter2.addAll(data2);
                }
            }
        };
        hotTopicList.observe(viewLifecycleOwner, new Observer() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SearchTopicBottomDialog.addObserver$lambda$2(function1, obj);
            }
        });
        MutableLiveData<BaseResponse<List<PostHotTopic.LocalHotTopic>>> searchTopicList = getViewModel().getSearchTopicList();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final Function1<BaseResponse<List<? extends PostHotTopic.LocalHotTopic>>, Unit> function12 = new Function1<BaseResponse<List<? extends PostHotTopic.LocalHotTopic>>, Unit>() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog.addObserver.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<List<? extends PostHotTopic.LocalHotTopic>> baseResponse) {
                invoke2((BaseResponse<List<PostHotTopic.LocalHotTopic>>) baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<List<PostHotTopic.LocalHotTopic>> baseResponse) {
                if (baseResponse.getIsSuccessful()) {
                    EditText editText = SearchTopicBottomDialog.this.et;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("et");
                        editText = null;
                    }
                    String string = editText.getText().toString();
                    List<PostHotTopic.LocalHotTopic> data = baseResponse.getData();
                    if (data != null) {
                        SearchTopicBottomDialog searchTopicBottomDialog = SearchTopicBottomDialog.this;
                        if (searchTopicBottomDialog.getViewModel().getCurPage() == 1 && !searchTopicBottomDialog.getViewModel().getShowHotTopic()) {
                            PostHotTopic.LocalHotTopic localHotTopic = (PostHotTopic.LocalHotTopic) CollectionsKt___CollectionsKt.getOrNull(data, 0);
                            if (!Intrinsics.areEqual(localHotTopic != null ? localHotTopic.getTopicName() : null, string)) {
                                ArrayList arrayList = new ArrayList(data);
                                arrayList.add(0, searchTopicBottomDialog.getViewModel().getMapper().transform(new HotTopic("创建话题", string, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null), 0));
                                searchTopicBottomDialog.getAdapter().submitList(arrayList);
                                return;
                            }
                        }
                        if (searchTopicBottomDialog.getViewModel().getCurPage() == 1) {
                            searchTopicBottomDialog.getAdapter().submitList(data);
                        } else {
                            searchTopicBottomDialog.getAdapter().addAll(data);
                        }
                    }
                }
            }
        };
        searchTopicList.observe(viewLifecycleOwner2, new Observer() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SearchTopicBottomDialog.addObserver$lambda$3(function12, obj);
            }
        });
        MutableLiveData<LoadState> loadState = getViewModel().getLoadState();
        final Function1<LoadState, Unit> function13 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog.addObserver.3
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
                QuickAdapterHelper quickAdapterHelper = SearchTopicBottomDialog.this.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                Intrinsics.checkNotNull(loadState2);
                quickAdapterHelper.setTrailingLoadState(loadState2);
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SearchTopicBottomDialog.addObserver$lambda$4(function13, obj);
            }
        });
        MutableLiveData<BaseResponse<PostCreateTopic>> postCreateTopic = getViewModel().getPostCreateTopic();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final Function1<BaseResponse<PostCreateTopic>, Unit> function14 = new Function1<BaseResponse<PostCreateTopic>, Unit>() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog.addObserver.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<PostCreateTopic> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<PostCreateTopic> baseResponse) {
                if (baseResponse.getIsSuccessful()) {
                    PostCreateTopic data = baseResponse.getData();
                    if ((data != null ? data.getTopicId() : null) != null) {
                        PostCreateTopic data2 = baseResponse.getData();
                        if ((data2 != null ? data2.getTopicName() : null) != null) {
                            PostCreateTopic data3 = baseResponse.getData();
                            String topicId = data3 != null ? data3.getTopicId() : null;
                            PostCreateTopic data4 = baseResponse.getData();
                            ConfigInfo.TopicInfo topicInfo = new ConfigInfo.TopicInfo(topicId, data4 != null ? data4.getTopicName() : null, Boolean.TRUE);
                            Function1<ConfigInfo.TopicInfo, Unit> onItemSelected = SearchTopicBottomDialog.this.getOnItemSelected();
                            if (onItemSelected != null) {
                                onItemSelected.invoke(topicInfo);
                            }
                            SearchTopicBottomDialog.this.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                String message = baseResponse.getMessage();
                if (message == null) {
                    return;
                }
                ToastUtils.showToast$default(message, 0, 2, null);
            }
        };
        postCreateTopic.observe(viewLifecycleOwner3, new Observer() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SearchTopicBottomDialog.addObserver$lambda$5(function14, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void addObserver$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.SearchTopicBottomDialog$performSearch$1 */
    /* JADX INFO: compiled from: SearchTopicBottomDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.SearchTopicBottomDialog$performSearch$1", m86453f = "SearchTopicBottomDialog.kt", m86454i = {}, m86455l = {198, 201}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $query;
        int label;
        final /* synthetic */ SearchTopicBottomDialog this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C219041(String str, SearchTopicBottomDialog searchTopicBottomDialog, Continuation<? super C219041> continuation) {
            super(2, continuation);
            this.$query = str;
            this.this$0 = searchTopicBottomDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C219041(this.$query, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$query.length() == 0) {
                    this.this$0.getViewModel().setShowHotTopic(true);
                    HotTopicViewModel viewModel = this.this$0.getViewModel();
                    this.label = 1;
                    if (viewModel.loadFirstTopicPage(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.this$0.getViewModel().setShowHotTopic(false);
                    HotTopicViewModel viewModel2 = this.this$0.getViewModel();
                    String str = this.$query;
                    this.label = 2;
                    if (viewModel2.searchFirstPage(str, this) == coroutine_suspended) {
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

    public final void performSearch(String query) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219041(query, this, null), 2, (Object) null);
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<PostHotTopic.LocalHotTopic, ?> adapter, @NotNull View view, int position) {
        String topicId;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        PostHotTopic.LocalHotTopic localHotTopic = (PostHotTopic.LocalHotTopic) CollectionsKt___CollectionsKt.getOrNull(adapter.getItems(), position);
        if (localHotTopic == null || (topicId = localHotTopic.getTopicId()) == null || Intrinsics.areEqual(topicId, "创建话题") || Intrinsics.areEqual(topicId, "话题封面")) {
            return;
        }
        PostHotTopic.LocalHotTopic localHotTopic2 = (PostHotTopic.LocalHotTopic) CollectionsKt___CollectionsKt.getOrNull(adapter.getItems(), position);
        Function1<? super ConfigInfo.TopicInfo, Unit> function1 = this.onItemSelected;
        if (function1 != null) {
            function1.invoke(localHotTopic2 != null ? new ConfigInfo.TopicInfo(localHotTopic2.getTopicId(), localHotTopic2.getTopicName(), Boolean.TRUE) : null);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.SearchTopicBottomDialog$onLoad$1 */
    /* JADX INFO: compiled from: SearchTopicBottomDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.SearchTopicBottomDialog$onLoad$1", m86453f = "SearchTopicBottomDialog.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM, 222}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219031(Continuation<? super C219031> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SearchTopicBottomDialog.this.new C219031(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (SearchTopicBottomDialog.this.getViewModel().getShowHotTopic()) {
                    HotTopicViewModel viewModel = SearchTopicBottomDialog.this.getViewModel();
                    this.label = 1;
                    if (viewModel.loadNextTopicPage(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    HotTopicViewModel viewModel2 = SearchTopicBottomDialog.this.getViewModel();
                    EditText editText = SearchTopicBottomDialog.this.et;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("et");
                        editText = null;
                    }
                    String string = editText.getText().toString();
                    this.label = 2;
                    if (viewModel2.searchNextPage(string, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219031(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.SearchTopicBottomDialog$onFailRetry$1 */
    /* JADX INFO: compiled from: SearchTopicBottomDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.SearchTopicBottomDialog$onFailRetry$1", m86453f = "SearchTopicBottomDialog.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT, 232}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219011(Continuation<? super C219011> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SearchTopicBottomDialog.this.new C219011(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (SearchTopicBottomDialog.this.getViewModel().getShowHotTopic()) {
                    HotTopicViewModel viewModel = SearchTopicBottomDialog.this.getViewModel();
                    this.label = 1;
                    if (viewModel.loadNextTopicPage(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    HotTopicViewModel viewModel2 = SearchTopicBottomDialog.this.getViewModel();
                    EditText editText = SearchTopicBottomDialog.this.et;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("et");
                        editText = null;
                    }
                    String string = editText.getText().toString();
                    this.label = 2;
                    if (viewModel2.searchNextPage(string, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219011(null), 2, (Object) null);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        final int i = getResources().getDisplayMetrics().heightPixels;
        View view = getView();
        if (view != null) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(view2);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            layoutParams.height = i;
            view2.setLayoutParams(layoutParams);
            view.post(new Runnable() { // from class: com.tmall.campus.community.topic.SearchTopicBottomDialog$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SearchTopicBottomDialog.onStart$lambda$10$lambda$9(bottomSheetBehaviorFrom, i);
                }
            });
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setLayout(-1, i);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setGravity(80);
    }

    public static final void onStart$lambda$10$lambda$9(BottomSheetBehavior behavior, int i) {
        Intrinsics.checkNotNullParameter(behavior, "$behavior");
        behavior.setPeekHeight(i);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Job job = this.searchJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.SearchTopicBottomDialog$onItemClick$1 */
    /* JADX INFO: compiled from: SearchTopicBottomDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.SearchTopicBottomDialog$onItemClick$1", m86453f = "SearchTopicBottomDialog.kt", m86454i = {}, m86455l = {263, 263}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C219021(Continuation<? super C219021> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SearchTopicBottomDialog.this.new C219021(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219021) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            HotTopicViewModel viewModel;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                viewModel = SearchTopicBottomDialog.this.getViewModel();
                UserCenter userCenter = UserCenter.INSTANCE;
                this.L$0 = viewModel;
                this.label = 1;
                obj = userCenter.getUID(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Logger.viewClick$default(Logger.INSTANCE, "Page_post", BlockEnum.CREATE_TOPIC.getBlock(), null, 4, null);
                    return Unit.INSTANCE;
                }
                viewModel = (HotTopicViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Intrinsics.checkNotNullExpressionValue(obj, "getUID(...)");
            String str = (String) obj;
            EditText editText = SearchTopicBottomDialog.this.et;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("et");
                editText = null;
            }
            String string = editText.getText().toString();
            this.L$0 = null;
            this.label = 2;
            if (viewModel.createTopic(str, string, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            Logger.viewClick$default(Logger.INSTANCE, "Page_post", BlockEnum.CREATE_TOPIC.getBlock(), null, 4, null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
    public void onItemClick(@NotNull BaseQuickAdapter<PostHotTopic.LocalHotTopic, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        PostHotTopic.LocalHotTopic item = adapter.getItem(position);
        if (Intrinsics.areEqual(item != null ? item.getTopicId() : null, "创建话题")) {
            CoroutineExtensionsKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new C219021(null), 3, (Object) null);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        Function0<Unit> function0 = this.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
        closeKeyboard();
        super.dismiss();
    }

    public final void closeKeyboard() {
        Context context = getContext();
        InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
        if (inputMethodManager != null) {
            View view = getView();
            inputMethodManager.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Function0<Unit> function0 = this.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDestroy();
    }
}
