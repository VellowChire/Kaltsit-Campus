package com.byazt.p701ul;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.fim.C7774dt;
import com.byazt.hqs.C8151vf;
import com.byazt.hwf.InterfaceC8180t;
import com.byazt.p321de.C7494fo;
import com.byazt.p639ru.AbstractC9845dt;
import com.byazt.p639ru.AbstractC9846t;
import com.byazt.p639ru.AbstractC9847vf;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ul.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 207, 71})
public class C10231dt extends AbstractC9847vf {

    /* JADX INFO: renamed from: vf */
    public InterfaceC8180t f46229vf;

    public C10231dt(InterfaceC8180t interfaceC8180t) {
        this.f46229vf = interfaceC8180t;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getTitle() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31598vf();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getDescription() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31598vf();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getIconUrl() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31588a();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getImageUrl() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31595t();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getActionText() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31589dt();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public double getStarRating() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31592i();
        }
        return 0.0d;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public List<String> getImageList() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31602w();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getSource() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31594mj();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public int getAdImageMode() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31603y();
        }
        return 0;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public int getInteractionType() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31591g();
        }
        return 0;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public void registerView(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7774dt c7774dt) {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            interfaceC8180t.mo31599vf(activity, viewGroup, list, list2, list3, C7494fo.m32042vf(c7774dt));
        }
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9845dt getNativeAdAppInfo() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t == null || interfaceC8180t.mo31590fo() == null) {
            return null;
        }
        return new C10232t(this.f46229vf.mo31590fo());
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public boolean hasDislike() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31604z();
        }
        return false;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9846t getDislikeDialog(Activity activity) {
        InterfaceC8180t interfaceC8180t;
        if (activity == null || (interfaceC8180t = this.f46229vf) == null) {
            return null;
        }
        return new C10230a(activity, null, interfaceC8180t);
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9846t getDislikeDialog(Activity activity, Map<String, Object> map) {
        InterfaceC8180t interfaceC8180t;
        if (activity == null || map == null || (interfaceC8180t = this.f46229vf) == null) {
            return null;
        }
        return new C10230a(activity, map, interfaceC8180t);
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            interfaceC8180t.mo31600vf(activity, c8151vf);
        }
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            interfaceC8180t.mo31601vf(dialog, numArr);
        }
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9904mj getDislikeDialog2(Activity activity) {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31586a(activity);
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr) {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31587a(dialog, numArr);
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9896dt getDislikeInfo() {
        InterfaceC8180t interfaceC8180t = this.f46229vf;
        if (interfaceC8180t != null) {
            return interfaceC8180t.mo31593l();
        }
        return null;
    }
}
