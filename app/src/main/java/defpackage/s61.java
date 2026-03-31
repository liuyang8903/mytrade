package defpackage;

import android.app.Activity;
import android.widget.PopupMenu;
import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class s61 {
    public boolean a(Activity activity, Fragment fragment) {
        if (activity != null && fragment.y0()) {
            fragment.R0(new PopupMenu(activity, null).getMenu(), activity.getMenuInflater());
        }
        return activity != null;
    }
}
