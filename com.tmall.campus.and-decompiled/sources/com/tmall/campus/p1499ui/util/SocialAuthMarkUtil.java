package com.tmall.campus.p1499ui.util;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.SocialAuthMarkData;
import com.tmall.campus.utils.Base64Utils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SocialAuthMarkUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/ui/util/SocialAuthMarkUtil;", "", "Landroid/widget/ImageView;", "imageView", "", "socialAuthType", "", "isBigImage", "", "setImageConfig", "(Landroid/widget/ImageView;Ljava/lang/String;Z)V", "Lcom/tmall/campus/ui/bean/SocialAuthMarkData$ImageData;", "getSocialAuthImage", "(Ljava/lang/String;Z)Lcom/tmall/campus/ui/bean/SocialAuthMarkData$ImageData;", "Lcom/alibaba/fastjson/JSONObject;", "getSocialAuthJson", "()Lcom/alibaba/fastjson/JSONObject;", "jsonData", "Lcom/tmall/campus/ui/bean/SocialAuthMarkData;", "getSocialAuthData", "(Ljava/lang/String;)Lcom/tmall/campus/ui/bean/SocialAuthMarkData;", "jsonData$delegate", "Lkotlin/Lazy;", "getJsonData", "<init>", "()V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSocialAuthMarkUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocialAuthMarkUtil.kt\ncom/tmall/campus/ui/util/SocialAuthMarkUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class SocialAuthMarkUtil {

    @NotNull
    public static final SocialAuthMarkUtil INSTANCE = new SocialAuthMarkUtil();

    /* JADX INFO: renamed from: jsonData$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy jsonData = LazyKt__LazyJVMKt.lazy(new Function0<JSONObject>() { // from class: com.tmall.campus.ui.util.SocialAuthMarkUtil$jsonData$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final JSONObject invoke() {
            return SocialAuthMarkUtil.INSTANCE.getSocialAuthJson();
        }
    });

    public final JSONObject getJsonData() {
        return (JSONObject) jsonData.getValue();
    }

    public static /* synthetic */ void setImageConfig$default(SocialAuthMarkUtil socialAuthMarkUtil, ImageView imageView, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        socialAuthMarkUtil.setImageConfig(imageView, str, z);
    }

    public final void setImageConfig(@NotNull ImageView imageView, @Nullable String socialAuthType, boolean isBigImage) {
        String imageUrl;
        String height;
        Integer intOrNull;
        String width;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (socialAuthType == null) {
            return;
        }
        SocialAuthMarkData.ImageData socialAuthImage = getSocialAuthImage(socialAuthType, isBigImage);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int dynamicsDimens = 0;
        layoutParams.width = (socialAuthImage == null || (width = socialAuthImage.getWidth()) == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(width)) == null) ? 0 : (int) Resource.getDynamicsDimens(intOrNull2.intValue());
        if (socialAuthImage != null && (height = socialAuthImage.getHeight()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(height)) != null) {
            dynamicsDimens = (int) Resource.getDynamicsDimens(intOrNull.intValue());
        }
        layoutParams.height = dynamicsDimens;
        imageView.setLayoutParams(layoutParams);
        if (socialAuthImage == null || (imageUrl = socialAuthImage.getImageUrl()) == null || !(!StringsKt__StringsJVMKt.isBlank(imageUrl))) {
            return;
        }
        ImageViewExtensionsKt.load(imageView, imageUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
    }

    public final SocialAuthMarkData.ImageData getSocialAuthImage(String socialAuthType, boolean isBigImage) {
        JSONObject jsonData2 = getJsonData();
        SocialAuthMarkData socialAuthData = getSocialAuthData(jsonData2 != null ? jsonData2.getString(socialAuthType) : null);
        if (isBigImage) {
            if (socialAuthData != null) {
                return socialAuthData.getBigImage();
            }
            return null;
        }
        if (socialAuthData != null) {
            return socialAuthData.getSmallImage();
        }
        return null;
    }

    public final JSONObject getSocialAuthJson() {
        try {
            return JSON.parseObject(Base64Utils.INSTANCE.decodeToString(ConfigUtils.readStringConfig("identity_information_default_data", "")));
        } catch (Exception unused) {
            return null;
        }
    }

    public final SocialAuthMarkData getSocialAuthData(String jsonData2) {
        try {
            return (SocialAuthMarkData) JSON.parseObject(jsonData2, SocialAuthMarkData.class);
        } catch (Exception unused) {
            return null;
        }
    }
}
