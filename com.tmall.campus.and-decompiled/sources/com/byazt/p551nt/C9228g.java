package com.byazt.p551nt;

import android.text.TextUtils;
import com.byazt.p575oy.C9420y;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.nt.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9228g {

    /* JADX INFO: renamed from: a */
    public static boolean f41024a = false;

    /* JADX INFO: renamed from: vf */
    public static boolean f41025vf = false;

    /* JADX INFO: renamed from: a */
    public static void m43509a(List<String> list, String str) {
    }

    /* JADX INFO: renamed from: vf */
    public static List<String> m43510vf() {
        ArrayList arrayList = null;
        if (!C9420y.m44864qa().m44931sh()) {
            return null;
        }
        Field[] declaredFields = C9709a.class.getDeclaredFields();
        if (declaredFields != null && declaredFields.length != 0) {
            arrayList = new ArrayList();
            for (Field field : declaredFields) {
                if (!TextUtils.isEmpty(field.getName()) && !Modifier.isFinal(field.getModifiers())) {
                    arrayList.add(field.getName());
                }
            }
            arrayList.remove("mTotalWaterFallCount");
            arrayList.remove("mWaterFallConfigList");
            arrayList.remove("mWaterFallConfMap");
            arrayList.remove("mTotalLoadLevelCount");
            arrayList.remove("mCurrentCommonAdMaxCpm");
            arrayList.remove("mLoadSortLevelList");
            arrayList.remove("hasServerBidding");
            arrayList.remove("hasClientOrMultiLevel");
            arrayList.remove("mRitInfoJson");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m43508a() {
        ArrayList arrayList = null;
        if (!C9420y.m44864qa().m44931sh()) {
            return null;
        }
        Field[] declaredFields = C9711fo.class.getDeclaredFields();
        if (declaredFields != null && declaredFields.length != 0) {
            arrayList = new ArrayList();
            for (Field field : declaredFields) {
                if (!TextUtils.isEmpty(field.getName()) && !Modifier.isFinal(field.getModifiers())) {
                    arrayList.add(field.getName());
                }
            }
            arrayList.remove("mServerBiddingWinner");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43511vf(List<String> list, String str) {
        if (list == null || TextUtils.isEmpty(str)) {
            return;
        }
        list.remove(str);
    }
}
