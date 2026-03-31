package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class vr1 {
    public static final ur1 a(String str) {
        ur1 ur1Var = ur1.d;
        if (k61.a(ur1Var.b(), str)) {
            return ur1Var;
        }
        ur1 ur1Var2 = ur1.f;
        if (k61.a(ur1Var2.b(), str)) {
            return ur1Var2;
        }
        ur1 ur1Var3 = ur1.g;
        if (k61.a(ur1Var3.b(), str)) {
            return ur1Var3;
        }
        ur1 ur1Var4 = ur1.h;
        if (k61.a(ur1Var4.b(), str)) {
            return ur1Var4;
        }
        ur1 ur1Var5 = ur1.i;
        if (k61.a(ur1Var5.b(), str)) {
            return ur1Var5;
        }
        ur1 ur1Var6 = ur1.j;
        if (k61.a(ur1Var6.b(), str)) {
            return ur1Var6;
        }
        ur1 ur1Var7 = ur1.n;
        if (k61.a(ur1Var7.b(), str)) {
            return ur1Var7;
        }
        ur1 ur1Var8 = ur1.o;
        if (k61.a(ur1Var8.b(), str)) {
            return ur1Var8;
        }
        ur1 ur1Var9 = ur1.p;
        if (k61.a(ur1Var9.b(), str)) {
            return ur1Var9;
        }
        ur1 ur1Var10 = ur1.q;
        if (k61.a(ur1Var10.b(), str)) {
            return ur1Var10;
        }
        ur1 ur1Var11 = ur1.r;
        if (k61.a(ur1Var11.b(), str)) {
            return ur1Var11;
        }
        ur1 ur1Var12 = ur1.s;
        if (k61.a(ur1Var12.b(), str)) {
            return ur1Var12;
        }
        ur1 ur1Var13 = ur1.k;
        if (k61.a(ur1Var13.b(), str)) {
            return ur1Var13;
        }
        ur1 ur1Var14 = ur1.l;
        if (k61.a(ur1Var14.b(), str)) {
            return ur1Var14;
        }
        ur1 ur1Var15 = ur1.m;
        if (k61.a(ur1Var15.b(), str)) {
            return ur1Var15;
        }
        return null;
    }

    public static final ur1 b(String str) {
        k61.e(str, "value");
        try {
            try {
                try {
                    try {
                        ur1 ur1Var = ur1.d;
                        ur1Var.l(str);
                        k61.c(ur1Var, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                        return ur1Var;
                    } catch (IllegalArgumentException unused) {
                        ur1 ur1Var2 = ur1.k;
                        ur1Var2.l(str);
                        k61.c(ur1Var2, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                        return ur1Var2;
                    }
                } catch (IllegalArgumentException unused2) {
                    ur1 ur1Var3 = ur1.q;
                    k61.c(ur1Var3, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                    return ur1Var3;
                }
            } catch (IllegalArgumentException unused3) {
                ur1 ur1Var4 = ur1.h;
                ur1Var4.l(str);
                k61.c(ur1Var4, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return ur1Var4;
            }
        } catch (IllegalArgumentException unused4) {
            ur1 ur1Var5 = ur1.n;
            ur1Var5.l(str);
            k61.c(ur1Var5, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ur1Var5;
        }
    }

    public static final ur1 c(Object obj) {
        if (obj instanceof Integer) {
            ur1 ur1Var = ur1.d;
            k61.c(ur1Var, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ur1Var;
        }
        if (obj instanceof int[]) {
            ur1 ur1Var2 = ur1.f;
            k61.c(ur1Var2, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ur1Var2;
        }
        if (obj instanceof Long) {
            ur1 ur1Var3 = ur1.h;
            k61.c(ur1Var3, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ur1Var3;
        }
        if (obj instanceof long[]) {
            ur1 ur1Var4 = ur1.i;
            k61.c(ur1Var4, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ur1Var4;
        }
        if (obj instanceof Float) {
            ur1 ur1Var5 = ur1.k;
            k61.c(ur1Var5, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ur1Var5;
        }
        if (obj instanceof float[]) {
            ur1 ur1Var6 = ur1.l;
            k61.c(ur1Var6, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ur1Var6;
        }
        if (obj instanceof Boolean) {
            ur1 ur1Var7 = ur1.n;
            k61.c(ur1Var7, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ur1Var7;
        }
        if (obj instanceof boolean[]) {
            ur1 ur1Var8 = ur1.o;
            k61.c(ur1Var8, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ur1Var8;
        }
        if (!(obj instanceof String) && obj != null) {
            return null;
        }
        ur1 ur1Var9 = ur1.q;
        k61.c(ur1Var9, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
        return ur1Var9;
    }

    public static final Object d(ur1 ur1Var, Bundle bundle, String str, String str2) {
        k61.e(ur1Var, "<this>");
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        k61.e(str2, "value");
        Object l = ur1Var.l(str2);
        ur1Var.h(bundle, str, l);
        return l;
    }

    public static final Object e(ur1 ur1Var, Bundle bundle, String str, String str2, Object obj) {
        k61.e(ur1Var, "<this>");
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        if (!bj2.b(bj2.a(bundle), str)) {
            throw new IllegalArgumentException("There is no previous value in this savedState.");
        }
        if (str2 == null) {
            return obj;
        }
        Object g = ur1Var.g(str2, obj);
        ur1Var.h(bundle, str, g);
        return g;
    }
}
