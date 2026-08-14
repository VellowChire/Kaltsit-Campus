package com.taobao.themis.kernel.metaInfo;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.ariver.resource.api.models.AppInfoModel;
import com.alibaba.ariver.resource.api.models.AppModel;
import com.alibaba.ariver.resource.api.models.TemplateConfigModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONAware;
import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: TMSMetaInfoWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSMetaInfoWrapper {

    @Nullable
    public AppModel mAppInfo;

    @Nullable
    public AppManifest mAppManifest;

    @NotNull
    public Type mType;

    /* JADX INFO: compiled from: TMSMetaInfoWrapper.kt */
    public enum Type {
        AppInfo,
        Manifest
    }

    public TMSMetaInfoWrapper(@NotNull AppManifest appManifest, @Nullable TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo) {
        Intrinsics.checkNotNullParameter(appManifest, "appManifest");
        this.mType = Type.Manifest;
        this.mAppManifest = transformManifest(appManifest, uniAppBaseInfo);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x012d, code lost:
    
        r17 = r3;
        r18 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0137, code lost:
    
        if ((!r15.isEmpty()) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0139, code lost:
    
        r1 = (java.lang.String) r15.get(r15.size() - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0147, code lost:
    
        if ((r13 instanceof com.alibaba.fastjson.JSONArray) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x014a, code lost:
    
        r1 = kotlin.text.StringsKt__StringNumberConversionsKt.toIntOrNull(kotlin.text.StringsKt__StringsKt.trim(r1, '[', ']'));
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0157, code lost:
    
        if (r1 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015d, code lost:
    
        if (r1.intValue() < 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016a, code lost:
    
        if (r1.intValue() < ((com.alibaba.fastjson.JSONArray) r13).size()) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017a, code lost:
    
        if ((((com.alibaba.fastjson.JSONArray) r13).get(r1.intValue()) instanceof java.lang.String) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017c, code lost:
    
        r1 = r1.intValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "value");
        ((com.alibaba.fastjson.JSONArray) r13).set(r1, r7.invoke(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0192, code lost:
    
        if ((r13 instanceof com.alibaba.fastjson.JSONObject) == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019d, code lost:
    
        if ((((com.alibaba.fastjson.JSONObject) r13).get(r1) instanceof java.lang.String) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x019f, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "value");
        ((java.util.Map) r13).put(r1, r7.invoke(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01ad, code lost:
    
        com.taobao.themis.kernel.basic.TMSLogger.m78603e("TMSMetaInfoWrapper", "transform manifest failed, currentValue is not JSONObject or JSONArray");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AppManifest transformManifest(AppManifest appManifest, final TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo) {
        String str;
        List list;
        String str2 = FileProvider.ATTR_PATH;
        if (uniAppBaseInfo == null || !TMSConfigUtils.enableManifestVariable()) {
            return appManifest;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"${navigationUrl}", "${appId}"});
        Function1<String, String> function1 = new Function1<String, String>() { // from class: com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper$transformManifest$valueParser$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@NotNull String valueTemplateExpr) {
                Intrinsics.checkNotNullParameter(valueTemplateExpr, "valueTemplateExpr");
                if (Intrinsics.areEqual(valueTemplateExpr, "${navigationUrl}")) {
                    return uniAppBaseInfo.getOriginUrl();
                }
                if (Intrinsics.areEqual(valueTemplateExpr, "${appId}")) {
                    return uniAppBaseInfo.getUniAppId();
                }
                return null;
            }
        };
        Object variables = appManifest.getVariables();
        JSONArray jSONArray = variables instanceof JSONArray ? (JSONArray) variables : null;
        if (jSONArray != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                Object json = JSON.toJSON(appManifest);
                if (json instanceof JSONObject) {
                    for (Object obj : jSONArray) {
                        try {
                        } catch (Exception e) {
                            e = e;
                            str = str2;
                            list = listListOf;
                        }
                        if (obj instanceof JSONObject) {
                            String string = ((JSONObject) obj).getString(str2);
                            String value = ((JSONObject) obj).getString("value");
                            if (!listListOf.contains(value)) {
                                TMSLogger.m78603e("TMSMetaInfoWrapper", Intrinsics.stringPlus("transform manifest failed, value is not allowed: ", value));
                            } else {
                                JSONAware jSONAware = (JSON) json;
                                Regex regex = new Regex("\\[|\\]|\\.|\\$");
                                Intrinsics.checkNotNullExpressionValue(string, str2);
                                List<String> listSplit = regex.split(string, 0);
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : listSplit) {
                                    if (((String) obj2).length() > 0) {
                                        arrayList.add(obj2);
                                    }
                                }
                                int size = arrayList.size() - 1;
                                int i = 0;
                                while (true) {
                                    if (i >= size) {
                                        break;
                                    }
                                    int i2 = i + 1;
                                    String str3 = (String) arrayList.get(i);
                                    str = str2;
                                    if (jSONAware instanceof JSONArray) {
                                        list = listListOf;
                                        try {
                                            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.trim(str3, '[', ']'));
                                            if (intOrNull == null || intOrNull.intValue() < 0 || intOrNull.intValue() >= ((JSONArray) jSONAware).size()) {
                                                break;
                                            }
                                            Object obj3 = ((JSONArray) jSONAware).get(intOrNull.intValue());
                                            if (obj3 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.fastjson.JSON");
                                            }
                                            jSONAware = (JSON) obj3;
                                        } catch (Exception e2) {
                                            e = e2;
                                            TMSLogger.m78604e("TMSMetaInfoWrapper", "transform manifest failed", e);
                                        }
                                    } else {
                                        list = listListOf;
                                        if (jSONAware instanceof JSONObject) {
                                            Object obj4 = ((JSONObject) jSONAware).get(str3);
                                            if (obj4 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.fastjson.JSON");
                                            }
                                            jSONAware = (JSON) obj4;
                                        } else {
                                            continue;
                                        }
                                    }
                                    i = i2;
                                    str2 = str;
                                    listListOf = list;
                                }
                            }
                        } else {
                            str = str2;
                            list = listListOf;
                        }
                        str2 = str;
                        listListOf = list;
                    }
                    TMSLogger.m78606i("TMSMetaInfoWrapper", Intrinsics.stringPlus("transform manifest cost ", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis)));
                    Object object = JSON.parseObject(json.toString(), (Class<Object>) AppManifest.class);
                    Intrinsics.checkNotNullExpressionValue(object, "parseObject(json.toStrin… AppManifest::class.java)");
                    return (AppManifest) object;
                }
            } catch (Exception e3) {
                TMSLogger.m78604e("TMSMetaInfoWrapper", "transform manifest failed", e3);
            }
        }
        return appManifest;
    }

    @Nullable
    public final String getAppId() {
        JSONObject bizInfo;
        if (this.mType == Type.AppInfo) {
            AppModel appModel = this.mAppInfo;
            Intrinsics.checkNotNull(appModel);
            return appModel.getAppId();
        }
        AppManifest appManifest = this.mAppManifest;
        Intrinsics.checkNotNull(appManifest);
        AppManifest.AppInfo appInfo = appManifest.getAppInfo();
        if (appInfo == null || (bizInfo = appInfo.getBizInfo()) == null) {
            return null;
        }
        return bizInfo.getString("id");
    }

    @Nullable
    public final String getAppVersion() {
        if (this.mType == Type.AppInfo) {
            AppModel appModel = this.mAppInfo;
            Intrinsics.checkNotNull(appModel);
            AppInfoModel appInfoModel = appModel.getAppInfoModel();
            if (appInfoModel == null) {
                return null;
            }
            return appInfoModel.getDeveloperVersion();
        }
        AppManifest appManifest = this.mAppManifest;
        Intrinsics.checkNotNull(appManifest);
        AppManifest.AppInfo appInfo = appManifest.getAppInfo();
        if (appInfo == null) {
            return null;
        }
        return appInfo.getVersion();
    }

    @Nullable
    public final String getAppName() {
        if (this.mType == Type.AppInfo) {
            AppModel appModel = this.mAppInfo;
            Intrinsics.checkNotNull(appModel);
            AppInfoModel appInfoModel = appModel.getAppInfoModel();
            String alias = appInfoModel == null ? null : appInfoModel.getAlias();
            if (!TextUtils.isEmpty(alias)) {
                return alias;
            }
            AppModel appModel2 = this.mAppInfo;
            Intrinsics.checkNotNull(appModel2);
            AppInfoModel appInfoModel2 = appModel2.getAppInfoModel();
            if (appInfoModel2 == null) {
                return null;
            }
            return appInfoModel2.getName();
        }
        AppManifest appManifest = this.mAppManifest;
        Intrinsics.checkNotNull(appManifest);
        AppManifest.AppInfo appInfo = appManifest.getAppInfo();
        if (appInfo == null) {
            return null;
        }
        return appInfo.getName();
    }

    @Nullable
    public final String getAppLogo() {
        if (this.mType == Type.AppInfo) {
            AppModel appModel = this.mAppInfo;
            Intrinsics.checkNotNull(appModel);
            AppInfoModel appInfoModel = appModel.getAppInfoModel();
            if (appInfoModel == null) {
                return null;
            }
            return appInfoModel.getLogo();
        }
        AppManifest appManifest = this.mAppManifest;
        Intrinsics.checkNotNull(appManifest);
        AppManifest.AppInfo appInfo = appManifest.getAppInfo();
        if (appInfo == null) {
            return null;
        }
        return appInfo.getLogo();
    }

    @Nullable
    public final JSONObject getAppInfoExtendInfo() {
        if (this.mType != Type.AppInfo) {
            return null;
        }
        AppModel appModel = this.mAppInfo;
        Intrinsics.checkNotNull(appModel);
        return appModel.getExtendInfos();
    }

    @Nullable
    public final TemplateConfigModel getTemplateConfig() {
        if (this.mType != Type.AppInfo) {
            return null;
        }
        AppModel appModel = this.mAppInfo;
        Intrinsics.checkNotNull(appModel);
        AppInfoModel appInfoModel = appModel.getAppInfoModel();
        if (appInfoModel == null) {
            return null;
        }
        return appInfoModel.getTemplateConfig();
    }

    @Nullable
    public final List<AppManifest.Page> getManifestPages() {
        if (this.mType != Type.Manifest) {
            return null;
        }
        AppManifest appManifest = this.mAppManifest;
        Intrinsics.checkNotNull(appManifest);
        AppManifest.Container container = appManifest.getContainer();
        if (container == null) {
            return null;
        }
        return container.getPages();
    }

    @Nullable
    public final AppManifest getManifest() {
        return this.mAppManifest;
    }

    @Nullable
    public final String getBizType() {
        AppManifest.AppInfo appInfo;
        JSONObject extendInfos;
        if (this.mType == Type.AppInfo) {
            AppModel appModel = this.mAppInfo;
            if (Intrinsics.areEqual((appModel == null || (extendInfos = appModel.getExtendInfos()) == null) ? null : extendInfos.getString("frameTempType"), "pubArea")) {
                return "TinyApp";
            }
            return null;
        }
        AppManifest appManifest = this.mAppManifest;
        if (appManifest == null || (appInfo = appManifest.getAppInfo()) == null) {
            return null;
        }
        return appInfo.getBizType();
    }
}
