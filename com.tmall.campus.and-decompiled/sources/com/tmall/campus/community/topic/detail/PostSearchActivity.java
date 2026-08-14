package com.tmall.campus.community.topic.detail;

import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.StatusBarUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostSearchActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/post/search")
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0004H\u0002J\n\u0010'\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0004H\u0002J\b\u0010+\u001a\u00020)H\u0016J\b\u0010,\u001a\u00020)H\u0002J\b\u0010-\u001a\u00020)H\u0002J\b\u0010.\u001a\u00020)H\u0016J\b\u0010/\u001a\u00020)H\u0002J\b\u00100\u001a\u00020)H\u0002J\u0010\u00101\u001a\u00020)2\u0006\u00102\u001a\u00020\bH\u0002J\u0010\u00103\u001a\u00020)2\u0006\u00104\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR#\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0013\u001a\n \t*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u0018\u001a\n \t*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0019\u0010\u0016R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u001d\u001a\n \t*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\u001f\u0010 R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/PostSearchActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "TAG", "", "drawable", "Landroid/graphics/drawable/GradientDrawable;", "etSearch", "Landroid/widget/EditText;", "kotlin.jvm.PlatformType", "getEtSearch", "()Landroid/widget/EditText;", "etSearch$delegate", "Lkotlin/Lazy;", "flFragmentContainer", "Landroid/widget/FrameLayout;", "getFlFragmentContainer", "()Landroid/widget/FrameLayout;", "flFragmentContainer$delegate", "ivBack", "Landroid/widget/ImageView;", "getIvBack", "()Landroid/widget/ImageView;", "ivBack$delegate", "ivClear", "getIvClear", "ivClear$delegate", "searchVotePostFragment", "Lcom/tmall/campus/community/topic/detail/SearchVotePostFragment;", "tvSearch", "Landroid/widget/TextView;", "getTvSearch", "()Landroid/widget/TextView;", "tvSearch$delegate", "votePostArgument", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "getLayoutId", "", "getSearchText", "getTrackPageName", "handleSearchStateChange", "", "searchText", WeexContainerFragment.KEY_INIT_DATA, "initFragment", "initListener", "initView", "performSearch", "setStatusBar", "showKeyboard", "editText", "showSearchFragment", "keyword", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostSearchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostSearchActivity.kt\ncom/tmall/campus/community/topic/detail/PostSearchActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
public final class PostSearchActivity extends BaseActivity {

    @Nullable
    public GradientDrawable drawable;

    @Nullable
    public SearchVotePostFragment searchVotePostFragment;

    @Nullable
    public VotePostArgument votePostArgument;

    @NotNull
    public final String TAG = "PostSearchActivity";

