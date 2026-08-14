package com.taobao.themis.kernel.entity;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alibaba.ariver.resource.api.models.AppInfoScene;
import com.alibaba.fastjson.JSONObject;
import com.mobile.auth.BuildConfig;
import com.taobao.themis.kernel.utils.TMSAppUtils;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.utils.TMSBundleUtils;
import com.taobao.themis.utils.TMSJSONUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InstanceStartParams.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class InstanceStartParams implements Parcelable {

    @NotNull
    private static final String APP_ID = "_ariver_appid";

    @NotNull
    private static final String CONTAINER_TYPE = "_container_type";

    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);

    @NotNull
    private static final String DEBUG_FLAG = "nbsource";

    @NotNull
    private static final String KEY_FRAME_TYPE = "_frame_type";

    @NotNull
    public static final String KEY_IS_FRAGMENT_CONTAINER = "isFragmentContainer";

    @NotNull
    private static final String KEY_OPEN_MODEL = "openModel";

    @NotNull
    private static final String KEY_ORI_URL = "ori_url";

    @NotNull
    public static final String KEY_PAGE_BG_COLOR = "tms_page_bgcolor";

    @NotNull
    private static final String NBSN = "nbsn";

    @NotNull
    private static final String NBSV = "nbsv";

    @NotNull
    private static final String PAGE = "page";

    @NotNull
    private JSONObject extraData;
    private Bundle mQuery;

    @NotNull
    private final Lazy mUniAppBaseInfo$delegate;
    private String mUrl;
    private Bundle urlParams;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private InstanceStartParams() {
        this.mUniAppBaseInfo$delegate = LazyKt__LazyJVMKt.lazy(new Function0<TMSUniAppUtils.UniAppBaseInfo>() { // from class: com.taobao.themis.kernel.entity.InstanceStartParams$mUniAppBaseInfo$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final TMSUniAppUtils.UniAppBaseInfo invoke() {
                TMSUniAppUtils tMSUniAppUtils = TMSUniAppUtils.INSTANCE;
                String str = this.this$0.mUrl;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUrl");
                    str = null;
                }
                return tMSUniAppUtils.parseUniAppUrl(str);
            }
        });
        this.extraData = new JSONObject();
    }

    private final TMSUniAppUtils.UniAppBaseInfo getMUniAppBaseInfo() {
        return (TMSUniAppUtils.UniAppBaseInfo) this.mUniAppBaseInfo$delegate.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstanceStartParams(@NotNull Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Bundle bundle = parcel.readBundle(InstanceStartParams.class.getClassLoader());
        if (bundle == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.os.Bundle");
        }
        this.urlParams = bundle;
        Bundle bundle2 = parcel.readBundle(InstanceStartParams.class.getClassLoader());
        if (bundle2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.os.Bundle");
        }
        this.mQuery = bundle2;
        String string = parcel.readString();
        this.mUrl = string == null ? "" : string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstanceStartParams(@NotNull String url, @NotNull Bundle startParams, @NotNull Bundle query) {
        this();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(startParams, "startParams");
        Intrinsics.checkNotNullParameter(query, "query");
        this.urlParams = startParams;
        this.mQuery = query;
        this.mUrl = url;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstanceStartParams(@NotNull String url, @NotNull Bundle startParams, @NotNull Bundle query, @NotNull JSONObject extraData) {
        this();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(startParams, "startParams");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        this.urlParams = startParams;
        this.mQuery = query;
        this.mUrl = url;
        this.extraData = extraData;
    }

    @NotNull
    public final JSONObject getExtraData() {
        return this.extraData;
    }

    @NotNull
    public final String getStartUrl() {
        String str = this.mUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mUrl");
        return null;
    }

    public final boolean isMiniAppDebug() {
        Bundle bundle = this.urlParams;
        Bundle bundle2 = null;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        if (bundle.containsKey(DEBUG_FLAG)) {
            Bundle bundle3 = this.urlParams;
            if (bundle3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            } else {
                bundle2 = bundle3;
            }
            if (Intrinsics.areEqual("debug", TMSBundleUtils.getString(bundle2, DEBUG_FLAG))) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String getAppId() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        String string = TMSBundleUtils.getString(bundle, APP_ID);
        Intrinsics.checkNotNullExpressionValue(string, "getString(urlParams, APP_ID)");
        return string;
    }

    public final boolean isUniApp() {
        String str = this.mUrl;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUrl");
            str = null;
        }
        return TMSUniAppUtils.isUniApp(TMSUrlUtils.parseUrl(str));
    }

    @NotNull
    public final String getUniAppId() {
        String uniAppId;
        TMSUniAppUtils.UniAppBaseInfo mUniAppBaseInfo = getMUniAppBaseInfo();
        return (mUniAppBaseInfo == null || (uniAppId = mUniAppBaseInfo.getUniAppId()) == null) ? "" : uniAppId;
    }

    @NotNull
    public final String getNBSVersion() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        String string = TMSBundleUtils.getString(bundle, NBSV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(urlParams, NBSV)");
        return string;
    }

    @NotNull
    public final AppInfoScene getNBScene() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        String string = TMSBundleUtils.getString(bundle, NBSN);
        if (TextUtils.isEmpty(string)) {
            return AppInfoScene.ONLINE;
        }
        AppInfoScene[] appInfoSceneArrValues = AppInfoScene.values();
        int length = appInfoSceneArrValues.length;
        int i = 0;
        while (i < length) {
            AppInfoScene appInfoScene = appInfoSceneArrValues[i];
            i++;
            if (StringsKt__StringsJVMKt.equals(appInfoScene.name(), string, true)) {
                return appInfoScene;
            }
        }
        return AppInfoScene.DEBUG;
    }

    @NotNull
    public final String getNBSource() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        String nbSource = TMSBundleUtils.getString(bundle, DEBUG_FLAG);
        if (TextUtils.isEmpty(nbSource)) {
            nbSource = BuildConfig.FLAVOR_env;
        }
        Intrinsics.checkNotNullExpressionValue(nbSource, "nbSource");
        return nbSource;
    }

    @NotNull
    public final String getAppFrameType() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        String string = TMSBundleUtils.getString(bundle, KEY_FRAME_TYPE);
        Intrinsics.checkNotNullExpressionValue(string, "getString(urlParams, KEY_FRAME_TYPE)");
        return string;
    }

    @NotNull
    public final String getBizType() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        String string = TMSBundleUtils.getString(bundle, "bizType");
        Intrinsics.checkNotNullExpressionValue(string, "getString(urlParams, TMS…nts.AppInfo.KEY_BIZ_TYPE)");
        return string;
    }

    @NotNull
    public final String getAppSubType() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        String string = TMSBundleUtils.getString(bundle, "subBizType");
        Intrinsics.checkNotNullExpressionValue(string, "getString(urlParams, TMS…AppInfo.KEY_SUB_BIZ_TYPE)");
        return string;
    }

    public final boolean getFullScreen() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        return TMSBundleUtils.getBoolean(bundle, "fullScreen", false);
    }

    public final boolean getHideIndicator() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        return TMSBundleUtils.getBoolean(bundle, "hideHomeIndicator", false);
    }

    @Nullable
    public final String getSourceChannel() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        return TMSBundleUtils.getString(bundle, "miniappSourceChannel");
    }

    @NotNull
    public final String getPageUrl() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        String string = TMSBundleUtils.getString(bundle, "page");
        Intrinsics.checkNotNullExpressionValue(string, "getString(urlParams, PAGE)");
        return string;
    }

    @NotNull
    public final String getOpenModel() {
        String str = this.mUrl;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUrl");
            str = null;
        }
        return configOpenMode(TMSUrlUtils.parseUrl(str));
    }

    @NotNull
    public final String getContainerType() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        String string = TMSBundleUtils.getString(bundle, CONTAINER_TYPE);
        Intrinsics.checkNotNullExpressionValue(string, "getString(urlParams, CONTAINER_TYPE)");
        return string;
    }

    @NotNull
    public final String getPageBgColor() {
        Bundle bundle = this.urlParams;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        String string = TMSBundleUtils.getString(bundle, KEY_PAGE_BG_COLOR);
        Intrinsics.checkNotNullExpressionValue(string, "getString(urlParams, KEY_PAGE_BG_COLOR)");
        return string;
    }

    public final boolean isFragmentContainer() {
        return TMSJSONUtils.getBoolean(this.extraData, KEY_IS_FRAGMENT_CONTAINER, false);
    }

    private final String configOpenMode(Uri uri) {
        if (TMSAppUtils.isAFCLink(uri)) {
            return "afc_open_link";
        }
        return "normal_link";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Bundle bundle = this.urlParams;
        String str = null;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlParams");
            bundle = null;
        }
        parcel.writeBundle(bundle);
        Bundle bundle2 = this.mQuery;
        if (bundle2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mQuery");
            bundle2 = null;
        }
        parcel.writeBundle(bundle2);
        String str2 = this.mUrl;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUrl");
        } else {
            str = str2;
        }
        parcel.writeString(str);
    }

    /* JADX INFO: compiled from: InstanceStartParams.kt */
    public static final class CREATOR implements Parcelable.Creator<InstanceStartParams> {
        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public CREATOR() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public InstanceStartParams createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InstanceStartParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public InstanceStartParams[] newArray(int i) {
            return new InstanceStartParams[i];
        }
    }
}
