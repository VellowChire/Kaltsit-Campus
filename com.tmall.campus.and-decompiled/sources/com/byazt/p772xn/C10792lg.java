package com.byazt.p772xn;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.widget.ImageView;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ExecutorService;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.lg */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, 68})
public class C10792lg implements InterfaceC10787h, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10787h f49271a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49272vf;

    public C10792lg(InterfaceC10787h interfaceC10787h) {
        this.f49271a = interfaceC10787h;
    }

    public C10792lg(Function function) {
        this.f49272vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                Object c10799pw = sparseArray.get(1);
                Object obj2 = sparseArray.get(2);
                if (c10799pw != null) {
                    c10799pw = new C10799pw((Function) c10799pw);
                }
                InterfaceC10791l interfaceC10791lMo35635to = this.f49271a.mo35635to((InterfaceC10782e) c10799pw, ((Integer) obj2).intValue());
                return interfaceC10791lMo35635to != null ? new C10790ju(interfaceC10791lMo35635to) : interfaceC10791lMo35635to;
            case 2:
                Object c10799pw2 = sparseArray.get(1);
                if (c10799pw2 != null) {
                    c10799pw2 = new C10799pw((Function) c10799pw2);
                }
                InterfaceC10791l interfaceC10791lMo35634to = this.f49271a.mo35634to((InterfaceC10782e) c10799pw2);
                return interfaceC10791lMo35634to != null ? new C10790ju(interfaceC10791lMo35634to) : interfaceC10791lMo35634to;
            case 3:
                InterfaceC10791l interfaceC10791lMo35633to = this.f49271a.mo35633to((ImageView) sparseArray.get(1));
                return interfaceC10791lMo35633to != null ? new C10790ju(interfaceC10791lMo35633to) : interfaceC10791lMo35633to;
            case 4:
                return this.f49271a.from((String) sparseArray.get(1));
            case 5:
                return this.f49271a.key((String) sparseArray.get(1));
            case 6:
                Object c10803t = sparseArray.get(1);
                if (c10803t != null) {
                    c10803t = new C10803t((Function) c10803t);
                }
                return this.f49271a.cache((InterfaceC10777a) c10803t);
            case 7:
                return this.f49271a.cacheDir((String) sparseArray.get(1));
            case 8:
                return this.f49271a.scaleType((ImageView.ScaleType) sparseArray.get(1));
            case 9:
                return this.f49271a.config((Bitmap.Config) sparseArray.get(1));
            case 10:
                return this.f49271a.width(((Integer) sparseArray.get(1)).intValue());
            case 11:
                return this.f49271a.height(((Integer) sparseArray.get(1)).intValue());
            case 12:
                return this.f49271a.type(((Integer) sparseArray.get(1)).intValue());
            case 13:
                Object c10809xj = sparseArray.get(1);
                if (c10809xj != null) {
                    c10809xj = new C10809xj((Function) c10809xj);
                }
                return this.f49271a.track((InterfaceC10802s) c10809xj);
            case 14:
                return this.f49271a.headers(((Boolean) sparseArray.get(1)).booleanValue());
            case 15:
                return this.f49271a.requestTime(((Boolean) sparseArray.get(1)).booleanValue());
            case 16:
                return this.f49271a.runIn((ExecutorService) sparseArray.get(1));
            case 17:
                Object c10812z = sparseArray.get(1);
                if (c10812z != null) {
                    c10812z = new C10812z((Function) c10812z);
                }
                return this.f49271a.converter((InterfaceC10784fo) c10812z);
            case 18:
                return this.f49271a.maxWidth(((Integer) sparseArray.get(1)).intValue());
            case 19:
                return this.f49271a.maxHeight(((Integer) sparseArray.get(1)).intValue());
            case 20:
                return this.f49271a.sync(((Boolean) sparseArray.get(1)).booleanValue());
            case 21:
                Object c10796ot = sparseArray.get(1);
                if (c10796ot != null) {
                    c10796ot = new C10796ot((Function) c10796ot);
                }
                return this.f49271a.loadSetp((InterfaceC10778c) c10796ot);
            case 22:
                return this.f49271a.isLocalRes(((Boolean) sparseArray.get(1)).booleanValue());
            default:
                return null;
        }
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h cache(InterfaceC10777a interfaceC10777a) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        if (interfaceC10777a != null) {
            interfaceC10777a = new C10803t(interfaceC10777a);
        }
        sparseArray.put(1, interfaceC10777a);
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h cacheDir(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        sparseArray.put(1, str);
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h config(Bitmap.Config config) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        sparseArray.put(1, config);
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h converter(InterfaceC10784fo interfaceC10784fo) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        if (interfaceC10784fo != null) {
            interfaceC10784fo = new C10812z(interfaceC10784fo);
        }
        sparseArray.put(1, interfaceC10784fo);
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h from(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, str);
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h headers(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        sparseArray.put(1, Boolean.valueOf(z));
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h height(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, Integer.valueOf(i));
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h isLocalRes(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        sparseArray.put(1, Boolean.valueOf(z));
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h key(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, str);
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h loadSetp(InterfaceC10778c interfaceC10778c) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        if (interfaceC10778c != null) {
            interfaceC10778c = new C10796ot(interfaceC10778c);
        }
        sparseArray.put(1, interfaceC10778c);
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h maxHeight(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        sparseArray.put(1, Integer.valueOf(i));
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h maxWidth(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        sparseArray.put(1, Integer.valueOf(i));
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h requestTime(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        sparseArray.put(1, Boolean.valueOf(z));
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h runIn(ExecutorService executorService) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        sparseArray.put(1, executorService);
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h scaleType(ImageView.ScaleType scaleType) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        sparseArray.put(1, scaleType);
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h sync(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        sparseArray.put(1, Boolean.valueOf(z));
        this.f49272vf.apply(sparseArray);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // com.byazt.p772xn.InterfaceC10787h
    /* JADX INFO: renamed from: to */
    public InterfaceC10791l mo35633to(ImageView imageView) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, imageView);
        ?? Apply = this.f49272vf.apply(sparseArray);
        ?? c10790ju = Apply;
        if (Apply != 0) {
            c10790ju = new C10790ju((Function) Apply);
        }
        return (InterfaceC10791l) c10790ju;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // com.byazt.p772xn.InterfaceC10787h
    /* JADX INFO: renamed from: to */
    public InterfaceC10791l mo35634to(InterfaceC10782e interfaceC10782e) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        if (interfaceC10782e != null) {
            interfaceC10782e = new C10799pw(interfaceC10782e);
        }
        sparseArray.put(1, interfaceC10782e);
        ?? Apply = this.f49272vf.apply(sparseArray);
        ?? c10790ju = Apply;
        if (Apply != 0) {
            c10790ju = new C10790ju((Function) Apply);
        }
        return (InterfaceC10791l) c10790ju;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // com.byazt.p772xn.InterfaceC10787h
    /* JADX INFO: renamed from: to */
    public InterfaceC10791l mo35635to(InterfaceC10782e interfaceC10782e, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (interfaceC10782e != null) {
            interfaceC10782e = new C10799pw(interfaceC10782e);
        }
        sparseArray.put(1, interfaceC10782e);
        sparseArray.put(2, Integer.valueOf(i));
        ?? Apply = this.f49272vf.apply(sparseArray);
        ?? c10790ju = Apply;
        if (Apply != 0) {
            c10790ju = new C10790ju((Function) Apply);
        }
        return (InterfaceC10791l) c10790ju;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h track(InterfaceC10802s interfaceC10802s) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        if (interfaceC10802s != null) {
            interfaceC10802s = new C10809xj(interfaceC10802s);
        }
        sparseArray.put(1, interfaceC10802s);
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h type(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        sparseArray.put(1, Integer.valueOf(i));
        this.f49272vf.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.p772xn.InterfaceC10787h
    public InterfaceC10787h width(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        sparseArray.put(1, Integer.valueOf(i));
        this.f49272vf.apply(sparseArray);
        return this;
    }
}
