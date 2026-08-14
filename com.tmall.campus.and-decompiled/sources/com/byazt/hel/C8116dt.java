package com.byazt.hel;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.ITTProvider;

/* JADX INFO: renamed from: com.byazt.hel.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 161, 71})
public class C8116dt {

    /* JADX INFO: renamed from: com.byazt.hel.dt$vf */
    public interface vf {
        int delete(Uri uri, String str, String[] strArr);

        String getTableName();

        String getType(Uri uri);

        void init();

        void injectContext(Context context);

        Uri insert(Uri uri, ContentValues contentValues);

        Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

        int update(Uri uri, ContentValues contentValues, String str, String[] strArr);
    }

    /* JADX INFO: renamed from: vf */
    public static Object m36490vf(vf vfVar, Class cls, Bundle bundle) {
        if (m36491vf(bundle)) {
            return new a(vfVar);
        }
        if (m36492vf(cls)) {
            return new t(vfVar);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m36493vf(Class cls, Bundle bundle) {
        if (cls == null) {
            return false;
        }
        return m36492vf(cls) || m36491vf(bundle);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m36492vf(Class cls) {
        return cls != null && "com.bytedance.sdk.openadsdk.ITTProvider".equals(cls.getName());
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m36491vf(Bundle bundle) {
        return bundle != null && bundle.getBoolean("proto2_ittprovider");
    }

    /* JADX INFO: renamed from: com.byazt.hel.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 161, 494})
    public static class a extends AbstractC7729dt implements vf {

        /* JADX INFO: renamed from: vf */
        public vf f35091vf;

        public a(vf vfVar) {
            this.f35091vf = vfVar;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.byazt.ezw.AbstractC7729dt
        public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
            T t = (T) 0;
            switch (i) {
                case -7999907:
                    return this.f35091vf != null ? (T) Integer.valueOf(update((Uri) pluginValueSet.objectValue(-7999921, Uri.class), (ContentValues) pluginValueSet.objectValue(-7999922, ContentValues.class), pluginValueSet.stringValue(-7999923, null), (String[]) pluginValueSet.objectValue(-7999924, String[].class))) : t;
                case -7999906:
                    return this.f35091vf != null ? (T) Integer.valueOf(delete((Uri) pluginValueSet.objectValue(-7999921, Uri.class), pluginValueSet.stringValue(-7999923, null), (String[]) pluginValueSet.objectValue(-7999924, String[].class))) : t;
                case -7999905:
                    if (this.f35091vf != null) {
                        return (T) insert((Uri) pluginValueSet.objectValue(-7999921, Uri.class), (ContentValues) pluginValueSet.objectValue(-7999922, ContentValues.class));
                    }
                    return null;
                case -7999904:
                    if (this.f35091vf != null) {
                        return (T) query((Uri) pluginValueSet.objectValue(-7999921, Uri.class), (String[]) pluginValueSet.objectValue(-7999922, String[].class), pluginValueSet.stringValue(-7999923, null), (String[]) pluginValueSet.objectValue(-7999924, String[].class), pluginValueSet.stringValue(-7999925, null));
                    }
                    return null;
                case -7999903:
                    if (this.f35091vf != null) {
                        return (T) getType((Uri) pluginValueSet.objectValue(-7999921, Uri.class));
                    }
                    return null;
                case -7999902:
                    init();
                    return null;
                case -7999901:
                    return (T) getTableName();
                case -7999900:
                    if (this.f35091vf != null) {
                        injectContext((Context) pluginValueSet.objectValue(-7999920, Context.class));
                    }
                    return null;
                default:
                    return null;
            }
        }

        @Override // com.byazt.hel.C8116dt.vf
        public void injectContext(Context context) {
            vf vfVar = this.f35091vf;
            if (vfVar != null) {
                vfVar.injectContext(context);
            }
        }

        @Override // com.byazt.hel.C8116dt.vf
        public String getTableName() {
            vf vfVar = this.f35091vf;
            if (vfVar != null) {
                return vfVar.getTableName();
            }
            return null;
        }

        @Override // com.byazt.hel.C8116dt.vf
        public void init() {
            vf vfVar = this.f35091vf;
            if (vfVar != null) {
                vfVar.init();
            }
        }

        @Override // com.byazt.hel.C8116dt.vf
        public String getType(Uri uri) {
            vf vfVar = this.f35091vf;
            if (vfVar != null) {
                return vfVar.getType(uri);
            }
            return null;
        }

        @Override // com.byazt.hel.C8116dt.vf
        public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            vf vfVar = this.f35091vf;
            if (vfVar != null) {
                return vfVar.query(uri, strArr, str, strArr2, str2);
            }
            return null;
        }

        @Override // com.byazt.hel.C8116dt.vf
        public Uri insert(Uri uri, ContentValues contentValues) {
            vf vfVar = this.f35091vf;
            if (vfVar != null) {
                return vfVar.insert(uri, contentValues);
            }
            return null;
        }

        @Override // com.byazt.hel.C8116dt.vf
        public int delete(Uri uri, String str, String[] strArr) {
            vf vfVar = this.f35091vf;
            if (vfVar != null) {
                return vfVar.delete(uri, str, strArr);
            }
            return 0;
        }

        @Override // com.byazt.hel.C8116dt.vf
        public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            vf vfVar = this.f35091vf;
            if (vfVar != null) {
                return vfVar.update(uri, contentValues, str, strArr);
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.byazt.hel.dt$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 161, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OUTFPS_LIST})
    public static class t implements ITTProvider, vf {

        /* JADX INFO: renamed from: vf */
        public vf f35092vf;

        public t(vf vfVar) {
            this.f35092vf = vfVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.hel.C8116dt.vf
        public void injectContext(Context context) {
            vf vfVar = this.f35092vf;
            if (vfVar != null) {
                vfVar.injectContext(context);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.hel.C8116dt.vf
        public String getTableName() {
            vf vfVar = this.f35092vf;
            if (vfVar != null) {
                return vfVar.getTableName();
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.hel.C8116dt.vf
        public void init() {
            vf vfVar = this.f35092vf;
            if (vfVar != null) {
                vfVar.init();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.hel.C8116dt.vf
        public String getType(Uri uri) {
            vf vfVar = this.f35092vf;
            if (vfVar != null) {
                return vfVar.getType(uri);
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.hel.C8116dt.vf
        public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            vf vfVar = this.f35092vf;
            if (vfVar != null) {
                return vfVar.query(uri, strArr, str, strArr2, str2);
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.hel.C8116dt.vf
        public Uri insert(Uri uri, ContentValues contentValues) {
            vf vfVar = this.f35092vf;
            if (vfVar != null) {
                return vfVar.insert(uri, contentValues);
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.hel.C8116dt.vf
        public int delete(Uri uri, String str, String[] strArr) {
            vf vfVar = this.f35092vf;
            if (vfVar != null) {
                return vfVar.delete(uri, str, strArr);
            }
            return 0;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.hel.C8116dt.vf
        public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            vf vfVar = this.f35092vf;
            if (vfVar != null) {
                return vfVar.update(uri, contentValues, str, strArr);
            }
            return 0;
        }
    }
}
