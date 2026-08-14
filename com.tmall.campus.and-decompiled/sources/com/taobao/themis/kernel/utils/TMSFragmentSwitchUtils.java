package com.taobao.themis.kernel.utils;

import android.content.Context;
import android.net.Uri;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.huawei.hms.actions.SearchIntents;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.adapter.IConfigAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: TMSFragmentSwitchUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSFragmentSwitchUtils;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "Lcom/taobao/themis/kernel/utils/ExperimentGroupDetail;", "getEnterFragmentAB", "(Landroid/content/Context;Landroid/net/Uri;)Lcom/taobao/themis/kernel/utils/ExperimentGroupDetail;", "Lcom/alibaba/fastjson/JSONArray;", "getConfigData", "()Lcom/alibaba/fastjson/JSONArray;", "Lcom/alibaba/fastjson/JSONObject;", WeexContainerFragment.KEY_CONFIG, "", "isEnterFragmentByUrl", "(Landroid/net/Uri;Lcom/alibaba/fastjson/JSONObject;)Z", "", "expected", "actual", "isMatch", "(Ljava/lang/String;Ljava/lang/String;)Z", "sConfigJson", "Lcom/alibaba/fastjson/JSONArray;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasInit", "Ljava/util/concurrent/atomic/AtomicBoolean;", "<init>", "()V", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSFragmentSwitchUtils {

    @NotNull
    public static final TMSFragmentSwitchUtils INSTANCE = new TMSFragmentSwitchUtils();

    @NotNull
    public static final AtomicBoolean hasInit = new AtomicBoolean(false);

    @Nullable
    public static JSONArray sConfigJson;

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getEnterFragmentAB(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        int i = 0;
        ExperimentGroupDetail experimentGroupDetail = new ExperimentGroupDetail("getUseHomeFragmentABV3", false, 0);
        try {
            JSONArray configData = INSTANCE.getConfigData();
            if (configData == null) {
                return experimentGroupDetail;
            }
            int size = configData.size();
            while (i < size) {
                int i2 = i + 1;
                JSONObject item = configData.getJSONObject(i);
                TMSFragmentSwitchUtils tMSFragmentSwitchUtils = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(item, "item");
                if (tMSFragmentSwitchUtils.isEnterFragmentByUrl(uri, item)) {
                    TMSABTestUtils tMSABTestUtils = TMSABTestUtils.INSTANCE;
                    String string = item.getString("expBucket");
                    String string2 = item.getString("ctrlBucket");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(\"expBucket\")");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(\"ctrlBucket\")");
                    return TMSABTestUtils.getExperimentGroupDetailV3$default(context, "getUseHomeFragmentABV3", "[-1,-1]", "[-1,-1]", string, string2, null, 64, null);
                }
                i = i2;
            }
            return experimentGroupDetail;
        } catch (Exception e) {
            TMSLogger.m78604e("TMSFragmentSwitchUtils", e.getMessage(), e);
            return experimentGroupDetail;
        }
    }

    public final JSONArray getConfigData() {
        AtomicBoolean atomicBoolean = hasInit;
        if (atomicBoolean.get()) {
            return sConfigJson;
        }
        try {
            IConfigAdapter iConfigAdapter = (IConfigAdapter) TMSAdapterManager.get(IConfigAdapter.class);
            String customConfig = iConfigAdapter == null ? null : iConfigAdapter.getCustomConfig("themis_fragment_white_list", "");
            JSONArray array = JSON.parseArray(customConfig);
            if (customConfig != null && customConfig.length() != 0) {
                sConfigJson = array;
                atomicBoolean.set(true);
                return sConfigJson;
            }
            return null;
        } catch (Exception e) {
            TMSLogger.m78604e("TMSFragmentSwitchUtils", e.getMessage(), e);
            return null;
        }
    }

    public final boolean isEnterFragmentByUrl(Uri uri, JSONObject config) {
        String string = config.getString("host");
        String string2 = config.getString(FileProvider.ATTR_PATH);
        JSONArray jSONArray = config.getJSONArray(SearchIntents.EXTRA_QUERY);
        if (!isMatch(string, uri.getHost()) || !isMatch(string2, uri.getPath())) {
            return false;
        }
        if (jSONArray != null) {
            Iterator<Object> it = jSONArray.iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next().toString(), new String[]{"="}, false, 2, 2, (Object) null);
                String str = (String) listSplit$default.get(0);
                if (!INSTANCE.isMatch((String) listSplit$default.get(1), uri.getQueryParameter(str))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean isMatch(String expected, String actual) {
        return expected == null || expected.length() == 0 || Intrinsics.areEqual(expected, AtomString.ATOM__star_) || Intrinsics.areEqual(expected, actual);
    }
}
