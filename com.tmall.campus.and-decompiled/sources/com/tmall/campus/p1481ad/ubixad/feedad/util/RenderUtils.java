package com.tmall.campus.p1481ad.ubixad.feedad.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1481ad.R$color;
import com.tmall.campus.p1481ad.R$id;
import com.tmall.campus.p1481ad.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.RouterExtensionsKt;
import com.ubixnow.adtype.nativead.api.UMNNativeMaterial;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RenderUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/feedad/util/RenderUtils;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/ubixnow/adtype/nativead/api/UMNNativeMaterial;", "material", "Landroid/view/View;", "container", "Lcom/ubixnow/core/bean/UMNNativeExtraInfo;", MediationConstant.KEY_EXTRA_INFO, "", "isShowAdTag", "", "renderNativeView", "(Landroid/content/Context;Lcom/ubixnow/adtype/nativead/api/UMNNativeMaterial;Landroid/view/View;Lcom/ubixnow/core/bean/UMNNativeExtraInfo;Z)V", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class RenderUtils {

    @NotNull
    public static final RenderUtils INSTANCE = new RenderUtils();

    public final void renderNativeView(@NotNull final Context context, @NotNull UMNNativeMaterial material, @NotNull View container, @NotNull UMNNativeExtraInfo extraInfo, boolean isShowAdTag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        TextView textView = (TextView) container.findViewById(R$id.tv_title);
        TextView textView2 = (TextView) container.findViewById(R$id.tv_content);
        ConstraintLayout constraintLayout = (ConstraintLayout) container.findViewById(R$id.fl_ad);
        TextView textView3 = (TextView) container.findViewById(R$id.tv_download_content);
        View view = (ImageView) container.findViewById(R$id.iv_close_ad);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) container.findViewById(R$id.cl_ad_tag);
        ArrayList arrayList = new ArrayList();
        arrayList.add(container);
        arrayList.add(textView);
        arrayList.add(constraintLayout);
        arrayList.add(textView2);
        extraInfo.setClickViewList(arrayList);
        extraInfo.setCloseView(view);
        textView.setText(material.getTitle());
        textView2.setText(material.getDescriptionText());
        constraintLayout2.setVisibility(isShowAdTag ? 0 : 8);
        String title = material.getTitle();
        if (title != null && !StringsKt__StringsJVMKt.isBlank(title)) {
            textView.setText(material.getTitle());
        }
        String descriptionText = material.getDescriptionText();
        if (descriptionText != null && !StringsKt__StringsJVMKt.isBlank(descriptionText)) {
            textView2.setText(material.getDescriptionText());
        }
        Log.e("RenderUtils", " 广告是否是视频 " + Intrinsics.areEqual(material.getAdType(), "1"));
        View adMediaView = material.getAdMediaView(constraintLayout);
        if (adMediaView != null) {
            if (adMediaView.getParent() != null) {
                ViewParent parent = adMediaView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(adMediaView);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            adMediaView.setLayoutParams(layoutParams);
            constraintLayout.addView(adMediaView, layoutParams);
        } else {
            ImageView imageView = new ImageView(context);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            imageView.setLayoutParams(layoutParams2);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (!TextUtils.isEmpty(material.getMainImageUrl())) {
                String mainImageUrl = material.getMainImageUrl();
                Intrinsics.checkNotNullExpressionValue(mainImageUrl, "getMainImageUrl(...)");
                ImageViewExtensionsKt.load(imageView, mainImageUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else if (material.getImageUrlList().size() > 0) {
                String str = material.getImageUrlList().get(0);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                ImageViewExtensionsKt.load(imageView, str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            constraintLayout.addView(imageView, layoutParams2);
        }
        if (material.getDownloadAppinfo() != null && material.getNativeAdInteractionType() == 1) {
            final UMNNativeMaterial.DownloadAppinfo downloadAppinfo = material.getDownloadAppinfo();
            Intrinsics.checkNotNull(textView3);
            ViewExtensionsKt.visible(textView3);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Resource.getString(R$string.ad_download_content), Arrays.copyOf(new Object[]{downloadAppinfo.getAppName(), downloadAppinfo.getAppPublisher(), downloadAppinfo.getAppVersionName()}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
            try {
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.ad.ubixad.feedad.util.RenderUtils.renderNativeView.1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(@NotNull View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Context context2 = context;
                        String permissionUrl = downloadAppinfo.getPermissionUrl();
                        Intrinsics.checkNotNullExpressionValue(permissionUrl, "getPermissionUrl(...)");
                        RouterExtensionsKt.openWebViewUrl(context2, permissionUrl);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(@NotNull TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setColor(Resource.INSTANCE.getColor(R$color.ct_ad_download));
                        ds.setUnderlineText(true);
                    }
                }, str2.length() - 18, str2.length() - 14, 33);
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.ad.ubixad.feedad.util.RenderUtils.renderNativeView.2
                    @Override // android.text.style.ClickableSpan
                    public void onClick(@NotNull View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Context context2 = context;
                        String privacyAgreementUrl = downloadAppinfo.getPrivacyAgreementUrl();
                        Intrinsics.checkNotNullExpressionValue(privacyAgreementUrl, "getPrivacyAgreementUrl(...)");
                        RouterExtensionsKt.openWebViewUrl(context2, privacyAgreementUrl);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(@NotNull TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setColor(Resource.INSTANCE.getColor(R$color.ct_ad_download));
                        ds.setUnderlineText(true);
                    }
                }, str2.length() - 11, str2.length() - 7, 33);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.ad.ubixad.feedad.util.RenderUtils.renderNativeView.3
                    @Override // android.text.style.ClickableSpan
                    public void onClick(@NotNull View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Context context2 = context;
                        String functionUrl = downloadAppinfo.getFunctionUrl();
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
                }, str2.length() - 4, str2.length(), 33);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            textView3.setText(spannableStringBuilder);
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        textView3.setText("\n");
    }
}
