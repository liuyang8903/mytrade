package defpackage;

import android.app.Activity;
import android.widget.PopupMenu;
import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class c21 {
    public boolean a(Activity activity, Fragment fragment) {
        if (activity != null && fragment.y0()) {
            fragment.R0(new PopupMenu(activity, null).getMenu(), activity.getMenuInflater());
        }
        return activity != null;
    }
}
