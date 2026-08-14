package com.tmall.campus.weex2;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.IMUSActivityNav;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.route.INavigator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J&\u0010\r\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/weex2/NavAdapter;", "Lcom/taobao/android/weex_framework/IMUSActivityNav;", "()V", "navigator", "Lcom/tmall/campus/route/INavigator;", AtomString.ATOM_EXT_pop, "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", MUSConfig.INSTANCE, "Lcom/taobao/android/weex_framework/MUSInstance;", WeexContainerFragment.KEY_OPTIONS, "", AtomString.ATOM_EXT_push, "campus_weex2_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNavAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavAdapter.kt\ncom/tmall/campus/weex2/NavAdapter\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,36:1\n29#2:37\n*S KotlinDebug\n*F\n+ 1 NavAdapter.kt\ncom/tmall/campus/weex2/NavAdapter\n*L\n23#1:37\n*E\n"})
public final class NavAdapter implements IMUSActivityNav {

    @Nullable
    public INavigator navigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);

    @Override // com.taobao.android.weex_framework.IMUSActivityNav
    public boolean push(@Nullable Context context, @Nullable MUSInstance instance, @Nullable String options) {
        try {
            String string = JSON.parseObject(options).getString("url");
            if (string != null && !StringsKt__StringsJVMKt.isBlank(string)) {
                INavigator iNavigator = this.navigator;
                if (iNavigator == null) {
                    return true;
                }
                Intrinsics.checkNotNull(string);
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                iNavigator.openPage(context, uri);
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // com.taobao.android.weex_framework.IMUSActivityNav
    public boolean pop(@Nullable Context context, @Nullable MUSInstance instance, @Nullable String options) {
        if (!(context instanceof Activity)) {
            return true;
        }
        ((Activity) context).finish();
        return true;
    }
}
