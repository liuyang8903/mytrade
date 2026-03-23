package defpackage;

import android.app.Activity;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class u2 {
    public static final u2 a = new u2();

    private u2() {
    }

    public final boolean a(Activity activity) {
        boolean isInMultiWindowMode;
        v11.e(activity, "activity");
        isInMultiWindowMode = activity.isInMultiWindowMode();
        return isInMultiWindowMode;
    }
}
