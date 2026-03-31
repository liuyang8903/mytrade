package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class o22 {
    private static final Object a(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final j91 b(w81 w81Var) {
        k61.e(w81Var, "<this>");
        return c(w81Var, new j91[0]);
    }

    public static final j91 c(w81 w81Var, j91... j91VarArr) {
        k61.e(w81Var, "<this>");
        k61.e(j91VarArr, "args");
        return d(t81.a(w81Var), (j91[]) Arrays.copyOf(j91VarArr, j91VarArr.length));
    }

    public static final j91 d(Class cls, j91... j91VarArr) {
        k61.e(cls, "<this>");
        k61.e(j91VarArr, "args");
        if (cls.isEnum() && l(cls)) {
            return e(cls);
        }
        j91 k = k(cls, (j91[]) Arrays.copyOf(j91VarArr, j91VarArr.length));
        if (k != null) {
            return k;
        }
        j91 h = h(cls);
        if (h != null) {
            return h;
        }
        j91 f = f(cls, (j91[]) Arrays.copyOf(j91VarArr, j91VarArr.length));
        if (f != null) {
            return f;
        }
        if (m(cls)) {
            return new i32(t81.c(cls));
        }
        return null;
    }

    private static final j91 e(Class cls) {
        Object[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        k61.d(canonicalName, "getCanonicalName(...)");
        k61.c(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new pl0(canonicalName, (Enum[]) enumConstants);
    }

    private static final j91 f(Class cls, j91... j91VarArr) {
        Field field;
        j91 j;
        Object g = g(cls);
        if (g != null && (j = j(g, (j91[]) Arrays.copyOf(j91VarArr, j91VarArr.length))) != null) {
            return j;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            k61.d(declaredClasses, "getDeclaredClasses(...)");
            int length = declaredClasses.length;
            int i = 0;
            Class<?> cls2 = null;
            boolean z = false;
            while (true) {
                if (i < length) {
                    Class<?> cls3 = declaredClasses[i];
                    if (k61.a(cls3.getSimpleName(), "$serializer")) {
                        if (z) {
                            break;
                        }
                        z = true;
                        cls2 = cls3;
                    }
                    i++;
                } else if (!z) {
                }
            }
            cls2 = null;
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof j91) {
                return (j91) obj;
            }
        } catch (NoSuchFieldException unused) {
        }
        return null;
    }

    private static final Object g(Class cls) {
        Class<?> cls2;
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        k61.d(declaredClasses, "getDeclaredClasses(...)");
        int length = declaredClasses.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                cls2 = null;
                break;
            }
            cls2 = declaredClasses[i];
            if (cls2.getAnnotation(uo1.class) != null) {
                break;
            }
            i++;
        }
        if (cls2 == null) {
            return null;
        }
        String simpleName = cls2.getSimpleName();
        k61.d(simpleName, "getSimpleName(...)");
        return a(cls, simpleName);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x009d, code lost:
    
        if (r4 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0056, code lost:
    
        if (r5 == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final defpackage.j91 h(java.lang.Class r11) {
        /*
            java.lang.String r0 = r11.getCanonicalName()
            r1 = 0
            if (r0 == 0) goto Lae
            java.lang.String r2 = "java."
            r3 = 0
            r4 = 2
            boolean r2 = defpackage.vu2.H(r0, r2, r3, r4, r1)
            if (r2 != 0) goto Lae
            java.lang.String r2 = "kotlin."
            boolean r0 = defpackage.vu2.H(r0, r2, r3, r4, r1)
            if (r0 == 0) goto L1b
            goto Lae
        L1b:
            java.lang.reflect.Field[] r0 = r11.getDeclaredFields()
            java.lang.String r2 = "getDeclaredFields(...)"
            defpackage.k61.d(r0, r2)
            int r2 = r0.length
            r6 = r1
            r4 = r3
            r5 = r4
        L28:
            r7 = 1
            if (r4 >= r2) goto L56
            r8 = r0[r4]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "INSTANCE"
            boolean r9 = defpackage.k61.a(r9, r10)
            if (r9 == 0) goto L53
            java.lang.Class r9 = r8.getType()
            boolean r9 = defpackage.k61.a(r9, r11)
            if (r9 == 0) goto L53
            int r9 = r8.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
            if (r9 == 0) goto L53
            if (r5 == 0) goto L51
        L4f:
            r6 = r1
            goto L59
        L51:
            r5 = r7
            r6 = r8
        L53:
            int r4 = r4 + 1
            goto L28
        L56:
            if (r5 != 0) goto L59
            goto L4f
        L59:
            if (r6 != 0) goto L5c
            return r1
        L5c:
            java.lang.Object r0 = r6.get(r1)
            java.lang.reflect.Method[] r11 = r11.getMethods()
            java.lang.String r2 = "getMethods(...)"
            defpackage.k61.d(r11, r2)
            int r2 = r11.length
            r5 = r1
            r4 = r3
        L6c:
            if (r3 >= r2) goto L9d
            r6 = r11[r3]
            java.lang.String r8 = r6.getName()
            java.lang.String r9 = "serializer"
            boolean r8 = defpackage.k61.a(r8, r9)
            if (r8 == 0) goto L9a
            java.lang.Class[] r8 = r6.getParameterTypes()
            java.lang.String r9 = "getParameterTypes(...)"
            defpackage.k61.d(r8, r9)
            int r8 = r8.length
            if (r8 != 0) goto L9a
            java.lang.Class r8 = r6.getReturnType()
            java.lang.Class<j91> r9 = defpackage.j91.class
            boolean r8 = defpackage.k61.a(r8, r9)
            if (r8 == 0) goto L9a
            if (r4 == 0) goto L98
        L96:
            r5 = r1
            goto La0
        L98:
            r5 = r6
            r4 = r7
        L9a:
            int r3 = r3 + 1
            goto L6c
        L9d:
            if (r4 != 0) goto La0
            goto L96
        La0:
            if (r5 != 0) goto La3
            return r1
        La3:
            java.lang.Object r11 = r5.invoke(r0, r1)
            boolean r0 = r11 instanceof defpackage.j91
            if (r0 == 0) goto Lae
            j91 r11 = (defpackage.j91) r11
            return r11
        Lae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o22.h(java.lang.Class):j91");
    }

    public static final Map i() {
        Map c = lh1.c();
        c.put(kd2.b(String.class), di.w(nu2.a));
        c.put(kd2.b(Character.TYPE), di.p(ml.a));
        c.put(kd2.b(char[].class), di.c());
        c.put(kd2.b(Double.TYPE), di.q(yg0.a));
        c.put(kd2.b(double[].class), di.d());
        c.put(kd2.b(Float.TYPE), di.s(zq0.a));
        c.put(kd2.b(float[].class), di.e());
        c.put(kd2.b(Long.TYPE), di.u(ue1.a));
        c.put(kd2.b(long[].class), di.g());
        c.put(kd2.b(x63.class), di.z(x63.m));
        c.put(kd2.b(Integer.TYPE), di.t(y51.a));
        c.put(kd2.b(int[].class), di.f());
        c.put(kd2.b(t63.class), di.y(t63.m));
        c.put(kd2.b(Short.TYPE), di.v(kq2.a));
        c.put(kd2.b(short[].class), di.i());
        c.put(kd2.b(c73.class), di.A(c73.m));
        c.put(kd2.b(Byte.TYPE), di.o(ji.a));
        c.put(kd2.b(byte[].class), di.b());
        c.put(kd2.b(o63.class), di.x(o63.m));
        c.put(kd2.b(Boolean.TYPE), di.n(yf.a));
        c.put(kd2.b(boolean[].class), di.a());
        c.put(kd2.b(b83.class), di.B(b83.a));
        c.put(kd2.b(Void.class), di.h());
        try {
            c.put(kd2.b(li0.class), di.r(li0.m));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            c.put(kd2.b(y63.class), di.l());
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            c.put(kd2.b(u63.class), di.k());
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            c.put(kd2.b(d73.class), di.m());
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            c.put(kd2.b(p63.class), di.j());
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            c.put(kd2.b(ha3.class), di.C(ha3.o));
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        return lh1.b(c);
    }

    private static final j91 j(Object obj, j91... j91VarArr) {
        Class[] clsArr;
        try {
            if (j91VarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = j91VarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = j91.class;
                }
                clsArr = clsArr2;
            }
            Object invoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(j91VarArr, j91VarArr.length));
            if (invoke instanceof j91) {
                return (j91) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    private static final j91 k(Class cls, j91... j91VarArr) {
        Object a = a(cls, "Companion");
        if (a == null) {
            return null;
        }
        return j(a, (j91[]) Arrays.copyOf(j91VarArr, j91VarArr.length));
    }

    private static final boolean l(Class cls) {
        return cls.getAnnotation(rn2.class) == null && cls.getAnnotation(e32.class) == null;
    }

    private static final boolean m(Class cls) {
        if (cls.getAnnotation(e32.class) != null) {
            return true;
        }
        rn2 rn2Var = (rn2) cls.getAnnotation(rn2.class);
        return rn2Var != null && k61.a(kd2.b(rn2Var.with()), kd2.b(i32.class));
    }
}
