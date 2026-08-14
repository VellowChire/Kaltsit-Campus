package com.tmall.campus.ainote;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.google.android.material.imageview.ShapeableImageView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.NoteListAdapter;
import com.tmall.campus.ainote.audio.AudioTransRepository;
import com.tmall.campus.ainote.audio.TranscriptSegmentKt;
import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.route.Router;
import com.tmall.campus.utils.TimeUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoteListAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0011\u0012B\u0005¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u000b\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0014¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/ainote/NoteListAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "Lcom/tmall/campus/ainote/NoteListAdapter$ViewHolder;", "()V", "onBindViewHolder", "", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "Companion", "ViewHolder", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNoteListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoteListAdapter.kt\ncom/tmall/campus/ainote/NoteListAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public final class NoteListAdapter extends BaseQuickAdapter<AINoteItem, ViewHolder> {
    public static final int dp2 = (int) Resource.getDimens(R$dimen.dp_2);

    public NoteListAdapter() {
        super(null, 1, null);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_ai_note, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull final ViewHolder holder, final int position, @Nullable final AINoteItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bindData(item);
        }
        holder.setDividerVisible(position < getItemCount() - 1);
        if (item != null) {
            Logger logger = Logger.INSTANCE;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            logger.bindExposureTag(itemView, BlockEnum.NOTE_LIST_CARD.getBlock(), "tmindex" + position, UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(position), item));
        }
        final View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tmall.campus.ainote.NoteListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NoteListAdapter.onBindViewHolder$lambda$2(item, holder, view);
            }
        };
        View itemView2 = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        ViewExtensionsKt.setOnThrottleClickListener(itemView2, new Function0<Unit>() { // from class: com.tmall.campus.ainote.NoteListAdapter.onBindViewHolder.3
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
                Map<String, String> argsData;
                Logger logger2 = Logger.INSTANCE;
                String block = BlockEnum.NOTE_LIST_CARD.getBlock();
                AINoteItem aINoteItem = item;
                if (aINoteItem != null) {
                    argsData = UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(position), aINoteItem);
                } else {
                    argsData = null;
                }
                logger2.viewClick("page_note_home", block, argsData);
                onClickListener.onClick(holder.itemView);
            }
        });
        holder.setNonOfficialClickListener(item, onClickListener);
    }

    public static final void onBindViewHolder$lambda$2(AINoteItem aINoteItem, ViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(holder, "$holder");
        if (aINoteItem == null) {
            return;
        }
        if (Intrinsics.areEqual(aINoteItem.getStatus(), "STREAMING") && AudioTransRepository.INSTANCE.isSessionActive()) {
            Router.INSTANCE.navigation(holder.itemView.getContext(), "/ainote/recording", new Pair[0]);
        } else {
            Router.navigation$default(Router.INSTANCE, holder.itemView.getContext(), "/ainote/detail", BundleKt.bundleOf(TuplesKt.m86450to("noteId", String.valueOf(aINoteItem.getNoteId())), TuplesKt.m86450to("title", aINoteItem.getTitle())), null, 8, null);
        }
    }

    /* JADX INFO: compiled from: NoteListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002J\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$J\u0018\u0010%\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010&\u001a\u00020'J\b\u0010(\u001a\u00020\u001cH\u0002J\b\u0010)\u001a\u00020\u001cH\u0002J\u0010\u0010*\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010+\u001a\u00020\u001cH\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0007*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0007*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0007*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0007*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0007*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u0007*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/ainote/NoteListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/ainote/NoteListAdapter;Landroid/view/View;)V", "clOfficialTag", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "ivAvatar", "Lcom/google/android/material/imageview/ShapeableImageView;", "ivTranslating", "Landroid/widget/ImageView;", "llStatus", "Landroid/widget/LinearLayout;", "llTranslating", "rotateAnimator", "Landroid/animation/ObjectAnimator;", "tvAudioDuration", "Landroid/widget/TextView;", "tvContent", "tvCourse", "tvProfileName", "tvRecording", "tvTime", "tvTitle", "vDivider", "vTag", "bindData", "", "item", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "formatGmtCreate", "", AtomString.ATOM_raw, "setDividerVisible", "visible", "", "setNonOfficialClickListener", "fallback", "Landroid/view/View$OnClickListener;", "startRotateAnimation", "stopRotateAnimation", "updateNoteStatus", "updateStatusVisibility", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nNoteListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoteListAdapter.kt\ncom/tmall/campus/ainote/NoteListAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,221:1\n1#2:222\n252#3:223\n252#3:224\n252#3:225\n252#3:226\n252#3:227\n*S KotlinDebug\n*F\n+ 1 NoteListAdapter.kt\ncom/tmall/campus/ainote/NoteListAdapter$ViewHolder\n*L\n149#1:223\n150#1:224\n151#1:225\n152#1:226\n153#1:227\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final ConstraintLayout clOfficialTag;
        public final ShapeableImageView ivAvatar;
        public final ImageView ivTranslating;
        public final LinearLayout llStatus;
        public final LinearLayout llTranslating;

        @Nullable
        public ObjectAnimator rotateAnimator;
        public final /* synthetic */ NoteListAdapter this$0;
        public final TextView tvAudioDuration;
        public final TextView tvContent;
        public final TextView tvCourse;
        public final TextView tvProfileName;
        public final TextView tvRecording;
        public final TextView tvTime;
        public final TextView tvTitle;
        public final View vDivider;
        public final View vTag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull NoteListAdapter noteListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = noteListAdapter;
            this.tvTitle = (TextView) itemView.findViewById(R$id.tv_title);
            this.tvCourse = (TextView) itemView.findViewById(R$id.tv_course);
            this.clOfficialTag = (ConstraintLayout) itemView.findViewById(R$id.cl_official_badge);
            this.tvTime = (TextView) itemView.findViewById(R$id.tv_time);
            this.tvContent = (TextView) itemView.findViewById(R$id.tv_content);
            this.ivAvatar = (ShapeableImageView) itemView.findViewById(R$id.iv_avatar);
            this.tvProfileName = (TextView) itemView.findViewById(R$id.tv_profile_name);
            this.vTag = itemView.findViewById(R$id.v_tag);
            this.llStatus = (LinearLayout) itemView.findViewById(R$id.ll_status);
            this.tvAudioDuration = (TextView) itemView.findViewById(R$id.tv_audio_duration);
            this.tvRecording = (TextView) itemView.findViewById(R$id.tv_recording);
            this.llTranslating = (LinearLayout) itemView.findViewById(R$id.ll_translating);
            this.ivTranslating = (ImageView) itemView.findViewById(R$id.iv_translating);
            this.vDivider = itemView.findViewById(R$id.v_divider);
        }

        public final void setDividerVisible(boolean visible) {
            this.vDivider.setVisibility(visible ? 0 : 8);
        }

        public final void setNonOfficialClickListener(@Nullable AINoteItem item, @NotNull View.OnClickListener fallback) {
            Intrinsics.checkNotNullParameter(fallback, "fallback");
            if (Intrinsics.areEqual(item != null ? item.getNoteAttr() : null, "OFFICIAL")) {
                return;
            }
            this.ivAvatar.setOnClickListener(fallback);
            this.tvProfileName.setOnClickListener(fallback);
        }

        public final void bindData(@NotNull final AINoteItem item) {
            Unit unit;
            Unit unit2;
            String sourceHavanaIdEncrypted;
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView = this.tvTitle;
            String title = item.getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            TextView textView2 = this.tvCourse;
            String groupName = item.getGroupName();
            if (groupName == null) {
                groupName = "";
            }
            textView2.setText(groupName);
            TextView textView3 = this.tvProfileName;
            String sourceNickname = item.getSourceNickname();
            textView3.setText(sourceNickname != null ? sourceNickname : "");
            this.tvTime.setText(formatGmtCreate(item.getGmtCreate()));
            if (Intrinsics.areEqual(item.getNoteAttr(), "OFFICIAL")) {
                ConstraintLayout clOfficialTag = this.clOfficialTag;
                Intrinsics.checkNotNullExpressionValue(clOfficialTag, "clOfficialTag");
                ViewExtensionsKt.visible(clOfficialTag);
            } else {
                ConstraintLayout clOfficialTag2 = this.clOfficialTag;
                Intrinsics.checkNotNullExpressionValue(clOfficialTag2, "clOfficialTag");
                ViewExtensionsKt.gone(clOfficialTag2);
            }
            String summary = item.getSummary();
            Unit unit3 = null;
            if (summary == null || !(!StringsKt__StringsJVMKt.isBlank(summary))) {
                summary = null;
            }
            if (summary != null) {
                TextView tvContent = this.tvContent;
                Intrinsics.checkNotNullExpressionValue(tvContent, "tvContent");
                ViewExtensionsKt.visible(tvContent);
                this.tvContent.setText(summary);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                TextView tvContent2 = this.tvContent;
                Intrinsics.checkNotNullExpressionValue(tvContent2, "tvContent");
                ViewExtensionsKt.gone(tvContent2);
            }
            String sourceAvatar = item.getSourceAvatar();
            if (sourceAvatar != null) {
                ShapeableImageView ivAvatar = this.ivAvatar;
                Intrinsics.checkNotNullExpressionValue(ivAvatar, "ivAvatar");
                ViewExtensionsKt.visible(ivAvatar);
                ShapeableImageView ivAvatar2 = this.ivAvatar;
                Intrinsics.checkNotNullExpressionValue(ivAvatar2, "ivAvatar");
                ImageViewExtensionsKt.load(ivAvatar2, sourceAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                ShapeableImageView ivAvatar3 = this.ivAvatar;
                Intrinsics.checkNotNullExpressionValue(ivAvatar3, "ivAvatar");
                ViewExtensionsKt.gone(ivAvatar3);
            }
            View view = this.vTag;
            Resource resource = Resource.INSTANCE;
            view.setBackgroundTintList(ColorStateList.valueOf(resource.safeParseColor(item.getColor(), resource.getColor(com.tmall.campus.p1499ui.R$color.color_FF485E))));
            String sourceNickname2 = item.getSourceNickname();
            if (sourceNickname2 == null || sourceNickname2.length() <= 0) {
                sourceNickname2 = null;
            }
            if (sourceNickname2 != null) {
                TextView tvProfileName = this.tvProfileName;
                Intrinsics.checkNotNullExpressionValue(tvProfileName, "tvProfileName");
                ViewExtensionsKt.visible(tvProfileName);
                this.tvProfileName.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.ai_note_source, sourceNickname2));
                unit3 = Unit.INSTANCE;
            }
            if (unit3 == null) {
                TextView tvProfileName2 = this.tvProfileName;
                Intrinsics.checkNotNullExpressionValue(tvProfileName2, "tvProfileName");
                ViewExtensionsKt.gone(tvProfileName2);
            }
            if (Intrinsics.areEqual(item.getNoteAttr(), "OFFICIAL") && (sourceHavanaIdEncrypted = item.getSourceHavanaIdEncrypted()) != null && !StringsKt__StringsJVMKt.isBlank(sourceHavanaIdEncrypted)) {
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tmall.campus.ainote.NoteListAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        NoteListAdapter.ViewHolder.bindData$lambda$6$lambda$5(item, view2);
                    }
                };
                this.ivAvatar.setOnClickListener(onClickListener);
                this.tvProfileName.setOnClickListener(onClickListener);
            }
            updateNoteStatus(item);
            updateStatusVisibility();
        }

        public static final void bindData$lambda$6$lambda$5(AINoteItem this_run, View view) {
            Intrinsics.checkNotNullParameter(this_run, "$this_run");
            Logger.viewClick$default(Logger.INSTANCE, "page_note_home", BlockEnum.NOTE_OFFICIAL_NOTE_AVATAR.getBlock(), null, 4, null);
            ((Request) ((Request) DRouter.build("/user/profile").putExtra("uid", this_run.getSourceHavanaIdEncrypted())).putExtra("tabType", "3")).start(view.getContext());
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void updateStatusVisibility() {
            boolean z;
            TextView tvAudioDuration = this.tvAudioDuration;
            Intrinsics.checkNotNullExpressionValue(tvAudioDuration, "tvAudioDuration");
            if (tvAudioDuration.getVisibility() == 0) {
                z = true;
            } else {
                TextView tvRecording = this.tvRecording;
                Intrinsics.checkNotNullExpressionValue(tvRecording, "tvRecording");
                if (tvRecording.getVisibility() != 0) {
                    LinearLayout llTranslating = this.llTranslating;
                    Intrinsics.checkNotNullExpressionValue(llTranslating, "llTranslating");
                    if (llTranslating.getVisibility() != 0) {
                        ShapeableImageView ivAvatar = this.ivAvatar;
                        Intrinsics.checkNotNullExpressionValue(ivAvatar, "ivAvatar");
                        if (ivAvatar.getVisibility() != 0) {
                            TextView tvProfileName = this.tvProfileName;
                            Intrinsics.checkNotNullExpressionValue(tvProfileName, "tvProfileName");
                            if (tvProfileName.getVisibility() != 0) {
                                z = false;
                            }
                        }
                    }
                }
            }
            this.llStatus.setVisibility(z ? 0 : 8);
        }

        public final void startRotateAnimation() {
            stopRotateAnimation();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ivTranslating, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.start();
            this.rotateAnimator = objectAnimatorOfFloat;
        }

        public final void stopRotateAnimation() {
            ObjectAnimator objectAnimator = this.rotateAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this.rotateAnimator = null;
            this.ivTranslating.setRotation(0.0f);
        }

        public final void updateNoteStatus(AINoteItem item) {
            String status = item.getStatus();
            if (status != null) {
                int iHashCode = status.hashCode();
                if (iHashCode == -1823987646) {
                    if (status.equals("STREAMING")) {
                        TextView tvRecording = this.tvRecording;
                        Intrinsics.checkNotNullExpressionValue(tvRecording, "tvRecording");
                        ViewExtensionsKt.visible(tvRecording);
                        this.tvRecording.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_ai_note_recording, 0, 0, 0);
                        this.tvRecording.setCompoundDrawablePadding(NoteListAdapter.dp2);
                        LinearLayout llTranslating = this.llTranslating;
                        Intrinsics.checkNotNullExpressionValue(llTranslating, "llTranslating");
                        ViewExtensionsKt.gone(llTranslating);
                        TextView tvAudioDuration = this.tvAudioDuration;
                        Intrinsics.checkNotNullExpressionValue(tvAudioDuration, "tvAudioDuration");
                        ViewExtensionsKt.gone(tvAudioDuration);
                        stopRotateAnimation();
                        return;
                    }
                    return;
                }
                if (iHashCode != 2104194) {
                    if (iHashCode == 1093756649 && status.equals("ANALYZING")) {
                        TextView tvRecording2 = this.tvRecording;
                        Intrinsics.checkNotNullExpressionValue(tvRecording2, "tvRecording");
                        ViewExtensionsKt.gone(tvRecording2);
                        LinearLayout llTranslating2 = this.llTranslating;
                        Intrinsics.checkNotNullExpressionValue(llTranslating2, "llTranslating");
                        ViewExtensionsKt.visible(llTranslating2);
                        TextView tvAudioDuration2 = this.tvAudioDuration;
                        Intrinsics.checkNotNullExpressionValue(tvAudioDuration2, "tvAudioDuration");
                        ViewExtensionsKt.gone(tvAudioDuration2);
                        startRotateAnimation();
                        return;
                    }
                    return;
                }
                if (status.equals("DONE")) {
                    TextView tvRecording3 = this.tvRecording;
                    Intrinsics.checkNotNullExpressionValue(tvRecording3, "tvRecording");
                    ViewExtensionsKt.gone(tvRecording3);
                    LinearLayout llTranslating3 = this.llTranslating;
                    Intrinsics.checkNotNullExpressionValue(llTranslating3, "llTranslating");
                    ViewExtensionsKt.gone(llTranslating3);
                    stopRotateAnimation();
                    Long audioDurationMs = item.getAudioDurationMs();
                    if (audioDurationMs == null || audioDurationMs.longValue() == 0) {
                        TextView tvAudioDuration3 = this.tvAudioDuration;
                        Intrinsics.checkNotNullExpressionValue(tvAudioDuration3, "tvAudioDuration");
                        ViewExtensionsKt.gone(tvAudioDuration3);
                    } else {
                        TextView tvAudioDuration4 = this.tvAudioDuration;
                        Intrinsics.checkNotNullExpressionValue(tvAudioDuration4, "tvAudioDuration");
                        ViewExtensionsKt.visible(tvAudioDuration4);
                        this.tvAudioDuration.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_note_audio, 0, 0, 0);
                        this.tvAudioDuration.setCompoundDrawablePadding(NoteListAdapter.dp2);
                        this.tvAudioDuration.setText(TranscriptSegmentKt.formatTranscriptDuration(audioDurationMs.longValue()));
                    }
                }
            }
        }

        public final String formatGmtCreate(String raw) {
            if (raw == null || StringsKt__StringsJVMKt.isBlank(raw)) {
                return "";
            }
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(raw);
            if (longOrNull == null) {
                return raw;
            }
            return TimeUtils.INSTANCE.formatTimestamp(longOrNull.longValue(), "yyyy.MM.dd HH:mm");
        }
    }
}
