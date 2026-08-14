package com.byazt.yzq;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p326dk.C7521vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p662ss.C10002i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11095w;
import com.byazt.p817zn.C11112ab;
import com.byazt.sto.C10008a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 45, 1706})
public class UgenBanner extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public View f50556a;

    /* JADX INFO: renamed from: dt */
    public final AtomicBoolean f50557dt;

    /* JADX INFO: renamed from: i */
    public WeakReference<ObjectAnimator> f50558i;

    /* JADX INFO: renamed from: t */
    public boolean f50559t;

    /* JADX INFO: renamed from: vf */
    public C9098lg f50560vf;

    /* JADX INFO: renamed from: w */
    public int f50561w;

    public UgenBanner(Context context) {
        super(context);
        this.f50557dt = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: vf */
    public void m53858vf(C7088k c7088k, C10008a c10008a) {
        if (c7088k.mo28284lg() == null || TextUtils.isEmpty(c7088k.mo28284lg().m28041t())) {
            return;
        }
        m53859vf(C7115tn.m28852h(c7088k), c7088k, c10008a, c7088k.mo28284lg().m28041t(), c7088k.mo28422v_(), TextUtils.isEmpty(c7088k.m28526yr()) ? "立即下载" : c7088k.m28526yr(), false);
    }

    public void setTopMargin(int i) {
        this.f50561w = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m53859vf(C7521vf c7521vf, final C7088k c7088k, final C10008a c10008a, final String str, final String str2, final String str3, final boolean z) {
        if (c7521vf == null || this.f50557dt.getAndSet(true) || c7088k.m28385su() == null || TextUtils.isEmpty(c7088k.m28385su().m28759vf())) {
            return;
        }
        C10002i.m48295vf(c7521vf, new C10002i.vf() { // from class: com.byazt.yzq.UgenBanner.1
            @Override // com.byazt.p662ss.C10002i.vf
            /* JADX INFO: renamed from: vf */
            public void mo48229vf(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(RemoteMessageConst.Notification.ICON, c7088k.m28385su().m28759vf());
                    jSONObject2.put("app_name", str);
                    jSONObject2.put("title", str2);
                    jSONObject2.put("button_text", str3);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                UgenBanner ugenBanner = UgenBanner.this;
                ugenBanner.f50556a = ugenBanner.m53855vf(jSONObject, jSONObject2, new InterfaceC9095jq() { // from class: com.byazt.yzq.UgenBanner.1.1
                    @Override // com.byazt.p537nb.InterfaceC9095jq
                    /* JADX INFO: renamed from: vf */
                    public void mo27536vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str4, C11095w.vf vfVar) {
                    }

                    @Override // com.byazt.p537nb.InterfaceC9095jq
                    /* JADX INFO: renamed from: vf */
                    public void mo27537vf(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
                        if (c9101qa.m42687t() != null && "banner_click".equals(c9101qa.m42687t().optString("type"))) {
                            UgenBanner.this.f50556a.setTag(2114387594, Boolean.TRUE);
                            C110371 c110371 = C110371.this;
                            c10008a.mo30494vf(UgenBanner.this.f50556a, null);
                            C110371 c1103712 = C110371.this;
                            if (z) {
                                UgenBanner.this.m53857vf();
                            }
                        }
                    }
                });
            }
        });
        postDelayed(new Runnable() { // from class: com.byazt.yzq.UgenBanner.2
            @Override // java.lang.Runnable
            public void run() {
                UgenBanner.this.m53856a();
            }
        }, C3774b.f5560a);
    }

    /* JADX INFO: renamed from: vf */
    public void m53857vf() {
        ObjectAnimator objectAnimator;
        this.f50559t = true;
        View view = this.f50556a;
        if (view != null) {
            view.setVisibility(8);
        }
        WeakReference<ObjectAnimator> weakReference = this.f50558i;
        if (weakReference == null || (objectAnimator = weakReference.get()) == null) {
            return;
        }
        objectAnimator.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public View m53855vf(JSONObject jSONObject, JSONObject jSONObject2, InterfaceC9095jq interfaceC9095jq) {
        C9098lg c9098lg = new C9098lg(getContext());
        this.f50560vf = c9098lg;
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42662vf = c9098lg.m42662vf(jSONObject);
        this.f50560vf.m42669vf(interfaceC9095jq);
        this.f50560vf.m42657a(jSONObject2);
        if (abstractViewOnTouchListenerC8137tM42662vf == null) {
            return null;
        }
        View viewM36677g = abstractViewOnTouchListenerC8137tM42662vf.m36677g();
        if (viewM36677g != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(abstractViewOnTouchListenerC8137tM42662vf.m36702s(), abstractViewOnTouchListenerC8137tM42662vf.m36734xj());
            layoutParams.leftMargin = C11112ab.m54256t(getContext(), 16.0f);
            layoutParams.rightMargin = C11112ab.m54256t(getContext(), 16.0f);
            viewM36677g.setLayoutParams(layoutParams);
        }
        return viewM36677g;
    }

    /* JADX INFO: renamed from: a */
    public void m53856a() {
        View view = this.f50556a;
        if (view == null || this.f50559t) {
            return;
        }
        FrameLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParamsGenerateDefaultLayoutParams == null) {
            layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        }
        layoutParamsGenerateDefaultLayoutParams.topMargin = this.f50561w;
        addView(this.f50556a, layoutParamsGenerateDefaultLayoutParams);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f50556a, "translationY", -400.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.start();
        this.f50558i = new WeakReference<>(objectAnimatorOfFloat);
    }
}
