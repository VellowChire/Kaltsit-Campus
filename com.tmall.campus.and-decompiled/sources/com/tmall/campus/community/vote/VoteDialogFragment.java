package com.tmall.campus.community.vote;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.vote.bean.VoteInfo;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.DeviceUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteDialogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 C2\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\bB\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0004R2\u0010\u001a\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010%R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u0010/R\u0016\u00101\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010,R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, m86443d2 = {"Lcom/tmall/campus/community/vote/VoteDialogFragment;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "", "registerKeyboardListener", "()V", "registerListeners", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", WeexContainerFragment.KEY_INIT_DATA, "initView", "Landroid/content/DialogInterface;", MUSConstants.ARIA_ROLE_DIALOG, "onDismiss", "(Landroid/content/DialogInterface;)V", "", "getDialogLayoutId", "()I", "initOptions", "initDurations", "fillData", "enableCreateBtn", "Lkotlin/Function1;", "Lcom/tmall/campus/community/vote/bean/VoteInfo;", "onDismissListener", "Lkotlin/jvm/functions/Function1;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function1;", "setOnDismissListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/widget/LinearLayout;", "llClose", "Landroid/widget/LinearLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "rvVoteOptions", "Landroidx/recyclerview/widget/RecyclerView;", "rvVoteDurations", "Landroid/widget/EditText;", "etVoteTitle", "Landroid/widget/EditText;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clAddOption", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "tvAddOption", "Landroid/widget/TextView;", "tvCreateVote", "clRoot", "Landroid/widget/ScrollView;", "scrollView", "Landroid/widget/ScrollView;", "voteInfo", "Lcom/tmall/campus/community/vote/bean/VoteInfo;", "rootViewVisibleHeight", "I", "Lcom/tmall/campus/community/vote/VoteOptionAdapter;", "optionAdapter", "Lcom/tmall/campus/community/vote/VoteOptionAdapter;", "Lcom/tmall/campus/community/vote/VoteDurationAdapter;", "durationAdapter", "Lcom/tmall/campus/community/vote/VoteDurationAdapter;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "<init>", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class VoteDialogFragment extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public ConstraintLayout clAddOption;
    public ConstraintLayout clRoot;

    @Nullable
    public VoteDurationAdapter durationAdapter;
    public EditText etVoteTitle;
    public LinearLayout llClose;

    @Nullable
    public Function1<? super VoteInfo, Unit> onDismissListener;

    @Nullable
    public ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;

    @Nullable
    public VoteOptionAdapter optionAdapter;
    public int rootViewVisibleHeight;
    public RecyclerView rvVoteDurations;
    public RecyclerView rvVoteOptions;
    public ScrollView scrollView;
    public TextView tvAddOption;
    public TextView tvCreateVote;

    @Nullable
    public VoteInfo voteInfo;

    public final void setOnDismissListener(@Nullable Function1<? super VoteInfo, Unit> function1) {
        this.onDismissListener = function1;
    }

    /* JADX INFO: compiled from: VoteDialogFragment.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/vote/VoteDialogFragment$Companion;", "", "()V", "KEY_VOTE_INFO", "", "MAX_VOTE_TITLE", "", "newInstance", "Lcom/tmall/campus/community/vote/VoteDialogFragment;", "voteInfo", "Lcom/tmall/campus/community/vote/bean/VoteInfo;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nVoteDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoteDialogFragment.kt\ncom/tmall/campus/community/vote/VoteDialogFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1#2:235\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final VoteDialogFragment newInstance(@Nullable VoteInfo voteInfo) {
            VoteDialogFragment voteDialogFragment = new VoteDialogFragment();
            Bundle bundle = new Bundle();
            if (voteInfo != null) {
                bundle.putParcelable("key_vote_info", voteInfo);
            }
            voteDialogFragment.setArguments(bundle);
            return voteDialogFragment;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Window window;
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null && (window = appCompatActivity.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        return dialogOnCreateDialog;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        this.voteInfo = arguments != null ? (VoteInfo) arguments.getParcelable("key_vote_info") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.ll_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.llClose = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.rv_duration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.rvVoteDurations = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R$id.rv_vote_options);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.rvVoteOptions = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R$id.et_topic_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.etVoteTitle = (EditText) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R$id.cl_add_option);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clAddOption = (ConstraintLayout) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R$id.tv_add_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvAddOption = (TextView) viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(R$id.tv_create_vote);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvCreateVote = (TextView) viewFindViewById7;
        View viewFindViewById8 = rootView.findViewById(R$id.cl_dialog_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.clRoot = (ConstraintLayout) viewFindViewById8;
        View viewFindViewById9 = rootView.findViewById(R$id.scrollView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.scrollView = (ScrollView) viewFindViewById9;
        EditText editText = this.etVoteTitle;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etVoteTitle");
            editText = null;
        }
        editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(36)});
        registerKeyboardListener();
        initOptions();
        initDurations();
        registerListeners();
        fillData();
    }

    private final void registerKeyboardListener() {
        Window window;
        final View decorView;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.community.vote.VoteDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                VoteDialogFragment.registerKeyboardListener$lambda$1(decorView, this);
            }
        };
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.onGlobalLayoutListener);
        }
    }

    public static final void registerKeyboardListener$lambda$1(View rootView, VoteDialogFragment this$0) {
        Intrinsics.checkNotNullParameter(rootView, "$rootView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Rect rect = new Rect();
        rootView.getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height();
        int i = this$0.rootViewVisibleHeight;
        if (i == 0) {
            this$0.rootViewVisibleHeight = iHeight;
            return;
        }
        if (i == iHeight) {
            return;
        }
        ScrollView scrollView = null;
        if (i - iHeight > 200) {
            int i2 = i - iHeight;
            ConstraintLayout constraintLayout = this$0.clRoot;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clRoot");
                constraintLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = i2;
            ConstraintLayout constraintLayout2 = this$0.clRoot;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clRoot");
                constraintLayout2 = null;
            }
            constraintLayout2.setLayoutParams(layoutParams2);
            ScrollView scrollView2 = this$0.scrollView;
            if (scrollView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                scrollView2 = null;
            }
            ViewGroup.LayoutParams layoutParams3 = scrollView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            layoutParams4.matchConstraintMaxHeight = (DeviceUtils.INSTANCE.getScreenHeight() - i2) - ((int) Resource.getDimens(R$dimen.dp_220));
            ScrollView scrollView3 = this$0.scrollView;
            if (scrollView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            } else {
                scrollView = scrollView3;
            }
            scrollView.setLayoutParams(layoutParams4);
            this$0.rootViewVisibleHeight = iHeight;
            return;
        }
        if (iHeight - i > 200) {
            ConstraintLayout constraintLayout3 = this$0.clRoot;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clRoot");
                constraintLayout3 = null;
            }
            ViewGroup.LayoutParams layoutParams5 = constraintLayout3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
            ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = 0;
            ConstraintLayout constraintLayout4 = this$0.clRoot;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clRoot");
                constraintLayout4 = null;
            }
            constraintLayout4.setLayoutParams(layoutParams6);
            ScrollView scrollView4 = this$0.scrollView;
            if (scrollView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                scrollView4 = null;
            }
            ViewGroup.LayoutParams layoutParams7 = scrollView4.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
            layoutParams8.matchConstraintMaxHeight = 0;
            ScrollView scrollView5 = this$0.scrollView;
            if (scrollView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            } else {
                scrollView = scrollView5;
            }
            scrollView.setLayoutParams(layoutParams8);
            this$0.rootViewVisibleHeight = iHeight;
        }
    }

    public final void initOptions() {
        RecyclerView recyclerView = this.rvVoteOptions;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvVoteOptions");
            recyclerView = null;
        }
        final Context context = recyclerView.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.tmall.campus.community.vote.VoteDialogFragment$initOptions$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        VoteOptionAdapter voteOptionAdapter = new VoteOptionAdapter();
        recyclerView.setAdapter(voteOptionAdapter);
        voteOptionAdapter.setOnOptionCountChanged(new Function1<Integer, Unit>() { // from class: com.tmall.campus.community.vote.VoteDialogFragment$initOptions$1$3$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                TextView textView = null;
                ConstraintLayout constraintLayout = null;
                if (i >= 5) {
                    ConstraintLayout constraintLayout2 = this.this$0.clAddOption;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clAddOption");
                    } else {
                        constraintLayout = constraintLayout2;
                    }
                    ViewExtensionsKt.gone(constraintLayout);
                    return;
                }
                ConstraintLayout constraintLayout3 = this.this$0.clAddOption;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAddOption");
                    constraintLayout3 = null;
                }
                ViewExtensionsKt.visible(constraintLayout3);
                TextView textView2 = this.this$0.tvAddOption;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvAddOption");
                } else {
                    textView = textView2;
                }
                textView.setText(Resource.getString(R$string.add_vote_option, String.valueOf(5 - i)));
            }
        });
        voteOptionAdapter.setOnInputChanged(new Function0<Unit>() { // from class: com.tmall.campus.community.vote.VoteDialogFragment$initOptions$1$3$2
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
                this.this$0.enableCreateBtn();
            }
        });
        this.optionAdapter = voteOptionAdapter;
    }

    public final void initDurations() {
        RecyclerView recyclerView = this.rvVoteDurations;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvVoteDurations");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        VoteDurationAdapter voteDurationAdapter = new VoteDurationAdapter();
        recyclerView.setAdapter(voteDurationAdapter);
        this.durationAdapter = voteDurationAdapter;
    }

    public final void fillData() {
        VoteInfo voteInfo = this.voteInfo;
        if (voteInfo != null) {
            EditText editText = this.etVoteTitle;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etVoteTitle");
                editText = null;
            }
            editText.setText(voteInfo.getVoteTitle());
            VoteOptionAdapter voteOptionAdapter = this.optionAdapter;
            if (voteOptionAdapter != null) {
                voteOptionAdapter.setData(voteInfo.getVoteOptions());
            }
            VoteDurationAdapter voteDurationAdapter = this.durationAdapter;
            if (voteDurationAdapter != null) {
                voteDurationAdapter.setDuration(voteInfo.getVoteTimeLimit());
            }
            enableCreateBtn();
        }
    }

    private final void registerListeners() {
        ConstraintLayout constraintLayout = this.clAddOption;
        EditText editText = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAddOption");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.vote.VoteDialogFragment.registerListeners.1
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
                VoteOptionAdapter voteOptionAdapter = VoteDialogFragment.this.optionAdapter;
                if (voteOptionAdapter != null) {
                    voteOptionAdapter.addOption();
                }
            }
        });
        LinearLayout linearLayout = this.llClose;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llClose");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.vote.VoteDialogFragment.registerListeners.2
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
                VoteDialogFragment.this.voteInfo = null;
                VoteDialogFragment.this.dismiss();
            }
        });
        EditText editText2 = this.etVoteTitle;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etVoteTitle");
            editText2 = null;
        }
        editText2.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.vote.VoteDialogFragment.registerListeners.3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                VoteDialogFragment.this.enableCreateBtn();
            }
        });
        TextView textView = this.tvCreateVote;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCreateVote");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.vote.VoteDialogFragment.registerListeners.4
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
                String selectedDuration;
                VoteDialogFragment voteDialogFragment;
                VoteOptionAdapter voteOptionAdapter;
                List<String> data;
                VoteDialogFragment voteDialogFragment2 = VoteDialogFragment.this;
                VoteDurationAdapter voteDurationAdapter = voteDialogFragment2.durationAdapter;
                VoteInfo voteInfo = null;
                EditText editText3 = null;
                voteInfo = null;
                voteInfo = null;
                voteInfo = null;
                if (voteDurationAdapter != null && (selectedDuration = voteDurationAdapter.getSelectedDuration()) != null && (voteOptionAdapter = (voteDialogFragment = VoteDialogFragment.this).optionAdapter) != null && (data = voteOptionAdapter.getData()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : data) {
                        if (!StringsKt__StringsJVMKt.isBlank((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    EditText editText4 = voteDialogFragment.etVoteTitle;
                    if (editText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etVoteTitle");
                    } else {
                        editText3 = editText4;
                    }
                    voteInfo = new VoteInfo(editText3.getText().toString(), selectedDuration, arrayList);
                }
                voteDialogFragment2.voteInfo = voteInfo;
                VoteDialogFragment.this.dismiss();
            }
        });
        EditText editText3 = this.etVoteTitle;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etVoteTitle");
        } else {
            editText = editText3;
        }
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tmall.campus.community.vote.VoteDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                VoteDialogFragment.registerListeners$lambda$9(this.f$0, view, z);
            }
        });
    }

    public static final void registerListeners$lambda$9(VoteDialogFragment this$0, View view, boolean z) {
        VoteOptionAdapter voteOptionAdapter;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!z || (voteOptionAdapter = this$0.optionAdapter) == null) {
            return;
        }
        voteOptionAdapter.clearOptionFocus();
    }

    public final void enableCreateBtn() {
        VoteOptionAdapter voteOptionAdapter;
        TextView textView = this.tvCreateVote;
        EditText editText = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCreateVote");
            textView = null;
        }
        EditText editText2 = this.etVoteTitle;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etVoteTitle");
        } else {
            editText = editText2;
        }
        Editable text = editText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        textView.setEnabled((StringsKt__StringsJVMKt.isBlank(text) ^ true) && (voteOptionAdapter = this.optionAdapter) != null && voteOptionAdapter.validateData());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Window window;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        Function1<? super VoteInfo, Unit> function1 = this.onDismissListener;
        if (function1 != null) {
            function1.invoke(this.voteInfo);
        }
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null && (window = appCompatActivity.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        super.onDismiss(dialog);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_create_vote;
    }
}
