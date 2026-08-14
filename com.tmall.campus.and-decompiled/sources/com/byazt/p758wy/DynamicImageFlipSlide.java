package com.byazt.p758wy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.p265ar.C7047y;
import com.byazt.p446is.InterfaceC8414lg;
import com.byazt.p641rw.InterfaceC9850vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.InterfaceC10662z;
import com.byazt.p797yu.ImageFlipSlideGroup;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@InterfaceC10114vf(m49241vf = {0, 1, 65, 1655})
public class DynamicImageFlipSlide extends DynamicImageView {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10609a f48257a;

    /* JADX INFO: renamed from: vf */
    public final ImageFlipSlideGroup f48258vf;

    /* JADX INFO: renamed from: com.byazt.wy.DynamicImageFlipSlide$a */
    public interface InterfaceC10609a {
        /* JADX INFO: renamed from: vf */
        void mo51710vf(InterfaceC10611vf interfaceC10611vf);
    }

    /* JADX INFO: renamed from: com.byazt.wy.DynamicImageFlipSlide$vf */
    public interface InterfaceC10611vf {
        /* JADX INFO: renamed from: vf */
        void mo51711vf();
    }

    public DynamicImageFlipSlide(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        this.f48257a = new InterfaceC10609a() { // from class: com.byazt.wy.DynamicImageFlipSlide.1
            @Override // com.byazt.p758wy.DynamicImageFlipSlide.InterfaceC10609a
            /* JADX INFO: renamed from: vf */
            public void mo51710vf(InterfaceC10611vf interfaceC10611vf) {
                if (DynamicImageFlipSlide.this.f48258vf != null) {
                    DynamicImageFlipSlide.this.f48258vf.m53657vf(interfaceC10611vf);
                }
            }
        };
        ImageFlipSlideGroup imageFlipSlideGroup = new ImageFlipSlideGroup(getContext(), TextUtils.equals(getDynamicLayoutBrickValue().m27356mv(), "slide"));
        this.f48258vf = imageFlipSlideGroup;
        addView(imageFlipSlideGroup, getWidgetLayoutParams());
    }

    @Override // com.byazt.p758wy.DynamicImageView, com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f48258vf.m53656vf();
    }

    @Override // com.byazt.p758wy.DynamicImageView, com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f48258vf.m53653a();
    }

    @Override // com.byazt.p758wy.DynamicImageView, com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        this.f48258vf.m53658vf(this.f48221l.m27194z(), m51714a(this.f48221l.m27194z()));
        this.f48258vf.m53654a(this.f48221l.m27163my(), m51714a(this.f48221l.m27163my()));
        this.f48258vf.setFilterColors(this.f48221l.m27162mq());
        this.f48258vf.m53655t();
        return true;
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    public InterfaceC9850vf getDynamicClickListener() {
        InterfaceC9850vf dynamicClickListener = this.f48217h.getDynamicClickListener();
        return this.f48221l.m27181vc() ? new ViewOnClickListenerC10610t(dynamicClickListener, this.f48257a) : dynamicClickListener;
    }

    /* JADX INFO: renamed from: com.byazt.wy.DynamicImageFlipSlide$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 65, 2221})
    public static class ViewOnClickListenerC10610t implements View.OnClickListener, View.OnTouchListener, InterfaceC9850vf {

        /* JADX INFO: renamed from: a */
        public InterfaceC10609a f48260a;

        /* JADX INFO: renamed from: vf */
        public InterfaceC9850vf f48261vf;

        public ViewOnClickListenerC10610t(InterfaceC9850vf interfaceC9850vf, InterfaceC10609a interfaceC10609a) {
            this.f48261vf = interfaceC9850vf;
            this.f48260a = interfaceC10609a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(final View view) {
            InterfaceC10609a interfaceC10609a = this.f48260a;
            if (interfaceC10609a != null) {
                interfaceC10609a.mo51710vf(new InterfaceC10611vf() { // from class: com.byazt.wy.DynamicImageFlipSlide.t.1
                    @Override // com.byazt.p758wy.DynamicImageFlipSlide.InterfaceC10611vf
                    /* JADX INFO: renamed from: vf */
                    public void mo51711vf() {
                        InterfaceC9850vf interfaceC9850vf = ViewOnClickListenerC10610t.this.f48261vf;
                        if (interfaceC9850vf instanceof View.OnClickListener) {
                            ((View.OnClickListener) interfaceC9850vf).onClick(view);
                        }
                    }
                });
                return;
            }
            InterfaceC9850vf interfaceC9850vf = this.f48261vf;
            if (interfaceC9850vf instanceof View.OnClickListener) {
                ((View.OnClickListener) interfaceC9850vf).onClick(view);
            }
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            InterfaceC9850vf interfaceC9850vf = this.f48261vf;
            if (interfaceC9850vf instanceof View.OnTouchListener) {
                return ((View.OnTouchListener) interfaceC9850vf).onTouch(view, motionEvent);
            }
            return false;
        }

        @Override // com.byazt.p641rw.InterfaceC9850vf
        /* JADX INFO: renamed from: vf */
        public void mo39734vf(View view) {
            InterfaceC9850vf interfaceC9850vf = this.f48261vf;
            if (interfaceC9850vf != null) {
                interfaceC9850vf.mo39734vf(view);
            }
        }

        @Override // com.byazt.p641rw.InterfaceC9850vf
        /* JADX INFO: renamed from: a */
        public void mo39733a(View view) {
            InterfaceC9850vf interfaceC9850vf = this.f48261vf;
            if (interfaceC9850vf != null) {
                interfaceC9850vf.mo39733a(view);
            }
        }

        @Override // com.byazt.p641rw.InterfaceC9850vf
        /* JADX INFO: renamed from: vf */
        public void mo39735vf(InterfaceC10662z interfaceC10662z) {
            InterfaceC9850vf interfaceC9850vf = this.f48261vf;
            if (interfaceC9850vf != null) {
                interfaceC9850vf.mo39735vf(interfaceC10662z);
            }
        }

        @Override // com.byazt.p641rw.InterfaceC9850vf
        /* JADX INFO: renamed from: vf */
        public void mo39737vf(boolean z, InterfaceC8414lg interfaceC8414lg) {
            InterfaceC9850vf interfaceC9850vf = this.f48261vf;
            if (interfaceC9850vf != null) {
                interfaceC9850vf.mo39737vf(z, interfaceC8414lg);
            }
        }

        @Override // com.byazt.p641rw.InterfaceC9850vf
        /* JADX INFO: renamed from: vf */
        public void mo39736vf(JSONObject jSONObject) {
            InterfaceC9850vf interfaceC9850vf = this.f48261vf;
            if (interfaceC9850vf != null) {
                interfaceC9850vf.mo39736vf(jSONObject);
            }
        }
    }
}
