package defpackage;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ka0 {
    private static final void a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    private static final ja0 b(cc ccVar) {
        return (ja0) ccVar.getClass().getAnnotation(ja0.class);
    }

    private static final int c(cc ccVar) {
        try {
            Field declaredField = ccVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(ccVar);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(cc ccVar) {
        String str;
        v11.e(ccVar, "<this>");
        ja0 b = b(ccVar);
        if (b == null) {
            return null;
        }
        a(1, b.v());
        int c = c(ccVar);
        int i = c < 0 ? -1 : b.l()[c];
        String b2 = kg1.a.b(ccVar);
        if (b2 == null) {
            str = b.c();
        } else {
            str = b2 + '/' + b.c();
        }
        return new StackTraceElement(str, b.m(), b.f(), i);
    }
}
