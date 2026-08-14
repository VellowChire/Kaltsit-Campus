package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.RegionClickView;

/* JADX INFO: renamed from: com.beizi.fusion.vl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6667vl {

    /* JADX INFO: renamed from: e */
    private static String f26820e;

    /* JADX INFO: renamed from: f */
    private static String f26821f;

    /* JADX INFO: renamed from: g */
    private static String f26822g;

    /* JADX INFO: renamed from: h */
    private static String f26823h;

    /* JADX INFO: renamed from: a */
    private Context f26824a;

    /* JADX INFO: renamed from: b */
    private c f26825b;

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.RegionalClickViewBean f26826c = null;

    /* JADX INFO: renamed from: d */
    private Boolean f26827d;

    /* JADX INFO: renamed from: com.beizi.fusion.vl$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6667vl.this.f26825b != null) {
                C6667vl.this.f26825b.mo22376b(C6667vl.f26820e, C6667vl.f26821f, C6667vl.f26822g, C6667vl.f26823h, C6667vl.f26820e, C6667vl.f26821f, C6667vl.f26822g, C6667vl.f26823h);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vl$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                String unused = C6667vl.f26820e = motionEvent.getX() + "";
                String unused2 = C6667vl.f26821f = motionEvent.getY() + "";
                String unused3 = C6667vl.f26822g = motionEvent.getRawX() + "";
                String unused4 = C6667vl.f26823h = motionEvent.getRawY() + "";
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vl$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface c {
        /* JADX INFO: renamed from: b */
        void mo22376b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);
    }

    public C6667vl(Context context) {
        this.f26824a = context;
    }

    /* JADX INFO: renamed from: e */
    public void m25048e() {
        this.f26824a = null;
        this.f26826c = null;
    }

    /* JADX INFO: renamed from: a */
    public void m25045a(AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickViewBean) {
        this.f26826c = regionalClickViewBean;
    }

    /* JADX INFO: renamed from: a */
    public View m25044a(int i, int i2, AdSpacesBean.BuyerBean.PercentPositionBean percentPositionBean, boolean z) {
        if (this.f26824a == null || percentPositionBean == null) {
            return null;
        }
        AbstractC6396mh.m23009b("BeiZis", "adWidthDp = " + i + ",adHeightDp = " + i2);
        RegionClickView regionClickView = new RegionClickView(this.f26824a);
        if (this.f26826c != null) {
            regionClickView.setDownloadApp(this.f26827d);
            regionClickView.setRegionalClickViewBean(this.f26826c);
        }
        regionClickView.setLayoutParams(m25034a(i, i2, percentPositionBean));
        if (z) {
            regionClickView.setOnClickListener(new a());
            regionClickView.setOnTouchListener(new b());
        }
        return regionClickView;
    }

    /* JADX INFO: renamed from: a */
    private ViewGroup.MarginLayoutParams m25034a(int i, int i2, AdSpacesBean.BuyerBean.PercentPositionBean percentPositionBean) {
        int i3;
        int i4;
        int i5;
        String centerX = percentPositionBean.getCenterX();
        String centerY = percentPositionBean.getCenterY();
        String width = percentPositionBean.getWidth();
        String height = percentPositionBean.getHeight();
        float fM25112f = AbstractC6670vo.m25112f(this.f26824a);
        if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
            centerX = "50%";
        }
        if (TextUtils.isEmpty(centerY) || "0".equals(centerY)) {
            AbstractC6396mh.m23008a("BeiZis", "screenHeightDp = " + fM25112f + ",adHeightDp = " + i2);
            if (fM25112f > i2) {
                centerY = "63";
            } else {
                centerY = "188";
            }
        }
        if (TextUtils.isEmpty(width) || "0".equals(width)) {
            width = "325";
        }
        if (TextUtils.isEmpty(height) || "0".equals(height)) {
            height = "65";
        }
        float fM25115i = AbstractC6670vo.m25115i(this.f26824a);
        if (centerX.endsWith("%")) {
            i3 = (Integer.parseInt(centerX.substring(0, centerX.indexOf("%"))) * i) / 100;
        } else {
            i3 = Integer.parseInt(centerX);
        }
        if (centerY.endsWith("%")) {
            i4 = (Integer.parseInt(centerY.substring(0, centerY.indexOf("%"))) * i2) / 100;
        } else {
            i4 = i2 - Integer.parseInt(centerY);
            AbstractC6396mh.m23008a("BeiZis", "adHeightDp = " + i2 + ", centerYInt = " + i4);
        }
        int i6 = 400;
        if (width.endsWith("%")) {
            int i7 = Integer.parseInt(width.substring(0, width.indexOf("%")));
            if (fM25115i >= 400.0f) {
                i6 = (i7 * 400) / 100;
            } else {
                i6 = (((int) fM25115i) * i7) / 100;
            }
        } else {
            int i8 = Integer.parseInt(width);
            if (i8 < 400) {
                i6 = i8;
            }
        }
        if (height.endsWith("%")) {
            i5 = (Integer.parseInt(height.substring(0, height.indexOf("%"))) * i6) / 100;
        } else {
            i5 = Integer.parseInt(height);
        }
        int iM25097a = AbstractC6670vo.m25097a(this.f26824a, i6);
        int iM25097a2 = AbstractC6670vo.m25097a(this.f26824a, i5);
        int iM25097a3 = AbstractC6670vo.m25097a(this.f26824a, i3);
        int iM25097a4 = AbstractC6670vo.m25097a(this.f26824a, i4);
        AbstractC6396mh.m23008a("BeiZis", "widthInt = " + iM25097a + ",heightInt = " + iM25097a2);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(iM25097a, iM25097a2);
        AbstractC6396mh.m23008a("BeiZis", "centerYInt = " + iM25097a4 + ",centerXInt = " + iM25097a3 + ",adWidthDp = " + i + ",adHeightDp = " + i2);
        marginLayoutParams.topMargin = iM25097a4 - (iM25097a2 / 2);
        marginLayoutParams.leftMargin = iM25097a3 - (iM25097a / 2);
        return marginLayoutParams;
    }

    /* JADX INFO: renamed from: a */
    public void m25046a(c cVar) {
        this.f26825b = cVar;
    }

    /* JADX INFO: renamed from: a */
    public void m25047a(Boolean bool) {
        this.f26827d = bool;
    }
}
