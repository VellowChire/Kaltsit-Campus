package com.smartdigimkt.p1309d1;

import android.text.TextUtils;
import android.view.View;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1407t.InterfaceC18933m;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.d1.g */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17647g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC17649i f65446a;

    public ViewOnClickListenerC17647g(DialogC17649i dialogC17649i) {
        this.f65446a = dialogC17649i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogC17649i dialogC17649i = this.f65446a;
        AbstractC18074c abstractC18074c = dialogC17649i.f65449b;
        C18016a c18016a = dialogC17649i.f65450c;
        String str = TextUtils.isEmpty(dialogC17649i.f65465r) ? "0" : this.f65446a.f65465r;
        String string = this.f65446a.f65453f.getText().toString();
        if (abstractC18074c != null && c18016a != null) {
            C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
            c18240c.f67763a = "1004652";
            c18240c.m77297a(c18016a);
            c18240c.f67774l = String.valueOf(c18016a.f66597j);
            c18240c.f67775m = c18016a.f66592e;
            if (abstractC18074c instanceof C18190a) {
                c18240c.f67776n = "1";
            } else if (abstractC18074c instanceof C18073b) {
                c18240c.f67776n = "2";
            }
            c18240c.f67777o = str;
            c18240c.f67778p = string;
            c18240c.f67779q = abstractC18074c.f66765a;
            c18240c.f67780r = abstractC18074c.f66767b;
            c18240c.f67781s = abstractC18074c.f66781m;
            c18240c.f67782t = abstractC18074c.f66769c;
            c18240c.f67783u = abstractC18074c.f66771d;
            c18240c.f67784v = abstractC18074c.f66773e;
            c18240c.f67785w = abstractC18074c.f66774f;
            c18240c.f67786x = abstractC18074c.f66777i;
            try {
                if (abstractC18074c instanceof AbstractC18079h) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = ((AbstractC18079h) abstractC18074c).f67003h0;
                    if (!TextUtils.isEmpty(str2)) {
                        JSONArray jSONArray = new JSONArray(str2);
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            sb.append(jSONArray.optString(i));
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                        }
                        if (sb.length() > 1) {
                            sb.deleteCharAt(sb.length() - 1);
                        }
                        c18240c.f67787y = sb.toString();
                    }
                }
            } catch (Throwable unused) {
            }
            AbstractC19029h.m77931a(c18240c);
        }
        DialogC17649i dialogC17649i2 = this.f65446a;
        InterfaceC18933m interfaceC18933m = dialogC17649i2.f65451d;
        C19202e.m78157a().m78160a(30L, (Runnable) new RunnableC17648h(dialogC17649i2));
    }
}
