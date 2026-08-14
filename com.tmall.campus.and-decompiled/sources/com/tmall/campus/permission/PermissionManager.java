package com.tmall.campus.permission;

import android.content.Context;
import com.kuaishou.weapon.p887p0.C12995g;
import com.meishu.sdk.core.view.DownloadView;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.AppInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PermissionManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/permission/PermissionManager;", "", "", "init", "()V", "", DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION, "Lcom/tmall/campus/permission/PermissionScene;", "scene", "Lcom/tmall/campus/permission/PermissionUIInfo;", "getPermissionUIInfo", "(Ljava/lang/String;Lcom/tmall/campus/permission/PermissionScene;)Lcom/tmall/campus/permission/PermissionUIInfo;", "", "permissionTipsMap", "Ljava/util/Map;", "getPermissionTipsMap", "()Ljava/util/Map;", "", "cameraPermissions", "[Ljava/lang/String;", "getCameraPermissions", "()[Ljava/lang/String;", "locationPermissions", "getLocationPermissions", "storagePermissions", "getStoragePermissions", "calendarPermissions", "getCalendarPermissions", "recordAudioPermissions", "getRecordAudioPermissions", "currentScene", "Lcom/tmall/campus/permission/PermissionScene;", "getCurrentScene", "()Lcom/tmall/campus/permission/PermissionScene;", "setCurrentScene", "(Lcom/tmall/campus/permission/PermissionScene;)V", "<init>", "campus_permission_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionManager.kt\ncom/tmall/campus/permission/PermissionManager\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,90:1\n13309#2,2:91\n13309#2,2:93\n13309#2,2:95\n13309#2,2:97\n13309#2,2:99\n*S KotlinDebug\n*F\n+ 1 PermissionManager.kt\ncom/tmall/campus/permission/PermissionManager\n*L\n21#1:91,2\n29#1:93,2\n37#1:95,2\n41#1:97,2\n49#1:99,2\n*E\n"})
public final class PermissionManager {

    @Nullable
    public static PermissionScene currentScene;

    @NotNull
    public static final PermissionManager INSTANCE = new PermissionManager();

    @NotNull
    public static final Map<String, PermissionUIInfo> permissionTipsMap = new LinkedHashMap();

    @NotNull
    public static final String[] cameraPermissions = {"android.permission.CAMERA"};

    @NotNull
    public static final String[] locationPermissions = {C12995g.f54646g, C12995g.f54647h};

    @NotNull
    public static final String[] storagePermissions = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};

    @NotNull
    public static final String[] calendarPermissions = {"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"};

    @NotNull
    public static final String[] recordAudioPermissions = {"android.permission.RECORD_AUDIO"};

    /* JADX INFO: compiled from: PermissionManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermissionScene.values().length];
            try {
                iArr[PermissionScene.CHAT_SEND_IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermissionScene.MODIFY_AVATAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PermissionScene.IMPORT_COURSE_SCAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PermissionScene.COURSE_REMINDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final String[] getCameraPermissions() {
        return cameraPermissions;
    }

    @NotNull
    public final String[] getLocationPermissions() {
        return locationPermissions;
    }

    @NotNull
    public final String[] getStoragePermissions() {
        return storagePermissions;
    }

    @NotNull
    public final String[] getCalendarPermissions() {
        return calendarPermissions;
    }

    @NotNull
    public final String[] getRecordAudioPermissions() {
        return recordAudioPermissions;
    }

    @Nullable
    public final PermissionScene getCurrentScene() {
        return currentScene;
    }

    public final void setCurrentScene(@Nullable PermissionScene permissionScene) {
        currentScene = permissionScene;
    }

    public final void init() {
        for (String str : cameraPermissions) {
            permissionTipsMap.put(str, new PermissionUIInfo(Integer.valueOf(R$drawable.permission_camera), AppInfo.getAppContext().getString(R$string.permission_camera_title), AppInfo.getAppContext().getString(R$string.permission_camera_content)));
        }
        for (String str2 : locationPermissions) {
            permissionTipsMap.put(str2, new PermissionUIInfo(Integer.valueOf(R$drawable.permission_location), AppInfo.getAppContext().getString(R$string.permission_location_title), AppInfo.getAppContext().getString(R$string.permission_location_content)));
        }
        for (String str3 : storagePermissions) {
            permissionTipsMap.put(str3, new PermissionUIInfo(Integer.valueOf(R$drawable.permission_album), AppInfo.getAppContext().getString(R$string.permission_album_title), AppInfo.getAppContext().getString(R$string.permission_album_content)));
        }
        for (String str4 : calendarPermissions) {
            permissionTipsMap.put(str4, new PermissionUIInfo(Integer.valueOf(R$drawable.permission_album), AppInfo.getAppContext().getString(R$string.permission_calendar_title), AppInfo.getAppContext().getString(R$string.permission_calendar_content)));
        }
        for (String str5 : recordAudioPermissions) {
            permissionTipsMap.put(str5, new PermissionUIInfo(Integer.valueOf(R$drawable.permission_microphone), Resource.getString(R$string.record_audio_permission_tip), Resource.getString(R$string.permission_record_audio_content)));
        }
    }

    @Nullable
    public final PermissionUIInfo getPermissionUIInfo(@NotNull String permission, @Nullable PermissionScene scene) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (scene == null) {
            return permissionTipsMap.get(permission);
        }
        Context appContext = AppInfo.getAppContext();
        int i = WhenMappings.$EnumSwitchMapping$0[scene.ordinal()];
        if (i == 1) {
            return new PermissionUIInfo(Integer.valueOf(R$drawable.permission_camera), appContext.getString(R$string.permission_camera_title), appContext.getString(R$string.permission_camera_chat_content));
        }
        if (i == 2) {
            return new PermissionUIInfo(Integer.valueOf(R$drawable.permission_album), appContext.getString(R$string.permission_album_title), appContext.getString(R$string.permission_album_avatar_content));
        }
        if (i == 3) {
            return new PermissionUIInfo(Integer.valueOf(R$drawable.permission_camera), appContext.getString(R$string.permission_camera_title), appContext.getString(R$string.permission_camera_scan_content));
        }
        if (i == 4) {
            return new PermissionUIInfo(Integer.valueOf(R$drawable.permission_album), appContext.getString(R$string.permission_calendar_title), appContext.getString(R$string.calendar_permission_tip_course));
        }
        throw new NoWhenBranchMatchedException();
    }
}
