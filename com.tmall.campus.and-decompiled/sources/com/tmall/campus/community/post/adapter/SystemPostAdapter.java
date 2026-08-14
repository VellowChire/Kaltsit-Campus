package com.tmall.campus.community.post.adapter;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.integration.webp.decoder.WebpDrawableTransformation;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.post.bean.PostTemplate;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SystemPostAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 (2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002()B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0014\u001a\u00020\u0007H\u0016J \u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0003J \u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J \u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u001c\u0010\u001f\u001a\u00020\u000f2\n\u0010 \u001a\u00060\u0002R\u00020\u00002\u0006\u0010!\u001a\u00020\u0007H\u0016J\u001c\u0010\"\u001a\u00060\u0002R\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0007H\u0016J\u0014\u0010&\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0'R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR*\u0010\r\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/SystemPostAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/community/post/adapter/SystemPostAdapter$ViewHolder;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "curSelectedPosition", "", "Ljava/lang/Integer;", "data", "", "Lcom/tmall/campus/community/post/bean/PostTemplate$SystemCategory;", "lastSelectedPosition", "onItemSelected", "Lkotlin/Function1;", "", "getOnItemSelected", "()Lkotlin/jvm/functions/Function1;", "setOnItemSelected", "(Lkotlin/jvm/functions/Function1;)V", "getItemCount", "handleAnimatedImageDrawable", "resource", "Landroid/graphics/drawable/Animatable;", "ivFg", "Landroid/widget/ImageView;", "ivGif", "handleAnimatedVectorDrawable", "handleAnimationDrawable", "handleGifDrawable", "handleWebpDrawable", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setData", "", "Companion", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SystemPostAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    public final Context context;

    @Nullable
    public Integer curSelectedPosition;

    @NotNull
    public final List<PostTemplate.SystemCategory> data;

    @Nullable
    public Integer lastSelectedPosition;

    @Nullable
    public Function1<? super PostTemplate.SystemCategory, Unit> onItemSelected;

    public SystemPostAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.data = new ArrayList();
    }

    @Nullable
    public final Function1<PostTemplate.SystemCategory, Unit> getOnItemSelected() {
        return this.onItemSelected;
    }

    public final void setOnItemSelected(@Nullable Function1<? super PostTemplate.SystemCategory, Unit> function1) {
        this.onItemSelected = function1;
    }

    public final void setData(@NotNull List<PostTemplate.SystemCategory> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        notifyDataSetChanged();
    }

    /* JADX INFO: compiled from: SystemPostAdapter.kt */
    @Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/SystemPostAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/SystemPostAdapter;Landroid/view/View;)V", "ivBg", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "ivFg", "ivGif", "tvTitle", "Landroid/widget/TextView;", "bindView", "", "position", "", "loadAnim", "animationUrl", "", "needLoop", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nSystemPostAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemPostAdapter.kt\ncom/tmall/campus/community/post/adapter/SystemPostAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final ImageView ivBg;
        public final ImageView ivFg;
        public final ImageView ivGif;
        public final /* synthetic */ SystemPostAdapter this$0;
        public final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull SystemPostAdapter systemPostAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = systemPostAdapter;
            this.tvTitle = (TextView) itemView.findViewById(R$id.tv_title);
            this.ivFg = (ImageView) itemView.findViewById(R$id.iv_foreground);
            this.ivBg = (ImageView) itemView.findViewById(R$id.iv_background);
            this.ivGif = (ImageView) itemView.findViewById(R$id.iv_gif);
        }

        public final void bindView(final int position) {
            String str;
            String iconAnimation;
            Integer num = this.this$0.curSelectedPosition;
            boolean z = num != null && position == num.intValue();
            this.tvTitle.setEnabled(z);
            this.ivBg.setEnabled(z);
            PostTemplate.SystemCategory systemCategory = (PostTemplate.SystemCategory) this.this$0.data.get(position);
            String icon = systemCategory.getIcon();
            if (icon != null) {
                ImageView ivFg = this.ivFg;
                Intrinsics.checkNotNullExpressionValue(ivFg, "ivFg");
                str = "ivFg";
                ImageViewExtensionsKt.load(ivFg, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else {
                str = "ivFg";
            }
            if (z && (iconAnimation = systemCategory.getIconAnimation()) != null && (!StringsKt__StringsJVMKt.isBlank(iconAnimation))) {
                ImageView imageView = this.ivFg;
                Intrinsics.checkNotNullExpressionValue(imageView, str);
                ViewExtensionsKt.gone(imageView);
                loadAnim$default(this, systemCategory.getIconAnimation(), false, 2, null);
            } else {
                ImageView imageView2 = this.ivFg;
                Intrinsics.checkNotNullExpressionValue(imageView2, str);
                ViewExtensionsKt.visible(imageView2);
                ImageView ivGif = this.ivGif;
                Intrinsics.checkNotNullExpressionValue(ivGif, "ivGif");
                ViewExtensionsKt.gone(ivGif);
            }
            this.tvTitle.setText(systemCategory.getDesc());
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            final SystemPostAdapter systemPostAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(itemView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.SystemPostAdapter$ViewHolder$bindView$2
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
                    systemPostAdapter.curSelectedPosition = Integer.valueOf(position);
                    PostTemplate.SystemCategory systemCategory2 = null;
                    if (!Intrinsics.areEqual(systemPostAdapter.curSelectedPosition, systemPostAdapter.lastSelectedPosition)) {
                        Integer num2 = systemPostAdapter.lastSelectedPosition;
                        if (num2 != null) {
                            systemPostAdapter.notifyItemChanged(num2.intValue());
                        }
                    } else {
                        systemPostAdapter.curSelectedPosition = null;
                        systemPostAdapter.lastSelectedPosition = null;
                    }
                    SystemPostAdapter systemPostAdapter2 = systemPostAdapter;
                    systemPostAdapter2.lastSelectedPosition = systemPostAdapter2.curSelectedPosition;
                    systemPostAdapter.notifyItemChanged(position);
                    Logger.viewClick$default(Logger.INSTANCE, "Page_post_random", BlockEnum.POST_SYSTEM_TYPE_CHOICE.getBlock(), null, 4, null);
                    Function1<PostTemplate.SystemCategory, Unit> onItemSelected = systemPostAdapter.getOnItemSelected();
                    if (onItemSelected != null) {
                        Integer num3 = systemPostAdapter.curSelectedPosition;
                        if (num3 != null) {
                            SystemPostAdapter systemPostAdapter3 = systemPostAdapter;
                            systemCategory2 = (PostTemplate.SystemCategory) systemPostAdapter3.data.get(num3.intValue());
                        }
                        onItemSelected.invoke(systemCategory2);
                    }
                }
            });
        }

        public static /* synthetic */ void loadAnim$default(ViewHolder viewHolder, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            viewHolder.loadAnim(str, z);
        }

        public final void loadAnim(String animationUrl, boolean needLoop) {
            ImageView ivGif = this.ivGif;
            Intrinsics.checkNotNullExpressionValue(ivGif, "ivGif");
            ViewExtensionsKt.visible(ivGif);
            if (needLoop) {
                Glide.with(this.this$0.context).load(animationUrl).into(this.ivGif);
                return;
            }
            try {
                CenterInside centerInside = new CenterInside();
                RequestBuilder requestBuilderOptionalTransform = Glide.with(this.this$0.context).load(animationUrl).optionalTransform(centerInside).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(centerInside));
                final SystemPostAdapter systemPostAdapter = this.this$0;
                requestBuilderOptionalTransform.listener(new RequestListener<Drawable>() { // from class: com.tmall.campus.community.post.adapter.SystemPostAdapter$ViewHolder$loadAnim$1
                    @Override // com.bumptech.glide.request.RequestListener
                    public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @Nullable Target<Drawable> target, boolean isFirstResource) {
                        return false;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bumptech.glide.request.RequestListener
                    public boolean onResourceReady(@Nullable Drawable resource, @Nullable Object model, @Nullable Target<Drawable> target, @Nullable DataSource dataSource, boolean isFirstResource) {
                        if (!(resource instanceof Animatable)) {
                            return false;
                        }
                        Animatable animatable = (Animatable) resource;
                        animatable.start();
                        if (resource instanceof WebpDrawable) {
                            SystemPostAdapter systemPostAdapter2 = systemPostAdapter;
                            ImageView imageView = this.ivFg;
                            Intrinsics.checkNotNullExpressionValue(imageView, "access$getIvFg$p(...)");
                            ImageView imageView2 = this.ivGif;
                            Intrinsics.checkNotNullExpressionValue(imageView2, "access$getIvGif$p(...)");
                            systemPostAdapter2.handleWebpDrawable(animatable, imageView, imageView2);
                            return false;
                        }
                        if (resource instanceof AnimationDrawable) {
                            systemPostAdapter.handleAnimationDrawable(animatable);
                            return false;
                        }
                        if (resource instanceof AnimatedVectorDrawable) {
                            SystemPostAdapter systemPostAdapter3 = systemPostAdapter;
                            ImageView imageView3 = this.ivFg;
                            Intrinsics.checkNotNullExpressionValue(imageView3, "access$getIvFg$p(...)");
                            ImageView imageView4 = this.ivGif;
                            Intrinsics.checkNotNullExpressionValue(imageView4, "access$getIvGif$p(...)");
                            systemPostAdapter3.handleAnimatedVectorDrawable(animatable, imageView3, imageView4);
                            return false;
                        }
                        if (resource instanceof GifDrawable) {
                            SystemPostAdapter systemPostAdapter4 = systemPostAdapter;
                            ImageView imageView5 = this.ivFg;
                            Intrinsics.checkNotNullExpressionValue(imageView5, "access$getIvFg$p(...)");
                            ImageView imageView6 = this.ivGif;
                            Intrinsics.checkNotNullExpressionValue(imageView6, "access$getIvGif$p(...)");
                            systemPostAdapter4.handleGifDrawable(animatable, imageView5, imageView6);
                            return false;
                        }
                        if (Build.VERSION.SDK_INT < 28 || !AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(resource)) {
                            return false;
                        }
                        SystemPostAdapter systemPostAdapter5 = systemPostAdapter;
                        ImageView imageView7 = this.ivFg;
                        Intrinsics.checkNotNullExpressionValue(imageView7, "access$getIvFg$p(...)");
                        ImageView imageView8 = this.ivGif;
                        Intrinsics.checkNotNullExpressionValue(imageView8, "access$getIvGif$p(...)");
                        systemPostAdapter5.handleAnimatedImageDrawable(animatable, imageView7, imageView8);
                        return false;
                    }
                }).into(this.ivGif);
            } catch (Exception e) {
                Log.d("SystemPostAdapter", "loadAnim: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public final void handleWebpDrawable(final Animatable resource, final ImageView ivFg, final ImageView ivGif) {
        if (resource instanceof WebpDrawable) {
            WebpDrawable webpDrawable = (WebpDrawable) resource;
            webpDrawable.setLoopCount(1);
            webpDrawable.registerAnimationCallback(new Animatable2Compat.AnimationCallback() { // from class: com.tmall.campus.community.post.adapter.SystemPostAdapter.handleWebpDrawable.1
                @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
                public void onAnimationEnd(@NotNull Drawable drawable) {
                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                    resource.stop();
                    ViewExtensionsKt.gone(ivGif);
                    ViewExtensionsKt.visible(ivFg);
                }
            });
        }
    }

    @RequiresApi(28)
    public final void handleAnimatedImageDrawable(final Animatable resource, final ImageView ivFg, final ImageView ivGif) {
        if (AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(resource)) {
            AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(resource).setRepeatCount(1);
            AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(resource).registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: com.tmall.campus.community.post.adapter.SystemPostAdapter.handleAnimatedImageDrawable.1
                @Override // android.graphics.drawable.Animatable2.AnimationCallback
                public void onAnimationEnd(@Nullable Drawable drawable) {
                    resource.stop();
                    ViewExtensionsKt.visible(ivFg);
                    ViewExtensionsKt.gone(ivGif);
                }
            });
        }
    }

    public final void handleAnimationDrawable(Animatable resource) {
        if (resource instanceof AnimationDrawable) {
            ((AnimationDrawable) resource).setOneShot(true);
        }
    }

    public final void handleAnimatedVectorDrawable(final Animatable resource, final ImageView ivFg, final ImageView ivGif) {
        if (resource instanceof AnimatedVectorDrawable) {
            ((AnimatedVectorDrawable) resource).registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: com.tmall.campus.community.post.adapter.SystemPostAdapter.handleAnimatedVectorDrawable.1
                @Override // android.graphics.drawable.Animatable2.AnimationCallback
                public void onAnimationEnd(@Nullable Drawable drawable) {
                    resource.stop();
                    ViewExtensionsKt.visible(ivFg);
                    ViewExtensionsKt.gone(ivGif);
                }
            });
        }
    }

    public final void handleGifDrawable(final Animatable resource, final ImageView ivFg, final ImageView ivGif) {
        if (resource instanceof GifDrawable) {
            GifDrawable gifDrawable = (GifDrawable) resource;
            gifDrawable.setLoopCount(1);
            gifDrawable.registerAnimationCallback(new Animatable2Compat.AnimationCallback() { // from class: com.tmall.campus.community.post.adapter.SystemPostAdapter.handleGifDrawable.1
                @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
                public void onAnimationEnd(@Nullable Drawable drawable) {
                    resource.stop();
                    ViewExtensionsKt.visible(ivFg);
                    ViewExtensionsKt.gone(ivGif);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_system_post, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindView(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}