    /* JADX INFO: renamed from: ivBack$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivBack = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.topic.detail.PostSearchActivity$ivBack$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.iv_back);
        }
    });

    /* JADX INFO: renamed from: etSearch$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy etSearch = LazyKt__LazyJVMKt.lazy(new Function0<EditText>() { // from class: com.tmall.campus.community.topic.detail.PostSearchActivity$etSearch$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final EditText invoke() {
            return (EditText) this.this$0.findViewById(R$id.et_search);
        }
    });

    /* JADX INFO: renamed from: tvSearch$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvSearch = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.topic.detail.PostSearchActivity$tvSearch$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.tv_search);
        }
    });

    /* JADX INFO: renamed from: ivClear$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivClear = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.topic.detail.PostSearchActivity$ivClear$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.iv_clear);
        }
    });

    /* JADX INFO: renamed from: flFragmentContainer$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy flFragmentContainer = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.tmall.campus.community.topic.detail.PostSearchActivity$flFragmentContainer$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.findViewById(R$id.container);
        }
    });

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return null;
    }

    private final ImageView getIvBack() {
        return (ImageView) this.ivBack.getValue();
    }

    public final EditText getEtSearch() {
        return (EditText) this.etSearch.getValue();
    }

    public final TextView getTvSearch() {
        return (TextView) this.tvSearch.getValue();
    }

    public final ImageView getIvClear() {
        return (ImageView) this.ivClear.getValue();
    }

    public final FrameLayout getFlFragmentContainer() {
        return (FrameLayout) this.flFragmentContainer.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_post_search;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        this.votePostArgument = (VotePostArgument) getIntent().getParcelableExtra("arg_post_params");
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        Resource resource = Resource.INSTANCE;
        VotePostArgument votePostArgument = this.votePostArgument;
        gradientDrawable.setColor(resource.safeParseColor(votePostArgument != null ? votePostArgument.getPageBgColor() : null, VotePostUtils.INSTANCE.getDefaultColor()));
        gradientDrawable.setAlpha(128);
        gradientDrawable.setCornerRadius(getResources().getDimension(R$dimen.dp_50));
        this.drawable = gradientDrawable;
        getTvSearch().setBackground(this.drawable);
        setStatusBar();
        initListener();
        initFragment();
        getEtSearch().requestFocus();
        EditText etSearch = getEtSearch();
        Intrinsics.checkNotNullExpressionValue(etSearch, "<get-etSearch>(...)");
        showKeyboard(etSearch);
    }

    public final void initFragment() {
        FrameLayout flFragmentContainer = getFlFragmentContainer();
        Intrinsics.checkNotNullExpressionValue(flFragmentContainer, "<get-flFragmentContainer>(...)");
        ViewExtensionsKt.gone(flFragmentContainer);
    }

    private final void setStatusBar() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    private final void initListener() {
        ImageView ivBack = getIvBack();
        Intrinsics.checkNotNullExpressionValue(ivBack, "<get-ivBack>(...)");
        ViewExtensionsKt.setOnThrottleClickListener(ivBack, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.PostSearchActivity.initListener.1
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
                PostSearchActivity.this.finish();
            }
        });
        getEtSearch().addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.topic.detail.PostSearchActivity.initListener.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                String string;
                if (s == null || (string = s.toString()) == null) {
                    string = "";
                }
                PostSearchActivity.this.handleSearchStateChange(string);
            }
        });
        TextView tvSearch = getTvSearch();
        Intrinsics.checkNotNullExpressionValue(tvSearch, "<get-tvSearch>(...)");
        ViewExtensionsKt.setOnThrottleClickListener(tvSearch, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.PostSearchActivity.initListener.3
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
                PostSearchActivity.this.performSearch();
            }
        });
        ImageView ivClear = getIvClear();
        Intrinsics.checkNotNullExpressionValue(ivClear, "<get-ivClear>(...)");
        ViewExtensionsKt.setOnThrottleClickListener(ivClear, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.PostSearchActivity.initListener.4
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
                PostSearchActivity.this.getEtSearch().setText("");
                FrameLayout flFragmentContainer = PostSearchActivity.this.getFlFragmentContainer();
                Intrinsics.checkNotNullExpressionValue(flFragmentContainer, "access$getFlFragmentContainer(...)");
                ViewExtensionsKt.gone(flFragmentContainer);
            }
        });
    }

    public final void handleSearchStateChange(String searchText) {
        ImageView ivClear = getIvClear();
        Intrinsics.checkNotNullExpressionValue(ivClear, "<get-ivClear>(...)");
        ViewExtensionsKt.gone(ivClear);
        TextView tvSearch = getTvSearch();
        Intrinsics.checkNotNullExpressionValue(tvSearch, "<get-tvSearch>(...)");
        ViewExtensionsKt.visible(tvSearch);
        if (searchText.length() == 0) {
            getTvSearch().setEnabled(false);
            GradientDrawable gradientDrawable = this.drawable;
            if (gradientDrawable != null) {
                gradientDrawable.setAlpha(128);
            }
            getTvSearch().setBackground(this.drawable);
            FrameLayout flFragmentContainer = getFlFragmentContainer();
            Intrinsics.checkNotNullExpressionValue(flFragmentContainer, "<get-flFragmentContainer>(...)");
            ViewExtensionsKt.gone(flFragmentContainer);
            return;
        }
        getTvSearch().setEnabled(true);
        GradientDrawable gradientDrawable2 = this.drawable;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setAlpha(255);
        }
        getTvSearch().setBackground(this.drawable);
    }

    public final void performSearch() {
        String searchText = getSearchText();
        if (searchText.length() > 0) {
            TextView tvSearch = getTvSearch();
            Intrinsics.checkNotNullExpressionValue(tvSearch, "<get-tvSearch>(...)");
            ViewExtensionsKt.gone(tvSearch);
            ImageView ivClear = getIvClear();
            Intrinsics.checkNotNullExpressionValue(ivClear, "<get-ivClear>(...)");
            ViewExtensionsKt.visible(ivClear);
            showSearchFragment(searchText);
        }
    }

    public final void showSearchFragment(String keyword) {
        FrameLayout flFragmentContainer = getFlFragmentContainer();
        Intrinsics.checkNotNullExpressionValue(flFragmentContainer, "<get-flFragmentContainer>(...)");
        ViewExtensionsKt.visible(flFragmentContainer);
        VotePostArgument votePostArgument = this.votePostArgument;
        VotePostArgument.ActParam actParas = votePostArgument != null ? votePostArgument.getActParas() : null;
        if (actParas != null) {
            actParas.setKeyword(keyword);
        }
        SearchVotePostFragment searchVotePostFragment = this.searchVotePostFragment;
        if (searchVotePostFragment != null) {
            getSupportFragmentManager().beginTransaction().remove(searchVotePostFragment).commitAllowingStateLoss();
        }
        VotePostArgument votePostArgument2 = this.votePostArgument;
        SearchVotePostFragment searchVotePostFragmentNewInstance = votePostArgument2 != null ? SearchVotePostFragment.INSTANCE.newInstance(votePostArgument2) : null;
        this.searchVotePostFragment = searchVotePostFragmentNewInstance;
        if (searchVotePostFragmentNewInstance != null) {
            getSupportFragmentManager().beginTransaction().replace(R$id.container, searchVotePostFragmentNewInstance).commitAllowingStateLoss();
        }
    }

    public final String getSearchText() {
        String string;
        String string2;
        Editable text = getEtSearch().getText();
        return (text == null || (string = text.toString()) == null || (string2 = StringsKt__StringsKt.trim((CharSequence) string).toString()) == null) ? "" : string2;
    }

    public final void showKeyboard(final EditText editText) {
        editText.post(new Runnable() { // from class: com.tmall.campus.community.topic.detail.PostSearchActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PostSearchActivity.showKeyboard$lambda$4(editText, this);
            }
        });
    }

    public static final void showKeyboard$lambda$4(EditText editText, PostSearchActivity this$0) {
        Intrinsics.checkNotNullParameter(editText, "$editText");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        editText.requestFocus();
        Object systemService = this$0.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(editText, 1);
    }
}
