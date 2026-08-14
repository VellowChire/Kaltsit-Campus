package com.tmall.campus.photoselector;

import android.content.Context;
import com.luck.picture.lib.PictureSelectorPreviewFragment;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnInjectActivityPreviewListener;
import com.luck.picture.lib.interfaces.OnInjectLayoutResourceListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.photoselector.previewphoto.CustomPreviewFragment;
import com.tmall.campus.player.VideoPlayerEngine;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoPreviewUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bJ \u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\f\u001a\u00020\tH\u0002JB\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bJ$\u0010\u0015\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0014¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/photoselector/PhotoPreviewUtil;", "", "()V", "getLocalMediaList", "Ljava/util/ArrayList;", "Lcom/luck/picture/lib/entity/LocalMedia;", "Lkotlin/collections/ArrayList;", "urlList", "", "", "resizeUrlList", "getVideoLocalMedia", "url", "previewPicture", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "position", "", "hasTitleBar", "", "previewVideo", "campus_photoselector_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPreviewUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPreviewUtil.kt\ncom/tmall/campus/photoselector/PhotoPreviewUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1864#2,3:93\n*S KotlinDebug\n*F\n+ 1 PhotoPreviewUtil.kt\ncom/tmall/campus/photoselector/PhotoPreviewUtil\n*L\n44#1:93,3\n*E\n"})
public final class PhotoPreviewUtil {

    @NotNull
    public static final PhotoPreviewUtil INSTANCE = new PhotoPreviewUtil();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void previewPicture$default(PhotoPreviewUtil photoPreviewUtil, Context context, int i, List list, boolean z, List list2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            list2 = null;
        }
        photoPreviewUtil.previewPicture(context, i, list, z2, list2);
    }

    public final void previewPicture(@Nullable Context context, int position, @NotNull List<String> urlList, final boolean hasTitleBar, @Nullable List<String> resizeUrlList) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        if (context == null) {
            return;
        }
        try {
            PictureSelector.create(context).openPreview().isPreviewFullScreenMode(false).setImageEngine(GlideEngine.INSTANCE.createGlideEngine()).setInjectLayoutResourceListener(new OnInjectLayoutResourceListener() { // from class: com.tmall.campus.photoselector.PhotoPreviewUtil$$ExternalSyntheticLambda0
                @Override // com.luck.picture.lib.interfaces.OnInjectLayoutResourceListener
                public final int getLayoutResourceId(Context context2, int i) {
                    return PhotoPreviewUtil.previewPicture$lambda$0(hasTitleBar, context2, i);
                }
            }).setInjectActivityPreviewFragment(new OnInjectActivityPreviewListener() { // from class: com.tmall.campus.photoselector.PhotoPreviewUtil$$ExternalSyntheticLambda1
                @Override // com.luck.picture.lib.interfaces.OnInjectActivityPreviewListener
                public final PictureSelectorPreviewFragment onInjectPreviewFragment() {
                    return CustomPreviewFragment.newInstance();
                }
            }).startActivityPreview(position, false, getLocalMediaList(urlList, resizeUrlList));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final int previewPicture$lambda$0(boolean z, Context context, int i) {
        if (i == 2) {
            return z ? R$layout.ps_custom_fragment_preview : R$layout.ps_custom_fragment_preview_no_titlebar;
        }
        return 0;
    }

    @NotNull
    public final ArrayList<LocalMedia> getLocalMediaList(@NotNull List<String> urlList, @Nullable List<String> resizeUrlList) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        ArrayList<LocalMedia> arrayList = new ArrayList<>();
        int i = 0;
        for (Object obj : urlList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            LocalMedia localMedia = new LocalMedia();
            localMedia.setPath((String) obj);
            localMedia.position = i;
            List<String> list = resizeUrlList;
            localMedia.setCustomData((list == null || list.isEmpty()) ? "" : resizeUrlList.get(i));
            arrayList.add(localMedia);
            i = i2;
        }
        return arrayList;
    }

    public final void previewVideo(@Nullable Context context, @Nullable String url, final boolean hasTitleBar) {
        if (context == null || url == null) {
            return;
        }
        try {
            if (url.length() == 0) {
                return;
            }
            PictureSelector.create(context).openPreview().isPreviewFullScreenMode(false).setImageEngine(GlideEngine.INSTANCE.createGlideEngine()).isAutoVideoPlay(true).isLoopAutoVideoPlay(false).setInjectLayoutResourceListener(new OnInjectLayoutResourceListener() { // from class: com.tmall.campus.photoselector.PhotoPreviewUtil$$ExternalSyntheticLambda2
                @Override // com.luck.picture.lib.interfaces.OnInjectLayoutResourceListener
                public final int getLayoutResourceId(Context context2, int i) {
                    return PhotoPreviewUtil.previewVideo$lambda$3(hasTitleBar, context2, i);
                }
            }).setVideoPlayerEngine(new VideoPlayerEngine()).setInjectActivityPreviewFragment(new OnInjectActivityPreviewListener() { // from class: com.tmall.campus.photoselector.PhotoPreviewUtil$$ExternalSyntheticLambda3
                @Override // com.luck.picture.lib.interfaces.OnInjectActivityPreviewListener
                public final PictureSelectorPreviewFragment onInjectPreviewFragment() {
                    return CustomPreviewFragment.newInstance();
                }
            }).startActivityPreview(0, false, getVideoLocalMedia(url));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final int previewVideo$lambda$3(boolean z, Context context, int i) {
        if (i == 2) {
            return z ? R$layout.ps_custom_fragment_preview : R$layout.ps_custom_fragment_preview_no_titlebar;
        }
        return 0;
    }

    public final ArrayList<LocalMedia> getVideoLocalMedia(String url) {
        ArrayList<LocalMedia> arrayList = new ArrayList<>();
        LocalMedia localMedia = new LocalMedia();
        localMedia.setPath(url);
        localMedia.position = 0;
        localMedia.setMimeType("video/mp4");
        arrayList.add(localMedia);
        return arrayList;
    }
}
