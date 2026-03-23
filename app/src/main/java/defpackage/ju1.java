package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ju1 {
    private static final Object a(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final m41 b(c41 c41Var) {
        v11.e(c41Var, "<this>");
        return c(c41Var, new m41[0]);
    }

    public static final m41 c(c41 c41Var, m41... m41VarArr) {
        v11.e(c41Var, "<this>");
        v11.e(m41VarArr, "args");
        return d(z31.a(c41Var), (m41[]) Arrays.copyOf(m41VarArr, m41VarArr.length));
    }

    public static final m41 d(Class cls, m41... m41VarArr) {
        v11.e(cls, "<this>");
        v11.e(m41VarArr, "args");
        if (cls.isEnum() && l(cls)) {
            return e(cls);
        }
        m41 k = k(cls, (m41[]) Arrays.copyOf(m41VarArr, m41VarArr.length));
        if (k != null) {
            return k;
        }
        m41 h = h(cls);
        if (h != null) {
            return h;
        }
        m41 f = f(cls, (m41[]) Arrays.copyOf(m41VarArr, m41VarArr.length));
        if (f != null) {
            return f;
        }
        if (m(cls)) {
            return new av1(z31.c(cls));
        }
        return null;
    }

    private static final m41 e(Class cls) {
        Object[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        v11.d(canonicalName, "getCanonicalName(...)");
        v11.c(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new cj0(canonicalName, (Enum[]) enumConstants);
    }

    private static final m41 f(Class cls, m41... m41VarArr) {
        Field field;
        m41 j;
        Object g = g(cls);
        if (g != null && (j = j(g, (m41[]) Arrays.copyOf(m41VarArr, m41VarArr.length))) != null) {
            return j;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            v11.d(declaredClasses, "getDeclaredClasses(...)");
            int length = declaredClasses.length;
            int i = 0;
            Class<?> cls2 = null;
            boolean z = false;
            while (true) {
                if (i < length) {
                    Class<?> cls3 = declaredClasses[i];
                    if (v11.a(cls3.getSimpleName(), "$serializer")) {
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
            if (obj instanceof m41) {
                return (m41) obj;
            }
        } catch (NoSuchFieldException unused) {
        }
        return null;
    }

    private static final Object g(Class cls) {
        Class<?> cls2;
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        v11.d(declaredClasses, "getDeclaredClasses(...)");
        int length = declaredClasses.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                cls2 = null;
                break;
            }
            cls2 = declaredClasses[i];
            if (cls2.getAnnotation(ni1.class) != null) {
                break;
            }
            i++;
        }
        if (cls2 == null) {
            return null;
        }
        String simpleName = cls2.getSimpleName();
        v11.d(simpleName, "getSimpleName(...)");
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
    private static final defpackage.m41 h(java.lang.Class r11) {
        /*
            java.lang.String r0 = r11.getCanonicalName()
            r1 = 0
            if (r0 == 0) goto Lae
            java.lang.String r2 = "java."
            r3 = 0
            r4 = 2
            boolean r2 = defpackage.yi2.B(r0, r2, r3, r4, r1)
            if (r2 != 0) goto Lae
            java.lang.String r2 = "kotlin."
            boolean r0 = defpackage.yi2.B(r0, r2, r3, r4, r1)
            if (r0 == 0) goto L1b
            goto Lae
        L1b:
            java.lang.reflect.Field[] r0 = r11.getDeclaredFields()
            java.lang.String r2 = "getDeclaredFields(...)"
            defpackage.v11.d(r0, r2)
            int r2 = r0.length
            r6 = r1
            r4 = 0
            r5 = 0
        L28:
            r7 = 1
            if (r4 >= r2) goto L56
            r8 = r0[r4]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "INSTANCE"
            boolean r9 = defpackage.v11.a(r9, r10)
            if (r9 == 0) goto L53
            java.lang.Class r9 = r8.getType()
            boolean r9 = defpackage.v11.a(r9, r11)
            if (r9 == 0) goto L53
            int r9 = r8.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
            if (r9 == 0) goto L53
            if (r5 == 0) goto L51
        L4f:
            r6 = r1
            goto L59
        L51:
            r6 = r8
            r5 = 1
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
            defpackage.v11.d(r11, r2)
            int r2 = r11.length
            r5 = r1
            r4 = 0
        L6c:
            if (r3 >= r2) goto L9d
            r6 = r11[r3]
            java.lang.String r8 = r6.getName()
            java.lang.String r9 = "serializer"
            boolean r8 = defpackage.v11.a(r8, r9)
            if (r8 == 0) goto L9a
            java.lang.Class[] r8 = r6.getParameterTypes()
            java.lang.String r9 = "getParameterTypes(...)"
            defpackage.v11.d(r8, r9)
            int r8 = r8.length
            if (r8 != 0) goto L9a
            java.lang.Class r8 = r6.getReturnType()
            java.lang.Class<m41> r9 = defpackage.m41.class
            boolean r8 = defpackage.v11.a(r8, r9)
            if (r8 == 0) goto L9a
            if (r4 == 0) goto L98
        L96:
            r5 = r1
            goto La0
        L98:
            r5 = r6
            r4 = 1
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
            boolean r0 = r11 instanceof defpackage.m41
            if (r0 == 0) goto Lae
            m41 r11 = (defpackage.m41) r11
            return r11
        Lae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ju1.h(java.lang.Class):m41");
    }

    public static final Map i() {
        Map c = dc1.c();
        c.put(s32.b(String.class), ph.w(qi2.a));
        c.put(s32.b(Character.TYPE), ph.p(uk.a));
        c.put(s32.b(char[].class), ph.c());
        c.put(s32.b(Double.TYPE), ph.q(te0.a));
        c.put(s32.b(double[].class), ph.d());
        c.put(s32.b(Float.TYPE), ph.s(on0.a));
        c.put(s32.b(float[].class), ph.e());
        c.put(s32.b(Long.TYPE), ph.u(s91.a));
        c.put(s32.b(long[].class), ph.g());
        c.put(s32.b(pt2.class), ph.z(pt2.m));
        c.put(s32.b(Integer.TYPE), ph.t(n11.a));
        c.put(s32.b(int[].class), ph.f());
        c.put(s32.b(lt2.class), ph.y(lt2.m));
        c.put(s32.b(Short.TYPE), ph.v(ef2.a));
        c.put(s32.b(short[].class), ph.i());
        c.put(s32.b(ut2.class), ph.A(ut2.m));
        c.put(s32.b(Byte.TYPE), ph.o(vh.a));
        c.put(s32.b(byte[].class), ph.b());
        c.put(s32.b(gt2.class), ph.x(gt2.m));
        c.put(s32.b(Boolean.TYPE), ph.n(pf.a));
        c.put(s32.b(boolean[].class), ph.a());
        c.put(s32.b(qu2.class), ph.B(qu2.a));
        c.put(s32.b(Void.class), ph.h());
        try {
            c.put(s32.b(ig0.class), ph.r(ig0.m));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            c.put(s32.b(qt2.class), ph.l());
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            c.put(s32.b(mt2.class), ph.k());
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            c.put(s32.b(vt2.class), ph.m());
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            c.put(s32.b(ht2.class), ph.j());
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            c.put(s32.b(pw2.class), ph.C(pw2.o));
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        return dc1.b(c);
    }

    private static final m41 j(Object obj, m41... m41VarArr) {
        Class[] clsArr;
        try {
            if (m41VarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = m41VarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = m41.class;
                }
                clsArr = clsArr2;
            }
            Object invoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(m41VarArr, m41VarArr.length));
            if (invoke instanceof m41) {
                return (m41) invoke;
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

    private static final m41 k(Class cls, m41... m41VarArr) {
        Object a = a(cls, "Companion");
        if (a == null) {
            return null;
        }
        return j(a, (m41[]) Arrays.copyOf(m41VarArr, m41VarArr.length));
    }

    private static final boolean l(Class cls) {
        return cls.getAnnotation(qc2.class) == null && cls.getAnnotation(wu1.class) == null;
    }

    private static final boolean m(Class cls) {
        if (cls.getAnnotation(wu1.class) != null) {
            return true;
        }
        qc2 qc2Var = (qc2) cls.getAnnotation(qc2.class);
        return qc2Var != null && v11.a(s32.b(qc2Var.with()), s32.b(av1.class));
    }
}
