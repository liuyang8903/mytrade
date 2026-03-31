package defpackage;

import android.app.Activity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class n2 {
    public static final n2 a = new n2();

    private n2() {
    }

    public final boolean a(Activity activity) {
        boolean isInMultiWindowMode;
        k61.e(activity, "activity");
        isInMultiWindowMode = activity.isInMultiWindowMode();
        return isInMultiWindowMode;
    }
}
