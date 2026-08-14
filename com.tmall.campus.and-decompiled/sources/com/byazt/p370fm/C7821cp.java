package com.byazt.p370fm;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.p271az.C7069dg;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7108qa;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fm.cp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 193})
public class C7821cp {

    /* JADX INFO: renamed from: a */
    public int f33439a;

    /* JADX INFO: renamed from: dt */
    public int f33440dt;

    /* JADX INFO: renamed from: g */
    public NativeExpressView f33441g;

    /* JADX INFO: renamed from: i */
    public String f33442i;

    /* JADX INFO: renamed from: mj */
    public boolean f33443mj = true;

    /* JADX INFO: renamed from: t */
    public List<C7108qa> f33444t;

    /* JADX INFO: renamed from: vf */
    public double f33445vf;

    /* JADX INFO: renamed from: w */
    public List<AbstractViewOnTouchListenerC8137t<View>> f33446w;

    /* JADX INFO: renamed from: y */
    public int f33447y;

    public C7821cp(C7088k c7088k, JSONObject jSONObject, NativeExpressView nativeExpressView) {
        C7108qa c7108qaM28747vf;
        this.f33440dt = -1;
        this.f33447y = -1;
        this.f33441g = nativeExpressView;
        this.f33447y = C11136po.m54547vf(c7088k);
        if (jSONObject != null) {
            this.f33445vf = jSONObject.optDouble("slide_threshold", 0.0d);
            this.f33439a = jSONObject.optInt("direction", 30);
            this.f33440dt = jSONObject.optInt("type", -1);
            this.f33442i = jSONObject.optString("rgb_color");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rects");
            if (jSONArrayOptJSONArray != null) {
                this.f33444t = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (c7108qaM28747vf = C7108qa.m28747vf(jSONObjectOptJSONObject)) != null) {
                        this.f33444t.add(c7108qaM28747vf);
                    }
                }
            }
        }
        List<C7108qa> list = this.f33444t;
        C8826qa.m41136vf("xdy", "priority:" + this.f33447y + " dirction:" + this.f33439a + " type:" + this.f33440dt + " hold:" + this.f33445vf + " size:" + (list != null ? list.size() : 0));
    }

    /* JADX INFO: renamed from: vf */
    public void m34505vf(NativeExpressView nativeExpressView) {
        if (this.f33444t != null) {
            Context context = nativeExpressView.getContext();
            for (C7108qa c7108qa : this.f33444t) {
                View siteGestureView = new SiteGestureView(context, new C7069dg(this.f33440dt, this.f33445vf, this.f33439a, this.f33447y), this);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C11112ab.m54256t(context, (float) c7108qa.f29497t), C11112ab.m54256t(context, (float) c7108qa.f29496dt));
                layoutParams.leftMargin = C11112ab.m54256t(context, (float) c7108qa.f29498vf);
                layoutParams.topMargin = C11112ab.m54256t(context, (float) c7108qa.f29495a);
                try {
                    if (!TextUtils.isEmpty(this.f33442i) && C8826qa.m41130t()) {
                        siteGestureView.setBackgroundColor(Color.parseColor(this.f33442i));
                    }
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
                nativeExpressView.addView(siteGestureView, layoutParams);
                C8826qa.m41136vf("xdy", "(" + c7108qa.f29498vf + SymbolExpUtil.SYMBOL_COMMA + c7108qa.f29495a + SymbolExpUtil.SYMBOL_COMMA + c7108qa.f29497t + SymbolExpUtil.SYMBOL_COMMA + c7108qa.f29496dt + ")");
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m34507vf() {
        View viewM36677g;
        List<AbstractViewOnTouchListenerC8137t<View>> list = this.f33446w;
        if (list == null || list.size() == 0) {
            return false;
        }
        for (AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t : this.f33446w) {
            if (abstractViewOnTouchListenerC8137t != null && (viewM36677g = abstractViewOnTouchListenerC8137t.m36677g()) != null && viewM36677g.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public void m34506vf(List<AbstractViewOnTouchListenerC8137t<View>> list) {
        this.f33446w = list;
    }

    /* JADX INFO: renamed from: vf */
    public void m34503vf(MotionEvent motionEvent) {
        this.f33441g.m34444vf(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    public void m34500a() {
        this.f33441g.m34432c();
    }

    /* JADX INFO: renamed from: vf */
    public void m34504vf(View view, int i, InterfaceC8047t interfaceC8047t, C7069dg c7069dg) {
        NativeExpressView nativeExpressView = this.f33441g;
        if (nativeExpressView != null) {
            nativeExpressView.m34445vf(view, i, interfaceC8047t, c7069dg);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m34502t() {
        return this.f33443mj;
    }

    /* JADX INFO: renamed from: dt */
    public void m34501dt() {
        this.f33443mj = false;
    }
}
