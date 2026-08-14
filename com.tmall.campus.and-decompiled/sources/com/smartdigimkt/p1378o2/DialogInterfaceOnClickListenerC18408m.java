package com.smartdigimkt.p1378o2;

import android.content.DialogInterface;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.o2.m */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC18408m implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLandPageActivity f68108a;

    public DialogInterfaceOnClickListenerC18408m(WebLandPageActivity webLandPageActivity) {
        this.f68108a = webLandPageActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        WebLandPageActivity webLandPageActivity = this.f68108a;
        C18016a c18016a = webLandPageActivity.f69879t;
        int iMo76847e = webLandPageActivity.f69878s.mo76847e();
        WebLandPageActivity webLandPageActivity2 = this.f68108a;
        String str = webLandPageActivity2.f69878s.f66765a;
        JSONArray jSONArray = webLandPageActivity2.f69856A;
        String str2 = webLandPageActivity2.f69871l;
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004700";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = str;
        c18240c.f67775m = String.valueOf(iMo76847e);
        c18240c.f67776n = jSONArray != null ? jSONArray.toString() : "";
        c18240c.f67777o = str2;
        c18240c.f67778p = String.valueOf(1);
        AbstractC19029h.m77931a(c18240c);
        this.f68108a.m77854a();
    }
}
