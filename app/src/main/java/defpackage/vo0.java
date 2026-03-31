package defpackage;

import defpackage.pg3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class vo0 {
    private static final vo0 d = new vo0(true);
    private final lr2 a;
    private boolean b;
    private boolean c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[pg3.b.values().length];
            b = iArr;
            try {
                iArr[pg3.b.o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[pg3.b.p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[pg3.b.q.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[pg3.b.r.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[pg3.b.s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[pg3.b.t.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[pg3.b.u.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[pg3.b.v.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[pg3.b.x.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[pg3.b.y.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[pg3.b.w.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[pg3.b.z.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[pg3.b.A.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[pg3.b.C.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[pg3.b.D.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[pg3.b.E.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[pg3.b.F.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[pg3.b.B.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[pg3.c.values().length];
            a = iArr2;
            try {
                iArr2[pg3.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[pg3.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[pg3.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[pg3.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[pg3.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[pg3.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[pg3.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[pg3.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[pg3.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b extends Comparable {
        int a();

        boolean b();

        pg3.b c();

        boolean h();
    }

    private vo0() {
        this.a = lr2.t();
    }

    static int b(pg3.b bVar, int i, Object obj) {
        int O = w10.O(i);
        if (bVar == pg3.b.x) {
            O *= 2;
        }
        return O + c(bVar, obj);
    }

    static int c(pg3.b bVar, Object obj) {
        switch (a.b[bVar.ordinal()]) {
            case 1:
                return w10.i(((Double) obj).doubleValue());
            case 2:
                return w10.q(((Float) obj).floatValue());
            case 3:
                return w10.x(((Long) obj).longValue());
            case 4:
                return w10.S(((Long) obj).longValue());
            case 5:
                return w10.v(((Integer) obj).intValue());
            case 6:
                return w10.o(((Long) obj).longValue());
            case 7:
                return w10.m(((Integer) obj).intValue());
            case 8:
                return w10.d(((Boolean) obj).booleanValue());
            case 9:
                return w10.s((dk1) obj);
            case 10:
                return w10.A((dk1) obj);
            case 11:
                return obj instanceof ni ? w10.g((ni) obj) : w10.N((String) obj);
            case 12:
                return obj instanceof ni ? w10.g((ni) obj) : w10.e((byte[]) obj);
            case 13:
                return w10.Q(((Integer) obj).intValue());
            case 14:
                return w10.F(((Integer) obj).intValue());
            case 15:
                return w10.H(((Long) obj).longValue());
            case 16:
                return w10.J(((Integer) obj).intValue());
            case 17:
                return w10.L(((Long) obj).longValue());
            case 18:
                return w10.k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(b bVar, Object obj) {
        pg3.b c = bVar.c();
        int a2 = bVar.a();
        if (!bVar.b()) {
            return b(c, a2, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!bVar.h()) {
            int i2 = 0;
            while (i < size) {
                i2 += b(c, a2, list.get(i));
                i++;
            }
            return i2;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int i3 = 0;
        while (i < size) {
            i3 += c(c, list.get(i));
            i++;
        }
        return w10.O(a2) + i3 + w10.Q(i3);
    }

    private int g(Map.Entry entry) {
        he3.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    static int i(pg3.b bVar, boolean z) {
        if (z) {
            return 2;
        }
        return bVar.e();
    }

    private static boolean l(Map.Entry entry) {
        he3.a(entry.getKey());
        throw null;
    }

    private static boolean m(pg3.b bVar, Object obj) {
        j61.a(obj);
        switch (a.a[bVar.d().ordinal()]) {
            case 7:
                if ((obj instanceof ni) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if (!(obj instanceof Integer)) {
                }
                break;
            case 9:
                if (!(obj instanceof dk1)) {
                }
                break;
        }
        return false;
    }

    private void q(Map.Entry entry) {
        he3.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public static vo0 r() {
        return new vo0();
    }

    private void t(b bVar, Object obj) {
        if (!m(bVar.c(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.a()), bVar.c().d(), obj.getClass().getName()));
        }
    }

    static void u(w10 w10Var, pg3.b bVar, int i, Object obj) {
        if (bVar == pg3.b.x) {
            w10Var.q0(i, (dk1) obj);
        } else {
            w10Var.M0(i, i(bVar, false));
            v(w10Var, bVar, obj);
        }
    }

    static void v(w10 w10Var, pg3.b bVar, Object obj) {
        switch (a.b[bVar.ordinal()]) {
            case 1:
                w10Var.h0(((Double) obj).doubleValue());
                break;
            case 2:
                w10Var.p0(((Float) obj).floatValue());
                break;
            case 3:
                w10Var.x0(((Long) obj).longValue());
                break;
            case 4:
                w10Var.Q0(((Long) obj).longValue());
                break;
            case 5:
                w10Var.v0(((Integer) obj).intValue());
                break;
            case 6:
                w10Var.n0(((Long) obj).longValue());
                break;
            case 7:
                w10Var.l0(((Integer) obj).intValue());
                break;
            case 8:
                w10Var.b0(((Boolean) obj).booleanValue());
                break;
            case 9:
                w10Var.s0((dk1) obj);
                break;
            case 10:
                w10Var.z0((dk1) obj);
                break;
            case 11:
                if (!(obj instanceof ni)) {
                    w10Var.L0((String) obj);
                    break;
                } else {
                    w10Var.f0((ni) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof ni)) {
                    w10Var.c0((byte[]) obj);
                    break;
                } else {
                    w10Var.f0((ni) obj);
                    break;
                }
            case 13:
                w10Var.O0(((Integer) obj).intValue());
                break;
            case 14:
                w10Var.D0(((Integer) obj).intValue());
                break;
            case 15:
                w10Var.F0(((Long) obj).longValue());
                break;
            case 16:
                w10Var.H0(((Integer) obj).intValue());
                break;
            case 17:
                w10Var.J0(((Long) obj).longValue());
                break;
            case 18:
                w10Var.j0(((Integer) obj).intValue());
                break;
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public vo0 clone() {
        vo0 r = r();
        int n = this.a.n();
        for (int i = 0; i < n; i++) {
            Map.Entry m = this.a.m(i);
            he3.a(m.getKey());
            r.s(null, m.getValue());
        }
        for (Map.Entry entry : this.a.p()) {
            he3.a(entry.getKey());
            r.s(null, entry.getValue());
        }
        r.c = this.c;
        return r;
    }

    Iterator e() {
        return j() ? Collections.emptyIterator() : this.c ? new ua1(this.a.k().iterator()) : this.a.k().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vo0) {
            return this.a.equals(((vo0) obj).a);
        }
        return false;
    }

    public int f() {
        int n = this.a.n();
        int i = 0;
        for (int i2 = 0; i2 < n; i2++) {
            i += g(this.a.m(i2));
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            i += g((Map.Entry) it.next());
        }
        return i;
    }

    public int h() {
        int n = this.a.n();
        int i = 0;
        for (int i2 = 0; i2 < n; i2++) {
            Map.Entry m = this.a.m(i2);
            he3.a(m.getKey());
            i += d(null, m.getValue());
        }
        for (Map.Entry entry : this.a.p()) {
            he3.a(entry.getKey());
            i += d(null, entry.getValue());
        }
        return i;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    boolean j() {
        return this.a.isEmpty();
    }

    public boolean k() {
        int n = this.a.n();
        for (int i = 0; i < n; i++) {
            if (!l(this.a.m(i))) {
                return false;
            }
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            if (!l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator n() {
        return j() ? Collections.emptyIterator() : this.c ? new ua1(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public void o() {
        if (this.b) {
            return;
        }
        int n = this.a.n();
        for (int i = 0; i < n; i++) {
            Map.Entry m = this.a.m(i);
            if (m.getValue() instanceof bx0) {
                ((bx0) m.getValue()).D();
            }
        }
        this.a.s();
        this.b = true;
    }

    public void p(vo0 vo0Var) {
        int n = vo0Var.a.n();
        for (int i = 0; i < n; i++) {
            q(vo0Var.a.m(i));
        }
        Iterator it = vo0Var.a.p().iterator();
        while (it.hasNext()) {
            q((Map.Entry) it.next());
        }
    }

    public void s(b bVar, Object obj) {
        if (!bVar.b()) {
            t(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                t(bVar, obj2);
            }
            obj = arrayList;
        }
        this.a.u(bVar, obj);
    }

    private vo0(boolean z) {
        this(lr2.t());
        o();
    }

    private vo0(lr2 lr2Var) {
        this.a = lr2Var;
        o();
    }
}
