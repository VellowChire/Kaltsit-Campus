package com.byazt.p720vi;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7890cz;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7900mj;
import com.byazt.p378fv.C7903vf;
import com.byazt.p378fv.C7904w;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7902t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p573ou.C9369i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p809zf.C11065a;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.vi.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 429, 15})
public class C10339t extends AbstractC10337dt {

    /* JADX INFO: renamed from: fo */
    public Map<String, String> f46980fo;

    /* JADX INFO: renamed from: g */
    public boolean f46981g;

    /* JADX INFO: renamed from: y */
    public C7903vf f46982y;

    /* JADX INFO: renamed from: vf */
    public static final C7903vf f46979vf = new C7903vf.vf().m35000vf().m34999a();

    /* JADX INFO: renamed from: a */
    public static final C7903vf f46978a = new C7903vf.vf().m34999a();

    public C10339t(C7898l c7898l) {
        super(c7898l);
        this.f46982y = f46979vf;
        this.f46981g = false;
        this.f46980fo = new HashMap();
    }

    /* JADX INFO: renamed from: vf */
    public void m50525vf(String str, String str2) {
        if (str == null) {
            C9369i.m44277vf("GetExecutor", "name cannot be null !!!");
        } else {
            this.f46980fo.put(str, str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50524vf(final AbstractC10149vf abstractC10149vf) {
        try {
            AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
            if (this.f46981g) {
                vfVar.m34927vf(this.f46974w);
            } else {
                C7900mj.vf vfVar2 = new C7900mj.vf();
                Uri uri = Uri.parse(this.f46974w);
                vfVar2.m34987vf(uri.getScheme());
                vfVar2.m34981a(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    vfVar2.m34984t(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.f46980fo.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.f46980fo.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        vfVar2.m34988vf(strEncode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                vfVar.m34923vf(vfVar2.m34982a());
            }
            m50509vf(vfVar);
            vfVar.m34924vf(this.f46982y);
            vfVar.m34926vf((Object) m50502a());
            this.f46972t.mo34934vf(vfVar.m34921vf().m34920a()).mo34894vf(new InterfaceC7902t() { // from class: com.byazt.vi.t.1
                @Override // com.byazt.p378fv.InterfaceC7902t
                public void onFailure(InterfaceC7889a interfaceC7889a, IOException iOException) {
                    AbstractC10149vf abstractC10149vf2 = abstractC10149vf;
                    if (abstractC10149vf2 != null) {
                        abstractC10149vf2.mo28624vf(C10339t.this, iOException);
                    }
                }

                @Override // com.byazt.p378fv.InterfaceC7902t
                public void onResponse(InterfaceC7889a interfaceC7889a, AbstractC7901qa abstractC7901qa) throws IOException {
                    String strMo34895a;
                    if (abstractC10149vf != null) {
                        HashMap map = new HashMap();
                        if (abstractC7901qa != null) {
                            C7904w c7904wMo34992mj = abstractC7901qa.mo34992mj();
                            if (c7904wMo34992mj != null) {
                                for (int i = 0; i < c7904wMo34992mj.m35003vf(); i++) {
                                    map.put(c7904wMo34992mj.m35004vf(i), c7904wMo34992mj.m35001a(i));
                                }
                            }
                            AbstractC7890cz abstractC7890czMo34997w = abstractC7901qa.mo34997w();
                            if (abstractC7890czMo34997w == null) {
                                strMo34895a = "";
                            } else {
                                strMo34895a = abstractC7890czMo34997w.mo34895a();
                            }
                            abstractC10149vf.mo28623vf(C10339t.this, new C11065a(abstractC7901qa.mo34990dt(), abstractC7901qa.mo34993t(), abstractC7901qa.mo34991i(), map, strMo34895a, abstractC7901qa.mo34989a(), abstractC7901qa.mo34994vf()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            if (C9369i.m44278vf()) {
                C8826qa.m41139vf(th);
            }
            if (abstractC10149vf != null) {
                abstractC10149vf.mo28624vf(this, new IOException(th.getMessage()));
            }
        }
    }

    @Override // com.byazt.p720vi.AbstractC10337dt
    /* JADX INFO: renamed from: vf */
    public C11065a mo50499vf() {
        try {
            AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
            if (this.f46981g) {
                vfVar.m34927vf(this.f46974w);
            } else {
                C7900mj.vf vfVar2 = new C7900mj.vf();
                Uri uri = Uri.parse(this.f46974w);
                vfVar2.m34987vf(uri.getScheme());
                vfVar2.m34981a(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    vfVar2.m34984t(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.f46980fo.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.f46980fo.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        vfVar2.m34988vf(strEncode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                vfVar.m34923vf(vfVar2.m34982a());
            }
            m50509vf(vfVar);
            vfVar.m34924vf(this.f46982y);
            vfVar.m34926vf((Object) m50502a());
            AbstractC7901qa abstractC7901qaMo34890a = this.f46972t.mo34934vf(vfVar.m34921vf().m34920a()).mo34890a();
            if (abstractC7901qaMo34890a == null) {
                return null;
            }
            HashMap map = new HashMap();
            C7904w c7904wMo34992mj = abstractC7901qaMo34890a.mo34992mj();
            if (c7904wMo34992mj != null) {
                for (int i = 0; i < c7904wMo34992mj.m35003vf(); i++) {
                    map.put(c7904wMo34992mj.m35004vf(i), c7904wMo34992mj.m35001a(i));
                }
            }
            AbstractC7890cz abstractC7890czMo34997w = abstractC7901qaMo34890a.mo34997w();
            return new C11065a(abstractC7901qaMo34890a.mo34990dt(), abstractC7901qaMo34890a.mo34993t(), abstractC7901qaMo34890a.mo34991i(), map, abstractC7890czMo34997w != null ? abstractC7890czMo34997w.mo34895a() : "", abstractC7901qaMo34890a.mo34989a(), abstractC7901qaMo34890a.mo34994vf());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }
}
