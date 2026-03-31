package defpackage;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ic0 {
    private static final hc0 a(hc hcVar) {
        return (hc0) hcVar.getClass().getAnnotation(hc0.class);
    }

    private static final int b(hc hcVar) {
        try {
            Field declaredField = hcVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(hcVar);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement c(hc hcVar) {
        String str;
        k61.e(hcVar, "<this>");
        hc0 a = a(hcVar);
        if (a == null || a.v() < 1) {
            return null;
        }
        int b = b(hcVar);
        int i = b < 0 ? -1 : a.l()[b];
        String b2 = jm1.a.b(hcVar);
        if (b2 == null) {
            str = a.c();
        } else {
            str = b2 + '/' + a.c();
        }
        return new StackTraceElement(str, a.m(), a.f(), i);
    }
}
