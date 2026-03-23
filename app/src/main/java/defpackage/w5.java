package defpackage;

import android.app.Application;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class w5 {
    public static final w5 a = new w5();

    private w5() {
    }

    public final String a() {
        String processName = Application.getProcessName();
        v11.d(processName, "getProcessName()");
        return processName;
    }
}
