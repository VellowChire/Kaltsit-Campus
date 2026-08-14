package com.tmall.campus.ainote;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.export.extension.UCExtension;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.ainote.api.AINoteRepository;
import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.ainote.bean.AINoteListResponse;
import com.tmall.campus.ainote.bean.DeleteResponse;
import com.tmall.campus.ainote.bean.NoteDeleteEvent;
import com.tmall.campus.ainote.bean.NoteUncollectEvent;
import com.tmall.campus.ainote.detail.NoteDetailActivity;
import com.tmall.campus.ainote.detail.NoteDetailMoreDialog;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AINoteListFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 82\u00020\u00012\u00020\u0002:\u000289B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u000e\u0010\u001e\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001fJ\n\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0006\u0010\"\u001a\u00020\u0011J\b\u0010#\u001a\u00020\u0019H\u0016J\b\u0010$\u001a\u00020\u0019H\u0002J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0019H\u0016J\b\u0010)\u001a\u00020\u0019H\u0016J\b\u0010*\u001a\u00020\u0019H\u0016J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0016\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.H\u0096@¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u00020\u0019J\b\u00101\u001a\u00020\u0019H\u0002J\b\u00102\u001a\u00020\u0019H\u0002J\u0010\u00103\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u00104\u001a\u00020\u0019H\u0016J\b\u00105\u001a\u00020\u0019H\u0002J\u0010\u00106\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u00107\u001a\u00020\u00192\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006:"}, m86443d2 = {"Lcom/tmall/campus/ainote/AINoteListFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "()V", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "course", "", "footerAdapter", "Lcom/tmall/campus/ainote/MoreOfficialNotesFooterAdapter;", "noteListAdapter", "Lcom/tmall/campus/ainote/NoteListAdapter;", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "rvNotes", "Landroidx/recyclerview/widget/RecyclerView;", "type", "Lcom/tmall/campus/ainote/AINoteListFragment$Type;", "viewModel", "Lcom/tmall/campus/ainote/AINoteViewModel;", "getViewModel", "()Lcom/tmall/campus/ainote/AINoteViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "deleteNote", "", "item", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "getFragmentLayoutId", "", "getNoteList", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPageName", "", "getType", WeexContainerFragment.KEY_INIT_DATA, "initRecyclerView", "initView", "contentView", "Landroid/view/View;", "onFailRetry", "onLoad", "onResume", "performDeleteNote", "refresh", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshList", "registerDataChange", "registerListeners", "showNoteMoreDialog", "startWork", "stopRefresh", "unCollectNote", "updateCourse", "Companion", "Type", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAINoteListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AINoteListFragment.kt\ncom/tmall/campus/ainote/AINoteListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,291:1\n1#2:292\n350#3,7:293\n*S KotlinDebug\n*F\n+ 1 AINoteListFragment.kt\ncom/tmall/campus/ainote/AINoteListFragment\n*L\n279#1:293,7\n*E\n"})
public final class AINoteListFragment extends BaseFragment implements TrailingLoadStateAdapter.OnTrailingListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;

    @Nullable
    public String course;
    public MoreOfficialNotesFooterAdapter footerAdapter;
    public NoteListAdapter noteListAdapter;
    public SmartRefreshLayout refreshLayout;
    public RecyclerView rvNotes;

    @NotNull
    public Type type = Type.ALL;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<AINoteViewModel>() { // from class: com.tmall.campus.ainote.AINoteListFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AINoteViewModel invoke() {
            return (AINoteViewModel) new ViewModelProvider(this.this$0).get(AINoteViewModel.class);
        }
    });

    @Nullable
    /* JADX INFO: renamed from: getPageName, reason: collision with other method in class */
    public Void m87177getPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    /* JADX INFO: renamed from: getPageName */
    public /* bridge */ /* synthetic */ String getWebTitle() {
        return (String) m87177getPageName();
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: AINoteListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/ainote/AINoteListFragment$Type;", "", "(Ljava/lang/String;I)V", "ALL", "MINE", "FAV", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type ALL = new Type("ALL", 0);
        public static final Type MINE = new Type("MINE", 1);
        public static final Type FAV = new Type("FAV", 2);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{ALL, MINE, FAV};
        }

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
        }

        private Type(String str, int i) {
        }
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AINoteViewModel getViewModel() {
        return (AINoteViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: AINoteListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/ainote/AINoteListFragment$Companion;", "", "()V", "KEY_GROUP_NAME", "", "KEY_TAB_TYPE", "TAG", "newInstance", "Lcom/tmall/campus/ainote/AINoteListFragment;", "type", "Lcom/tmall/campus/ainote/AINoteListFragment$Type;", "course", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final AINoteListFragment newInstance(@NotNull Type type, @Nullable String course) {
            Intrinsics.checkNotNullParameter(type, "type");
            AINoteListFragment aINoteListFragment = new AINoteListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("tab_type", type.name());
            bundle.putString("group_name", course);
            aINoteListFragment.setArguments(bundle);
            return aINoteListFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        String string;
        Object objM87511constructorimpl;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("tab_type")) == null) {
            string = "ALL";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM87511constructorimpl = Result.m87511constructorimpl(Type.valueOf(string));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
        }
        Type type = Type.ALL;
        if (Result.m87517isFailureimpl(objM87511constructorimpl)) {
            objM87511constructorimpl = type;
        }
        this.type = (Type) objM87511constructorimpl;
        Bundle arguments2 = getArguments();
        this.course = arguments2 != null ? arguments2.getString("group_name") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_note_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvNotes = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.refreshLayout = (SmartRefreshLayout) viewFindViewById2;
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NoteRefreshHeader noteRefreshHeader = new NoteRefreshHeader(context);
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        NoteListAdapter noteListAdapter = null;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout = null;
        }
        smartRefreshLayout.setRefreshHeader(noteRefreshHeader);
        initRecyclerView();
        registerListeners();
        registerDataChange();
        AINoteViewModel viewModel = getViewModel();
        NoteListAdapter noteListAdapter2 = this.noteListAdapter;
        if (noteListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
        } else {
            noteListAdapter = noteListAdapter2;
        }
        viewModel.setPostAdapter(noteListAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initRecyclerView() {
        NoteListAdapter noteListAdapter = new NoteListAdapter();
        this.noteListAdapter = noteListAdapter;
        noteListAdapter.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: com.tmall.campus.ainote.AINoteListFragment$$ExternalSyntheticLambda4
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                return AINoteListFragment.initRecyclerView$lambda$2(this.f$0, baseQuickAdapter, view, i);
            }
        });
        NoteListAdapter noteListAdapter2 = null;
        this.footerAdapter = new MoreOfficialNotesFooterAdapter(0 == true ? 1 : 0, 0, 3, 0 == true ? 1 : 0);
        NoteListAdapter noteListAdapter3 = this.noteListAdapter;
        if (noteListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
            noteListAdapter3 = null;
        }
        QuickAdapterHelper quickAdapterHelperBuild = new QuickAdapterHelper.Builder(noteListAdapter3).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false)).setTrailingLoadStateAdapter(this).build();
        this.adapterHelper = quickAdapterHelperBuild;
        if (quickAdapterHelperBuild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelperBuild = null;
        }
        MoreOfficialNotesFooterAdapter moreOfficialNotesFooterAdapter = this.footerAdapter;
        if (moreOfficialNotesFooterAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("footerAdapter");
            moreOfficialNotesFooterAdapter = null;
        }
        quickAdapterHelperBuild.addAfterAdapter(moreOfficialNotesFooterAdapter);
        RecyclerView recyclerView = this.rvNotes;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvNotes");
            recyclerView = null;
        }
        QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
        if (quickAdapterHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelper = null;
        }
        recyclerView.setAdapter(quickAdapterHelper.getMAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setItemAnimator(null);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = R$layout.view_ai_note_empty;
        RecyclerView recyclerView2 = this.rvNotes;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvNotes");
            recyclerView2 = null;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) recyclerView2, false);
        NoteListAdapter noteListAdapter4 = this.noteListAdapter;
        if (noteListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
        } else {
            noteListAdapter2 = noteListAdapter4;
        }
        Intrinsics.checkNotNull(viewInflate);
        noteListAdapter2.setStateViewLayout(viewInflate);
    }

    public static final boolean initRecyclerView$lambda$2(AINoteListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        Object item = adapter.getItem(i);
        AINoteItem aINoteItem = item instanceof AINoteItem ? (AINoteItem) item : null;
        if (aINoteItem == null) {
            return false;
        }
        this$0.showNoteMoreDialog(aINoteItem);
        return true;
    }

    public final void showNoteMoreDialog(final AINoteItem item) {
        Integer createType = item.getCreateType();
        boolean z = createType != null && createType.intValue() == 2;
        NoteDetailMoreDialog onFavoriteClickListener = new NoteDetailMoreDialog().setIsAuthor(Boolean.valueOf(!z)).setCollected(z ? Boolean.TRUE : null).setShowBackground(false).setOnDeleteClickListener(new Function0<Unit>() { // from class: com.tmall.campus.ainote.AINoteListFragment.showNoteMoreDialog.1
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
                AINoteListFragment.this.deleteNote(item);
            }
        }).setOnFavoriteClickListener(new Function0<Unit>() { // from class: com.tmall.campus.ainote.AINoteListFragment.showNoteMoreDialog.2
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
                AINoteListFragment.this.unCollectNote(item);
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        onFavoriteClickListener.show(childFragmentManager, (String) null);
    }

    public final void deleteNote(final AINoteItem item) {
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.note_detail_delete_confirm_title), Resource.getString(R$string.note_detail_delete_confirm_content), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_positive_text), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_negative_text));
        normalConfirmDialogNewInstance.setContentGravity(GravityCompat.START);
        ConfirmDialog onDismissListener = normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ainote.AINoteListFragment.deleteNote.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    AINoteListFragment.this.performDeleteNote(item);
                }
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        onDismissListener.show(childFragmentManager, (String) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteListFragment$performDeleteNote$1 */
    /* JADX INFO: compiled from: AINoteListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteListFragment$performDeleteNote$1", m86453f = "AINoteListFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AINoteItem $item;
        final /* synthetic */ long $noteId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211431(long j, AINoteItem aINoteItem, Continuation<? super C211431> continuation) {
            super(2, continuation);
            this.$noteId = j;
            this.$item = aINoteItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211431(this.$noteId, this.$item, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            DeleteResponse deleteResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
                long j = this.$noteId;
                this.label = 1;
                obj = aINoteRepository.deleteNote(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && (deleteResponse = (DeleteResponse) baseResponse.getData()) != null && Intrinsics.areEqual(deleteResponse.getSuccess(), Boxing.boxBoolean(true))) {
                LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
                long j2 = this.$noteId;
                Long audioDurationMs = this.$item.getAudioDurationMs();
                LiveEventBus.send$default(liveEventBus, new NoteDeleteEvent(j2, audioDurationMs != null ? audioDurationMs.longValue() : 0L), false, false, 4, null);
                ToastUtils.showToast$default(Resource.getString(R$string.note_delete_success), 0, 2, null);
            } else {
                ToastUtils.showToast$default(Resource.getString(R$string.note_operate_failed), 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void performDeleteNote(AINoteItem item) {
        Long noteId = item.getNoteId();
        if (noteId != null) {
            CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C211431(noteId.longValue(), item, null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteListFragment$unCollectNote$1 */
    /* JADX INFO: compiled from: AINoteListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteListFragment$unCollectNote$1", m86453f = "AINoteListFragment.kt", m86454i = {}, m86455l = {155}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $targetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211501(long j, Continuation<? super C211501> continuation) {
            super(2, continuation);
            this.$targetId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211501(this.$targetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
                long j = this.$targetId;
                this.label = 1;
                obj = aINoteRepository.unCollectNote(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful()) {
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new NoteUncollectEvent(this.$targetId), false, false, 4, null);
                ToastUtils.showToast$default(Resource.getString(R$string.note_uncollect_success), 0, 2, null);
            } else {
                ToastUtils.showToast$default(Resource.getString(R$string.note_operate_failed), 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void unCollectNote(AINoteItem item) {
        Long id = item.getId();
        if (id != null) {
            CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C211501(id.longValue(), null), 2, (Object) null);
        }
    }

    private final void registerListeners() {
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout = null;
        }
        smartRefreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.ainote.AINoteListFragment$$ExternalSyntheticLambda5
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                AINoteListFragment.registerListeners$lambda$5(this.f$0, refreshLayout);
            }
        });
    }

    public static final void registerListeners$lambda$5(AINoteListFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new AINoteListFragment$registerListeners$1$1(this$0, null), 2, (Object) null);
    }

    private final void registerDataChange() {
        MutableLiveData<BaseResponse<AINoteListResponse>> noteListInfo = getViewModel().getNoteListInfo();
        final Function1<BaseResponse<AINoteListResponse>, Unit> function1 = new Function1<BaseResponse<AINoteListResponse>, Unit>() { // from class: com.tmall.campus.ainote.AINoteListFragment.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteListFragment$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: AINoteListFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteListFragment$registerDataChange$1$1", m86453f = "AINoteListFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nAINoteListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AINoteListFragment.kt\ncom/tmall/campus/ainote/AINoteListFragment$registerDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,291:1\n1#2:292\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<AINoteListResponse> $response;
                int label;
                final /* synthetic */ AINoteListFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(AINoteListFragment aINoteListFragment, BaseResponse<AINoteListResponse> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = aINoteListFragment;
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
                    AINoteListResponse.MyNoteInfo stats;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.stopRefresh();
                        Log.d("AINoteListFragment", "registerDataChange: response: " + this.$response);
                        BaseResponse<AINoteListResponse> baseResponse = this.$response;
                        if (baseResponse == null) {
                            return Unit.INSTANCE;
                        }
                        if (baseResponse.getIsSuccessful()) {
                            AINoteListResponse data = this.$response.getData();
                            if (data != null && (stats = data.getStats()) != null) {
                                FragmentActivity activity = this.this$0.getActivity();
                                AINoteListActivity aINoteListActivity = activity instanceof AINoteListActivity ? (AINoteListActivity) activity : null;
                                if (aINoteListActivity != null) {
                                    aINoteListActivity.updateStats(stats.getMyNoteCount(), stats.getTotalDurationMs());
                                }
                            }
                        } else {
                            String message = this.$response.getMessage();
                            if (message != null) {
                                ToastUtils.showToast$default(message, 0, 2, null);
                            }
                            if (this.this$0.getViewModel().hasNoteCache(this.this$0.type.ordinal())) {
                                return Unit.INSTANCE;
                            }
                            ErrorCode code = this.$response.getCode();
                            if (code != null) {
                                this.this$0.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<AINoteListResponse> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<AINoteListResponse> baseResponse) {
                CoroutineExtensionsKt.launch$default(AINoteListFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(AINoteListFragment.this, baseResponse, null), 2, (Object) null);
            }
        };
        noteListInfo.observe(this, new Observer() { // from class: com.tmall.campus.ainote.AINoteListFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AINoteListFragment.registerDataChange$lambda$6(function1, obj);
            }
        });
        MutableLiveData<LoadState> loadState = getViewModel().getLoadState();
        final Function1<LoadState, Unit> function12 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.ainote.AINoteListFragment.registerDataChange.2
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
                AINoteListFragment.this.hideLoading();
                AINoteListFragment.this.stopRefresh();
                QuickAdapterHelper quickAdapterHelper = AINoteListFragment.this.adapterHelper;
                MoreOfficialNotesFooterAdapter moreOfficialNotesFooterAdapter = null;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                Intrinsics.checkNotNull(loadState2);
                quickAdapterHelper.setTrailingLoadState(loadState2);
                MoreOfficialNotesFooterAdapter moreOfficialNotesFooterAdapter2 = AINoteListFragment.this.footerAdapter;
                if (moreOfficialNotesFooterAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerAdapter");
                } else {
                    moreOfficialNotesFooterAdapter = moreOfficialNotesFooterAdapter2;
                }
                moreOfficialNotesFooterAdapter.setVisible((loadState2 instanceof LoadState.NotLoading) && loadState2.getEndOfPaginationReached());
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.ainote.AINoteListFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AINoteListFragment.registerDataChange$lambda$7(function12, obj);
            }
        });
        final String str = "AINoteList_" + this.type.name();
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(NoteDeleteEvent.class), this, str, false, new Observer() { // from class: com.tmall.campus.ainote.AINoteListFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AINoteListFragment.registerDataChange$lambda$10(this.f$0, (NoteDeleteEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(NoteUncollectEvent.class), this, str, false, new Observer() { // from class: com.tmall.campus.ainote.AINoteListFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AINoteListFragment.registerDataChange$lambda$13(this.f$0, str, (NoteUncollectEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerDataChange$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDataChange$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataChange$lambda$10(AINoteListFragment this$0, NoteDeleteEvent noteDeleteEvent) {
        Object next;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        NoteListAdapter noteListAdapter = this$0.noteListAdapter;
        MoreOfficialNotesFooterAdapter moreOfficialNotesFooterAdapter = null;
        if (noteListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
            noteListAdapter = null;
        }
        Iterator<T> it = noteListAdapter.getItems().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Long noteId = ((AINoteItem) next).getNoteId();
            long noteId2 = noteDeleteEvent.getNoteId();
            if (noteId != null && noteId.longValue() == noteId2) {
                break;
            }
        }
        AINoteItem aINoteItem = (AINoteItem) next;
        if (aINoteItem != null) {
            NoteListAdapter noteListAdapter2 = this$0.noteListAdapter;
            if (noteListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                noteListAdapter2 = null;
            }
            noteListAdapter2.remove(aINoteItem);
            NoteListAdapter noteListAdapter3 = this$0.noteListAdapter;
            if (noteListAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                noteListAdapter3 = null;
            }
            if (noteListAdapter3.getItems().isEmpty()) {
                MoreOfficialNotesFooterAdapter moreOfficialNotesFooterAdapter2 = this$0.footerAdapter;
                if (moreOfficialNotesFooterAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerAdapter");
                } else {
                    moreOfficialNotesFooterAdapter = moreOfficialNotesFooterAdapter2;
                }
                moreOfficialNotesFooterAdapter.setVisible(false);
            }
        }
        this$0.getViewModel().removeNoteFromCache(this$0.type.ordinal(), noteDeleteEvent.getNoteId(), noteDeleteEvent.getAudioDurationMs());
    }

    public static final void registerDataChange$lambda$13(AINoteListFragment this$0, String ownerKey, NoteUncollectEvent noteUncollectEvent) {
        Object next;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ownerKey, "$ownerKey");
        Log.d("AINoteListFragment", "registerDataChange: this: " + this$0 + ", ownerKey: " + ownerKey);
        NoteListAdapter noteListAdapter = this$0.noteListAdapter;
        MoreOfficialNotesFooterAdapter moreOfficialNotesFooterAdapter = null;
        if (noteListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
            noteListAdapter = null;
        }
        Iterator<T> it = noteListAdapter.getItems().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Long id = ((AINoteItem) next).getId();
            long noteId = noteUncollectEvent.getNoteId();
            if (id != null && id.longValue() == noteId) {
                break;
            }
        }
        AINoteItem aINoteItem = (AINoteItem) next;
        if (aINoteItem != null) {
            NoteListAdapter noteListAdapter2 = this$0.noteListAdapter;
            if (noteListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                noteListAdapter2 = null;
            }
            noteListAdapter2.remove(aINoteItem);
            NoteListAdapter noteListAdapter3 = this$0.noteListAdapter;
            if (noteListAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                noteListAdapter3 = null;
            }
            if (noteListAdapter3.getItems().isEmpty()) {
                MoreOfficialNotesFooterAdapter moreOfficialNotesFooterAdapter2 = this$0.footerAdapter;
                if (moreOfficialNotesFooterAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerAdapter");
                } else {
                    moreOfficialNotesFooterAdapter = moreOfficialNotesFooterAdapter2;
                }
                moreOfficialNotesFooterAdapter.setVisible(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopRefresh() {
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout = null;
        }
        smartRefreshLayout.finishRefresh();
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteListFragment$startWork$1 */
    /* JADX INFO: compiled from: AINoteListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteListFragment$startWork$1", m86453f = "AINoteListFragment.kt", m86454i = {}, m86455l = {228}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C211491(Continuation<? super C211491> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AINoteListFragment.this.new C211491(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(AINoteListFragment.this, null, null, null, Boxing.boxInt(R.color.transparent), null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null);
                AINoteViewModel viewModel = AINoteListFragment.this.getViewModel();
                int iOrdinal = AINoteListFragment.this.type.ordinal();
                String str = AINoteListFragment.this.course;
                this.label = 1;
                if (viewModel.getNoteList(iOrdinal, str, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C211491(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteListFragment$refreshList$1 */
    /* JADX INFO: compiled from: AINoteListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteListFragment$refreshList$1", m86453f = "AINoteListFragment.kt", m86454i = {}, m86455l = {235}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C211441(Continuation<? super C211441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AINoteListFragment.this.new C211441(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteListFragment aINoteListFragment = AINoteListFragment.this;
                this.label = 1;
                if (aINoteListFragment.getNoteList(this) == coroutine_suspended) {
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

    public final void refreshList() {
        Type type = this.type;
        if (type == Type.ALL || type == Type.MINE || type == Type.FAV) {
            CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C211441(null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteListFragment$updateCourse$1 */
    /* JADX INFO: compiled from: AINoteListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteListFragment$updateCourse$1", m86453f = "AINoteListFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $course;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211511(String str, Continuation<? super C211511> continuation) {
            super(2, continuation);
            this.$course = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AINoteListFragment.this.new C211511(this.$course, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteListFragment.this.course = this.$course;
                AINoteListFragment aINoteListFragment = AINoteListFragment.this;
                this.label = 1;
                if (aINoteListFragment.getNoteList(this) == coroutine_suspended) {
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

    public final void updateCourse(@Nullable String course) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C211511(course, null), 2, (Object) null);
    }

    public final Object getNoteList(Continuation<? super Unit> continuation) {
        Object noteList = getViewModel().getNoteList(this.type.ordinal(), this.course, continuation);
        return noteList == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? noteList : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteListFragment$onLoad$1 */
    /* JADX INFO: compiled from: AINoteListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteListFragment$onLoad$1", m86453f = "AINoteListFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C211421(Continuation<? super C211421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AINoteListFragment.this.new C211421(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteViewModel viewModel = AINoteListFragment.this.getViewModel();
                int iOrdinal = AINoteListFragment.this.type.ordinal();
                String str = AINoteListFragment.this.course;
                this.label = 1;
                if (viewModel.loadMoreNoteList(iOrdinal, str, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C211421(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteListFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: AINoteListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteListFragment$onFailRetry$1", m86453f = "AINoteListFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C211411(Continuation<? super C211411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AINoteListFragment.this.new C211411(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteViewModel viewModel = AINoteListFragment.this.getViewModel();
                int iOrdinal = AINoteListFragment.this.type.ordinal();
                String str = AINoteListFragment.this.course;
                this.label = 1;
                if (viewModel.loadMoreNoteList(iOrdinal, str, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C211411(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object noteList = getViewModel().getNoteList(this.type.ordinal(), this.course, continuation);
        return noteList == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? noteList : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        NoteDetailActivity.Companion companion = NoteDetailActivity.INSTANCE;
        long editedNoteId = companion.getEditedNoteId();
        if (editedNoteId >= 0) {
            String editedNoteTitle = companion.getEditedNoteTitle();
            String editedNoteCourseName = companion.getEditedNoteCourseName();
            companion.setEditedNoteId(-1L);
            NoteListAdapter noteListAdapter = null;
            companion.setEditedNoteTitle(null);
            companion.setEditedNoteCourseName(null);
            NoteListAdapter noteListAdapter2 = this.noteListAdapter;
            if (noteListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                noteListAdapter2 = null;
            }
            Iterator<AINoteItem> it = noteListAdapter2.getItems().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                Long noteId = it.next().getNoteId();
                if (noteId != null && noteId.longValue() == editedNoteId) {
                    break;
                } else {
                    i++;
                }
            }
            int i2 = i;
            if (i2 >= 0) {
                NoteListAdapter noteListAdapter3 = this.noteListAdapter;
                if (noteListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                    noteListAdapter3 = null;
                }
                AINoteItem aINoteItem = noteListAdapter3.getItems().get(i2);
                AINoteItem aINoteItemCopy = aINoteItem.copy((67108843 & 1) != 0 ? aINoteItem.id : null, (67108843 & 2) != 0 ? aINoteItem.noteId : null, (67108843 & 4) != 0 ? aINoteItem.title : editedNoteTitle, (67108843 & 8) != 0 ? aINoteItem.summary : null, (67108843 & 16) != 0 ? aINoteItem.groupName : editedNoteCourseName, (67108843 & 32) != 0 ? aINoteItem.audioDurationMs : null, (67108843 & 64) != 0 ? aINoteItem.status : null, (67108843 & 128) != 0 ? aINoteItem.color : null, (67108843 & 256) != 0 ? aINoteItem.background : null, (67108843 & 512) != 0 ? aINoteItem.createType : null, (67108843 & 1024) != 0 ? aINoteItem.noteAttr : null, (67108843 & 2048) != 0 ? aINoteItem.sourceNickname : null, (67108843 & 4096) != 0 ? aINoteItem.sourceAvatar : null, (67108843 & 8192) != 0 ? aINoteItem.sourceHavanaIdEncrypted : null, (67108843 & 16384) != 0 ? aINoteItem.gmtCreate : null, (67108843 & 32768) != 0 ? aINoteItem.startedAt : null, (67108843 & 65536) != 0 ? aINoteItem.endedAt : null, (67108843 & 131072) != 0 ? aINoteItem.outputMp3Path : null, (67108843 & 262144) != 0 ? aINoteItem.transcriptionUrl : null, (67108843 & 524288) != 0 ? aINoteItem.autoChaptersUrl : null, (67108843 & 1048576) != 0 ? aINoteItem.summarizationUrl : null, (67108843 & 2097152) != 0 ? aINoteItem.customPromptUrl : null, (67108843 & 4194304) != 0 ? aINoteItem.isFavorited : null, (67108843 & 8388608) != 0 ? aINoteItem.collected : null, (67108843 & 16777216) != 0 ? aINoteItem.isAuthor : null, (67108843 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? aINoteItem.author : null);
                NoteListAdapter noteListAdapter4 = this.noteListAdapter;
                if (noteListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                } else {
                    noteListAdapter = noteListAdapter4;
                }
                noteListAdapter.set(i2, aINoteItemCopy);
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_ai_note_list;
    }
}
