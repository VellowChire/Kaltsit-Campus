package com.kwad.sdk;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1009a.InterfaceC13778a;
import com.kwad.components.core.offline.p1008a.p1010b.InterfaceC13779a;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1032q.C13933b;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.request.model.C13952b;
import com.kwad.components.p888a.p889a.InterfaceC13016a;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.config.C14965a;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.config.item.C14972c;
import com.kwad.sdk.core.config.item.C14973d;
import com.kwad.sdk.core.config.item.C14986q;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.download.C15007b;
import com.kwad.sdk.core.imageloader.ImageLoaderProxy;
import com.kwad.sdk.core.network.C15089i;
import com.kwad.sdk.core.network.C15094j;
import com.kwad.sdk.core.network.InterfaceC15095k;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.C15108f;
import com.kwad.sdk.core.report.C15116n;
import com.kwad.sdk.core.report.InterfaceC15121s;
import com.kwad.sdk.core.response.helper.InterfaceC15138g;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.p1127a.InterfaceC15174f;
import com.kwad.sdk.kgeo.C15380a;
import com.kwad.sdk.p1151g.AbstractC15342b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15523a;
import com.kwad.sdk.service.p1169a.InterfaceC15524b;
import com.kwad.sdk.service.p1169a.InterfaceC15525c;
import com.kwad.sdk.service.p1169a.InterfaceC15526d;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15529g;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.service.p1169a.InterfaceC15531i;
import com.kwad.sdk.service.p1169a.InterfaceC15532j;
import com.kwad.sdk.utils.p1171b.C15573a;
import com.kwad.sdk.utils.p1171b.InterfaceC15574b;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C15373k {
    /* JADX INFO: renamed from: Fo */
    public static void m70093Fo() {
        byte b2 = 0;
        ServiceProvider.put(InterfaceC15528f.class, new b(b2));
        ServiceProvider.put(InterfaceC15530h.class, new c(b2));
        ServiceProvider.put(InterfaceC15527e.class, new InterfaceC15527e() { // from class: com.kwad.sdk.k.1
            @Override // com.kwad.sdk.service.p1169a.InterfaceC15527e
            public final void gatherException(Throwable th) {
                C13589a.reportSdkCaughtException(th);
            }

            @Override // com.kwad.sdk.service.p1169a.InterfaceC15527e
            /* JADX INFO: renamed from: J */
            public final void mo70094J(String str, String str2) {
                C13589a.m63070j(str, str2);
            }

            @Override // com.kwad.sdk.service.p1169a.InterfaceC15527e
            /* JADX INFO: renamed from: a */
            public final void mo70095a(final InterfaceC15525c interfaceC15525c) {
                C13589a.m63063a(new C13589a.b() { // from class: com.kwad.sdk.k.1.1
                    @Override // com.kwad.components.core.p975d.C13589a.b
                    public final String getKey() {
                        InterfaceC15525c interfaceC15525c2 = interfaceC15525c;
                        if (interfaceC15525c2 != null) {
                            return interfaceC15525c2.getKey();
                        }
                        return null;
                    }

                    @Override // com.kwad.components.core.p975d.C13589a.b
                    public final JSONObject getValue() {
                        InterfaceC15525c interfaceC15525c2 = interfaceC15525c;
                        if (interfaceC15525c2 != null) {
                            return interfaceC15525c2.getValue();
                        }
                        return null;
                    }
                });
            }

            @Override // com.kwad.sdk.service.p1169a.InterfaceC15527e
            /* JADX INFO: renamed from: a */
            public final void mo70096a(final InterfaceC15529g interfaceC15529g) {
                C13589a.m63064a(new C13589a.c() { // from class: com.kwad.sdk.k.1.2
                    @Override // com.kwad.components.core.p975d.C13589a.c
                    public final void onCrashOccur(int i, String str) {
                        InterfaceC15529g interfaceC15529g2 = interfaceC15529g;
                        if (interfaceC15529g2 != null) {
                            interfaceC15529g2.mo64020p(i, str);
                        }
                    }
                });
            }
        });
        ServiceProvider.put(InterfaceC15526d.class, new InterfaceC15526d() { // from class: com.kwad.sdk.k.2
            @Override // com.kwad.sdk.service.p1169a.InterfaceC15526d
            /* JADX INFO: renamed from: cO */
            public final File mo70098cO(String str) {
                return C15000a.m68327Lx().m68332cO(str);
            }

            @Override // com.kwad.sdk.service.p1169a.InterfaceC15526d
            /* JADX INFO: renamed from: a */
            public final void mo70097a(boolean z, String str, String str2, String str3) {
                C15000a.m68327Lx().m68333eq(str);
            }
        });
        ServiceProvider.put(InterfaceC15532j.class, new InterfaceC15532j() { // from class: com.kwad.sdk.k.3
            @Override // com.kwad.sdk.service.p1169a.InterfaceC15532j
            public final InputStream wrapInputStream(InputStream inputStream) {
                C13933b.m64589wf();
                return C13933b.wrapInputStream(inputStream);
            }

            @Override // com.kwad.sdk.service.p1169a.InterfaceC15532j
            /* JADX INFO: renamed from: wg */
            public final boolean mo70099wg() {
                C13933b.m64589wf();
                return C13933b.m64590wg();
            }

            @Override // com.kwad.sdk.service.p1169a.InterfaceC15532j
            /* JADX INFO: renamed from: wh */
            public final int mo70100wh() {
                C13933b.m64589wf();
                return C13933b.m64591wh();
            }

            @Override // com.kwad.sdk.service.p1169a.InterfaceC15532j
            /* JADX INFO: renamed from: wi */
            public final int mo70101wi() {
                return C13933b.m64589wf().m64592wi();
            }
        });
        ServiceProvider.put(InterfaceC15095k.class, new InterfaceC15095k() { // from class: com.kwad.sdk.k.4
            @Override // com.kwad.sdk.core.network.InterfaceC15095k
            /* JADX INFO: renamed from: Fp */
            public final InterfaceC14555b mo68667Fp() {
                return C13952b.m64655we();
            }

            @Override // com.kwad.sdk.core.network.InterfaceC15095k
            /* JADX INFO: renamed from: a */
            public final void mo68669a(C15094j c15094j) {
                C14471c.m66788b(c15094j);
            }

            @Override // com.kwad.sdk.core.network.InterfaceC15095k
            /* JADX INFO: renamed from: a */
            public final void mo68668a(C15089i c15089i) {
                C14471c.m66787b(c15089i);
            }
        });
        ImageLoaderProxy imageLoaderProxy = ImageLoaderProxy.INSTANCE;
        ServiceProvider.put(InterfaceC15531i.class, imageLoaderProxy);
        int iM68205a = C14969e.m68205a(C14967c.aPA);
        if (iM68205a > 0) {
            imageLoaderProxy.setCacheSize(iM68205a);
        }
        ServiceProvider.put(InterfaceC15524b.class, new InterfaceC15524b() { // from class: com.kwad.sdk.k.5
            @Override // com.kwad.sdk.service.p1169a.InterfaceC15524b
            /* JADX INFO: renamed from: K */
            public final void mo70103K(String str, String str2) {
                C14994c.m68249e("image_load_failed_info", "errorMsg:" + str2 + "\nurl:" + str);
            }

            @Override // com.kwad.sdk.service.p1169a.InterfaceC15524b
            /* JADX INFO: renamed from: bm */
            public final void mo70104bm(AdTemplate adTemplate) {
                C13823a.m64115vL().m64139j(adTemplate, 21007);
            }

            @Override // com.kwad.sdk.service.p1169a.InterfaceC15524b
            /* JADX INFO: renamed from: Fq */
            public final void mo70102Fq() {
                C13823a.m64115vL().m64123aL(ServiceProvider.getContext());
            }

            @Override // com.kwad.sdk.service.p1169a.InterfaceC15524b
            /* JADX INFO: renamed from: e */
            public final void mo70105e(@NonNull JSONObject jSONObject, int i) {
                C13823a.m64115vL().m64133e(jSONObject, i);
            }
        });
        ServiceProvider.put(InterfaceC15121s.class, new InterfaceC15121s() { // from class: com.kwad.sdk.k.6
            @Override // com.kwad.sdk.core.report.InterfaceC15121s
            /* JADX INFO: renamed from: an */
            public final boolean mo68739an(long j) {
                C14973d c14973d = C14967c.aMY;
                return C14986q.m68236an(j);
            }

            @Override // com.kwad.sdk.core.report.InterfaceC15121s
            /* JADX INFO: renamed from: Fr */
            public final int mo68738Fr() {
                return C14969e.m68095Fr();
            }

            @Override // com.kwad.sdk.core.report.InterfaceC15121s
            /* JADX INFO: renamed from: Af */
            public final int mo68737Af() {
                InterfaceC13016a interfaceC13016a = (InterfaceC13016a) C14513d.m67002f(InterfaceC13016a.class);
                if (interfaceC13016a != null) {
                    return interfaceC13016a.m59002Af();
                }
                return 0;
            }
        });
        ServiceProvider.put(InterfaceC15174f.class, new InterfaceC15174f() { // from class: com.kwad.sdk.k.7
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15174f
            /* JADX INFO: renamed from: Fs */
            public final boolean mo69297Fs() {
                return C14969e.m68096Fs();
            }

            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15174f
            /* JADX INFO: renamed from: Ft */
            public final boolean mo69298Ft() {
                return C14969e.m68097Ft();
            }

            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15174f
            /* JADX INFO: renamed from: Ag */
            public final boolean mo69296Ag() {
                return ((InterfaceC13016a) C14513d.m67002f(InterfaceC13016a.class)).m59003Ag();
            }
        });
        ServiceProvider.put(InterfaceC15574b.class, new InterfaceC15574b() { // from class: com.kwad.sdk.k.8
            @Override // com.kwad.sdk.utils.p1171b.InterfaceC15574b
            /* JADX INFO: renamed from: a */
            public final void mo70106a(C15573a c15573a) {
                if (c15573a == null) {
                    return;
                }
                C14471c.m66789b(c15573a);
            }
        });
        ServiceProvider.put(InterfaceC15523a.class, new a(b2));
    }

    /* JADX INFO: renamed from: com.kwad.sdk.k$b */
    public static class b implements InterfaceC15528f {
        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        public final Context getContext() {
            return ServiceProvider.getContext();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        public final String getAppId() {
            return ServiceProvider.getAppId();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        public final String getAppName() {
            return ServiceProvider.getAppName();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: Fu */
        public final boolean mo70114Fu() {
            return C15472o.m70427Gs().m70445Fu();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        public final String getApiVersion() {
            return C15472o.m70427Gs().getApiVersion();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        public final int getApiVersionCode() {
            return C15472o.m70427Gs().getApiVersionCode();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: Fv */
        public final boolean mo70115Fv() {
            return C15472o.m70427Gs().m70446Fv();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: Fw */
        public final boolean mo70116Fw() {
            return C15472o.m70427Gs().m70447Fw();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        public final String getSDKVersion() {
            C15472o.m70427Gs();
            return C15472o.getSDKVersion();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: bn */
        public final boolean mo70122bn(AdTemplate adTemplate) {
            InterfaceC13016a interfaceC13016a = (InterfaceC13016a) C14513d.m67002f(InterfaceC13016a.class);
            return interfaceC13016a != null && interfaceC13016a.m59004Ah();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: Ai */
        public final InterfaceC15138g mo70108Ai() {
            InterfaceC13016a interfaceC13016a = (InterfaceC13016a) C14513d.m67002f(InterfaceC13016a.class);
            if (interfaceC13016a != null) {
                return interfaceC13016a.m59005Ai();
            }
            return null;
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: tu */
        public final boolean mo70125tu() {
            InterfaceC13780a interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
            if (interfaceC13780a != null) {
                return interfaceC13780a.mo63972tu();
            }
            return false;
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: tt */
        public final boolean mo70124tt() {
            InterfaceC13779a interfaceC13779a = (InterfaceC13779a) C14513d.m67002f(InterfaceC13779a.class);
            if (interfaceC13779a != null) {
                return interfaceC13779a.mo63971tt();
            }
            return false;
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: tr */
        public final boolean mo70123tr() {
            InterfaceC13778a interfaceC13778a = (InterfaceC13778a) C14513d.m67002f(InterfaceC13778a.class);
            if (interfaceC13778a != null) {
                return interfaceC13778a.mo63969tr();
            }
            return false;
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: Fx */
        public final boolean mo70117Fx() {
            return C15472o.m70427Gs().m70448Fx();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: Fy */
        public final String mo70118Fy() {
            return C15380a.m70185Fy();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: Fz */
        public final InterfaceC14555b mo70119Fz() {
            return C15380a.m70186RB();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: FA */
        public final List<AdTemplate> mo70109FA() {
            return C15007b.m68362Lz().m68372FA();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: FB */
        public final String mo70110FB() {
            return C15352i.m69955EQ();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: FC */
        public final JSONObject mo70111FC() {
            return C13823a.m64115vL().m64143o("", "").toJson();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: FD */
        public final JSONObject mo70112FD() {
            return new C15108f((List<C15116n>) null).getBodyParams();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: FE */
        public final Map<String, String> mo70113FE() {
            return new C15108f((List<C15116n>) null).getHeader();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: ax */
        public final String mo70121ax(String str) {
            return C14538d.m67044ax(str);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15528f
        /* JADX INFO: renamed from: a */
        public final void mo70120a(String str, Map<String, String> map, String str2) {
            C14538d.m67043a(str, map, str2);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.k$c */
    public static class c implements InterfaceC15530h {
        private c() {
        }

        public /* synthetic */ c(byte b) {
            this();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        public final <T> T getAppConfigData(T t, AbstractC15342b<JSONObject, T> abstractC15342b) {
            return (T) C14969e.m68124JS().getAppConfigData(null, abstractC15342b);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: ao */
        public final boolean mo70161ao(long j) {
            return C14969e.m68211ao(j);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FF */
        public final boolean mo70127FF() {
            return C14969e.m68079FF();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FG */
        public final boolean mo70128FG() {
            return C14969e.m68213b(C14967c.aOe);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FH */
        public final boolean mo70129FH() {
            return C14969e.m68080FH();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FI */
        public final boolean mo70130FI() {
            return C14969e.m68081FI();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FJ */
        public final String mo70131FJ() {
            return C14969e.m68082FJ();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FK */
        public final String mo70132FK() {
            return C14969e.m68083FK();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FL */
        public final List<String> mo70133FL() {
            return C14969e.m68084FL();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: cP */
        public final boolean mo70163cP(String str) {
            return C14965a.m68066cP(str);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        public final String getUserAgent() {
            return C14969e.getUserAgent();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FM */
        public final boolean mo70134FM() {
            return C14969e.m68085FM();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FN */
        public final boolean mo70135FN() {
            return C14969e.m68086FN();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FO */
        public final boolean mo70136FO() {
            return C14969e.m68087FO();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        public final String getAppId() {
            return ServiceProvider.getAppId();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FP */
        public final boolean mo70137FP() {
            return C14969e.m68129JX();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: bf */
        public final int mo70162bf(Context context) {
            return C14972c.m68225bO(context);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FQ */
        public final boolean mo70138FQ() {
            return C14969e.m68088FQ();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FR */
        public final boolean mo70139FR() {
            return C14969e.m68089FR();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FS */
        public final int mo70140FS() {
            return C14969e.m68090FS();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FT */
        public final int mo70141FT() {
            return C14969e.m68091FT();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Dv */
        public final boolean mo70126Dv() {
            return C14969e.m68078Dv();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FU */
        public final double mo70142FU() {
            return C14969e.m68092FU();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FV */
        public final boolean mo70143FV() {
            return C14969e.m68093FV();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FW */
        public final boolean mo70144FW() {
            return C14969e.m68210a(C14967c.aPM);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FX */
        public final boolean mo70145FX() {
            return C14969e.m68210a(C14967c.aPN);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FY */
        public final boolean mo70146FY() {
            return C14969e.m68210a(C14967c.aPO);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: FZ */
        public final boolean mo70147FZ() {
            return C14969e.m68094FZ();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Ga */
        public final int mo70148Ga() {
            return C14969e.m68098Ga();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gb */
        public final boolean mo70149Gb() {
            return C14969e.m68099Gb();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gc */
        public final String mo70150Gc() {
            return C14969e.m68207a(C14967c.aPW);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gd */
        public final boolean mo70151Gd() {
            return C14969e.m68213b(C14967c.aQa);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Ge */
        public final boolean mo70152Ge() {
            return C14969e.m68210a(C14967c.aQu);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gf */
        public final boolean mo70153Gf() {
            return C14969e.m68210a(C14967c.aOr);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gg */
        public final String mo70154Gg() {
            return C14969e.m68207a(C14967c.aOs);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gh */
        public final String mo70155Gh() {
            return C14969e.m68207a(C14967c.aQg);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: cQ */
        public final int mo70164cQ(String str) {
            return C14969e.m68215cQ(str);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: cR */
        public final int mo70165cR(String str) {
            return C14969e.m68216cR(str);
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gi */
        public final boolean mo70156Gi() {
            return C14967c.aQm.getValue().booleanValue();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gj */
        public final int mo70157Gj() {
            return C14967c.aQn.getValue().intValue();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gk */
        public final boolean mo70158Gk() {
            return C14969e.m68102Gk();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gl */
        public final int mo70159Gl() {
            return C14969e.m68103Gl();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        /* JADX INFO: renamed from: Gm */
        public final int mo70160Gm() {
            return C14969e.m68104Gm();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15530h
        public final boolean enableInflaterOptimize() {
            return C14969e.enableInflaterOptimize();
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.k$a */
    public static class a implements InterfaceC15523a {
        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.kwad.sdk.service.p1169a.InterfaceC15523a
        /* JADX INFO: renamed from: k */
        public final void mo70107k(Context context, AdTemplate adTemplate) {
            C13606a.m63178a(new C13606a.a(context).m63206aJ(adTemplate).m63223au(true));
        }
    }
}
