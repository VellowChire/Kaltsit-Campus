package com.byazt.p587pl;

import android.content.Context;
import com.byazt.alb.C7011vf;
import com.byazt.bxq.C7304a;
import com.byazt.bxq.C7305vf;
import com.byazt.han.C8101vf;
import com.byazt.kuh.C8700a;
import com.byazt.kuh.C8701vf;
import com.byazt.nrq.C9217vf;
import com.byazt.p252ab.C6953t;
import com.byazt.p269ax.AbstractC7055a;
import com.byazt.p269ax.InterfaceC7056vf;
import com.byazt.p274bb.C7155vf;
import com.byazt.p283bm.C7245a;
import com.byazt.p283bm.C7247i;
import com.byazt.p283bm.C7248t;
import com.byazt.p345eg.C7630vf;
import com.byazt.p373fp.InterfaceC7865dt;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p414hm.C8139vf;
import com.byazt.p418hq.C8150vf;
import com.byazt.p422hu.C8161a;
import com.byazt.p422hu.C8162dt;
import com.byazt.p422hu.C8163i;
import com.byazt.p422hu.C8165t;
import com.byazt.p422hu.C8167w;
import com.byazt.p437ij.C8367vf;
import com.byazt.p461ji.C8526vf;
import com.byazt.p491kv.C8721l;
import com.byazt.p491kv.C8727z;
import com.byazt.p510lt.C8866vf;
import com.byazt.p522mi.C8946i;
import com.byazt.p537nb.C9086a;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p537nb.InterfaceC9102t;
import com.byazt.p556ny.C9260vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p635rq.C9834a;
import com.byazt.p635rq.C9835vf;
import com.byazt.p640rv.C9848vf;
import com.byazt.p642rx.C9851vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p713va.C10301a;
import com.byazt.p713va.C10302vf;
import com.byazt.p781xy.AbstractC10861vf;
import com.byazt.p781xy.C10860t;
import com.byazt.p793yp.C10939vf;
import com.byazt.p802yz.AbstractC11027a;
import com.byazt.p815zl.C11084a;
import com.byazt.p815zl.C11092mj;
import com.byazt.p815zl.C11095w;
import com.byazt.p815zl.InterfaceC11093t;
import com.byazt.p815zl.InterfaceC11096y;
import com.byazt.rok.C9793w;
import com.byazt.soz.C9958vf;
import com.byazt.uyg.C10293vf;
import com.byazt.vdc.C10319a;
import com.byazt.ykw.C10931a;
import com.byazt.ykw.C10932dt;
import com.byazt.ykw.C10933t;
import com.byazt.ykw.C10934vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.pl.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 73})
public class C9490i {
    /* JADX INFO: renamed from: vf */
    public static void m45389vf() {
        C7247i.m29957vf().m29963vf(C9390c.getContext(), new InterfaceC9102t() { // from class: com.byazt.pl.i.1
            @Override // com.byazt.p537nb.InterfaceC9102t
            /* JADX INFO: renamed from: vf */
            public List<C9086a> mo42693vf() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C9086a("View") { // from class: com.byazt.pl.i.1.1
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8526vf(context);
                    }
                });
                arrayList.add(new C9086a("CustomComponent") { // from class: com.byazt.pl.i.1.12
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8526vf(context);
                    }
                });
                arrayList.add(new C9086a("Text") { // from class: com.byazt.pl.i.1.23
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C9834a(context);
                    }
                });
                arrayList.add(new C9086a("Image") { // from class: com.byazt.pl.i.1.34
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C9958vf(context);
                    }
                });
                arrayList.add(new C9086a("UpieImage") { // from class: com.byazt.pl.i.1.36
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C10939vf(context);
                    }
                });
                arrayList.add(new C9086a("FlexLayout") { // from class: com.byazt.pl.i.1.37
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8946i(context);
                    }
                });
                arrayList.add(new C9086a("FrameLayout") { // from class: com.byazt.pl.i.1.38
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8150vf(context);
                    }
                });
                arrayList.add(new C9086a("InteractContainerView") { // from class: com.byazt.pl.i.1.39
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8727z(context);
                    }
                });
                arrayList.add(new C9086a("ScrollLayout") { // from class: com.byazt.pl.i.1.40
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8866vf(context);
                    }
                });
                arrayList.add(new C9086a("RichText") { // from class: com.byazt.pl.i.1.2
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C9835vf(context);
                    }
                });
                arrayList.add(new C9086a("Input") { // from class: com.byazt.pl.i.1.3
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C7155vf(context);
                    }
                });
                arrayList.add(new C9086a("Dislike") { // from class: com.byazt.pl.i.1.4
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C9851vf(context);
                    }
                });
                arrayList.add(new C9086a("RatingBar") { // from class: com.byazt.pl.i.1.5
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8139vf(context);
                    }
                });
                arrayList.add(new C9086a("RatingStar") { // from class: com.byazt.pl.i.1.6
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8139vf(context);
                    }
                });
                arrayList.add(new C9086a("UgenProgressView") { // from class: com.byazt.pl.i.1.7
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C9848vf(context);
                    }
                });
                arrayList.add(new C9086a("ProgressButton") { // from class: com.byazt.pl.i.1.8
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C9848vf(context);
                    }
                });
                arrayList.add(new C9086a("Button") { // from class: com.byazt.pl.i.1.9
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C7011vf(context);
                    }
                });
                arrayList.add(new C9086a("RecyclerLayout") { // from class: com.byazt.pl.i.1.10
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C9793w(context);
                    }
                });
                arrayList.add(new C9086a("Video") { // from class: com.byazt.pl.i.1.11
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C10319a(context);
                    }
                });
                arrayList.add(new C9086a("Gif") { // from class: com.byazt.pl.i.1.13
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C9217vf(context);
                    }
                });
                arrayList.add(new C9086a("VideoPlaceholder") { // from class: com.byazt.pl.i.1.14
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C10293vf(context);
                    }
                });
                arrayList.add(new C9086a("Lottie") { // from class: com.byazt.pl.i.1.15
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C7304a(context);
                    }
                });
                arrayList.add(new C9086a("InterLottie") { // from class: com.byazt.pl.i.1.16
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C7305vf(context);
                    }
                });
                arrayList.add(new C9086a("InteractionWebView") { // from class: com.byazt.pl.i.1.17
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8721l(context);
                    }
                });
                arrayList.add(new C9086a("WebView") { // from class: com.byazt.pl.i.1.18
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8367vf(context);
                    }
                });
                arrayList.add(new C9086a("Blur") { // from class: com.byazt.pl.i.1.19
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C7630vf(context);
                    }
                });
                arrayList.add(new C9086a("Swiper") { // from class: com.byazt.pl.i.1.20
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C7248t(context);
                    }
                });
                arrayList.add(new C9086a("SwiperView") { // from class: com.byazt.pl.i.1.21
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C7245a(context);
                    }
                });
                arrayList.add(new C9086a("FVCountdown") { // from class: com.byazt.pl.i.1.22
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C10934vf(context);
                    }
                });
                arrayList.add(new C9086a("RVCountdown") { // from class: com.byazt.pl.i.1.24
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C10934vf(context);
                    }
                });
                arrayList.add(new C9086a("CycleCountDownView") { // from class: com.byazt.pl.i.1.25
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C10931a(context);
                    }
                });
                arrayList.add(new C9086a("CycleSkip") { // from class: com.byazt.pl.i.1.26
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8701vf(context);
                    }
                });
                arrayList.add(new C9086a("RewardClickCountdown") { // from class: com.byazt.pl.i.1.27
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C10932dt(context);
                    }
                });
                arrayList.add(new C9086a("Icon") { // from class: com.byazt.pl.i.1.28
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C9260vf(context);
                    }
                });
                arrayList.add(new C9086a("FVSkip") { // from class: com.byazt.pl.i.1.29
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8700a(context);
                    }
                });
                arrayList.add(new C9086a("RVSkip") { // from class: com.byazt.pl.i.1.30
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8700a(context);
                    }
                });
                arrayList.add(new C9086a("VideoV3") { // from class: com.byazt.pl.i.1.31
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C10293vf(context);
                    }
                });
                arrayList.add(new C9086a("PlayableComponent") { // from class: com.byazt.pl.i.1.32
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8150vf(context);
                    }
                });
                arrayList.add(new C9086a("CsjRefreshTip") { // from class: com.byazt.pl.i.1.33
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C10933t(context);
                    }
                });
                arrayList.add(new C9086a("BrokenImage") { // from class: com.byazt.pl.i.1.35
                    @Override // com.byazt.p537nb.C9086a
                    /* JADX INFO: renamed from: vf */
                    public AbstractViewOnTouchListenerC8137t mo42600vf(Context context) {
                        return new C8101vf(context);
                    }
                });
                return arrayList;
            }
        }, new C9487dt());
        C7247i.m29957vf().m29968vf(new InterfaceC11096y() { // from class: com.byazt.pl.i.2
            @Override // com.byazt.p815zl.InterfaceC11096y
            /* JADX INFO: renamed from: vf */
            public List<C11092mj> mo45390vf() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C11092mj("shake") { // from class: com.byazt.pl.i.2.1
                    @Override // com.byazt.p815zl.C11092mj
                    /* JADX INFO: renamed from: vf */
                    public AbstractC11027a mo45391vf(Context context) {
                        return new C8162dt(context);
                    }
                });
                arrayList.add(new C11092mj("twist") { // from class: com.byazt.pl.i.2.2
                    @Override // com.byazt.p815zl.C11092mj
                    /* JADX INFO: renamed from: vf */
                    public AbstractC11027a mo45391vf(Context context) {
                        return new C8163i(context);
                    }
                });
                arrayList.add(new C11092mj("videoProgress") { // from class: com.byazt.pl.i.2.3
                    @Override // com.byazt.p815zl.C11092mj
                    /* JADX INFO: renamed from: vf */
                    public AbstractC11027a mo45391vf(Context context) {
                        return new C8167w(context);
                    }
                });
                arrayList.add(new C11092mj("eraseState") { // from class: com.byazt.pl.i.2.4
                    @Override // com.byazt.p815zl.C11092mj
                    /* JADX INFO: renamed from: vf */
                    public AbstractC11027a mo45391vf(Context context) {
                        return new C8161a(context);
                    }
                });
                arrayList.add(new C11092mj("Lottie://state") { // from class: com.byazt.pl.i.2.5
                    @Override // com.byazt.p815zl.C11092mj
                    /* JADX INFO: renamed from: vf */
                    public AbstractC11027a mo45391vf(Context context) {
                        return new C8165t(context);
                    }
                });
                return arrayList;
            }
        });
        C7247i.m29957vf().m29965vf(new C6953t());
        C7247i.m29957vf().m29966vf(new InterfaceC7865dt() { // from class: com.byazt.pl.i.3
            @Override // com.byazt.p373fp.InterfaceC7865dt
            /* JADX INFO: renamed from: vf */
            public InterfaceC7865dt.vf mo34673vf(Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
                return new C9494w(context, abstractViewOnTouchListenerC8137t);
            }
        });
        C7247i.m29957vf().m29964vf(new InterfaceC7056vf() { // from class: com.byazt.pl.i.4
            @Override // com.byazt.p269ax.InterfaceC7056vf
            /* JADX INFO: renamed from: vf */
            public AbstractC7055a mo27542vf(InterfaceC9095jq interfaceC9095jq) {
                return new C9489g(interfaceC9095jq);
            }
        });
        C7247i.m29957vf().m29967vf(new InterfaceC11093t() { // from class: com.byazt.pl.i.5
            @Override // com.byazt.p815zl.InterfaceC11093t
            /* JADX INFO: renamed from: vf */
            public List<C11084a> mo45392vf() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C11084a("interactiveFinish") { // from class: com.byazt.pl.i.5.1
                    @Override // com.byazt.p815zl.C11084a
                    /* JADX INFO: renamed from: vf */
                    public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                        return new C10860t(abstractViewOnTouchListenerC8137t, str, vfVar);
                    }
                });
                arrayList.add(new C11084a("nextVideoCancel") { // from class: com.byazt.pl.i.5.3
                    @Override // com.byazt.p815zl.C11084a
                    /* JADX INFO: renamed from: vf */
                    public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                        return new C10860t(abstractViewOnTouchListenerC8137t, str, vfVar);
                    }
                });
                arrayList.add(new C11084a("haptic") { // from class: com.byazt.pl.i.5.4
                    @Override // com.byazt.p815zl.C11084a
                    /* JADX INFO: renamed from: vf */
                    public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                        return new C10860t(abstractViewOnTouchListenerC8137t, str, vfVar);
                    }
                });
                arrayList.add(new C11084a("closeWidget") { // from class: com.byazt.pl.i.5.5
                    @Override // com.byazt.p815zl.C11084a
                    /* JADX INFO: renamed from: vf */
                    public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                        return new C10860t(abstractViewOnTouchListenerC8137t, str, vfVar);
                    }
                });
                arrayList.add(new C11084a("dismiss") { // from class: com.byazt.pl.i.5.6
                    @Override // com.byazt.p815zl.C11084a
                    /* JADX INFO: renamed from: vf */
                    public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                        return new C10860t(abstractViewOnTouchListenerC8137t, str, vfVar);
                    }
                });
                arrayList.add(new C11084a("execEffect") { // from class: com.byazt.pl.i.5.7
                    @Override // com.byazt.p815zl.C11084a
                    /* JADX INFO: renamed from: vf */
                    public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                        return new C10302vf(abstractViewOnTouchListenerC8137t, str, vfVar);
                    }
                });
                arrayList.add(new C11084a("openNewAdPage") { // from class: com.byazt.pl.i.5.8
                    @Override // com.byazt.p815zl.C11084a
                    /* JADX INFO: renamed from: vf */
                    public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                        return new C10860t(abstractViewOnTouchListenerC8137t, str, vfVar);
                    }
                });
                arrayList.add(new C11084a("Lottie://start") { // from class: com.byazt.pl.i.5.9
                    @Override // com.byazt.p815zl.C11084a
                    /* JADX INFO: renamed from: vf */
                    public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                        return new C10301a(abstractViewOnTouchListenerC8137t, str, vfVar);
                    }
                });
                arrayList.add(new C11084a("renderScene") { // from class: com.byazt.pl.i.5.10
                    @Override // com.byazt.p815zl.C11084a
                    /* JADX INFO: renamed from: vf */
                    public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                        return new C10860t(abstractViewOnTouchListenerC8137t, str, vfVar);
                    }
                });
                arrayList.add(new C11084a("dismissScene") { // from class: com.byazt.pl.i.5.2
                    @Override // com.byazt.p815zl.C11084a
                    /* JADX INFO: renamed from: vf */
                    public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                        return new C10860t(abstractViewOnTouchListenerC8137t, str, vfVar);
                    }
                });
                return arrayList;
            }
        });
    }
}
