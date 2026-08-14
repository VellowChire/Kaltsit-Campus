package com.taobao.themis.kernel.permission.page;

import android.net.Uri;
import android.text.TextUtils;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UrlPermissionChecker.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class UrlPermissionChecker {

    @NotNull
    public static final UrlPermissionChecker INSTANCE = new UrlPermissionChecker();

    @NotNull
    public static final ArrayList<String> DEFAULT_DOMAIN_LIST = CollectionsKt__CollectionsKt.arrayListOf("*.taobao.com", "*.tmall.com", "*.alicdn.com", "*.alibaba-inc.com");

    public final boolean match(String str, String str2) {
        if (Intrinsics.areEqual(str2, AtomString.ATOM__star_)) {
            return true;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str2, "*.", false, 2, null)) {
            String strDrop = StringsKt___StringsKt.drop(str2, 2);
            return StringsKt__StringsJVMKt.endsWith$default(str, strDrop, false, 2, null) && str.length() > strDrop.length() && str.charAt((str.length() - strDrop.length()) - 1) == '.';
        }
        return Intrinsics.areEqual(str, str2);
    }

    public final boolean match(String str, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (match(str, it.next())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final PermissionInfo checkPermission(@Nullable String str) {
        String host;
        if (str == null) {
            return new PermissionInfo(false);
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null && (host = uri.getHost()) != null) {
                String strThemisDomainWhiteList = TMSConfigUtils.themisDomainWhiteList();
                if (TextUtils.isEmpty(strThemisDomainWhiteList)) {
                    return new PermissionInfo(match(host, DEFAULT_DOMAIN_LIST));
                }
                return new PermissionInfo(match(host, StringsKt__StringsKt.split$default((CharSequence) strThemisDomainWhiteList, new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null)));
            }
            return new PermissionInfo(false);
        } catch (Exception unused) {
            return new PermissionInfo(false);
        }
    }
}
