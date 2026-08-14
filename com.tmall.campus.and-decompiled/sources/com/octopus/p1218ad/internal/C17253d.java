package com.octopus.p1218ad.internal;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1260c.C17248p;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.octopus.ad.internal.d */
/* JADX INFO: compiled from: AdParameters.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17253d {

    /* JADX INFO: renamed from: a */
    private static HashSet<String> f63792a;

    /* JADX INFO: renamed from: b */
    private WeakReference<Context> f63793b;

    /* JADX INFO: renamed from: d */
    private String f63795d;

    /* JADX INFO: renamed from: e */
    private String f63796e;

    /* JADX INFO: renamed from: f */
    private String f63797f;

    /* JADX INFO: renamed from: g */
    private String f63798g;

    /* JADX INFO: renamed from: h */
    private long f63799h;

    /* JADX INFO: renamed from: i */
    private long f63800i;

    /* JADX INFO: renamed from: j */
    private long f63801j;

    /* JADX INFO: renamed from: q */
    private String f63808q;

    /* JADX INFO: renamed from: r */
    private boolean f63809r;

    /* JADX INFO: renamed from: s */
    private boolean f63810s;

    /* JADX INFO: renamed from: v */
    private String f63813v;

    /* JADX INFO: renamed from: c */
    private EnumC17305p f63794c = EnumC17305p.PREFETCH;

    /* JADX INFO: renamed from: k */
    private int f63802k = 3;

    /* JADX INFO: renamed from: l */
    private boolean f63803l = false;

    /* JADX INFO: renamed from: m */
    private int f63804m = -1;

    /* JADX INFO: renamed from: n */
    private int f63805n = -1;

    /* JADX INFO: renamed from: o */
    private int f63806o = -1;

    /* JADX INFO: renamed from: p */
    private int f63807p = -1;

    /* JADX INFO: renamed from: t */
    private boolean f63811t = false;

    /* JADX INFO: renamed from: u */
    private boolean f63812u = false;

    /* JADX INFO: renamed from: j */
    public int m75189j() {
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public int m75190k() {
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public void m75169a(boolean z) {
        this.f63811t = z;
    }

    /* JADX INFO: renamed from: a */
    public String m75164a() {
        return this.f63813v;
    }

    /* JADX INFO: renamed from: a */
    public void m75168a(String str) {
        this.f63813v = str;
    }

    public C17253d(Context context, String str) {
        this.f63813v = "";
        this.f63793b = new WeakReference<>(context);
        this.f63813v = str;
    }

    /* JADX INFO: renamed from: b */
    public Context m75170b() {
        if (this.f63793b.get() != null) {
            return this.f63793b.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public String m75175c() {
        return this.f63795d;
    }

    /* JADX INFO: renamed from: b */
    public void m75173b(String str) {
        this.f63795d = str;
    }

    /* JADX INFO: renamed from: c */
    public void m75178c(String str) {
        this.f63796e = str;
    }

    /* JADX INFO: renamed from: d */
    public String m75180d() {
        return this.f63796e;
    }

    /* JADX INFO: renamed from: e */
    public String m75183e() {
        if (TextUtils.isEmpty(this.f63797f)) {
            return this.f63813v;
        }
        return this.f63797f;
    }

    /* JADX INFO: renamed from: d */
    public void m75181d(String str) {
        this.f63797f = str;
    }

    /* JADX INFO: renamed from: f */
    public String m75185f() {
        return this.f63798g;
    }

    /* JADX INFO: renamed from: e */
    public void m75184e(String str) {
        this.f63798g = str;
    }

    /* JADX INFO: renamed from: g */
    public long m75186g() {
        return this.f63800i;
    }

    /* JADX INFO: renamed from: a */
    public void m75166a(long j) {
        this.f63800i = j;
    }

    /* JADX INFO: renamed from: h */
    public long m75187h() {
        return this.f63799h;
    }

    /* JADX INFO: renamed from: b */
    public void m75172b(long j) {
        this.f63799h = j;
    }

    /* JADX INFO: renamed from: i */
    public long m75188i() {
        return this.f63801j;
    }

    /* JADX INFO: renamed from: c */
    public void m75177c(long j) {
        this.f63801j = j;
    }

    /* JADX INFO: renamed from: a */
    public void m75165a(int i) {
        this.f63802k = i;
    }

    /* JADX INFO: renamed from: l */
    public boolean m75191l() {
        return this.f63809r;
    }

    /* JADX INFO: renamed from: b */
    public void m75174b(boolean z) {
        this.f63809r = z;
    }

    /* JADX INFO: renamed from: m */
    public boolean m75192m() {
        return this.f63810s;
    }

    /* JADX INFO: renamed from: c */
    public void m75179c(boolean z) {
        this.f63810s = z;
    }

    /* JADX INFO: renamed from: b */
    public void m75171b(int i) {
        this.f63806o = i;
    }

    /* JADX INFO: renamed from: n */
    public int m75193n() {
        return this.f63806o;
    }

    /* JADX INFO: renamed from: c */
    public void m75176c(int i) {
        this.f63807p = i;
    }

    /* JADX INFO: renamed from: o */
    public int m75194o() {
        return this.f63807p;
    }

    /* JADX INFO: renamed from: d */
    public void m75182d(boolean z) {
        this.f63803l = z;
    }

    /* JADX INFO: renamed from: p */
    public boolean m75195p() {
        return this.f63803l;
    }

    /* JADX INFO: renamed from: a */
    public void m75167a(EnumC17305p enumC17305p) {
        this.f63794c = enumC17305p;
    }

    /* JADX INFO: renamed from: q */
    public EnumC17305p m75196q() {
        return this.f63794c;
    }

    /* JADX INFO: renamed from: r */
    public boolean m75197r() {
        if (C17306q.m75560a().f64262t != null && !C17248p.m75148a(C17306q.m75560a().m75597k()) && !C17248p.m75148a(this.f63795d)) {
            return true;
        }
        C17238f.m75102e(C17238f.f63732a, C17238f.m75089a(C17080R.string.no_identification));
        return false;
    }

    /* JADX INFO: renamed from: s */
    public String m75198s() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = m75170b().getResources().getConfiguration().orientation == 2 ? IAdInterListener.AdReqParam.HEIGHT : "v";
            this.f63808q = str;
            if (!C17248p.m75148a(str)) {
                jSONObject.put("mOrientation", this.f63808q);
            }
            if (this.f63804m > 0 && this.f63805n > 0) {
                jSONObject.put("size", this.f63804m + "x" + this.f63805n);
            }
            int iM75194o = m75194o();
            int iM75193n = m75193n();
            if (iM75194o > 0 && iM75193n > 0) {
                EnumC17305p enumC17305p = this.f63794c;
                EnumC17305p enumC17305p2 = EnumC17305p.INTERSTITIAL;
                if (!enumC17305p.equals(enumC17305p2) && (this.f63804m < 0 || this.f63805n < 0)) {
                    jSONObject.put("max_size", iM75193n + "x" + iM75194o);
                } else if (this.f63794c.equals(enumC17305p2)) {
                    jSONObject.put("size", iM75193n + "x" + iM75194o);
                }
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            C17238f.m75102e(C17238f.f63739h, "Failed to encode adUnitParams, err = " + e.getMessage());
            return "";
        }
    }
}
