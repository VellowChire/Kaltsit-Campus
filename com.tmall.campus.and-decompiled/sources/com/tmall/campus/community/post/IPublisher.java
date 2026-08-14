package com.tmall.campus.community.post;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.post.config.PublishConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IPublisher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/community/post/IPublisher;", "", "openPublisher", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface IPublisher {
    void openPublisher(@NotNull Context context, @Nullable PublishConfig publishConfig, @Nullable WVCallBackContext callback);

    /* JADX INFO: compiled from: IPublisher.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void openPublisher$default(IPublisher iPublisher, Context context, PublishConfig publishConfig, WVCallBackContext wVCallBackContext, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openPublisher");
            }
            if ((i & 2) != 0) {
                publishConfig = null;
            }
            if ((i & 4) != 0) {
                wVCallBackContext = null;
            }
            iPublisher.openPublisher(context, publishConfig, wVCallBackContext);
        }
    }
}
