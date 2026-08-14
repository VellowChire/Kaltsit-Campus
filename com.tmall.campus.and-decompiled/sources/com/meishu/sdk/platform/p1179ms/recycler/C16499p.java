package com.meishu.sdk.platform.p1179ms.recycler;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.p */
/* JADX INFO: compiled from: SlideClickGroupWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16499p {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f61367a;

    /* JADX INFO: renamed from: b */
    public final View f61368b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f61369c = false;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.p$b */
    /* JADX INFO: compiled from: SlideClickGroupWrapper.java */
    public class b extends ViewOnTouchListenerC16501r {

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ InterfaceC16500q f61374n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ViewGroup f61375o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, int i, InterfaceC16500q interfaceC16500q, ViewGroup viewGroup) {
            super(view, i);
            this.f61374n = interfaceC16500q;
            this.f61375o = viewGroup;
        }

        @Override // com.meishu.sdk.platform.p1179ms.recycler.ViewOnTouchListenerC16501r
        /* JADX INFO: renamed from: a */
        public void mo72269a(MotionEvent motionEvent) {
            C16499p.this.f61369c = false;
        }

        @Override // com.meishu.sdk.platform.p1179ms.recycler.ViewOnTouchListenerC16501r
        /* JADX INFO: renamed from: a */
        public void mo72258a(float f, float f2, long j, float f3, float f4, int i) {
            if (this.f61374n == null || C16499p.this.f61369c) {
                return;
            }
            C16499p.this.f61369c = true;
            this.f61374n.mo72257a(this.f61375o, f, f2, j, f3, f4, i);
        }
    }

    public C16499p(FrameLayout frameLayout, View view) {
        this.f61367a = frameLayout;
        this.f61368b = view;
    }

    /* JADX INFO: renamed from: a */
    public void m72268a(ViewGroup viewGroup, int i, InterfaceC16500q interfaceC16500q) {
        ViewOnTouchListenerC16501r[] viewOnTouchListenerC16501rArr = new ViewOnTouchListenerC16501r[1];
        try {
            if (this.f61367a != null) {
                this.f61367a.setOnTouchListener(new a(viewGroup.getChildAt(0), i, viewOnTouchListenerC16501rArr, interfaceC16500q, viewGroup));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (this.f61368b != null) {
                b bVar = new b(viewGroup.getChildAt(0), i, interfaceC16500q, viewGroup);
                viewOnTouchListenerC16501rArr[0] = bVar;
                bVar.f61380c = false;
                bVar.f61381d = true;
                this.f61368b.setOnTouchListener(bVar);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.p$a */
    /* JADX INFO: compiled from: SlideClickGroupWrapper.java */
    public class a extends ViewOnTouchListenerC16501r {

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ViewOnTouchListenerC16501r[] f61370n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ InterfaceC16500q f61371o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ViewGroup f61372p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, int i, ViewOnTouchListenerC16501r[] viewOnTouchListenerC16501rArr, InterfaceC16500q interfaceC16500q, ViewGroup viewGroup) {
            super(view, i);
            this.f61370n = viewOnTouchListenerC16501rArr;
            this.f61371o = interfaceC16500q;
            this.f61372p = viewGroup;
        }

        @Override // com.meishu.sdk.platform.p1179ms.recycler.ViewOnTouchListenerC16501r
        /* JADX INFO: renamed from: a */
        public void mo72269a(MotionEvent motionEvent) {
            C16499p.this.f61369c = false;
            try {
                ViewOnTouchListenerC16501r viewOnTouchListenerC16501r = this.f61370n[0];
                if (viewOnTouchListenerC16501r != null) {
                    viewOnTouchListenerC16501r.m72270b(motionEvent);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.platform.p1179ms.recycler.ViewOnTouchListenerC16501r
        /* JADX INFO: renamed from: a */
        public void mo72258a(float f, float f2, long j, float f3, float f4, int i) {
            if (this.f61371o == null || C16499p.this.f61369c) {
                return;
            }
            C16499p.this.f61369c = true;
            this.f61371o.mo72257a(this.f61372p, f, f2, j, f3, f4, i);
        }
    }
}
