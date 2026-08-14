package com.byazt.p783ya;

import android.text.TextUtils;
import com.byazt.p420hs.C8157vf;
import com.byazt.p622rc.C9716vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.AbstractC10174z;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ya.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 189, 16})
public class C10875vf extends AbstractC10874a {

    /* JADX INFO: renamed from: a */
    public AbstractC10174z f49455a;

    /* JADX INFO: renamed from: vf */
    public C9716vf f49456vf;

    public C10875vf(C9716vf c9716vf) {
        this.f49456vf = c9716vf;
    }

    public C10875vf(AbstractC10174z abstractC10174z) {
        this.f49455a = abstractC10174z;
    }

    @Override // com.byazt.p783ya.AbstractC10874a
    /* JADX INFO: renamed from: vf */
    public Map<String, Object> mo53054vf() {
        HashMap map = new HashMap();
        map.put("app_id", m53057i());
        map.put("app_key", m53058w());
        map.put("app_name", C8157vf.m36867l().m36911tn());
        if ("baidu".equals(mo53051a())) {
            map.put("baidu_https", Boolean.valueOf(C8157vf.m36867l().m36910td()));
            if (!TextUtils.isEmpty(C8157vf.m36867l().m36927w())) {
                map.put("baidu_wx_app_id", C8157vf.m36867l().m36927w());
            }
            Map<String, Object> mapM36880e = C8157vf.m36867l().m36880e();
            if (mapM36880e != null) {
                map.put(MediationConstant.GM_EXTRA_KEY_CLOSE_SHAKE, mapM36880e.get(MediationConstant.GM_EXTRA_KEY_CLOSE_SHAKE));
            }
        }
        return map;
    }

    @Override // com.byazt.p783ya.AbstractC10874a
    /* JADX INFO: renamed from: a */
    public String mo53051a() {
        C9716vf c9716vf = this.f49456vf;
        if (c9716vf != null) {
            return c9716vf.m46781vf();
        }
        AbstractC10174z abstractC10174z = this.f49455a;
        if (abstractC10174z != null) {
            return abstractC10174z.m49661i();
        }
        return "";
    }

    @Override // com.byazt.p783ya.AbstractC10874a
    /* JADX INFO: renamed from: t */
    public String mo53053t() {
        return "";
    }

    /* JADX INFO: renamed from: i */
    private String m53057i() {
        C9716vf c9716vf = this.f49456vf;
        if (c9716vf != null) {
            return c9716vf.m46777a();
        }
        AbstractC10174z abstractC10174z = this.f49455a;
        if (abstractC10174z != null) {
            return abstractC10174z.mo27505t();
        }
        return "";
    }

    /* JADX INFO: renamed from: w */
    private String m53058w() {
        C9716vf c9716vf = this.f49456vf;
        if (c9716vf != null) {
            return c9716vf.m46780t();
        }
        AbstractC10174z abstractC10174z = this.f49455a;
        if (abstractC10174z != null) {
            return abstractC10174z.mo27504dt();
        }
        return "";
    }
}
