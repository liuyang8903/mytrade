package defpackage;

import defpackage.n52;
import defpackage.v52;
import defpackage.w52;
import defpackage.x52;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class q52 implements un2 {
    public static final q52 a = new q52();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[x52.b.values().length];
            try {
                iArr[x52.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x52.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x52.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[x52.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[x52.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[x52.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[x52.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[x52.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[x52.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    private q52() {
    }

    private final void d(String str, x52 x52Var, jo1 jo1Var) {
        x52.b g0 = x52Var.g0();
        switch (g0 == null ? -1 : a.a[g0.ordinal()]) {
            case -1:
                throw new ca0("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new yv1();
            case 1:
                jo1Var.i(r52.a(str), Boolean.valueOf(x52Var.X()));
                return;
            case 2:
                jo1Var.i(r52.d(str), Float.valueOf(x52Var.b0()));
                return;
            case 3:
                jo1Var.i(r52.c(str), Double.valueOf(x52Var.a0()));
                return;
            case 4:
                jo1Var.i(r52.e(str), Integer.valueOf(x52Var.c0()));
                return;
            case 5:
                jo1Var.i(r52.f(str), Long.valueOf(x52Var.d0()));
                return;
            case 6:
                n52.a g = r52.g(str);
                String e0 = x52Var.e0();
                k61.d(e0, "value.string");
                jo1Var.i(g, e0);
                return;
            case 7:
                n52.a h = r52.h(str);
                List T = x52Var.f0().T();
                k61.d(T, "value.stringSet.stringsList");
                jo1Var.i(h, j20.A0(T));
                return;
            case 8:
                n52.a b = r52.b(str);
                byte[] w = x52Var.Y().w();
                k61.d(w, "value.bytes.toByteArray()");
                jo1Var.i(b, w);
                return;
            case 9:
                throw new ca0("Value not set.", null, 2, null);
        }
    }

    private final x52 f(Object obj) {
        if (obj instanceof Boolean) {
            bx0 m = x52.h0().u(((Boolean) obj).booleanValue()).m();
            k61.d(m, "newBuilder().setBoolean(value).build()");
            return (x52) m;
        }
        if (obj instanceof Float) {
            bx0 m2 = x52.h0().x(((Number) obj).floatValue()).m();
            k61.d(m2, "newBuilder().setFloat(value).build()");
            return (x52) m2;
        }
        if (obj instanceof Double) {
            bx0 m3 = x52.h0().w(((Number) obj).doubleValue()).m();
            k61.d(m3, "newBuilder().setDouble(value).build()");
            return (x52) m3;
        }
        if (obj instanceof Integer) {
            bx0 m4 = x52.h0().y(((Number) obj).intValue()).m();
            k61.d(m4, "newBuilder().setInteger(value).build()");
            return (x52) m4;
        }
        if (obj instanceof Long) {
            bx0 m5 = x52.h0().z(((Number) obj).longValue()).m();
            k61.d(m5, "newBuilder().setLong(value).build()");
            return (x52) m5;
        }
        if (obj instanceof String) {
            bx0 m6 = x52.h0().A((String) obj).m();
            k61.d(m6, "newBuilder().setString(value).build()");
            return (x52) m6;
        }
        if (obj instanceof Set) {
            x52.a h0 = x52.h0();
            w52.a U = w52.U();
            k61.c(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            bx0 m7 = h0.B(U.u((Set) obj)).m();
            k61.d(m7, "newBuilder()\n           …                 .build()");
            return (x52) m7;
        }
        if (obj instanceof byte[]) {
            bx0 m8 = x52.h0().v(ni.i((byte[]) obj)).m();
            k61.d(m8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (x52) m8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // defpackage.un2
    public Object c(InputStream inputStream, s80 s80Var) {
        v52 a2 = t52.a.a(inputStream);
        jo1 b = p52.b(new n52.b[0]);
        Map R = a2.R();
        k61.d(R, "preferencesProto.preferencesMap");
        for (Map.Entry entry : R.entrySet()) {
            String str = (String) entry.getKey();
            x52 x52Var = (x52) entry.getValue();
            q52 q52Var = a;
            k61.d(str, "name");
            k61.d(x52Var, "value");
            q52Var.d(str, x52Var, b);
        }
        return b.d();
    }

    @Override // defpackage.un2
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public n52 a() {
        return p52.a();
    }

    @Override // defpackage.un2
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Object b(n52 n52Var, OutputStream outputStream, s80 s80Var) {
        Map a2 = n52Var.a();
        v52.a U = v52.U();
        for (Map.Entry entry : a2.entrySet()) {
            U.u(((n52.a) entry.getKey()).a(), f(entry.getValue()));
        }
        ((v52) U.m()).h(outputStream);
        return b83.a;
    }
}
