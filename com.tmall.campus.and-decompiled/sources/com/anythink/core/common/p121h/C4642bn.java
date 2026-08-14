package com.anythink.core.common.p121h;

import com.anythink.core.api.ATAdRequest;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.bn */
/* JADX INFO: loaded from: classes2.dex */
public class C4642bn {

    /* JADX INFO: renamed from: a */
    private String f12824a;

    /* JADX INFO: renamed from: b */
    private String f12825b;

    /* JADX INFO: renamed from: c */
    private String f12826c;

    /* JADX INFO: renamed from: d */
    private String f12827d;

    /* JADX INFO: renamed from: e */
    private int f12828e;

    /* JADX INFO: renamed from: f */
    private Map<String, Object> f12829f;

    /* JADX INFO: renamed from: g */
    private Map<String, Object> f12830g;

    /* JADX INFO: renamed from: h */
    private Map<String, String> f12831h;

    /* JADX INFO: renamed from: i */
    private JSONObject f12832i;

    /* JADX INFO: renamed from: j */
    private String f12833j;

    /* JADX INFO: renamed from: k */
    private JSONObject f12834k;

    /* JADX INFO: renamed from: l */
    private ATAdRequest f12835l;

    /* JADX INFO: renamed from: m */
    private boolean f12836m;

    /* JADX INFO: renamed from: n */
    private boolean f12837n;

    /* JADX INFO: renamed from: o */
    private String f12838o;

    /* JADX INFO: renamed from: p */
    private String f12839p;

    public C4642bn(String str, String str2, String str3, String str4, Map<String, Object> map, Map<String, Object> map2, JSONObject jSONObject, ATAdRequest aTAdRequest) {
        this.f12824a = str;
        this.f12825b = str2;
        this.f12826c = str3;
        this.f12827d = str4;
        this.f12829f = map;
        this.f12830g = map2;
        this.f12832i = jSONObject;
        this.f12835l = aTAdRequest;
        this.f12838o = UUID.randomUUID().toString();
    }

    public C4642bn(String str, String str2, String str3, String str4) {
        this.f12832i = null;
        this.f12824a = str;
        this.f12825b = str2;
        this.f12826c = str3;
        this.f12833j = str4;
        this.f12838o = UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: b */
    public final String m9422b() {
        return this.f12824a;
    }

    /* JADX INFO: renamed from: b */
    private void m9411b(String str) {
        this.f12824a = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m9424c() {
        return this.f12825b;
    }

    /* JADX INFO: renamed from: c */
    private void m9413c(String str) {
        this.f12825b = str;
    }

    /* JADX INFO: renamed from: d */
    public final String m9425d() {
        return this.f12826c;
    }

    /* JADX INFO: renamed from: d */
    private void m9415d(String str) {
        this.f12826c = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m9426e() {
        return this.f12827d;
    }

    /* JADX INFO: renamed from: e */
    private void m9416e(String str) {
        this.f12827d = str;
    }

    /* JADX INFO: renamed from: f */
    public final Map<String, Object> m9427f() {
        return this.f12829f;
    }

    /* JADX INFO: renamed from: b */
    private void m9412b(Map<String, Object> map) {
        this.f12829f = map;
    }

    /* JADX INFO: renamed from: g */
    public final Map<String, Object> m9428g() {
        return this.f12830g;
    }

    /* JADX INFO: renamed from: c */
    private void m9414c(Map<String, Object> map) {
        this.f12830g = map;
    }

    /* JADX INFO: renamed from: h */
    public final int m9429h() {
        return this.f12828e;
    }

    /* JADX INFO: renamed from: a */
    public final void m9417a(int i) {
        this.f12828e = i;
    }

    /* JADX INFO: renamed from: i */
    public final Map<String, String> m9430i() {
        return this.f12831h;
    }

    /* JADX INFO: renamed from: a */
    public final void m9419a(Map<String, String> map) {
        this.f12831h = map;
    }

    /* JADX INFO: renamed from: j */
    public final ATAdRequest m9431j() {
        return this.f12835l;
    }

    /* JADX INFO: renamed from: k */
    public final String m9432k() {
        return this.f12838o;
    }

    public String toString() {
        return "PlaceStrategyLoaderParams{appId='" + this.f12824a + DinamicTokenizer.TokenSQ + ", appKey='" + this.f12825b + DinamicTokenizer.TokenSQ + ", placeId='" + this.f12826c + DinamicTokenizer.TokenSQ + ", settingId='" + this.f12827d + DinamicTokenizer.TokenSQ + ", fistReqPlaceStrategyFlag=" + this.f12828e + ", customMap=" + this.f12829f + ", tkExtraMap=" + this.f12830g + ", cachedMap=" + this.f12831h + ", reqReason='" + this.f12839p + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: l */
    public final JSONObject m9433l() {
        return this.f12832i;
    }

    /* JADX INFO: renamed from: m */
    public final String m9434m() {
        return this.f12833j;
    }

    /* JADX INFO: renamed from: n */
    public final JSONObject m9435n() {
        return this.f12834k;
    }

    /* JADX INFO: renamed from: a */
    public final void m9420a(JSONObject jSONObject) {
        this.f12834k = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private boolean m9410a() {
        return this.f12836m;
    }

    /* JADX INFO: renamed from: a */
    public final void m9421a(boolean z) {
        this.f12836m = z;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m9436o() {
        return this.f12837n;
    }

    /* JADX INFO: renamed from: b */
    public final void m9423b(boolean z) {
        this.f12837n = z;
    }

    /* JADX INFO: renamed from: p */
    public final String m9437p() {
        return this.f12839p;
    }

    /* JADX INFO: renamed from: a */
    public final void m9418a(String str) {
        this.f12839p = str;
    }
}
