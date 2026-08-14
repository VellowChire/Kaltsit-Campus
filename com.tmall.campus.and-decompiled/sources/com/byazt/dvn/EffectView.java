package com.byazt.dvn;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.lgj.C8791a;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7097mq;
import com.byazt.p271az.C7128yz;
import com.byazt.p370fm.C7820c;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p491kv.InterfaceC8726y;
import com.byazt.p537nb.InterfaceC9088cp;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9415tn;
import com.byazt.p575oy.C9420y;
import com.byazt.p584ph.C9472a;
import com.byazt.p584ph.C9475mj;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.InterfaceC10656mj;
import com.byazt.p762xc.InterfaceC10661y;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.DEEPLINK_FALL_BACK_CODE, 761})
public class EffectView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public View f32125a;

    /* JADX INFO: renamed from: dt */
    public boolean f32126dt;

    /* JADX INFO: renamed from: i */
    public final C9415tn f32127i;

    /* JADX INFO: renamed from: t */
    public C7088k f32128t;

    /* JADX INFO: renamed from: vf */
    public C7097mq f32129vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC7572vf f32130w;

    /* JADX INFO: renamed from: com.byazt.dvn.EffectView$vf */
    public interface InterfaceC7572vf {
        /* JADX INFO: renamed from: vf */
        void mo32379vf();

        /* JADX INFO: renamed from: vf */
        void mo32380vf(String str);
    }

    public EffectView(@NonNull Context context, C7088k c7088k, C9415tn c9415tn) {
        super(context);
        this.f32126dt = false;
        this.f32128t = c7088k;
        this.f32127i = c9415tn;
        this.f32129vf = C7128yz.m29120t(c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public void m32392vf(InterfaceC7572vf interfaceC7572vf) {
        this.f32130w = interfaceC7572vf;
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.byazt.dvn.EffectView.1
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = i3 - i;
                int i10 = i4 - i2;
                if (EffectView.this.f32126dt || i9 <= 0 || i10 <= 0) {
                    return;
                }
                EffectView.this.f32126dt = true;
                EffectView effectView = EffectView.this;
                effectView.m32391a((View) effectView);
                EffectView.this.removeOnLayoutChangeListener(this);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public boolean m32393vf(View view) {
        C7097mq c7097mq = this.f32129vf;
        return c7097mq != null && view != null && c7097mq.m28607l() && this.f32129vf.m28609vf(view.getWidth(), view.getHeight()) && this.f32129vf.m28611y() != 1 && this.f32129vf.mo28099t() == 3;
    }

    /* JADX INFO: renamed from: a */
    public void m32391a(final View view) {
        if (!m32393vf(view)) {
            m32387vf("meetRenderCondition not meet");
        } else {
            C9488fo.m45374vf(this.f32129vf.m28605fo(), this.f32129vf.m28606g(), new InterfaceC9492t() { // from class: com.byazt.dvn.EffectView.2
                @Override // com.byazt.p587pl.InterfaceC9492t
                /* JADX INFO: renamed from: vf */
                public void mo30652vf(String str) {
                    try {
                        EffectView.this.m32388vf(new JSONObject(str), view);
                    } catch (JSONException e) {
                        EffectView.this.m32387vf("getTplInfoAndRender JSONException:" + e.getMessage());
                    }
                }

                @Override // com.byazt.p587pl.InterfaceC9492t
                /* JADX INFO: renamed from: vf */
                public void mo30651vf() {
                    EffectView.this.m32387vf("getTplInfoAndRender onFailed");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m32388vf(final JSONObject jSONObject, final View view) {
        post(new Runnable() { // from class: com.byazt.dvn.EffectView.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectM40898vf = C8791a.m40898vf(EffectView.this.f32128t, C8791a.m40895vf(view), jSONObject, true, null, false);
                C9472a.vf vfVar = new C9472a.vf();
                vfVar.m52082vf(jSONObjectM40898vf);
                vfVar.m45199vf((InterfaceC9088cp) new C7820c());
                int height = view.getHeight();
                int width = view.getWidth();
                vfVar.m45194a(height);
                vfVar.m45198vf(width);
                vfVar.m52083vf(C9420y.m44864qa().m44888dt());
                vfVar.m52066fo(EffectView.this.f32128t.m28315n());
                vfVar.m45201z(2);
                C9475mj c9475mj = new C9475mj(C9390c.getContext(), EffectView.this.f32128t, vfVar.mo45200vf(), null);
                c9475mj.m45297vf(new InterfaceC10661y() { // from class: com.byazt.dvn.EffectView.3.1
                    @Override // com.byazt.p762xc.InterfaceC10661y
                    /* JADX INFO: renamed from: vf */
                    public void mo30416vf(View view2, int i, InterfaceC8047t interfaceC8047t, int i2) {
                        EffectView.this.m32383vf(view2, i, interfaceC8047t);
                    }

                    @Override // com.byazt.p762xc.InterfaceC10661y
                    /* JADX INFO: renamed from: a */
                    public void mo30415a(View view2, int i, InterfaceC8047t interfaceC8047t, int i2) {
                        EffectView.this.m32383vf(view2, i, interfaceC8047t);
                    }
                });
                c9475mj.m45295vf(new InterfaceC8726y() { // from class: com.byazt.dvn.EffectView.3.2
                    @Override // com.byazt.p491kv.InterfaceC8726y
                    /* JADX INFO: renamed from: vf */
                    public void mo32394vf() {
                        View view2 = EffectView.this.f32125a;
                        if (view2 != null) {
                            view2.setVisibility(8);
                            try {
                                if (EffectView.this.f32125a.getParent() != null) {
                                    ((ViewGroup) EffectView.this.f32125a.getParent()).removeView(EffectView.this.f32125a);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
                c9475mj.mo34607vf(new InterfaceC10656mj() { // from class: com.byazt.dvn.EffectView.3.3
                    @Override // com.byazt.p762xc.InterfaceC10656mj
                    /* JADX INFO: renamed from: vf */
                    public void mo30414vf(View view2, C10651h c10651h) {
                        if (view2 == null) {
                            EffectView.this.m32387vf("renderView is null");
                            return;
                        }
                        EffectView.this.f32125a = view2;
                        if (view2.getParent() != null) {
                            ((ViewGroup) view2.getParent()).removeView(view2);
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams.gravity = 17;
                        EffectView.this.addView(view2, layoutParams);
                        EffectView.this.m32382vf();
                        EffectView.this.f32126dt = false;
                    }

                    @Override // com.byazt.p762xc.InterfaceC10656mj
                    /* JADX INFO: renamed from: vf */
                    public void mo30413vf(int i, String str) {
                        EffectView.this.m32387vf(str);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m32383vf(View view, int i, InterfaceC8047t interfaceC8047t) {
        C7076fo c7076fo;
        if (this.f32127i == null) {
            return;
        }
        if ((i == 1 || i == 2) && (interfaceC8047t instanceof C7072e)) {
            C7072e c7072e = (C7072e) interfaceC8047t;
            c7076fo = new C7076fo();
            c7076fo.m27889vf(c7072e.f28942vf);
            c7076fo.m27854a(c7072e.f28926a);
            c7076fo.m27883t(c7072e.f28940t);
            c7076fo.m27863dt(c7072e.f28929dt);
            c7076fo.m27891vf(c7072e.f28933i);
            c7076fo.m27856a(c7072e.f28943w);
            c7076fo.m27859a(c7072e.f28937lg);
        } else {
            c7076fo = null;
        }
        if (i == 2) {
            this.f32127i.m44805vf(view, c7076fo);
        }
        if (i == 1) {
            this.f32127i.m44800a(view, c7076fo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m32382vf() {
        InterfaceC7572vf interfaceC7572vf = this.f32130w;
        if (interfaceC7572vf != null) {
            interfaceC7572vf.mo32379vf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m32387vf(String str) {
        InterfaceC7572vf interfaceC7572vf = this.f32130w;
        if (interfaceC7572vf != null) {
            interfaceC7572vf.mo32380vf(str);
        }
    }
}
