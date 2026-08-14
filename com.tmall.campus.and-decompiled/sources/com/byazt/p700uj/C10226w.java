package com.byazt.p700uj;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4589n;
import com.byazt.p254ad.C6961a;
import com.byazt.p254ad.C6962t;
import com.byazt.p254ad.C6963vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p376ft.InterfaceC7881w;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p589pn.C9501vf;
import com.byazt.p616qu.C9669vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p728vu.C10363a;
import com.byazt.p755wv.C10558a;
import com.byazt.p755wv.C10559vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uj.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1985, 80})
public class C10226w extends AbstractC10220a {

    /* JADX INFO: renamed from: a */
    public InterfaceC7877i f46220a;

    /* JADX INFO: renamed from: dt */
    public final Context f46221dt;

    /* JADX INFO: renamed from: i */
    public C9501vf f46222i;

    /* JADX INFO: renamed from: t */
    public List<String> f46223t;

    /* JADX INFO: renamed from: a */
    public byte mo49901a() {
        return (byte) 2;
    }

    /* JADX INFO: renamed from: t */
    public byte mo49902t() {
        return (byte) 0;
    }

    public C10226w(Context context, C9501vf c9501vf, InterfaceC7877i interfaceC7877i) {
        super(context, interfaceC7877i, c9501vf == null ? C9501vf.m45435t() : c9501vf);
        this.f46223t = new ArrayList();
        this.f46221dt = context;
        this.f46222i = c9501vf;
        this.f46220a = interfaceC7877i;
        if (c9501vf == null) {
            this.f46222i = C9501vf.m45435t();
        }
    }

    @Override // com.byazt.p629rj.AbstractC9768vf
    /* JADX INFO: renamed from: vf */
    public boolean mo38743vf(InterfaceC7873a interfaceC7873a) {
        return C6963vf.m26548i(interfaceC7873a);
    }

    @Override // com.byazt.p700uj.AbstractC10220a
    /* JADX INFO: renamed from: dt */
    public InterfaceC7877i mo49893dt() {
        return this.f46220a;
    }

    @Override // com.byazt.p700uj.AbstractC10220a
    /* JADX INFO: renamed from: vf */
    public String mo49896vf() {
        InterfaceC7881w interfaceC7881wMo34784a = this.f46220a.mo34784a();
        if (interfaceC7881wMo34784a != null) {
            return interfaceC7881wMo34784a.mo34837a();
        }
        return null;
    }

