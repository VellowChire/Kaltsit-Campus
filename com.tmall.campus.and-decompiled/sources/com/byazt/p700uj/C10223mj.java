package com.byazt.p700uj;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.byazt.p254ad.C6961a;
import com.byazt.p254ad.C6963vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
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

/* JADX INFO: renamed from: com.byazt.uj.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1985, 120})
public class C10223mj extends AbstractC10220a {

    /* JADX INFO: renamed from: a */
    public InterfaceC7877i f46217a;

    /* JADX INFO: renamed from: dt */
    public C9501vf f46218dt;

    /* JADX INFO: renamed from: t */
    public List<String> f46219t;

    /* JADX INFO: renamed from: a */
    public byte mo49909a() {
        return (byte) 1;
    }

    /* JADX INFO: renamed from: t */
    public byte mo49910t() {
        return (byte) 2;
    }

    public C10223mj(Context context, C9501vf c9501vf, InterfaceC7877i interfaceC7877i) {
        super(context, interfaceC7877i, c9501vf == null ? C9501vf.m45435t() : c9501vf);
        this.f46219t = new ArrayList();
        this.f46218dt = c9501vf;
        this.f46217a = interfaceC7877i;
        if (c9501vf == null) {
            this.f46218dt = C9501vf.m45435t();
        }
    }

    @Override // com.byazt.p629rj.AbstractC9768vf
    /* JADX INFO: renamed from: vf */
    public boolean mo38743vf(InterfaceC7873a interfaceC7873a) {
        return C6963vf.m26580w(interfaceC7873a);
    }

    @Override // com.byazt.p700uj.AbstractC10220a
    /* JADX INFO: renamed from: dt */
    public InterfaceC7877i mo49893dt() {
        return this.f46217a;
    }

    @Override // com.byazt.p700uj.AbstractC10220a
    /* JADX INFO: renamed from: vf */
    public String mo49896vf() {
        return this.f46217a.mo34784a().mo34838dt();
    }

    @Override // com.byazt.p700uj.InterfaceC10224t
    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> mo49912vf(int i, String str, int i2, boolean z) {
        long jM51616vf = C10559vf.m51616vf(i, getContext(), this.f46217a);
        if (jM51616vf <= 0) {
            jM51616vf = 1;
        } else if (jM51616vf > 100) {
            jM51616vf = 100;
        }
        String str2 = str + " DESC limit " + jM51616vf;
        ArrayList arrayList = new ArrayList();
        this.f46219t.clear();
        Cursor cursorQuery = C10363a.query(getContext(), mo49896vf(), new String[]{"id", "value", "encrypt", "retry"}, null, null, null, null, str2, this.f46217a);
        if (cursorQuery != null) {
            while (true) {
                try {
                    if (cursorQuery.moveToNext()) {
                        try {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                            int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("encrypt"));
                            int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("retry"));
                            if (i3 == 1) {
                                string2 = this.f46217a.mo34785dt().mo34773vf(string2);
                            }
                            if (TextUtils.isEmpty(string2)) {
                                this.f46219t.add(string);
                            } else {
                                if (arrayList.size() > 100) {
                                    break;
                                }
                                C9669vf c9669vf = new C9669vf(string, new JSONObject(string2));
                                c9669vf.mo34742a(i4 + 1);
                                c9669vf.mo34741a(mo49910t());
                                c9669vf.mo34753vf(mo49909a());
                                arrayList.add(c9669vf);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } finally {
                }
            }
            try {
                cursorQuery.close();
                if (!this.f46219t.isEmpty()) {
                    m49911t(this.f46219t);
                    this.f46219t.clear();
                }
                if (C6963vf.m26575vf(i2) && !z) {
                    m49914vf(arrayList, 10, 604800000L);
                }
            } catch (Exception unused2) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public void m49911t(List<String> list) {
        mo49896vf();
        list.size();
        C10363a.m50611vf(getContext(), "DELETE FROM " + mo49896vf() + " WHERE " + m49907vf("id", (List<?>) list, 1000, true), this.f46217a);
        C6961a.m26520vf(C10558a.f48140vf.m30921lg(), list.size(), this.f46217a);
        m49898vf(list);
    }

    @Override // com.byazt.p700uj.InterfaceC10224t
    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> mo49913vf(String str, int i, boolean z) {
        C9501vf c9501vf = this.f46218dt;
        if (c9501vf == null) {
            return new ArrayList();
        }
        return mo49912vf(c9501vf.m45438a(), str, i, z);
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
        C6963vf.m26570vf(list, this.f46217a, mo49896vf());
        String strM50611vf = C10363a.m50611vf(getContext(), "DELETE FROM " + mo49896vf() + " WHERE " + m49907vf("id", (List<?>) linkedList, 1000, true), this.f46217a);
        m49898vf(linkedList);
        return strM50611vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m49908vf(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Context context = getContext();
        String strMo49896vf = mo49896vf();
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i);
        C10363a.delete(context, strMo49896vf, "gen_time <? OR retry >?", new String[]{string, sb2.toString()}, this.f46217a);
    }

    /* JADX INFO: renamed from: vf */
    public void m49914vf(List<InterfaceC7873a> list, int i, long j) {
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            m49904dt(list);
            m49908vf(i, j);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m49904dt(List<InterfaceC7873a> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<InterfaceC7873a> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().mo34750t());
        }
        C10363a.m50611vf(getContext(), "UPDATE " + mo49896vf() + " SET retry = retry+1 WHERE " + m49907vf("id", (List<?>) linkedList, 1000, true), this.f46217a);
    }

    /* JADX INFO: renamed from: dt */
    public static String m49903dt(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* JADX INFO: renamed from: i */
    public static String m49905i(String str) {
        return "ALTER TABLE " + str + " ADD COLUMN encrypt INTEGER default 0";
    }

    /* JADX INFO: renamed from: vf */
    private static String m49907vf(String str, List<?> list, int i, boolean z) {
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
            String strM49906vf = m49906vf(TextUtils.join("','", list.subList(i4, Math.min(i4 + iMin, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(strM49906vf);
            sb.append("')");
        }
        return m49906vf(sb.toString(), str + str2 + "('')");
    }

    /* JADX INFO: renamed from: vf */
    private static String m49906vf(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
