package com.tmall.campus.ainote.detail;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.ainote.R$string;
import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.ainote.bean.ChapterItem;
import com.tmall.campus.ainote.detail.NoteDetailActivity;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: ChapterFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\u0019H\u0002J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0015\u0010\u0016¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/ChapterFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "accumulatedScrollY", "", "chapterAdapter", "Lcom/tmall/campus/ainote/detail/ChapterAdapter;", "getChapterAdapter", "()Lcom/tmall/campus/ainote/detail/ChapterAdapter;", "chapterAdapter$delegate", "Lkotlin/Lazy;", "envelopeBg", "Lcom/tmall/campus/ainote/detail/EnvelopeLinedView;", "loadingTip", "Landroid/widget/TextView;", "pagLoading", "Lorg/libpag/PAGView;", "rvChapter", "Landroidx/recyclerview/widget/RecyclerView;", "viewModel", "Lcom/tmall/campus/ainote/detail/NoteDetailViewModel;", "getViewModel", "()Lcom/tmall/campus/ainote/detail/NoteDetailViewModel;", "viewModel$delegate", "applyNoteTheme", "", "theme", "", "getFragmentLayoutId", "getPageName", "getStateViewContainer", "Landroid/view/ViewGroup;", "hideGenerateLoading", "initView", "contentView", "Landroid/view/View;", "modifyBackground", "modifyPadding", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nChapterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChapterFragment.kt\ncom/tmall/campus/ainote/detail/ChapterFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,133:1\n294#2:134\n*S KotlinDebug\n*F\n+ 1 ChapterFragment.kt\ncom/tmall/campus/ainote/detail/ChapterFragment\n*L\n108#1:134\n*E\n"})
public final class ChapterFragment extends BaseFragment {
    public int accumulatedScrollY;
    public EnvelopeLinedView envelopeBg;
    public TextView loadingTip;
    public PAGView pagLoading;
    public RecyclerView rvChapter;

