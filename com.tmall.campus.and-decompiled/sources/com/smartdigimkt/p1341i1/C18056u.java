package com.smartdigimkt.p1341i1;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1292a5.C17511u;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1359l1.C18180q;
import com.smartdigimkt.sdk.api.business.express.IExpressComponent;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.i1.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C18056u extends AbstractC18055t {

    /* JADX INFO: renamed from: o */
    public final IExpressComponent f66715o;

    public C18056u(Context context, AbstractC18079h abstractC18079h, C18016a c18016a, IExpressComponent iExpressComponent, boolean z) {
        super(context, abstractC18079h, c18016a, z);
        this.f66715o = iExpressComponent;
        if (iExpressComponent != null) {
            iExpressComponent.registerNativeTemplateListener();
        }
        this.f66708h = iExpressComponent.getAdType();
    }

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
    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    public final View mo77060a(Context context, C17511u c17511u) {
        IExpressComponent iExpressComponent = this.f66715o;
        if (iExpressComponent == null) {
            return null;
        }
        iExpressComponent.setCloseBtnSateFromOut(this.f66713m ? 1 : 0);
        return this.f66715o.getMBOutNativeAdvancedViewGroup();
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    public final void mo77046a(View view, List list, List list2, FrameLayout.LayoutParams layoutParams, View view2) {
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: b */
    public final void mo77049b() {
        this.f66705e = null;
        try {
            IExpressComponent iExpressComponent = this.f66715o;
            if (iExpressComponent != null) {
                iExpressComponent.destroy();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: d */
    public final ViewGroup mo77063d() {
        return null;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: e */
    public final View mo77050e() {
        return this.f66715o.getMBOutNativeAdvancedViewGroup();
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: g */
    public final boolean mo77069g() {
        return true;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: h */
    public final void mo77070h() {
        IExpressComponent iExpressComponent = this.f66715o;
        if (iExpressComponent != null) {
            iExpressComponent.setPauseState(3);
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: i */
    public final void mo77071i() {
        IExpressComponent iExpressComponent = this.f66715o;
        if (iExpressComponent != null) {
            iExpressComponent.setResumeState(3);
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    public final void mo77065a(int i, int i2) {
        this.f66709i = i;
        this.f66710j = i2;
        if (i2 == -2 && i > 0) {
            this.f66710j = (int) ((i * 3.0f) / 4.0f);
        }
        IExpressComponent iExpressComponent = this.f66715o;
        if (iExpressComponent != null) {
            iExpressComponent.setLogoSizeHAndW(i2, i);
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    public final void mo77066a(C18180q c18180q) {
        this.f66705e = c18180q;
        IExpressComponent iExpressComponent = this.f66715o;
        if (iExpressComponent != null) {
            iExpressComponent.setListener(c18180q);
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    public final void mo77048a(boolean z) {
        this.f66706f = z;
        IExpressComponent iExpressComponent = this.f66715o;
        if (iExpressComponent != null) {
            iExpressComponent.setMuteStateFromOut(z ? 1 : 2);
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    public final void mo77067a(String str) {
        this.f66707g = str;
        if (this.f66715o != null) {
            if (!TextUtils.isEmpty(str)) {
                String str2 = this.f66707g;
                str2.getClass();
                switch (str2) {
                    case "1":
                        this.f66715o.setPlayModeFromOut(3);
                        break;
                    case "2":
                        this.f66715o.setPlayModeFromOut(1);
                        break;
                    case "3":
                        this.f66715o.setPlayModeFromOut(2);
                        break;
                }
            }
            this.f66715o.setPlayModeFromOut(3);
        }
    }
}
