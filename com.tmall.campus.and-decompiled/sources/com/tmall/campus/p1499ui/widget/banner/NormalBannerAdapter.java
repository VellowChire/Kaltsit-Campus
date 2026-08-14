package com.tmall.campus.p1499ui.widget.banner;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.palette.graphics.Palette;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseRecyclerAdapter;
import com.tmall.campus.p1499ui.bean.NormalBannerResourceCode;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BannerUtil;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NormalBannerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J(\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0016J&\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"2\u0014\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0002J\u0012\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\bJ\b\u0010%\u001a\u00020\u0005H\u0016J \u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u0005H\u0016J\b\u0010+\u001a\u00020\u0005H\u0016J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u0005H\u0002J\u000e\u0010/\u001a\u0004\u0018\u000100*\u00020\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000RL\u0010\t\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/banner/NormalBannerAdapter;", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter;", "Lcom/tmall/campus/ui/bean/NormalBannerResourceCode$NormalBannerInfo;", "()V", "INCREASE_COUNT", "", "colorCache", "", "", "onColorExtracted", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "url", "color", "", "getOnColorExtracted", "()Lkotlin/jvm/functions/Function2;", "setOnColorExtracted", "(Lkotlin/jvm/functions/Function2;)V", "onItemClickListener", "Lkotlin/Function1;", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "bindData", "itemView", "Landroid/view/View;", "item", "viewType", "position", "extractColorAsync", "drawable", "Landroid/graphics/drawable/Drawable;", "onResult", "getExtractedColor", "getItemCount", "getItemView", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "getRealCount", "getRealPosition", "rgbToHex", "rgb", "toSafeBitmap", "Landroid/graphics/Bitmap;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNormalBannerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalBannerAdapter.kt\ncom/tmall/campus/ui/widget/banner/NormalBannerAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public final class NormalBannerAdapter extends BaseRecyclerAdapter<NormalBannerResourceCode.NormalBannerInfo> {
    public final int INCREASE_COUNT = 2;

    @NotNull
    public final Map<String, String> colorCache = new LinkedHashMap();

    @Nullable
    public Function2<? super String, ? super String, Unit> onColorExtracted;

    @Nullable
    public Function1<? super NormalBannerResourceCode.NormalBannerInfo, Unit> onItemClickListener;

    @Nullable
    public final Function1<NormalBannerResourceCode.NormalBannerInfo, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super NormalBannerResourceCode.NormalBannerInfo, Unit> function1) {
        this.onItemClickListener = function1;
    }

    @Nullable
    public final Function2<String, String, Unit> getOnColorExtracted() {
        return this.onColorExtracted;
    }

    public final void setOnColorExtracted(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onColorExtracted = function2;
    }

    @Nullable
    public final String getExtractedColor(@Nullable String url) {
        if (url == null || StringsKt__StringsJVMKt.isBlank(url)) {
            return null;
        }
        return this.colorCache.get(url);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public int getRealCount() {
        return getData().size();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public int getRealPosition(int position) {
        return BannerUtil.INSTANCE.getRealPosition(true, position, getData().size());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getData().size() > 1 ? getData().size() + this.INCREASE_COUNT : getData().size();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    @NotNull
    public View getItemView(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ImageView imageView = new ImageView(parent.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return imageView;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public void bindData(@NotNull View itemView, @NotNull final NormalBannerResourceCode.NormalBannerInfo item, int viewType, final int position) {
        String color;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        View rootView = itemView.getRootView();
        ImageView imageView = rootView instanceof ImageView ? (ImageView) rootView : null;
        final String backgroundUrl = item.getBackgroundUrl();
        if (backgroundUrl != null && imageView != null) {
            if (this.onColorExtracted == null || (((color = item.getColor()) != null && !StringsKt__StringsJVMKt.isBlank(color)) || this.colorCache.containsKey(backgroundUrl))) {
                ImageViewExtensionsKt.load(imageView, backgroundUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else {
                ImageViewExtensionsKt.load(imageView, backgroundUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? new RequestListener<Drawable>() { // from class: com.tmall.campus.ui.widget.banner.NormalBannerAdapter.bindData.1
                    @Override // com.bumptech.glide.request.RequestListener
                    public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @Nullable Target<Drawable> target, boolean isFirstResource) {
                        return false;
                    }

                    @Override // com.bumptech.glide.request.RequestListener
                    public boolean onResourceReady(@NotNull Drawable resource, @Nullable Object model, @Nullable Target<Drawable> target, @Nullable DataSource dataSource, boolean isFirstResource) {
                        Intrinsics.checkNotNullParameter(resource, "resource");
                        final NormalBannerAdapter normalBannerAdapter = NormalBannerAdapter.this;
                        final String str = backgroundUrl;
                        normalBannerAdapter.extractColorAsync(resource, new Function1<String, Unit>() { // from class: com.tmall.campus.ui.widget.banner.NormalBannerAdapter$bindData$1$onResourceReady$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                                invoke2(str2);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@Nullable String str2) {
                                if (str2 != null) {
                                    normalBannerAdapter.colorCache.put(str, str2);
                                    Function2<String, String, Unit> onColorExtracted = normalBannerAdapter.getOnColorExtracted();
                                    if (onColorExtracted != null) {
                                        onColorExtracted.mo86887invoke(str, str2);
                                    }
                                }
                            }
                        });
                        return false;
                    }
                } : null));
            }
        }
        View rootView2 = itemView.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView2, "getRootView(...)");
        ViewExtensionsKt.setOnThrottleClickListener(rootView2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.banner.NormalBannerAdapter.bindData.2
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
                Function1<NormalBannerResourceCode.NormalBannerInfo, Unit> onItemClickListener = NormalBannerAdapter.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    onItemClickListener.invoke(item);
                }
                Logger.INSTANCE.viewClick("Page_Home", BlockEnum.BANNER.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(NormalBannerAdapter.this.getRealPosition(position)), item));
            }
        });
        Logger.INSTANCE.bindExposureTag(itemView, BlockEnum.BANNER.getBlock(), "tmindex" + getRealPosition(position), BeanUtils.INSTANCE.beanToMap(item));
    }

    public final void extractColorAsync(Drawable drawable, final Function1<? super String, Unit> onResult) {
        Bitmap safeBitmap = toSafeBitmap(drawable);
        if (safeBitmap == null) {
            onResult.invoke(null);
            return;
        }
        try {
            Palette.from(safeBitmap).generate(new Palette.PaletteAsyncListener() { // from class: com.tmall.campus.ui.widget.banner.NormalBannerAdapter$$ExternalSyntheticLambda0
                @Override // androidx.palette.graphics.Palette.PaletteAsyncListener
                public final void onGenerated(Palette palette) {
                    NormalBannerAdapter.extractColorAsync$lambda$3(onResult, this, palette);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            onResult.invoke(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0084 A[PHI: r1
  0x0084: PHI (r1v5 java.lang.Integer) = (r1v4 java.lang.Integer), (r1v8 java.lang.Integer), (r1v11 java.lang.Integer), (r1v14 java.lang.Integer) binds: [B:14:0x003d, B:19:0x004f, B:24:0x0061, B:29:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void extractColorAsync$lambda$3(Function1 onResult, NormalBannerAdapter this$0, Palette palette) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(onResult, "$onResult");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (palette == null) {
            numValueOf = null;
        } else {
            Palette.Swatch vibrantSwatch = palette.getVibrantSwatch();
            if (vibrantSwatch != null) {
                numValueOf = Integer.valueOf(vibrantSwatch.getRgb());
            } else {
                Palette.Swatch mutedSwatch = palette.getMutedSwatch();
                if (mutedSwatch != null) {
                    numValueOf = Integer.valueOf(mutedSwatch.getRgb());
                } else {
                    Palette.Swatch lightVibrantSwatch = palette.getLightVibrantSwatch();
                    Integer numValueOf2 = lightVibrantSwatch != null ? Integer.valueOf(lightVibrantSwatch.getRgb()) : null;
                    if (numValueOf2 != null) {
                        numValueOf = numValueOf2;
                    } else {
                        Palette.Swatch darkVibrantSwatch = palette.getDarkVibrantSwatch();
                        numValueOf2 = darkVibrantSwatch != null ? Integer.valueOf(darkVibrantSwatch.getRgb()) : null;
                        if (numValueOf2 == null) {
                            Palette.Swatch lightMutedSwatch = palette.getLightMutedSwatch();
                            numValueOf2 = lightMutedSwatch != null ? Integer.valueOf(lightMutedSwatch.getRgb()) : null;
                            if (numValueOf2 == null) {
                                Palette.Swatch darkMutedSwatch = palette.getDarkMutedSwatch();
                                numValueOf2 = darkMutedSwatch != null ? Integer.valueOf(darkMutedSwatch.getRgb()) : null;
                                if (numValueOf2 == null) {
                                    Palette.Swatch dominantSwatch = palette.getDominantSwatch();
                                    if (dominantSwatch != null) {
                                        numValueOf = Integer.valueOf(dominantSwatch.getRgb());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        onResult.invoke(numValueOf != null ? this$0.rgbToHex(numValueOf.intValue()) : null);
    }

    public final Bitmap toSafeBitmap(Drawable drawable) {
        Bitmap bitmap$default;
        try {
            if (!(drawable instanceof BitmapDrawable)) {
                Integer numValueOf = Integer.valueOf(drawable.getIntrinsicWidth());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    Integer numValueOf2 = Integer.valueOf(drawable.getIntrinsicHeight());
                    if (numValueOf2.intValue() <= 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        bitmap$default = DrawableKt.toBitmap$default(drawable, iIntValue, numValueOf2.intValue(), null, 4, null);
                    }
                }
                return null;
            }
            bitmap$default = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap$default == null || bitmap$default.getWidth() <= 0) {
                return null;
            }
            if (bitmap$default.getHeight() > 0) {
                return bitmap$default;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final String rgbToHex(int rgb) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf((rgb >> 16) & 255), Integer.valueOf((rgb >> 8) & 255), Integer.valueOf(rgb & 255)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
