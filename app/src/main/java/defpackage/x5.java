package defpackage;

import android.app.Application;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class x5 {
    public static final x5 a = new x5();

    private x5() {
    }

    public final String a() {
        String processName = Application.getProcessName();
        k61.d(processName, "getProcessName(...)");
        return processName;
    }
}
