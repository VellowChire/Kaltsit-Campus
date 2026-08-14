package com.taobao.themis.web.cache;

import com.anythink.core.common.p183r.C5084g;
import com.p1574uc.webview.export.WebView;
import com.taobao.android.abilityidl.ability.CacheTrackerResource;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.adapter.IUserTrackerAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CachePageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class CachePageExtension implements IPageExtension {
    public boolean enableCacheTrafficTagging;

    @Nullable
    public String pageUrl;

    @NotNull
    public final ConcurrentHashMap<String, List<String>> zcacheResponseMap = new ConcurrentHashMap<>();

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final HashMap<String, String> COMPRESS_PATTERNS = MapsKt__MapsKt.hashMapOf(TuplesKt.m86450to("https://gw.alicdn.com", "gw"), TuplesKt.m86450to("https://g.alicdn.com", C5084g.f16817a), TuplesKt.m86450to("https://img.alicdn.com", AtomString.ATOM_EXT_img));

    /* JADX INFO: compiled from: CachePageExtension.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final boolean isWhiteListPage(@NotNull String curPageUrl) {
            Intrinsics.checkNotNullParameter(curPageUrl, "curPageUrl");
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) TMSConfigUtils.cacheTrafficTaggingWhiteList(), new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.startsWith$default(curPageUrl, (String) it.next(), false, 2, null)) {
                    TMSLogger.m78606i("HDCache", "命中白名单");
                    return true;
                }
            }
            TMSLogger.m78606i("HDCache", Intrinsics.stringPlus("未命中白名单，当前页面: ", curPageUrl));
            return false;
        }
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IPageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        IPageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.enableCacheTrafficTagging = TMSConfigUtils.enableCacheTrafficTagging();
    }

    public final void onResourceReceivedZCacheInfo(@Nullable String str, @NotNull String zcacheInfo) {
        List<String> listPutIfAbsent;
        Intrinsics.checkNotNullParameter(zcacheInfo, "zcacheInfo");
        if (!this.enableCacheTrafficTagging || str == null) {
            return;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = this.zcacheResponseMap;
        List<String> listSynchronizedList = concurrentHashMap.get(str);
        if (listSynchronizedList == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(str, (listSynchronizedList = Collections.synchronizedList(new ArrayList(1))))) != null) {
            listSynchronizedList = listPutIfAbsent;
        }
        listSynchronizedList.add(zcacheInfo);
    }

    public final String compressUrl(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        for (Map.Entry<String, String> entry : COMPRESS_PATTERNS.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (StringsKt__StringsJVMKt.startsWith$default(str, key, false, 2, null)) {
                return StringsKt__StringsJVMKt.replace$default(str, key, value, false, 4, (Object) null);
            }
        }
        return str;
    }

    public final Integer extractZCacheErrorCode(String str) {
        String strSubstring = str.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, SymbolExpUtil.SYMBOL_COMMA, 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        return StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstring);
    }

    public final void cacheTrackerMergeAndReport(@Nullable List<CacheTrackerResource> list, @NotNull String pageUrl) {
        String strRemove;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (this.enableCacheTrafficTagging && Companion.isWhiteListPage(pageUrl)) {
            StringBuilder sb = new StringBuilder();
            sb.append((String) StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(pageUrl, "https://", "", false, 4, (Object) null), new String[]{"?"}, false, 0, 6, (Object) null).get(0));
            sb.append("#");
            if (list != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    CacheTrackerResource cacheTrackerResource = (CacheTrackerResource) obj;
                    String str4 = cacheTrackerResource.name;
                    List<String> list2 = this.zcacheResponseMap.get(str4);
                    List<String> list3 = list2;
                    if (list3 == null || list3.isEmpty()) {
                        TMSLogger.m78603e("HDCache", "无ZCacheInfo, url=" + str4 + ", map=" + this.zcacheResponseMap);
                        strRemove = "-";
                    } else {
                        strRemove = list2.remove(0);
                    }
                    Integer numExtractZCacheErrorCode = extractZCacheErrorCode(strRemove);
                    if (Intrinsics.areEqual(cacheTrackerResource.cacheTag, "zcache")) {
                        str3 = "";
                        str2 = AgooConstants.ACK_PACK_NOBIND;
                    } else {
                        if (numExtractZCacheErrorCode != null && RangesKt___RangesKt.until(3000, 3100).contains(numExtractZCacheErrorCode.intValue())) {
                            str = "20";
                        } else {
                            str = "99";
                        }
                        str2 = str;
                        String str5 = cacheTrackerResource.cacheTag;
                        if (Intrinsics.areEqual(str5, "httpcache")) {
                            str3 = ",4";
                        } else {
                            str3 = Intrinsics.areEqual(str5, "http304") ? ",3" : ",1";
                        }
                    }
                    sb.append("#");
                    sb.append(compressUrl(str4));
                    sb.append("|");
                    sb.append(strRemove);
                    sb.append("|");
                    sb.append(str2);
                    sb.append(str3);
                    sb.append("|");
                    sb.append(cacheTrackerResource.transferSize);
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    sb.append(cacheTrackerResource.encodedBodySize);
                    sb.append("|-|-|-");
                    i = i2;
                }
            }
            IUserTrackerAdapter iUserTrackerAdapter = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
            if (iUserTrackerAdapter == null) {
                return;
            }
            iUserTrackerAdapter.customAdvance("19999", "Page_Themis_cache", "report", "", null, MapsKt__MapsKt.hashMapOf(TuplesKt.m86450to("v", sb.toString())));
        }
    }

    public final void onPageStarted(@NotNull WebView view, @NotNull String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.enableCacheTrafficTagging && Companion.isWhiteListPage(url)) {
            view.evaluateJavascript("window.addEventListener(\"load\",function(){if(!window.__tms_frontend_report_cache&&typeof window.__megability_bridge__!==\"undefined\"&&window.__megability_bridge__.asyncCall){var domains=[\"gw.alicdn.com\",\"g.alicdn.com\",\"img.alicdn.com\"];window.__megability_bridge__.asyncCall(\"CacheTracker\",\"report\",{resources:performance.getEntriesByType(\"resource\").filter(function(entry){const url=new URL(entry.name);return url.protocol===\"https:\"&&domains.includes(url.host)}).slice(0,150).map(function(entry){var cacheTag;var name=entry.name;var transferSize=entry.transferSize;var encodedBodySize=entry.encodedBodySize;var workerStart=entry.workerStart;if(transferSize===300)cacheTag=\"http304\";else if(transferSize===0&&(encodedBodySize>0||workerStart>0))cacheTag=\"httpcache\";else if(transferSize===0&&encodedBodySize===0)cacheTag=\"zcache\";else if(transferSize>0&&transferSize-encodedBodySize===300)cacheTag=\"miss\";return{name:name,cacheTag:cacheTag,transferSize:transferSize,encodedBodySize:encodedBodySize,workerStart:workerStart}})});}});", null);
            this.pageUrl = url;
        }
    }
}
