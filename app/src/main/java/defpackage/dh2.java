package defpackage;

import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class dh2 {
    private static final StackTraceElement a = new p8().a();
    private static final String b;
    private static final String c;

    static {
        Object a2;
        Object a3;
        try {
            b52.a aVar = b52.m;
            a2 = b52.a(cc.class.getCanonicalName());
        } catch (Throwable th) {
            b52.a aVar2 = b52.m;
            a2 = b52.a(g52.a(th));
        }
        if (b52.b(a2) != null) {
            a2 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        b = (String) a2;
        try {
            a3 = b52.a(dh2.class.getCanonicalName());
        } catch (Throwable th2) {
            b52.a aVar3 = b52.m;
            a3 = b52.a(g52.a(th2));
        }
        if (b52.b(a3) != null) {
            a3 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        c = (String) a3;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
