package com.kwad.components.core.p974c;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.c.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C13582i implements InterfaceC13583j, Comparable<C13582i> {

    /* JADX INFO: renamed from: PC */
    private final String f58566PC;

    /* JADX INFO: renamed from: PD */
    private final String f58567PD;

    /* JADX INFO: renamed from: PE */
    private final String f58568PE;

    /* JADX INFO: renamed from: PF */
    private final long f58569PF;

    /* JADX INFO: renamed from: Ps */
    private final String f58570Ps;
    private final long createTime;
    private final int ecpm;

    private C13582i(String str, String str2, String str3, int i, String str4, long j, long j2) {
        this.f58566PC = str;
        this.f58570Ps = str2;
        this.f58567PD = str3;
        this.ecpm = i;
        this.f58568PE = str4;
        this.createTime = j;
        this.f58569PF = j2;
    }

    /* JADX INFO: renamed from: a */
    public static List<C13582i> m63036a(C13578e c13578e, AdResultData adResultData) {
        List<AdTemplate> proceedTemplateList = adResultData.getProceedTemplateList();
        int size = proceedTemplateList.size();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM63021oS = (jCurrentTimeMillis / 1000) + c13578e.m63021oS();
        ArrayList arrayList = new ArrayList();
        SceneImpl defaultAdScene = adResultData.getDefaultAdScene();
        Iterator<AdTemplate> it = proceedTemplateList.iterator();
        while (it.hasNext()) {
            AdTemplate next = it.next();
            arrayList.add(new C13582i(String.valueOf(C15136e.m69178eY(next)), String.valueOf(adResultData.getPosId()), new AdResultData(adResultData, defaultAdScene, Collections.singletonList(next)).getResponseJson(), C15136e.m69182fc(next), adResultData.getDefaultAdScene().toJson().toString(), jCurrentTimeMillis + ((long) size), jM63021oS));
            size--;
            it = it;
            defaultAdScene = defaultAdScene;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static List<C13582i> m63035a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            try {
                arrayList.add(m63037c(cursor));
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        return arrayList;
    }

    @SuppressLint({"Range"})
    /* JADX INFO: renamed from: c */
    private static synchronized C13582i m63037c(@NonNull Cursor cursor) {
        return new C13582i(cursor.getString(cursor.getColumnIndex("creativeId")), cursor.getString(cursor.getColumnIndex("posId")), cursor.getString(cursor.getColumnIndex("adJson")), cursor.getInt(cursor.getColumnIndex("ecpm")), cursor.getString(cursor.getColumnIndex("adSenseJson")), cursor.getLong(cursor.getColumnIndex("createTime")), cursor.getLong(cursor.getColumnIndex(AdvertCacheDBModel.COLUMN_EXPIRE_TIME)));
    }

    /* JADX INFO: renamed from: k */
    public static AdResultData m63040k(List<C13582i> list) {
        ArrayList arrayList = new ArrayList();
        AdResultData adResultDataM63038c = null;
        if (list == null || list.size() == 0) {
            return null;
        }
        Iterator<C13582i> it = list.iterator();
        SceneImpl defaultAdScene = null;
        while (it.hasNext()) {
            adResultDataM63038c = m63038c(it.next());
            if (adResultDataM63038c != null) {
                if (defaultAdScene == null) {
                    defaultAdScene = adResultDataM63038c.getDefaultAdScene();
                }
                arrayList.addAll(adResultDataM63038c.getProceedTemplateList());
            }
        }
        AdResultData adResultData = new AdResultData(adResultDataM63038c, defaultAdScene, arrayList);
        adResultData.setAdSource("cache");
        return adResultData;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    private static AdResultData m63038c(C13582i c13582i) {
        if (c13582i == null) {
            return null;
        }
        if (c13582i.m63041oX() == null || c13582i.m63044pb() == null) {
            C14994c.m68256w("CachedAd", "createAdResultData cachedAd data illegal");
            return null;
        }
        try {
            String strM63044pb = c13582i.m63044pb();
            SceneImpl sceneImpl = new SceneImpl();
            sceneImpl.parseJson(new JSONObject(strM63044pb));
            AdResultData adResultDataCreateFromResponseJson = AdResultData.createFromResponseJson(c13582i.m63041oX(), sceneImpl);
            Iterator<AdTemplate> it = adResultDataCreateFromResponseJson.getProceedTemplateList().iterator();
            while (it.hasNext()) {
                it.next().fromCache = true;
            }
            return adResultDataCreateFromResponseJson;
        } catch (JSONException e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: oP */
    public final String m63045oP() {
        return this.f58570Ps;
    }

    /* JADX INFO: renamed from: oX */
    private String m63041oX() {
        return this.f58567PD;
    }

    /* JADX INFO: renamed from: oY */
    private int m63042oY() {
        return this.ecpm;
    }

    /* JADX INFO: renamed from: oZ */
    private long m63043oZ() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: pa */
    public final long m63046pa() {
        return this.f58569PF;
    }

    /* JADX INFO: renamed from: pb */
    private String m63044pb() {
        return this.f58568PE;
    }

    /* JADX INFO: renamed from: pc */
    public final String m63047pc() {
        return this.f58566PC;
    }

    @Override // com.kwad.components.core.p974c.InterfaceC13583j
    /* JADX INFO: renamed from: oT */
    public final ContentValues mo63022oT() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("creativeId", this.f58566PC);
        contentValues.put("posId", this.f58570Ps);
        contentValues.put("adJson", this.f58567PD);
        contentValues.put("ecpm", Integer.valueOf(this.ecpm));
        contentValues.put("adSenseJson", this.f58568PE);
        contentValues.put("createTime", Long.valueOf(this.createTime));
        contentValues.put(AdvertCacheDBModel.COLUMN_EXPIRE_TIME, Long.valueOf(this.f58569PF));
        contentValues.put("playAgainJson", (String) null);
        return contentValues;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(C13582i c13582i) {
        if (c13582i.m63042oY() == m63042oY()) {
            return (int) (c13582i.m63043oZ() - m63043oZ());
        }
        return c13582i.m63042oY() - m63042oY();
    }
}
