package com.anythink.core.common.p145l.p151d;

import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.bridge.IATBaseAdAdapter;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p202v.C5202p;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.l.d.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4835b {

    /* JADX INFO: renamed from: a */
    public static final int f14808a = -1;

    /* JADX INFO: renamed from: b */
    private Map<String, Object> f14809b;

    /* JADX INFO: renamed from: c */
    private Map<String, Object> f14810c;

    /* JADX INFO: renamed from: d */
    private int f14811d;

    /* JADX INFO: renamed from: e */
    private int f14812e;

    /* JADX INFO: renamed from: f */
    private int f14813f;

    /* JADX INFO: renamed from: g */
    private String f14814g;

    /* JADX INFO: renamed from: h */
    private IATBaseAdAdapter f14815h;

    /* JADX INFO: renamed from: i */
    private int f14816i;

    public C4835b(Map<String, Object> map) {
        this.f14816i = 0;
        this.f14809b = map;
        this.f14811d = C5202p.m14642a(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, -1);
        this.f14812e = C5202p.m14642a(map, "ad_type", -1);
        this.f14813f = C5202p.m14642a(map, C4813k.f14653aH, 1);
        this.f14814g = C5202p.m14646a(map, C4813k.f14654aI, "");
        this.f14816i = C5202p.m14642a(map, "render_type", 0);
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m11491a(String str, T t) {
        return (T) C5202p.m14643a(this.f14809b, str, t);
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m11492a() {
        return this.f14809b;
    }

    /* JADX INFO: renamed from: b */
    public final int m11495b() {
        return this.f14812e;
    }

    /* JADX INFO: renamed from: a */
    private void m11487a(int i) {
        this.f14812e = i;
    }

    /* JADX INFO: renamed from: c */
    public final int m11496c() {
        return this.f14813f;
    }

    /* JADX INFO: renamed from: b */
    private void m11489b(int i) {
        this.f14813f = i;
    }

    /* JADX INFO: renamed from: d */
    public final String m11497d() {
        return this.f14814g;
    }

    /* JADX INFO: renamed from: a */
    private void m11488a(String str) {
        this.f14814g = str;
    }

    /* JADX INFO: renamed from: e */
    public final int m11498e() {
        return this.f14811d;
    }

    /* JADX INFO: renamed from: c */
    private void m11490c(int i) {
        this.f14811d = i;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m11499f() {
        return String.valueOf(this.f14811d).equals("2");
    }

    /* JADX INFO: renamed from: g */
    public final boolean m11500g() {
        return String.valueOf(this.f14811d).equals("4");
    }

    /* JADX INFO: renamed from: h */
    public final boolean m11501h() {
        return String.valueOf(this.f14811d).equals("3");
    }

    /* JADX INFO: renamed from: i */
    public final boolean m11502i() {
        return String.valueOf(this.f14811d).equals("1");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m11503j() {
        return String.valueOf(this.f14811d).equals("0");
    }

    /* JADX INFO: renamed from: k */
    public final boolean m11504k() {
        int i;
        int i2 = this.f14811d;
        return (i2 == -1 || (i = this.f14812e) == -1 || i2 == i) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m11505l() {
        return m11504k() && this.f14812e == 0;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m11506m() {
        return m11504k() && this.f14812e == 4;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m11507n() {
        return m11504k() && this.f14812e == 2;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m11508o() {
        return m11504k() && this.f14812e == 3;
    }

    /* JADX INFO: renamed from: p */
    public final int m11509p() {
        return this.f14816i;
    }

    /* JADX INFO: renamed from: q */
    public final Map<String, Object> m11510q() {
        return this.f14810c;
    }

    /* JADX INFO: renamed from: a */
    public final void m11494a(Map<String, Object> map) {
        this.f14810c = map;
    }

    /* JADX INFO: renamed from: r */
    public final IATBaseAdAdapter m11511r() {
        return this.f14815h;
    }

    /* JADX INFO: renamed from: a */
    public final void m11493a(IATBaseAdAdapter iATBaseAdAdapter) {
        this.f14815h = iATBaseAdAdapter;
    }
}
