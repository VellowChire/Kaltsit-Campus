package com.tmall.campus.profile.p1496ui.profilepost;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.NoteListAdapter;
import com.tmall.campus.ainote.R$string;
import com.tmall.campus.ainote.api.AINoteRepository;
import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.ainote.bean.DeleteResponse;
import com.tmall.campus.ainote.bean.NoteDeleteEvent;
import com.tmall.campus.ainote.bean.NoteUncollectEvent;
import com.tmall.campus.ainote.detail.NoteDetailMoreDialog;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.profile.R$drawable;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.bean.ProfilePostInfo;
import com.tmall.campus.profile.enums.ProfileTabType;
import com.tmall.campus.profile.p1496ui.profilepost.ProfilePostFragment;
import com.tmall.campus.profile.p1496ui.widget.ProfileFragmentStateView;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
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
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileNoteFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0001RB\u0007¢\u0006\u0004\bQ\u0010\u0010J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0010J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0010J\u0018\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*H\u0096@¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010\u0010J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0010J\u0011\u00100\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0005¢\u0006\u0004\b2\u0010\u0010R\u0018\u00103\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR(\u0010N\u001a\u0004\u0018\u00010%2\b\u0010M\u001a\u0004\u0018\u00010%8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bN\u0010;\u001a\u0004\bO\u00101R\u0014\u0010P\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010L¨\u0006S"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfileNoteFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "initRecyclerView", "(Landroid/content/Context;)V", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "item", "showNoteMoreDialog", "(Lcom/tmall/campus/ainote/bean/AINoteItem;)V", "deleteNote", "performDeleteNote", "unCollectNote", "registerDataChange", "()V", "Lcom/tmall/campus/profile/bean/ProfilePostInfo;", "profilePostInfo", "updateView", "(Lcom/tmall/campus/profile/bean/ProfilePostInfo;)V", "updateAdapterData", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnPostCountChangeListener;", "listener", "setOnPostCountChangeListener", "(Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnPostCountChangeListener;)V", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnDataUpdateListener;", "setOnDataUpdateListener", "(Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnDataUpdateListener;)V", "", "getFragmentLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "Landroid/view/View;", "contentView", "initView", "(Landroid/view/View;)V", "", "groupName", "filterByCourse", "(Ljava/lang/String;)V", "startWork", "", "force", "refresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onLoad", "onFailRetry", "getPageName", "()Ljava/lang/String;", "resetAndRefresh", "onPostCountChangeListener", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnPostCountChangeListener;", "onDataUpdateListener", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnDataUpdateListener;", "Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", "locationInfo", "Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", "homepageHavanaId", "Ljava/lang/String;", "Landroidx/recyclerview/widget/RecyclerView;", "rvNote", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/tmall/campus/ainote/NoteListAdapter;", "noteListAdapter", "Lcom/tmall/campus/ainote/NoteListAdapter;", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostViewModel;", "profilePostViewModel$delegate", "Lkotlin/Lazy;", "getProfilePostViewModel", "()Lcom/tmall/campus/profile/ui/profilepost/ProfilePostViewModel;", "profilePostViewModel", "noteCount", "I", "<set-?>", "selectedGroup", "getSelectedGroup", "margin44", "<init>", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ProfileNoteFragment extends BaseFragment implements TrailingLoadStateAdapter.OnTrailingListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;

    @Nullable
    public String homepageHavanaId;

    @Nullable
    public ProfilePostInfo.ProfileLocationInfo locationInfo;
    public int noteCount;
    public NoteListAdapter noteListAdapter;

    @Nullable
    public ProfilePostFragment.OnDataUpdateListener onDataUpdateListener;

    @Nullable
    public ProfilePostFragment.OnPostCountChangeListener onPostCountChangeListener;
    public RecyclerView rvNote;

    @Nullable
    public String selectedGroup;

    /* JADX INFO: renamed from: profilePostViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy profilePostViewModel = LazyKt__LazyJVMKt.lazy(new Function0<ProfilePostViewModel>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$profilePostViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ProfilePostViewModel invoke() {
            return (ProfilePostViewModel) new ViewModelProvider(this.this$0).get(ProfilePostViewModel.class);
        }
    });
    public final int margin44 = (int) Resource.getDimens(R$dimen.dp_44);

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProfilePostViewModel getProfilePostViewModel() {
        return (ProfilePostViewModel) this.profilePostViewModel.getValue();
    }

    /* JADX INFO: compiled from: ProfileNoteFragment.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfileNoteFragment$Companion;", "", "()V", "KEY_LOCATION", "", "PAGE_SIZE", "", "newInstance", "Lcom/tmall/campus/profile/ui/profilepost/ProfileNoteFragment;", "locationInfo", "Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", "havanaId", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ProfileNoteFragment newInstance(@NotNull ProfilePostInfo.ProfileLocationInfo locationInfo, @Nullable String havanaId) {
            Intrinsics.checkNotNullParameter(locationInfo, "locationInfo");
            ProfileNoteFragment profileNoteFragment = new ProfileNoteFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("community_location_info", locationInfo);
            bundle.putString("uid", havanaId);
            profileNoteFragment.setArguments(bundle);
            return profileNoteFragment;
        }
    }

    public final void setOnPostCountChangeListener(@Nullable ProfilePostFragment.OnPostCountChangeListener listener) {
        this.onPostCountChangeListener = listener;
    }

    public final void setOnDataUpdateListener(@Nullable ProfilePostFragment.OnDataUpdateListener listener) {
        this.onDataUpdateListener = listener;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_profile_note;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("community_location_info") : null;
        this.locationInfo = serializable instanceof ProfilePostInfo.ProfileLocationInfo ? (ProfilePostInfo.ProfileLocationInfo) serializable : null;
        Bundle arguments2 = getArguments();
        this.homepageHavanaId = arguments2 != null ? arguments2.getString("uid") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_note);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvNote = (RecyclerView) viewFindViewById;
        setLoadingBgColor(R.color.transparent);
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        initRecyclerView(context);
        registerDataChange();
    }

    private final void initRecyclerView(Context context) {
        NoteListAdapter noteListAdapter = new NoteListAdapter();
        this.noteListAdapter = noteListAdapter;
        noteListAdapter.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$$ExternalSyntheticLambda1
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                return ProfileNoteFragment.initRecyclerView$lambda$1(this.f$0, baseQuickAdapter, view, i);
            }
        });
        NoteListAdapter noteListAdapter2 = this.noteListAdapter;
        QuickAdapterHelper quickAdapterHelper = null;
        if (noteListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
            noteListAdapter2 = null;
        }
        this.adapterHelper = new QuickAdapterHelper.Builder(noteListAdapter2).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false, 1, null)).setTrailingLoadStateAdapter(this).build();
        RecyclerView recyclerView = this.rvNote;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvNote");
            recyclerView = null;
        }
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        recyclerView.setAdapter(quickAdapterHelper.getMAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$initRecyclerView$2$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (this.this$0.noteCount == 0 || childAdapterPosition != state.getItemCount() - 1) {
                    return;
                }
                outRect.bottom = this.this$0.margin44;
            }
        });
    }

    public static final boolean initRecyclerView$lambda$1(ProfileNoteFragment this$0, BaseQuickAdapter adapter, View view, int i) {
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

    private final void showNoteMoreDialog(final AINoteItem item) {
        Integer createType = item.getCreateType();
        boolean z = createType != null && createType.intValue() == 2;
        NoteDetailMoreDialog onFavoriteClickListener = new NoteDetailMoreDialog().setIsAuthor(Boolean.valueOf(!z)).setCollected(z ? Boolean.TRUE : null).setShowBackground(false).setOnDeleteClickListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment.showNoteMoreDialog.1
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
                ProfileNoteFragment.this.deleteNote(item);
            }
        }).setOnFavoriteClickListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment.showNoteMoreDialog.2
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
                ProfileNoteFragment.this.unCollectNote(item);
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        onFavoriteClickListener.show(childFragmentManager, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteNote(final AINoteItem item) {
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.note_detail_delete_confirm_title), Resource.getString(R$string.note_detail_delete_confirm_content), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_positive_text), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_negative_text));
        normalConfirmDialogNewInstance.setContentGravity(GravityCompat.START);
        ConfirmDialog onDismissListener = normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment.deleteNote.2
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
                    ProfileNoteFragment.this.performDeleteNote(item);
                }
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        onDismissListener.show(childFragmentManager, (String) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$performDeleteNote$1 */
    /* JADX INFO: compiled from: ProfileNoteFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$performDeleteNote$1", m86453f = "ProfileNoteFragment.kt", m86454i = {0}, m86455l = {148}, m86456m = "invokeSuspend", m86457n = {"noteId"}, m86458s = {"J$0"})
    public static final class C227211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AINoteItem $item;
        long J$0;
        int label;
        final /* synthetic */ ProfileNoteFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227211(AINoteItem aINoteItem, ProfileNoteFragment profileNoteFragment, Continuation<? super C227211> continuation) {
            super(2, continuation);
            this.$item = aINoteItem;
            this.this$0 = profileNoteFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C227211(this.$item, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objDeleteNote;
            long j;
            DeleteResponse deleteResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Long noteId = this.$item.getNoteId();
                if (noteId == null) {
                    return Unit.INSTANCE;
                }
                long jLongValue = noteId.longValue();
                AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
                this.J$0 = jLongValue;
                this.label = 1;
                objDeleteNote = aINoteRepository.deleteNote(jLongValue, this);
                if (objDeleteNote == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jLongValue;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = this.J$0;
                ResultKt.throwOnFailure(obj);
                j = j2;
                objDeleteNote = obj;
            }
            BaseResponse baseResponse = (BaseResponse) objDeleteNote;
            NoteListAdapter noteListAdapter = null;
            if (baseResponse != null && (deleteResponse = (DeleteResponse) baseResponse.getData()) != null && Intrinsics.areEqual(deleteResponse.getSuccess(), Boxing.boxBoolean(true))) {
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new NoteDeleteEvent(j, 0L, 2, null), false, false, 4, null);
                ToastUtils.showToast$default(Resource.getString(R$string.note_delete_success), 0, 2, null);
                NoteListAdapter noteListAdapter2 = this.this$0.noteListAdapter;
                if (noteListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                } else {
                    noteListAdapter = noteListAdapter2;
                }
                noteListAdapter.remove(this.$item);
            } else {
                ToastUtils.showToast$default(Resource.getString(R$string.note_operate_failed), 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performDeleteNote(AINoteItem item) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227211(item, this, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$unCollectNote$1 */
    /* JADX INFO: compiled from: ProfileNoteFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$unCollectNote$1", m86453f = "ProfileNoteFragment.kt", m86454i = {0}, m86455l = {162}, m86456m = "invokeSuspend", m86457n = {DXMsgConstant.DX_MSG_TARGET_ID}, m86458s = {"J$0"})
    public static final class C227271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AINoteItem $item;
        long J$0;
        int label;
        final /* synthetic */ ProfileNoteFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227271(AINoteItem aINoteItem, ProfileNoteFragment profileNoteFragment, Continuation<? super C227271> continuation) {
            super(2, continuation);
            this.$item = aINoteItem;
            this.this$0 = profileNoteFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C227271(this.$item, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            long j;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Long id = this.$item.getId();
                if (id == null) {
                    return Unit.INSTANCE;
                }
                long jLongValue = id.longValue();
                AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
                this.J$0 = jLongValue;
                this.label = 1;
                obj = aINoteRepository.unCollectNote(jLongValue, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jLongValue;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            NoteListAdapter noteListAdapter = null;
            if (baseResponse != null && baseResponse.getIsSuccessful()) {
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new NoteUncollectEvent(j), false, false, 4, null);
                ToastUtils.showToast$default(Resource.getString(R$string.note_uncollect_success), 0, 2, null);
                NoteListAdapter noteListAdapter2 = this.this$0.noteListAdapter;
                if (noteListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                } else {
                    noteListAdapter = noteListAdapter2;
                }
                noteListAdapter.remove(this.$item);
            } else {
                ToastUtils.showToast$default(Resource.getString(R$string.note_operate_failed), 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unCollectNote(AINoteItem item) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227271(item, this, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$filterByCourse$1 */
    /* JADX INFO: compiled from: ProfileNoteFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$filterByCourse$1", m86453f = "ProfileNoteFragment.kt", m86454i = {}, m86455l = {177}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227181(Continuation<? super C227181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfileNoteFragment.this.new C227181(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfileNoteFragment.this.getProfilePostViewModel().reset();
                ProfileNoteFragment profileNoteFragment = ProfileNoteFragment.this;
                this.label = 1;
                if (profileNoteFragment.refresh(true, this) == coroutine_suspended) {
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

    public final void filterByCourse(@Nullable String groupName) {
        this.selectedGroup = groupName;
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227181(null), 2, (Object) null);
    }

    private final void registerDataChange() {
        MutableLiveData<BaseResponse<ProfilePostInfo>> profilePostInfo = getProfilePostViewModel().getProfilePostInfo();
        final Function1<BaseResponse<ProfilePostInfo>, Unit> function1 = new Function1<BaseResponse<ProfilePostInfo>, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: ProfileNoteFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$registerDataChange$1$1", m86453f = "ProfileNoteFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nProfileNoteFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileNoteFragment.kt\ncom/tmall/campus/profile/ui/profilepost/ProfileNoteFragment$registerDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,281:1\n1#2:282\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<ProfilePostInfo> $response;
                int label;
                final /* synthetic */ ProfileNoteFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseResponse<ProfilePostInfo> baseResponse, ProfileNoteFragment profileNoteFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$response = baseResponse;
                    this.this$0 = profileNoteFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$response, this.this$0, continuation);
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
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    BaseResponse<ProfilePostInfo> baseResponse = this.$response;
                    QuickAdapterHelper quickAdapterHelper = null;
                    NoteListAdapter noteListAdapter = null;
                    if (baseResponse == null) {
                        NoteListAdapter noteListAdapter2 = this.this$0.noteListAdapter;
                        if (noteListAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                        } else {
                            noteListAdapter = noteListAdapter2;
                        }
                        noteListAdapter.setStateViewEnable(true);
                        return Unit.INSTANCE;
                    }
                    if (!baseResponse.getIsSuccessful()) {
                        NoteListAdapter noteListAdapter3 = this.this$0.noteListAdapter;
                        if (noteListAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                            noteListAdapter3 = null;
                        }
                        noteListAdapter3.setStateViewEnable(true);
                        String message = this.$response.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                        QuickAdapterHelper quickAdapterHelper2 = this.this$0.adapterHelper;
                        if (quickAdapterHelper2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                        } else {
                            quickAdapterHelper = quickAdapterHelper2;
                        }
                        quickAdapterHelper.setTrailingLoadState(new LoadState.Error(new RuntimeException()));
                    } else {
                        ProfilePostInfo data = this.$response.getData();
                        if (data != null) {
                            this.this$0.updateView(data);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<ProfilePostInfo> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<ProfilePostInfo> baseResponse) {
                CoroutineExtensionsKt.launch$default(ProfileNoteFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(baseResponse, ProfileNoteFragment.this, null), 2, (Object) null);
            }
        };
        profilePostInfo.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProfileNoteFragment.registerDataChange$lambda$4(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDataChange$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateView(ProfilePostInfo profilePostInfo) {
        List<AINoteItem> notes;
        String string;
        Integer intOrNull;
        NoteListAdapter noteListAdapter = this.noteListAdapter;
        QuickAdapterHelper quickAdapterHelper = null;
        if (noteListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
            noteListAdapter = null;
        }
        noteListAdapter.setStateViewEnable(true);
        String strIsOneself = profilePostInfo.isOneself();
        String noteCount = profilePostInfo.getNoteCount();
        this.noteCount = (noteCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(noteCount)) == null) ? 0 : intOrNull.intValue();
        ProfilePostFragment.OnDataUpdateListener onDataUpdateListener = this.onDataUpdateListener;
        if (onDataUpdateListener != null) {
            onDataUpdateListener.onDataUpdated(profilePostInfo);
        }
        if (this.noteCount == 0 && ((notes = profilePostInfo.getNotes()) == null || notes.isEmpty())) {
            if (strIsOneself == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.FALSE)) {
                string = Resource.getString(com.tmall.campus.profile.R$string.oneself_no_note);
            } else {
                string = Resource.getString(com.tmall.campus.profile.R$string.other_no_note);
            }
            String str = string;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                NoteListAdapter noteListAdapter2 = this.noteListAdapter;
                if (noteListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                    noteListAdapter2 = null;
                }
                noteListAdapter2.setStateViewLayout(new ProfileFragmentStateView(activity, R$drawable.ic_data_empty, str, null, 8, null));
            }
            QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
            if (quickAdapterHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            } else {
                quickAdapterHelper = quickAdapterHelper2;
            }
            quickAdapterHelper.setTrailingLoadState(LoadState.None.INSTANCE);
            return;
        }
        updateAdapterData(profilePostInfo);
    }

    private final void updateAdapterData(ProfilePostInfo profilePostInfo) {
        Integer intOrNull;
        String noteCount = profilePostInfo.getNoteCount();
        this.noteCount = (noteCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(noteCount)) == null) ? 0 : intOrNull.intValue();
        List<AINoteItem> notes = profilePostInfo.getNotes();
        QuickAdapterHelper quickAdapterHelper = null;
        List listFilterNotNull = notes != null ? CollectionsKt___CollectionsKt.filterNotNull(notes) : null;
        List list = listFilterNotNull;
        if (list != null && !list.isEmpty()) {
            if (getProfilePostViewModel().isFirstPage()) {
                NoteListAdapter noteListAdapter = this.noteListAdapter;
                if (noteListAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                    noteListAdapter = null;
                }
                noteListAdapter.submitList(listFilterNotNull);
            } else {
                NoteListAdapter noteListAdapter2 = this.noteListAdapter;
                if (noteListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                    noteListAdapter2 = null;
                }
                noteListAdapter2.addAll(list);
            }
            getProfilePostViewModel().nextPage();
            QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
            if (quickAdapterHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            } else {
                quickAdapterHelper = quickAdapterHelper2;
            }
            quickAdapterHelper.setTrailingLoadState(new LoadState.NotLoading(false));
            return;
        }
        if (getProfilePostViewModel().isFirstPage()) {
            NoteListAdapter noteListAdapter3 = this.noteListAdapter;
            if (noteListAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteListAdapter");
                noteListAdapter3 = null;
            }
            noteListAdapter3.submitList(CollectionsKt__CollectionsKt.emptyList());
            QuickAdapterHelper quickAdapterHelper3 = this.adapterHelper;
            if (quickAdapterHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            } else {
                quickAdapterHelper = quickAdapterHelper3;
            }
            quickAdapterHelper.setTrailingLoadState(LoadState.None.INSTANCE);
            return;
        }
        QuickAdapterHelper quickAdapterHelper4 = this.adapterHelper;
        if (quickAdapterHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper4;
        }
        quickAdapterHelper.setTrailingLoadState(new LoadState.NotLoading(true));
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$startWork$1 */
    /* JADX INFO: compiled from: ProfileNoteFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$startWork$1", m86453f = "ProfileNoteFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227261(Continuation<? super C227261> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfileNoteFragment.this.new C227261(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfileNoteFragment profileNoteFragment = ProfileNoteFragment.this;
                this.label = 1;
                if (profileNoteFragment.refresh(true, this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227261(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) throws UnsupportedEncodingException {
        Object objRefreshPost = getProfilePostViewModel().refreshPost(getProfilePostViewModel().getPage(), 10, this.homepageHavanaId, getProfilePostViewModel().getCurPageCursor(), ProfileTabType.PROFILE_NOTE.getType(), this.selectedGroup, continuation);
        return objRefreshPost == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRefreshPost : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$onLoad$1 */
    /* JADX INFO: compiled from: ProfileNoteFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$onLoad$1", m86453f = "ProfileNoteFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227201(Continuation<? super C227201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfileNoteFragment.this.new C227201(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfileNoteFragment profileNoteFragment = ProfileNoteFragment.this;
                this.label = 1;
                if (profileNoteFragment.refresh(false, this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227201(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: ProfileNoteFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$onFailRetry$1", m86453f = "ProfileNoteFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227191(Continuation<? super C227191> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfileNoteFragment.this.new C227191(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfileNoteFragment profileNoteFragment = ProfileNoteFragment.this;
                this.label = 1;
                if (profileNoteFragment.refresh(false, this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227191(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$resetAndRefresh$1 */
    /* JADX INFO: compiled from: ProfileNoteFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfileNoteFragment$resetAndRefresh$1", m86453f = "ProfileNoteFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_READ_MODE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227231(Continuation<? super C227231> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfileNoteFragment.this.new C227231(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProfileNoteFragment.this.getProfilePostViewModel().reset();
                ProfileNoteFragment profileNoteFragment = ProfileNoteFragment.this;
                this.label = 1;
                if (profileNoteFragment.refresh(true, this) == coroutine_suspended) {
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

    public final void resetAndRefresh() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C227231(null), 2, (Object) null);
    }
}
