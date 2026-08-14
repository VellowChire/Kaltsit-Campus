package com.byazt.p433if;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.byazt.p320dd.C7490y;
import com.byazt.p361fa.C7739dt;
import com.byazt.p401gx.C8085g;
import com.byazt.p401gx.C8090w;
import com.byazt.p626rg.C9749dt;
import com.byazt.p626rg.C9751mj;
import com.byazt.p626rg.C9752t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.if.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 80})
public class C8317w {

    /* JADX INFO: renamed from: c */
    public vf f36653c;

    /* JADX INFO: renamed from: dt */
    public Map<String, C8304g> f36655dt;

    /* JADX INFO: renamed from: fo */
    public Rect f36656fo;

    /* JADX INFO: renamed from: g */
    public List<C7490y> f36657g;

    /* JADX INFO: renamed from: h */
    public boolean f36658h;

    /* JADX INFO: renamed from: i */
    public Map<String, C9752t> f36659i;

    /* JADX INFO: renamed from: jq */
    public a f36660jq;

    /* JADX INFO: renamed from: ju */
    public float f36661ju;

    /* JADX INFO: renamed from: l */
    public float f36662l;

    /* JADX INFO: renamed from: mj */
    public SparseArray<C9749dt> f36664mj;

    /* JADX INFO: renamed from: qa */
    public dt f36665qa;

    /* JADX INFO: renamed from: t */
    public Map<String, List<C7490y>> f36666t;

    /* JADX INFO: renamed from: tn */
    public t f36667tn;

    /* JADX INFO: renamed from: w */
    public List<C9751mj> f36669w;

    /* JADX INFO: renamed from: y */
    public LongSparseArray<C7490y> f36670y;

    /* JADX INFO: renamed from: z */
    public float f36671z;

    /* JADX INFO: renamed from: vf */
    public final C8307jq f36668vf = new C8307jq();

    /* JADX INFO: renamed from: a */
    public final HashSet<String> f36652a = new HashSet<>();

    /* JADX INFO: renamed from: lg */
    public int f36663lg = 0;

    /* JADX INFO: renamed from: cz */
    public String f36654cz = "";

    /* JADX INFO: renamed from: com.byazt.if.w$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 307, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM})
    public static class a {

        /* JADX INFO: renamed from: a */
        public Map<String, Object> f36672a;

        /* JADX INFO: renamed from: dt */
        public int f36673dt;

        /* JADX INFO: renamed from: i */
        public int f36674i;

        /* JADX INFO: renamed from: mj */
        public JSONArray f36675mj;

        /* JADX INFO: renamed from: t */
        public Map<String, Object> f36676t;

        /* JADX INFO: renamed from: vf */
        public int f36677vf;

        /* JADX INFO: renamed from: w */
        public String f36678w;

