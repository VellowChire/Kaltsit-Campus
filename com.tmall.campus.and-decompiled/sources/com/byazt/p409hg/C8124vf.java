package com.byazt.p409hg;

import com.byazt.p541ng.InterfaceC9137vf;
import com.byazt.p578pa.C9437a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p676th.C10115a;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p799yw.AbstractC11021w;
import com.byazt.p799yw.C11013a;
import com.byazt.p799yw.C11014dt;
import com.byazt.p799yw.C11015fo;
import com.byazt.p799yw.C11016g;
import com.byazt.p799yw.C11017i;
import com.byazt.p799yw.C11018mj;
import com.byazt.p799yw.C11019t;
import com.byazt.p799yw.C11020vf;
import com.byazt.p799yw.C11022y;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hg.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1051, 16})
public class C8124vf {

    /* JADX INFO: renamed from: vf */
    public static final InterfaceC9137vf f35100vf;

    /* JADX INFO: renamed from: a */
    public final InterfaceC9137vf f35101a;

    /* JADX INFO: renamed from: dt */
    public Deque<InterfaceC10322vf> f35102dt = new LinkedList();

    /* JADX INFO: renamed from: i */
    public String f35103i;

    /* JADX INFO: renamed from: t */
    public InterfaceC10322vf f35104t;

    static {
        int i = 8;
        AbstractC11021w[] abstractC11021wArr = {new C11015fo(), new C11014dt(), new C11016g(), new C11013a(), new C11017i(), new C11020vf(), new C11018mj(), new C11019t(), new C11022y()};
        final InterfaceC9137vf interfaceC9137vf = new InterfaceC9137vf() { // from class: com.byazt.hg.vf.1
            @Override // com.byazt.p541ng.InterfaceC9137vf
            /* JADX INFO: renamed from: vf */
            public int mo36533vf(String str, int i2, Deque<InterfaceC10322vf> deque) {
                return i2;
            }
        };
        while (i >= 0) {
            final AbstractC11021w abstractC11021w = abstractC11021wArr[i];
            i--;
            interfaceC9137vf = new InterfaceC9137vf() { // from class: com.byazt.hg.vf.2
                @Override // com.byazt.p541ng.InterfaceC9137vf
                /* JADX INFO: renamed from: vf */
                public int mo36533vf(String str, int i2, Deque<InterfaceC10322vf> deque) {
                    return abstractC11021w.mo53804vf(str, i2, deque, interfaceC9137vf);
                }
            };
        }
        f35100vf = interfaceC9137vf;
    }

    private C8124vf(String str, InterfaceC9137vf interfaceC9137vf) {
        this.f35101a = interfaceC9137vf;
        this.f35103i = str;
        try {
            m36530vf();
        } catch (Exception e) {
            throw new C10115a(str, e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8124vf m36529vf(String str) {
        return new C8124vf(str, f35100vf);
    }

    /* JADX INFO: renamed from: vf */
    private void m36530vf() {
        int length = this.f35103i.length();
        int i = 0;
        while (i < length) {
            int iMo36533vf = this.f35101a.mo36533vf(this.f35103i, i, this.f35102dt);
            if (iMo36533vf == i) {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.f35103i.substring(0, i));
            }
            i = iMo36533vf;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            InterfaceC10322vf interfaceC10322vfPollFirst = this.f35102dt.pollFirst();
            if (interfaceC10322vfPollFirst != null) {
                arrayList.add(0, interfaceC10322vfPollFirst);
            } else {
                this.f35104t = C9437a.m45084vf(arrayList, this.f35103i, i);
                this.f35102dt = null;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public <T> T m36532vf(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("default_key", jSONObject);
        return (T) m36531vf(map);
    }

    /* JADX INFO: renamed from: vf */
    public <T> T m36531vf(Map<String, JSONObject> map) {
        return (T) this.f35104t.mo39985vf(map);
    }
}
