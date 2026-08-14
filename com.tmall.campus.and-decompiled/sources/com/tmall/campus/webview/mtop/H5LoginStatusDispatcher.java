package com.tmall.campus.webview.mtop;

import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: H5LoginStatusDispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\r\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0007J\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/webview/mtop/H5LoginStatusDispatcher;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "api", "url", "", "useTBLoginStatus", "(Ljava/lang/String;Ljava/lang/String;)Z", WeexContainerFragment.KEY_CONFIG, "value", "", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "isCampusApi", "domainListStr", "parseDomainList", "(Ljava/lang/String;)V", "apiListStr", "parseAPIList", "prefixListStr", "parsePrefixList", "", "loginStatusApiList", "Ljava/util/List;", "campusH5DomainList", "campusApiPrefixList", "<init>", "()V", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nH5LoginStatusDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H5LoginStatusDispatcher.kt\ncom/tmall/campus/webview/mtop/H5LoginStatusDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class H5LoginStatusDispatcher implements IConfigListener {

    @NotNull
    public static final H5LoginStatusDispatcher INSTANCE;

    @NotNull
    public static List<String> campusApiPrefixList;

    @NotNull
    public static List<String> campusH5DomainList;

    @NotNull
    public static List<String> loginStatusApiList;

    static {
        H5LoginStatusDispatcher h5LoginStatusDispatcher = new H5LoginStatusDispatcher();
        INSTANCE = h5LoginStatusDispatcher;
        loginStatusApiList = new ArrayList();
        campusH5DomainList = new ArrayList();
        campusApiPrefixList = new ArrayList();
        h5LoginStatusDispatcher.parseAPIList(ConfigUtils.readStringConfig("need_tb_login_status_api_list", ""));
        Configuration configuration = Configuration.INSTANCE;
        configuration.observe("need_tb_login_status_api_list", h5LoginStatusDispatcher);
        h5LoginStatusDispatcher.parseDomainList(ConfigUtils.readStringConfig("campus_h5_domain_list", ""));
        configuration.observe("campus_h5_domain_list", h5LoginStatusDispatcher);
        h5LoginStatusDispatcher.parsePrefixList(ConfigUtils.readStringConfig("campus_api_prefix_list", ""));
        configuration.observe("campus_api_prefix_list", h5LoginStatusDispatcher);
    }

    @JvmStatic
    public static final boolean useTBLoginStatus(@Nullable String api, @Nullable String url) {
        boolean z = AppInfo.INSTANCE.isTBStatusEnable() && (CollectionsKt___CollectionsKt.contains(loginStatusApiList, api) || !INSTANCE.isCampusApi(api, url));
        Logger.d$default(Logger.INSTANCE, "H5LoginStatusDispatcher", "api: " + api + " use taobao login status: " + z, null, 4, null);
        return z;
    }

    public final boolean isCampusApi(String api, String url) {
        Object obj;
        Object next;
        if (api == null || url == null) {
            return false;
        }
        Iterator<T> it = campusH5DomainList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) next, false, 2, (Object) null)) {
                break;
            }
        }
        if (((String) next) == null) {
            return false;
        }
        Iterator<T> it2 = campusApiPrefixList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (StringsKt__StringsKt.contains$default((CharSequence) api, (CharSequence) next2, false, 2, (Object) null)) {
                obj = next2;
                break;
            }
        }
        return ((String) obj) != null;
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        int iHashCode = config.hashCode();
        if (iHashCode == -1042080526) {
            if (config.equals("need_tb_login_status_api_list")) {
                parseAPIList(value);
            }
        } else if (iHashCode == -1010313689) {
            if (config.equals("campus_h5_domain_list")) {
                parseDomainList(value);
            }
        } else if (iHashCode == 237807654 && config.equals("campus_api_prefix_list")) {
            parsePrefixList(value);
        }
    }

    public final void parseDomainList(String domainListStr) {
        if (domainListStr == null || domainListStr.length() == 0) {
            return;
        }
        try {
            List<String> array = JSON.parseArray(domainListStr, String.class);
            Intrinsics.checkNotNullExpressionValue(array, "parseArray(...)");
            campusH5DomainList = array;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void parseAPIList(String apiListStr) {
        if (apiListStr == null || apiListStr.length() == 0) {
            return;
        }
        try {
            List<String> array = JSON.parseArray(apiListStr, String.class);
            Intrinsics.checkNotNullExpressionValue(array, "parseArray(...)");
            loginStatusApiList = array;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void parsePrefixList(String prefixListStr) {
        if (prefixListStr == null || prefixListStr.length() == 0) {
            return;
        }
        try {
            List<String> array = JSON.parseArray(prefixListStr, String.class);
            Intrinsics.checkNotNullExpressionValue(array, "parseArray(...)");
            campusApiPrefixList = array;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