        /* JADX INFO: renamed from: y */
        public C7739dt f36679y;
    }

    /* JADX INFO: renamed from: com.byazt.if.w$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 307, 798})
    public static class dt {

        /* JADX INFO: renamed from: a */
        public String f36680a;

        /* JADX INFO: renamed from: dt */
        public String f36681dt;

        /* JADX INFO: renamed from: fo */
        public int f36682fo;

        /* JADX INFO: renamed from: g */
        public JSONArray f36683g;

        /* JADX INFO: renamed from: i */
        public int[] f36684i;

        /* JADX INFO: renamed from: ju */
        public int f36685ju;

        /* JADX INFO: renamed from: l */
        public String[] f36686l;

        /* JADX INFO: renamed from: mj */
        public JSONArray f36687mj;

        /* JADX INFO: renamed from: t */
        public String f36688t;

        /* JADX INFO: renamed from: vf */
        public int f36689vf;

        /* JADX INFO: renamed from: w */
        public String f36690w;

        /* JADX INFO: renamed from: y */
        public String f36691y;

        /* JADX INFO: renamed from: z */
        public int f36692z;
    }

    /* JADX INFO: renamed from: com.byazt.if.w$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 307, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_FIND_UNNECESSARY_STREAM})
    public static class t {

        /* JADX INFO: renamed from: a */
        public int[][] f36693a;

        /* JADX INFO: renamed from: dt */
        public int f36694dt = 10;

        /* JADX INFO: renamed from: i */
        public String f36695i;

        /* JADX INFO: renamed from: t */
        public JSONArray f36696t;

        /* JADX INFO: renamed from: vf */
        public String f36697vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m38070vf(Rect rect, float f, float f2, float f3, List<C7490y> list, LongSparseArray<C7490y> longSparseArray, Map<String, List<C7490y>> map, Map<String, C8304g> map2, SparseArray<C9749dt> sparseArray, Map<String, C9752t> map3, List<C9751mj> list2, dt dtVar, String str, a aVar, t tVar, vf vfVar) {
        this.f36656fo = rect;
        this.f36671z = f;
        this.f36662l = f2;
        this.f36661ju = f3;
        this.f36657g = list;
        this.f36670y = longSparseArray;
        this.f36666t = map;
        this.f36655dt = map2;
        this.f36664mj = sparseArray;
        this.f36659i = map3;
        this.f36669w = list2;
        this.f36665qa = dtVar;
        this.f36654cz = str;
        this.f36660jq = aVar;
        this.f36667tn = tVar;
        this.f36653c = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m38071vf(String str) {
        C8090w.m36330a(str);
        this.f36652a.add(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m38072vf(boolean z) {
        this.f36658h = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m38069vf(int i) {
        this.f36663lg += i;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m38073vf() {
        return this.f36658h;
    }

    /* JADX INFO: renamed from: a */
    public int m38050a() {
        return this.f36663lg;
    }

    /* JADX INFO: renamed from: a */
    public void m38052a(boolean z) {
        this.f36668vf.m37981vf(z);
    }

    /* JADX INFO: renamed from: t */
    public C8307jq m38065t() {
        return this.f36668vf;
    }

    /* JADX INFO: renamed from: vf */
    public C7490y m38068vf(long j) {
        return this.f36670y.get(j);
    }

    /* JADX INFO: renamed from: dt */
    public Rect m38054dt() {
        return this.f36656fo;
    }

    /* JADX INFO: renamed from: i */
    public float m38058i() {
        return (long) ((m38059jq() / this.f36661ju) * 1000.0f);
    }

    /* JADX INFO: renamed from: w */
    public float m38074w() {
        return this.f36671z;
    }

    /* JADX INFO: renamed from: mj */
    public float m38063mj() {
        return this.f36662l;
    }

    /* JADX INFO: renamed from: vf */
    public float m38067vf(float f) {
        return C8085g.m36286vf(this.f36671z, this.f36662l, f);
    }

    /* JADX INFO: renamed from: y */
    public dt m38075y() {
        return this.f36665qa;
    }

    /* JADX INFO: renamed from: g */
    public String m38056g() {
        return this.f36654cz;
    }

    /* JADX INFO: renamed from: fo */
    public vf m38055fo() {
        return this.f36653c;
    }

    /* JADX INFO: renamed from: z */
    public t m38076z() {
        return this.f36667tn;
    }

    /* JADX INFO: renamed from: l */
    public a m38061l() {
        return this.f36660jq;
    }

    /* JADX INFO: renamed from: ju */
    public float m38060ju() {
        return this.f36661ju;
    }

    /* JADX INFO: renamed from: h */
    public List<C7490y> m38057h() {
        return this.f36657g;
    }

    /* JADX INFO: renamed from: a */
    public List<C7490y> m38051a(String str) {
        return this.f36666t.get(str);
    }

    /* JADX INFO: renamed from: lg */
    public SparseArray<C9749dt> m38062lg() {
        return this.f36664mj;
    }

    /* JADX INFO: renamed from: qa */
    public Map<String, C9752t> m38064qa() {
        return this.f36659i;
    }

    /* JADX INFO: renamed from: t */
    public C9751mj m38066t(String str) {
        int size = this.f36669w.size();
        for (int i = 0; i < size; i++) {
            C9751mj c9751mj = this.f36669w.get(i);
            if (c9751mj.m46987vf(str)) {
                return c9751mj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: cz */
    public Map<String, C8304g> m38053cz() {
        return this.f36655dt;
    }

    /* JADX INFO: renamed from: jq */
    public float m38059jq() {
        return this.f36662l - this.f36671z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<C7490y> it = this.f36657g.iterator();
        while (it.hasNext()) {
            sb.append(it.next().m32034vf("\t"));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: com.byazt.if.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 307, 480})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f36698a;

        /* JADX INFO: renamed from: dt */
        public String f36699dt;

        /* JADX INFO: renamed from: t */
        public String f36702t;

        /* JADX INFO: renamed from: vf */
        public String f36703vf;

        /* JADX INFO: renamed from: i */
        public float f36700i = -1.0f;

        /* JADX INFO: renamed from: w */
        public float f36704w = -1.0f;

        /* JADX INFO: renamed from: mj */
        public float f36701mj = -1.0f;

        /* JADX INFO: renamed from: y */
        public float f36705y = -1.0f;

        public String toString() {
            return "area[" + this.f36703vf + SymbolExpUtil.SYMBOL_COMMA + this.f36698a + SymbolExpUtil.SYMBOL_COMMA + this.f36702t + SymbolExpUtil.SYMBOL_COMMA + this.f36699dt + "]->[" + this.f36700i + SymbolExpUtil.SYMBOL_COMMA + this.f36704w + SymbolExpUtil.SYMBOL_COMMA + this.f36701mj + SymbolExpUtil.SYMBOL_COMMA + this.f36705y + "]";
        }
    }
}
