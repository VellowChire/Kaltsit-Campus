package com.smartdigimkt.p1298b4;

import android.content.Context;
import android.database.Cursor;
import com.anythink.core.common.p119f.C4592q;
import com.smartdigimkt.p1301c0.C17584a;
import com.smartdigimkt.p1301c0.C17585b;
import com.smartdigimkt.p1308d0.C17630c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1361l3.C18191b;
import com.smartdigimkt.p1377o1.C18392a;
import com.smartdigimkt.p1377o1.C18393b;
import com.smartdigimkt.p1377o1.C18395d;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1424v4.C19120m;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.sdk.api.format.IMyOfferAdManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.b4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17561b implements IMyOfferAdManager {

    /* JADX INFO: renamed from: a */
    public static volatile C17561b f65168a;

    @Override // com.smartdigimkt.sdk.api.format.IMyOfferAdManager
    public final boolean checkOffersOutOfCap(Context context, String str) {
        List<C18190a> list;
        if (context != null) {
            C19229g.m78213f().m78215a(context.getApplicationContext());
        }
        C18395d c18395dM77391a = C18395d.m77391a(context);
        c18395dM77391a.getClass();
        C19185e c19185eM78071a = C19120m.m78070a().m78071a(str);
        if (c19185eM78071a == null || (list = c19185eM78071a.f70701D) == null || list.size() <= 0) {
            return false;
        }
        for (C18190a c18190a : list) {
            C17630c c17630cM77392a = c18395dM77391a.m77392a(c18190a);
            int i = c18190a.f67599o0;
            if (i == -1 || c17630cM77392a.f65386d < i) {
                return false;
            }
        }
        return true;
    }

    @Override // com.smartdigimkt.sdk.api.format.IMyOfferAdManager
    public final String getDefaultOfferId(Context context, String str) {
        if (context != null) {
            C19229g.m78213f().m78215a(context.getApplicationContext());
        }
        C18393b c18393bM77388a = C18393b.m77388a(context);
        c18393bM77388a.getClass();
        C19185e c19185eM78071a = C19120m.m78070a().m78071a(str);
        if (c19185eM78071a == null) {
            return "";
        }
        List list = c19185eM78071a.f70701D;
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() == 0) {
            return "";
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            C18190a c18190a = (C18190a) list.get(size);
            C19050b0 c19050b0M77962a = C19050b0.m77962a();
            int i = c19185eM78071a.f70714m;
            C18191b c18191b = c19185eM78071a.f70702E;
            c19050b0M77962a.getClass();
            if (AbstractC19283s.m78385a(c18190a, i, c18191b)) {
                arrayList.add(C18395d.m77391a(c18393bM77388a.f68082a).m77392a(c18190a));
            } else {
                list.remove(size);
            }
        }
        if (arrayList.size() == 0) {
            return "";
        }
        Collections.sort(arrayList, new C18392a());
        return ((C17630c) arrayList.get(0)).f65383a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4 A[Catch: all -> 0x00ca, DONT_GENERATE, PHI: r0
  0x00e4: PHI (r0v9 android.database.Cursor) = 
  (r0v6 android.database.Cursor)
  (r0v7 android.database.Cursor)
  (r0v8 android.database.Cursor)
  (r0v12 android.database.Cursor)
 binds: [B:27:0x00d0, B:31:0x00d7, B:38:0x00e2, B:24:0x00cc] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:19:0x00c4, B:39:0x00e4, B:35:0x00dd, B:36:0x00e0, B:30:0x00d4), top: B:57:0x0034, inners: #2 }] */
    @Override // com.smartdigimkt.sdk.api.format.IMyOfferAdManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getOutOfCapOfferIds(Context context) {
        ArrayList arrayList;
        Cursor cursorQuery;
        if (context != null) {
            C19229g.m78213f().m78215a(context.getApplicationContext());
        }
        C18395d c18395dM77391a = C18395d.m77391a(context);
        c18395dM77391a.getClass();
        String str = c18395dM77391a.f68087b.format(new Date(System.currentTimeMillis()));
        Context context2 = c18395dM77391a.f68086a;
        if (C17584a.f65238b == null) {
            C17584a.f65238b = new C17584a(context2);
        }
        C17584a c17584a = C17584a.f65238b;
        synchronized (c17584a) {
            arrayList = null;
            try {
                cursorQuery = C17585b.m76561a(c17584a.f65239a).getReadableDatabase().query("my_offer_cap_pacing", null, "offer_cap <= show_num AND record_date = ? AND offer_cap  >= ?", new String[]{str, "0"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            ArrayList arrayList2 = new ArrayList();
                            while (cursorQuery.moveToNext()) {
                                C17630c c17630c = new C17630c();
                                c17630c.f65383a = cursorQuery.getString(cursorQuery.getColumnIndex("offer_id"));
                                c17630c.f65386d = cursorQuery.getInt(cursorQuery.getColumnIndex("show_num"));
                                c17630c.f65387e = cursorQuery.getLong(cursorQuery.getColumnIndex(C4592q.a.f12179i));
                                c17630c.f65388f = cursorQuery.getString(cursorQuery.getColumnIndex("record_date"));
                                c17630c.f65384b = cursorQuery.getInt(cursorQuery.getColumnIndex("offer_cap"));
                                c17630c.f65385c = cursorQuery.getLong(cursorQuery.getColumnIndex("offer_pacing"));
                                arrayList2.add(c17630c);
                            }
                            cursorQuery.close();
                            cursorQuery.close();
                            arrayList = arrayList2;
                        }
                    } catch (Exception unused) {
                    } catch (OutOfMemoryError unused2) {
                        try {
                            System.gc();
                            if (cursorQuery != null) {
                            }
                        } finally {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    } catch (Throwable unused3) {
                        if (cursorQuery != null) {
                        }
                    }
                }
            } catch (Exception unused4) {
                cursorQuery = null;
            } catch (OutOfMemoryError unused5) {
                cursorQuery = null;
            } catch (Throwable unused6) {
                cursorQuery = null;
            }
            if (cursorQuery != null) {
            }
        }
        JSONArray jSONArray = new JSONArray();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C17630c) it.next()).f65383a);
            }
        }
        return jSONArray.toString();
    }

    @Override // com.smartdigimkt.sdk.api.format.IMyOfferAdManager
    public final void preloadTopOnOffer(Context context, String str, JSONObject jSONObject) {
        List list;
        C18191b c18191b;
        if (context != null) {
            C19229g.m78213f().m78215a(context.getApplicationContext());
        }
        C18393b.m77388a(context).getClass();
        C19185e c19185eM78071a = C19120m.m78070a().m78071a(str);
        if (c19185eM78071a == null && jSONObject != null) {
            c19185eM78071a = C19185e.m78144b(str, jSONObject);
            C19120m.m78070a().m78073a(str, c19185eM78071a, null);
        }
        if (c19185eM78071a == null || (list = c19185eM78071a.f70701D) == null || (c18191b = c19185eM78071a.f70702E) == null) {
            return;
        }
        C19050b0.m77962a().getClass();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C18016a c18016a = new C18016a();
            c18016a.f66605r = c18191b;
            C19229g.m78213f().getClass();
            c18016a.f66599l = -1;
            C19050b0.m77964a(str, true, (AbstractC18074c) list.get(i), c18016a, null);
        }
    }
}
