package com.tmall.campus.course.home;

import android.content.Intent;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.menu.CourseMenuAdapter;
import com.tmall.campus.course.menu.CourseMenuBean;
import com.tmall.campus.course.remind.CourseRemindActivity;
import com.tmall.campus.course.semester.settings.SemesterSettingsActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CourseFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, m86443d2 = {"<anonymous>", "", "menuBean", "Lcom/tmall/campus/course/menu/CourseMenuBean;", "<anonymous parameter 1>", "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CourseFragment$initSettingsDrawer$1$1$1 extends Lambda implements Function2<CourseMenuBean, Integer, Unit> {
    final /* synthetic */ List<CourseMenuBean> $menus;
    final /* synthetic */ RecyclerView $this_apply;
    final /* synthetic */ CourseMenuAdapter $this_apply$1;
    final /* synthetic */ CourseFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CourseFragment$initSettingsDrawer$1$1$1(CourseFragment courseFragment, RecyclerView recyclerView, List<CourseMenuBean> list, CourseMenuAdapter courseMenuAdapter) {
        super(2);
        this.this$0 = courseFragment;
        this.$this_apply = recyclerView;
        this.$menus = list;
        this.$this_apply$1 = courseMenuAdapter;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Unit mo86887invoke(CourseMenuBean courseMenuBean, Integer num) {
        invoke(courseMenuBean, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull CourseMenuBean menuBean, int i) {
        Intrinsics.checkNotNullParameter(menuBean, "menuBean");
        String str = menuBean.title;
        if (Intrinsics.areEqual(str, Resource.getString(R$string.semester_settings_menu_title))) {
            this.this$0.startActivity(new Intent(this.$this_apply.getContext(), (Class<?>) SemesterSettingsActivity.class));
            KVPreferences.INSTANCE.put("semester_start_time_set", Boolean.TRUE);
            RecyclerView recyclerView = this.$this_apply;
            final List<CourseMenuBean> list = this.$menus;
            final CourseMenuAdapter courseMenuAdapter = this.$this_apply$1;
            recyclerView.postDelayed(new Runnable() { // from class: com.tmall.campus.course.home.CourseFragment$initSettingsDrawer$1$1$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CourseFragment$initSettingsDrawer$1$1$1.invoke$lambda$0(list, courseMenuAdapter);
                }
            }, 50L);
        } else if (Intrinsics.areEqual(str, Resource.getString(R$string.reminder_settings_menu_title))) {
            this.this$0.startActivity(new Intent(this.$this_apply.getContext(), (Class<?>) CourseRemindActivity.class));
        }
        DrawerLayout drawerLayout = this.this$0.drawLayout;
        if (drawerLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("drawLayout");
            drawerLayout = null;
        }
        drawerLayout.closeDrawers();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(List menus, CourseMenuAdapter this_apply) {
        Intrinsics.checkNotNullParameter(menus, "$menus");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        ((CourseMenuBean) menus.get(0)).setHasNew(false);
        this_apply.updateSetStartTimeItem();
    }
}
