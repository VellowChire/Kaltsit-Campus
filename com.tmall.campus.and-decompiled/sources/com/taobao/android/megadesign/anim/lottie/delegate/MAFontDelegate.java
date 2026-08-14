package com.taobao.android.megadesign.anim.lottie.delegate;

import android.content.Context;
import android.graphics.Typeface;
import com.airbnb.lottie.FontAssetDelegate;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.android.megadesign.p1456dx.view.ConstantKt;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MAFontDelegate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0016J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, m86443d2 = {"Lcom/taobao/android/megadesign/anim/lottie/delegate/MAFontDelegate;", "Lcom/airbnb/lottie/FontAssetDelegate;", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)V", AtomString.ATOM_EXT_context, AtomString.ATOM_EXT_font, "", "getFont", "()Ljava/lang/String;", "setFont", "(Ljava/lang/String;)V", "fontDelegate", "Lcom/taobao/android/megadesign/anim/lottie/delegate/IFontDelegate;", "getFontDelegate", "()Lcom/taobao/android/megadesign/anim/lottie/delegate/IFontDelegate;", "setFontDelegate", "(Lcom/taobao/android/megadesign/anim/lottie/delegate/IFontDelegate;)V", "fetchFont", "Landroid/graphics/Typeface;", "fontFamily", "getFontPath", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MAFontDelegate extends FontAssetDelegate {
    private final Context context;

    @Nullable
    private String font;

    @Nullable
    private IFontDelegate fontDelegate;

    public MAFontDelegate(@NotNull Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.context = ctx;
    }

    @Nullable
    public final String getFont() {
        return this.font;
    }

    public final void setFont(@Nullable String str) {
        this.font = str;
    }

    @Nullable
    public final IFontDelegate getFontDelegate() {
        return this.fontDelegate;
    }

    public final void setFontDelegate(@Nullable IFontDelegate iFontDelegate) {
        this.fontDelegate = iFontDelegate;
    }

    @Nullable
    public String getFontPath(@Nullable String fontFamily) {
        String fontPath;
        IFontDelegate iFontDelegate = this.fontDelegate;
        return (iFontDelegate == null || (fontPath = iFontDelegate.getFontPath(fontFamily)) == null) ? super.getFontPath(fontFamily) : fontPath;
    }

    @Nullable
    public Typeface fetchFont(@Nullable String fontFamily) {
        try {
            IFontDelegate iFontDelegate = this.fontDelegate;
            Typeface typefaceFetchFont = iFontDelegate != null ? iFontDelegate.fetchFont(fontFamily) : null;
            if (typefaceFetchFont != null) {
                return typefaceFetchFont;
            }
            String str = this.font;
            if (str != null && str.length() != 0) {
                return Typeface.createFromAsset(this.context.getAssets(), this.font);
            }
            return Typeface.createFromAsset(this.context.getAssets(), fontFamily);
        } catch (Throwable th) {
            AppMonitor.Counter.commit(ConstantKt.MODULE_NAME, "LottieTypefaceCreateError", th.toString(), 1.0d);
            return Typeface.DEFAULT;
        }
    }
}
