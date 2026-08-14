package com.tmall.campus.community.post.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.portrait.bean.InspirationResource;
import com.tmall.campus.community.post.enums.AIType;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DeviceUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIStyleAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J&\u0010\u0012\u001a\u00020\b2\n\u0010\u0013\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u0017\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0014J\u0010\u0010\u001d\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007R(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/AIStyleAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoStyle;", "Lcom/tmall/campus/community/post/adapter/AIStyleAdapter$AIStyleHolder;", "()V", "onInstantlyGenerateListener", "Lkotlin/Function1;", "", "", "getOnInstantlyGenerateListener", "()Lkotlin/jvm/functions/Function1;", "setOnInstantlyGenerateListener", "(Lkotlin/jvm/functions/Function1;)V", "type", "isItemVisible", "", "view", "Landroid/view/View;", "onBindViewHolder", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "setInspirationType", "AIStyleHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIStyleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIStyleAdapter.kt\ncom/tmall/campus/community/post/adapter/AIStyleAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class AIStyleAdapter extends BaseQuickAdapter<InspirationResource.AIPhotoStyle, AIStyleHolder> {

    @Nullable
    public Function1<? super String, Unit> onInstantlyGenerateListener;

    @Nullable
    public String type;

    public AIStyleAdapter() {
        super(null, 1, null);
    }

    @Nullable
    public final Function1<String, Unit> getOnInstantlyGenerateListener() {
        return this.onInstantlyGenerateListener;
    }

    public final void setOnInstantlyGenerateListener(@Nullable Function1<? super String, Unit> function1) {
        this.onInstantlyGenerateListener = function1;
    }

    /* JADX INFO: compiled from: AIStyleAdapter.kt */
    @Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\b\u0010\u001a\u001a\u00020\u0012H\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0007*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/AIStyleAdapter$AIStyleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/AIStyleAdapter;Landroid/view/View;)V", "clStyle", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "ivStyle", "Landroid/widget/ImageView;", "getIvStyle", "()Landroid/widget/ImageView;", "ivStyleStop", "tvGenerate", "Landroid/widget/TextView;", "tvSubtitle", "tvTitle", "bindData", "", "item", "Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoStyle;", "position", "", "setAiItems", "view", "setOnlyOneAiItem", "updateImageConfig", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nAIStyleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIStyleAdapter.kt\ncom/tmall/campus/community/post/adapter/AIStyleAdapter$AIStyleHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
    public final class AIStyleHolder extends RecyclerView.ViewHolder {
        public final ConstraintLayout clStyle;
        public final ImageView ivStyle;
        public final ImageView ivStyleStop;
        public final /* synthetic */ AIStyleAdapter this$0;
        public final TextView tvGenerate;
        public final TextView tvSubtitle;
        public final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AIStyleHolder(@NotNull AIStyleAdapter aIStyleAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = aIStyleAdapter;
            this.clStyle = (ConstraintLayout) itemView.findViewById(R$id.cl_style);
            this.ivStyle = (ImageView) itemView.findViewById(R$id.iv_style);
            this.ivStyleStop = (ImageView) itemView.findViewById(R$id.iv_style_stop);
            this.tvTitle = (TextView) itemView.findViewById(R$id.tv_title);
            this.tvSubtitle = (TextView) itemView.findViewById(R$id.tv_subtitle);
            this.tvGenerate = (TextView) itemView.findViewById(R$id.tv_generate);
        }

        public final ImageView getIvStyle() {
            return this.ivStyle;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void bindData(@NotNull final InspirationResource.AIPhotoStyle item, final int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            AIStyleAdapter aIStyleAdapter = this.this$0;
            if (Intrinsics.areEqual(item.getType(), AIType.AI_WRITE.getType())) {
                this.ivStyle.setImageResource(R$drawable.bg_ai_write_room);
            }
            String backgroundGif = item.getBackgroundGif();
            if (backgroundGif != null && !StringsKt__StringsJVMKt.isBlank(backgroundGif)) {
                ImageView imageView = this.ivStyle;
                Intrinsics.checkNotNull(imageView);
                ImageViewExtensionsKt.load(imageView, item.getBackgroundGif(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                Glide.with(aIStyleAdapter.getContext()).asBitmap().load(item.getBackgroundGif()).into(this.ivStyleStop);
            } else {
                String backgroundImage = item.getBackgroundImage();
                if (backgroundImage != null) {
                    ImageView imageView2 = this.ivStyle;
                    Intrinsics.checkNotNull(imageView2);
                    ImageViewExtensionsKt.load(imageView2, backgroundImage, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
            }
            TextView textView = this.tvTitle;
            String title = item.getTitle();
            String str = "";
            if (title == null) {
                title = "";
            } else {
                if (!(!StringsKt__StringsJVMKt.isBlank(title))) {
                    title = null;
                }
                if (title == null) {
                }
            }
            textView.setText(title);
            TextView textView2 = this.tvSubtitle;
            String subTitle = item.getSubTitle();
            if (subTitle == null) {
                subTitle = "";
            } else {
                if (!(!StringsKt__StringsJVMKt.isBlank(subTitle))) {
                    subTitle = null;
                }
                if (subTitle == null) {
                }
            }
            textView2.setText(subTitle);
            TextView textView3 = this.tvGenerate;
            String btnTitle = item.getBtnTitle();
            if (btnTitle != null) {
                if (!(!StringsKt__StringsJVMKt.isBlank(btnTitle))) {
                    btnTitle = null;
                }
                if (btnTitle != null) {
                    str = btnTitle;
                }
            }
            textView3.setText(str);
            String btnColor = item.getBtnColor();
            if (btnColor != null && !StringsKt__StringsJVMKt.isBlank(btnColor)) {
                Drawable drawable = ContextCompat.getDrawable(AppInfo.getAppContext(), R$drawable.bg_ai_inspiration_button);
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                gradientDrawable.setColor(Resource.safeParseColor$default(Resource.INSTANCE, item.getBtnColor(), 0, 2, null));
                this.tvGenerate.setBackground(gradientDrawable);
            }
            TextView tvGenerate = this.tvGenerate;
            Intrinsics.checkNotNullExpressionValue(tvGenerate, "tvGenerate");
            final AIStyleAdapter aIStyleAdapter2 = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(tvGenerate, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.AIStyleAdapter$AIStyleHolder$bindData$2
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
                    Function1<String, Unit> onInstantlyGenerateListener;
                    String str2 = aIStyleAdapter2.type;
                    if (Intrinsics.areEqual(str2, AIType.AI_PHOTO.getType())) {
                        Logger.INSTANCE.viewClick("page_post_inspiration", BlockEnum.PIC_GENERATE_BUTTON.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(position), item));
                    } else if (Intrinsics.areEqual(str2, AIType.AI_WRITE.getType())) {
                        Logger.INSTANCE.viewClick("page_post_inspiration", BlockEnum.TEXT_GENERATE_BUTTON.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(position), item));
                    }
                    String id = item.getId();
                    if (id == null || (onInstantlyGenerateListener = aIStyleAdapter2.getOnInstantlyGenerateListener()) == null) {
                        return;
                    }
                    onInstantlyGenerateListener.invoke(id);
                }
            });
            updateImageConfig();
        }

        public final void updateImageConfig() {
            if (this.this$0.getItemCount() > 1) {
                ConstraintLayout clStyle = this.clStyle;
                Intrinsics.checkNotNullExpressionValue(clStyle, "clStyle");
                setAiItems(clStyle);
            } else {
                ConstraintLayout clStyle2 = this.clStyle;
                Intrinsics.checkNotNullExpressionValue(clStyle2, "clStyle");
                setOnlyOneAiItem(clStyle2);
            }
        }

        public final void setOnlyOneAiItem(ConstraintLayout view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int screenWidth = DeviceUtils.INSTANCE.getScreenWidth() - (DimensionExtensionsKt.getMargin12() * 2);
            layoutParams.width = screenWidth;
            layoutParams.height = (int) ((screenWidth / 702.0f) * 936.0f);
            view.setLayoutParams(layoutParams);
        }

        public final void setAiItems(ConstraintLayout view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = DimensionExtensionsKt.getMargin250();
            layoutParams.height = DimensionExtensionsKt.getMargin333();
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public AIStyleHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_ai_real_style, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new AIStyleHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull AIStyleHolder holder, int position, @Nullable InspirationResource.AIPhotoStyle item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bindData(item, position);
        }
    }

    public final boolean isItemVisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((double) rect.width()) >= ((double) view.getWidth()) * 0.5d;
    }

    public final void setInspirationType(@Nullable String type) {
        this.type = type;
    }
}
