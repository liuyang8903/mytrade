package defpackage;

import defpackage.xr2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class o60 {
    private int b;
    private boolean c;
    public final v60 d;
    public final b e;
    public o60 f;
    xr2 i;
    private HashSet a = null;
    public int g = 0;
    int h = Integer.MIN_VALUE;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public o60(v60 v60Var, b bVar) {
        this.d = v60Var;
        this.e = bVar;
    }

    public boolean a(o60 o60Var, int i) {
        return b(o60Var, i, Integer.MIN_VALUE, false);
    }

    public boolean b(o60 o60Var, int i, int i2, boolean z) {
        if (o60Var == null) {
            q();
            return true;
        }
        if (!z && !p(o60Var)) {
            return false;
        }
        this.f = o60Var;
        if (o60Var.a == null) {
            o60Var.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public void c(int i, ArrayList arrayList, yd3 yd3Var) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                py0.a(((o60) it.next()).d, i, arrayList, yd3Var);
            }
        }
    }

    public HashSet d() {
        return this.a;
    }

    public int e() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public int f() {
        o60 o60Var;
        if (this.d.T() == 8) {
            return 0;
        }
        return (this.h == Integer.MIN_VALUE || (o60Var = this.f) == null || o60Var.d.T() != 8) ? this.g : this.h;
    }

    public final o60 g() {
        switch (a.a[this.e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.d.R;
            case 3:
                return this.d.P;
            case 4:
                return this.d.S;
            case 5:
                return this.d.Q;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public v60 h() {
        return this.d;
    }

    public xr2 i() {
        return this.i;
    }

    public o60 j() {
        return this.f;
    }

    public b k() {
        return this.e;
    }

    public boolean l() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((o60) it.next()).g().o()) {
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        HashSet hashSet = this.a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean n() {
        return this.c;
    }

    public boolean o() {
        return this.f != null;
    }

    public boolean p(o60 o60Var) {
        if (o60Var == null) {
            return false;
        }
        b k = o60Var.k();
        b bVar = this.e;
        if (k == bVar) {
            return bVar != b.BASELINE || (o60Var.h().X() && h().X());
        }
        switch (a.a[bVar.ordinal()]) {
            case 1:
                return (k == b.BASELINE || k == b.CENTER_X || k == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = k == b.LEFT || k == b.RIGHT;
                return o60Var.h() instanceof ry0 ? z || k == b.CENTER_X : z;
            case 4:
            case 5:
                boolean z2 = k == b.TOP || k == b.BOTTOM;
                return o60Var.h() instanceof ry0 ? z2 || k == b.CENTER_Y : z2;
            case 6:
                return (k == b.LEFT || k == b.RIGHT) ? false : true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public void q() {
        HashSet hashSet;
        o60 o60Var = this.f;
        if (o60Var != null && (hashSet = o60Var.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public void r() {
        this.c = false;
        this.b = 0;
    }

    public void s(qi qiVar) {
        xr2 xr2Var = this.i;
        if (xr2Var == null) {
            this.i = new xr2(xr2.a.UNRESTRICTED, null);
        } else {
            xr2Var.i();
        }
    }

    public void t(int i) {
        this.b = i;
        this.c = true;
    }

    public String toString() {
        return this.d.u() + ":" + this.e.toString();
    }

    public void u(int i) {
        if (o()) {
            this.h = i;
        }
    }
}
