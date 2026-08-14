package com.tmall.campus.p1481ad.takuad.feedad.util;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.anythink.core.api.ATAdAppInfo;
import com.anythink.nativead.api.ATNativeImageView;
import com.anythink.nativead.api.ATNativeMaterial;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.R$color;
import com.tmall.campus.p1481ad.R$id;
import com.tmall.campus.p1481ad.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.RouterExtensionsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TakuRenderUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJE\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/feedad/util/TakuRenderUtils;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/anythink/nativead/api/ATNativeMaterial;", "adMaterial", "Landroid/view/View;", "selfRenderView", "Lcom/anythink/nativead/api/ATNativePrepareInfo;", "nativePrepareInfo", "", "isShowAdTag", "isSupportVideo", "", "bindSelfRenderView", "(Landroid/content/Context;Lcom/anythink/nativead/api/ATNativeMaterial;Landroid/view/View;Lcom/anythink/nativead/api/ATNativePrepareInfo;ZZ)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "contentArea", "Landroid/widget/FrameLayout$LayoutParams;", "params", "effectiveNativePrepareInfo", "", "clickViewList", "loadImage", "(Landroid/content/Context;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/anythink/nativead/api/ATNativeMaterial;Landroid/widget/FrameLayout$LayoutParams;Lcom/anythink/nativead/api/ATNativePrepareInfo;Ljava/util/List;)V", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TakuRenderUtils {

    @NotNull
    public static final TakuRenderUtils INSTANCE = new TakuRenderUtils();

    public static /* synthetic */ void bindSelfRenderView$default(TakuRenderUtils takuRenderUtils, Context context, ATNativeMaterial aTNativeMaterial, View view, ATNativePrepareInfo aTNativePrepareInfo, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            aTNativePrepareInfo = null;
        }
        takuRenderUtils.bindSelfRenderView(context, aTNativeMaterial, view, aTNativePrepareInfo, (i & 16) != 0 ? true : z, (i & 32) != 0 ? true : z2);
    }

    public final void bindSelfRenderView(@NotNull final Context context, @NotNull ATNativeMaterial adMaterial, @NotNull View selfRenderView, @Nullable ATNativePrepareInfo nativePrepareInfo, boolean isShowAdTag, boolean isSupportVideo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adMaterial, "adMaterial");
        Intrinsics.checkNotNullParameter(selfRenderView, "selfRenderView");
        TextView textView = (TextView) selfRenderView.findViewById(R$id.tv_title);
        TextView textView2 = (TextView) selfRenderView.findViewById(R$id.tv_content);
        ConstraintLayout constraintLayout = (ConstraintLayout) selfRenderView.findViewById(R$id.fl_ad);
        TextView textView3 = (TextView) selfRenderView.findViewById(R$id.tv_download_content);
        View view = (ImageView) selfRenderView.findViewById(R$id.iv_close_ad);
        ((ConstraintLayout) selfRenderView.findViewById(R$id.cl_ad_tag)).setVisibility(isShowAdTag ? 0 : 8);
        ATNativePrepareInfo aTNativePrepareInfo = nativePrepareInfo == null ? new ATNativePrepareInfo() : nativePrepareInfo;
        List<View> arrayList = new ArrayList<>();
        arrayList.add(selfRenderView);
        String title = adMaterial.getTitle();
        if (!TextUtils.isEmpty(title)) {
            textView.setText(title);
            aTNativePrepareInfo.setTitleView(textView);
            Intrinsics.checkNotNull(textView);
            arrayList.add(textView);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        String descriptionText = adMaterial.getDescriptionText();
        if (!TextUtils.isEmpty(descriptionText)) {
            textView2.setText(descriptionText);
            aTNativePrepareInfo.setDescView(textView2);
            Intrinsics.checkNotNull(textView2);
            arrayList.add(textView2);
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        View adMediaView = adMaterial.getAdMediaView(constraintLayout);
        adMaterial.getImageUrlList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        constraintLayout.removeAllViews();
        if (adMaterial.getNativeAdInteractionType() == 2) {
            Intrinsics.checkNotNull(constraintLayout);
            loadImage(context, constraintLayout, adMaterial, layoutParams, aTNativePrepareInfo, arrayList);
        } else if (adMediaView != null) {
            if (!isSupportVideo) {
                Intrinsics.checkNotNull(constraintLayout);
                loadImage(context, constraintLayout, adMaterial, layoutParams, aTNativePrepareInfo, arrayList);
                return;
            }
            if (adMediaView.getParent() != null) {
                ViewParent parent = adMediaView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(adMediaView);
            }
            layoutParams.gravity = 17;
            adMediaView.setLayoutParams(layoutParams);
            constraintLayout.addView(adMediaView, layoutParams);
            constraintLayout.setVisibility(0);
        } else if (!TextUtils.isEmpty(adMaterial.getMainImageUrl())) {
            Intrinsics.checkNotNull(constraintLayout);
            loadImage(context, constraintLayout, adMaterial, layoutParams, aTNativePrepareInfo, arrayList);
        } else {
            constraintLayout.removeAllViews();
            constraintLayout.setVisibility(8);
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(0, 0);
        layoutParams2.gravity = 85;
        aTNativePrepareInfo.setChoiceViewLayoutParams(layoutParams2);
        aTNativePrepareInfo.setCloseView(view);
        aTNativePrepareInfo.setClickViewList(arrayList);
        final ATAdAppInfo adAppInfo = adMaterial.getAdAppInfo();
        if (adAppInfo != null) {
            Intrinsics.checkNotNull(textView3);
            ViewExtensionsKt.visible(textView3);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Resource.getString(R$string.ad_download_content), Arrays.copyOf(new Object[]{adAppInfo.getAppName(), adAppInfo.getPublisher(), adAppInfo.getAppVersion()}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            try {
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.ad.takuad.feedad.util.TakuRenderUtils.bindSelfRenderView.1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(@NotNull View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Context context2 = context;
                        String appPrivacyUrl = adAppInfo.getAppPrivacyUrl();
                        Intrinsics.checkNotNullExpressionValue(appPrivacyUrl, "getAppPrivacyUrl(...)");
                        RouterExtensionsKt.openWebViewUrl(context2, appPrivacyUrl);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(@NotNull TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setColor(Resource.INSTANCE.getColor(R$color.ct_ad_download));
                        ds.setUnderlineText(true);
                    }
                }, str.length() - 18, str.length() - 14, 33);
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.ad.takuad.feedad.util.TakuRenderUtils.bindSelfRenderView.2
                    @Override // android.text.style.ClickableSpan
                    public void onClick(@NotNull View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Context context2 = context;
                        String appPrivacyUrl = adAppInfo.getAppPrivacyUrl();
                        Intrinsics.checkNotNullExpressionValue(appPrivacyUrl, "getAppPrivacyUrl(...)");
                        RouterExtensionsKt.openWebViewUrl(context2, appPrivacyUrl);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(@NotNull TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setColor(Resource.INSTANCE.getColor(R$color.ct_ad_download));
                        ds.setUnderlineText(true);
                    }
                }, str.length() - 11, str.length() - 7, 33);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.ad.takuad.feedad.util.TakuRenderUtils.bindSelfRenderView.3
                    @Override // android.text.style.ClickableSpan
                    public void onClick(@NotNull View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Context context2 = context;
                        String functionUrl = adAppInfo.getFunctionUrl();
                        Intrinsics.checkNotNullExpressionValue(functionUrl, "getFunctionUrl(...)");
                        RouterExtensionsKt.openWebViewUrl(context2, functionUrl);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(@NotNull TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setColor(Resource.INSTANCE.getColor(R$color.ct_ad_download));
                        ds.setUnderlineText(true);
                    }
                }, str.length() - 4, str.length(), 33);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            textView3.setText(spannableStringBuilder);
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        textView3.setText("\n");
    }

    public final void loadImage(Context context, ConstraintLayout contentArea, ATNativeMaterial adMaterial, FrameLayout.LayoutParams params, ATNativePrepareInfo effectiveNativePrepareInfo, List<View> clickViewList) {
        String mainImageUrl = adMaterial.getMainImageUrl();
        if (mainImageUrl == null || StringsKt__StringsJVMKt.isBlank(mainImageUrl)) {
            return;
        }
        ATNativeImageView aTNativeImageView = new ATNativeImageView(context);
        aTNativeImageView.setImage(adMaterial.getMainImageUrl());
        aTNativeImageView.setLayoutParams(params);
        aTNativeImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        contentArea.addView(aTNativeImageView, params);
        effectiveNativePrepareInfo.setMainImageView(aTNativeImageView);
        clickViewList.add(aTNativeImageView);
        contentArea.setVisibility(0);
        Logger.e$default(Logger.INSTANCE, "TakuFeedAdUtils", "adMaterial.mainImageUrl：" + adMaterial.getMainImageUrl(), null, 4, null);
    }
}
