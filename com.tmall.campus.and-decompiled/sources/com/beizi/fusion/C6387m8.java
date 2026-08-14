package com.beizi.fusion;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.m8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6387m8 {

    /* JADX INFO: renamed from: a */
    private Context f25188a;

    /* JADX INFO: renamed from: b */
    private AdSpacesBean.BuyerBean.FullScreenClickBean f25189b;

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.FullScreenClickBean f25190c;

    /* JADX INFO: renamed from: e */
    private int f25192e;

    /* JADX INFO: renamed from: d */
    private b f25191d = null;

    /* JADX INFO: renamed from: f */
    private boolean f25193f = false;

    /* JADX INFO: renamed from: com.beizi.fusion.m8$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        float f25194a;

        /* JADX INFO: renamed from: b */
        float f25195b;

        /* JADX INFO: renamed from: c */
        float f25196c;

        /* JADX INFO: renamed from: d */
        float f25197d;

        /* JADX INFO: renamed from: e */
        float f25198e;

        /* JADX INFO: renamed from: f */
        float f25199f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ b f25200g;

        public a(b bVar) {
            this.f25200g = bVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            b bVar;
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f25194a = motionEvent.getX();
                this.f25195b = motionEvent.getY();
                this.f25196c = motionEvent.getRawX();
                this.f25197d = motionEvent.getRawY();
                this.f25198e = motionEvent.getX();
                this.f25199f = motionEvent.getY();
            } else if (action != 1) {
                if (action == 2) {
                    this.f25198e = motionEvent.getX();
                    this.f25199f = motionEvent.getY();
                }
            } else if (Math.abs(this.f25198e - this.f25194a) <= 15.0f && Math.abs(this.f25199f - this.f25195b) <= 15.0f && (bVar = this.f25200g) != null) {
                bVar.mo19101a(String.valueOf(this.f25194a), String.valueOf(this.f25195b), String.valueOf(this.f25196c), String.valueOf(this.f25197d), String.valueOf(this.f25194a), String.valueOf(this.f25195b), String.valueOf(this.f25196c), String.valueOf(this.f25197d));
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m8$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo19101a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);
    }

    public C6387m8(Context context, AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClickBean, String str) {
        this.f25188a = context;
        this.f25189b = fullScreenClickBean;
        AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean orderDataFullScreenClickBeanM22991a = m22991a(fullScreenClickBean.getOrderData(), str);
        if (orderDataFullScreenClickBeanM22991a != null && orderDataFullScreenClickBeanM22991a.getFullScreenClick() != null) {
            this.f25190c = orderDataFullScreenClickBeanM22991a.getFullScreenClick();
        }
        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClickBean2 = this.f25190c;
        if (fullScreenClickBean2 != null) {
            this.f25192e = fullScreenClickBean2.getRandomClickNum();
            return;
        }
        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClickBean3 = this.f25189b;
        if (fullScreenClickBean3 != null) {
            this.f25192e = fullScreenClickBean3.getRandomClickNum();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22993a(View view, b bVar) {
        if (view == null || bVar == null || !m22992a(this.f25192e)) {
            return;
        }
        this.f25193f = true;
        view.setOnTouchListener(new a(bVar));
    }

    /* JADX INFO: renamed from: b */
    public void m22995b() {
        this.f25189b = null;
        this.f25190c = null;
        this.f25191d = null;
        this.f25188a = null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m22992a(int i) {
        return ((int) ((Math.random() * 100.0d) + 1.0d)) <= i;
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean m22991a(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean orderDataFullScreenClickBean = (AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean) it.next();
                List<String> orderList = orderDataFullScreenClickBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataFullScreenClickBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22994a() {
        return this.f25193f;
    }
}