    /* JADX INFO: renamed from: chapterAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy chapterAdapter = LazyKt__LazyJVMKt.lazy(new Function0<ChapterAdapter>() { // from class: com.tmall.campus.ainote.detail.ChapterFragment$chapterAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ChapterAdapter invoke() {
            return new ChapterAdapter();
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<NoteDetailViewModel>() { // from class: com.tmall.campus.ainote.detail.ChapterFragment$viewModel$2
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

    public final ChapterAdapter getChapterAdapter() {
        return (ChapterAdapter) this.chapterAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NoteDetailViewModel getViewModel() {
        return (NoteDetailViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_chapter;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        MutableLiveData<String> noteBgTheme;
        MutableLiveData<BaseResponse<AINoteItem>> noteDetailInfo;
        MutableLiveData<List<ChapterItem>> chapterItems;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_chapter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvChapter = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.envelope_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.envelopeBg = (EnvelopeLinedView) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.pag_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.pagLoading = (PAGView) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.loading_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.loadingTip = (TextView) viewFindViewById4;
        RecyclerView recyclerView = this.rvChapter;
        PAGView pAGView = null;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvChapter");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView2 = this.rvChapter;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvChapter");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(getChapterAdapter());
        RecyclerView recyclerView3 = this.rvChapter;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvChapter");
            recyclerView3 = null;
        }
        recyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.ainote.detail.ChapterFragment.initView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView4, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                ChapterFragment.this.accumulatedScrollY += dy;
                EnvelopeLinedView envelopeLinedView = ChapterFragment.this.envelopeBg;
                if (envelopeLinedView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("envelopeBg");
                    envelopeLinedView = null;
                }
                envelopeLinedView.setScrollOffset(ChapterFragment.this.accumulatedScrollY);
            }
        });
        NoteDetailViewModel viewModel = getViewModel();
        if (viewModel != null && viewModel.getIsInitialStatusDone()) {
            PAGView pAGView2 = this.pagLoading;
            if (pAGView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagLoading");
                pAGView2 = null;
            }
            ViewExtensionsKt.gone(pAGView2);
            TextView textView2 = this.loadingTip;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingTip");
            } else {
                textView = textView2;
            }
            ViewExtensionsKt.gone(textView);
        } else {
            EnvelopeLinedView envelopeLinedView = this.envelopeBg;
            if (envelopeLinedView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("envelopeBg");
                envelopeLinedView = null;
            }
            ViewExtensionsKt.gone(envelopeLinedView);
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
        NoteDetailViewModel viewModel2 = getViewModel();
        if (viewModel2 != null && (chapterItems = viewModel2.getChapterItems()) != null) {
            final Function1<List<? extends ChapterItem>, Unit> function1 = new Function1<List<? extends ChapterItem>, Unit>() { // from class: com.tmall.campus.ainote.detail.ChapterFragment.initView.2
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
                    MutableLiveData<String> noteBgTheme2;
                    String value;
                    ChapterFragment.this.hideGenerateLoading();
                    List<ChapterItem> list2 = list;
                    View view = null;
                    if (list2 == null || list2.isEmpty()) {
                        EnvelopeLinedView envelopeLinedView2 = ChapterFragment.this.envelopeBg;
                        if (envelopeLinedView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("envelopeBg");
                        } else {
                            view = envelopeLinedView2;
                        }
                        ViewExtensionsKt.gone(view);
                        ChapterFragment chapterFragment = ChapterFragment.this;
                        int i = R$drawable.ic_empty;
                        String string = chapterFragment.getString(R$string.chapter_empty_tip);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        chapterFragment.showErrorView(i, "", string, false);
                        return;
                    }
                    RecyclerView recyclerView4 = ChapterFragment.this.rvChapter;
                    if (recyclerView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvChapter");
                    } else {
                        view = recyclerView4;
                    }
                    ViewExtensionsKt.visible(view);
                    ChapterFragment.this.getChapterAdapter().submitList(list);
                    NoteDetailViewModel viewModel3 = ChapterFragment.this.getViewModel();
                    if (viewModel3 == null || (noteBgTheme2 = viewModel3.getNoteBgTheme()) == null || (value = noteBgTheme2.getValue()) == null) {
                        return;
                    }
                    ChapterFragment.this.applyNoteTheme(value);
                }
            };
            chapterItems.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.ChapterFragment$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ChapterFragment.initView$lambda$0(function1, obj);
                }
            });
        }
        NoteDetailViewModel viewModel3 = getViewModel();
        if (viewModel3 != null && (noteDetailInfo = viewModel3.getNoteDetailInfo()) != null) {
            final Function1<BaseResponse<AINoteItem>, Unit> function12 = new Function1<BaseResponse<AINoteItem>, Unit>() { // from class: com.tmall.campus.ainote.detail.ChapterFragment.initView.3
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
                    ChapterFragment chapterFragment = ChapterFragment.this;
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(chapterFragment), null, null, new ChapterFragment$initView$3$1$1(chapterFragment, data, null), 3, null);
                }
            };
            noteDetailInfo.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.ChapterFragment$$ExternalSyntheticLambda1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ChapterFragment.initView$lambda$1(function12, obj);
                }
            });
        }
        NoteDetailViewModel viewModel4 = getViewModel();
        if (viewModel4 == null || (noteBgTheme = viewModel4.getNoteBgTheme()) == null) {
            return;
        }
        final Function1<String, Unit> function13 = new Function1<String, Unit>() { // from class: com.tmall.campus.ainote.detail.ChapterFragment.initView.4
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
                ChapterFragment.this.applyNoteTheme(str);
            }
        };
        noteBgTheme.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.ChapterFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChapterFragment.initView$lambda$2(function13, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void initView$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyNoteTheme(String theme) {
        if (theme == null) {
            return;
        }
        modifyBackground(theme);
        modifyPadding(theme);
        getChapterAdapter().modifyChapterItem(Intrinsics.areEqual(theme, "PLAIN"));
    }

    private final void modifyBackground(String theme) {
        EnvelopeLinedView envelopeLinedView = null;
        if (Intrinsics.areEqual(theme, "PLAIN")) {
            EnvelopeLinedView envelopeLinedView2 = this.envelopeBg;
            if (envelopeLinedView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("envelopeBg");
            } else {
                envelopeLinedView = envelopeLinedView2;
            }
            ViewExtensionsKt.gone(envelopeLinedView);
            return;
        }
        if (Intrinsics.areEqual(theme, "LINED")) {
            PAGView pAGView = this.pagLoading;
            if (pAGView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagLoading");
                pAGView = null;
            }
            if (pAGView.getVisibility() == 8) {
                EnvelopeLinedView envelopeLinedView3 = this.envelopeBg;
                if (envelopeLinedView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("envelopeBg");
                } else {
                    envelopeLinedView = envelopeLinedView3;
                }
                ViewExtensionsKt.visible(envelopeLinedView);
            }
        }
    }

    private final void modifyPadding(String theme) {
        RecyclerView recyclerView = null;
        if (Intrinsics.areEqual(theme, "PLAIN")) {
            RecyclerView recyclerView2 = this.rvChapter;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvChapter");
            } else {
                recyclerView = recyclerView2;
            }
            NoteDetailActivity.Companion companion = NoteDetailActivity.INSTANCE;
            recyclerView.setPadding(companion.getDp12(), 0, companion.getDp12(), 0);
            return;
        }
        if (Intrinsics.areEqual(theme, "LINED")) {
            RecyclerView recyclerView3 = this.rvChapter;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvChapter");
            } else {
                recyclerView = recyclerView3;
            }
            NoteDetailActivity.Companion companion2 = NoteDetailActivity.INSTANCE;
            recyclerView.setPadding(companion2.getDp16(), 0, companion2.getDp12(), 0);
        }
    }

    public final void hideGenerateLoading() {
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
        TextView textView2 = this.loadingTip;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingTip");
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
        return "page_note_detail_chapter";
    }
}
