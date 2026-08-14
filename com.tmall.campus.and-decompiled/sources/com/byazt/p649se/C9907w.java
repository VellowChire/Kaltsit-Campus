package com.byazt.p649se;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p801yy.C11025t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.se.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 80})
public class C9907w implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> f44668vf;

    public C9907w(Function<SparseArray<Object>, Object> function) {
        Function<SparseArray<Object>, Object> function2 = C7715vf.f32906a;
        this.f44668vf = function2;
        this.f44668vf = function == null ? function2 : function;
    }

    public String getId() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241103);
        sparseArray.put(-99999985, String.class);
        return (String) this.f44668vf.apply(sparseArray);
    }

    public String getName() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241104);
        sparseArray.put(-99999985, String.class);
        return (String) this.f44668vf.apply(sparseArray);
    }

    public boolean getIsSelected() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241105);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.f44668vf.apply(sparseArray)).booleanValue();
    }

    public List<C9907w> getOptions() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241108);
        sparseArray.put(-99999985, List.class);
        List arrayList = (List) this.f44668vf.apply(sparseArray);
        if (arrayList == null) {
            arrayList = new ArrayList(0);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C9907w(C11025t.m53818vf(it.next())));
        }
        return arrayList2;
    }

    public boolean isValid() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241107);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.f44668vf.apply(sparseArray)).booleanValue();
    }

    public boolean hasSecondOptions() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241106);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.f44668vf.apply(sparseArray)).booleanValue();
    }

    public void addOption(C9907w c9907w) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, c9907w);
        sparseArray.put(-99999987, 241101);
        sparseArray.put(-99999985, Void.class);
        this.f44668vf.apply(sparseArray);
    }

    public void setIsSelected(boolean z) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, Boolean.valueOf(z));
        sparseArray.put(-99999987, 241102);
        sparseArray.put(-99999985, Void.class);
        this.f44668vf.apply(sparseArray);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        if (iIntValue != -99999986) {
            switch (iIntValue) {
                case 241101:
                    addOption(new C9907w((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 241102:
                    setIsSelected(pluginValueSetM33673a.booleanValue(0));
                    return null;
                case 241103:
                    return getId();
                case 241104:
                    return getName();
                case 241105:
                    return Boolean.class.cast(Boolean.valueOf(getIsSelected()));
                case 241106:
                    return Boolean.class.cast(Boolean.valueOf(hasSecondOptions()));
                case 241107:
                    return Boolean.class.cast(Boolean.valueOf(isValid()));
                case 241108:
                    return getOptions();
                default:
                    return null;
            }
        }
        return new SparseArray();
    }
}
