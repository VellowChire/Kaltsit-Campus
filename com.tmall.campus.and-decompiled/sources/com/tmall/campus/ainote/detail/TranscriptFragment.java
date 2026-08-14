package com.tmall.campus.ainote.detail;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.tmall.campus.ainote.MoreOfficialNotesFooterAdapter;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.ainote.R$string;
import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.ainote.detail.NoteDetailActivity;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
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

/* JADX INFO: compiled from: TranscriptFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\b\u0010!\u001a\u00020\u0004H\u0016J\b\u0010\"\u001a\u00020 H\u0016J\n\u0010#\u001a\u0004\u0018\u00010$H\u0014J\b\u0010%\u001a\u00020\u001eH\u0002J\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\u001b¨\u0006."}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/TranscriptFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "accumulatedScrollY", "", "envelopeBg", "Lcom/tmall/campus/ainote/detail/EnvelopeLinedView;", "footerAdapter", "Lcom/tmall/campus/ainote/MoreOfficialNotesFooterAdapter;", "getFooterAdapter", "()Lcom/tmall/campus/ainote/MoreOfficialNotesFooterAdapter;", "footerAdapter$delegate", "Lkotlin/Lazy;", "loadingTip", "Landroid/widget/TextView;", "pagLoading", "Lorg/libpag/PAGView;", "rvTranscript", "Landroidx/recyclerview/widget/RecyclerView;", "transcriptAdapter", "Lcom/tmall/campus/ainote/detail/TranscriptAdapter;", "getTranscriptAdapter", "()Lcom/tmall/campus/ainote/detail/TranscriptAdapter;", "transcriptAdapter$delegate", "viewModel", "Lcom/tmall/campus/ainote/detail/NoteDetailViewModel;", "getViewModel", "()Lcom/tmall/campus/ainote/detail/NoteDetailViewModel;", "viewModel$delegate", "applyNoteTheme", "", "theme", "", "getFragmentLayoutId", "getPageName", "getStateViewContainer", "Landroid/view/ViewGroup;", "hideGenerateLoading", "initView", "contentView", "Landroid/view/View;", "modifyBackground", "modifyPadding", "scrollToVisible", "position", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTranscriptFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscriptFragment.kt\ncom/tmall/campus/ainote/detail/TranscriptFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,155:1\n294#2:156\n*S KotlinDebug\n*F\n+ 1 TranscriptFragment.kt\ncom/tmall/campus/ainote/detail/TranscriptFragment\n*L\n122#1:156\n*E\n"})
public final class TranscriptFragment extends BaseFragment {
    public int accumulatedScrollY;
    public EnvelopeLinedView envelopeBg;
    public TextView loadingTip;
    public PAGView pagLoading;
    public RecyclerView rvTranscript;

    /* JADX INFO: renamed from: transcriptAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy transcriptAdapter = LazyKt__LazyJVMKt.lazy(new Function0<TranscriptAdapter>() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment$transcriptAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TranscriptAdapter invoke() {
            return new TranscriptAdapter();
        }
    });

    /* JADX INFO: renamed from: footerAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy footerAdapter = LazyKt__LazyJVMKt.lazy(new Function0<MoreOfficialNotesFooterAdapter>() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment$footerAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MoreOfficialNotesFooterAdapter invoke() {
            return new MoreOfficialNotesFooterAdapter("page_note_detail_text", R$dimen.dp_45);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<NoteDetailViewModel>() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment$viewModel$2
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

    public final TranscriptAdapter getTranscriptAdapter() {
        return (TranscriptAdapter) this.transcriptAdapter.getValue();
    }

    public final MoreOfficialNotesFooterAdapter getFooterAdapter() {
        return (MoreOfficialNotesFooterAdapter) this.footerAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NoteDetailViewModel getViewModel() {
        return (NoteDetailViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_transcript;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        MutableLiveData<Long> playbackPositionMs;
        MutableLiveData<String> noteBgTheme;
        MutableLiveData<BaseResponse<AINoteItem>> noteDetailInfo;
        MutableLiveData<List<TranscriptItem>> transcriptItems;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_transcript);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvTranscript = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.envelope_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.envelopeBg = (EnvelopeLinedView) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.pag_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.pagLoading = (PAGView) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.loading_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.loadingTip = (TextView) viewFindViewById4;
        RecyclerView recyclerView = this.rvTranscript;
        PAGView pAGView = null;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTranscript");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView2 = this.rvTranscript;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTranscript");
            recyclerView2 = null;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView2.getItemAnimator();
        SimpleItemAnimator simpleItemAnimator = itemAnimator instanceof SimpleItemAnimator ? (SimpleItemAnimator) itemAnimator : null;
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView3 = this.rvTranscript;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTranscript");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{getTranscriptAdapter(), getFooterAdapter()}));
        getTranscriptAdapter().setOnHighlightChangeListener(new Function1<Integer, Unit>() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment.initView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                TranscriptFragment.this.scrollToVisible(i);
            }
        });
        RecyclerView recyclerView4 = this.rvTranscript;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTranscript");
            recyclerView4 = null;
        }
        recyclerView4.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment.initView.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView5, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView5, "recyclerView");
                TranscriptFragment.this.accumulatedScrollY += dy;
                EnvelopeLinedView envelopeLinedView = TranscriptFragment.this.envelopeBg;
                if (envelopeLinedView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("envelopeBg");
                    envelopeLinedView = null;
                }
                envelopeLinedView.setScrollOffset(TranscriptFragment.this.accumulatedScrollY);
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
        if (viewModel2 != null && (transcriptItems = viewModel2.getTranscriptItems()) != null) {
            final Function1<List<? extends TranscriptItem>, Unit> function1 = new Function1<List<? extends TranscriptItem>, Unit>() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment.initView.3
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
                    MutableLiveData<String> noteBgTheme2;
                    String value;
                    TranscriptFragment.this.hideGenerateLoading();
                    List<TranscriptItem> list2 = list;
                    View view = null;
                    if (list2 == null || list2.isEmpty()) {
                        EnvelopeLinedView envelopeLinedView2 = TranscriptFragment.this.envelopeBg;
                        if (envelopeLinedView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("envelopeBg");
                        } else {
                            view = envelopeLinedView2;
                        }
                        ViewExtensionsKt.gone(view);
                        TranscriptFragment.this.getFooterAdapter().setVisible(false);
                        TranscriptFragment transcriptFragment = TranscriptFragment.this;
                        int i = R$drawable.ic_empty;
                        String string = transcriptFragment.getString(R$string.transcript_empty_tip);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        transcriptFragment.showErrorView(i, "", string, false);
                        return;
                    }
                    RecyclerView recyclerView5 = TranscriptFragment.this.rvTranscript;
                    if (recyclerView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvTranscript");
                    } else {
                        view = recyclerView5;
                    }
                    ViewExtensionsKt.visible(view);
                    TranscriptFragment.this.getTranscriptAdapter().submitList(list);
                    TranscriptFragment.this.getFooterAdapter().setVisible(true);
                    NoteDetailViewModel viewModel3 = TranscriptFragment.this.getViewModel();
                    if (viewModel3 == null || (noteBgTheme2 = viewModel3.getNoteBgTheme()) == null || (value = noteBgTheme2.getValue()) == null) {
                        return;
                    }
                    TranscriptFragment.this.applyNoteTheme(value);
                }
            };
            transcriptItems.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    TranscriptFragment.initView$lambda$0(function1, obj);
                }
            });
        }
        NoteDetailViewModel viewModel3 = getViewModel();
        if (viewModel3 != null && (noteDetailInfo = viewModel3.getNoteDetailInfo()) != null) {
            final Function1<BaseResponse<AINoteItem>, Unit> function12 = new Function1<BaseResponse<AINoteItem>, Unit>() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment.initView.4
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
                    TranscriptFragment transcriptFragment = TranscriptFragment.this;
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(transcriptFragment), null, null, new TranscriptFragment$initView$4$1$1(transcriptFragment, data, null), 3, null);
                }
            };
            noteDetailInfo.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment$$ExternalSyntheticLambda1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    TranscriptFragment.initView$lambda$1(function12, obj);
                }
            });
        }
        NoteDetailViewModel viewModel4 = getViewModel();
        if (viewModel4 != null && (noteBgTheme = viewModel4.getNoteBgTheme()) != null) {
            final Function1<String, Unit> function13 = new Function1<String, Unit>() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment.initView.5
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
                    TranscriptFragment.this.applyNoteTheme(str);
                }
            };
            noteBgTheme.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment$$ExternalSyntheticLambda2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    TranscriptFragment.initView$lambda$2(function13, obj);
                }
            });
        }
        NoteDetailViewModel viewModel5 = getViewModel();
        if (viewModel5 == null || (playbackPositionMs = viewModel5.getPlaybackPositionMs()) == null) {
            return;
        }
        final Function1<Long, Unit> function14 = new Function1<Long, Unit>() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment.initView.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                invoke2(l);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l) {
                TranscriptAdapter transcriptAdapter = TranscriptFragment.this.getTranscriptAdapter();
                Intrinsics.checkNotNull(l);
                transcriptAdapter.updatePlaybackPosition(l.longValue());
            }
        };
        playbackPositionMs.observe(this, new Observer() { // from class: com.tmall.campus.ainote.detail.TranscriptFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TranscriptFragment.initView$lambda$3(function14, obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void initView$lambda$3(Function1 tmp0, Object obj) {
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
        getTranscriptAdapter().modifyTranscriptItem(Intrinsics.areEqual(theme, "PLAIN"));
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
            RecyclerView recyclerView2 = this.rvTranscript;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvTranscript");
            } else {
                recyclerView = recyclerView2;
            }
            NoteDetailActivity.Companion companion = NoteDetailActivity.INSTANCE;
            recyclerView.setPadding(companion.getDp12(), 0, companion.getDp12(), 0);
            return;
        }
        if (Intrinsics.areEqual(theme, "LINED")) {
            RecyclerView recyclerView3 = this.rvTranscript;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvTranscript");
            } else {
                recyclerView = recyclerView3;
            }
            NoteDetailActivity.Companion companion2 = NoteDetailActivity.INSTANCE;
            recyclerView.setPadding(companion2.getDp32(), 0, companion2.getDp12(), 0);
        }
    }

    public final void scrollToVisible(int position) {
        RecyclerView recyclerView = this.rvTranscript;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTranscript");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition > position || position > iFindLastCompletelyVisibleItemPosition) {
            RecyclerView recyclerView3 = this.rvTranscript;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvTranscript");
            } else {
                recyclerView2 = recyclerView3;
            }
            recyclerView2.smoothScrollToPosition(position);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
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
        return "page_note_detail_text";
    }
}
