package com.byazt.aka;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.hel.C8116dt;
import com.byazt.p420hs.C8157vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p562oh.C9291t;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p575oy.C9421yz;
import com.byazt.p668sz.C10076a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.dinamicx.DXError;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.aka.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7007y extends AbstractC7729dt {

    /* JADX INFO: renamed from: a */
    public C7000g f28480a;

    /* JADX INFO: renamed from: vf */
    public final C9421yz f28481vf;

    public C7007y(C9421yz c9421yz) {
        this.f28481vf = c9421yz;
    }

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        Object objApply;
        if (i == -99999986) {
            C9421yz c9421yz = this.f28481vf;
            if (c9421yz != null) {
                return (T) c9421yz.values();
            }
        } else if (i == 6) {
            Bundle bundle = pluginValueSet != null ? (Bundle) pluginValueSet.objectValue(10, Bundle.class) : null;
            Class cls2 = pluginValueSet != null ? (Class) pluginValueSet.objectValue(9, Class.class) : null;
            if (bundle != null && TextUtils.equals(bundle.getString("mediation_manager"), "mediation_manager")) {
                if (this.f28480a == null) {
                    this.f28480a = new C7000g();
                }
                return (T) this.f28480a;
            }
            if (C8116dt.m36493vf(cls2, bundle)) {
                C9421yz c9421yz2 = this.f28481vf;
                if (c9421yz2 != null) {
                    Object objApply2 = c9421yz2.apply(pluginValueSet.sparseArray());
                    if (objApply2 instanceof C8116dt.vf) {
                        return (T) C8116dt.m36490vf(new C6999fo((C8116dt.vf) objApply2), cls2, bundle);
                    }
                }
                return null;
            }
            C9421yz c9421yz3 = this.f28481vf;
            if (c9421yz3 != null) {
                return (T) c9421yz3.apply(pluginValueSet.sparseArray());
            }
        } else if (i == 4) {
            Object objObjectValue = pluginValueSet != null ? pluginValueSet.objectValue(8, Object.class) : null;
            if (C9414td.m44762y() && (objObjectValue instanceof Function)) {
                Function function = (Function) objObjectValue;
                PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(C9291t.m43898vf((Function<SparseArray<Object>, Object>) function)).m33673a();
                if (pluginValueSetM33673a != null && pluginValueSetM33673a.intValue(10000) == 1 && (objApply = function.apply(C9289dt.m43885vf().m43888vf(5).m43890vf(Object.class).m43887a())) != null) {
                    C8157vf.m36867l().m36918vf(objApply);
                }
            }
            if (C9420y.m44864qa().m44931sh()) {
                m26947vf(objObjectValue);
            }
            C9421yz c9421yz4 = this.f28481vf;
            if (c9421yz4 != null) {
                return (T) c9421yz4.apply(pluginValueSet.sparseArray());
            }
        } else {
            C9421yz c9421yz5 = this.f28481vf;
            if (c9421yz5 != null) {
                return (T) c9421yz5.apply(pluginValueSet.sparseArray());
            }
        }
        return null;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    private void m26947vf(Object obj) {
        if (obj instanceof Function) {
            Function<SparseArray<Object>, Object> function = (Function) obj;
            if (m26948vf(function, "mediation_qa_common")) {
                C10076a.getInstance().setQATool(function);
                C9289dt c9289dtM43885vf = C9289dt.m43885vf();
                c9289dtM43885vf.m43888vf(AKAbilityErrorCode.ABILITY_ERROR_CODE_ENGINE_STORAGE_SET_ERROR).m43890vf(Void.class);
                c9289dtM43885vf.m43889vf(DXError.DXERROR_ROUTER_DESTROY_EXCEPTION, C10076a.getInstance());
                function.apply(c9289dtM43885vf.m43887a());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m26948vf(Function function, String str) {
        C9289dt c9289dtM43885vf = C9289dt.m43885vf();
        c9289dtM43885vf.m43888vf(10008).m43890vf(String.class);
        return str.equals(function.apply(c9289dtM43885vf.m43887a()));
    }
}
