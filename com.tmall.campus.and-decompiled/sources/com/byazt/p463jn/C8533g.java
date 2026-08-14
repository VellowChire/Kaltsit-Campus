package com.byazt.p463jn;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.hqs.C8151vf;
import com.byazt.p284bn.C7253a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p321de.InterfaceC7500w;
import com.byazt.p332dr.AbstractC7546a;
import com.byazt.p364fe.C7762a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p575oy.C9404mg;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p730vw.C10373a;
import com.byazt.p730vw.C10374t;
import com.byazt.qrv.C9661w;
import com.byazt.zjs.C11074a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.jn.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8533g {

    /* JADX INFO: renamed from: vf */
    public boolean f37570vf;

    /* JADX INFO: renamed from: vf */
    public void m39152vf(boolean z, C9404mg c9404mg, C7762a c7762a, final AbstractC7546a abstractC7546a) {
        if (c9404mg == null || abstractC7546a == null) {
            return;
        }
        this.f37570vf = z;
        c9404mg.loadNativeExpressAd(c7762a, new C9661w(null) { // from class: com.byazt.jn.g.1
            @Override // com.byazt.qrv.C9661w
            /* JADX INFO: renamed from: vf */
            public void mo39118vf(int i, String str) {
                abstractC7546a.notifyLoadFail(new C7303vf(i, str));
            }

            @Override // com.byazt.qrv.C9661w
            /* JADX INFO: renamed from: vf */
            public void mo39119vf(List<AbstractC9899h> list) {
                if (list == null || list.size() == 0) {
                    abstractC7546a.notifyLoadFail(new C7303vf(80001, "load成功但返回广告是空"));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (AbstractC9899h abstractC9899h : list) {
                    if (abstractC9899h != null) {
                        arrayList.add(C8533g.this.new vf(abstractC9899h));
                    }
                }
                abstractC7546a.notifyLoadSuccess(arrayList);
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.jn.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 76, 147})
    public class vf extends AbstractC10288t {

        /* JADX INFO: renamed from: fo */
        public C10374t f37573fo;

        /* JADX INFO: renamed from: g */
        public C10373a f37574g;

        /* JADX INFO: renamed from: l */
        public volatile boolean f37575l = false;

        /* JADX INFO: renamed from: y */
        public AbstractC9899h f37576y;

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDislike() {
            return true;
        }

        public vf(AbstractC9899h abstractC9899h) {
            Map<String, Object> mediaExtraInfo;
            Function function = null;
            this.f37574g = new C10373a(function) { // from class: com.byazt.jn.g.vf.2
                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: vf */
                public void mo37174vf(View view, int i) {
                    if (vf.this.f46780vf != null) {
                        vf.this.f46780vf.mo32039vf(view);
                    }
                }

                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: a */
                public void mo37172a(View view, int i) {
                    if (vf.this.f46780vf != null) {
                        vf.this.f46780vf.mo32038vf();
                    }
                }

                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: vf */
                public void mo37175vf(View view, String str, int i) {
                    if (vf.this.f46780vf instanceof InterfaceC7500w) {
                        ((InterfaceC7500w) vf.this.f46780vf).mo32087vf(view, str, i);
                    }
                }

                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: vf */
                public void mo37173vf(View view, float f, float f2) {
                    if (vf.this.f46780vf instanceof InterfaceC7500w) {
                        ((InterfaceC7500w) vf.this.f46780vf).mo32086vf(f, f2);
                    }
                }
            };
            this.f37573fo = new C10374t(function) { // from class: com.byazt.jn.g.vf.3
                @Override // com.byazt.p730vw.C10374t
                /* JADX INFO: renamed from: vf */
                public void mo39146vf() {
                    if (vf.this.f46707a != null) {
                        vf.this.f46707a.mo32092vf();
                    }
                }

                @Override // com.byazt.p730vw.C10374t
                /* JADX INFO: renamed from: vf */
                public void mo39147vf(int i, int i2) {
                    if (vf.this.f46707a != null) {
                        vf.this.f46707a.mo32094vf(new C7303vf(i, "MediaPlayer inter error code:".concat(String.valueOf(i2))));
                    }
                }

                @Override // com.byazt.p730vw.C10374t
                /* JADX INFO: renamed from: a */
                public void mo39142a() {
                    if (vf.this.f46707a != null) {
                        vf.this.f46707a.mo32088a();
                    }
                }

                @Override // com.byazt.p730vw.C10374t
                /* JADX INFO: renamed from: t */
                public void mo39145t() {
                    if (vf.this.f46707a != null) {
                        vf.this.f46707a.mo32091t();
                    }
                }

                @Override // com.byazt.p730vw.C10374t
                /* JADX INFO: renamed from: dt */
                public void mo39143dt() {
                    if (vf.this.f46707a != null) {
                        vf.this.f46707a.mo32089dt();
                    }
                }

                @Override // com.byazt.p730vw.C10374t
                /* JADX INFO: renamed from: vf */
                public void mo39148vf(long j, long j2) {
                    if (vf.this.f46707a != null) {
                        vf.this.f46707a.mo32093vf(j, j2);
                    }
                }

                @Override // com.byazt.p730vw.C10374t
                /* JADX INFO: renamed from: i */
                public void mo39144i() {
                    if (vf.this.f46707a != null) {
                        vf.this.f46707a.mo32090i();
                    }
                }
            };
            this.f37576y = abstractC9899h;
            setImageMode(abstractC9899h.getImageMode());
            setInteractionType(this.f37576y.getInteractionType());
            setExpressAd(true);
            if (C8533g.this.f37570vf && (mediaExtraInfo = abstractC9899h.getMediaExtraInfo()) != null) {
                double dM30002vf = C7253a.m30002vf(mediaExtraInfo.get(C5255e.a.f18114h));
                C8651a.m40009vf("TTMediationSDK_ECMP", "pangle 模板native 返回的 cpm价格：".concat(String.valueOf(dM30002vf)));
                setCpm(dM30002vf <= 0.0d ? 0.0d : dM30002vf);
            }
            putExtraMsg(MediationConstant.EXTRA_ADID, Long.valueOf(getAdId()));
            putExtraMsg("c_id", Long.valueOf(getCreativeId()));
            Map<String, Object> mediaExtraInfo2 = this.f37576y.getMediaExtraInfo();
            if (mediaExtraInfo2 != null) {
                putExtraMsg(mediaExtraInfo2);
                putExtraMsg("log_extra", mediaExtraInfo2.toString());
            }
            this.f37576y.setExpressInteractionListener(this.f37574g);
            this.f37576y.setVideoAdListener(this.f37573fo);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Map<String, Object> getMediaExtraInfo() {
            Map<String, Object> mediaExtraInfo;
            AbstractC9899h abstractC9899h = this.f37576y;
            if (abstractC9899h == null || (mediaExtraInfo = abstractC9899h.getMediaExtraInfo()) == null) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("coupon", mediaExtraInfo.get("coupon"));
            map.put("live_room", mediaExtraInfo.get("live_room"));
            map.put(InnoMain.INNO_KEY_PRODUCT, mediaExtraInfo.get(InnoMain.INNO_KEY_PRODUCT));
            setMediaExtraInfo(map);
            return super.getMediaExtraInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void render() {
            AbstractC9899h abstractC9899h = this.f37576y;
            if (abstractC9899h != null) {
                abstractC9899h.render();
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public View getAdView() {
            AbstractC9899h abstractC9899h = this.f37576y;
            if (abstractC9899h != null) {
                return abstractC9899h.getExpressAdView();
            }
            return null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getReqId() {
            AbstractC9899h abstractC9899h = this.f37576y;
            if (abstractC9899h != null) {
                return C7253a.m30000t(abstractC9899h.getMediaExtraInfo());
            }
            return null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void onDestroy() {
            this.f37575l = true;
            C8653i.m40024t(new Runnable() { // from class: com.byazt.jn.g.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC9899h abstractC9899h = vf.this.f37576y;
                    if (abstractC9899h != null) {
                        abstractC9899h.destroy();
                    }
                }
            });
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDestroyed() {
            return this.f37575l;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getCreativeId() {
            AbstractC9899h abstractC9899h = this.f37576y;
            if (abstractC9899h != null) {
                return C7253a.m30003vf(abstractC9899h.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getAdId() {
            AbstractC9899h abstractC9899h = this.f37576y;
            if (abstractC9899h != null) {
                return C7253a.m29995a(abstractC9899h.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
            if (this.f37576y != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle native express:  activity = " + activity + " pluginDislikeInteractionCallback:" + c8151vf);
                this.f37576y.setDislikeCallback(activity, c8151vf);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
            if (this.f37576y != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle native express:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.f37576y.setDislikeDialog(dialog, numArr);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9904mj getDislikeDialog(Activity activity) {
            AbstractC9899h abstractC9899h = this.f37576y;
            if (abstractC9899h != null) {
                return abstractC9899h.getDislikeDialog(activity);
            }
            return super.getDislikeDialog(activity);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9896dt getDislikeInfo() {
            AbstractC9899h abstractC9899h = this.f37576y;
            if (abstractC9899h != null) {
                return abstractC9899h.getDislikeInfo();
            }
            return super.getDislikeInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void uploadDislikeEvent(String str) {
            if (this.f37576y != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle native express: uploadDislikeEvent event = ".concat(String.valueOf(str)));
                this.f37576y.uploadDislikeEvent(str);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setAdInteractionListener(C11074a c11074a) {
            AbstractC9899h abstractC9899h = this.f37576y;
            if (abstractC9899h != null) {
                abstractC9899h.setAdInteractionListener(c11074a);
            }
        }
    }
}
