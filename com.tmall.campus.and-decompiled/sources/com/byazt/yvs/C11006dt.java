package com.byazt.yvs;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yvs.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, 71})
public class C11006dt implements Comparable<C11006dt> {

    /* JADX INFO: renamed from: a */
    public final String f50407a;

    /* JADX INFO: renamed from: h */
    public long f50411h;

    /* JADX INFO: renamed from: i */
    public int f50412i;

    /* JADX INFO: renamed from: mj */
    public int f50415mj;

    /* JADX INFO: renamed from: t */
    public int f50416t;

    /* JADX INFO: renamed from: vf */
    public final ArrayList<Long> f50417vf = new ArrayList<>();

    /* JADX INFO: renamed from: dt */
    public final ArrayList<Long> f50408dt = new ArrayList<>();

    /* JADX INFO: renamed from: w */
    public final ArrayList<Long> f50418w = new ArrayList<>();

    /* JADX INFO: renamed from: y */
    public final ArrayList<Long> f50419y = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public final HashMap<String, C11007i> f50410g = new HashMap<>();

    /* JADX INFO: renamed from: fo */
    public int f50409fo = 0;

    /* JADX INFO: renamed from: z */
    public int f50420z = 0;

    /* JADX INFO: renamed from: l */
    public final HashMap<String, C11007i> f50414l = new HashMap<>();

    /* JADX INFO: renamed from: ju */
    public int f50413ju = 0;