    @Override // com.byazt.p700uj.InterfaceC10224t
    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> mo49912vf(int i, String str, int i2, boolean z) {
        String str2;
        InterfaceC7874dt interfaceC7874dt;
        String string;
        String string2;
        int i3;
        long jM51616vf = C10559vf.m51616vf(i, getContext(), this.f46220a);
        C6962t.m26522a(mo49896vf() + " query db max :" + jM51616vf + " limit:" + i, this.f46220a);
        if (jM51616vf <= 0) {
            jM51616vf = 1;
        } else if (jM51616vf > 100) {
            jM51616vf = 100;
        }
        String str3 = str + " DESC limit " + jM51616vf;
        List<InterfaceC7873a> arrayList = new ArrayList<>();
        this.f46223t.clear();
        InterfaceC7877i interfaceC7877i = this.f46220a;
        String str4 = BaseConstants.EVENT_LABEL_AD_EXTRA_DATA;
        Cursor cursorQuery = C10363a.query(getContext(), mo49896vf(), new String[]{"id", "value", "encrypt", "retry"}, null, null, null, null, str3, interfaceC7877i);
        if (cursorQuery != null) {
            try {
                InterfaceC7874dt interfaceC7874dtMo34785dt = this.f46220a.mo34785dt();
                while (cursorQuery.moveToNext()) {
                    try {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                        string2 = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                        int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("encrypt"));
                        i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("retry"));
                        if (i4 == 1) {
                            string2 = interfaceC7874dtMo34785dt.mo34773vf(string2);
                        }
                    } catch (Throwable th) {
                        th = th;
                        str2 = str4;
                    }
                    if (TextUtils.isEmpty(string2)) {
                        this.f46223t.add(string);
                    } else {
                        if (arrayList.size() > 100) {
                            break;
                        }
                        JSONObject jSONObject = new JSONObject(string2);
                        str2 = str4;
                        try {
                            String strOptString = jSONObject.optString(str2);
                            if (TextUtils.isEmpty(strOptString)) {
                                interfaceC7874dt = interfaceC7874dtMo34785dt;
                            } else {
                                JSONObject jSONObject2 = new JSONObject(strOptString);
                                jSONObject2.put(C4589n.b.f12144h, i3);
                                interfaceC7874dt = interfaceC7874dtMo34785dt;
                                try {
                                    jSONObject2.put("db_rd", System.currentTimeMillis());
                                    jSONObject.put(str2, jSONObject2.toString());
                                } catch (Throwable th2) {
                                    th = th2;
                                    C6962t.m26526t(th.getMessage(), this.f46220a);
                                }
                            }
                            C9669vf c9669vf = new C9669vf(string, jSONObject);
                            c9669vf.mo34742a(i3 + 1);
                            c9669vf.mo34753vf(mo49902t());
                            c9669vf.mo34741a(mo49901a());
                            C6963vf.m26573vf(jSONObject, c9669vf, this.f46220a, i3);
                            arrayList.add(c9669vf);
                        } catch (Throwable th3) {
                            th = th3;
                            interfaceC7874dt = interfaceC7874dtMo34785dt;
                            C6962t.m26526t(th.getMessage(), this.f46220a);
                            interfaceC7874dtMo34785dt = interfaceC7874dt;
                            str4 = str2;
                        }
                        interfaceC7874dtMo34785dt = interfaceC7874dt;
                        str4 = str2;
                    }
                }
            } finally {
                try {
                    cursorQuery.close();
                    if (!this.f46223t.isEmpty()) {
                        m49923t(this.f46223t);
                        this.f46223t.clear();
                    }
                    if (C6963vf.m26575vf(i2) && !z) {
                        m49924vf(arrayList, 10, 604800000L);
                    }
                } catch (Exception unused) {
                }
            }
        }
        C6962t.m26522a(mo49896vf() + " query db actually size :" + arrayList.size(), this.f46220a);
        return arrayList;
    }

    @Override // com.byazt.p700uj.InterfaceC10224t
    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> mo49913vf(String str, int i, boolean z) {
        C9501vf c9501vf = this.f46222i;
        if (c9501vf == null) {
            return new ArrayList();
        }
        return mo49912vf(c9501vf.m45438a(), str, i, z);
    }

    /* JADX INFO: renamed from: t */
    public String m49923t(List<String> list) {
        mo49896vf();
        list.size();
        String strM50611vf = C10363a.m50611vf(getContext(), "DELETE FROM " + mo49896vf() + " WHERE " + m49921vf("id", (List<?>) list, 1000, true), this.f46220a);
        C6961a.m26520vf(C10558a.f48140vf.m30921lg(), list.size(), this.f46220a);
        m49898vf(list);
        return strM50611vf;
    }

    @Override // com.byazt.p700uj.InterfaceC10224t
    public String delete(List<InterfaceC7873a> list) {
        if (list == null || list.size() == 0) {
            return "list is empty";
        }
        LinkedList linkedList = new LinkedList();
        Iterator<InterfaceC7873a> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().mo34750t());
        }
        C6963vf.m26570vf(list, this.f46220a, mo49896vf());
        String strM50611vf = C10363a.m50611vf(getContext(), "DELETE FROM " + mo49896vf() + " WHERE " + m49921vf("id", (List<?>) linkedList, 1000, true), this.f46220a);
        m49898vf(linkedList);
        return strM50611vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m49922vf(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Context context = getContext();
        String strMo49896vf = mo49896vf();
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i);
        C10363a.delete(context, strMo49896vf, "gen_time <? OR retry >?", new String[]{string, sb2.toString()}, this.f46220a);
    }

    /* JADX INFO: renamed from: vf */
    public void m49924vf(List<InterfaceC7873a> list, int i, long j) {
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            m49918dt(list);
            m49922vf(i, j);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m49918dt(List<InterfaceC7873a> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<InterfaceC7873a> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().mo34750t());
        }
        C10363a.m50611vf(getContext(), "UPDATE " + mo49896vf() + " SET retry = retry+1 WHERE " + m49921vf("id", (List<?>) linkedList, 1000, true), this.f46220a);
    }

    /* JADX INFO: renamed from: dt */
    public static String m49917dt(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* JADX INFO: renamed from: i */
    public static String m49919i(String str) {
        return "ALTER TABLE " + str + " ADD COLUMN encrypt INTEGER default 0";
    }

    /* JADX INFO: renamed from: vf */
    private static String m49921vf(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int iMin = Math.min(i, 1000);
        int size = list.size();
        if (size % iMin == 0) {
            i2 = size / iMin;
        } else {
            i2 = (size / iMin) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * iMin;
            String strM49920vf = m49920vf(TextUtils.join("','", list.subList(i4, Math.min(i4 + iMin, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(strM49920vf);
            sb.append("')");
        }
        return m49920vf(sb.toString(), str + str2 + "('')");
    }

    /* JADX INFO: renamed from: vf */
    private static String m49920vf(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
