package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ns2 {
    private static final StackTraceElement a = new m8().a();
    private static final String b;
    private static final String c;

    static {
        Object b2;
        Object b3;
        try {
            we2.a aVar = we2.n;
            b2 = we2.b(hc.class.getCanonicalName());
        } catch (Throwable th) {
            we2.a aVar2 = we2.n;
            b2 = we2.b(bf2.a(th));
        }
        if (we2.d(b2) != null) {
            b2 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        b = (String) b2;
        try {
            b3 = we2.b(ns2.class.getCanonicalName());
        } catch (Throwable th2) {
            we2.a aVar3 = we2.n;
            b3 = we2.b(bf2.a(th2));
        }
        if (we2.d(b3) != null) {
            b3 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        c = (String) b3;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
