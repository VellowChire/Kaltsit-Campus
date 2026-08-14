package com.tmall.campus.and.share;

import android.content.Context;
import android.content.Intent;
import com.baidu.mobads.sdk.internal.C5707an;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.route.share.ShareInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ShareUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/and/share/ShareUtils;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "text", "", "shareText", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/tmall/campus/route/share/ShareInfo;", "shareInfo", "shareTextPanel", "(Landroid/content/Context;Lcom/tmall/campus/route/share/ShareInfo;)V", "<init>", "()V", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ShareUtils {

    @NotNull
    public static final ShareUtils INSTANCE = new ShareUtils();

    public final void shareText(@NotNull Context context, @NotNull String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", text);
        intent.setType(C5707an.f21066e);
        context.startActivity(intent);
    }

    public final void shareTextPanel(@NotNull Context context, @NotNull ShareInfo shareInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        new ShareView(context).setShareInfo(shareInfo);
    }
}
