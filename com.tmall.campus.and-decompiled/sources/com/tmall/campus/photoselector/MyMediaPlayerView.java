package com.tmall.campus.photoselector;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import com.didi.drouter.api.DRouter;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.widget.MediaPlayerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: MyMediaPlayerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/photoselector/MyMediaPlayerView;", "Lcom/luck/picture/lib/widget/MediaPlayerView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "start", "", FileProvider.ATTR_PATH, "", "campus_photoselector_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MyMediaPlayerView extends MediaPlayerView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyMediaPlayerView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyMediaPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyMediaPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.luck.picture.lib.widget.MediaPlayerView
    public void start(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            if (PictureMimeType.isContent(path)) {
                getMediaPlayer().setDataSource(getContext(), Uri.parse(path));
                getMediaPlayer().prepareAsync();
            } else {
                IUserCenter iUserCenter = (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
                if (iUserCenter != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new MyMediaPlayerView$start$1$1(iUserCenter, this, path, null), 3, (Object) null);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
