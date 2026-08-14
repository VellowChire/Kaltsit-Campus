package com.tmall.campus.ainote;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.utils.DecryptUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MoreOfficialNotesFooterAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0017\u0018B\u0019\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ'\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007H\u0014J\u000e\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ainote/MoreOfficialNotesFooterAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "", "Lcom/tmall/campus/ainote/MoreOfficialNotesFooterAdapter$ViewHolder;", "pageName", "", "topPaddingRes", "", "(Ljava/lang/String;I)V", "onBindViewHolder", "holder", "position", "item", "(Lcom/tmall/campus/ainote/MoreOfficialNotesFooterAdapter$ViewHolder;ILkotlin/Unit;)V", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "setVisible", "visible", "", "Companion", "ViewHolder", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MoreOfficialNotesFooterAdapter extends BaseQuickAdapter<Unit, ViewHolder> {

    @NotNull
    public static final List<Unit> SINGLE_ITEM = CollectionsKt__CollectionsJVMKt.listOf(Unit.INSTANCE);

    @NotNull
    public final String pageName;
    public final int topPaddingRes;

    /* JADX WARN: Multi-variable type inference failed */
    public MoreOfficialNotesFooterAdapter() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ MoreOfficialNotesFooterAdapter(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "page_note_home" : str, (i2 & 2) != 0 ? R$dimen.dp_24 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreOfficialNotesFooterAdapter(@NotNull String pageName, int i) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.pageName = pageName;
        this.topPaddingRes = i;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_more_official_notes, parent, false);
        viewInflate.setPadding(viewInflate.getPaddingLeft(), context.getResources().getDimensionPixelSize(this.topPaddingRes), viewInflate.getPaddingRight(), viewInflate.getPaddingBottom());
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull final ViewHolder holder, int position, @Nullable Unit item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Logger logger = Logger.INSTANCE;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Logger.bindExposureTag$default(logger, itemView, BlockEnum.NOTE_OFFICIAL_NOTE_ENTRY.getBlock(), "0", null, 8, null);
        View itemView2 = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        ViewExtensionsKt.setOnThrottleClickListener(itemView2, new Function0<Unit>() { // from class: com.tmall.campus.ainote.MoreOfficialNotesFooterAdapter.onBindViewHolder.1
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
                Logger.viewClick$default(Logger.INSTANCE, MoreOfficialNotesFooterAdapter.this.pageName, BlockEnum.NOTE_OFFICIAL_NOTE_ENTRY.getBlock(), null, 4, null);
                String stringConfig = ConfigUtils.readStringConfig("official_notes_uid", "");
                if (StringsKt__StringsJVMKt.isBlank(stringConfig)) {
                    return;
                }
                ((Request) ((Request) DRouter.build("/user/profile").putExtra("uid", DecryptUtil.INSTANCE.encryptUserId(stringConfig))).putExtra("tabType", "3")).start(holder.itemView.getContext());
            }
        });
    }

    public final void setVisible(boolean visible) {
        List<Unit> listEmptyList = visible ? SINGLE_ITEM : CollectionsKt__CollectionsKt.emptyList();
        if (getItems() == listEmptyList || getItems().size() == listEmptyList.size()) {
            return;
        }
        submitList(listEmptyList);
    }

    /* JADX INFO: compiled from: MoreOfficialNotesFooterAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/ainote/MoreOfficialNotesFooterAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            ImageView imageView = (ImageView) itemView.findViewById(R$id.iv_more_official_icon);
            Intrinsics.checkNotNull(imageView);
            ImageViewExtensionsKt.load(imageView, ConfigUtils.readStringConfig("official_notes_avatar", ""), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
    }
}
