package com.byazt.p814zk;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p119f.C4590o;
import com.byazt.p336dv.C7567vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p814zk.C11080mj;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.zk.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1663, 15})
public class C11081t implements InterfaceC11077a {
    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54032vf(String str, C11080mj.a aVar, C11083w c11083w, C11080mj.vf vfVar, InterfaceC11082vf interfaceC11082vf) {
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "rit =?", new String[]{str}, null, null, "create_time ASC");
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            int count = (cursorQuery.getCount() - vfVar.m54075dt()) + 1;
            if (count > 0) {
                do {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex(AlipayConstant.SSO_ALIPAY_UUID_KEY));
                    if (interfaceC11082vf != null) {
                        interfaceC11082vf.mo54070vf(new C11080mj.a(cursorQuery.getString(cursorQuery.getColumnIndex("meta_data")), cursorQuery.getLong(cursorQuery.getColumnIndex("create_time")), cursorQuery.getLong(cursorQuery.getColumnIndex(C4590o.a.f12154g)), cursorQuery.getString(cursorQuery.getColumnIndex(AlipayConstant.SSO_ALIPAY_UUID_KEY))));
                    }
                    C7567vf.delete(C9390c.getContext(), "union_meta_cache", "rit=? AND uuid=?", new String[]{str, string});
                    count--;
                    if (count <= 0) {
                        break;
                    }
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", str);
        contentValues.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, aVar.f50812i);
        contentValues.put("create_time", Long.valueOf(aVar.f50814vf));
        contentValues.put("save_version", Integer.valueOf(aVar.f50811dt));
        contentValues.put(C4590o.a.f12154g, Long.valueOf(aVar.f50810a));
        contentValues.put("slot_type", vfVar.m54078vf());
        contentValues.put("is_using", Integer.valueOf(c11083w.f50831vf ? 1 : 0));
        contentValues.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(c11083w.f50829a));
        contentValues.put("ad_index", Integer.valueOf(c11083w.f50830t));
        contentValues.put("meta_data", aVar.f50813t);
        C7567vf.insert(C9390c.getContext(), "union_meta_cache", contentValues);
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public C11080mj.a mo54029vf(String str, C11080mj.vf vfVar, long j, List<String> list) {
        Cursor cursorM54093vf = m54093vf(vfVar, str);
        if (cursorM54093vf == null) {
            return null;
        }
        while (cursorM54093vf.moveToNext()) {
            try {
                try {
                    String string = cursorM54093vf.getString(cursorM54093vf.getColumnIndex(AlipayConstant.SSO_ALIPAY_UUID_KEY));
                    if (list == null || string == null || !list.contains(string)) {
                        String string2 = cursorM54093vf.getString(cursorM54093vf.getColumnIndex("meta_data"));
                        long j2 = cursorM54093vf.getLong(cursorM54093vf.getColumnIndex("create_time"));
                        long j3 = cursorM54093vf.getLong(cursorM54093vf.getColumnIndex(C4590o.a.f12154g));
                        if (j <= 0 || j2 >= j) {
                            C11080mj.a aVar = new C11080mj.a(string2, j2, j3, string);
                            cursorM54093vf.close();
                            return aVar;
                        }
                    }
                } catch (Exception e) {
                    C8826qa.m41128t("RewardFullLoadManager-DB", "db get error", e);
                }
            } catch (Throwable th) {
                cursorM54093vf.close();
                throw th;
            }
        }
        cursorM54093vf.close();
        return null;
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54031vf(String str) {
        C7567vf.delete(C9390c.getContext(), "union_meta_cache", "rit =?", new String[]{str});
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54030vf(C11080mj.vf vfVar) {
        C7567vf.delete(C9390c.getContext(), "union_meta_cache", "slot_type =?", new String[]{vfVar.m54078vf()});
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54033vf(String str, C11080mj.vf vfVar, InterfaceC11082vf interfaceC11082vf) {
        Cursor cursorQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (interfaceC11082vf != null && (cursorQuery = C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time <? AND rit =?", new String[]{String.valueOf(jCurrentTimeMillis), str}, null, null, null)) != null) {
            while (cursorQuery.moveToNext()) {
                interfaceC11082vf.mo54070vf(new C11080mj.a(cursorQuery.getString(cursorQuery.getColumnIndex("meta_data")), cursorQuery.getLong(cursorQuery.getColumnIndex("create_time")), cursorQuery.getLong(cursorQuery.getColumnIndex(C4590o.a.f12154g)), cursorQuery.getString(cursorQuery.getColumnIndex(AlipayConstant.SSO_ALIPAY_UUID_KEY))));
            }
            cursorQuery.close();
        }
        if (vfVar.m54077t()) {
            C7567vf.delete(C9390c.getContext(), "union_meta_cache", "rit =? AND (save_version!=? OR expire_time <?)", new String[]{str, "7611", String.valueOf(jCurrentTimeMillis)});
        } else {
            C7567vf.delete(C9390c.getContext(), "union_meta_cache", "rit =? AND expire_time <?", new String[]{str, String.valueOf(jCurrentTimeMillis)});
        }
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54034vf(String str, String str2) {
        C7567vf.delete(C9390c.getContext(), "union_meta_cache", "rit =? AND uuid =?", new String[]{str, str2});
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: a */
    public void mo54028a(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_using", (Integer) 0);
        C7567vf.update(C9390c.getContext(), "union_meta_cache", contentValues, "rit =?", new String[]{str});
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54035vf(String str, String str2, boolean z) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_using", Boolean.valueOf(z));
        C7567vf.update(C9390c.getContext(), "union_meta_cache", contentValues, "rit =? AND uuid =?", new String[]{str, str2});
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public boolean mo54036vf(String str, C11080mj.vf vfVar) {
        Cursor cursorQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (vfVar.m54077t()) {
            cursorQuery = C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str, "7611"}, null, null, null);
        } else {
            cursorQuery = C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str}, null, null, null);
        }
        if (cursorQuery != null) {
            cursorQuery.getCount();
            z = cursorQuery.getCount() > 0;
            cursorQuery.close();
        }
        return z;
    }

    /* JADX INFO: renamed from: vf */
    private Cursor m54093vf(C11080mj.vf vfVar, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iM54076i = vfVar.m54076i();
        if (iM54076i == 1) {
            if (vfVar.m54077t()) {
                return C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str, "7611"}, null, null, "create_time DESC");
            }
            return C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str}, null, null, "create_time DESC");
        }
        if (iM54076i == 2) {
            if (vfVar.m54077t()) {
                return C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str, "7611"}, null, null, "priority DESC");
            }
            return C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str}, null, null, "priority DESC");
        }
        if (iM54076i == 3) {
            if (vfVar.m54077t()) {
                return C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str, "7611"}, null, null, "ad_index ASC, create_time DESC");
            }
            return C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str}, null, null, "ad_index ASC, create_time DESC");
        }
        if (vfVar.m54077t()) {
            return C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str, "7611"}, null, null, null);
        }
        return C7567vf.query(C9390c.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str}, null, null, null);
    }
}
