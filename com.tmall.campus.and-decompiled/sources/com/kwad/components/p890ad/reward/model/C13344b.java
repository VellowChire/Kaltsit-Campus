package com.kwad.components.p890ad.reward.model;

import android.content.Context;
import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15554ai;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.model.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13344b extends C15131a {

    /* JADX INFO: renamed from: kc */
    private static SimpleDateFormat f56845kc = new SimpleDateFormat(oOO000o.OooO00o);

    /* JADX INFO: renamed from: mC */
    public long f56846mC = -1;

    /* JADX INFO: renamed from: mD */
    public int f56847mD = 0;

    /* JADX INFO: renamed from: L */
    public static void m61309L(Context context) {
        String strM70876Vm = C15554ai.m70876Vm();
        C13344b c13344b = new C13344b();
        if (TextUtils.isEmpty(strM70876Vm)) {
            c13344b.f56847mD = 1;
            c13344b.f56846mC = System.currentTimeMillis();
            C15554ai.m70908am(context, c13344b.toJson().toString());
            return;
        }
        try {
            c13344b.parseJson(new JSONObject(strM70876Vm));
            if (m61310b(c13344b.f56846mC, System.currentTimeMillis())) {
                c13344b.f56847mD++;
            } else {
                c13344b.f56847mD = 1;
                c13344b.f56846mC = System.currentTimeMillis();
            }
            C15554ai.m70908am(context, c13344b.toJson().toString());
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    /* JADX INFO: renamed from: dX */
    public static int m61311dX() {
        String strM70876Vm = C15554ai.m70876Vm();
        if (TextUtils.isEmpty(strM70876Vm)) {
            return 0;
        }
        C13344b c13344b = new C13344b();
        try {
            c13344b.parseJson(new JSONObject(strM70876Vm));
            if (m61310b(c13344b.f56846mC, System.currentTimeMillis())) {
                return c13344b.f56847mD;
            }
            return 0;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m61310b(long j, long j2) {
        if (j > 0 && j2 > 0) {
            try {
                return f56845kc.format(new Date(j)).equals(f56845kc.format(new Date(j2)));
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        return false;
    }
}
