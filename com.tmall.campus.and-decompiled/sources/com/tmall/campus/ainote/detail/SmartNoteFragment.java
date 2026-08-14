package com.tmall.campus.ainote.detail;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.fastjson.JSON;
import com.alibaba.wireless.security.SecExceptionCode;
import com.fluid.afm.markdown.widget.PrinterMarkDownTextView;
import com.fluid.afm.styles.MarkdownStyles;
import com.fluid.afm.styles.ParagraphStyle;
import com.fluid.afm.styles.TitleStyle;
import com.fluid.afm.utils.ParseUtil;
import com.tmall.campus.ainote.R$drawable;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.ainote.R$string;
import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.ainote.bean.MindMapNode;
import com.tmall.campus.ainote.detail.NoteDetailActivity;
import com.tmall.campus.ainote.detail.SmartNoteFragment;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.Router;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: SmartNoteFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001dH\u0016J\n\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\b\u0010#\u001a\u00020\u001bH\u0002J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010)\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010*\u001a\u00020\u001bH\u0002J\b\u0010+\u001a\u00020\u001bH\u0002J\b\u0010,\u001a\u00020\u001bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006."}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/SmartNoteFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "flMindmapCard", "Landroid/widget/FrameLayout;", "ivExpand", "Landroid/widget/ImageView;", "mindMapReady", "", "mindMapView", "Lcom/tmall/campus/ainote/detail/MindMapView;", "pagLoading", "Lorg/libpag/PAGView;", "scrollContent", "Landroid/widget/ScrollView;", "smartNoteReady", "tvLoadingTip", "Landroid/widget/TextView;", "tvMarkdown", "Lcom/fluid/afm/markdown/widget/PrinterMarkDownTextView;", "viewModel", "Lcom/tmall/campus/ainote/detail/NoteDetailViewModel;", "getViewModel", "()Lcom/tmall/campus/ainote/detail/NoteDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "applyNoteTheme", "", "theme", "", "getFragmentLayoutId", "", "getPageName", "getStateViewContainer", "Landroid/view/ViewGroup;", "hideGenerateLoading", "initMarkdownStyle", "initView", "contentView", "Landroid/view/View;", "modifyBackground", "modifyPadding", "registerListeners", "registerObservers", "tryShowContent", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSmartNoteFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartNoteFragment.kt\ncom/tmall/campus/ainote/detail/SmartNoteFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1#2:215\n*E\n"})
public final class SmartNoteFragment extends BaseFragment {
    public FrameLayout flMindmapCard;
    public ImageView ivExpand;
    public boolean mindMapReady;
    public MindMapView mindMapView;
    public PAGView pagLoading;
    public ScrollView scrollContent;
    public boolean smartNoteReady;
    public TextView tvLoadingTip;
    public PrinterMarkDownTextView tvMarkdown;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<NoteDetailViewModel>() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final NoteDetailViewModel invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return (NoteDetailViewModel) new ViewModelProvider(activity).get(NoteDetailViewModel.class);
            }
            return null;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final NoteDetailViewModel getViewModel() {
        return (NoteDetailViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_smart_note;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.scroll_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.scrollContent = (ScrollView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.pag_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.pagLoading = (PAGView) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.fl_mindmap_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.flMindmapCard = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.mind_map_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mindMapView = (MindMapView) viewFindViewById4;
        View viewFindViewById5 = contentView.findViewById(R$id.iv_expand);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivExpand = (ImageView) viewFindViewById5;
        View viewFindViewById6 = contentView.findViewById(R$id.tv_markdown);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvMarkdown = (PrinterMarkDownTextView) viewFindViewById6;
        View viewFindViewById7 = contentView.findViewById(R$id.tv_loading_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvLoadingTip = (TextView) viewFindViewById7;
        NoteDetailViewModel viewModel = getViewModel();
        PAGView pAGView = null;
        TextView textView = null;
        if (viewModel != null && viewModel.getIsInitialStatusDone()) {
            PAGView pAGView2 = this.pagLoading;
            if (pAGView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagLoading");
                pAGView2 = null;
            }
            ViewExtensionsKt.gone(pAGView2);
            TextView textView2 = this.tvLoadingTip;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLoadingTip");
            } else {
                textView = textView2;
            }
            ViewExtensionsKt.gone(textView);
            BaseFragment.showLoading$default(this, null, null, null, Integer.valueOf(R.color.transparent), null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null);
        } else {
            PAGView pAGView3 = this.pagLoading;
            if (pAGView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagLoading");
                pAGView3 = null;
            }
            pAGView3.setPath("assets://pag/ainote_audio_trans_loading.pag");
            PAGView pAGView4 = this.pagLoading;
            if (pAGView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagLoading");
                pAGView4 = null;
            }
            pAGView4.setRepeatCount(-1);
            PAGView pAGView5 = this.pagLoading;
            if (pAGView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagLoading");
            } else {
                pAGView = pAGView5;
            }
            PAGViewExtensionsKt.safePlay(pAGView);
        }
        initMarkdownStyle("LINED");
        registerObservers();
        registerListeners();
    }

    public final void initMarkdownStyle(String theme) {
        Resource resource;
        int i;
        boolean zAreEqual = Intrinsics.areEqual(theme, "PLAIN");
        int color = Resource.INSTANCE.getColor(zAreEqual ? R$color.color_666666 : R$color.color_736B84);
        float spDimens = Resource.getSpDimens(zAreEqual ? R$dimen.sp_14 : R$dimen.sp_16);
        if (zAreEqual) {
            resource = Resource.INSTANCE;
            i = R$color.color_191919;
        } else {
            resource = Resource.INSTANCE;
            i = R$color.color_36353D;
        }
        int color2 = resource.getColor(i);
        MarkdownStyles defaultStyles = MarkdownStyles.getDefaultStyles();
        defaultStyles.paragraphStyle(new ParagraphStyle().fontColor(color).fontSize(spDimens).lineHeight(ParseUtil.parseDp("24px")).paragraphSpacing(ParseUtil.parseDp("10px")));
        TitleStyle titleStyleParagraphSpacingBefore = TitleStyle.create(1.3f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"));
        titleStyleParagraphSpacingBefore.paragraph().fontColor(color2);
        Unit unit = Unit.INSTANCE;
        defaultStyles.setTitleStyle(0, titleStyleParagraphSpacingBefore);
        TitleStyle titleStyleParagraphSpacingBefore2 = TitleStyle.create(1.2f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"));
        titleStyleParagraphSpacingBefore2.paragraph().fontColor(color2);
        defaultStyles.setTitleStyle(1, titleStyleParagraphSpacingBefore2);
        TitleStyle titleStyleParagraphSpacingBefore3 = TitleStyle.create(1.1f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"));
        titleStyleParagraphSpacingBefore3.paragraph().fontColor(color2);
        defaultStyles.setTitleStyle(2, titleStyleParagraphSpacingBefore3);
        TitleStyle titleStyleParagraphSpacingBefore4 = TitleStyle.create(1.0f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"));
        titleStyleParagraphSpacingBefore4.paragraph().fontColor(color2);
        defaultStyles.setTitleStyle(3, titleStyleParagraphSpacingBefore4);
        TitleStyle titleStyleParagraphSpacingBefore5 = TitleStyle.create(1.0f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"));
        titleStyleParagraphSpacingBefore5.paragraph().fontColor(color2);
        defaultStyles.setTitleStyle(4, titleStyleParagraphSpacingBefore5);
        TitleStyle titleStyleParagraphSpacingBefore6 = TitleStyle.create(1.0f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"));
        titleStyleParagraphSpacingBefore6.paragraph().fontColor(color2);
        defaultStyles.setTitleStyle(5, titleStyleParagraphSpacingBefore6);
        PrinterMarkDownTextView printerMarkDownTextView = this.tvMarkdown;
        if (printerMarkDownTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMarkdown");
            printerMarkDownTextView = null;
        }
        printerMarkDownTextView.init(defaultStyles, null);
    }

    private final void registerListeners() {
        ImageView imageView = this.ivExpand;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivExpand");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment.registerListeners.1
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
                MutableLiveData<MindMapNode> mindMapContent;
                MindMapNode value;
                NoteDetailViewModel viewModel = SmartNoteFragment.this.getViewModel();
                if (viewModel == null || (mindMapContent = viewModel.getMindMapContent()) == null || (value = mindMapContent.getValue()) == null) {
                    return;
                }
                String jSONString = JSON.toJSONString(value);
                FragmentActivity activity = SmartNoteFragment.this.getActivity();
                if (activity != null) {
                    Router.navigation$default(Router.INSTANCE, activity, "/ainote/mindmap", BundleKt.bundleOf(TuplesKt.m86450to("mindMapData", jSONString)), null, 8, null);
                }
            }
        });
    }

    public static final void registerObservers$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerObservers() {
        MutableLiveData<String> noteBgTheme;
        MutableLiveData<BaseResponse<AINoteItem>> noteDetailInfo;
        MutableLiveData<String> smartNoteContent;
        MutableLiveData<MindMapNode> mindMapContent;
        NoteDetailViewModel viewModel = getViewModel();
        if (viewModel != null && (mindMapContent = viewModel.getMindMapContent()) != null) {
            final Function1<MindMapNode, Unit> function1 = new Function1<MindMapNode, Unit>() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment.registerObservers.1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.SmartNoteFragment$registerObservers$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: SmartNoteFragment.kt */
                @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.SmartNoteFragment$registerObservers$1$1", m86453f = "SmartNoteFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ MindMapNode $node;
                    int label;
                    final /* synthetic */ SmartNoteFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(SmartNoteFragment smartNoteFragment, MindMapNode mindMapNode, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = smartNoteFragment;
                        this.$node = mindMapNode;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$node, continuation);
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
                            this.this$0.mindMapReady = true;
                            FrameLayout frameLayout = null;
                            MindMapView mindMapView = null;
                            if (this.$node != null) {
                                FrameLayout frameLayout2 = this.this$0.flMindmapCard;
                                if (frameLayout2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("flMindmapCard");
                                    frameLayout2 = null;
                                }
                                ViewExtensionsKt.visible(frameLayout2);
                                MindMapView mindMapView2 = this.this$0.mindMapView;
                                if (mindMapView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mindMapView");
                                } else {
                                    mindMapView = mindMapView2;
                                }
                                MindMapNode node = this.$node;
                                Intrinsics.checkNotNullExpressionValue(node, "$node");
                                mindMapView.setData(node);
                            } else {
                                FrameLayout frameLayout3 = this.this$0.flMindmapCard;
                                if (frameLayout3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("flMindmapCard");
                                } else {
                                    frameLayout = frameLayout3;
                                }
                                ViewExtensionsKt.gone(frameLayout);
                            }
                            this.this$0.tryShowContent();
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MindMapNode mindMapNode) {
                    invoke2(mindMapNode);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MindMapNode mindMapNode) {
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(SmartNoteFragment.this), Dispatchers.getMain(), null, new AnonymousClass1(SmartNoteFragment.this, mindMapNode, null), 2, null);
                }
            };
            mindMapContent.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SmartNoteFragment.registerObservers$lambda$7(function1, obj);
                }
            });
        }
        NoteDetailViewModel viewModel2 = getViewModel();
        if (viewModel2 != null && (smartNoteContent = viewModel2.getSmartNoteContent()) != null) {
            final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment.registerObservers.2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.SmartNoteFragment$registerObservers$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: SmartNoteFragment.kt */
                @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.SmartNoteFragment$registerObservers$2$1", m86453f = "SmartNoteFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ String $markdown;
                    int label;
                    final /* synthetic */ SmartNoteFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(SmartNoteFragment smartNoteFragment, String str, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = smartNoteFragment;
                        this.$markdown = str;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$markdown, continuation);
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
                            this.this$0.smartNoteReady = true;
                            String str = this.$markdown;
                            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                                this.this$0.tryShowContent();
                            } else {
                                PrinterMarkDownTextView printerMarkDownTextView = this.this$0.tvMarkdown;
                                PrinterMarkDownTextView printerMarkDownTextView2 = null;
                                if (printerMarkDownTextView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvMarkdown");
                                    printerMarkDownTextView = null;
                                }
                                ViewExtensionsKt.invisible(printerMarkDownTextView);
                                this.this$0.tryShowContent();
                                PrinterMarkDownTextView printerMarkDownTextView3 = this.this$0.tvMarkdown;
                                if (printerMarkDownTextView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvMarkdown");
                                } else {
                                    printerMarkDownTextView2 = printerMarkDownTextView3;
                                }
                                final SmartNoteFragment smartNoteFragment = this.this$0;
                                final String str2 = this.$markdown;
                                printerMarkDownTextView2.post(new Runnable() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment$registerObservers$2$1$$ExternalSyntheticLambda1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        SmartNoteFragment.C212472.AnonymousClass1.invokeSuspend$lambda$1(smartNoteFragment, str2);
                                    }
                                });
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invokeSuspend$lambda$1(final SmartNoteFragment smartNoteFragment, String str) {
                        PrinterMarkDownTextView printerMarkDownTextView = smartNoteFragment.tvMarkdown;
                        PrinterMarkDownTextView printerMarkDownTextView2 = null;
                        if (printerMarkDownTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvMarkdown");
                            printerMarkDownTextView = null;
                        }
                        printerMarkDownTextView.setSizeChangedListener(new PrinterMarkDownTextView.SizeChangedListener() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment$registerObservers$2$1$$ExternalSyntheticLambda0
                            @Override // com.fluid.afm.markdown.widget.PrinterMarkDownTextView.SizeChangedListener
                            public final void onSizeChanged(int i, int i2) {
                                SmartNoteFragment.C212472.AnonymousClass1.invokeSuspend$lambda$1$lambda$0(smartNoteFragment, i, i2);
                            }
                        });
                        PrinterMarkDownTextView printerMarkDownTextView3 = smartNoteFragment.tvMarkdown;
                        if (printerMarkDownTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvMarkdown");
                        } else {
                            printerMarkDownTextView2 = printerMarkDownTextView3;
                        }
                        printerMarkDownTextView2.setMarkdownText(str);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invokeSuspend$lambda$1$lambda$0(SmartNoteFragment smartNoteFragment, int i, int i2) {
                        PrinterMarkDownTextView printerMarkDownTextView = smartNoteFragment.tvMarkdown;
                        PrinterMarkDownTextView printerMarkDownTextView2 = null;
                        if (printerMarkDownTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvMarkdown");
                            printerMarkDownTextView = null;
                        }
                        printerMarkDownTextView.setSizeChangedListener(null);
                        PrinterMarkDownTextView printerMarkDownTextView3 = smartNoteFragment.tvMarkdown;
                        if (printerMarkDownTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvMarkdown");
                        } else {
                            printerMarkDownTextView2 = printerMarkDownTextView3;
                        }
                        ViewExtensionsKt.visible(printerMarkDownTextView2);
                        smartNoteFragment.hideLoading();
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String str) {
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(SmartNoteFragment.this), Dispatchers.getMain(), null, new AnonymousClass1(SmartNoteFragment.this, str, null), 2, null);
                }
            };
            smartNoteContent.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment$$ExternalSyntheticLambda1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SmartNoteFragment.registerObservers$lambda$8(function12, obj);
                }
            });
        }
        NoteDetailViewModel viewModel3 = getViewModel();
        if (viewModel3 != null && (noteDetailInfo = viewModel3.getNoteDetailInfo()) != null) {
            final Function1<BaseResponse<AINoteItem>, Unit> function13 = new Function1<BaseResponse<AINoteItem>, Unit>() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment.registerObservers.3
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
                    AINoteItem data;
                    if (baseResponse == null || !baseResponse.getIsSuccessful() || (data = baseResponse.getData()) == null) {
                        return;
                    }
                    SmartNoteFragment smartNoteFragment = SmartNoteFragment.this;
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(smartNoteFragment), Dispatchers.getMain(), null, new SmartNoteFragment$registerObservers$3$1$1(smartNoteFragment, data, null), 2, null);
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(smartNoteFragment), Dispatchers.getMain(), null, new SmartNoteFragment$registerObservers$3$1$2(smartNoteFragment, data, null), 2, null);
                }
            };
            noteDetailInfo.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment$$ExternalSyntheticLambda2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SmartNoteFragment.registerObservers$lambda$9(function13, obj);
                }
            });
        }
        NoteDetailViewModel viewModel4 = getViewModel();
        if (viewModel4 == null || (noteBgTheme = viewModel4.getNoteBgTheme()) == null) {
            return;
        }
        final Function1<String, Unit> function14 = new Function1<String, Unit>() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment.registerObservers.4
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
                SmartNoteFragment smartNoteFragment = SmartNoteFragment.this;
                Intrinsics.checkNotNull(str);
                smartNoteFragment.applyNoteTheme(str);
            }
        };
        noteBgTheme.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.SmartNoteFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartNoteFragment.registerObservers$lambda$10(function14, obj);
            }
        });
    }

    public static final void registerObservers$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerObservers$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerObservers$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyNoteTheme(String theme) {
        modifyBackground(theme);
        modifyPadding(theme);
        initMarkdownStyle(theme);
    }

    private final void modifyBackground(String theme) {
        FrameLayout frameLayout = null;
        if (Intrinsics.areEqual(theme, "PLAIN")) {
            FrameLayout frameLayout2 = this.flMindmapCard;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flMindmapCard");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_smart_note_mindmap_plain));
            return;
        }
        if (Intrinsics.areEqual(theme, "LINED")) {
            FrameLayout frameLayout3 = this.flMindmapCard;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flMindmapCard");
            } else {
                frameLayout = frameLayout3;
            }
            frameLayout.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_smart_note_mindmap_line));
        }
    }

    private final void modifyPadding(String theme) {
        ScrollView scrollView = null;
        if (Intrinsics.areEqual(theme, "PLAIN")) {
            ScrollView scrollView2 = this.scrollContent;
            if (scrollView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollContent");
            } else {
                scrollView = scrollView2;
            }
            NoteDetailActivity.Companion companion = NoteDetailActivity.INSTANCE;
            scrollView.setPadding(companion.getDp12(), 0, companion.getDp12(), 0);
            return;
        }
        if (Intrinsics.areEqual(theme, "LINED")) {
            ScrollView scrollView3 = this.scrollContent;
            if (scrollView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollContent");
            } else {
                scrollView = scrollView3;
            }
            NoteDetailActivity.Companion companion2 = NoteDetailActivity.INSTANCE;
            scrollView.setPadding(companion2.getDp32(), 0, companion2.getDp12(), 0);
        }
    }

    public final void tryShowContent() {
        MutableLiveData<String> smartNoteContent;
        if (this.mindMapReady && this.smartNoteReady) {
            hideGenerateLoading();
            NoteDetailViewModel viewModel = getViewModel();
            ScrollView scrollView = null;
            String value = (viewModel == null || (smartNoteContent = viewModel.getSmartNoteContent()) == null) ? null : smartNoteContent.getValue();
            if (value != null && !StringsKt__StringsJVMKt.isBlank(value)) {
                ScrollView scrollView2 = this.scrollContent;
                if (scrollView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollContent");
                } else {
                    scrollView = scrollView2;
                }
                ViewExtensionsKt.visible(scrollView);
                return;
            }
            int i = com.tmall.campus.p1499ui.R$drawable.ic_empty;
            String string = getString(R$string.smart_note_empty_tip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showErrorView(i, "", string, false);
        }
    }

    private final void hideGenerateLoading() {
        PAGView pAGView = this.pagLoading;
        TextView textView = null;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLoading");
            pAGView = null;
        }
        PAGViewExtensionsKt.stopAndReset(pAGView);
        PAGView pAGView2 = this.pagLoading;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLoading");
            pAGView2 = null;
        }
        ViewExtensionsKt.gone(pAGView2);
        TextView textView2 = this.tvLoadingTip;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLoadingTip");
        } else {
            textView = textView2;
        }
        ViewExtensionsKt.gone(textView);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    public ViewGroup getStateViewContainer() {
        View view = getView();
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return "page_note_detail_smart";
    }
}
