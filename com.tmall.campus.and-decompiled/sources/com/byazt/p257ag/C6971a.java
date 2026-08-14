package com.byazt.p257ag;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byakv.p250z.SoftDecTool;
import com.byazt.p675tg.InterfaceC10114vf;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.util.Iterator;
import java.util.LinkedList;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ag.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 155, 63})
public class C6971a {

    /* JADX INFO: renamed from: vf */
    public static volatile C6971a f28169vf;

    /* JADX INFO: renamed from: a */
    public SharedPreferences f28170a;

    /* JADX INFO: renamed from: dt */
    public LinkedList<JSONObject> f28171dt;

    /* JADX INFO: renamed from: i */
    public LinkedList<JSONObject> f28172i;

    /* JADX INFO: renamed from: t */
    public LinkedList<JSONObject> f28173t;

    /* JADX INFO: renamed from: w */
    public long f28174w;

    public C6971a() {
        this.f28170a = null;
        this.f28173t = null;
        this.f28171dt = null;
        this.f28172i = null;
        this.f28174w = 0L;
        this.f28170a = SoftDecTool.getSharedPreferences("pithar");
        this.f28173t = m26651t("sp_angle");
        this.f28171dt = m26651t("sp_screen");
        this.f28172i = m26651t("sp_net");
        this.f28174w = C6973i.m26679vf().m26684t() / C6973i.m26679vf().m26681dt();
    }

    /* JADX INFO: renamed from: vf */
    public static C6971a m26652vf() {
        if (f28169vf == null) {
            synchronized (C6971a.class) {
                try {
                    if (f28169vf == null) {
                        f28169vf = new C6971a();
                    }
                } finally {
                }
            }
        }
        return f28169vf;
    }

    /* JADX INFO: renamed from: vf */
    public LinkedList<JSONObject> m26655vf(String str) {
        if ("sp_angle".equals(str)) {
            return this.f28173t;
        }
        if ("sp_screen".equals(str)) {
            return this.f28171dt;
        }
        if ("sp_net".equals(str)) {
            return this.f28172i;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m26658vf(JSONObject jSONObject, String str) {
        LinkedList<JSONObject> linkedListM26655vf = m26655vf(str);
        if (linkedListM26655vf == null) {
            return;
        }
        linkedListM26655vf.add(jSONObject);
        if (linkedListM26655vf.size() > this.f28174w) {
            linkedListM26655vf.remove(0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM26684t = jCurrentTimeMillis - C6973i.m26679vf().m26684t();
        Iterator<JSONObject> it = linkedListM26655vf.iterator();
        JSONObject jSONObject2 = null;
        while (it.hasNext()) {
            JSONObject next = it.next();
            long jOptLong = next.optLong("t", 0L);
            if (jOptLong < jM26684t) {
                it.remove();
                jSONObject2 = next;
            } else if (jOptLong > jCurrentTimeMillis) {
                it.remove();
            }
        }
        if (jSONObject2 != null && linkedListM26655vf.size() < 2) {
            linkedListM26655vf.add(0, jSONObject2);
        }
        m26657vf(str, linkedListM26655vf);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m26653a(String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if ("android.intent.action.SCREEN_OFF".equals(str)) {
                LinkedList<JSONObject> linkedListM26655vf = m26655vf("sp_screen");
                int i = 1;
                if (linkedListM26655vf != null && !linkedListM26655vf.isEmpty()) {
                    JSONObject jSONObject = linkedListM26655vf.get(linkedListM26655vf.size() - 1);
                    if (jSONObject.optLong("t", 0L) / C12930bg.f54279s == jCurrentTimeMillis / C12930bg.f54279s) {
                        int iOptInt = jSONObject.optInt("val", 0) + 1;
                        linkedListM26655vf.remove(linkedListM26655vf.size() - 1);
                        i = iOptInt;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("t", jCurrentTimeMillis);
                    jSONObject2.put("val", i);
                    m26658vf(jSONObject2, "sp_screen");
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m26656vf(int i) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iOptInt = i == 4 ? 1 : i > 0 ? 2 : 0;
            LinkedList<JSONObject> linkedListM26655vf = m26655vf("sp_net");
            if (linkedListM26655vf != null && !linkedListM26655vf.isEmpty()) {
                JSONObject jSONObject = linkedListM26655vf.get(linkedListM26655vf.size() - 1);
                if (jSONObject.optLong("t", 0L) / C12930bg.f54279s == jCurrentTimeMillis / C12930bg.f54279s) {
                    iOptInt |= jSONObject.optInt("val", 0);
                    linkedListM26655vf.remove(linkedListM26655vf.size() - 1);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("t", jCurrentTimeMillis);
                jSONObject2.put("val", iOptInt);
                m26658vf(jSONObject2, "sp_net");
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    private LinkedList<JSONObject> m26651t(String str) {
        LinkedList<JSONObject> linkedList = new LinkedList<>();
        SharedPreferences sharedPreferences = this.f28170a;
        if (sharedPreferences == null) {
            return linkedList;
        }
        String string = sharedPreferences.getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            for (String str2 : string.split(SymbolExpUtil.SYMBOL_VERTICALBAR)) {
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        linkedList.add(new JSONObject(str2));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: vf */
    public void m26657vf(String str, LinkedList<JSONObject> linkedList) {
        if (linkedList == null || this.f28170a == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<JSONObject> it = linkedList.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append(SymbolExpUtil.SYMBOL_VERTICALBAR);
        }
        SharedPreferences.Editor editorEdit = this.f28170a.edit();
        editorEdit.putString(str, sb.toString());
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: vf */
    public LinkedList<JSONObject> m26654vf(long j) {
        if (j == 0) {
            return this.f28173t;
        }
        LinkedList<JSONObject> linkedList = new LinkedList<>();
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = null;
        for (JSONObject jSONObject2 : this.f28173t) {
            if (jCurrentTimeMillis - jSONObject2.optLong("t", 0L) < j) {
                linkedList.add(jSONObject2);
            } else {
                jSONObject = jSONObject2;
            }
        }
        if (jSONObject != null && linkedList.size() < 2) {
            linkedList.add(0, jSONObject);
        }
        return linkedList;
    }
}
