package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class nl1 {
    public static final ml1 a(String str) {
        ml1 ml1Var = ml1.d;
        if (v11.a(ml1Var.b(), str)) {
            return ml1Var;
        }
        ml1 ml1Var2 = ml1.f;
        if (v11.a(ml1Var2.b(), str)) {
            return ml1Var2;
        }
        ml1 ml1Var3 = ml1.g;
        if (v11.a(ml1Var3.b(), str)) {
            return ml1Var3;
        }
        ml1 ml1Var4 = ml1.h;
        if (v11.a(ml1Var4.b(), str)) {
            return ml1Var4;
        }
        ml1 ml1Var5 = ml1.i;
        if (v11.a(ml1Var5.b(), str)) {
            return ml1Var5;
        }
        ml1 ml1Var6 = ml1.j;
        if (v11.a(ml1Var6.b(), str)) {
            return ml1Var6;
        }
        ml1 ml1Var7 = ml1.n;
        if (v11.a(ml1Var7.b(), str)) {
            return ml1Var7;
        }
        ml1 ml1Var8 = ml1.o;
        if (v11.a(ml1Var8.b(), str)) {
            return ml1Var8;
        }
        ml1 ml1Var9 = ml1.p;
        if (v11.a(ml1Var9.b(), str)) {
            return ml1Var9;
        }
        ml1 ml1Var10 = ml1.q;
        if (v11.a(ml1Var10.b(), str)) {
            return ml1Var10;
        }
        ml1 ml1Var11 = ml1.r;
        if (v11.a(ml1Var11.b(), str)) {
            return ml1Var11;
        }
        ml1 ml1Var12 = ml1.s;
        if (v11.a(ml1Var12.b(), str)) {
            return ml1Var12;
        }
        ml1 ml1Var13 = ml1.k;
        if (v11.a(ml1Var13.b(), str)) {
            return ml1Var13;
        }
        ml1 ml1Var14 = ml1.l;
        if (v11.a(ml1Var14.b(), str)) {
            return ml1Var14;
        }
        ml1 ml1Var15 = ml1.m;
        if (v11.a(ml1Var15.b(), str)) {
            return ml1Var15;
        }
        return null;
    }

    public static final ml1 b(String str) {
        v11.e(str, "value");
        try {
            try {
                try {
                    try {
                        ml1 ml1Var = ml1.d;
                        ml1Var.l(str);
                        v11.c(ml1Var, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                        return ml1Var;
                    } catch (IllegalArgumentException unused) {
                        ml1 ml1Var2 = ml1.k;
                        ml1Var2.l(str);
                        v11.c(ml1Var2, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                        return ml1Var2;
                    }
                } catch (IllegalArgumentException unused2) {
                    ml1 ml1Var3 = ml1.q;
                    v11.c(ml1Var3, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                    return ml1Var3;
                }
            } catch (IllegalArgumentException unused3) {
                ml1 ml1Var4 = ml1.h;
                ml1Var4.l(str);
                v11.c(ml1Var4, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return ml1Var4;
            }
        } catch (IllegalArgumentException unused4) {
            ml1 ml1Var5 = ml1.n;
            ml1Var5.l(str);
            v11.c(ml1Var5, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ml1Var5;
        }
    }

    public static final ml1 c(Object obj) {
        if (obj instanceof Integer) {
            ml1 ml1Var = ml1.d;
            v11.c(ml1Var, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ml1Var;
        }
        if (obj instanceof int[]) {
            ml1 ml1Var2 = ml1.f;
            v11.c(ml1Var2, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ml1Var2;
        }
        if (obj instanceof Long) {
            ml1 ml1Var3 = ml1.h;
            v11.c(ml1Var3, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ml1Var3;
        }
        if (obj instanceof long[]) {
            ml1 ml1Var4 = ml1.i;
            v11.c(ml1Var4, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ml1Var4;
        }
        if (obj instanceof Float) {
            ml1 ml1Var5 = ml1.k;
            v11.c(ml1Var5, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ml1Var5;
        }
        if (obj instanceof float[]) {
            ml1 ml1Var6 = ml1.l;
            v11.c(ml1Var6, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ml1Var6;
        }
        if (obj instanceof Boolean) {
            ml1 ml1Var7 = ml1.n;
            v11.c(ml1Var7, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ml1Var7;
        }
        if (obj instanceof boolean[]) {
            ml1 ml1Var8 = ml1.o;
            v11.c(ml1Var8, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return ml1Var8;
        }
        if (!(obj instanceof String) && obj != null) {
            return null;
        }
        ml1 ml1Var9 = ml1.q;
        v11.c(ml1Var9, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
        return ml1Var9;
    }

    public static final Object d(ml1 ml1Var, Bundle bundle, String str, String str2) {
        v11.e(ml1Var, "<this>");
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        v11.e(str2, "value");
        Object l = ml1Var.l(str2);
        ml1Var.h(bundle, str, l);
        return l;
    }

    public static final Object e(ml1 ml1Var, Bundle bundle, String str, String str2, Object obj) {
        v11.e(ml1Var, "<this>");
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        if (!l82.b(l82.a(bundle), str)) {
            throw new IllegalArgumentException("There is no previous value in this savedState.");
        }
        if (str2 == null) {
            return obj;
        }
        Object g = ml1Var.g(str2, obj);
        ml1Var.h(bundle, str, g);
        return g;
    }
}
