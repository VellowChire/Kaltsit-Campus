package com.taobao.android.weex_ability;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTHitBuilders;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.statistic.EnumC20870CT;
import com.taobao.statistic.TBS$Adv;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public final class WXUserTrackModule extends WeexInnerModule {
    private static final String CLICK = "click";
    private static final String CLICK_WITH_PAGENAME = "clickWithPageName";
    public static final String CUSTOM = "other";
    private static final String ENTER = "enter";
    private static final String EXPOSE = "expose";
    public static final String[] METHODS = {"commit", "commitut", "commitEvent", "customAdvance", "pageAppear", "pageDisAppear", "updateNextPageUtparam", "updatePageUtparam", "skipPage", "getPageSpmUrl", "getPageSpmPre", "updatePageProperties"};
    public static final String NAME = "userTrack";
    private static final String UPDATE_NEXT_PROP = "updateNextProp";

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        switch (str2) {
            case "commit":
                argCount(weexValueArr, 4);
                final String stringValueOrNull = getArg(weexValueArr, 0).toStringValueOrNull();
                final String stringValueOrNull2 = getArg(weexValueArr, 1).toStringValueOrNull();
                final String stringValueOrNull3 = getArg(weexValueArr, 2).toStringValueOrNull();
                final JSONObject jSONObjectOrNull = getArg(weexValueArr, 3).toJSONObjectOrNull();
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.commit(stringValueOrNull, stringValueOrNull2, stringValueOrNull3, jSONObjectOrNull);
                    }
                });
                break;
            case "pageDisAppear":
                argCount(weexValueArr, 0);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.6
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.pageDisAppear();
                    }
                });
                break;
            case "commitut":
                argCount(weexValueArr, 8);
                final String stringValueOrNull4 = getArg(weexValueArr, 0).toStringValueOrNull();
                final String stringValueOrNull5 = getArg(weexValueArr, 1).toStringValueOrNull();
                final String stringValueOrNull6 = getArg(weexValueArr, 2).toStringValueOrNull();
                final String stringValueOrNull7 = getArg(weexValueArr, 3).toStringValueOrNull();
                final String stringValueOrNull8 = getArg(weexValueArr, 4).toStringValueOrNull();
                final String stringValueOrNull9 = getArg(weexValueArr, 5).toStringValueOrNull();
                final String stringValueOrNull10 = getArg(weexValueArr, 6).toStringValueOrNull();
                final JSONObject jSONObjectOrNull2 = getArg(weexValueArr, 7).toJSONObjectOrNull();
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.2
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.commitut(stringValueOrNull4, stringValueOrNull5, stringValueOrNull6, stringValueOrNull7, stringValueOrNull8, stringValueOrNull9, stringValueOrNull10, jSONObjectOrNull2);
                    }
                });
                break;
            case "updatePageProperties":
                argCount(weexValueArr, 1);
                final JSONObject jSONObjectOrNull3 = getArg(weexValueArr, 0).toJSONObjectOrNull();
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.12
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.updatePageProperties(jSONObjectOrNull3);
                    }
                });
                break;
            case "customAdvance":
                argCount(weexValueArr, 6);
                final String stringValueOrNull11 = getArg(weexValueArr, 0).toStringValueOrNull();
                final int intValue = getArg(weexValueArr, 1).toIntValue();
                final String stringValueOrNull12 = getArg(weexValueArr, 2).toStringValueOrNull();
                final String stringValueOrNull13 = getArg(weexValueArr, 3).toStringValueOrNull();
                final String stringValueOrNull14 = getArg(weexValueArr, 4).toStringValueOrNull();
                final JSONObject jSONObjectOrNull4 = getArg(weexValueArr, 5).toJSONObjectOrNull();
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.4
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.customAdvance(stringValueOrNull11, intValue, stringValueOrNull12, stringValueOrNull13, stringValueOrNull14, jSONObjectOrNull4);
                    }
                });
                break;
            case "pageAppear":
                argCount(weexValueArr, 0);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.5
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.pageAppear();
                    }
                });
                break;
            case "getPageSpmPre":
                argCount(weexValueArr, 1);
                final WeexCallback callback = getCallback(weexValueArr, 0);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.11
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.getPageSpmPre(callback);
                    }
                });
                break;
            case "getPageSpmUrl":
                argCount(weexValueArr, 1);
                final WeexCallback callback2 = getCallback(weexValueArr, 0);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.10
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.getPageSpmUrl(callback2);
                    }
                });
                break;
            case "updateNextPageUtparam":
                argCount(weexValueArr, 1);
                final String stringValueOrNull15 = getArg(weexValueArr, 0).toStringValueOrNull();
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.7
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.updateNextPageUtparam(stringValueOrNull15);
                    }
                });
                break;
            case "commitEvent":
                argCount(weexValueArr, 6);
                final String stringValueOrNull16 = getArg(weexValueArr, 0).toStringValueOrNull();
                final int intValue2 = getArg(weexValueArr, 1).toIntValue();
                final String stringValueOrNull17 = getArg(weexValueArr, 2).toStringValueOrNull();
                final String stringValueOrNull18 = getArg(weexValueArr, 3).toStringValueOrNull();
                final String stringValueOrNull19 = getArg(weexValueArr, 4).toStringValueOrNull();
                final JSONObject jSONObjectOrNull5 = getArg(weexValueArr, 5).toJSONObjectOrNull();
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.3
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.commitEvent(stringValueOrNull16, intValue2, stringValueOrNull17, stringValueOrNull18, stringValueOrNull19, jSONObjectOrNull5);
                    }
                });
                break;
            case "updatePageUtparam":
                argCount(weexValueArr, 1);
                final String stringValueOrNull20 = getArg(weexValueArr, 0).toStringValueOrNull();
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.8
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.updatePageUtparam(stringValueOrNull20);
                    }
                });
                break;
            case "skipPage":
                argCount(weexValueArr, 0);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.WXUserTrackModule.9
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXUserTrackModule.this.skipPage();
                    }
                });
                break;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commit(String str, String str2, String str3, JSONObject jSONObject) {
        commitut(str, BiddingConst.ADN_ID.OTHER, str2, str3, "", "", "", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commitut(String str, String str2, String str3, String str4, String str5, String str6, String str7, JSONObject jSONObject) {
        if (instanceIllegal()) {
            return;
        }
        Map<String, String> stringMap = toStringMap(jSONObject);
        if ("click".equals(str)) {
            click(str3, str4, stringMap);
            return;
        }
        if (EXPOSE.equals(str)) {
            expose(str3, str2, str5, str6, str7, stringMap);
            return;
        }
        if (ENTER.equals(str)) {
            enter(str3, str4, stringMap);
            return;
        }
        if ("other".equals(str)) {
            custom(str3, str5, stringMap);
        } else if (UPDATE_NEXT_PROP.equals(str)) {
            updateNextProp(stringMap);
        } else if (CLICK_WITH_PAGENAME.equals(str)) {
            clickWithPageName(str3, "click", str4, toStringMap(jSONObject));
        }
    }

    private void clickWithPageName(String str, String str2, String str3, Map<String, String> map) {
        if (str == null || str2 == null || str3 == null || map == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            TBS$Adv.ctrlClickedOnPage(str, EnumC20870CT.Button, str3, sb.toString());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commitEvent(String str, int i, String str2, String str3, String str4, JSONObject jSONObject) {
        custom(str, str2, toStringMap(jSONObject));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void customAdvance(String str, int i, String str2, String str3, String str4, JSONObject jSONObject) {
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(str, i, str2, str3, str4, toStringMap(jSONObject)).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pageAppear() {
        if (instanceIllegal()) {
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().pageAppearDonotSkip(getWeexInstance().getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pageDisAppear() {
        if (instanceIllegal()) {
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(getWeexInstance().getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNextPageUtparam(String str) {
        if (instanceIllegal()) {
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePageUtparam(String str) {
        if (instanceIllegal()) {
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().updatePageUtparam(getWeexInstance().getContext(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void skipPage() {
        if (instanceIllegal()) {
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().skipPage(getWeexInstance().getContext());
    }

    private boolean instanceIllegal() {
        return !(getWeexInstance().getContext() instanceof Activity);
    }

    private void click(String str, String str2, Map<String, String> map) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        UTHitBuilders.UTControlHitBuilder uTControlHitBuilder = !TextUtils.isEmpty(str) ? new UTHitBuilders.UTControlHitBuilder(str, str2) : new UTHitBuilders.UTControlHitBuilder(str2);
        uTControlHitBuilder.setProperties(map);
        UTAnalytics.getInstance().getDefaultTracker().send(uTControlHitBuilder.build());
    }

    private void enter(String str, String str2, Map<String, String> map) {
        UTAnalytics.getInstance().getDefaultTracker().updatePageName(getWeexInstance().getContext(), str);
        UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(getWeexInstance().getContext(), map);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().updatePageUrl(getWeexInstance().getContext(), Uri.parse(str2));
    }

    private void expose(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        int i = 2201;
        try {
            int i2 = Integer.parseInt(str2);
            if (i2 > 0) {
                i = i2;
            }
        } catch (NumberFormatException unused) {
        }
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(str, i, str3, str4, str5, map).build());
    }

    private void custom(String str, String str2, Map<String, String> map) {
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str2);
        uTCustomHitBuilder.setEventPage(str);
        uTCustomHitBuilder.setProperties(map);
        UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
    }

    private void updateNextProp(Map<String, String> map) {
        UTAnalytics.getInstance().getDefaultTracker().updateNextPageProperties(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPageSpmUrl(WeexCallback weexCallback) {
        String pageSpmUrl;
        if (!(getWeexInstance().getContext() instanceof Activity)) {
            pageSpmUrl = "";
        } else {
            pageSpmUrl = UTAnalytics.getInstance().getDefaultTracker().getPageSpmUrl((Activity) getWeexInstance().getContext());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("spmUrl", (Object) pageSpmUrl);
        weexCallback.invoke(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPageSpmPre(WeexCallback weexCallback) {
        String pageSpmPre;
        if (!(getWeexInstance().getContext() instanceof Activity)) {
            pageSpmPre = "";
        } else {
            pageSpmPre = UTAnalytics.getInstance().getDefaultTracker().getPageSpmPre((Activity) getWeexInstance().getContext());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("spmPre", (Object) pageSpmPre);
        weexCallback.invoke(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePageProperties(JSONObject jSONObject) {
        UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(getWeexInstance().getContext(), toStringMap(jSONObject));
    }

    private Map<String, String> toStringMap(@Nullable JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            map.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }
}