    public C11006dt(String str) {
        this.f50407a = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m53733vf(@NonNull String str, @Nullable String str2) {
        C11007i c11007i;
        C11007i c11007i2;
        C11007i c11007i3;
        C11007i c11007i4;
        C11007i c11007i5;
        C11007i c11007i6;
        str.hashCode();
        switch (str) {
            case "landingContinue":
                if (!TextUtils.isEmpty(str2) && (c11007i = this.f50414l.get(str2)) != null) {
                    c11007i.m53735dt(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingPause":
                if (!TextUtils.isEmpty(str2) && (c11007i2 = this.f50414l.get(str2)) != null) {
                    c11007i2.m53736t(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingStart":
                if (!TextUtils.isEmpty(str2)) {
                    C11007i c11007i7 = this.f50414l.get(str2);
                    if (c11007i7 == null) {
                        c11007i7 = new C11007i();
                        this.f50414l.put(str2, c11007i7);
                    }
                    c11007i7.m53739vf(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_over":
            case "feed_break":
                if (!TextUtils.isEmpty(str2) && (c11007i3 = this.f50410g.get(str2)) != null && c11007i3.m53737vf() != C11007i.f50423i) {
                    c11007i3.m53734a(SystemClock.elapsedRealtime());
                    if (C9390c.m44357a().m52297ir()) {
                        this.f50409fo = (int) (((long) this.f50409fo) + c11007i3.m53738vf(this.f50411h, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case "show":
                this.f50417vf.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (C9390c.m44357a().m52297ir()) {
                    this.f50416t++;
                    break;
                }
                break;
            case "click":
                this.f50408dt.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (C9390c.m44357a().m52297ir()) {
                    this.f50412i++;
                    break;
                }
                break;
            case "feed_continue":
                if (!TextUtils.isEmpty(str2) && (c11007i4 = this.f50410g.get(str2)) != null) {
                    c11007i4.m53735dt(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_pause":
                if (!TextUtils.isEmpty(str2) && (c11007i5 = this.f50410g.get(str2)) != null) {
                    c11007i5.m53736t(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingFinish":
                if (!TextUtils.isEmpty(str2) && (c11007i6 = this.f50414l.get(str2)) != null && c11007i6.m53737vf() != C11007i.f50423i) {
                    c11007i6.m53734a(SystemClock.elapsedRealtime());
                    if (C9390c.m44357a().m52297ir()) {
                        this.f50413ju = (int) (((long) this.f50413ju) + c11007i6.m53738vf(this.f50411h, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case "videoPercent30":
                if (C9390c.m44357a().m52297ir()) {
                    this.f50420z++;
                    break;
                }
                break;
            case "dislike":
                this.f50419y.add(Long.valueOf(SystemClock.elapsedRealtime()));
                break;
            case "play_start":
                this.f50418w.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (C9390c.m44357a().m52297ir()) {
                    this.f50415mj++;
                }
                if (!TextUtils.isEmpty(str2)) {
                    C11007i c11007i8 = this.f50410g.get(str2);
                    if (c11007i8 == null) {
                        c11007i8 = new C11007i();
                        this.f50410g.put(str2, c11007i8);
                    }
                    c11007i8.m53739vf(SystemClock.elapsedRealtime());
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    public JSONArray m53732vf() {
        JSONArray jSONArray = new JSONArray();
        try {
            m53729vf(jSONArray);
            m53727a(jSONArray);
        } catch (Throwable th) {
            C8826qa.m41126t(th.getMessage());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    private void m53728vf(String str, JSONArray jSONArray, ArrayList<Long> arrayList, List<Integer> list, long j) throws JSONException {
        int size = arrayList.size() - 1;
        Iterator<Integer> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            long j2 = j - (((long) iIntValue) * 60000);
            while (size >= 0 && arrayList.get(size).longValue() >= j2) {
                i++;
                size--;
            }
            if (i != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("t", str + iIntValue);
                jSONObject.put("v", i);
                jSONArray.put(jSONObject);
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m53729vf(@NonNull JSONArray jSONArray) throws JSONException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m53728vf("show_", jSONArray, this.f50417vf, C9390c.m44357a().m52357qb(), jElapsedRealtime);
        m53728vf("click_", jSONArray, this.f50408dt, C9390c.m44357a().m52357qb(), jElapsedRealtime);
        m53728vf("play_", jSONArray, this.f50418w, C9390c.m44357a().m52357qb(), jElapsedRealtime);
        m53728vf("dis_", jSONArray, this.f50419y, C9390c.m44357a().m52357qb(), jElapsedRealtime);
        if (C9390c.m44357a().m52297ir() && this.f50416t != 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("t", "show_0");
            jSONObject.put("v", this.f50416t);
            jSONArray.put(jSONObject);
        }
        if (C9390c.m44357a().m52297ir() && this.f50412i != 0) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("t", "click_0");
            jSONObject2.put("v", this.f50412i);
            jSONArray.put(jSONObject2);
        }
        if (!C9390c.m44357a().m52297ir() || this.f50415mj == 0) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("t", "play_0");
        jSONObject3.put("v", this.f50415mj);
        jSONArray.put(jSONObject3);
    }

    /* JADX INFO: renamed from: a */
    private void m53727a(@NonNull JSONArray jSONArray) throws JSONException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        List<Integer> listM52357qb = C9390c.m44357a().m52357qb();
        long j = 60000;
        if (listM52357qb != null) {
            int i = 0;
            while (i < listM52357qb.size()) {
                int iIntValue = listM52357qb.get(i).intValue();
                long j2 = jElapsedRealtime - (((long) iIntValue) * j);
                Iterator<String> it = this.f50414l.keySet().iterator();
                long jM53738vf = 0;
                while (it.hasNext()) {
                    Iterator<String> it2 = it;
                    HashSet hashSet3 = hashSet2;
                    C11007i c11007i = this.f50414l.get(it.next());
                    if (c11007i != null) {
                        jM53738vf += c11007i.m53738vf(j2, jElapsedRealtime);
                    }
                    hashSet2 = hashSet3;
                    it = it2;
                }
                HashSet hashSet4 = hashSet2;
                if (jM53738vf != 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("t", "lpstay_".concat(String.valueOf(iIntValue)));
                    jSONObject.put("v", jM53738vf);
                    jSONArray.put(jSONObject);
                }
                i++;
                hashSet2 = hashSet4;
                j = 60000;
            }
        }
        HashSet hashSet5 = hashSet2;
        if (listM52357qb != null) {
            int i2 = 0;
            while (i2 < listM52357qb.size()) {
                int iIntValue2 = listM52357qb.get(i2).intValue();
                long j3 = jElapsedRealtime - (((long) iIntValue2) * 60000);
                Iterator<String> it3 = this.f50410g.keySet().iterator();
                long jM53738vf2 = 0;
                while (it3.hasNext()) {
                    List<Integer> list = listM52357qb;
                    C11007i c11007i2 = this.f50410g.get(it3.next());
                    if (c11007i2 != null) {
                        jM53738vf2 += c11007i2.m53738vf(j3, jElapsedRealtime);
                    }
                    listM52357qb = list;
                }
                List<Integer> list2 = listM52357qb;
                if (jM53738vf2 != 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("t", "vstay_".concat(String.valueOf(iIntValue2)));
                    jSONObject2.put("v", jM53738vf2);
                    jSONArray.put(jSONObject2);
                }
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    this.f50414l.remove((String) it4.next());
                }
                Iterator it5 = hashSet5.iterator();
                while (it5.hasNext()) {
                    this.f50410g.remove((String) it5.next());
                }
                i2++;
                listM52357qb = list2;
            }
        }
        if (C9390c.m44357a().m52297ir() && this.f50409fo != 0) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("t", "vstay_0");
            jSONObject3.put("v", this.f50409fo);
            jSONArray.put(jSONObject3);
        }
        if (C9390c.m44357a().m52297ir() && this.f50413ju != 0) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("t", "lpstay_0");
            jSONObject4.put("v", this.f50413ju);
            jSONArray.put(jSONObject4);
        }
        if (this.f50420z != 0) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("t", "v30p");
            jSONObject5.put("v", this.f50420z);
            jSONArray.put(jSONObject5);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53730a() {
        this.f50411h = SystemClock.elapsedRealtime();
        this.f50420z = 0;
        this.f50412i = 0;
        this.f50416t = 0;
        this.f50413ju = 0;
        this.f50409fo = 0;
        this.f50415mj = 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(C11006dt c11006dt) {
        return c11006dt.f50416t - this.f50416t;
    }
}
